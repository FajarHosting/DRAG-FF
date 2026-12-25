# FF DRAG BOOSTER

Safe Android-side performance companion for Free Fire / Free Fire MAX.

## Included
- Android app: Kotlin + Jetpack Compose + Shizuku permission flow.
- Vercel dashboard: Next.js informational web dashboard.
- Balanced, Performance, and Extreme labels; each uses the same conservative, supported Android-side requests.
- Backup and restore for settings the app changes.

## Important
This is not a cheat. It does not provide auto-headshot, aim assistance, recoil changes,
touch injection, hitbox/damage changes, game-memory access, game-file edits, or anti-cheat bypass.
No script can guarantee headshots. Results depend on hardware, firmware, temperature, FPS stability,
game settings, and player input.

The user must install and start the official Shizuku app, pair it through Android Developer Options >
Wireless debugging, start its service, then approve this app's permission. Shizuku is not an ADB
pairing replacement. Some OEMs restrict commands. Without Shizuku, this project cannot change system
settings.

The Vercel site is informational only. It cannot remotely control a phone. Device actions stay local
inside the Android app and require explicit user approval.

## Build APK
Open `android/` in Android Studio, sync Gradle, then Build > Build APK(s).
Use a signed release build before distributing publicly. Test on multiple Android/OEM versions.

## Deploy dashboard
Import the `dashboard/` directory into Vercel as the project root. Framework: Next.js.
No environment variables are required.
