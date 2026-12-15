> **这是非官方的第三方修改版（fork），不是作者发布的版本。**
>
> - 来源：[lavande16/Apple-Music-For-Android-TV](https://github.com/lavande16/Apple-Music-For-Android-TV)（V84）
> - 本项目在上游基础上加了**全局夜间亮度**（顶部胶囊栏最右的月亮按钮，关 / 高 / 中 / 低，切换带渐变），并统一了应用图标、启动画面与界面细节
> - 包名已改为 `com.applemusic.lavande.night`，可与官方版同时安装
> - 代码按上游 **GPL-3.0** 许可证分发；改动清单与安装说明见 [夜间版发布说明.md](夜间版发布说明.md)
> - 与 Apple Inc. 无任何隶属关系；“Apple Music”等商标归其权利人所有
> - 需要有你自己有效的 Apple Music 订阅与令牌才能播放完整曲目，本项目不包含任何账号或密钥

---

# Apple Music For Android TV

当前源码版本 / Current source version: **V84 Release (versionCode 112)**.

**将喜欢的旋律带入客厅。**  
**Bring your favourite music to the big screen.**

[中文](#中文) · [English](#english) · [官网 / Website](https://applemusictv.pages.dev/) · [上游项目 / Upstream](https://github.com/JObersi10/apple-music-tv)

![Apple Music TV 在客厅大屏上的聆听体验 / Apple Music TV on a living-room screen](images/project/cover.avif)

## 夜间亮度 / Night dimming

晚上在大屏上换歌、搜索时，整块屏幕会晃眼。这个版本加了一层**全局**压暗：播放页、浏览、资料库、搜索页一起变暗，切换页面不会闪回全亮。

![播放页夜间亮度开关对比](images/night/night-compare-player.png)

档位按**亮度**命名：`关闭`（原样）→ `高`（轻微）→ `中` → `低`（最暗），四个状态循环可选。

![四档亮度对比](images/night/night-levels.png)

入口是顶部胶囊栏最右侧的月亮按钮：光标移过去和别的标签一样是白底胶囊，点一下暗一档，到头回到关闭。

![顶栏按钮位置](images/night/night-capsule.png)

设置 → 外观 → 夜间亮度 里也能调，「+」「−」到头会循环，不会卡在两端。

浏览页同样生效，所以从播放页返回去搜歌不会突然变亮：

![浏览页对比](images/night/night-compare-browse.png)

> 效果图为应用真实界面按各档不透明度（35% / 55% / 72%）叠加黑纱合成，与实际渲染一致；顶栏那张是按实机版式重绘的标注图。

---

## 中文

**好音乐，无边界。** 无需 Apple TV，让喜欢的旋律在家里的 Android 大屏上响起。

Apple Music For Android TV 是一款面向 Android 电视与大屏设备的非官方音乐应用。围绕客厅聆听场景，重新设计界面布局与遥控器交互，让浏览曲库、挑选歌单和欣赏歌词，都成为轻松自然的大屏体验。

### 为聆听而设计

- **遥控自如**：为电视与遥控器设计浏览和播放界面，坐在沙发上，也能轻松找到想听的音乐。
- **音乐随行**：从个人曲库、专属推荐到歌单、电台与编辑精选，将熟悉的音乐世界带入客厅。
- **流动光影**：从专辑封面中提取色彩，让光影柔和交融，搭配封面与歌词，营造沉浸式聆听氛围。
- **随心呈现**：选择浅色或深色界面，或从播放页进入封面墙，让音乐拥有不同的视觉表达。
- **不止电视**：也适配 Pad、折叠屏等 Android 大屏设备，从独处聆听到客厅分享，都能自在享受。

![大屏播放界面 / Now playing on the big screen](images/project/now-playing.webp)

### 开始使用

1. 从 [GitHub Releases](https://github.com/lavande16/Apple-Music-For-Android-TV/releases/latest) 或 [官网](https://applemusictv.pages.dev/) 下载 APK，安装到 Android 6.0 或以上的设备。
2. 将手机和电视接入同一 Wi-Fi，按照应用连接页的指引填写自己的 Apple Music 用户令牌。**请像密码一样保护令牌，不要分享或提交到仓库。**
3. 完整聆听需要有效的 Apple Music 订阅；未订阅时仅支持片段试听。

### 从源码构建

准备 JDK 17、Android SDK 35 和 Android Studio，然后执行：

```sh
cd android
./gradlew assembleDebug
```

输出位于 `android/app/build/outputs/apk/debug/`。源码中的 Release 构建配置使用本机 debug 签名配置以兼容原开发环境；其他开发者的本机密钥与官网 APK 的签名不同，通常不能覆盖安装。请自行配置适合自己发布用途的签名。开发与第三方依赖说明见 [CONTRIBUTING.md](CONTRIBUTING.md)、[第三方声明](THIRD_PARTY_NOTICES.md) 和 [Kawarp 声明](THIRD_PARTY_KAWARP.md)。

## English

**Great music belongs on every screen.** Bring your favourite music into the living room on your Android TV—no Apple TV required.

Apple Music For Android TV is an unofficial music app for Android TVs and large-screen devices. Its interface and remote controls are designed around living-room listening, making it easy to browse your library, choose a playlist, and follow the lyrics from the sofa.

### Designed for listening

- **Relax and browse:** navigate your music and playback controls with a TV remote.
- **Your music, together:** bring your library, recommendations, playlists, radio, and editorial selections into the living room.
- **Colours in motion:** colours drawn from album artwork blend into a flowing background, bringing the cover and lyrics together in an immersive listening experience.
- **Make it yours:** choose light or dark appearance, or open the cover wall from the player for a different view of your music.
- **Beyond the TV:** enjoy the experience on Android tablets and foldables too, whether listening alone or sharing music at home.

![电视上的艺人页面 / Artist page on a TV](images/project/tv.webp)

### Get started

1. Download the APK from [GitHub Releases](https://github.com/lavande16/Apple-Music-For-Android-TV/releases/latest) or the [website](https://applemusictv.pages.dev/) and install it on a device running Android 6.0 or later.
2. Connect your phone and TV to the same Wi-Fi network, then follow the app's connection instructions to enter your own Apple Music user token. **Treat this token like a password; never share it or commit it to a repository.**
3. Full playback requires an active Apple Music subscription. Without one, only previews are available.

### Build from source

Install JDK 17, Android SDK 35 and Android Studio, then run:

```sh
cd android
./gradlew assembleDebug
```

The APK is written to `android/app/build/outputs/apk/debug/`. The archived Release configuration uses the local debug signing configuration to match the original development environment. Your local key will differ from the website APK's signing key, so an in-place upgrade will generally not work. Configure your own signing for releases. See [CONTRIBUTING.md](CONTRIBUTING.md), [third-party notices](THIRD_PARTY_NOTICES.md), and [Kawarp attribution](THIRD_PARTY_KAWARP.md).

## 致谢与许可 / Credits and license

本项目基于 [JObersi10/apple-music-tv](https://github.com/JObersi10/apple-music-tv) 修改，感谢原项目作者及所有贡献者。代码采用 [GPL-3.0](LICENSE)；第三方组件遵循各自许可，详见 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。

This project is modified from [JObersi10/apple-music-tv](https://github.com/JObersi10/apple-music-tv). Thanks to its author and contributors. The code is licensed under [GPL-3.0](LICENSE); third-party components retain their own licenses, as described in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

Apple Music For Android TV 是独立的非官方项目，与 Apple Inc. 无关联，亦未经其认可。Apple Music 及相关商标、音乐与封面的权利归各自权利人所有。本项目仅用于个人学习与研究。

Apple Music For Android TV is an independent, unofficial project, not affiliated with or endorsed by Apple Inc. Apple Music and related trademarks, music, and artwork belong to their respective owners. This project is intended for personal learning and research.
