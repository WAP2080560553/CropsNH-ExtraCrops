"""Create a GitHub release for this mod and attach the built jars.

Usage:
    python tools/release.py 0.0.4-GTNH

The release body is read from docs/release-notes/<tag>.md, the assets from
build/libs, so both have to exist before this runs (i.e. run a build first).

Two things about this machine made the naive version of this script fail, and
both are handled below:

1. `git push` and the API need the token that git already has stored; asking for
   a personal access token every release is unnecessary, so it is read from
   `git credential fill`.
2. DNS for uploads.github.com resolves to hosts that answer the upload POST with
   a 301 to the web UI instead of the API, which surfaces as a 404 from
   urllib. Pinning an IP that serves the API through curl's --resolve fixes it.
"""

import json
import os
import subprocess
import sys
import urllib.error
import urllib.request

REPO = "WAP2080560553/CropsNH-ExtraCrops"
HERE = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
LIBS = os.path.join(HERE, "build", "libs")

# Serves the upload API. The DNS answer for uploads.github.com on this machine
# does not, and returns 301 to the web UI instead.
UPLOAD_IP = "20.205.243.161"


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


def create_release(tag, body, tok):
    payload = json.dumps({
        "tag_name": tag,
        "target_commitish": "master",
        "name": f"v{tag} \u2014 CropsNH\u989d\u5916\u4f5c\u7269",
        "body": body,
        "draft": False,
        "prerelease": False,
    }).encode("utf-8")

    req = urllib.request.Request(
        f"https://api.github.com/repos/{REPO}/releases",
        data=payload, method="POST",
        headers={
            "Authorization": f"Bearer {tok}",
            "Accept": "application/vnd.github+json",
            "Content-Type": "application/json",
            "User-Agent": "cropsnh-extra-release",
        },
    )
    try:
        return json.load(urllib.request.urlopen(req, timeout=90))
    except urllib.error.HTTPError as e:
        sys.exit(f"release create failed: HTTP {e.code} {e.read().decode('utf-8', 'replace')[:600]}")


def upload(rid, name, tok):
    path = os.path.join(LIBS, name)
    if not os.path.exists(path):
        print("skip, not built:", name)
        return
    resp = os.path.join(os.environ["TEMP"], "cropsnh_upload.json")
    url = f"https://uploads.github.com/repos/{REPO}/releases/{rid}/assets?name={name}"
    r = subprocess.run(
        ["curl.exe", "-sS", "-o", resp, "-w", "%{http_code}", "--max-time", "300",
         "--resolve", f"uploads.github.com:443:{UPLOAD_IP}",
         "-X", "POST",
         "-H", f"Authorization: token {tok}",
         "-H", "Content-Type: application/java-archive",
         "--data-binary", f"@{path}", url],
        capture_output=True, text=True, encoding="utf-8",
    )
    code = (r.stdout or "").strip()
    try:
        j = json.load(open(resp, encoding="utf-8"))
        print(f"{name} -> {code} {j.get('state') or j.get('message')} {j.get('size')}")
    except Exception:
        print(f"{name} -> {code} unparsable response: {(r.stdout or '')[:200]}")


def main():
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    tag = sys.argv[1]

    notes = os.path.join(HERE, "docs", "release-notes", f"{tag}.md")
    if not os.path.exists(notes):
        sys.exit(f"missing release notes: {notes}")

    tok = token()
    body = open(notes, encoding="utf-8").read()
    rel = create_release(tag, body, tok)
    print("release:", rel["html_url"])

    for suffix in ("", "-dev", "-sources"):
        upload(rel["id"], f"CropsNH-ExtraCrops-1.7.10-{tag}{suffix}.jar", tok)


if __name__ == "__main__":
    main()
