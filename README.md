# Ashika Game — Android Demo

A native Android mini-game arcade prototype for **Android 6.0+ (API 23+)**.

## Included
- Dark, mobile-first Home / Games / Rewards / Profile navigation
- Offline guest profile
- Local virtual coin and points balance (SharedPreferences)
- Quick Tap score game
- Number Guess mini game
- Brain Teaser
- Daily virtual coin claim (once per local calendar day)
- Bronze / Silver / Gold demo progression
- No external game server or unknown APK endpoint configured

## Important
This is a **demo-only** game. Virtual coins have no monetary value. There are no real-money bets, deposits, withdrawals, cash prizes, or payment integrations. The initial uploaded APK was a WebView wrapper and did not contain its remote game bundle, so this project implements original offline mini-games rather than copying unavailable server-side game code or branding assets.

## Build
Open this repository in Android Studio with JDK 17 and Android SDK 35, then run the `app` configuration or execute:

```bash
gradle assembleDebug
```

A GitHub Actions workflow also builds a debug APK on pushes to `main` and on manual workflow dispatch. Download the `ashika-game-debug` artifact from the completed workflow run.

- Application ID: `com.ashika.game`
- Min SDK: 23
- Compile / Target SDK: 35
- Kotlin: 2.0.21
