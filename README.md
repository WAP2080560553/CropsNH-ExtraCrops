# CropsNH Extra Crops

> **CropsNH额外作物** — 为 [CropsNH](https://github.com/GTNewHorizons/CropsNH) 补充 135 种作物（安装神秘时代4时另追加源质作物）：7 种宝石、6 种工业矿物、2 种金属、13 种气体浆果、2 种燃油浆果、9 种化学浆果、1 种助燃剂浆果、15 种蜜蜂主题作物、29 种矿物/金属主题作物、13 种神秘时代小麦、14 种电池浆果、6 种硅岩燃料浆果、1 种大型黑叶莲（仅植物魔法）、2 种血魔法浆果（仅血魔法）和 15 种电路板作物（ULV~MAX）。版本亮点：0.4.0 修正 0.3.9 的等级边界，仅 UXV~MAX 电路板作物要求在沙子下方放置纳米芯片组装复合体主机；0.3.8 修复电路板作物（只认 GregTech 电路板，精确掉落并显示种下的电路板，改回 X 形四交叉面渲染）；0.3.7 新增 15 种电路板作物，手持电路板右键作物架种植，需要沙子与下方电路组装机，成熟后收获原电路板（EnderIOAddons 风格 8 阶段贴图生长动画）；0.3.6 鲜血浆果可为血之祭坛补充 1000 LP、LP 浆果可长按右键食用为灵魂网络增加 1000 LP；0.3.5 高辛烷值汽油浆果；0.3.2 源质作物；0.3.0 硅岩燃料浆果；0.2.x 电池浆果与果浆发电机。详见下文与 [发布说明](docs/release-notes)。

[English](#english) | [中文](#中文)

---

## 中文

### 这是什么

CropsNH 是 GTNH 的农业模组，作物长在作物架上，需要特定的土壤和底土才能生长。它自带 181 种作物，但宝石类只覆盖了红宝石、蓝宝石、橄榄石、黄玉系里的少数几个，工业矿物几乎是空白。

这个附属模组补上 135 种（0.3.2 起安装神秘时代4时另有 70 种源质作物，不装则不出现）：

| 类别 | 作物 | 数量 |
|---|---|---|
| 宝石 | 紫水晶、黄玉、蛋白石、翡翠、琥珀、蓝黄玉、钙铝榴石 | 7 |
| 工业矿物 | 硼砂、冰晶石、锂辉石、锂云母、沸石、滑石 | 6 |
| 金属 | 铬、镁 | 2 |
| 气体浆果 | 氧、氢、氯、天然气、苯、氮、氦、氩、氡、氖、氪、氙、奥加涅松 | 13 |
| 燃油浆果 | 轻燃油、重燃油 | 2 |
| 化学浆果 | 柴油、硝酸、乙酸、硫化氢、硫酸、乙烯酮、四硝基甲烷、高十六烷值柴油、高辛烷值汽油 | 9 |
| 助燃剂浆果 | 助燃剂 | 1 |
| 硅岩燃料浆果（0.3.0） | 硅岩燃料浆果 Mk-I、Mk-II、Mk-III、Mk-IV、Mk-V、Mk-VI | 6 |
| 蜜蜂主题（0.0.13） | 蜂蜜浆果；蜂蜡、蜂王浆、花粉、蜂胶、丝缕、橡胶；赛特斯石英、火石、福鲁伊克斯、玄钢、不锈钢；神秘碎片、世界盐、蕴魔液滴 | 15 |
| 矿物/金属主题（0.0.14） | 氟气浆果；炽焱、凛冰、能量合金、振动合金、钕、铀、钚、钍、铟、兰波顿、阳光合金、末影合金、基岩合金、硅岩、量子 | 16 |
| 矿物/金属主题（0.0.15） | 稀土、铕、三元金属、山铜、龙血浆果、镥、镅、超能硅岩、中子素、宇宙中子态素、凯夫拉、无尽催化剂、无尽 | 13 |
| 神秘时代小麦（0.0.16） | 调和小麦、诡异小麦、秘法小麦、神秘小麦、奥术小麦、魅力小麦、附魔小麦、超自然小麦、空灵小麦、炼狱小麦、魔力小麦、复兴小麦、充能小麦 | 13 |
| 电池浆果（0.0.19，0.0.21 起 LV~MAX） | LV电池浆果、MV电池浆果、HV电池浆果、EV电池浆果、IV电池浆果、LuV电池浆果、ZPM电池浆果、UV电池浆果、UHV电池浆果、UEV电池浆果、UIV电池浆果、UMV电池浆果、UXV电池浆果、MAX电池浆果 | 14 |
| 源质作物（0.3.2，仅安装神秘时代4时） | 基础 48 种源质 + 附属/联动模组添加的源质（禁忌魔法 7 种、格雷科技 10 种、神秘时代靴子 2 种、扭曲空间科技 1 种、魔法蜜蜂 1 种、无尽贪婪 1 种，随已装附属与配置变化） | 70 |
| 物品作物（0.3.3） | 大型黑叶莲 | 1 |
| 血魔法浆果（0.3.6，仅安装血魔法时） | 鲜血浆果、LP 浆果 | 2 |
| 电路板作物（0.3.7） | ULV~MAX 电路板作物（15 级） | 15 |

铬和镁的底土需求 CropsNH 本来就注册好了，只是它自己没有任何作物用得上，所以这里直接复用，没有另外造一套。

其中 **12 种作物（除钙铝榴石外的 6 种宝石和 6 种工业矿物）目前只是占位**：作物卡片照常注册，NEI 的作物页里能看到，但没有任何配方，也无法通过杂交或繁殖机获得种子，等以后需要时再加配方与作用。

**0.0.12 重做了全部 27 种有配方的作物**（钙铝榴石、铬、镁、13 种气体浆果、2 种燃油浆果、8 种化学浆果和 1 种助燃剂浆果）：

- 繁殖电压按产物正常获取的电压校准：氧、氢、氯、氮、氦、天然气、苯、轻燃油、重燃油、硫化氢、硫酸降到 **LV**；氩气升到 **IV**；氡、氖、氪、氙升到 **EV**；奥加涅松升到 **UV**；四硝基甲烷、高十六烷值柴油升到 **HV**；柴油、乙酸、乙烯酮、助燃剂保持 **MV**，硝酸保持 **HV**，铬、镁、钙铝榴石保持 **MV**。
- 气体浆果和燃油浆果的父母本改成花主题（见下文表格）；化学浆果和助燃剂浆果沿用原父母本。
- 15 种固体作物（钙铝榴石、铬、镁和 12 种占位作物）的掉落从粉/宝石/粉碎矿改为 **4 个对应材料的叶子**，一个叶子在离心机里（LV，20 秒）产出 **9 个对应材料的粉**。
- LV/MV 的入门浆果（氧气、氢气、氯气、氮气、氦气、天然气、苯、轻燃油、重燃油、硫化氢、硫酸、柴油、乙酸、乙烯酮、助燃剂）与其余气体/燃油/化学浆果一样只走机器繁殖，不进任何杂交池（0.3.1 起取消它们的杂交池注册，仅保留机器配方）。

![作物贴图预览](docs/crop-textures-preview.png)

每种作物四个生长阶段的贴图。15 种作物各自用了基础模组里不同的那张原图当底稿，所以田间一眼就能靠轮廓分辨，不用等长熟看花。

### 气体浆果

十三种气体各有一种浆果。它们不是新设计的作物，而是基础模组石油浆果（oilBerry）的变种：植株长得一样，只是果子里的汁液不同。

| 浆果 | 提取产物 | 时长 | 繁殖电压 | 和其它来源比 |
|---|---|---|---|---|
| 氧气浆果 | 1000 mB 氧气 | 2 秒 | LV | 离心空气或水就能拿氧，浆果只是把产氧搬进农场 |
| 氮气浆果 | 1000 mB 氮气 | 2 秒 | LV | 同上，离心空气直接出氮 |
| 氢气浆果 | 1000 mB 氢气 | 3 秒 | LV | 电解水要化学反应釜和电池，浆果省掉这条线 |
| 氯气浆果 | 1000 mB 氯气 | 4 秒 | LV | 盐水电解还副产钠要处理，所以给了最快的档 |
| 天然气浆果 | 1000 mB 天然气 | 5 秒 | LV | 钻井或蒸馏才有的燃料气 |
| 苯浆果 | 1000 mB 苯 | 8 秒 | LV | 石油蒸馏塔下游好几步的产物，比原料气贵 |
| 氩气浆果 | 1000 mB 氩气 | 10 秒 | IV | 空气分离副产，为一种气建不起那套装置 |
| 氦气浆果 | 1000 mB 氦气 | 12 秒 | LV | 同上，且来源更少 |
| 氡气浆果 | 1000 mB 氡气 | 16 秒 | EV | 核燃料后处理的副产 |
| 氖气浆果 | 1000 mB 氖气 | 18 秒 | EV | 空气分离再往深一档 |
| 氪气浆果 | 1000 mB 氪气 | 20 秒 | EV | 同上 |
| 氙气浆果 | 1000 mB 氙气 | 22 秒 | EV | 同上，量最少的一档 |
| 奥加涅松浆果 | 1000 mB 奥加涅松 | 30 秒 | UV | 人工合成的超重元素，没有天然来源 |

提取配方在流体提取机里，LV，一个浆果换一桶气。全部十三种气体浆果都只走机器繁殖，不进任何杂交池（0.3.1 起 LV 的七种也移出杂交池）；所有十三种都保留了确定的父母组合，知道配方就能在作物繁殖机里直接做。

父母本改成了花主题（石油浆果只留给天然气）。括号里是基础模组里的英文名——CropsNH 没有中文语言文件，游戏里显示的就是这些英文名。

| 浆果 | 父本 | 父本 | 为什么是它 |
|---|---|---|---|
| 氧气浆果 | 睡莲（Water Lily） | 微光叶（Shimmerleaf） | 水，分离出氧 |
| 氢气浆果 | 睡莲（Water Lily） | 荧光小麦（Glowheat） | 热，对应蒸汽重整 |
| 氯气浆果 | 盐根（Salty Root） | 荧光花（Glowflower） | 盐，对应盐水电解 |
| 天然气浆果 | 石油浆果 | 苦力怕草（Creeperweed） | 燃料气来自化石来源 |
| 苯浆果 | 橡树盆景（Bonsai Oak） | 烬珍珠（Cinderpearl） | 干馏来源 |
| 氮气浆果 | 荧光花（Glowflower） | 苔藓（Moss） | 空气分离 |
| 氩气浆果 | 荧光花（Glowflower） | 雪铃花（Snowbell） | 空气分离，冷端 |
| 氦气浆果 | 荧光花（Glowflower） | 星疮（Star Wart） | 不是这个星球上的气 |
| 氪气浆果 | 发光蘑菇（Glowshroom） | 末影花（Enderbloom） | 太空 / 末地气 |
| 氡气浆果 | 尸骨草（Corpseplant） | 烬珍珠（Cinderpearl） | 会发光的放射性气体 |
| 氖气浆果 | 荧光花（Glowflower） | 发光蘑菇（Glowshroom） | 放电管的亮红 |
| 氙气浆果 | 荧光花（Glowflower） | 末影花（Enderbloom） | 氙灯的靛蓝 |
| 奥加涅松浆果 | 星疮（Star Wart） | 太空花（Space Flower） | 合成元素配合成作物 |

种植条件照抄石油浆果：tier 8、1200 tick 成熟、需要石油底土（`oil`，即沙子、砂砾、灵魂沙、油砂的复合底土）。氧气、氢气、氯气三种浆果每次收获 8 个，其余气体浆果每次收获 2 个。唯一不同的是**不限生物群系**：石油浆果只长在炎热贫瘠的地方，因为那是基础模组石油线的产地；气体浆果只要玩家铺好了石油底土，在哪儿都该能种。

![气体浆果贴图预览](docs/berry-textures-preview.png)

每行一种浆果，前四格是四个生长阶段，最后一格是浆果物品。二十五种浆果（13 种气体 + 2 种燃油 + 9 种化学 + 1 种助燃剂）直接沿用石油浆果的像素，只把褐色的果肉换成对应产物的颜色，轮廓、叶片和每一格的明暗都原样保留，所以它们看起来是同一个植株的不同变种，而不是二十五种不相干的植物。

氙和奥加涅松在 BartWorks 里是同一个 RGBA 值，贴图色相被刻意拉开了一点——两种浆果长得一模一样的话，种子分析仪的预览里根本分不出来。

### 燃油浆果

轻燃油和重燃油是石油蒸馏塔出来的两种成品燃油，不是气体，但它们的来源和气体浆果是同一条线，所以这里也用同样的浆果形状：石油浆果的植株，果肉换成燃油的颜色。轻燃油是饱和的金琥珀色，重燃油是深红棕色——这两个最容易被误认成天然气浆果（浅奶油色）或氦气浆果（亮黄），所以色相被刻意推到两头，跟那两种都不挨着。

| 浆果 | 提取产物 | 时长 | 繁殖电压 | 和其它来源比 |
|---|---|---|---|---|
| 轻燃油浆果 | 1000 mB 轻燃油 | 10 秒 | LV | 蒸馏塔中段馏分，下游用途多，是这两种里更贵的 |
| 重燃油浆果 | 1000 mB 重燃油 | 7 秒 | LV | 塔底馏分，便宜，但要脱硫才能用 |

提取仍然是流体提取机、LV、一个浆果换一桶。种植条件也照抄石油浆果：tier 8、1200 tick、石油底土、每次两个，不限生物群系。繁殖电压都是 LV，并且加入了浆果池和石油池，可以靠普通杂交获得；同样保留确定的父母组合。

这两种浆果的杂交配方和气体浆果不一样：它们需要**三个**父母，因为「石油 + 裂化热 + 脱硫剂」这一条链要同时交代原料、裂化步骤和硫化学，两个父母塞不下。

| 浆果 | 父本 | 父本 | 父本 | 为什么是这三个 |
|---|---|---|---|---|
| 轻燃油浆果 | 石油浆果 | 荧光小麦（Glowheat） | 硫质草（Thiosulfine） | 石油经加热裂化，硫质草代表硫的脱除 |
| 重燃油浆果 | 石油浆果 | 苦力怕草（Creeperweed） | 尸骨草（Corpseplant） | 重馏分要更狠的裂化与脱硫 |

三亲本变异在基础模组里本来就存在（比如苦力怕草自己就是三个父母做出来的），繁殖机最低那一档已经有三个输入槽，所以玩家最先造出来的机器就能做。

### 化学浆果

九种化学浆果把气体浆果和燃油浆果接成了一条更深的链：柴油接在轻燃油与重燃油之间，酸类和含硫气体接在氢气/氧气浆果上，乙烯酮和四硝基甲烷再往上搭，高十六烷值柴油（即 GT 里的硝基燃油）之后是高辛烷值汽油（GT 的 High Octane Gasoline），对应 EV 大化反的 20000 mB 普通汽油 + 2000 mB 辛烷 + 6000 mB 一氧化二氮 + 1000 mB 甲苯 + 3000 mB 抗爆剂 → 32000 mB 高辛烷值汽油。它们仍然是石油浆果的植株，只是果肉换了颜色。

| 浆果 | 提取产物 | 时长 | 每次收获 | 底土 | 繁殖电压 |
|---|---|---|---|---|---|
| 柴油浆果 | 1000 mB 柴油 | 12 秒 | 8 个 | 石油（`oil`） | MV |
| 硝酸浆果 | 1000 mB 硝酸 | 18 秒 | 8 个 | 石油（`oil`） | HV |
| 乙酸浆果 | 1000 mB 乙酸 | 14 秒 | 2 个 | 石油（`oil`） | MV |
| 硫化氢浆果 | 1000 mB 硫化氢 | 8 秒 | 2 个 | 石油（`oil`） | LV |
| 硫酸浆果 | 1000 mB 硫酸 | 20 秒 | 8 个 | 石油（`oil`） | LV |
| 乙烯酮浆果 | 1000 mB 乙烯酮 | 24 秒 | 8 个 | 石油（`oil`） | MV |
| 四硝基甲烷浆果 | 1000 mB 四硝基甲烷 | 28 秒 | 8 个 | 石油（`oil`） | HV |
| 高十六烷值柴油浆果 | 1000 mB 高十六烷值柴油（硝基燃油） | 35 秒 | 8 个 | 石油（`oil`） | HV |
| 高辛烷值汽油浆果 | 1000 mB 高辛烷值汽油 | 40 秒 | 8 个 | 石油（`oil`） | EV |

提取配方仍在流体提取机里，LV，一个浆果换一桶；种植条件照抄石油浆果（tier 8、1200 tick、石油底土、不限生物群系），只有上面表中的收获数量不同。

繁殖电压见上表：硝酸浆果、四硝基甲烷浆果和高十六烷值柴油浆果需要 **HV** 繁殖机，高辛烷值汽油浆果需要 **EV** 繁殖机；柴油、乙酸、乙烯酮（MV）和硫化氢、硫酸（LV）同样只走机器繁殖、不进杂交池（0.3.1 起取消它们的杂交池注册）。硝酸浆果的三个气体父本只有 HV 繁殖机放得下；乙酸浆果除了氢气和氧气浆果这两个父本，还需要一份**碳粉**作为繁殖机催化剂。

| 浆果 | 父本 | 父本 | 父本 / 催化剂 |
|---|---|---|---|
| 柴油浆果 | 轻燃油浆果 | 重燃油浆果 | — |
| 硝酸浆果 | 氢气浆果 | 氮气浆果 | 氧气浆果（需 HV） |
| 乙酸浆果 | 氢气浆果 | 氧气浆果 | 碳粉（催化剂） |
| 硫化氢浆果 | 硫质花（Thiosulfine） | 氢气浆果 | — |
| 硫酸浆果 | 氧气浆果 | 硫化氢浆果 | — |
| 乙烯酮浆果 | 硫酸浆果 | 乙酸浆果 | — |
| 四硝基甲烷浆果 | 乙烯酮浆果 | 硝酸浆果 | — |
| 高十六烷值柴油浆果 | 四硝基甲烷浆果 | 柴油浆果 | — |
| 高辛烷值汽油浆果 | 氮气浆果 | 氧气浆果 | 20 个汽油单元 + 2 个辛烷单元 + 1 个甲苯单元 + 3 个抗爆剂单元（催化剂） |

高辛烷值汽油浆果的繁殖配方尽量贴近大化反配方：五个流体输入里，一氧化二氮（6000 mB）用氮气浆果 + 氧气浆果两个父本代表，其余四个液体按 1 个单元 = 1000 mB 换成对应格雷科技单元的精确用量（20 个普通汽油单元 = 20000 mB、2 个辛烷单元 = 2000 mB、1 个甲苯单元 = 1000 mB、3 个抗爆剂单元 = 3000 mB），分别占 EV 繁殖机的四个催化剂槽并被消耗；电路 24 只是配方选择器，和其他浆果变异一样不放进繁殖配方。

### 助燃剂浆果

助燃剂（Combustion Promoter）是 GTNH 里用大化反做的发电机助燃添加剂：2 个硝石粉（或硝酸钠粉）+ 1000 mB 液氧 + 1000 mB 二氧化氮，MV 大化反，200 tick，电路板 16，产出 500 mB（用双氧水时产出 2000 mB）。助燃剂浆果沿用前面化学浆果的写法：石油浆果的植株，果肉换成鲜绿色。

| 浆果 | 提取产物 | 时长 | 每次收获 | 底土 | 繁殖电压 |
|---|---|---|---|---|---|
| 助燃剂浆果 | 1000 mB 助燃剂 | 22 秒 | 8 个 | 石油（`oil`） | MV |

提取配方仍在流体提取机里，LV，一个浆果换一桶；种植条件照抄石油浆果（tier 8、1200 tick、石油底土、不限生物群系）。繁殖电压 MV，加入了浆果池和烈焰池（`BERRY`、`FIERY`），可以靠普通杂交获得；同样保留确定的父母组合。

| 浆果 | 父本 | 父本 | 催化剂 |
|---|---|---|---|
| 助燃剂浆果 | 氧气浆果 | 氮气浆果 | 2 个硝石粉或 2 个硝酸钠粉（二选一） |

配方里的液氧和二氧化氮直接复用已有的氧气浆果种子与氮气浆果种子，不再为它们另加配方；硝石（硝石粉/硝酸钠粉）和乙酸浆果用的碳粉一样，作为繁殖机催化剂。

### 硅岩燃料浆果（0.3.0）

六种硅岩燃料浆果对应 GoodGenerator 的六级硅岩基流体燃料（Mk-I ~ Mk-VI）。它们仍是石油浆果的植株，果肉换成各级燃料的颜色（紫、品红、靛蓝、青、墨绿、金）。Mk-I 由轻/重硅岩燃料在 LuV 聚变合成，Mk-II 由 Mk-I 在 UHV 大化反加硅岩气、下界之星粉与电磁通量粉制得，Mk-III ~ Mk-VI 则在压缩硅岩燃料精炼厂里逐级精炼，需要极不稳定硅岩粉、高密度铀/钚、龙晶粉、镤、无尽粉、三钛粉等原料。因此浆果的繁殖电压按各级配方的电压定，父母本也按这条加工链逐级搭出来。

| 浆果 | 提取产物 | 时长 | 繁殖电压 | 作物等级 | 父本 | 父本 | 催化剂 |
|---|---|---|---|---|---|---|---|
| 硅岩燃料浆果 Mk-I | 1000 mB 硅岩基流体燃料 Mk-I | 60 秒 | LuV | 14 | 轻燃油浆果 | 重燃油浆果 | 硅岩粉 |
| 硅岩燃料浆果 Mk-II | 1000 mB 硅岩基流体燃料 Mk-II | 70 秒 | UHV | 20 | Mk-I 浆果 | 天然气浆果 | 下界之星粉或电磁通量粉 |
| 硅岩燃料浆果 Mk-III | 1000 mB 硅岩基流体燃料 Mk-III | 80 秒 | UHV | 20 | Mk-II 浆果 | 硅岩 | 4 个极不稳定硅岩粉 |
| 硅岩燃料浆果 Mk-IV | 1000 mB 硅岩基流体燃料 Mk-IV | 100 秒 | UMV | 26 | Mk-III 浆果 | 超能硅岩 | 27 个极不稳定硅岩粉 |
| 硅岩燃料浆果 Mk-V | 1000 mB 硅岩基流体燃料 Mk-V | 160 秒 | UMV | 26 | Mk-IV 浆果 | 无尽 | 无尽粉 |
| 硅岩燃料浆果 Mk-VI | 1000 mB 硅岩基流体燃料 Mk-VI | 240 秒 | UXV | 28 | Mk-V 浆果 | 宇宙中子态素 | 三钛粉 |

提取配方仍在流体提取机里，LV，一个浆果换一桶，时长取各级燃料在通用硅岩燃料引擎里的燃烧时长（60/70/80/100/160/240 tick）。种植条件照抄石油浆果（tier 8、1200 tick、石油底土、每次 2 个、不限生物群系）。六种全部只走繁殖机确定性配方，不进杂交池；催化剂与配方里真实消耗的原料对应，且不消耗。

### 源质作物（0.3.2，仅安装神秘时代4时）

安装神秘时代4（Thaumcraft）时，本模组会在所有模组初始化完成后读取其运行时源质注册表（`Aspect.aspects`），为每一个存在的源质注册一种源质作物：基础 48 种（六种基础源质与四十二种复合源质），以及当前 GTNH 里由附属和联动模组添加的源质（禁忌魔法 7 种、格雷科技 10 种、神秘时代靴子 2 种、扭曲空间科技 1 种、魔法蜜蜂 1 种、无尽贪婪 1 种）。未安装神秘时代4时，这些作物、物品和贴图完全不会注册，也不会有任何配方。

- **植株与种子**：源质作物沿用浆果类作物的生长条件（石油底土、tier 8、1200 tick、每次收获 2 个源质浆果、繁殖机默认 MV）；植株贴图使用基础模组的荧光菇（glowshroom）五个生长阶段，按源质的 RGB 颜色染色；种子沿用孢子（spore）形状，由源质颜色着色，物品贴图为荧光菇的染色图标。
- **炼金炉与魔导透镜**：每个源质浆果都通过 `ThaumcraftApi.registerObjectTag` 注册了 1 点对应源质的物品源质，放进神秘时代的炼金炉（Alchemical Furnace）可烧出 1 点对应源质；魔导透镜扫描源质浆果会显示它含有的源质。
- **繁殖**：全部只走作物繁殖机的确定性配方，不进杂交池。复合源质的父母就是它的两个组成源质（例如风源质 + 火源质 → 光源质）；六种基础源质使用固定组合（见下表）。如果某个源质的父母本在当前环境里没有注册（比如缺少某个基础模组作物），会自动退回到可用的基础作物组合，不会出现无配方的情况。

| 基础源质 | 父母本 | 父母本 |
|---|---|---|
| 风（Aer） | 微光叶（Shimmerleaf） | 荧光花（Glowflower） |
| 地（Terra） | 盖亚疣（Gaia Wart） | 石百合（Stone Lily） |
| 火（Ignis） | 余烬珍珠（Cinderpearl） | 烈焰芦苇（Blazereed） |
| 水（Aqua） | 睡莲（Water Lily） | 盐根（Salty Root） |
| 秩序（Ordo） | 神秘矿石浆果（Thaumium Ore Berry） | 神秘锭矿石浆果（Thauminite Ore Berry） |
| 混沌（Perditio） | 虚空矿石浆果（Void Ore Berry） | 死灵花（Necrobloom） |

### 大型黑叶莲（0.3.3）

新增 1 种物品作物“大型黑叶莲”（仅安装植物魔法时注册与显示）：

- **杂交**：睡莲（Water Lily）+ 滨菊（Oxeye Daisy）的确定性杂交，同时加入黑色突变池（`black`），允许普通杂交；确定性与杂交池两条路都可用。
- **生长**：与睡莲相同——tier 2、600 tick、耕地（farmland）、花形种子（flower）、3 个生长阶段；植株贴图使用基础模组睡莲的 3 个生长阶段，花朵按植物魔法黑莲花的暗靛色调色板染色并保留绿色莲叶；物品贴图使用原版睡莲纹理并染成同样的黑莲花色。
- **收获**：每次掉落 2 个不可放置的“大型黑叶莲”物品（`item.cropsnhextra.largeBlackLotus`），并可用 1 个该物品作为种子复制催化剂。
- **分解**：1 个大型黑叶莲无序合成 2 个植物魔法黑莲花（`Botania:blackLotus`，meta 0）；未安装植物魔法时不注册该配方。

### 血魔法浆果（0.3.6，仅安装血魔法时）

新增 2 种血魔法主题浆果作物，仅在安装血魔法（Blood Magic，`AWWayofTime`）时注册与显示；植株沿用石油浆果的贴图，果肉分别染成红宝石色与亮洋红色。两种作物都是 tier 8、1200 tick、石油底土（`oil`）、每次收获 2 个、机器繁殖电压 MV，且只有机器繁殖配方、不进杂交池：

| 浆果 | 产物 | 繁殖电压 | 父母本 |
|---|---|---|---|
| 鲜血浆果 | 2 个鲜血浆果 | MV | 死灵花（Necrobloom）+ 盖亚之疣（Gaia Wart） |
| LP 浆果 | 2 个 LP 浆果 | MV | 鲜血浆果 + 星之疣（Star Wart） |

- **鲜血浆果**：在血之祭坛附近（水平 2 格、下方 2 格到上方 1 格）使用，为祭坛主储罐补充 1000 LP（`fillMainTank`）；只有祭坛实际接受了血液才会消耗 1 个浆果，距离太远或祭坛已满时不消耗。
- **LP 浆果**：长按右键食用（原版食物动作），每颗为玩家的灵魂网络增加 1000 LP（`addCurrentEssenceToMaximum`）。它不是食物，不恢复饥饿值或饱和度，也不受 Hunger Overhaul / Spice of Life 影响；每吃下一颗，下一颗的食用时间增加 16 tick（0.8 秒），上限 600 tick（30 秒）。

### 电路板作物（0.3.7）

新增 15 种电路板作物（`circuitBoardULV` ~ `circuitBoardMAX`），对应 ULV ~ MAX 全部电压等级。它们不用种子种：手持受支持的电路板物品直接右键作物架，就会把这块电路板种下去。作物偏好：tier 8、1200 tick 成熟、仅沙子（`sand`，原版普通沙子/红沙）、炎热/贫瘠（HOT + WASTELAND）生物群系。

- **可种植的电路板**：GregTech 各电压等级的电路板（按 `circuitPrimitive` ~ `circuitTranscendent` 矿辞识别，例如 ULV 的原始电路板、LV 的基础电子电路板、MV 的优质电子电路板/集成逻辑电路板等）。0.3.8 起不再接受 DreamCraft 的通用电路板（`CircuitULV` ~ `CircuitMAX`）。
- **电路组装机 / 纳米芯片组装复合体**：作物架正下方第 2 格（沙子下面）必须是格雷科技电路组装机，且组装机电压等级不低于电路板等级。例如 MV 电路组装机可种 MV、LV、ULV 电路板，HV 可种 HV 及以下；由于没有 ULV 电路组装机，ULV 电路板至少需要 LV 电路组装机。0.4.0 修正了等级边界：UMV 仍有单方块电路组装机，只有 UXV、MAX 两档没有单方块电路组装机，改为要求沙子下方是纳米芯片组装复合体主机（Nanochip Assembly Complex controller）；UMV 及以下仍用电路组装机。所需机器不足时无法种植并提示，生长与收获也会被阻止；NEI 的底土列表会显示可用的机器。
- **收获**：成熟后收获掉落 1–2 个**种植时放下的那块电路板**（精确物品，例如种下优质电子电路板就掉优质电子电路板），不是固定代表物品。种植的电路板保存在作物额外数据中，随存档保存并同步到客户端。
- **无配方**：不可合成种子、不可杂交、不可机器繁殖；种子生成机、作物繁殖机、基因提取机、基因合成机均无配方，通用种子不会出现在 NEI 或创造模式物品栏。
- **生长动画**：参考 EnderIOAddons 电容作物，采用 8 个生长阶段和 6 张阶段贴图：阶段 0–2 共用小号 `stage0`，阶段 3–7 依次使用 `stage1`~`stage5` 逐级长大；`stage1`~`stage5` 带 `.mcmeta` 发光/粒子动画，不再渲染种下的物品图标。0.3.8 改回 `PlantRenderShape.X` 的四交叉面渲染，不再使用默认的 `Hash` 多面摆动形状。
- **贴图**：每种等级有 6 张按 GT 电压颜色着色的 16×16 阶段贴图（`stage0` 静态，`stage1`~`stage5` 为带 `.mcmeta` 的纵向动画条，由 `tools/make_circuit_board_textures.py` 生成）。

### 蜜蜂主题作物（0.0.13）

按蜜蜂育种章节的产物新增 15 种 LV~MV 作物：1 种浆果（蜂蜜浆果）和 14 种固体/物品作物。全部走确定性机器繁殖，不进杂交池；其中 LV/MV 入门作物也保留了确定性父母组合。

| 作物 | 类型 | 产物 | 繁殖电压 | 父母本 | 基础收获 |
|---|---|---|---|---|---|
| 蜂蜜浆果 | 浆果 | 1000 mB 蜂蜜（`for.honey`） | LV | 甘蔗（SugarCane）+ 微光叶（Shimmerleaf） | 2 个 |
| 蜂蜡 | 物品 | Forestry 蜂蜡 | LV | 蜂蜜浆果 + 微光叶 | 2 个 |
| 蜂王浆 | 物品 | Forestry 蜂王浆 | LV | 蜂蜜浆果 + 蜂蜡 | 2 个 |
| 花粉 | 物品 | Forestry 花粉（meta 0） | LV | 蜂蜡 + 荧光花 | 2 个 |
| 蜂胶 | 物品 | Forestry 蜂胶（meta 0） | LV | 蜂蜡 + 粘性蔗 | 2 个 |
| 丝缕 | 物品 | Forestry 丝缕（`craftingMaterial` meta 2） | LV | 蜂蜡 + 棉花 | 2 个 |
| 橡胶 | 物品 | IC2 橡胶 | LV | 粘性蔗 + 石油浆果 | 2 个 |
| 赛特斯石英 | 宝石 | 赛特斯石英叶 → 离心 9 粉 | LV | 石油浆果 + 微光叶 | 4 叶 |
| 火石 | 矿物 | 火石叶 → 离心 9 粉 | LV | 烬珍珠 + 石油浆果 | 4 叶 |
| 福鲁伊克斯 | 宝石 | 福鲁伊克斯叶 → 离心 9 粉 | MV | 赛特斯石英 + 星疮 | 4 叶 |
| 玄钢 | 矿物 | 玄钢叶 → 离心 9 粉 | MV | 火石 + 尸骨草 | 4 叶 |
| 不锈钢 | 矿物 | 不锈钢叶 → 离心 9 粉 | MV | 铬 + 镁 | 4 叶 |
| 神秘碎片 | 物品 | 7 种神秘碎片（风/火/水/地/秩序/混沌/平衡），每种概率均分，平均每次收获 2 个 | MV | 魔法豆 + 微光叶 | 2 个（平均） |
| 世界盐 | 物品 | 神秘时代世界盐（`ItemResource` meta 14） | MV | 神秘碎片 + 荧光花 | 2 个 |
| 蕴魔液滴 | 物品 | 魔法蜜蜂蕴魔液滴（`drop` meta 0） | MV | 神秘碎片 + 星疮 | 2 个 |

蜂蜜浆果是石油浆果的变种，果肉改成蜂蜜金色，流体提取机 LV、6 秒换 1000 mB 蜂蜜，种植条件照抄石油浆果（tier 8、1200 tick、石油底土），并加入浆果池与食用池（`BERRY`、`EDIBLE`）可普通杂交。物品作物生长在泥土/草方块（`dirtGrass`）上，种子生成机的复制催化剂为产物自身（1 个）。5 种新固体作物沿用 0.0.12 的规则：掉落 4 个对应材料叶子，叶子在离心机里（LV，20 秒）1 个换 9 个粉；新增 5 个叶子变体（meta 75–79，贴图沿用白钨叶轮廓、颜色为对应 GT 粉颜色，福鲁伊克斯取 GT 默认白色）与 5 种新底土（赛特斯石英、火石、福鲁伊克斯、玄钢、不锈钢）。物品通过注册名解析（Forestry、IC2、Thaumcraft、MagicBees），不增加编译期依赖。

### 矿物与金属主题作物（0.0.14）

按矿物与金属冶炼的电压（HV~IV）新增 16 种作物：1 种浆果（氟气浆果）和 15 种固体/物品作物。全部走确定性机器繁殖，不进杂交池。

| 作物 | 类型 | 产物 | 繁殖电压 | 父母本 | 基础收获 |
|---|---|---|---|---|---|
| 氟气浆果 | 浆果 | 1000 mB 氟（`Fluorine`） | HV | 石油浆果 + 硫代磺酸浆果（Thiosulfine） | 2 个 |
| 炽焱 | 矿物 | 炽焱叶 → 离心 9 粉 | HV | 烬珍珠 + 硫代磺酸浆果 | 4 叶 |
| 凛冰 | 矿物 | 凛冰叶 → 离心 9 粉 | HV | 雪铃花（Snowbell）+ 盐根 | 4 叶 |
| 能量合金 | 矿物 | 能量合金叶 → 离心 9 粉 | HV | 金矿莓（Gold Ore Berry）+ 荧光花 | 4 叶 |
| 振动合金 | 矿物 | 振动合金叶 → 离心 9 粉 | HV | 能量合金 + 微光叶 | 4 叶 |
| 钕 | 矿物 | 钕叶 → 离心 9 粉 | HV | 氟气浆果 + 铬 | 4 叶 |
| 铀 | 矿物 | 铀叶 → 离心 9 粉 | EV | 钕 + 硫代磺酸浆果 | 4 叶 |
| 钚 | 矿物 | 钚叶 → 离心 9 粉 | EV | 铀 + 烬珍珠 | 4 叶 |
| 钍 | 矿物 | 钍叶 → 离心 9 粉 | EV | 钕 + 盐根 | 4 叶 |
| 铟 | 矿物 | 铟叶 → 离心 9 粉 | EV | 钕 + 星疮 | 4 叶 |
| 兰波顿 | 物品 | IC2 兰波顿水晶（`itemBatLamaCrystal`） | EV | 蓝晶石（Lazulia）+ 能量合金 | 2 个 |
| 阳光合金 | 矿物 | 阳光合金叶 → 离心 9 粉 | EV | 能量合金 + 荧光花 | 4 叶 |
| 末影合金 | 矿物 | 末影合金叶 → 离心 9 粉 | EV | 振动合金 + 末影花（Enderbloom） | 4 叶 |
| 基岩合金 | 矿物 | 基岩合金叶 → 离心 9 粉 | IV | 火石 + 末影花 | 4 叶 |
| 硅岩 | 矿物 | 硅岩叶 → 离心 9 粉 | IV | 铟 + 星疮 | 4 叶 |
| 量子 | 矿物 | 量子叶 → 离心 9 粉 | IV | 硅岩 + 微光叶 | 4 叶 |

氟气浆果是石油浆果的变种，流体提取机 HV、24 秒换 1000 mB 氟，种植条件照抄石油浆果（tier 8、1200 tick、石油底土）。14 种矿物/金属作物掉落 4 个对应材料叶子（离心机 LV、20 秒，1 叶 → 9 粉），兰波顿种在泥土/草方块上并掉落 2 个兰波顿水晶。新增 15 个叶子变体（meta 80–94：氟气浆果叶与 14 个材料叶，贴图沿用白钨叶轮廓、颜色为对应 GT 粉颜色）与 10 种新底土（钕、铀、钚、钍、铟、阳光合金、末影合金、基岩合金、硅岩、量子）；炽焱、凛冰、能量合金、振动合金没有方块形态，因此不要求底土，直接长在石头土上。生长周期：HV 8 级 1600 tick、EV 10 级 1800 tick、IV 12 级 2000 tick。

### 矿物与金属主题作物（0.0.15）

按矿物与金属冶炼的电压（LuV~UEV）新增 13 种作物：1 种浆果（龙血浆果）和 12 种矿物作物。全部走确定性机器繁殖，不进杂交池。

| 作物 | 类型 | 产物 | 繁殖电压 | 父母本 | 基础收获 |
|---|---|---|---|---|---|
| 稀土 | 矿物 | 稀土叶 → 离心 9 粉 | LuV | 钕 + 硫代磺酸浆果（Thiosulfine） | 4 叶 |
| 铕 | 矿物 | 铕叶 → 离心 9 粉 | LuV | 稀土 + 星疮 | 4 叶 |
| 三元金属 | 矿物 | 三元金属叶 → 离心 9 粉 | LuV | 稀土 + 铟 | 4 叶 |
| 山铜 | 矿物 | 山铜叶 → 离心 9 粉 | LuV | 三元金属 + 振动合金 | 4 叶 |
| 龙血浆果 | 浆果 | 1000 mB 龙血（`potion.dragonblood`） | UEV | 硫代磺酸浆果 + 微光叶 | 2 个 |
| 镥 | 矿物 | 镥叶 → 离心 9 粉 | ZPM | 稀土 + 烬珍珠 | 4 叶 |
| 镅 | 矿物 | 镅叶 → 离心 9 粉 | ZPM | 镥 + 硫代磺酸浆果 | 4 叶 |
| 超能硅岩 | 矿物 | 超能硅岩叶 → 离心 9 粉 | ZPM | 硅岩 + 星疮 | 4 叶 |
| 中子素 | 矿物 | 中子素叶 → 离心 9 粉 | UV | 铕 + 烬珍珠 | 4 叶 |
| 宇宙中子态素 | 矿物 | 宇宙中子态素叶 → 离心 9 粉 | UV | 中子素 + 星疮 | 4 叶 |
| 凯夫拉 | 矿物 | 凯夫拉叶 → 离心 9 粉 | UV | 中子素 + 微光叶 | 4 叶 |
| 无尽催化剂 | 矿物 | 无尽催化剂叶 → 离心 9 粉 | UEV | 宇宙中子态素 + 硫代磺酸浆果 | 4 叶 |
| 无尽 | 矿物 | 无尽叶 → 离心 9 粉 | UEV | 无尽催化剂 + 星疮 | 4 叶 |

龙血浆果是石油浆果的变种，流体提取机 40 秒换 1000 mB 龙血，种植条件照抄石油浆果（tier 22、3000 tick、石油底土）；12 种矿物作物掉落 4 个对应材料叶子（离心机 LV、20 秒，1 叶 → 9 粉）。新增 13 个叶子变体（meta 95–107：龙血浆果叶与 12 个材料叶，贴图沿用白钨叶轮廓）与 9 种新底土（铕、三元金属、山铜、镥、镅、超能硅岩、中子素、宇宙中子态素、无尽催化剂）；稀土、凯夫拉、无尽没有方块形态，因此不要求底土，直接长在石头土上。生长周期：LuV 14 级 2200 tick、ZPM 16 级 2400 tick、UV 18 级 2600 tick、UEV 22 级 3000 tick。

### 神秘时代小麦作物（0.0.16）

参照神秘时代（Thaumcraft）与魔法蜜蜂（MagicBees）的神奇蜜蜂，新增 13 种小麦类作物（种在耕地上，不要求底土）：充能小麦及其 12 种前置小麦。全部走确定性机器繁殖，不进杂交池；配方电压从 HV 到 LuV。0.0.17 修复了 0.0.16 因 MagicBees 的 modid 大小写写错（`magicbees`）导致所有小麦都无掉落的问题，并按需求重写了产物：每种小麦基础掉落 2 个原版小麦，神秘粒/灵宝粒为 GT 的 Thaumium/Ichorium 粒，魔法花粉为 MagicBees 的花粉（meta 0）。

| 作物 | 产物 | 繁殖电压 | 父母本 | 特殊需求 |
|---|---|---|---|---|
| 调和小麦 | 小麦 ×2 + 6 种元始要素魔豆各 16.66% | HV | 小麦 + 魔豆 | 无 |
| 诡异小麦 | 小麦 ×2 + 微光叶 ×2 | HV | 小麦 + 微光叶 | 无 |
| 秘法小麦 | 小麦 ×2 + 魔力蜜蜡 ×2 | HV | 小麦 + 诡异小麦 | 无 |
| 神秘小麦 | 小麦 ×2 + 神秘粒 ×2 | HV | 诡异小麦 + 秘法小麦 | 无 |
| 奥术小麦 | 小麦 ×2 + 蕴魔液滴 ×2 | EV | 秘法小麦 + 神秘小麦 | 月相：娥眉月 ~ 盈凸月 |
| 魅力小麦 | 小麦 ×2 + 灵宝粒 ×2（10%） | EV | 小麦 + 诡异小麦 | 无 |
| 附魔小麦 | 小麦 ×2 + 灵宝粒 ×4（10%）+ 神秘粒 ×6（50%） | EV | 诡异小麦 + 魅力小麦 | 无 |
| 超自然小麦 | 小麦 ×2 + 灵宝粒 ×6（10%）+ 魔法花粉 ×1 | EV | 魅力小麦 + 附魔小麦 | 月相：亏凸月 ~ 残月 |
| 空灵小麦 | 小麦 ×2 + 灵宝粒 ×8（30%）+ 神秘粒 ×9（70%） | IV | 奥术小麦 + 超自然小麦 | 无 |
| 炼狱小麦 | 小麦 ×2 + 地狱岩/烈焰粉/恶魂之泪各 20% | IV | 烬珍珠 + 烈焰芦苇 | 无（收获时会伤害实体） |
| 魔力小麦 | 小麦 ×2 + 智慧液滴 ×2 | LuV | 空灵小麦 + 炼狱小麦 | 月相：上弦月 ~ 下弦月；生长时 75 格内需有神秘时代灵气节点 |
| 复兴小麦 | 小麦 ×2 + 智慧液滴 ×8 | LuV | 调和小麦 + 魔力小麦 | 杂交时 25 格内需有灵气节点；生长时给 16 格内最近的灵气节点补充要素 |
| 充能小麦 | 小麦 ×2 | LuV | 魔力小麦 + 复兴小麦 | 月相：仅满月；生长时给 8 格内的灵气节点随机增加要素 |

- **充能小麦**：效果与魔法蜜蜂的充能蜂（Empowering）相同，生长时对附近的灵气节点随机增加要素（概率跳过、最多 256 点，仿照 MagicBees 的 `NodeHelper.growNodeInRange`），因此必须靠近灵气节点种植才有意义；它的前置作物依次为：调和小麦 → 诡异小麦 → 秘法小麦 → 神秘小麦 → 奥术小麦 / 魅力小麦 → 附魔小麦 → 超自然小麦 → 空灵小麦 → 炼狱小麦 → 魔力小麦 → 复兴小麦 → 充能小麦。
- **节点需求**：神秘时代通过反射调用（`thaumcraft.api.nodes.INode`、`thaumcraft.api.aspects.AspectList`、`Aspect.aspects`），不新增编译期依赖；未安装神秘时代时节点需求自动失效（`ThaumcraftCompat.isAvailable()` 为 false），不会崩游戏。
- **月相**：使用原版 `World#getMoonPhase()`（0=满月、1=亏凸月、2=下弦月、3=残月、4=新月、5=娥眉月、6=上弦月、7=盈凸月），支持跨新月环绕区间。
- **贴图**：13 种小麦各用 4 阶段贴图（由 `tools/make_textures.py` 用未使用过的 donor 作物改色生成），`docs/crop-textures-preview.png` 更新为 96 种作物预览。

### 电池浆果作物（0.0.19，0.0.21 改为分级土壤与分级产物）

0.0.21 起：ULV 电池浆果移除，LV 电池浆果继承其配方（蜂蜜浆果 + 小麦，在 LV 培育机里用 LV 锂电池作催化剂）；现在共有 14 种电池浆果（LV~MAX）。0.2.9 起电池浆果种在普通泥土/草方块上（作物架可正常放置），但泥土下方一格（即作物架下方第 2 格）必须放同电压等级的 GregTech 电池箱（`batteryBoxLV` ~ `batteryBoxMAX`）才能生长。每次收获基础掉 2 个对应等级的电池浆果（`item.cropsnh:materialLeaf.<name>`），并按电池箱格子边长与电压等级缩放；电池浆果可流体提取为 1000 mB 对应电压颜色的电池浆果汁（`fluid.cropsnhextra.batteryBerryJuice.<tier>`），2 个电池浆果可在离心机中离心为 1 个对应电压颜色的电力固态方块（`item.cropsnhextra.electricSolid.<tier>.name`，石头方块图标染色、不可放置）。配方 EU/t 为该作物等级的 `TierEU.RECIPE_<tier>`：LV 为 30 EU/t，可由蒸汽离心机等蒸汽多方块执行；MV 及以上需要对应电压等级的机器。全部走确定性机器繁殖、不进杂交池。

| 作物 | 产物（基础每次收获 2 个） | 种子生成机复制催化剂 | 培育机等级 | 父母本 |
|---|---|---|---|---|
| LV电池浆果 | LV电池浆果（`item.cropsnh:materialLeaf.lvBatteryBerry`） | 小型电池外壳（`Battery_Hull_LV`） | LV | 蜂蜜浆果 + 小麦 |
| MV电池浆果 | MV电池浆果（`item.cropsnh:materialLeaf.mvBatteryBerry`） | 中型电池外壳（`Battery_Hull_MV`） | MV | LV电池浆果 + 小麦 |
| HV电池浆果 | HV电池浆果（`item.cropsnh:materialLeaf.hvBatteryBerry`） | 大型电池外壳（`Battery_Hull_HV`） | HV | MV电池浆果 + 小麦 |
| EV电池浆果 | EV电池浆果（`item.cropsnh:materialLeaf.evBatteryBerry`） | 小型阳光合金电池（空）（`BatteryHull_EV`） | EV | HV电池浆果 + 小麦 |
| IV电池浆果 | IV电池浆果（`item.cropsnh:materialLeaf.ivBatteryBerry`） | 中型阳光合金电池（空）（`BatteryHull_IV`） | IV | EV电池浆果 + 小麦 |
| LuV电池浆果 | LuV电池浆果（`item.cropsnh:materialLeaf.luvBatteryBerry`） | 大型阳光合金电池（空）（`BatteryHull_LuV`） | LuV | IV电池浆果 + 小麦 |
| ZPM电池浆果 | ZPM电池浆果（`item.cropsnh:materialLeaf.zpmBatteryBerry`） | 中型硅岩电池（空）（`BatteryHull_ZPM`） | ZPM | LuV电池浆果 + 小麦 |
| UV电池浆果 | UV电池浆果（`item.cropsnh:materialLeaf.uvBatteryBerry`） | 大型硅岩电池（空）（`BatteryHull_UV`） | UV | ZPM电池浆果 + 小麦 |
| UHV电池浆果 | UHV电池浆果（`item.cropsnh:materialLeaf.uhvBatteryBerry`） | 小型中子电池（空）（`BatteryHull_UHV`） | UHV | UV电池浆果 + 小麦 |
| UEV电池浆果 | UEV电池浆果（`item.cropsnh:materialLeaf.uevBatteryBerry`） | 中型中子电池（空）（`BatteryHull_UEV`） | UEV | UHV电池浆果 + 小麦 |
| UIV电池浆果 | UIV电池浆果（`item.cropsnh:materialLeaf.uivBatteryBerry`） | 大型中子电池（空）（`BatteryHull_UIV`） | UIV | UEV电池浆果 + 小麦 |
| UMV电池浆果 | UMV电池浆果（`item.cropsnh:materialLeaf.umvBatteryBerry`） | 中型等离子电池（空）（`BatteryHull_UMV`） | UMV | UIV电池浆果 + 小麦 |
| UXV电池浆果 | UXV电池浆果（`item.cropsnh:materialLeaf.uxvBatteryBerry`） | 大型等离子电池（空）（`BatteryHull_UxV`） | UMV（封顶） | UMV电池浆果 + 小麦 |
| MAX电池浆果 | MAX电池浆果（`item.cropsnh:materialLeaf.maxBatteryBerry`） | 大型等离子电池（空）（`BatteryHull_UxV`） | UMV（封顶） | UXV电池浆果 + 小麦 |

- **种植**：0.2.9 起种在普通泥土/草方块上（作物架可正常放在泥土/草方块上）；泥土下方一格必须是对应电压等级的 GT 电池缓冲箱（1x1/2x2/3x3/4x4 均可），否则不能生长。无电池箱或等级不对时 NEI 会提示所需的电池箱。
- **产量**：每种电池浆果每次收获基础掉 2 个对应等级的电池浆果；按泥土下方电池箱的格子边长（1x1 ×1、2x2 ×2、3x3 ×3、4x4 ×4）和电池箱电压等级（LV ×1.1，每升一级 +10%，MAX ×2.4）相乘。例如 4x4 的 EV 电池箱（×4 × ×1.4）平均每次收获 11.2 个 EV 电池浆果。
- **培育**：LV 电池浆果 = 蜂蜜浆果 + 小麦，在 LV 培育机里用 LV 锂电池作催化剂；之后每一级 = 上一级电池浆果 + 小麦，在对应电压的培育机里用对应电压的电池作催化剂。UXV 与 MAX 封顶在 UMV 培育机。
- **复制种子**：种子生成机的复制催化剂是该电压等级的空电池外壳/空电池（LV~HV 为电池外壳，EV 及以上为空的阳光合金/硅岩/中子/等离子电池，MAX 复用 UXV 空电池），不带 NBT、任何状态都能匹配。培育机用的电池催化剂带 NBT 通配，充过电的电池也能用。基础模组的种子生成机没有按作物限制机器等级，因此低电压种子生成机也能跑高电压种子的复制（只是会过载变慢），真正的门槛是催化剂本身。
- **电池浆果汁与电力固态方块**：1 个电池浆果流体提取为 1000 mB 对应等级的电池浆果汁（EU/t 为该等级 `TierEU.RECIPE_<tier>`，20 秒）；2 个电池浆果离心为 1 个对应等级的电力固态方块（同样 EU/t，20 秒；0.2.4 起电力固态方块只保留 LV~IV 五种，LuV 及以上的离心配方已移除）。流体与物品颜色取 GT 电压等级颜色，配方在 NEI 可查。
- **植物电池发电机（单方块，0.2.4）**：LV~IV 五级单方块（`MTEBasicGenerator`，沿用内燃发电机的贴图与 GUI，每级独立燃料配方图，NEI 可查），只燃烧本级电池浆果汁（1 mB = 20 × V[tier] EU）或本级电力固态方块（1 个 = 40,000 × V[tier] EU），再乘机器效率：LV 200%、MV 160%、HV 120%、EV 80%、IV 40%（0.2.2 的 UHV~MAX 内爆压缩机式多方块已删除）。0.2.9 起物品工具提示实时显示当前等级效率，不再使用生成语言文件中缓存的旧 100% 条目。
- **单方块发电机合成配方（0.2.8）**：LV~IV 五台单方块植物电池发电机各有一份工作台配方，取 GT 单方块柴油发电机（`PCP / EME / GWG`）与单方块蒸汽涡轮（`PCP / RMR / EWE`）配方的中点——顶行保留柴油机的活塞与电路，中行保留蒸汽轮机的转子并夹住机壳，底行保留两者共有的电动机与线缆，去掉柴油机的齿轮与蒸汽轮机的管道；材料按 GT 自身等级递进：LV~HV 沿用蒸汽轮机 / 柴油发电机配方（锡 / 青铜 / 钢转子，锡 / 任意铜 / 金线缆），EV、IV 沿用燃气轮机配方（钛 / 钨钢转子，铝 / 钨线缆）。
- **果浆涡轮（多方块，0.2.4；0.2.5 起每类只保留一台）**：抄自 GT 的三款蒸汽涡轮（结构、贴图、GUI、转子/松紧模式沿用），只认本涡轮电压范围内的电池浆果汁（其它流体直接忽略/排空），转子效率比原版高 25%；输出电压受所燃烧果汁等级限制——每个动力仓等级必须 ≥ 涡轮最低等级且 ≤ 本刻燃烧果汁的最低等级（高等级果汁向下兼容，低等级果汁只允许同级输出），否则停机并提示；同一时间只能输入一种果汁（电池浆果汁、过热果浆汁、普通果浆汁都算），存在多种果汁时停机并在主机 GUI 提示「存在多种果汁无法工作，请清理多余果汁后用软锤重启」；每类一台：
  - 特大果浆涡轮 HV~LuV（抄特大蒸汽涡轮 `MTEXLTurbineSteam`）：可烧 HV~LuV 任意等级果汁，每 mB 果汁 0.5 EU × 效率系数 × 转子效率 × 1.25；也可烧特大高压果浆涡轮产出的普通果浆汁（按最高等级 LuV 计算输出上限）；工作时每 160 mB 果汁产出 1 mB 普通水；
  - 特大高压果浆涡轮 ZPM~UEV（抄特大高压蒸汽涡轮 `MTEXLTurbineHPSteam`）：可烧 ZPM~UEV 任意等级果汁，每 mB 果汁 1 EU × 效率系数 × 转子效率 × 1.25，另可输入新增的过热果浆汁（`fluid.cropsnhextra.superheatedFruitJuice`，按最高等级 UEV 计算输出上限）；工作时按 1:1 产出普通果浆汁（`fluid.cropsnhextra.normalFruitJuice`，HV~LuV 涡轮可烧）；
  - 大型超临界果浆涡轮 UIV~MAX（抄大型超临界蒸汽涡轮 `MTELargeTurbineSCSteam`）：可烧 UIV~MAX 任意等级果汁，每 mB 果汁 1 EU × 效率系数 × 转子效率 × 1.25，并把等量果汁产出为过热果浆汁（1 mB 果汁 → 1 mB 过热果浆汁）。
- **果浆涡轮组装机配方（0.2.7）**：三台果浆涡轮各复制其原版父类蒸汽涡轮的组装机配方，并在输入中额外加入 1 个石油浆果；时长、电压、电路配置与熔融金属保持不变：特大果浆涡轮 = 特大蒸汽涡轮配方（`ItemList.SteamTurbine` + INCOLOY-DS 板 8/螺丝 16/齿轮 4 + EV 电路 8 + 石油浆果，配置电路 18，钛熔融 1152 mB，1200 tick，`TierEU.RECIPE_EV`）；特大高压果浆涡轮 = 特大高压蒸汽涡轮配方（`ItemList.HPSteamTurbine` + INCONEL-625 板 8/螺丝 16/齿轮 4 + IV 电路 8 + 石油浆果，配置电路 18，钨钢熔融 1152 mB，1200 tick，`TierEU.RECIPE_IV`）；大型超临界果浆涡轮 = 大型超临界蒸汽涡轮配方（marM200 板 2 + marCeM200 齿轮 2 + incoloy903 大型管道 2 + LuV 电路 2 + `ItemList.Hull_IV` + 石油浆果，300 tick，`TierEU.RECIPE_HV`）。
- **贴图**：沿用石油浆果的植株轮廓，果肉使用 GT 电压等级颜色（LV 深绿、MV 金、HV 黄、EV 深灰、IV 蓝、LuV 粉紫、ZPM 青、UV 深绿、UHV 深红、UEV 深紫、UIV 深蓝、UMV 红、UXV 深红、MAX 白）；GT 给 LV/UV、UHV/UXV 两对等级相同的颜色，这两对用不同明度区分。电池浆果是独立的 materialLeaf 物品，物品贴图也由 `tools/make_berry_textures.py` 按同样的等级色生成，并经 `tools/check_berry_contrast.py` 校准到与其它所有浆果至少相距 50；电力固态方块（LV~IV 5 个）的贴图由 `tools/make_electric_solid_textures.py` 用原版石头贴图投影成等轴测石头方块图标（顶面/左面/右面按原版方块物品渲染明暗着色），再按等级颜色染色生成。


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

- **种**：作物种子和其它 CropsNH 种子一样，种在作物架上，需要石头土（`stone`）和对应的底土方块；钙铝榴石的底土也改成了石头。46 种固体作物（原 15 种 + 0.0.13 的 5 种 + 0.0.14 的 14 种 + 0.0.15 的 12 种）每次收获 4 个对应材料的叶子，叶子在离心机里（LV，20 秒）1 个换 9 个粉；0.0.13 的物品作物种在泥土/草方块上，每次收获 2 个对应物品（神秘碎片为 7 种均分、平均 2 个）；0.0.14 的氟气浆果流体提取 HV、24 秒换 1000 mB 氟，0.0.14 的物品作物兰波顿种在泥土/草方块上、每次收获 2 个兰波顿水晶；0.0.15 的龙血浆果流体提取 40 秒换 1000 mB 龙血。0.0.16 的 13 种小麦作物种在耕地上（farmland），不要求底土；魔力小麦生长时 75 格内需有灵气节点，复兴小麦杂交时 25 格内需有节点、生长时给 16 格内的节点补充要素，充能小麦生长时给 8 格内的节点随机增加要素。0.0.18 起，GT 电池箱（Battery Buffer）与 ProjectRed 电池盒（Battery Box）也可以放置作物架且不会被踩踏；0.0.21 起电池箱按电压等级分为独立的土壤列表（`batteryBoxLV` ~ `batteryBoxMAX`），每级电池浆果只能种在同级电池箱上（ProjectRed 电池盒不再作为土壤），产量按电池箱的格子边长与电压等级缩放；电池浆果可提取为电池浆果汁、2 个浆果可离心为 1 个电力固态方块（LV 配方 30 EU/t，蒸汽离心机等蒸汽多方块可执行）。
- **电路板作物**：0.3.7 起，手持电路板直接右键作物架即可种下（需要沙子），沙子下方必须有电压等级不低于该电路板的电路组装机（0.4.0 起 UXV 及以上改为需要纳米芯片组装复合体主机）；成熟后收获 1–2 个种植时的原电路板，WAILA 也显示种下的精确电路板。0.3.8 起只接受 GregTech 电路板（不再接受 DreamCraft 通用电路板）。它们没有种子配方、无法杂交，也不参与任何机器繁殖配方。
- **杂交**：钙铝榴石在成瘾物池（`ADDICTIVE`），铬、镁在矿物池和金属池里；LV/MV 的 15 种入门浆果（氧气、氢气、氯气、氮气、氦气、天然气、苯、轻燃油、重燃油、硫化氢、硫酸、柴油、乙酸、乙烯酮、助燃剂）只走机器繁殖，不进任何杂交池（0.3.1 起取消其杂交池注册）。其余 12 种宝石/工业矿物作物（紫水晶、黄玉、蛋白石、翡翠、琥珀、蓝黄玉、硼砂、冰晶石、锂辉石、锂云母、沸石、滑石）目前没有任何配方，也不进任何杂交池，玩家无法获得，只在 NEI 的作物页里显示。
- **确定性变异**：有配方的作物都有一条确定的父母组合，知道配方就能在作物繁殖机里直接做。钙铝榴石的父母是铝矿莓（Aluminium Ore Berry）与尸骨草（Corpseplant）；气体浆果和燃油浆果的父母本已改成花主题（见上文表格），化学浆果和助燃剂浆果沿用原父母本。燃油浆果和硝酸浆果是三亲本配方，乙酸浆果需要碳粉作催化剂，助燃剂浆果需要硝石粉或硝酸钠粉作催化剂。全部气体、燃油、化学与助燃剂浆果都**只有**机器繁殖这一条路。0.0.13 的 15 种蜜蜂主题作物、0.0.14 的 16 种、0.0.15 的 13 种矿物/金属主题作物与 0.0.16 的 13 种神秘时代小麦作物同样只走确定性机器繁殖（不进杂交池），父母本见上表。
- **机器**：种子生成机、作物繁殖机、基因提取机、作物合成机四种机器认有配方的作物（原有 27 种 + 0.0.13 的 15 种 + 0.0.14 的 16 种 + 0.0.15 的 13 种 + 0.0.16 的 13 种 + 0.0.21 的 14 种，共 98 种），NEI 里能查到完整配方；那 12 种占位作物不会出现在这些机器的配方里。46 个叶子离心配方（1 叶 → 9 粉，LV，20 秒）、14 个电池浆果汁流体提取配方与 5 个电力固态方块离心配方（LV~IV）同样能在 NEI 查到。

### 版本号

`0.0.1-GTNH` ~ `0.0.21-GTNH` 为历史版本。自下一次发布起改用进位规则：版本号形如 `0.<中位>.<末位>`，末位从 0 到 9，逢 9 进 1 到中位（`0.0.1`~`0.0.9` → `0.1.0`~`0.1.9` → `0.2.0`~`0.2.9` → …）。按此规则现有 `0.0.21-GTNH` 相当于 `0.2.1`，`0.2.2-GTNH` ~ `0.4.0-GTNH` 已发布，之后 `0.4.1` … 依次类推；jar 名字和 release 标签始终与版本号一致。

### 许可

MITNC-1.0（MIT + NO CLAUDE），见 [LICENSE](LICENSE) 与 [the-shop/mitnc](https://github.com/the-shop/mitnc)。这是基于 MIT 的源码可用（source-available）许可：除 Anthropic, PBC 及其关联方、代理与自动化系统外，任何人都可以自由使用、修改、合并、发布、分发、再许可和销售；Anthropic 被明确排除，所有文本与数据挖掘权利均予保留。这个模组只调用 CropsNH 的公开 API，没有复制它的源码；CropsNH 本身仍为 LGPL-3.0。

---

## English

### What this is

CropsNH is GTNH's farming mod: crops grow on crop sticks and need the right soil and sub-soil. It ships 181 crops, but its gem coverage is thin and its industrial minerals are almost absent.

This addon adds 135 more (plus one aspect crop per Thaumcraft aspect when Thaumcraft is installed, 70 in the current GTNH pack):

| Kind | Crops | Count |
|---|---|---|
| Gems | Amethyst, Topaz, Opal, Jade, Amber, Blue Topaz, Grossular | 7 |
| Industrial minerals | Borax, Cryolite, Spodumene, Lepidolite, Zeolite, Talc | 6 |
| Metals | Chrome, Magnesium | 2 |
| Gas berries | Oxygen, Hydrogen, Chlorine, Natural Gas, Benzene, Nitrogen, Helium, Argon, Radon, Neon, Krypton, Xenon, Oganesson | 13 |
| Fuel berries | Light Fuel, Heavy Fuel | 2 |
| Chemical berries | Diesel, Nitric Acid, Acetic Acid, Hydric Sulfide, Sulfuric Acid, Ethenone, Tetranitromethane, High Cetane Diesel, High Octane Gasoline | 9 |
| Combustion promoter berry | Combustion Promoter | 1 |
| Naquadah fuel berries (0.3.0) | Naquadah Fuel Berry Mk-I, Mk-II, Mk-III, Mk-IV, Mk-V, Mk-VI | 6 |
| Bee themed (0.0.13) | Honey Berry; Beeswax, Royal Jelly, Pollen, Propolis, Silk, Rubber; Certus Quartz, Firestone, Fluix, Dark Steel, Stainless Steel; Thaumic Shards, Salis Mundus, Enchanting Drops | 15 |
| Mineral and metal themed (0.0.14) | Fluorine Berry; Pyrotheum, Cryotheum, Energetic Alloy, Vibrant Alloy, Neodymium, Uranium, Plutonium, Thorium, Indium, Lapotron, Sunnarium, Enderium, Bedrockium, Naquadah, Quantium | 16 |
| Mineral and metal themed (0.0.15) | Rare Earth, Europium, Trinium, Oriharukon, Dragon Blood Berry, Lutetium, Americium, Naquadria, Neutronium, Cosmic Neutronium, Kevlar, Infinity Catalyst, Infinity | 13 |
| Thaumcraft wheat (0.0.16) | Attuned Wheat, Eldritch Wheat, Esoteric Wheat, Mysterious Wheat, Arcane Wheat, Charmed Wheat, Enchanted Wheat, Supernatural Wheat, Ethereal Wheat, Infernal Wheat, Vis Wheat, Rejuvenating Wheat, Empowering Wheat | 13 |
| Battery berries (0.0.19, LV~MAX since 0.0.21) | LV Battery Berry, MV Battery Berry, HV Battery Berry, EV Battery Berry, IV Battery Berry, LuV Battery Berry, ZPM Battery Berry, UV Battery Berry, UHV Battery Berry, UEV Battery Berry, UIV Battery Berry, UMV Battery Berry, UXV Battery Berry, MAX Battery Berry | 14 |
| Aspect crops (0.3.2, only with Thaumcraft) | The 48 base aspects plus aspects added by addons and integrations (Forbidden Magic 7, GregTech 10, Thaumic Boots 2, TwistSpaceTechnology 1, MagicBees 1, Avaritia 1; varies with the installed addons and config) | 70 |
| Item crop (0.3.3) | Large Black Lotus | 1 |
| Blood Magic berries (0.3.6, only with Blood Magic) | Blood Berry, LP Berry | 2 |
| Circuit board crops (0.3.7) | ULV~MAX Circuit Board Crops (15 tiers) | 15 |

Chrome and magnesium are the two sub-soils CropsNH registers but never uses, so the addon reuses them instead of inventing new ones.

Twelve of these **are placeholders for now**: the 6 gems other than grossular and the 6 industrial minerals still register their crop cards and show up on NEI's crop pages, but they have no recipes and no way to obtain a seed (no mutation pool, no deterministic mutation) until recipes are added later.

**0.0.12 reworks all 27 crops that have recipes** (grossular, chrome, magnesium, the 13 gas berries, the 2 fuel berries, the 8 chemical berries and the combustion promoter berry):

- The breeder voltage is calibrated to the tier the product is normally made at: oxygen, hydrogen, chlorine, nitrogen, helium, natural gas, benzene, light fuel, heavy fuel, hydric sulfide and sulfuric acid drop to **LV**; argon rises to **IV**; radon, neon, krypton and xenon rise to **EV**; oganesson rises to **UV**; tetranitromethane and high cetane diesel rise to **HV**; diesel, acetic acid, ethenone and combustion promoter stay **MV**, nitric acid stays **HV**, and chrome, magnesium and grossular stay **MV**.
- The parents of the gas and fuel berries are now flower-themed (see the tables below); the chemical berries and the combustion promoter berry keep their original parents.
- All 15 solid crops (grossular, chrome, magnesium and the 12 placeholders) now drop **4 material leaves** instead of dust, gems or crushed ore. One leaf centrifuges (LV, 20 s) into **9 dust** of the same material.
- The LV and MV entry berries (oxygen, hydrogen, chlorine, nitrogen, helium, natural gas, benzene, light fuel, heavy fuel, hydric sulfide, sulfuric acid, diesel, acetic acid, ethenone and combustion promoter) are machine-only and stay out of every mutation pool, like the rest of the gas, fuel and chemical berries (0.3.1 removed their pool registrations).

![Crop texture preview](docs/crop-textures-preview.png)

Four growth stages per crop. Each of the 15 is drawn from a different base mod sprite, so the crops are distinguishable by silhouette in the field, not only by flower colour once they mature.

### Gas berries

Thirteen gases each get a berry. They are not new plants: they are variants of the base mod's oil berry, the same plant with different juice in the fruit.

| Berry | Extracts | Time | Breeder | Compared to the alternative |
|---|---|---|---|---|
| Oxygen Berry | 1000 mB oxygen | 2 s | LV | Centrifuging air or water already gives oxygen; the berry moves it into the farm |
| Nitrogen Berry | 1000 mB nitrogen | 2 s | LV | Same, air centrifugation gives nitrogen directly |
| Hydrogen Berry | 1000 mB hydrogen | 3 s | LV | Water electrolysis needs a chemical reactor and cells; the berry skips that line |
| Chlorine Berry | 1000 mB chlorine | 4 s | LV | Salt water electrolysis also produces sodium to deal with, so this gets the fastest time |
| Natural Gas Berry | 1000 mB natural gas | 5 s | LV | A fuel gas you otherwise drill or distill for |
| Benzene Berry | 1000 mB benzene | 8 s | LV | Several steps down the oil distillation tower, so it costs more than the raw fuel |
| Argon Berry | 1000 mB argon | 10 s | IV | An air-separation by-product; nobody builds that plant for one gas |
| Helium Berry | 1000 mB helium | 12 s | LV | Same, and scarcer |
| Radon Berry | 1000 mB radon | 16 s | EV | A nuclear reprocessing by-product |
| Neon Berry | 1000 mB neon | 18 s | EV | The same air separation, one tier further in |
| Krypton Berry | 1000 mB krypton | 20 s | EV | Same |
| Xenon Berry | 1000 mB xenon | 22 s | EV | Same, and the scarcest of that group |
| Oganesson Berry | 1000 mB oganesson | 30 s | UV | A synthetic superheavy with no natural source at all |

The recipe is a single fluid extraction: one berry in, one bucket of gas out, LV. All thirteen gas berries are machine-only and join no mutation pool (0.3.1 removed the pool registrations of the seven LV ones); every one keeps its deterministic parent pair, so a player who knows the recipe can still build them directly in the crop breeder.

The parents are flower-themed now (the oil berry is kept only for natural gas).

| Berry | Parent | Parent | Why that one |
|---|---|---|---|
| Oxygen Berry | Water Lily | Shimmerleaf | Water, which oxygen is separated out of |
| Hydrogen Berry | Water Lily | Glowheat | Heat, standing in for steam reforming |
| Chlorine Berry | Salty Root | Glowflower | Salt, standing in for brine electrolysis |
| Natural Gas Berry | Oil Berry | Creeperweed | The fuel gases come from fossil sources |
| Benzene Berry | Bonsai Oak | Cinderpearl | Same, from the pyrolitic side |
| Nitrogen Berry | Glowflower | Moss | Air separation |
| Argon Berry | Glowflower | Snowbell | Air separation, the cold end |
| Helium Berry | Glowflower | Star Wart | Not of this planet |
| Krypton Berry | Glowshroom | Enderbloom | Space / End gas |
| Radon Berry | Corpseplant | Cinderpearl | The glowing, radioactive end of the set |
| Neon Berry | Glowflower | Glowshroom | The bright red of a discharge tube |
| Xenon Berry | Glowflower | Enderbloom | The indigo of a xenon lamp |
| Oganesson Berry | Star Wart | Space Flower | The synthetic element gets the synthetic crop |

Growing conditions are copied from the oil berry: tier 8, 1200 ticks to mature, the oil sub-soil (the compound of sand, gravel, soul sand and oil sands). The oxygen, hydrogen and chlorine berries drop 8 berries per harvest; the other gas berries drop 2. The one thing not copied is the biome restriction: the oil berry is limited to hot, barren biomes because that is where the base mod's oil line lives, while the gas berries grow anywhere a player has laid down the oil sub-soil.

![Gas berry texture preview](docs/berry-textures-preview.png)

One berry per row: four growth stages, then the berry item. All twenty-six (13 gases, 2 fuels, 9 chemicals, the combustion promoter and honey) reuse the oil berry's pixels exactly, re-colouring only its brown flesh to the product's own colour; the outline, the foliage and each pixel's own shading are kept, so they read as variants of one plant rather than twenty-six unrelated crops.

Xenon and oganesson share one RGBA triple in BartWorks, so their berry hues are pulled apart on purpose: two berries drawn identically would be indistinguishable in a seed analyzer's preview.

### Fuel berries

Light fuel and heavy fuel are the two products of the oil distillation tower that a player actually burns. They are liquids, not gases, but they come off the same line as the gas berries, so they get the same berry shape: the oil berry's plant with the flesh re-coloured to the fuel. Light fuel is a saturated golden amber and heavy fuel a dark red-brown; those two are the colours most at risk of reading as natural gas (pale cream) or helium (bright yellow), so the hues are pushed to opposite ends and clear of both.

| Berry | Extracts | Time | Breeder | Compared to the alternative |
|---|---|---|---|---|
| Light Fuel Berry | 1000 mB light fuel | 10 s | LV | A mid-tower cut with the widest downstream use, so it is the dearer of the two |
| Heavy Fuel Berry | 1000 mB heavy fuel | 7 s | LV | The bottom cut: cheap, but it has to be desulphurised first |

The recipe is again one fluid extraction, LV, one berry per bucket, and the growing conditions are the oil berry's: tier 8, 1200 ticks, the oil sub-soil, two berries per harvest, no biome restriction. Both use an LV breeder, stay machine-only and join no mutation pool (0.3.1 removed their pool registrations), and keep their deterministic parent pairs.

The mutations differ from the gas berries': these take **three** parents, because the chain "oil plus cracking heat plus a desulphuriser" has to encode the feedstock, the cracking step and the sulphur chemistry at once, and two parents cannot carry all three.

| Berry | Parent | Parent | Parent | Why those three |
|---|---|---|---|---|
| Light Fuel Berry | Oil Berry | Glowheat | Thiosulfine | Oil cracked with heat, with thiosulfine standing for the sulphur that comes out |
| Heavy Fuel Berry | Oil Berry | Creeperweed | Corpseplant | The heavy cut takes a harsher cracking and desulphurisation |

Three-parent mutations already exist in the base mod (creeperweed itself is built from three), and even the cheapest crop breeder has three input slots, so a player can make these in the first breeder they build.

### Chemical berries

Nine chemical berries extend the chain the fuel berries started: diesel sits between light and heavy fuel, the acids and the sulphur gas hang off the hydrogen and oxygen berries, ethenone and tetranitromethane build on those, high cetane diesel (GregTech's nitro fuel) follows, and the chain ends at high octane gasoline (GregTech's High Octane Gasoline), mirroring the EV large chemical reactor recipe: 20000 mB regular gasoline + 2000 mB octane + 6000 mB nitrous oxide + 1000 mB toluene + 3000 mB anti-knock agent -> 32000 mB high octane gasoline. They are still the oil berry's plant with different fruit.

| Berry | Extracts | Time | Per harvest | Sub-soil | Breeder |
|---|---|---|---|---|---|
| Diesel Berry | 1000 mB diesel | 12 s | 8 | Oil (`oil`) | MV |
| Nitric Acid Berry | 1000 mB nitric acid | 18 s | 8 | Oil (`oil`) | HV |
| Acetic Acid Berry | 1000 mB acetic acid | 14 s | 2 | Oil (`oil`) | MV |
| Hydric Sulfide Berry | 1000 mB hydric sulfide | 8 s | 2 | Oil (`oil`) | LV |
| Sulfuric Acid Berry | 1000 mB sulfuric acid | 20 s | 8 | Oil (`oil`) | LV |
| Ethenone Berry | 1000 mB ethenone | 24 s | 8 | Oil (`oil`) | MV |
| Tetranitromethane Berry | 1000 mB tetranitromethane | 28 s | 8 | Oil (`oil`) | HV |
| High Cetane Diesel Berry | 1000 mB high cetane diesel (nitro fuel) | 35 s | 8 | Oil (`oil`) | HV |
| High Octane Gasoline Berry | 1000 mB high octane gasoline | 40 s | 8 | Oil (`oil`) | EV |

The recipe is again one LV fluid extraction per berry, and the growing conditions are the oil berry's (tier 8, 1200 ticks, oil sub-soil, no biome restriction); only the harvest counts in the table differ.

The breeder tiers are in the table: the nitric acid, tetranitromethane and high cetane diesel berries need an **HV** breeder, and the high octane gasoline berry needs an **EV** breeder; the diesel, acetic acid and ethenone (MV) and hydric sulfide and sulfuric acid (LV) berries also stay machine-only and join no mutation pool (0.3.1 removed their pool registrations). The nitric acid berry takes three gas parents that only an HV breeder can hold, and the acetic acid berry needs a **dust of carbon** as its breeding catalyst on top of its hydrogen and oxygen parents.

| Berry | Parent | Parent | Third parent / catalyst |
|---|---|---|---|
| Diesel Berry | Light Fuel Berry | Heavy Fuel Berry | — |
| Nitric Acid Berry | Hydrogen Berry | Nitrogen Berry | Oxygen Berry (HV) |
| Acetic Acid Berry | Hydrogen Berry | Oxygen Berry | Carbon dust (catalyst) |
| Hydric Sulfide Berry | Thiosulfine | Hydrogen Berry | — |
| Sulfuric Acid Berry | Oxygen Berry | Hydric Sulfide Berry | — |
| Ethenone Berry | Sulfuric Acid Berry | Acetic Acid Berry | — |
| Tetranitromethane Berry | Ethenone Berry | Nitric Acid Berry | — |
| High Cetane Diesel Berry | Tetranitromethane Berry | Diesel Berry | — |
| High Octane Gasoline Berry | Nitrogen Berry | Oxygen Berry | 20 cells of regular gasoline + 2 cells of octane + 1 cell of toluene + 3 cells of anti-knock agent (catalysts) |

The high octane gasoline berry keeps its breeding recipe as close to the large chemical reactor recipe as the breeder allows: of the five fluid inputs, nitrous oxide (6000 mB) is represented by the nitrogen and oxygen berry parents, and the other four liquids are supplied in exact cell amounts (1 cell = 1000 mB: 20 cells of regular gasoline = 20000 mB, 2 cells of octane = 2000 mB, 1 cell of toluene = 1000 mB and 3 cells of anti-knock agent = 3000 mB), each in its own EV-breeder catalyst slot and consumed; circuit 24 is only a recipe selector and is left out of the breeding recipe, as with every other berry.

### Combustion promoter berry

Combustion Promoter is the generator additive GTNH brews in the large chemical reactor: 2 dusts of saltpeter (or sodium nitrate) + 1000 mB liquid oxygen + 1000 mB nitrogen dioxide, MV large chemical reactor, 200 ticks, circuit 16, yielding 500 mB (2000 mB with the hydrogen peroxide recipe). The combustion promoter berry follows the chemical berries: the oil berry's plant with bright green flesh.

| Berry | Extracts | Time | Per harvest | Sub-soil | Breeder |
|---|---|---|---|---|---|
| Combustion Promoter Berry | 1000 mB combustion promoter | 22 s | 8 | Oil (`oil`) | MV |

The recipe is one LV fluid extraction per berry and the oil berry's growing conditions (tier 8, 1200 ticks, oil sub-soil, no biome restriction). It uses an MV breeder, stays machine-only and joins no mutation pool (0.3.1 removed its pool registration), and keeps its deterministic parent pair.

| Berry | Parent | Parent | Catalyst |
|---|---|---|---|
| Combustion Promoter Berry | Oxygen Berry | Nitrogen Berry | 2 dusts of saltpeter or 2 dusts of sodium nitrate (either works) |

The liquid oxygen and nitrogen dioxide of the pack recipe reuse the existing oxygen berry and nitrogen berry seeds, so no separate recipe is added for them; the nitrate is supplied as a breeding catalyst, the same way the acetic acid berry takes carbon dust.

### Naquadah fuel berries (0.3.0)

The six naquadah fuel berries cover GoodGenerator's six grades of naquadah-based liquid fuel (Mk-I .. Mk-VI). They are still the oil berry's plant, with the flesh recoloured to each grade's colour (violet, magenta, indigo, cyan, teal, gold). Mk-I is fused from light and heavy fuel at LuV, Mk-II is made from Mk-I in the UHV large chemical reactor with naquadah gas, nether star dust and electrum flux dust, and Mk-III .. Mk-VI are refined one grade at a time in the Naquadah Fuel Refinery from extremely unstable naquadah dust, high-density uranium/plutonium, draconium, praseodymium, infinity dust and tritanium dust. The breeder voltages follow the recipe tiers, and the parents follow the same processing chain.

| Berry | Extracts | Time | Breeder | Crop tier | Parent | Parent | Catalyst |
|---|---|---|---|---|---|---|---|
| Naquadah Fuel Berry Mk-I | 1000 mB Naquadah-Based Liquid Fuel Mk-I | 60 s | LuV | 14 | Light Fuel Berry | Heavy Fuel Berry | Naquadah dust |
| Naquadah Fuel Berry Mk-II | 1000 mB Naquadah-Based Liquid Fuel Mk-II | 70 s | UHV | 20 | Mk-I Berry | Natural Gas Berry | Nether Star dust or Electrum Flux dust |
| Naquadah Fuel Berry Mk-III | 1000 mB Naquadah-Based Liquid Fuel Mk-III | 80 s | UHV | 20 | Mk-II Berry | Naquadah | 4 Extremely Unstable Naquadah dust |
| Naquadah Fuel Berry Mk-IV | 1000 mB Naquadah-Based Liquid Fuel Mk-IV | 100 s | UMV | 26 | Mk-III Berry | Naquadria | 27 Extremely Unstable Naquadah dust |
| Naquadah Fuel Berry Mk-V | 1000 mB Naquadah-Based Liquid Fuel Mk-V | 160 s | UMV | 26 | Mk-IV Berry | Infinity | Infinity dust |
| Naquadah Fuel Berry Mk-VI | 1000 mB Naquadah-Based Liquid Fuel Mk-VI | 240 s | UXV | 28 | Mk-V Berry | Cosmic Neutronium | Tritanium dust |

The recipe is still one LV fluid extraction per berry, yielding a full bucket; the durations follow the burn time each grade gets in the Naquadah Fuel Engine (60/70/80/100/160/240 ticks). Growing conditions are the oil berry's (tier 8, 1200 ticks, oil sub-soil, 2 per harvest, no biome restriction). All six are machine-only and stay out of the mutation pools; each catalyst mirrors a feedstock actually used by that grade's recipe and is not consumed.

### Aspect crops (0.3.2, only with Thaumcraft)

When Thaumcraft is installed, this addon reads Thaumcraft's runtime aspect registry (`Aspect.aspects`) after all mods have initialised and registers one aspect crop for every aspect that exists: the 48 base aspects (six primals and forty-two compounds) plus the aspects added by addons and cross-mod integrations in the current GTNH pack (Forbidden Magic 7, GregTech 10, Thaumic Boots 2, TwistSpaceTechnology 1, MagicBees 1, Avaritia 1). Without Thaumcraft these crops, items and sprites are not registered at all and no recipes exist.

- **Plant and seeds**: aspect crops keep the berry growing conditions (oil sub-soil, tier 8, 1200 ticks, 2 aspect berries per harvest, breeder tier MV). The plant sprites are the base mod's glowshroom mushroom across its five growth stages, recoloured to the aspect's RGB colour; the seed keeps the spore shape and is tinted with the aspect colour, and the berry's item sprite is the recoloured glowshroom icon.
- **Alchemical Furnace and Thaumometer**: every aspect berry is tagged through `ThaumcraftApi.registerObjectTag` with one point of its aspect, so the Alchemical Furnace burns it into 1 point of that aspect's essentia and the Thaumometer shows the aspect when scanning it.
- **Breeding**: every aspect crop has a deterministic crop-breeder recipe and joins no mutation pool. A compound aspect's parents are its two component aspects (e.g. Air + Fire -> Light); the six primals use fixed pairs (table below). If a parent crop is not registered in the current environment (for example a missing base-mod crop), the recipe falls back to an available base crop pair, so no aspect is left without a recipe.

| Primal aspect | Parent | Parent |
|---|---|---|
| Aer (Air) | Shimmerleaf | Glowflower |
| Terra (Earth) | Gaia Wart | Stone Lily |
| Ignis (Fire) | Cinderpearl | Blazereed |
| Aqua (Water) | Water Lily | Salty Root |
| Ordo (Order) | Thaumium Ore Berry | Thauminite Ore Berry |
| Perditio (Entropy) | Void Ore Berry | Necrobloom |

### Large Black Lotus (0.3.3)

One new item crop, the large black lotus (registered and shown only when Botania is installed):

- **Breeding**: a deterministic Water Lily + Oxeye Daisy mutation, and it also joins the black mutation pool (`black`), so normal crossbreeding is allowed alongside the deterministic recipe.
- **Growth**: same as the water lily — tier 2, 600 ticks, farmland, flower seed shape, 3 growth stages. The plant sprites are the base mod's water lily stages with the flower recoloured to Botania's black lotus dark indigo palette (the green lily pad is kept); the item icon is the vanilla waterlily texture recoloured to the same palette.
- **Harvest**: drops 2 unplaceable large black lotus items (`item.cropsnhextra.largeBlackLotus`) per harvest, and one of them is the seed duplication catalyst.
- **Breakdown**: one large black lotus shapeless-crafts into 2 Botania black lotuses (`Botania:blackLotus`, meta 0); the recipe is skipped when Botania is not installed.

### Blood Magic berries (0.3.6, only with Blood Magic)

Two new Blood Magic themed berry crops, registered and shown only when Blood Magic (`AWWayofTime`) is installed. The plants reuse the oil berry sprites with the fruit recoloured ruby crimson and bright magenta respectively. Both are tier 8, 1200 ticks, oil soil, drop 2 per harvest, breed in an MV crop breeder, and are machine-only (no mutation pools):

| Berry | Product | Breeding tier | Parents |
|---|---|---|---|
| Blood Berry | 2 Blood Berries | MV | Necrobloom + Gaia Wart |
| LP Berry | 2 LP Berries | MV | Blood Berry + Star Wart |

- **Blood Berry**: use it near a Blood Altar (2 blocks horizontally, 2 below to 1 above) to add 1000 LP to the altar's main tank (`fillMainTank`). One berry is consumed only when the altar actually accepted the blood, so using it out of range or on a full altar leaves the stack untouched.
- **LP Berry**: hold right-click to eat (vanilla food action); each berry adds 1000 LP to the player's soul network (`addCurrentEssenceToMaximum`). It is not food, restores no hunger or saturation, and is not affected by Hunger Overhaul or Spice of Life. Every berry eaten lengthens the next one's use duration by 16 ticks (0.8 s), up to 600 ticks (30 s).

### Circuit board crops (0.3.7)

Fifteen circuit board crops (`circuitBoardULV` through `circuitBoardMAX`), one for every voltage tier from ULV to MAX. They are not planted from seeds: right-click crop sticks while holding a supported circuit board item and that exact board is planted. Their growth preferences: tier 8, 1200 ticks, sand only (`sand`, vanilla sand and red sand), HOT + WASTELAND biomes.

- **Plantable boards**: GregTech circuit boards of every voltage tier (recognised by the `circuitPrimitive` through `circuitTranscendent` ore dictionary names, e.g. ULV primitive circuit, LV basic electronic circuit, MV good electronic circuit / integrated logic circuit). Since 0.3.8 DreamCraft universal circuit boards (`CircuitULV` through `CircuitMAX`) are no longer accepted.
- **Circuit assembler / Nanochip Assembly Complex**: the block two blocks below the crop sticks (directly under the sand) must be a GregTech circuit assembler whose voltage tier is at least the board's tier. For example an MV circuit assembler plants MV, LV and ULV boards, while an HV assembler plants HV and below; since there is no ULV circuit assembler, ULV boards need at least an LV assembler. Since 0.4.0 only the UXV and MAX boards, which have no single-block circuit assembler, require a Nanochip Assembly Complex controller directly below the sand; UMV still has a single-block circuit assembler, and UMV and below still use circuit assemblers. Without the required machine planting is refused with a message, and growth and harvesting are also blocked; NEI's sub-soil list shows the usable machines.
- **Harvest**: a mature crop drops 1–2 of **the exact board that was planted** (for example a planted good electronic circuit drops good electronic circuits), not a fixed representative item. The planted board is stored in the crop's extra data, saved with the world and synced to the client.
- **No recipes**: no seed recipes, no crossbreeding and no machine breeding; the seed generator, crop breeder, gene extractor and gene synthesizer have no recipes for them, and the generic seeds do not appear in NEI or the creative inventory.
- **Growth animation**: following EnderIOAddons' capacitor crop, the plant uses eight growth stages and six stage sprites per tier: stages 0–2 share the small `stage0`, stages 3–7 grow through `stage1`–`stage5`, and `stage1`–`stage5` carry `.mcmeta` glow and particle animation. The planted item icon is no longer rendered. Since 0.3.8 it uses `PlantRenderShape.X` (four crossed planes), not the default `Hash` multi-plane shape.
- **Sprites**: each tier has six 16×16 stage sprites tinted with its GT voltage colour (`stage0` static; `stage1`–`stage5` are vertical animated strips with `.mcmeta`, generated by `tools/make_circuit_board_textures.py`).

### Bee themed crops (0.0.13)

Fifteen LV~MV crops taken from the bee breeding chapter's products: one berry (honey berry) and fourteen solid or item crops. All of them are bred deterministically in the crop breeder and none joins a mutation pool; the LV and MV entries keep their deterministic parent pairs.

| Crop | Kind | Product | Breeder | Parents | Base harvest |
|---|---|---|---|---|---|
| Honey Berry | Berry | 1000 mB honey (`for.honey`) | LV | Sugar Cane + Shimmerleaf | 2 |
| Beeswax | Item | Forestry beeswax | LV | Honey Berry + Shimmerleaf | 2 |
| Royal Jelly | Item | Forestry royal jelly | LV | Honey Berry + Beeswax | 2 |
| Pollen | Item | Forestry pollen (meta 0) | LV | Beeswax + Glowflower | 2 |
| Propolis | Item | Forestry propolis (meta 0) | LV | Beeswax + Sticky Cane | 2 |
| Silk | Item | Forestry silk wisp (`craftingMaterial` meta 2) | LV | Beeswax + Cotton | 2 |
| Rubber | Item | IC2 rubber | LV | Sticky Cane + Oil Berry | 2 |
| Certus Quartz | Gem | Certus Quartz Leaf → 9 dust by centrifuge | LV | Oil Berry + Shimmerleaf | 4 leaves |
| Firestone | Mineral | Firestone Leaf → 9 dust by centrifuge | LV | Cinderpearl + Oil Berry | 4 leaves |
| Fluix | Gem | Fluix Leaf → 9 dust by centrifuge | MV | Certus Quartz + Star Wart | 4 leaves |
| Dark Steel | Mineral | Dark Steel Leaf → 9 dust by centrifuge | MV | Firestone + Corpseplant | 4 leaves |
| Stainless Steel | Mineral | Stainless Steel Leaf → 9 dust by centrifuge | MV | Chrome + Magnesium | 4 leaves |
| Thaumic Shards | Item | The seven Thaumcraft shards (air, fire, water, earth, order, chaos, balanced) in equal shares, two on average per harvest | MV | Mana Bean + Shimmerleaf | 2 (average) |
| Salis Mundus | Item | Thaumcraft salis mundus (`ItemResource` meta 14) | MV | Thaumic Shards + Glowflower | 2 |
| Enchanting Drops | Item | MagicBees enchanting drop (`drop` meta 0) | MV | Thaumic Shards + Star Wart | 2 |

The honey berry is an oil berry variant with golden honey flesh: LV fluid extraction, 6 s, one berry for 1000 mB honey, and the oil berry's growing conditions (tier 8, 1200 ticks, oil sub-soil); it joins the berry and edible pools (`BERRY`, `EDIBLE`) so it can be crossbred normally. Item crops grow on dirt and grass (`dirtGrass`), drop two items per harvest, and use the product itself (one item) as the seed generator's duplication catalyst. The five new solid crops follow the 0.0.12 rule: four material leaves per harvest, one leaf centrifuges (LV, 20 s) into nine dust; five leaf variants were added (meta 75–79, the scheelinium leaf silhouette with each material's GT dust colour, Fluix taking GT's default white) and five sub-soils (certus quartz, firestone, fluix, dark steel, stainless steel). Items are resolved by registry name (Forestry, IC2, Thaumcraft, MagicBees), so no compile-time dependency is added.

### Mineral and metal themed crops (0.0.14)

Sixteen HV~IV crops following the voltage at which their product is normally made: one berry (fluorine berry) and fifteen solid or item crops. All of them are bred deterministically in the crop breeder and none joins a mutation pool.

| Crop | Kind | Product | Breeder | Parents | Base harvest |
|---|---|---|---|---|---|
| Fluorine Berry | Berry | 1000 mB fluorine (`Fluorine`) | HV | Oil Berry + Thiosulfine | 2 |
| Pyrotheum | Mineral | Pyrotheum Leaf → 9 dust by centrifuge | HV | Cinderpearl + Thiosulfine | 4 leaves |
| Cryotheum | Mineral | Cryotheum Leaf → 9 dust by centrifuge | HV | Snowbell + Salty Root | 4 leaves |
| Energetic Alloy | Mineral | Energetic Alloy Leaf → 9 dust by centrifuge | HV | Gold Ore Berry + Glowflower | 4 leaves |
| Vibrant Alloy | Mineral | Vibrant Alloy Leaf → 9 dust by centrifuge | HV | Energetic Alloy + Shimmerleaf | 4 leaves |
| Neodymium | Mineral | Neodymium Leaf → 9 dust by centrifuge | HV | Fluorine Berry + Chrome | 4 leaves |
| Uranium | Mineral | Uranium Leaf → 9 dust by centrifuge | EV | Neodymium + Thiosulfine | 4 leaves |
| Plutonium | Mineral | Plutonium Leaf → 9 dust by centrifuge | EV | Uranium + Cinderpearl | 4 leaves |
| Thorium | Mineral | Thorium Leaf → 9 dust by centrifuge | EV | Neodymium + Salty Root | 4 leaves |
| Indium | Mineral | Indium Leaf → 9 dust by centrifuge | EV | Neodymium + Star Wart | 4 leaves |
| Lapotron | Item | IC2 lapotron crystal (`itemBatLamaCrystal`) | EV | Lazulia + Energetic Alloy | 2 |
| Sunnarium | Mineral | Sunnarium Leaf → 9 dust by centrifuge | EV | Energetic Alloy + Glowflower | 4 leaves |
| Enderium | Mineral | Enderium Leaf → 9 dust by centrifuge | EV | Vibrant Alloy + Enderbloom | 4 leaves |
| Bedrockium | Mineral | Bedrockium Leaf → 9 dust by centrifuge | IV | Firestone + Enderbloom | 4 leaves |
| Naquadah | Mineral | Naquadah Leaf → 9 dust by centrifuge | IV | Indium + Star Wart | 4 leaves |
| Quantium | Mineral | Quantium Leaf → 9 dust by centrifuge | IV | Naquadah + Shimmerleaf | 4 leaves |

The fluorine berry is an oil berry variant: HV fluid extraction, 24 s, one berry for 1000 mB fluorine, with the oil berry's growing conditions (tier 8, 1200 ticks, oil sub-soil). The fourteen mineral and metal crops drop four material leaves (centrifuge LV, 20 s, 1 leaf → 9 dust); lapotron grows on dirt and grass and drops two lapotron crystals. Fifteen leaf variants were added (meta 80–94: the fluorine berry leaf and the fourteen material leaves, the scheelinium leaf silhouette coloured by each material's GT dust colour) and ten sub-soils (neodymium, uranium, plutonium, thorium, indium, sunnarium, enderium, bedrockium, naquadah, quantium); pyrotheum, cryotheum, energetic alloy and vibrant alloy have no block form in GTNH, so those four crops need no sub-soil and grow on plain stone. Growth: HV tier 8 / 1600 ticks, EV tier 10 / 1800 ticks, IV tier 12 / 2000 ticks.

### Mineral and metal themed crops (0.0.15)

Thirteen LuV~UEV crops following the voltage at which their product is normally made: one berry (dragon blood berry) and twelve mineral crops. All of them are bred deterministically in the crop breeder and none joins a mutation pool.

| Crop | Kind | Product | Breeder | Parents | Base harvest |
|---|---|---|---|---|---|
| Rare Earth | Mineral | Rare Earth Leaf -> 9 dust by centrifuge | LuV | Neodymium + Thiosulfine | 4 leaves |
| Europium | Mineral | Europium Leaf -> 9 dust by centrifuge | LuV | Rare Earth + Star Wart | 4 leaves |
| Trinium | Mineral | Trinium Leaf -> 9 dust by centrifuge | LuV | Rare Earth + Indium | 4 leaves |
| Oriharukon | Mineral | Oriharukon Leaf -> 9 dust by centrifuge | LuV | Trinium + Vibrant Alloy | 4 leaves |
| Dragon Blood Berry | Berry | 1000 mB dragon blood (`potion.dragonblood`) | UEV | Thiosulfine + Shimmerleaf | 2 |
| Lutetium | Mineral | Lutetium Leaf -> 9 dust by centrifuge | ZPM | Rare Earth + Cinderpearl | 4 leaves |
| Americium | Mineral | Americium Leaf -> 9 dust by centrifuge | ZPM | Lutetium + Thiosulfine | 4 leaves |
| Naquadria | Mineral | Naquadria Leaf -> 9 dust by centrifuge | ZPM | Naquadah + Star Wart | 4 leaves |
| Neutronium | Mineral | Neutronium Leaf -> 9 dust by centrifuge | UV | Europium + Cinderpearl | 4 leaves |
| Cosmic Neutronium | Mineral | Cosmic Neutronium Leaf -> 9 dust by centrifuge | UV | Neutronium + Star Wart | 4 leaves |
| Kevlar | Mineral | Kevlar Leaf -> 9 dust by centrifuge | UV | Neutronium + Shimmerleaf | 4 leaves |
| Infinity Catalyst | Mineral | Infinity Catalyst Leaf -> 9 dust by centrifuge | UEV | Cosmic Neutronium + Thiosulfine | 4 leaves |
| Infinity | Mineral | Infinity Leaf -> 9 dust by centrifuge | UEV | Infinity Catalyst + Star Wart | 4 leaves |

The dragon blood berry is an oil berry variant: UEV fluid extraction, 40 s, one berry for 1000 mB dragon blood, with the oil berry's growing conditions (tier 22, 3000 ticks, oil sub-soil). The twelve mineral crops drop four material leaves (centrifuge LV, 20 s, 1 leaf -> 9 dust). Thirteen leaf variants were added (meta 95-107: the dragon blood berry leaf and the twelve material leaves, the scheelinium leaf silhouette) and nine sub-soils (europium, trinium, oriharukon, lutetium, americium, naquadria, neutronium, cosmic neutronium, infinity catalyst); rare earth, kevlar and infinity have no block form, so those three crops need no sub-soil and grow on plain stone. Growth: LuV tier 14 / 2200 ticks, ZPM tier 16 / 2400 ticks, UV tier 18 / 2600 ticks, UEV tier 22 / 3000 ticks.

### Thaumcraft wheat crops (0.0.16)

Following the magical bees of Thaumcraft and MagicBees, thirteen wheat crops are added (grown on farmland, no sub-soil required): the Empowering Wheat and its twelve prerequisite wheats. All are bred deterministically in the crop breeder (no mutation pool), at breeder tiers HV to LuV. 0.0.17 fixes 0.0.16's wrong-case MagicBees mod id (`magicbees`), which left every wheat with no drops, and reworks the products: each wheat drops two vanilla wheat as its base drop, the Thaumium and Ichorium nuggets are GregTech's, and the magic pollen is MagicBees' pollen (meta 0).

| Crop | Product | Breeder | Parents | Extra requirement |
|---|---|---|---|---|
| Attuned Wheat | Wheat x2 + one mana bean of each primal aspect at 16.66% | HV | Wheat + Mana Bean | none |
| Eldritch Wheat | Wheat x2 + Shimmerleaf x2 | HV | Wheat + Shimmerleaf | none |
| Esoteric Wheat | Wheat x2 + Magic Wax x2 | HV | Wheat + Eldritch Wheat | none |
| Mysterious Wheat | Wheat x2 + Thaumium Nugget x2 | HV | Eldritch Wheat + Esoteric Wheat | none |
| Arcane Wheat | Wheat x2 + Enchanting Drop x2 | EV | Esoteric Wheat + Mysterious Wheat | Moon phase: Waxing Crescent ~ Waxing Gibbous |
| Charmed Wheat | Wheat x2 + Ichorium Nugget x2 (10%) | EV | Wheat + Eldritch Wheat | none |
| Enchanted Wheat | Wheat x2 + Ichorium Nugget x4 (10%) + Thaumium Nugget x6 (50%) | EV | Eldritch Wheat + Charmed Wheat | none |
| Supernatural Wheat | Wheat x2 + Ichorium Nugget x6 (10%) + Magic Pollen x1 | EV | Charmed Wheat + Enchanted Wheat | Moon phase: Waning Gibbous ~ Waning Crescent |
| Ethereal Wheat | Wheat x2 + Ichorium Nugget x8 (30%) + Thaumium Nugget x9 (70%) | IV | Arcane Wheat + Supernatural Wheat | none |
| Infernal Wheat | Wheat x2 + Netherrack / Blaze Powder / Ghast Tear x1 each (20%) | IV | Cinderpearl + Blazereed | none (harvest damages entities) |
| Vis Wheat | Wheat x2 + Intellect Drop x2 | LuV | Ethereal Wheat + Infernal Wheat | Moon phase: Waxing Half ~ Waning Half; needs a Thaumcraft aura node within 75 blocks to grow |
| Rejuvenating Wheat | Wheat x2 + Intellect Drop x8 | LuV | Attuned Wheat + Vis Wheat | Must be bred within 25 blocks of a node; growth recharges the nearest node within 16 blocks |
| Empowering Wheat | Wheat x2 | LuV | Vis Wheat + Rejuvenating Wheat | Moon phase: Full Moon only; growth randomly adds aspects to nodes within 8 blocks |

- **Empowering Wheat**: its effect matches MagicBees' Empowering bee: while growing it randomly adds aspects to nearby aura nodes (chance to skip, capped at 256 per aspect, mirroring MagicBees' `NodeHelper.growNodeInRange`), so it only pays off planted near a node. Its prerequisite chain is: Attuned -> Eldritch -> Esoteric -> Mysterious -> Arcane / Charmed -> Enchanted -> Supernatural -> Ethereal -> Infernal -> Vis -> Rejuvenating -> Empowering.
- **Node requirements**: Thaumcraft is accessed by reflection (`thaumcraft.api.nodes.INode`, `thaumcraft.api.aspects.AspectList`, `Aspect.aspects`), adding no compile-time dependency; when Thaumcraft is absent the node requirements are automatically disabled (`ThaumcraftCompat.isAvailable()` is false) instead of crashing.
- **Moon phases**: uses vanilla `World#getMoonPhase()` (0=full, 1=waning gibbous, 2=waning half, 3=waning crescent, 4=new, 5=waxing crescent, 6=waxing half, 7=waxing gibbous) with wrap-around ranges.
- **Textures**: each wheat has 4-stage textures generated by `tools/make_textures.py` from previously unused donor crops; `docs/crop-textures-preview.png` now covers 96 crops.

### Battery berry crops (0.0.19, per-tier soils and products since 0.0.21)

Since 0.0.21 the ULV battery berry is retired and the LV battery berry inherits its recipe (Honey Berry + Wheat in an LV breeder with an LV lithium battery as catalyst); there are now fourteen battery berries (LV~MAX). Since 0.2.9 the crops grow on plain dirt/grass blocks (crop sticks place normally), but the block directly below that soil must be a GregTech battery buffer of the same voltage tier (`batteryBoxLV` ~ `batteryBoxMAX`), otherwise the crop will not grow. Every harvest drops 2 battery berries of the tier (`item.cropsnh:materialLeaf.<name>`) before multipliers. A battery berry extracts into 1000 mB of its tier's juice (`fluid.cropsnhextra.batteryBerryJuice.<tier>`), and two berries centrifuge into one solid electricity item (`item.cropsnhextra.electricSolid.<tier>.name`, a stone block icon tinted with the tier colour, not placeable). The recipe EU/t is the crop tier's `TierEU.RECIPE_<tier>`: LV is 30 EU/t and can also be run in the steam centrifuge and the other steam multi-block machines; MV and above need a machine of that voltage tier. All are bred deterministically in the crop breeder and none joins a mutation pool.

| Crop | Product (2 per harvest before multipliers) | Seed generator duplication catalyst | Breeder tier | Parents |
|---|---|---|---|---|
| LV Battery Berry | LV Battery Berry (`item.cropsnh:materialLeaf.lvBatteryBerry`) | Small Battery Hull (`Battery_Hull_LV`) | LV | Honey Berry + Wheat |
| MV Battery Berry | MV Battery Berry (`item.cropsnh:materialLeaf.mvBatteryBerry`) | Medium Battery Hull (`Battery_Hull_MV`) | MV | LV Battery Berry + Wheat |
| HV Battery Berry | HV Battery Berry (`item.cropsnh:materialLeaf.hvBatteryBerry`) | Large Battery Hull (`Battery_Hull_HV`) | HV | MV Battery Berry + Wheat |
| EV Battery Berry | EV Battery Berry (`item.cropsnh:materialLeaf.evBatteryBerry`) | Small Sunnarium Battery (Empty) (`BatteryHull_EV`) | EV | HV Battery Berry + Wheat |
| IV Battery Berry | IV Battery Berry (`item.cropsnh:materialLeaf.ivBatteryBerry`) | Medium Sunnarium Battery (Empty) (`BatteryHull_IV`) | IV | EV Battery Berry + Wheat |
| LuV Battery Berry | LuV Battery Berry (`item.cropsnh:materialLeaf.luvBatteryBerry`) | Large Sunnarium Battery (Empty) (`BatteryHull_LuV`) | LuV | IV Battery Berry + Wheat |
| ZPM Battery Berry | ZPM Battery Berry (`item.cropsnh:materialLeaf.zpmBatteryBerry`) | Medium Naquadria Battery (Empty) (`BatteryHull_ZPM`) | ZPM | LuV Battery Berry + Wheat |
| UV Battery Berry | UV Battery Berry (`item.cropsnh:materialLeaf.uvBatteryBerry`) | Large Naquadria Battery (Empty) (`BatteryHull_UV`) | UV | ZPM Battery Berry + Wheat |
| UHV Battery Berry | UHV Battery Berry (`item.cropsnh:materialLeaf.uhvBatteryBerry`) | Small Neutronium Battery (Empty) (`BatteryHull_UHV`) | UHV | UV Battery Berry + Wheat |
| UEV Battery Berry | UEV Battery Berry (`item.cropsnh:materialLeaf.uevBatteryBerry`) | Medium Neutronium Battery (Empty) (`BatteryHull_UEV`) | UEV | UHV Battery Berry + Wheat |
| UIV Battery Berry | UIV Battery Berry (`item.cropsnh:materialLeaf.uivBatteryBerry`) | Large Neutronium Battery (Empty) (`BatteryHull_UIV`) | UIV | UEV Battery Berry + Wheat |
| UMV Battery Berry | UMV Battery Berry (`item.cropsnh:materialLeaf.umvBatteryBerry`) | Medium Plasma Battery (Empty) (`BatteryHull_UMV`) | UMV | UIV Battery Berry + Wheat |
| UXV Battery Berry | UXV Battery Berry (`item.cropsnh:materialLeaf.uxvBatteryBerry`) | Large Plasma Battery (Empty) (`BatteryHull_UxV`) | UMV (capped) | UMV Battery Berry + Wheat |
| MAX Battery Berry | MAX Battery Berry (`item.cropsnh:materialLeaf.maxBatteryBerry`) | Large Plasma Battery (Empty) (`BatteryHull_UxV`) | UMV (capped) | UXV Battery Berry + Wheat |

- **Planting**: since 0.2.9 the crops grow on plain dirt/grass blocks (crop sticks place normally); the block directly below the soil (the second block below the crop stick) must be a GregTech battery buffer of the matching voltage tier (1x1/2x2/3x3/4x4 all work), otherwise the crop will not grow and NEI shows the required buffer.
- **Yield**: every battery berry drops 2 battery berries of its own tier per harvest before multipliers; grown above a battery buffer, that is multiplied by the buffer's side length (1x1 x1, 2x2 x2, 3x3 x3, 4x4 x4) and its voltage tier (LV x1.1, +10% per tier, MAX x2.4). A 4x4 EV buffer (x4 x x1.4) averages 11.2 EV Battery Berries per harvest.
- **Breeding**: the LV berry is Honey Berry + Wheat in an LV breeder with an LV lithium battery as catalyst; each tier after that is the previous tier's berry + Wheat in the matching breeder with the matching battery as catalyst. UXV/MAX cap at UMV.
- **Duplicating seeds**: the seed generator's duplication catalyst is the empty battery hull of that voltage tier (the battery hulls for LV~HV, the empty Sunnarium/Naquadria/Neutronium/Plasma batteries for EV and above, MAX reusing the UXV hull) — it carries no NBT and matches in any state. The breeder's battery catalyst uses an NBT wildcard, so charged batteries work there too. The base mod's seed generator does not gate its machine tier per crop, so a lower-tier generator can still run a higher-tier seed (overclocked slower); the catalyst itself is the real gate.
- **Juice and solid electricity**: one battery berry extracts into 1000 mB of its tier's juice (EU/t = that tier's `TierEU.RECIPE_<tier>`, 20 s); two berries centrifuge into one solid electricity item (same EU/t, 20 s; since 0.2.4 solid electricity is only kept for LV~IV and the LuV+ centrifuge recipes are gone). The fluid and item colours are GT's voltage tier colours, and both recipes are visible in NEI.
- **Plant battery generators (single-block, 0.2.4)**: five single-block generators for LV~IV (`MTEBasicGenerator`, reusing the diesel generator's textures and GUI, one fuel recipe map per tier visible in NEI) burning only their tier's battery berry juice (1 mB = 20 x V[tier] EU) or electric solid item (1 item = 40,000 x V[tier] EU), scaled by the machine efficiency: LV 200%, MV 160%, HV 120%, EV 80%, IV 40% (the 0.2.2 UHV~MAX implosion-compressor-style multiblocks are gone). Since 0.2.9 the item tooltip shows the live efficiency instead of the stale 100% entry cached in the generated language file.
- **Single-block generator crafting recipes (0.2.8)**: each of the five single-block plant battery generators (LV~IV) has a crafting-table recipe balanced between the GregTech single-block diesel generator (`PCP / EME / GWG`) and the GregTech single-block steam turbine (`PCP / RMR / EWE`): the top row keeps the diesel generator's piston and circuit, the middle row keeps the steam turbine's rotor around the hull, and the bottom row keeps the shared electric motor and cable, dropping the diesel generator's gear and the steam turbine's pipe. Materials follow GregTech's own tier progression: LV~HV use the steam turbine / diesel generator materials (Tin / Bronze / Steel rotor, Tin / AnyCopper / Gold cable), EV and IV use the gas turbine materials (Titanium / TungstenSteel rotor, Aluminium / Tungsten cable).
- **Fruit juice turbines (multiblock, 0.2.4; one machine per family since 0.2.5)**: copied from GT's three steam turbines (same structure, textures, GUI, rotor and loose mode), burning the battery berry juice of any tier in their own voltage range (other fluids are ignored/voided), with rotor efficiency raised by 25%; the burned juice tier caps the output voltage — every dynamo hatch must be at least the turbine's minimum tier and at most the lowest tier among the juices burned in the current tick (a higher tier juice is downward compatible, a lower tier juice only allows its own tier), otherwise the turbine stops with an error; only one kind of juice may be present at a time (battery berry juice, Superheated Fruit Juice and Normal Fruit Juice all count) — when several kinds are present the turbine stops and the controller GUI shows "Multiple kinds of fruit juice are present; the turbine cannot work. Clear the extra juice and restart with a soft hammer."; one machine each:
  - HV~LuV XL Fruit Juice Turbine (copied from the XL steam turbine `MTEXLTurbineSteam`): burns any juice tier in HV~LuV, 0.5 EU per mB of juice x efficiency factor x rotor efficiency x 1.25; also burns the Normal Fruit Juice produced by the XL HP fruit juice turbine (counted as the highest tier LuV for the output cap); outputs 1 mB of plain water per 160 mB of juice while running;
  - ZPM~UEV XL High Pressure Fruit Juice Turbine (copied from the XL HP steam turbine `MTEXLTurbineHPSteam`): burns any juice tier in ZPM~UEV, 1 EU per mB of juice x efficiency factor x rotor efficiency x 1.25, additionally accepts the new Superheated Fruit Juice (`fluid.cropsnhextra.superheatedFruitJuice`, counted as the highest tier UEV for the output cap); outputs Normal Fruit Juice (`fluid.cropsnhextra.normalFruitJuice`, burnable by the HV~LuV turbine) one to one while running;
  - UIV~MAX Large Supercritical Fruit Juice Turbine (copied from the large SC steam turbine `MTELargeTurbineSCSteam`): burns any juice tier in UIV~MAX, 1 EU per mB of juice x efficiency factor x rotor efficiency x 1.25, and outputs an equal amount of Superheated Fruit Juice (1 mB juice -> 1 mB superheated juice).
- **Fruit turbine assembler recipes (0.2.7)**: each of the three fruit juice turbines copies the assembler recipe of its parent steam turbine and adds one oil berry to the item inputs; duration, EU/t, circuit configuration and molten fluid stay unchanged: XL Fruit Juice Turbine = XL steam turbine recipe (`ItemList.SteamTurbine` + INCOLOY-DS plate 8 / screw 16 / gear 4 + EV circuit 8 + oil berry, circuit 18, 1152 mB molten Titanium, 1200 ticks, `TierEU.RECIPE_EV`); XL High Pressure Fruit Juice Turbine = XL HP steam turbine recipe (`ItemList.HPSteamTurbine` + INCONEL-625 plate 8 / screw 16 / gear 4 + IV circuit 8 + oil berry, circuit 18, 1152 mB molten TungstenSteel, 1200 ticks, `TierEU.RECIPE_IV`); Large Supercritical Fruit Juice Turbine = large SC steam turbine recipe (marM200 plate 2 + marCeM200 gear 2 + incoloy903 large pipe 2 + LuV circuit 2 + `ItemList.Hull_IV` + oil berry, 300 ticks, `TierEU.RECIPE_HV`).
- **Textures**: the oil berry silhouette with the fruit in GT's voltage tier colours (LV dark green, MV gold, HV yellow, EV dark grey, IV blue, LuV light purple, ZPM aqua, UV dark green, UHV dark red, UEV dark purple, UIV dark blue, UMV red, UXV dark red, MAX white); the two pairs GT colours identically (LV/UV, UHV/UXV) are separated by lightness. The berries are their own materialLeaf items; their item sprites are generated by `tools/make_berry_textures.py` in the same tier colours and tuned with `tools/check_berry_contrast.py` so every berry is at least 50 away from every other. The solid electricity sprites (5 for LV~IV) are generated by `tools/make_electric_solid_textures.py` from vanilla's stone texture projected onto an isometric stone block icon (top/left/right faces shaded like the vanilla block item render) and tinted with each tier colour.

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

- **Planting** follows CropsNH: the seeds go on crop sticks, need stone soil, and need the matching sub-soil block underneath; grossular now uses stone as its sub-soil too. The 46 solid crops (the original 15, the five from 0.0.13, the fourteen from 0.0.14 and the twelve from 0.0.15) harvest 4 material leaves each, and a centrifuge turns one leaf into 9 dust (LV, 20 s); the 0.0.13 item crops grow on dirt and grass and drop two items per harvest (the thaumic shards crop splits its two between the seven shards); the 0.0.14 fluorine berry extracts to 1000 mB fluorine at HV in 24 s, and the 0.0.14 item crop lapotron grows on dirt and grass and drops two lapotron crystals; the 0.0.15 dragon blood berry extracts to 1000 mB dragon blood in 40 s. The 13 wheat crops of 0.0.16 grow on farmland and need no sub-soil; Vis Wheat needs a node within 75 blocks to grow, Rejuvenating Wheat must be bred within 25 blocks of a node and recharges the nearest node within 16 blocks as it grows, and Empowering Wheat randomly adds aspects to nodes within 8 blocks as it grows. Since 0.0.18, GregTech battery buffers and ProjectRed's Battery Box can hold crop sticks and are trample-immune; since 0.0.21 the buffers are split into per-tier soil lists (`batteryBoxLV` ~ `batteryBoxMAX`) that only the battery berry of the same voltage tier accepts (ProjectRed's Battery Box is no longer soil), with yield scaled by the buffer's grid size and voltage tier. Since 0.0.21 the battery berries harvest as their own battery berry items (materialLeaf items in the voltage tier's colour), extract into per-tier battery berry juice fluids and centrifuge two-for-one into solid electricity items (stone sprites tinted with the tier colour, not placeable; LV recipes are 30 EU/t and run in the steam multi-block machines).
- **Circuit board crops**: since 0.3.7, right-click crop sticks with a circuit board to plant it (sand is required), and the block under the sand must be a circuit assembler at or above the board's tier (since 0.4.0 UXV and above use a Nanochip Assembly Complex controller instead); a mature crop drops 1–2 of the exact planted board, and WAILA shows that exact board. Since 0.3.8 only GregTech circuit boards are accepted (DreamCraft universal boards are no longer accepted). They have no seed recipes, cannot be crossbred and appear in no machine breeding recipes.
- **Crossbreeding**: grossular sits in the addictive pool (`ADDICTIVE`), chrome and magnesium in the mineral and metal pools; the 15 LV/MV entry berries (oxygen, hydrogen, chlorine, nitrogen, helium, natural gas, benzene, light fuel, heavy fuel, hydric sulfide, sulfuric acid, diesel, acetic acid, ethenone and combustion promoter) are machine-only and join no mutation pool (0.3.1 removed their pool registrations). The other twelve gem and industrial-mineral crops (amethyst, topaz, opal, jade, amber, blue topaz, borax, cryolite, spodumene, lepidolite, zeolite, talc) have no recipes and join no pool right now: they are unobtainable and only appear on NEI's crop pages.
- **Deterministic mutations** exist for every crop that has recipes, so a player who knows the recipe can build it directly in the crop breeder; grossular's parents are the aluminium ore berry and the corpseplant; the gas and fuel berries have flower-themed parents now (see the tables above), while the chemical berries and the combustion promoter berry keep their original parents. The fuel berries and the nitric acid berry are three-parent recipes, the acetic acid berry needs carbon dust as a catalyst, and the combustion promoter berry needs saltpeter or sodium nitrate dust as a catalyst. All gas, fuel, chemical and combustion-promoter berries are **only** obtainable through the breeder. The 15 bee themed crops of 0.0.13, the 16 mineral and metal themed crops of 0.0.14, the 13 LuV~UEV crops of 0.0.15 and the 13 Thaumcraft wheat crops of 0.0.16 are breeder-only too (no mutation pool); their parent pairs are in the tables above.
- **The four crop machines** — seed generator, crop breeder, gene extractor and synthesizer — accept the crops that have recipes (the original 27, the 15 from 0.0.13, the 16 from 0.0.14, the 13 from 0.0.15, the 13 from 0.0.16 and the 14 from 0.0.21, 98 in all), with full NEI recipes; the twelve placeholder crops never appear in machine recipes. The 46 leaf centrifuge recipes (1 leaf → 9 dust, LV, 20 s), the 14 battery berry juice fluid extraction recipes and the 5 solid electricity centrifuge recipes (LV~IV) show up in NEI as well.

### Versioning

`0.0.1-GTNH` through `0.0.21-GTNH` are historical releases. From the next release on the version follows a carry rule: `0.<middle>.<last>`, where the last digit runs 0–9 and carries into the middle digit after 9 (`0.0.1`–`0.0.9` → `0.1.0`–`0.1.9` → `0.2.0`–`0.2.9` → …). Under that rule the current `0.0.21-GTNH` corresponds to `0.2.1`; `0.2.2-GTNH` through `0.4.0-GTNH` are released, so the next release is `0.4.1`, and so on; the jar name and the release tag always match the version.

### License

MITNC-1.0 (MIT + NO CLAUDE), see [LICENSE](LICENSE) and [the-shop/mitnc](https://github.com/the-shop/mitnc). It is a source-available license derived from MIT: everyone except Anthropic, PBC, its affiliates, agents and automated systems may freely use, copy, modify, merge, publish, distribute, sublicense and sell the work; Anthropic is explicitly excluded and all text-and-data-mining rights are reserved. This addon calls the base mod's public API only; no base mod source was copied. CropsNH itself remains LGPL-3.0.

### Building

```bash
./gradlew build
# -> build/libs/CropsNH-ExtraCrops-1.7.10-<version>.jar
```

Gradle itself needs Java 25; the mod compiles for Java 8 through the toolchain block in `build.gradle`.

Textures are generated from the base mod's own sprites by six scripts (all need Pillow): `tools/make_textures.py` for the 15 gem, mineral and metal crops, `tools/make_berry_textures.py` for the twenty-six berry crops (13 gas, 2 fuel, 9 chemical, 1 combustion promoter and 1 honey berry) plus the fifteen battery berries (crop stages and item sprites), `tools/make_leaf_textures.py` for the 20 material leaves dropped by the solid crops (the scheelinium leaf silhouette with the brown palette replaced by each material's GT dust colour), `tools/make_large_black_lotus_textures.py` for the large black lotus item icon (vanilla waterlily recoloured to Botania's black lotus palette) and its three crop stages, `tools/make_blood_berry_textures.py` for the blood berry and LP berry (crop stages and item sprites, both recoloured from the oil berry), and `tools/make_circuit_board_textures.py` for the 15 tier-coloured circuit board crops (six 16×16 stage sprites per tier; `stage0` static and `stage1`–`stage5` animated strips with `.mcmeta`). `docs/crop-textures-preview.png` and `docs/berry-textures-preview.png` are preview sheets, not shipped assets. The twelve placeholder crops keep their crop pages and textures; only their recipes are off.

Two more scripts check the result rather than produce it: `tools/make_berry_preview.py` rebuilds the berry preview sheet from the files that are actually shipped, and `tools/check_berry_contrast.py` measures how far apart all forty-two berry colours are and fails if any two are close enough to be confused in a seed analyzer. Run the contrast check after touching the colour table in `make_berry_textures.py`.
