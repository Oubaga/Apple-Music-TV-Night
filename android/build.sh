#!/usr/bin/env bash
# 重新编译夜间版 APK。工具链（JDK 21 + Android SDK）放在 ~/Library/Caches/amtv-build。
set -euo pipefail
TOOLING="$HOME/Library/Caches/amtv-build"
export JAVA_HOME="$TOOLING/jdk-21.0.13.1+2/Contents/Home"
export ANDROID_HOME="$TOOLING/android-sdk"
export PATH="$JAVA_HOME/bin:$PATH"

cd "$(dirname "$0")"
printf 'sdk.dir=%s\n' "$ANDROID_HOME" > local.properties
./gradlew :app:assembleRelease --no-daemon "$@"
echo "产物: $(pwd)/app/build/outputs/apk/release/app-release.apk"
