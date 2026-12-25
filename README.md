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

The user must install the official Shizuku app. In this app, the setup buttons can open Developer Options, Wi-Fi settings, and Shizuku. The user must manually enable Wireless debugging, complete pairing in Shizuku, start the Shizuku service, and approve this app's permission. Android does not allow this app to silently enable Wireless debugging or read/submit the pairing code. On some devices, Developer Options must first be enabled by tapping Build number in About phone. Some OEMs restrict commands. Without Shizuku permission, this project cannot change system settings.

The Vercel site is informational only. It cannot remotely control a phone or activate device settings. Device actions stay local inside the Android app and require explicit user approval.

## Build APK
Open `android/` in Android Studio, sync Gradle, then Build > Build APK(s).
Use a signed release build before distributing publicly. Test on multiple Android/OEM versions.

## Deploy dashboard
Import the `dashboard/` directory into Vercel as the project root. Framework: Next.js.
No environment variables are required.


## Wireless Debugging setup flow
1. Install and open the official Shizuku app.
2. Tap **Open Developer Options** in FF DRAG BOOSTER.
3. Enable **Wireless debugging** manually (Android 11+; menu names vary by OEM).
4. Open Shizuku and follow its **Pairing** instructions. Use the pairing code shown by Android only inside Shizuku.
5. Start Shizuku's service.
6. Return to FF DRAG BOOSTER and tap **Check Shizuku Permission**, then approve the request.
7. Choose a safe device-performance profile or restore the saved settings.

The profiles do not modify Free Fire aim, recoil, hitboxes, damage, game memory, touch events, or anti-cheat.
