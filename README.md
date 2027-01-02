<p align="center"><strong>English</strong> · <a href="README.zh-CN.md">简体中文</a></p>

<div align="center">
  <img src="docs/images/app-icon.png" alt="HyperMask app icon" width="128" height="128" />
  <h1>HyperMask</h1>
  <p><strong>A new track change for the big cover art</strong></p>
  <p>
    <a href="https://github.com/Lewewe/HyperMask/releases"><img alt="Download" src="https://img.shields.io/github/v/release/Lewewe/HyperMask?include_prereleases&amp;style=flat-square&amp;label=Download&amp;color=f38caf" /></a>
    <a href="https://t.me/HyperMusicCoverEnhanced"><img alt="Official Telegram group" src="https://img.shields.io/badge/Telegram-Official_group-26A5E4?style=flat-square&amp;logo=telegram" /></a>
    <a href="https://t.me/HyperMusicCoverEnhancedChannel"><img alt="Official Telegram channel" src="https://img.shields.io/badge/Telegram-Official_channel-26A5E4?style=flat-square&amp;logo=telegram" /></a>
    <a href="LICENSE"><img alt="License AGPL-3.0" src="https://img.shields.io/badge/License-AGPL--3.0-ffaaa3?style=flat-square" /></a>
    <a href="https://github.com/Lewewe/HyperMask"><img src="https://img.shields.io/github/stars/Lewewe/HyperMask?style=for-the-badge&logo=github&label=Star&color=yellow" alt="Star on GitHub"></a>
  </p>
</div>

> [!IMPORTANT]
> HyperMask is an extension of **[HyperMusicCover-Enhanced](https://github.com/Lewewe/HyperMusicCover-Enhanced)**. It's in alpha.

Inspired by the ColorOS 16 trailer, HyperMask gives the big cover art a track change of its own, adding a sense of vitality every time the music moves on.

## Features

| | |
| --- | --- |
| 🎞️ **ColorOS** | The old cover lifts away and the new one rises from behind the media player, landing with a small bounce |
| 🃏 **Card deck** | The old cover is flicked off to the left and the next one comes forward, just like a deck of cards |
| 🎠 **Carousel** | The old cover slides off to one side and the new one swings in from the other |
| 🔍 **Focus** | The old cover goes out of focus as the new one comes into it, barely moving |
| 💧 **Drop** | The old cover tips over and falls, and the new one drops into its place with a bounce |
| ↩️ **Both ways** | Go back a track and the animation plays the other way round |
| ⚡ **No restart** | Install or update HyperMask and HMC-E picks it up on the next track change |

## Requirements

- HyperMusicCover-Enhanced newer than v1.2.0, signed with the same key (newer than v1.2.1 for the Xiaomi MIX Flip outer screen)
- HyperOS with root and LSPosed, as HMC-E needs
- Android 15 or newer

## Install

1. Install the HyperMask APK from [Releases](https://github.com/Lewewe/HyperMask/releases).
2. Open HyperMusicCover-Enhanced's **Extensions** tab and find the HyperMask card. You can also download the APK right from it.
3. Open HyperMask's **Settings**, turn it on and pick the animation you want.

HyperMask has no scope of its own in LSPosed: HMC-E loads it inside System UI, and only when it's signed like HMC-E. A build signed with your own key won't load.

To build it yourself:

```sh
./gradlew assembleRelease
```

## Status

Alpha, tried on the Xiaomi 17 Pro and the Xiaomi MIX Flip's outer screen. Not tested on the always-on display yet.

## Credits

- [Lewewe](https://github.com/Lewewe): development

Support development: [Ko-fi](https://ko-fi.com/yzc26623) (international) · [Afdian](https://afdian.com/a/yzc26623) (mainland China) · License: [AGPL-3.0](LICENSE)
