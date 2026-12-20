# Talking Heros (`com.x.talkingheros`)

**Talking Heros** by **X INC** — modernized 64-bit (`arm64-v8a` + `armeabi-v7a`) interactive character app rebuilt from recovered legacy Android APK assets, targeting modern Android (`targetSdk 35`, `minSdk 23`).

## Branches
- `main`: Clean modern Android Studio / Gradle project (`com.x.talkingheros`, OpenGL ES 3.0 3D character renderer, NDK 64-bit SoundTouch pitch-shifted voice engine, `MediaCodec`/`MediaMuxer` video recording, CI/CD release signing).
- `recovered-original`: Full `jadx` + `apktool` decompiled snapshot of the legacy 2019 APK preserved for source backup.
