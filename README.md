# IRIS Music Haptics Core

[IRIS Music](https://github.com/WWRJ3321/IRISMusic) 音乐触感的节拍检测器，单独拆出来开源。

纯 Kotlin，不依赖 Android，不读设置，也不碰马达。你喂给它频谱帧，它告诉你哪一帧该震、震多重。

## 它做什么

- 输入：每个分析帧（约 11.6 ms）的低音 dB、全频 dB、宽频谱通量、高频谱通量
- 输出：`Beat`，分三类：LOW 底鼓 / MID 中频（吉他、钢琴、军鼓）/ HIGH 高频，带力度、幅度系数和建议时长
- 确定性：同样的输入一定得到同样的输出，可以离线回放、写单元测试
- 按流时间计时，不看系统时钟；中间断帧会自动重置

## 用法

```kotlin
val detector = BeatDetector(BeatDetector.Config(sensitivity = 5))

// 每来一帧分析结果：
val beat = detector.push(
    BeatDetector.Frame(kickDb, totalDb, flux, fluxHigh),
    frameMs
)
beat?.let {
    // 按音频输出延迟排好时间，再交给震动马达
}
```

FFT、频谱通量和马达驱动由你自己的应用负责。IRIS Music 里的做法是：Visualizer/PCM → SpectrumAnalyzer → BeatDetector → 按输出延迟调度 → Vibrator。

## 引入

JitPack：

```kotlin
repositories { maven("https://jitpack.io") }
dependencies { implementation("com.github.WWRJ3321:IRISMusic-Haptics-Core:v0.1.0") }
```

## 状态

0.1.0，早期版本。

- 参数是在 6 首歌上调的，在作者自己的手机上实测过
- 还没有在其他品牌机型上验证，也还没有 CPU 和功耗数据
- 接口在 1.0 之前可能还会改

## 构建

```
./gradlew test
```

需要 JDK 17。

## 许可

Apache License 2.0，Copyright (C) 2026 WWRJ。

IRIS Music 主程序是 GPL-3.0；这个检测器以 Apache-2.0 单独授权。

---

**English:** A pure-Kotlin, Android-free beat detector that drives the music haptics in IRIS Music. Feed it per-frame spectrum features; it returns LOW/MID/HIGH beats with strength and suggested duration. Deterministic and unit-tested. Apache-2.0. Early (0.1.0): tuned on 6 songs, not yet verified across phone brands.
