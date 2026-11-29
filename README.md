# Buildup Biome Integration

为 Buildup Errors 整合包协调主世界生成。让七个 CliffTree 群系在合适的气候和高度生成，恢复 Glacier Valley 和 Sulfur Crags 的地层，并让自然泉水与 Streams Reflowing 共存。

**Minecraft 26.3 · Fabric Loader 0.20.1 · Java 25 或以上**

## 安装

将 `buildup-biome-integration-1.0.0.jar` 与下表指定版本的 Fabric 模组及其前置一起放入 `mods/`。内置数据包会自动启用，生成规则作用于新区块。

| 依赖 | 版本 |
| --- | --- |
| Fabric API | 0.166.2+26.3 |
| Lithostitched | 2.0.6 |
| Terralith | 2.6.5+26.3 |
| Tectonic | 3.0.32 |
| CliffTree | 4.0.3 |
| Streams Reflowing | 2.17.5 |
| William Wythers' Overhauled Overworld | 3.0.1 Beta |

从 CliffTree 4.0.2 升级时，Cristel Lib 会备份并重建 `config/cristellib/clifftree/` 下的结构配置。若改过结构开关或间距，从 `*-had-error.json5` 把自定义值合并到新文件，保留新增的结构集条目，再重启游戏或服务器。

使用默认配置时，斑驳森林保留原有岸材，避免 Streams Reflowing 重铺稻田浅水边的草地后留下悬空甘蔗。溪流和湖泊仍按 Streams 的设置生成。若希望其他群系也保留原生水域的岸材，可在 `config/streamsreflowing.properties` 中设 `allWaterBanks=0`，只给 Streams 自建水域铺岸。

复现 Buildup 的生成配置时，将 CliffTree 的 `sky_biomes` 和 WWOO 的 `removeOres` 设为 `false`。在 Streams Reflowing 中启用 `generateStreams` 和 `generateLakes`，设 `bankFeatures=2`，并将 `allWaterBanks`、`allWaterFlora`、`underwaterFlora`、`rebiomeStreams`、`rebiomeLakes` 设为 `0`。

## 游戏实景

以下画面使用 Buildup 生成配置拍摄，种子为 `20261118`，拍摄时使用 CliffTree 4.0.2。

**Glacier Valley** 的蓝冰和浅蓝陶瓦，与 Terralith 的山脊相接。

![冰川谷的蓝冰和陶瓦地层，两侧是雪山](.github/images/glacier-valley.png)

**Sulfur Crags** 的黄色和橙色陶瓦沿着峭壁形成条带，硫磺尖柱分布在山顶。

![硫磺峭壁的黄橙色地层和硫磺尖柱](.github/images/sulfur-crags.png)

**Bog** 的浅水和泥地，紧邻 Terralith 的森林高地和雪地针叶林。

![沼泽浅水、森林高地和雪地针叶林交界](.github/images/bog.png)

## 构建

使用 JDK 25，在 Windows 运行 `.\gradlew.bat build`，在 Linux 或 macOS 运行 `./gradlew build`。产物位于 `build/libs/`。

[更新记录](UPDATE_NOTES.md) · [MIT](LICENSE)
