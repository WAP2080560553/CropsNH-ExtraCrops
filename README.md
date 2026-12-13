# CropsNH Extra Crops

> **CropsNH额外作物** — 为 [CropsNH](https://github.com/GTNewHorizons/CropsNH) 补充 18 种作物：宝石、工业矿物、基础模组里两个没人用的金属，以及三种气体浆果。

[English](#english) | [中文](#中文)

---

## 中文

### 这是什么

CropsNH 是 GTNH 的农业模组，作物长在作物架上，需要特定的土壤和底土才能生长。它自带 181 种作物，但宝石类只覆盖了红宝石、蓝宝石、橄榄石、黄玉系里的少数几个，工业矿物几乎是空白。

这个附属模组补上 18 种：

| 类别 | 作物 | 数量 |
|---|---|---|
| 宝石 | 紫水晶、黄玉、蛋白石、翡翠、琥珀、蓝黄玉、钙铝榴石 | 7 |
| 工业矿物 | 硼砂、冰晶石、锂辉石、锂云母、沸石、滑石 | 6 |
| 金属 | 铬、镁 | 2 |
| 气体浆果 | 氧气浆果、氢气浆果、氯气浆果 | 3 |

铬和镁的底土需求 CropsNH 本来就注册好了，只是它自己没有任何作物用得上，所以这里直接复用，没有另外造一套。

![作物贴图预览](docs/crop-textures-preview.png)

每种作物四个生长阶段的贴图。15 种作物各自用了基础模组里不同的那张原图当底稿，所以田间一眼就能靠轮廓分辨，不用等长熟看花。

### 气体浆果

氧气、氢气、氯气各有一种浆果。它们不是新设计的作物，而是基础模组石油浆果（oilBerry）的三个变种：植株长得一样，只是果子里的汁液不同。

| 浆果 | 提取产物 | 时长 | 和其它来源比 |
|---|---|---|---|
| 氧气浆果 | 1000 mB 氧气 | 2 秒 | 离心空气或水就能拿氧，浆果只是把产氧搬进农场 |
| 氢气浆果 | 1000 mB 氢气 | 3 秒 | 电解水要化学反应釜和电池，浆果省掉这条线 |
| 氯气浆果 | 1000 mB 氯气 | 4 秒 | 盐水电解还副产钠要处理，所以给了最快的档 |

提取配方在流体提取机里，LV，一个浆果换一桶气。三种浆果都**不进任何杂交池**，只能通过确定的父母组合在作物繁殖机里做出来——这一点跟石油浆果一致，池子里的随机杂交不该让玩家意外撞出气体浆果。

| 浆果 | 父本 | 父本 |
|---|---|---|
| 氧气浆果 | 石油浆果 | 睡莲 |
| 氢气浆果 | 石油浆果 | 荧光小麦 |
| 氯气浆果 | 石油浆果 | 盐根 |

种植条件照抄石油浆果：tier 8、1200 tick 成熟、需要石油底土（`oil`，即沙子、砂砾、灵魂沙、油砂的复合底土）、喜欢炎热贫瘠的生物群系、每次收获两个浆果。

![气体浆果贴图预览](docs/berry-textures-preview.png)

每行一种浆果，前四格是四个生长阶段，最后一格是浆果物品。三种浆果直接沿用石油浆果的像素，只把褐色的果肉换成对应气体的颜色（氧气白、氢气蓝、氯气青），轮廓、叶片和每一格的明暗都原样保留，所以它们看起来是同一个植株的不同变种，而不是三种不相干的植物。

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

- **种**：作物种子和其它 CropsNH 种子一样，种在作物架上，需要石头土（`stone`）和对应的底土方块。
- **杂交**：每种作物都进了对应的杂交池（宝石池、矿物池等），可以靠普通杂交碰出来。
- **确定性变异**：每种作物也有一条确定的父母组合，知道配方就能在作物繁殖机里直接做。
- **机器**：种子生成机、作物繁殖机、基因提取机、作物合成机四种机器都认这些新作物，NEI 里能查到完整配方。

### 版本号

`0.0.1-GTNH`、`0.0.2-GTNH`、`0.0.3-GTNH`…… 每次改动加一，jar 名字和 release 标签一致。

### 许可

LGPL-3.0，和 CropsNH 一致。这个模组只调用 CropsNH 的公开 API，没有复制它的源码。

---

## English

### What this is

CropsNH is GTNH's farming mod: crops grow on crop sticks and need the right soil and sub-soil. It ships 181 crops, but its gem coverage is thin and its industrial minerals are almost absent.

This addon adds 18 more:

| Kind | Crops | Count |
|---|---|---|
| Gems | Amethyst, Topaz, Opal, Jade, Amber, Blue Topaz, Grossular | 7 |
| Industrial minerals | Borax, Cryolite, Spodumene, Lepidolite, Zeolite, Talc | 6 |
| Metals | Chrome, Magnesium | 2 |
| Gas berries | Oxygen Berry, Hydrogen Berry, Chlorine Berry | 3 |

Chrome and magnesium are the two sub-soils CropsNH registers but never uses, so the addon reuses them instead of inventing new ones.

![Crop texture preview](docs/crop-textures-preview.png)

Four growth stages per crop. Each of the 15 is drawn from a different base mod sprite, so the crops are distinguishable by silhouette in the field, not only by flower colour once they mature.

### Gas berries

Oxygen, hydrogen and chlorine each get a berry. They are not new plants: they are variants of the base mod's oil berry, the same plant with different juice in the fruit.

| Berry | Extracts | Time | Compared to the alternative |
|---|---|---|---|
| Oxygen Berry | 1000 mB oxygen | 2 s | Centrifuging air or water already gives oxygen; the berry moves it into the farm |
| Hydrogen Berry | 1000 mB hydrogen | 3 s | Water electrolysis needs a chemical reactor and cells; the berry skips that line |
| Chlorine Berry | 1000 mB chlorine | 4 s | Salt water electrolysis also produces sodium to deal with, so this gets the fastest time |

The recipe is a single fluid extraction: one berry in, one bucket of gas out, LV. None of the three go into any of the shared mutation pools — they are only obtainable through deterministic parent pairs in the crop breeder, which is how the oil berry itself is handled. Random crossbreeding in the pools should not hand a player a gas berry they never aimed for.

| Berry | Parent | Parent |
|---|---|---|
| Oxygen Berry | Oil Berry | Water Lily |
| Hydrogen Berry | Oil Berry | Glowheat |
| Chlorine Berry | Oil Berry | Salty Root |

Growing conditions are copied from the oil berry: tier 8, 1200 ticks to mature, the oil sub-soil (the compound of sand, gravel, soul sand and oil sands), hot and barren biomes, two berries per harvest.

![Gas berry texture preview](docs/berry-textures-preview.png)

One berry per row: four growth stages, then the berry item. The three reuse the oil berry's pixels exactly, re-colouring only its brown flesh to the gas's own colour (oxygen white, hydrogen blue, chlorine cyan); the outline, the foliage and each pixel's own shading are kept, so they read as variants of one plant rather than three unrelated crops.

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

- **Planting** follows CropsNH: the seeds go on crop sticks, need stone soil, and need the matching sub-soil block underneath.
- **Crossbreeding** works through the shared mutation pools, so the crops can appear from ordinary crossbreeding.
- **Deterministic mutations** exist for every crop, so a player who knows the recipe can build it directly in the crop breeder.
- **All four crop machines** — seed generator, crop breeder, gene extractor and synthesizer — accept the new crops, with full NEI recipes.

### Versioning

`0.0.1-GTNH`, `0.0.2-GTNH`, `0.0.3-GTNH`, … The patch digit goes up by one for every change; the jar name and the release tag always match.

### License

LGPL-3.0, matching CropsNH. This addon calls the base mod's public API only; no base mod source was copied.

### Building

```bash
./gradlew build
# -> build/libs/CropsNH-ExtraCrops-1.7.10-<version>.jar
```

Gradle itself needs Java 25; the mod compiles for Java 8 through the toolchain block in `build.gradle`. Textures are generated from the base mod's own sprites by two scripts (both need Pillow): `tools/make_textures.py` for the 15 gem, mineral and metal crops, and `tools/make_berry_textures.py` for the three gas berries. `docs/crop-textures-preview.png` and `docs/berry-textures-preview.png` are preview sheets, not shipped assets.
