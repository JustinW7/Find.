#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
export ANDROID_HOME="${ANDROID_HOME:-$HOME/Android/Sdk}"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
if [[ ! -d "$ANDROID_HOME/platforms/android-35" ]]; then
  echo 'Android SDK platform 35 is required. Install it using sdkmanager "platforms;android-35" "build-tools;35.0.0".'; exit 1
fi
G="$(command -v gradle || true)"
if [[ -x "$HOME/.gradle/wrapper/dists" ]]; then
  CACHED="$(find "$HOME/.gradle/wrapper/dists" -path '*/gradle-8.13/bin/gradle' -type f -print -quit)"
  if [[ -n "$CACHED" ]]; then G="$CACHED"; fi
fi
if [[ -z "$G" ]]; then echo 'Gradle 8.13 is required.'; exit 1; fi
"$G" --version
"$G" assembleDebug
printf '\nAPK: %s/app/build/outputs/apk/debug/app-debug.apk\n' "$PWD"
