"""Delete a GitHub release and its tag. Needed when a release has to be re-cut.

Usage:
    python tools/delete_release.py 0.0.4-GTNH

The tag is deleted through the git refs API rather than `git push --delete`,
because the same DNS problem that breaks asset uploads also breaks some
pushes to this remote.
"""

import json
import os
import subprocess
import sys
import urllib.error
import urllib.request

REPO = "WAP2080560553/CropsNH-ExtraCrops"
HERE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))


def token():
    out = subprocess.run(
        ["git", "credential", "fill"],
        input="protocol=https\nhost=github.com\n\n",
        capture_output=True, text=True, cwd=HERE,
    ).stdout
    for line in out.splitlines():
        if line.startswith("password="):
            return line.split("=", 1)[1]
    sys.exit("no GitHub credential stored for github.com")


def call(method, path, tok):
    req = urllib.request.Request(
        f"https://api.github.com/repos/{REPO}{path}",
        method=method,
        headers={
            "Authorization": f"Bearer {tok}",
            "Accept": "application/vnd.github+json",
            "User-Agent": "cropsnh-extra-release",
        },
    )
    try:
        with urllib.request.urlopen(req, timeout=90) as r:
            body = r.read().decode("utf-8")
            return r.status, json.loads(body) if body else None
    except urllib.error.HTTPError as e:
        return e.code, e.read().decode("utf-8", "replace")[:400]


def main():
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    tag = sys.argv[1]
    tok = token()

    status, rel = call("GET", f"/releases/tags/{tag}", tok)
    if status == 200:
        print("deleting release", rel["id"])
        print(" ->", call("DELETE", f"/releases/{rel['id']}", tok)[0])
    else:
        print("release not found:", status)

    print("deleting tag ref")
    print(" ->", call("DELETE", f"/git/refs/tags/{tag}", tok)[0])


if __name__ == "__main__":
    main()
