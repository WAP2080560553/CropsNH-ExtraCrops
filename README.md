# CropsNH Extra Crops

> **CropsNH额外作物** — 为 [CropsNH](https://github.com/GTNewHorizons/CropsNH) 补充 30 种作物：宝石、工业矿物、基础模组里两个没人用的金属、十三种气体浆果，以及两种燃油浆果。

[English](#english) | [中文](#中文)

---

## 中文

### 这是什么

CropsNH 是 GTNH 的农业模组，作物长在作物架上，需要特定的土壤和底土才能生长。它自带 181 种作物，但宝石类只覆盖了红宝石、蓝宝石、橄榄石、黄玉系里的少数几个，工业矿物几乎是空白。

这个附属模组补上 30 种：

| 类别 | 作物 | 数量 |
|---|---|---|
| 宝石 | 紫水晶、黄玉、蛋白石、翡翠、琥珀、蓝黄玉、钙铝榴石 | 7 |
| 工业矿物 | 硼砂、冰晶石、锂辉石、锂云母、沸石、滑石 | 6 |
| 金属 | 铬、镁 | 2 |
| 气体浆果 | 氧、氢、氯、天然气、苯、氮、氦、氩、氡、氖、氪、氙、奥加涅松 | 13 |
| 燃油浆果 | 轻燃油、重燃油 | 2 |

铬和镁的底土需求 CropsNH 本来就注册好了，只是它自己没有任何作物用得上，所以这里直接复用，没有另外造一套。

其中 **12 种作物（除钙铝榴石外的 6 种宝石和 6 种工业矿物）目前只是占位**：作物卡片照常注册，NEI 的作物页里能看到，但没有任何配方，也无法通过杂交或繁殖机获得种子，等以后需要时再加配方与作用。钙铝榴石的配方上一版已重做：父母是铝矿莓与尸骨草，可以靠普通杂交（成瘾物池）得到，底土改为石头，成熟固定掉 2 个粉碎钙铝榴石矿。铬、镁和 13 种气体浆果的配方不变；本轮新增的是 2 种燃油浆果。

![作物贴图预览](docs/crop-textures-preview.png)

每种作物四个生长阶段的贴图。15 种作物各自用了基础模组里不同的那张原图当底稿，所以田间一眼就能靠轮廓分辨，不用等长熟看花。

### 气体浆果

十三种气体各有一种浆果。它们不是新设计的作物，而是基础模组石油浆果（oilBerry）的变种：植株长得一样，只是果子里的汁液不同。

| 浆果 | 提取产物 | 时长 | 和其它来源比 |
|---|---|---|---|
| 氧气浆果 | 1000 mB 氧气 | 2 秒 | 离心空气或水就能拿氧，浆果只是把产氧搬进农场 |
| 氮气浆果 | 1000 mB 氮气 | 2 秒 | 同上，离心空气直接出氮 |
| 氢气浆果 | 1000 mB 氢气 | 3 秒 | 电解水要化学反应釜和电池，浆果省掉这条线 |
| 氯气浆果 | 1000 mB 氯气 | 4 秒 | 盐水电解还副产钠要处理，所以给了最快的档 |
| 天然气浆果 | 1000 mB 天然气 | 5 秒 | 钻井或蒸馏才有的燃料气 |
| 苯浆果 | 1000 mB 苯 | 8 秒 | 石油蒸馏塔下游好几步的产物，比原料气贵 |
| 氩气浆果 | 1000 mB 氩气 | 10 秒 | 空气分离副产，为一种气建不起那套装置 |
| 氦气浆果 | 1000 mB 氦气 | 12 秒 | 同上，且来源更少 |
| 氡气浆果 | 1000 mB 氡气 | 16 秒 | 核燃料后处理的副产 |
| 氖气浆果 | 1000 mB 氖气 | 18 秒 | 空气分离再往深一档 |
| 氪气浆果 | 1000 mB 氪气 | 20 秒 | 同上 |
| 氙气浆果 | 1000 mB 氙气 | 22 秒 | 同上，量最少的一档 |
| 奥加涅松浆果 | 1000 mB 奥加涅松 | 30 秒 | 人工合成的超重元素，没有天然来源 |

提取配方在流体提取机里，LV，一个浆果换一桶气。十三种浆果都**不进任何杂交池**，只能通过确定的父母组合在作物繁殖机里做出来——这一点跟石油浆果一致，池子里的随机杂交不该让玩家意外撞出气体浆果。

第一个父本全部是石油浆果，第二个父本才编码难度。括号里是基础模组里的英文名——CropsNH 没有中文语言文件，游戏里显示的就是这些英文名。

| 浆果 | 父本 | 父本 | 为什么是它 |
|---|---|---|---|
| 氧气浆果 | 石油浆果 | 睡莲（Water Lily） | 水，分离出氧 |
| 氢气浆果 | 石油浆果 | 荧光小麦（Glowheat） | 热，对应蒸汽重整 |
| 氯气浆果 | 石油浆果 | 盐根（Salty Root） | 盐，对应盐水电解 |
| 天然气浆果 | 石油浆果 | 云杉盆景（Bonsai Spruce） | 燃料气来自化石来源 |
| 苯浆果 | 石油浆果 | 橡树盆景（Bonsai Oak） | 同上，干馏来源 |
| 氮气浆果 | 石油浆果 | 苔藓（Moss） | 空气分离 |
| 氩气浆果 | 石油浆果 | 荧光花（Glowflower） | 空气分离 |
| 氦气浆果 | 石油浆果 | 星疮（Star Wart） | 不是这个星球上的气 |
| 氪气浆果 | 石油浆果 | 太空花（Space Flower） | 同上 |
| 氡气浆果 | 石油浆果 | 发光蘑菇（Glowshroom） | 会发光的放射性气体 |
| 氖气浆果 | 石油浆果 | 烬珍珠（Cinderpearl） | 放电管的亮红 |
| 氙气浆果 | 石油浆果 | 微光叶（Shimmerleaf） | 氙灯的靛蓝 |
| 奥加涅松浆果 | 石油浆果 | 转化金属（Transformium） | 合成元素配合成作物 |

种植条件照抄石油浆果：tier 8、1200 tick 成熟、需要石油底土（`oil`，即沙子、砂砾、灵魂沙、油砂的复合底土）、每次收获两个浆果。唯一不同的是**不限生物群系**：石油浆果只长在炎热贫瘠的地方，因为那是基础模组石油线的产地；气体浆果只要玩家铺好了石油底土，在哪儿都该能种。

![气体浆果贴图预览](docs/berry-textures-preview.png)

每行一种浆果，前四格是四个生长阶段，最后一格是浆果物品。十五种浆果（13 种气体 + 2 种燃油）直接沿用石油浆果的像素，只把褐色的果肉换成对应产物的颜色，轮廓、叶片和每一格的明暗都原样保留，所以它们看起来是同一个植株的不同变种，而不是十五种不相干的植物。

氙和奥加涅松在 BartWorks 里是同一个 RGBA 值，贴图色相被刻意拉开了一点——两种浆果长得一模一样的话，种子分析仪的预览里根本分不出来。

### 燃油浆果

轻燃油和重燃油是石油蒸馏塔出来的两种成品燃油，不是气体，但它们的来源和气体浆果是同一条线，所以这里也用同样的浆果形状：石油浆果的植株，果肉换成燃油的颜色。轻燃油是饱和的金琥珀色，重燃油是深红棕色——这两个最容易被误认成天然气浆果（浅奶油色）或氦气浆果（亮黄），所以色相被刻意推到两头，跟那两种都不挨着。

| 浆果 | 提取产物 | 时长 | 和其它来源比 |
|---|---|---|---|
| 轻燃油浆果 | 1000 mB 轻燃油 | 10 秒 | 蒸馏塔中段馏分，下游用途多，是这两种里更贵的 |
| 重燃油浆果 | 1000 mB 重燃油 | 7 秒 | 塔底馏分，便宜，但要脱硫才能用 |

提取仍然是流体提取机、LV、一个浆果换一桶。种植条件也照抄石油浆果：tier 8、1200 tick、石油底土、每次两个，不限生物群系。

这两种浆果的杂交配方和气体浆果不一样：它们需要**三个**父母，因为「石油 + 氢 + 脱硫剂」这一条链要同时交代原料、加氢步骤和硫化学，两个父母塞不下。

| 浆果 | 父本 | 父本 | 父本 | 为什么是这三个 |
|---|---|---|---|---|
| 轻燃油浆果 | 石油浆果 | 氢气浆果 | 硫质草（Thiosulfine） | 石油加氢裂化，硫质草代表硫的脱除 |
| 重燃油浆果 | 石油浆果 | 氢气浆果 | 苦力怕草（Creeperweed） | 同样的加氢，但重馏分要更狠的脱硫 |

三亲本变异在基础模组里本来就存在（比如苦力怕草自己就是三个父母做出来的），繁殖机最低那一档已经有三个输入槽，所以玩家最先造出来的机器就能做。这两种和气体浆果一样**不进任何杂交池**，只能靠机器做。

### 需要什么

| | |
|---|---|
| Minecraft | 1.7.10 |
| 模组加载器 | Forge（GTNH 2.9.2 自带） |
| Java | 运行用 8+；编译工具链固定 Java 8 |
| 前置 | **CropsNH**（必需）、GregTech 5 Unofficial、GTNHLib |

### 安装

1. 从 [Releases](../../releases) 下载 jar。
2. 放进 `.minecraft/mods` 或 GTNH 整合包的 `mods` 目录。
3. 启动。作物会出现在 NEI 的作物页面和种子页面里。

### 怎么玩

- **种**：作物种子和其它 CropsNH 种子一样，种在作物架上，需要石头土（`stone`）和对应的底土方块；钙铝榴石的底土也改成了石头。
- **杂交**：钙铝榴石进了成瘾物池（`ADDICTIVE`），铬、镁分别在矿物池和金属池里，可以靠普通杂交碰出来。其余 12 种宝石/工业矿物作物（紫水晶、黄玉、蛋白石、翡翠、琥珀、蓝黄玉、硼砂、冰晶石、锂辉石、锂云母、沸石、滑石）目前没有任何配方，也不进任何杂交池，玩家无法获得，只在 NEI 的作物页里显示。
- **确定性变异**：有配方的作物都有一条确定的父母组合，知道配方就能在作物繁殖机里直接做。钙铝榴石的父母是铝矿莓（Aluminium Ore Berry）与尸骨草（Corpseplant）。十三种气体浆果和两种燃油浆果**只有**这条机器路线，燃油浆果是其中唯一的三亲本配方。
- **机器**：种子生成机、作物繁殖机、基因提取机、作物合成机四种机器认有配方的作物（钙铝榴石、铬、镁、13 种气体浆果和 2 种燃油浆果），NEI 里能查到完整配方；那 12 种占位作物不会出现在这些机器的配方里。

### 版本号

`0.0.1-GTNH`、`0.0.2-GTNH`、`0.0.3-GTNH`、`0.0.4-GTNH`、`0.0.5-GTNH`、`0.0.6-GTNH`、`0.0.7-GTNH`、`0.0.8-GTNH`…… 每次改动加一，jar 名字和 release 标签一致。

### 许可

LGPL-3.0，和 CropsNH 一致。这个模组只调用 CropsNH 的公开 API，没有复制它的源码。

---

## English

### What this is

CropsNH is GTNH's farming mod: crops grow on crop sticks and need the right soil and sub-soil. It ships 181 crops, but its gem coverage is thin and its industrial minerals are almost absent.

This addon adds 30 more:

| Kind | Crops | Count |
|---|---|---|
| Gems | Amethyst, Topaz, Opal, Jade, Amber, Blue Topaz, Grossular | 7 |
| Industrial minerals | Borax, Cryolite, Spodumene, Lepidolite, Zeolite, Talc | 6 |
| Metals | Chrome, Magnesium | 2 |
| Gas berries | Oxygen, Hydrogen, Chlorine, Natural Gas, Benzene, Nitrogen, Helium, Argon, Radon, Neon, Krypton, Xenon, Oganesson | 13 |
| Fuel berries | Light Fuel, Heavy Fuel | 2 |

Chrome and magnesium are the two sub-soils CropsNH registers but never uses, so the addon reuses them instead of inventing new ones.

Twelve of these **are placeholders for now**: the 6 gems other than grossular and the 6 industrial minerals still register their crop cards and show up on NEI's crop pages, but they have no recipes and no way to obtain a seed (no mutation pool, no deterministic mutation) until recipes are added later. Grossular was reworked in the previous version: parents are the aluminium ore berry and the corpseplant, it crossbreeds normally through the addictive pool, it grows on stone, and it always drops two crushed grossular ore. Chrome, magnesium and the thirteen gas berries are unchanged; what this version adds is the two fuel berries.

![Crop texture preview](docs/crop-textures-preview.png)

Four growth stages per crop. Each of the 15 is drawn from a different base mod sprite, so the crops are distinguishable by silhouette in the field, not only by flower colour once they mature.

### Gas berries

Thirteen gases each get a berry. They are not new plants: they are variants of the base mod's oil berry, the same plant with different juice in the fruit.

| Berry | Extracts | Time | Compared to the alternative |
|---|---|---|---|
| Oxygen Berry | 1000 mB oxygen | 2 s | Centrifuging air or water already gives oxygen; the berry moves it into the farm |
| Nitrogen Berry | 1000 mB nitrogen | 2 s | Same, air centrifugation gives nitrogen directly |
| Hydrogen Berry | 1000 mB hydrogen | 3 s | Water electrolysis needs a chemical reactor and cells; the berry skips that line |
| Chlorine Berry | 1000 mB chlorine | 4 s | Salt water electrolysis also produces sodium to deal with, so this gets the fastest time |
| Natural Gas Berry | 1000 mB natural gas | 5 s | A fuel gas you otherwise drill or distill for |
| Benzene Berry | 1000 mB benzene | 8 s | Several steps down the oil distillation tower, so it costs more than the raw fuel |
| Argon Berry | 1000 mB argon | 10 s | An air-separation by-product; nobody builds that plant for one gas |
| Helium Berry | 1000 mB helium | 12 s | Same, and scarcer |
| Radon Berry | 1000 mB radon | 16 s | A nuclear reprocessing by-product |
| Neon Berry | 1000 mB neon | 18 s | The same air separation, one tier further in |
| Krypton Berry | 1000 mB krypton | 20 s | Same |
| Xenon Berry | 1000 mB xenon | 22 s | Same, and the scarcest of that group |
| Oganesson Berry | 1000 mB oganesson | 30 s | A synthetic superheavy with no natural source at all |

The recipe is a single fluid extraction: one berry in, one bucket of gas out, LV. None of the thirteen go into any of the shared mutation pools — they are only obtainable through deterministic parent pairs in the crop breeder, which is how the oil berry itself is handled. Random crossbreeding in the pools should not hand a player a gas berry they never aimed for.

The first parent is always the oil berry; the second one is what encodes the difficulty.

| Berry | Parent | Parent | Why that one |
|---|---|---|---|
| Oxygen Berry | Oil Berry | Water Lily | Water, which oxygen is separated out of |
| Hydrogen Berry | Oil Berry | Glowheat | Heat, standing in for steam reforming |
| Chlorine Berry | Oil Berry | Salty Root | Salt, standing in for brine electrolysis |
| Natural Gas Berry | Oil Berry | Bonsai Spruce | The fuel gases come from fossil sources |
| Benzene Berry | Oil Berry | Bonsai Oak | Same, from the pyrolitic side |
| Nitrogen Berry | Oil Berry | Moss | Air separation |
| Argon Berry | Oil Berry | Glowflower | Air separation |
| Helium Berry | Oil Berry | Star Wart | Not of this planet |
| Krypton Berry | Oil Berry | Space Flower | Same |
| Radon Berry | Oil Berry | Glowshroom | The glowing, radioactive end of the set |
| Neon Berry | Oil Berry | Cinderpearl | The bright red of a discharge tube |
| Xenon Berry | Oil Berry | Shimmerleaf | The indigo of a xenon lamp |
| Oganesson Berry | Oil Berry | Transformium | The synthetic element gets the synthetic crop |

Growing conditions are copied from the oil berry: tier 8, 1200 ticks to mature, the oil sub-soil (the compound of sand, gravel, soul sand and oil sands), two berries per harvest. The one thing not copied is the biome restriction: the oil berry is limited to hot, barren biomes because that is where the base mod's oil line lives, while the gas berries grow anywhere a player has laid down the oil sub-soil.

![Gas berry texture preview](docs/berry-textures-preview.png)

One berry per row: four growth stages, then the berry item. All fifteen (13 gases and 2 fuels) reuse the oil berry's pixels exactly, re-colouring only its brown flesh to the product's own colour; the outline, the foliage and each pixel's own shading are kept, so they read as variants of one plant rather than fifteen unrelated crops.

Xenon and oganesson share one RGBA triple in BartWorks, so their berry hues are pulled apart on purpose: two berries drawn identically would be indistinguishable in a seed analyzer's preview.

### Fuel berries

Light fuel and heavy fuel are the two products of the oil distillation tower that a player actually burns. They are liquids, not gases, but they come off the same line as the gas berries, so they get the same berry shape: the oil berry's plant with the flesh re-coloured to the fuel. Light fuel is a saturated golden amber and heavy fuel a dark red-brown; those two are the colours most at risk of reading as natural gas (pale cream) or helium (bright yellow), so the hues are pushed to opposite ends and clear of both.

| Berry | Extracts | Time | Compared to the alternative |
|---|---|---|---|
| Light Fuel Berry | 1000 mB light fuel | 10 s | A mid-tower cut with the widest downstream use, so it is the dearer of the two |
| Heavy Fuel Berry | 1000 mB heavy fuel | 7 s | The bottom cut: cheap, but it has to be desulphurised first |

The recipe is again one fluid extraction, LV, one berry per bucket, and the growing conditions are the oil berry's: tier 8, 1200 ticks, the oil sub-soil, two berries per harvest, no biome restriction.

The mutations differ from the gas berries': these take **three** parents, because the chain "oil plus hydrogen plus a desulphuriser" has to encode the feedstock, the hydrogenation step and the sulphur chemistry at once, and two parents cannot carry all three.

| Berry | Parent | Parent | Parent | Why those three |
|---|---|---|---|---|
| Light Fuel Berry | Oil Berry | Hydrogen Berry | Thiosulfine | Hydrocracking oil, with thiosulfine standing for the sulphur that comes out |
| Heavy Fuel Berry | Oil Berry | Hydrogen Berry | Creeperweed | The same hydrogenation, but the heavy cut takes a harsher desulphurisation |

Three-parent mutations already exist in the base mod (creeperweed itself is built from three), and even the cheapest crop breeder has three input slots, so a player can make these in the first breeder they build. Like the gas berries, neither fuel berry joins a mutation pool; the machine is the only way in.

### Requirements

| | |
|---|---|
| Minecraft | 1.7.10 |
| Loader | Forge (ships with GTNH 2.9.2) |
| Java | 8+ to run; Java 8 is the compile toolchain |
| Depends on | **CropsNH** (required), GregTech 5 Unofficial, GTNHLib |

### Installation

1. Download the jar from [Releases](../../releases).
2. Drop it into `.minecraft/mods` or your GTNH instance's `mods` folder.
3. Start the game. The crops show up in NEI's crop and seed pages.

### How it plays

- **Planting** follows CropsNH: the seeds go on crop sticks, need stone soil, and need the matching sub-soil block underneath; grossular now uses stone as its sub-soil too.
- **Crossbreeding**: grossular sits in the addictive pool (`ADDICTIVE`), chrome and magnesium in the mineral and metal pools, so those three can be crossbred in world. The other twelve gem and industrial-mineral crops (amethyst, topaz, opal, jade, amber, blue topaz, borax, cryolite, spodumene, lepidolite, zeolite, talc) have no recipes and join no pool right now: they are unobtainable and only appear on NEI's crop pages.
- **Deterministic mutations** exist for every crop that has recipes, so a player who knows the recipe can build it directly in the crop breeder; grossular's parents are the aluminium ore berry and the corpseplant. For the thirteen gas berries and the two fuel berries the breeder is the only way in, and the fuel berries are the only three-parent recipes in the set.
- **The four crop machines** — seed generator, crop breeder, gene extractor and synthesizer — accept the crops that have recipes (grossular, chrome, magnesium, the 13 gas berries and the 2 fuel berries), with full NEI recipes; the twelve placeholder crops never appear in machine recipes.

### Versioning

`0.0.1-GTNH`, `0.0.2-GTNH`, `0.0.3-GTNH`, `0.0.4-GTNH`, `0.0.5-GTNH`, `0.0.6-GTNH`, `0.0.7-GTNH`, `0.0.8-GTNH`, … The patch digit goes up by one for every change; the jar name and the release tag always match.

### License

LGPL-3.0, matching CropsNH. This addon calls the base mod's public API only; no base mod source was copied.

### Building

```bash
./gradlew build
# -> build/libs/CropsNH-ExtraCrops-1.7.10-<version>.jar
```

Gradle itself needs Java 25; the mod compiles for Java 8 through the toolchain block in `build.gradle`.

Textures are generated from the base mod's own sprites by two scripts (both need Pillow): `tools/make_textures.py` for the 15 gem, mineral and metal crops, and `tools/make_berry_textures.py` for the thirteen gas berries and two fuel berries. `docs/crop-textures-preview.png` and `docs/berry-textures-preview.png` are preview sheets, not shipped assets. The twelve placeholder crops keep their crop pages and textures; only their recipes are off.

Two more scripts check the result rather than produce it: `tools/make_berry_preview.py` rebuilds the berry preview sheet from the files that are actually shipped, and `tools/check_berry_contrast.py` measures how far apart the fifteen berry colours are and fails if any two are close enough to be confused in a seed analyzer. Run the contrast check after touching the colour table in `make_berry_textures.py`.
