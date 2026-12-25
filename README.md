# FF DRAG BOOSTER V3 — Web + Android source

## What's included
- `dashboard/`: Next.js web dashboard with install CTA, profile selection, pairing form UI, and deep-link handoff.
- `android/`: native Kotlin/Jetpack Compose companion without a Shizuku dependency.
- Android app detects device model, Android API, display refresh rate and thermal status.
- App opens Android Developer Options and Wi-Fi settings.
- App profile buttons show safe performance guidance and do not alter game files or aim/recoil.

## Important technical limitation (read before publishing)
This V3 is a source scaffold, not a completed wireless ADB controller.
Android does not expose a public API for an ordinary app to perform Wireless Debugging
pairing and obtain ADB shell privileges. A real implementation needs a maintained
ADB client library implementing Android's pairing protocol and ADB transport, followed
by explicit user consent. Merely collecting an IP, port and pairing code in a form
does not establish a connection. This build intentionally does not claim pairing or
system activation succeeded. It does not use Shizuku, root, or exploit techniques.

The Android app cannot modify protected global settings without a privileged channel.
Current profile buttons are safe guidance/status only. To make one-tap system changes,
integrate a legitimate local ADB pairing client and constrain commands to documented,
reversible Android settings. Do not add game-memory, recoil, aim, hitbox, touch-injection,
or anti-cheat manipulation.

## Build Android APK
1. Open `android/` in Android Studio.
2. Sync Gradle.
3. Build > Generate Signed Bundle / APK > APK.
4. Sign the release APK.
5. Copy the signed APK to `dashboard/public/ff-drag-booster.apk`.
6. Redeploy the dashboard. The Install button then downloads the APK; Android still asks
   the user to confirm installation.

## Run / deploy website
```bash
cd dashboard
npm install
npm run dev
```
Deploy `dashboard/` as the Next.js project root on Vercel.

## Deep links
The website uses `ffdragbooster://...` links. Register an intent filter in AndroidManifest
before expecting these links to open the app. The current app intentionally does not claim
to process web-originated actions; add a verified, allow-listed deep-link handler before
enabling remote profile requests.

## Compatibility
The project targets Android API 26+ at compile SDK 35. Actual support depends on OEM
firmware. Android 11+ generally provides Wireless Debugging UI; pairing transport is
not implemented in this scaffold.
