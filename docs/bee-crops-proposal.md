# 蜜蜂主题作物企划

基于 GTNH 2.9.2 任务书 **「人来疯（蜂）」（HowtoBee）** 与 **「蜜蜂育种」（BeeBreeding）** 两章，以及 Forestry / ExtraBees / MagicBees / Gendustry / GT 蜂（gregtech.bee）/ GT++ 的蜂种产物整理。

> 本文档只是方案，尚未改动任何代码。选定方案后再实现、发布。

---

## 1. 两章内容速览

- **人来疯（蜂）HowtoBee**（82 任务）：养蜂入门——蜂箱/蜂房/蜂箱组（Alveary）、分析仪、基因工业（Gendustry）、蜂具、蜜蜂习性、温度/湿度/授粉、蜂王/公主蜂/雄蜂、杂交与突变、自动化。
- **蜜蜂育种 BeeBreeding**（188 任务）：蜂种进化线——
  1. Forestry 基础蜂（蜂蜜、蜂蜡、蜂王浆、花粉、蜂胶、丝线等）；
  2. ExtraBees 资源蜂（石油、柴油、橡胶、粘性树脂、红石、染料、糖、萤石、青金石等）；
  3. MagicBees（神秘碎片、Salis Mundus、Thaumium、Pyrotheum、Cryotheum、Essentia、附魔之滴等）；
  4. GT 蜂（`gregtech.bee`：气体、金属、矿物、宝石、后期材料）；
  5. GT++ 太空蜂（行星蜂/龙血等）。

**产物形态**：流体/气体（蜂蜜、石油、柴油、橡胶液、龙血、各类气体/酸/燃料）与固体（蜂蜡、蜂王浆、花粉、蜂胶、丝线、橡胶条、石英、合金、金属锭/粉、宝石、后期材料）。

---

## 2. 设计规则（按你的要求）

1. **流体/气体 → 浆果**：1 浆果 = 1000 mB，LV 流体提取机（沿用现有）。
2. **其余固体 → 作物**：
   - GT 材料（粉/锭/宝石）：沿用现有「矿物作物」（9 粉 100%）/「宝石作物」（75% 粉 + 25% 宝石）掉落规则；
   - 非 GT 物品（蜂蜡、蜂王浆、花粉、蜂胶、丝线、橡胶、Salis Mundus、附魔之滴、神秘碎片等）：新基类 `ExtraCropBaseBee`，掉落物品与数量可配置（默认 1 个 100%）。
3. **电压**：机器繁殖电压 = 产物在正常游戏里可获得的电压。
4. **获取**：全部 machineOnly（繁殖机），不进杂交池。
5. **重复处理**：基础 CropsNH 已有的（金属、宝石、红石、萤石、石油、粘性树脂、糖、茶、云母、赛特斯? 等）跳过；**本 addon 已有的 27 项**按新规则重做（电压对齐 + 蜂/花主题父母本）。
6. **父母本**：花系（硫质花 Thiosulfine / 荧光花 Glowflower / 微光叶 Shimmerleaf / 煤珠 Cinderpearl / 星之疣 StarWart / 太空花 SpaceFlower / 雪铃花 Snowbell / 苦力怕草 Creeperweed / 睡莲 Waterlily / 尸骨草 Corpseplant / 盐根 SaltyRoot / 微光热 Glowheat / 苔藓 Moss）+ 原料/前驱作物。

---

## 3. 产物 → 形态 → 电压

### 3.1 气体（浆果，1 浆果 = 1000 mB，LV 流体提取机）

| 产物 | GT 材料 | 正常获取 | 繁殖电压 | 现状 |
|---|---|---|---|---|
| 氧气 O₂ | Oxygen | 电解水/空气离心 | **LV** | 现有 MV → 重做 |
| 氢气 H₂ | Hydrogen | 电解水 | **LV** | 现有 MV → 重做 |
| 氮气 N₂ | Nitrogen | 空气离心 | **LV** | 现有 MV → 重做 |
| 氦气 He | Helium | 天然气离心/裂化 | **LV** | 现有 MV → 重做 |
| 氯气 Cl₂ | Chlorine | 盐电解 | **LV** | 现有 MV → 重做 |
| 天然气 | NaturalGas | 油田/流体钻井 | **LV** | 现有 MV → 重做 |
| 苯 | Benzene | 木炭/重油裂化 | **LV** | 现有 MV → 重做 |
| 氩气 Ar | Argon | 液空离心（Tier5IV） | **IV** | 现有 MV → 重做 |
| 氡气 Rn | Radon | 镭-226 衰变/钚循环（Tier4EV） | **EV** | 现有 MV → 重做 |
| 氙气 Xe | Xenon | EV 液空蒸馏/燃料棒离心 | **EV** | 现有 MV → 重做 |
| 氖气 Ne | Neon | EV 液空蒸馏（或聚变） | **EV** | 现有 MV → 重做 |
| 氪气 Kr | Krypton | EV 液空蒸馏/燃料棒离心 | **EV** | 现有 MV → 重做 |
| 奥格 Oganesson | Oganesson | mk3 聚变（Tier8UV） | **UV** | 现有 MV → 重做 |
| 氟气 F₂ | Fluorine | 独居石/氟石 | **HV** | 新增 |

### 3.2 流体（浆果，1 浆果 = 1000 mB，LV 流体提取机）

| 产物 | 正常获取 | 繁殖电压 | 现状 |
|---|---|---|---|
| 蜂蜜 Honey | Forestry 蜂箱/离心机 | **LV** | 新增 |
| 龙血 Dragon Blood | 龙血蜂 / GT++（Tier10UEV） | **UEV** | 新增 |
| 轻燃油 Light Fuel | 石油蒸馏 | **LV** | 现有 MV → 重做 |
| 重燃油 Heavy Fuel | 石油蒸馏 | **LV** | 现有 MV → 重做 |
| 柴油 Diesel | 轻油+重油混合（Tier2MV） | **MV** | 现有 MV（不变） |
| 硫化氢 Hydric Sulfide | 天然气/化学（Tier1LV） | **LV** | 现有 MV → 重做 |
| 硫酸 Sulfuric Acid | 硫粉+氧+水/石油处理（Tier1LV） | **LV** | 现有 MV → 重做 |
| 乙酸 Acetic Acid | 化学/发酵（Tier2MV） | **MV** | 现有 MV（不变） |
| 乙烯酮 Ethenone | 乙酸脱水（Tier2MV） | **MV** | 现有 MV（不变） |
| 硝酸 Nitric Acid | 水+氧+二氧化氮（Tier3HV） | **HV** | 现有 HV（不变） |
| 四硝基甲烷 Tetranitromethane | 乙烯酮+硝酸（Tier3HV） | **HV** | 现有 MV → 重做 |
| 高十六烷值柴油 High Cetane Diesel (NitroFuel) | 柴油+四硝基甲烷（Tier3HV） | **HV** | 现有 MV → 重做 |
| 助燃剂 Combustion Promoter | LCR（MV，200t） | **MV** | 现有 MV（不变） |

### 3.3 固体（作物）

**GT 材料（沿用矿物/宝石作物）**

| 产物 | 形态 | 正常获取 | 繁殖电压 | 现状 |
|---|---|---|---|---|
| 铬 Chrome | 矿物（9 粉） | 红宝石/石榴石副产（HV） | **MV** | 现有（不变） |
| 镁 Magnesium | 矿物（9 粉） | 橄榄石/菱镁矿（MV） | **MV** | 现有（不变） |
| 琥珀 Amber | 宝石 | 琥珀矿/Thaumcraft | **LV/MV** | 现有（不变） |
| 火石 Firestone | 矿物（9 粉） | 火石矿（LV） | **LV** | 新增 |
| 赛特斯石英 Certus Quartz | 宝石 | 赛特斯石英矿（LV/MV） | **LV** | 新增 |
| 福鲁伊克斯 Fluix | 宝石 | 赛特斯+红石+石英（MV） | **MV** | 新增 |
| 暗钢 Dark Steel | 矿物（9 粉） | 钢+黑曜石粉（EBF，MV） | **MV** | 新增 |
| 不锈钢 Stainless Steel | 矿物（9 粉） | 铬+镍+铁（EBF，MV） | **MV** | 新增 |
| 钕 Neodymium | 矿物（9 粉） | 独居石/氟碳铈矿（HV） | **HV** | 新增 |
| 烈焰粉 Pyrotheum | 矿物（9 粉） | 烈焰粉+红石+萤石（HV） | **HV** | 新增 |
| 凛冰粉 Cryotheum | 矿物（9 粉） | 雪+红石+萤石（HV） | **HV** | 新增 |
| 能量合金 Energetic Alloy | 矿物（9 粉） | 金+红石+萤石（HV） | **HV** | 新增 |
| 振动合金 Vibrant Alloy | 矿物（9 粉） | 能量合金+末影（HV） | **HV** | 新增 |
| 铀 Uranium | 矿物（9 粉） | 铀矿（EV） | **EV** | 新增 |
| 钚 Plutonium | 矿物（9 粉） | 铀处理/聚变（EV/IV） | **EV** | 新增 |
| 钍 Thorium | 矿物（9 粉） | 钍矿（EV） | **EV** | 新增 |
| 铟 Indium | 矿物（9 粉） | 铟矿/闪锌矿副产（EV） | **EV** | 新增 |
| 拉普顿 Lapotron | 矿物（9 粉） | 青金石+能量（EV） | **EV** | 新增 |
| 太阳合金 Sunnarium | 矿物（9 粉） | 太阳合金（HV） | **EV** | 新增 |
| 末影合金 Enderium | 矿物（9 粉） | 末影+锡+银（EV） | **EV** | 新增 |
| 基岩合金 Bedrockium | 矿物（9 粉） | 基岩粉（EV） | **EV** | 新增 |
| 硅岩 Naquadah | 矿物（9 粉） | 硅岩矿（IV） | **IV** | 新增 |
| 量子合金 Quantium | 矿物（9 粉） | 量子矿（IV） | **IV** | 新增 |
| 稀土 Rare Earth | 矿物（9 粉） | 独居石/氟碳铈矿（LuV） | **LuV** | 新增 |
| 铕 Europium | 矿物（9 粉） | 聚变（LuV） | **LuV** | 新增 |
| 三钛 Trinium | 矿物（9 粉） | 三钛矿/聚变（LuV） | **LuV** | 新增 |
| 奥利哈钢 Oriharukon | 矿物（9 粉） | 奥利哈钢（LuV） | **LuV** | 新增 |
| 镥 Lutetium | 矿物（9 粉） | 稀土处理（ZPM） | **ZPM** | 新增 |
| 镅 Americium | 矿物（9 粉） | 聚变/蜂（ZPM） | **ZPM** | 新增 |
| 硅岩? Naquadria | 矿物（9 粉） | 硅岩处理（ZPM） | **ZPM** | 新增 |
| 中子素 Neutronium | 矿物（9 粉） | 聚变（UV） | **UV** | 新增 |
| 宇宙中子素 Cosmic Neutronium | 矿物（9 粉） | 太空（UV） | **UV** | 新增 |
| 凯夫拉 Kevlar | 矿物（9 粉） | 化工（UV） | **UV** | 新增 |
| 无尽催化剂 Infinity Catalyst | 矿物（9 粉） | 无尽线（UEV） | **UEV** | 新增 |
| 无尽 Infinity | 矿物（9 粉） | 无尽线（UEV） | **UEV** | 新增 |

**非 GT 物品（新基类 `ExtraCropBaseBee`）**

| 产物 | 正常获取 | 繁殖电压 | 掉落建议 |
|---|---|---|---|
| 蜂蜡 Beeswax | Forestry 蜂箱/离心机 | **LV** | 1~2 个 |
| 蜂王浆 Royal Jelly | Forestry 蜂箱 | **LV** | 1 个 |
| 花粉 Pollen | Forestry 蜂箱 | **LV** | 1~2 个 |
| 蜂胶 Propolis | Forestry 蜂箱 | **LV** | 1~2 个 |
| 丝线 Silk | Forestry 蜂箱/丝线蜂 | **LV** | 1 个 |
| 橡胶 Rubber | 橡胶树/ExtraBees 橡胶蜂 | **LV** | 1~2 个 |
| 神秘碎片 Thaumic Shards | MagicBees 神秘蜂 | **MV** | 1 个 |
| Salis Mundus | MagicBees 蜂 | **MV** | 1 个 |
| 附魔之滴 Enchanting Drops | MagicBees 蜂 | **MV** | 1 个 |

**可选：太空/行星蜂**（Moon/Mars/Jupiter/Saturn/... 产「行星尘」）：建议不做或放最后（内容大、收益低）。

---

## 4. 现有 addon 重复项重做（27 项）

- **13 气体浆果**：O₂/H₂/N₂/He/Cl/NG/苯 → LV；Ar → IV；Radon/Ne/Xe/Kr → EV；Oganesson → UV。
- **6 流体浆果**：轻燃油/重燃油 → LV；硫化氢/硫酸 → LV；四硝基甲烷/高十六烷值柴油 → HV。
- **8 项不变**：柴油 MV、乙酸 MV、乙烯酮 MV、硝酸 HV、助燃剂 MV、铬 MV、镁 MV、琥珀 LV/MV。
- 父母本改为蜂/花主题（与新增项一致）。

---

## 5. 方案选择

| 方案 | 内容 | 数量 | 版本 |
|---|---|---|---|
| **A（推荐）分步** | 重做 27 + 新增 LV~HV 21 | 48 | 0.0.12 重做；0.0.13 LV~MV；0.0.14 HV~IV；0.0.15 LuV+ |
| **B 只新增** | 新增 44（不动现有） | 44 | 分 4 版 |
| **C 只重做** | 27 项电压/父母本对齐 | 27 | 1 版 |
| **D 最小起步** | 重做 27 + 新增 LV~MV 15 | 42 | 1~2 版 |
| **E 全量** | 重做 27 + 新增 44 | 71 | 分 5 版 |

「新增 LV~MV 15」= 蜂蜜/蜂蜡/蜂王浆/花粉/蜂胶/丝线/橡胶/赛特斯石英/火石/福鲁伊克斯/暗钢/不锈钢/神秘碎片/Salis Mundus/附魔之滴。

---

## 6. 待你拍板

1. **选哪个方案**（A/B/C/D/E，或按附录编号勾选）。
2. **LV 产物**（O₂/H₂/N₂/He/Cl/NG/苯/轻燃油/重燃油/硫化氢/硫酸/蜂蜜等）是**降到 LV**（严格按正常产出），还是**保持 MV（只升不降）**？
3. **重做项的父母本**：改成蜂/花主题，还是保留原父母本只改电压？
4. **固体作物掉落**：GT 材料沿用「矿物 9 粉 / 宝石 75% 粉 + 25% 宝石」；非 GT 物品（蜂蜡等）掉 1 个还是 2 个？
5. **种植土（作物架下方那格方块）**：新增的固体蜂产物作物种在哪种土上——`dirtGrass`（泥土/草方块，普通农场）还是 `stone`（石头，像矿物/石生百合）？（GT 材料作物沿用现有矿物/宝石基类，本身就是 stone + 底土要求；这里问的是非 GT 物品作物，如蜂蜡、蜂王浆、花粉等。底土 = 石头下面那格必须是该材料块，是另一项要求。）
6. **LV/MV 入门项是否放进杂交池**（可随机杂交获得），还是全部 machineOnly？
7. **是否顺带校准现有非蜂作物的电压**（如氯/天然气/苯/氩/氖/氪/氙/氡/奥格、轻/重燃油、化学品等）？

---

## 7. 附录：新增项清单（44 项）

| # | id | 名称 | 形态 | 电压 | 建议父母本 |
|---|---|---|---|---|---|
| 1 | honeyBerry | 蜂蜜浆果 | 浆果 | LV | 糖蔗 SugarCane + 荧光花 Glowflower |
| 2 | beeswax | 蜂蜡作物 | 作物 | LV | 蜂蜜浆果 + 微光叶 Shimmerleaf |
| 3 | royalJelly | 蜂王浆作物 | 作物 | LV | 蜂蜡作物 + 蜂蜜浆果 |
| 4 | pollen | 花粉作物 | 作物 | LV | 蜂蜡作物 + 荧光花 Glowflower |
| 5 | propolis | 蜂胶作物 | 作物 | LV | 蜂蜡作物 + 粘性蔗 StickyCane |
| 6 | silk | 丝线作物 | 作物 | LV | 蜂蜡作物 + 棉花 Cotton |
| 7 | rubber | 橡胶作物 | 作物 | LV | 粘性蔗 StickyCane + 石油浆果 OilBerry |
| 8 | certusQuartz | 赛特斯石英作物 | 宝石 | LV | 石油浆果 OilBerry + 微光叶 Shimmerleaf |
| 9 | firestone | 火石作物 | 矿物 | LV | 煤珠 Cinderpearl + 石油浆果 OilBerry |
| 10 | fluix | 福鲁伊克斯作物 | 宝石 | MV | 赛特斯石英作物 + 星之疣 StarWart |
| 11 | darkSteel | 暗钢作物 | 矿物 | MV | 火石作物 + 尸骨草 Corpseplant |
| 12 | stainlessSteel | 不锈钢作物 | 矿物 | MV | 铬作物 Chrome + 镁作物 Magnesium |
| 13 | thaumicShards | 神秘碎片作物 | 物品 | MV | 魔法豆 ManaBean + 微光叶 Shimmerleaf |
| 14 | salisMundus | Salis Mundus 作物 | 物品 | MV | 神秘碎片作物 + 荧光花 Glowflower |
| 15 | enchantingDrops | 附魔之滴作物 | 物品 | MV | 神秘碎片作物 + 星之疣 StarWart |
| 16 | fluorineBerry | 氟浆果 | 浆果 | HV | 石油浆果 OilBerry + 硫质花 Thiosulfine |
| 17 | pyrotheum | 烈焰粉作物 | 矿物 | HV | 煤珠 Cinderpearl + 硫质花 Thiosulfine |
| 18 | cryotheum | 凛冰粉作物 | 矿物 | HV | 雪铃花 Snowbell + 盐根 SaltyRoot |
| 19 | energeticAlloy | 能量合金作物 | 矿物 | HV | 黄金矿莓 GoldOreBerry + 荧光花 Glowflower |
| 20 | vibrantAlloy | 振动合金作物 | 矿物 | HV | 能量合金作物 + 微光叶 Shimmerleaf |
| 21 | neodymium | 钕作物 | 矿物 | HV | 氟浆果 + 铬作物 Chrome |
| 22 | uranium | 铀作物 | 矿物 | EV | 钕作物 + 硫质花 Thiosulfine |
| 23 | plutonium | 钚作物 | 矿物 | EV | 铀作物 + 煤珠 Cinderpearl |
| 24 | thorium | 钍作物 | 矿物 | EV | 钕作物 + 盐根 SaltyRoot |
| 25 | indium | 铟作物 | 矿物 | EV | 钕作物 + 星之疣 StarWart |
| 26 | lapotron | 拉普顿作物 | 矿物 | EV | 青金石作物 Lazulia + 能量合金作物 |
| 27 | sunnarium | 太阳合金作物 | 矿物 | EV | 能量合金作物 + 荧光花 Glowflower |
| 28 | enderium | 末影合金作物 | 矿物 | EV | 振动合金作物 + 末影花 Enderbloom |
| 29 | bedrockium | 基岩合金作物 | 矿物 | EV | 火石作物 + 尸骨草 Corpseplant |
| 30 | naquadah | 硅岩作物 | 矿物 | IV | 铟作物 + 星之疣 StarWart |
| 31 | quantium | 量子合金作物 | 矿物 | IV | 硅岩作物 + 微光叶 Shimmerleaf |
| 32 | rareEarth | 稀土作物 | 矿物 | LuV | 钕作物 + 硫质花 Thiosulfine |
| 33 | europium | 铕作物 | 矿物 | LuV | 稀土作物 + 星之疣 StarWart |
| 34 | trinium | 三钛作物 | 矿物 | LuV | 稀土作物 + 铟作物 |
| 35 | oriharukon | 奥利哈钢作物 | 矿物 | LuV | 三钛作物 + 振动合金作物 |
| 36 | dragonBloodBerry | 龙血浆果 | 浆果 | UEV | 硫质花 Thiosulfine + 微光叶 Shimmerleaf |
| 37 | lutetium | 镥作物 | 矿物 | ZPM | 稀土作物 + 煤珠 Cinderpearl |
| 38 | americium | 镅作物 | 矿物 | ZPM | 镥作物 + 硫质花 Thiosulfine |
| 39 | naquadria | 硅岩? 作物 | 矿物 | ZPM | 硅岩作物 + 星之疣 StarWart |
| 40 | neutronium | 中子素作物 | 矿物 | UV | 铕作物 + 煤珠 Cinderpearl |
| 41 | cosmicNeutronium | 宇宙中子素作物 | 矿物 | UV | 中子素作物 + 星之疣 StarWart |
| 42 | kevlar | 凯夫拉作物 | 矿物 | UV | 中子素作物 + 微光叶 Shimmerleaf |
| 43 | infinityCatalyst | 无尽催化剂作物 | 矿物 | UEV | 宇宙中子素作物 + 硫质花 Thiosulfine |
| 44 | infinity | 无尽作物 | 矿物 | UEV | 无尽催化剂作物 + 星之疣 StarWart |
