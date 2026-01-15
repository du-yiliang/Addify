@echo off
setlocal enabledelayedexpansion

REM Set Android SDK path
set ANDROID_HOME=%~dp0android-sdk
set SDK_BIN=%ANDROID_HOME%\cmdline-tools\latest\bin

REM List of licenses to accept
set LICENSES=android-sdk-license android-googletv-license android-sdk-preview-license google-gdk-license mips-android-sysimage-license
echo y | %SDK_BIN%\sdkmanager --licenses --sdk_root="%ANDROID_HOME%"

REM Install required SDK components
%SDK_BIN%\sdkmanager "platform-tools" "platforms;android-33" "build-tools;33.0.2" --sdk_root="%ANDROID_HOME%" --verbose