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
| CliffTree | 4.0.2 |
| Streams Reflowing | 2.17.5 |
| William Wythers' Overhauled Overworld | 3.0.1 Beta |

复现 Buildup 的生成配置时，将 CliffTree 的 `sky_biomes` 和 WWOO 的 `removeOres` 设为 `false`。在 Streams Reflowing 中启用 `generateStreams` 和 `generateLakes`，设 `bankFeatures=2`，并将 `allWaterBanks`、`allWaterFlora`、`underwaterFlora`、`rebiomeStreams`、`rebiomeLakes` 设为 `0`。

## 构建

使用 JDK 25，在 Windows 运行 `.\gradlew.bat build`，在 Linux 或 macOS 运行 `./gradlew build`。产物位于 `build/libs/`。

[更新记录](UPDATE_NOTES.md) · [CC0 1.0](LICENSE)
