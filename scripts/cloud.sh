#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../platforms/android"
case ${1:-check} in
  setup|check|gradle) mode=${1:-check} ;;
  *) echo "Usage: bash scripts/cloud.sh [setup|check|gradle TASK...]" >&2; exit 2 ;;
esac
[[ $(uname -sm) == "Linux x86_64" ]] || { echo "Requires Linux x86_64" >&2; exit 1; }
cache=$HOME/.cache/mantra
export ANDROID_HOME=$cache/sdk ANDROID_SDK_ROOT=$cache/sdk MANTRA_UCD7_DIR=$cache/ucd7
export PATH="$ANDROID_HOME/platform-tools:$PATH"
select_java() {
  local dir
  for dir in "${JAVA_HOME:-}" /usr/lib/jvm/java-17-openjdk-amd64 /opt/java/17* "$(dirname "$(dirname "$(readlink -f "$(command -v javac || true)")")")"; do
    if [[ -n $dir && -x $dir/bin/javac && $("$dir/bin/javac" -version 2>&1) == javac\ 17.* ]]; then
      export JAVA_HOME=$dir PATH="$dir/bin:$PATH"
      return 0
    fi
  done
  return 1
}
if ! select_java; then
  if [[ $mode == setup && $EUID == 0 ]]; then
    apt-get update
    DEBIAN_FRONTEND=noninteractive apt-get install -y --no-install-recommends openjdk-17-jdk-headless
  fi
  select_java || { echo "Set JAVA_HOME to a JDK 17 installation." >&2; exit 1; }
fi

fetch() {
  local file=$cache/$1 url=$2 hash=$3
  if ! echo "$hash  $file" | sha256sum --check --status 2>/dev/null; then
    curl --fail --location --silent --show-error --retry 3 "$url" -o "$file.part"
    echo "$hash  $file.part" | sha256sum --check
    mv "$file.part" "$file"
  fi
}

if [[ $mode == setup ]]; then
  mkdir -p "$MANTRA_UCD7_DIR" "$ANDROID_HOME/cmdline-tools"
  tools=$ANDROID_HOME/cmdline-tools/13114758
  if [[ ! -x $tools/bin/sdkmanager ]]; then
    fetch tools.zip https://dl.google.com/android/repository/commandlinetools-linux-13114758_latest.zip \
      7ec965280a073311c339e571cd5de778b9975026cfcbe79f2b1cdcb1e15317ee
    tmp=$(mktemp -d "$cache/tools.XXXXXX")
    unzip -q "$cache/tools.zip" -d "$tmp"
    mv "$tmp/cmdline-tools" "$tools"
    rmdir "$tmp"
  fi
  if [[ ! -s $ANDROID_HOME/licenses/android-sdk-license && ${MANTRA_ACCEPT_ANDROID_LICENSE:-} != yes ]]; then
    echo "Review the Android SDK terms at https://developer.android.com/studio#downloads and set MANTRA_ACCEPT_ANDROID_LICENSE=yes if accepted." >&2
    exit 1
  fi
  packages=('platforms;android-36' 'build-tools;35.0.0' platform-tools)
  if [[ ${MANTRA_ACCEPT_ANDROID_LICENSE:-} == yes ]]; then
    "$tools/bin/sdkmanager" --sdk_root="$ANDROID_HOME" "${packages[@]}" < <(printf 'y\n%.0s' {1..20})
  else
    "$tools/bin/sdkmanager" --sdk_root="$ANDROID_HOME" "${packages[@]}" </dev/null
  fi
  fetch UCD.zip https://www.unicode.org/Public/zipped/7.0.0/UCD.zip \
    9c9d92ec9f011691d6d22d2c2d3e5825f50e4f8d6f85c2c2bc01705f085e2af6
  unzip -p "$cache/UCD.zip" NormalizationTest.txt > "$MANTRA_UCD7_DIR/NormalizationTest.txt"
fi

echo "82aa6c3ecfc45b6467f8f6f7af63e8fcd434b0483c1ee1426cc9c5fa16590922  $MANTRA_UCD7_DIR/NormalizationTest.txt" | sha256sum --check
test -s "$ANDROID_HOME/platforms/android-36/android.jar"
test -x "$ANDROID_HOME/build-tools/35.0.0/aapt2"
test -x "$ANDROID_HOME/platform-tools/adb"
if [[ $mode == gradle ]]; then
  shift
  exec ./gradlew --offline "$@"
fi
tasks=(verifyBuildGraph :domain:test testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug)
if [[ $mode == setup ]]; then
  ./gradlew --no-daemon "${tasks[@]}"
fi
exec ./gradlew --offline --no-daemon "${tasks[@]}"
