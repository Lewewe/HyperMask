<p align="center"><strong>English</strong> · <a href="README.zh-CN.md">简体中文</a></p>

<div align="center">
  <img src="docs/images/app-icon.png" alt="HyperMask app icon" width="128" height="128" />
  <h1>HyperMask</h1>
  <p><strong>A new track change for the big cover art</strong></p>
  <p>
    <a href="https://t.me/HyperMusicCoverEnhanced"><img alt="Official Telegram group" src="https://img.shields.io/badge/Telegram-Official_group-26A5E4?style=flat-square&amp;logo=telegram" /></a>
    <a href="https://t.me/HyperMusicCoverEnhancedChannel"><img alt="Official Telegram channel" src="https://img.shields.io/badge/Telegram-Official_channel-26A5E4?style=flat-square&amp;logo=telegram" /></a>
    <a href="LICENSE"><img alt="License AGPL-3.0" src="https://img.shields.io/badge/License-AGPL--3.0-ffaaa3?style=flat-square" /></a>
  </p>
</div>

> [!IMPORTANT]
> HyperMask is an extension of **[HyperMusicCover-Enhanced](https://github.com/Lewewe/HyperMusicCover-Enhanced)**. It's in alpha.

When the track changes, the old cover shrinks away to the top and fades, and the new one rises from behind the media player and lands with a small bounce. Go back a track and it plays the other way round.

## Requirements

- HyperMusicCover-Enhanced newer than v1.2.0, signed with the same key
- HyperOS with root and LSPosed, as HMC-E needs
- Android 15 or newer

## Install

1. Install the HyperMask APK from [Releases](https://github.com/Lewewe/HyperMask/releases).
2. Open HyperMusicCover-Enhanced's **Extensions** tab. The HyperMask card appears once it's installed.
3. Turn **HyperMask** on.

HyperMask has no scope of its own in LSPosed: HMC-E loads it inside System UI, and only when it's signed like HMC-E. A build signed with your own key won't load.

To build it yourself:

```sh
./gradlew assembleRelease
```

## Status

Alpha, tried on the Xiaomi 17 Pro. Not tested yet on the always-on display or the Xiaomi MIX Flip series.

## Credits

- [Lewewe](https://github.com/Lewewe): development

Support development: [Ko-fi](https://ko-fi.com/yzc26623) (international) · [Afdian](https://afdian.com/a/yzc26623) (mainland China) · License: [AGPL-3.0](LICENSE)
