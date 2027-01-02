<p align="center"><a href="README.md">English</a> · <strong>简体中文</strong></p>

<div align="center">
  <img src="docs/images/app-icon.png" alt="HyperMask 应用图标" width="128" height="128" />
  <h1>HyperMask</h1>
  <p><strong>为大封面带来新的切歌动画</strong></p>
  <p>
    <a href="https://github.com/Lewewe/HyperMask/releases"><img alt="Download" src="https://img.shields.io/github/v/release/Lewewe/HyperMask?include_prereleases&amp;style=flat-square&amp;label=Download&amp;color=f38caf" /></a>
    <a href="https://t.me/HyperMusicCoverEnhanced"><img alt="官方 Telegram 群组" src="https://img.shields.io/badge/Telegram-Official_group-26A5E4?style=flat-square&amp;logo=telegram" /></a>
    <a href="https://t.me/HyperMusicCoverEnhancedChannel"><img alt="官方 Telegram 频道" src="https://img.shields.io/badge/Telegram-Official_channel-26A5E4?style=flat-square&amp;logo=telegram" /></a>
    <a href="LICENSE"><img alt="License AGPL-3.0" src="https://img.shields.io/badge/License-AGPL--3.0-ffaaa3?style=flat-square" /></a>
    <a href="https://github.com/Lewewe/HyperMask"><img src="https://img.shields.io/github/stars/Lewewe/HyperMask?style=for-the-badge&logo=github&label=Star&color=yellow" alt="在 GitHub 上 Star"></a>
  </p>
</div>

> [!IMPORTANT]
> HyperMask 是 **[HyperMusicCover-Enhanced](https://github.com/Lewewe/HyperMusicCover-Enhanced)** 的扩展，目前处于 Alpha 阶段。

灵感来自 ColorOS 16 预告片，HyperMask 让大封面拥有专属的切歌动画，每一次换歌都更有生气。

## 功能

| | |
| --- | --- |
| 🎞️ **ColorOS** | 旧封面向上收起，新封面从媒体播放器后方升起，带着轻微回弹落位 |
| 🃏 **卡牌** | 旧封面向左甩出，下一张随之向前，就像一叠卡牌 |
| 🎠 **轮播** | 旧封面滑向一侧，新封面从另一侧转入 |
| 🔍 **对焦** | 旧封面逐渐失焦，新封面随之清晰，几乎不移动 |
| 💧 **坠落** | 旧封面歪斜落下，新封面从上方落入并轻轻回弹 |
| ↩️ **双向** | 切回上一首时动画反向播放 |
| ⚡ **无需重启** | 安装或更新 HyperMask 后，下一次切歌即由 HMC-E 加载 |

## 使用要求

- 版本高于 v1.2.0、且使用相同密钥签名的 HyperMusicCover-Enhanced（小米 MIX Flip 外屏需要高于 v1.2.1）
- 与 HMC-E 相同：HyperOS、root 和 LSPosed
- Android 15 或更高版本

## 安装

1. 安装 HyperMask APK([Releases](https://github.com/Lewewe/HyperMask/releases))。
2. 打开 HyperMusicCover-Enhanced 的**扩展**页面。找到 HyperMask 卡片，也可以直接在卡片上下载 APK。
3. 打开 HyperMask 的**设置**，开启后选择你想要的动画。

HyperMask 在 LSPosed 中没有自己的作用域：它由 HMC-E 加载到系统界面中，且仅在签名与 HMC-E 一致时加载。使用你自己的密钥编译的版本无法加载。

自行编译：

```sh
./gradlew assembleRelease
```

## 状态

Alpha 阶段，已在小米 17 Pro 和小米 MIX Flip 外屏上试用。尚未在息屏显示上测试。

## 致谢

- [Lewewe](https://github.com/Lewewe)：开发

支持开发：[Ko-fi](https://ko-fi.com/yzc26623)（国际）· [爱发电](https://afdian.com/a/yzc26623)（中国大陆）· 许可证：[AGPL-3.0](LICENSE)
