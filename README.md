# یادِ کربلا (Yaad-e-Karbala)

An Android PDF reader for **یادِ کربلا** built with **ELPL** (`elplc`), featuring bookmark management, accessibility scaling, a poster-style home-screen widget, and optional Google Play In-App Donations.

## Highlights

* **Reader & Navigation:** Asset-backed PDF reading (`ydk.pdf`) with page slider scrubbing, index jump, night/sepia/day reading modes, and persisted last-read page (`last_page` in `ydk_reader_prefs`).
* **Bookmarks Drawer (`BookmarksDrawerController`):** Slide-out drawer listing saved pages (`bookmark_<page>`) with direct jump navigation and low-vision-aware row sizing.
* **Accessibility & Guide:** Persisted Low Vision Mode with `1.25x` / `1.5x` scale presets, top-bar hide/show toggle, first-run onboarding (`onboarding_v5_done`), and bilingual (Urdu / English) reader guide.
* **Home-Screen Widget (`YaadEKarbalaWidget`):** High-contrast poster card (red, yellow, black, and white) showing the current page and saved bookmark count, launching `MainActivity` straight to `target_page` and refreshing on page/bookmark changes.
* **Optional Donations (`DonationBillingManager`):** Google Play Billing Library `8.0.0` flow with a pre-purchase prompt, `PendingPurchasesParams` one-time product support, immediate acknowledgement, and startup recovery queries for unacknowledged purchases.
* **In-App Updates:** Play Core `AppUpdateManager` integration for checking and resuming updates.

## Project Structure

* `MainActivity.elpl` — Reader lifecycle, controls, `More` options dialog, widget intent/refresh hooks, and billing lifecycle wiring.
* `BookmarksDrawerController.elpl` — Bookmarks drawer rendering, animations, and row-click handling.
* `DonationBillingManager.elpl` — Billing Client 8.0.0 connection, pre-purchase dialog, acknowledgement, and purchase recovery.
* `YaadEKarbalaWidget.elpl` — `AppWidgetProvider` and `refreshAll` broadcast helper.
* `GuideController.elpl` & `OnBoardingActivity.elpl` — Guided tour and first-run onboarding.
* `res/layout/sheet_more_options.xml` — Reader options modal/card layout.
* `res/layout/widget_yaad_e_karbala.xml` & `res/xml/yaad_e_karbala_widget_info.xml` — Home-screen widget layout and provider metadata.
* `AndroidManifest.xml` — Activity, messaging service, and widget receiver declarations.

## Setup & Build Notes

1. **Gradle / ELPL Plugin:** Ensure the ELPL Gradle plugin (`io.github.mujtabaishaq5.elpl`) and `com.android.billingclient:billing:8.0.0` are configured in `app/build.gradle.kts` (or `build.gradle`).
2. **Build & Install:**
   ```bash
   ./gradlew assembleDebug
   ```
   For release builds, verify signing configs and `versionCode` / `versionName` before generating the APK/AAB.

## SharedPreferences Keys

* `ydk_reader_prefs`: `last_page`, `bookmark_<page>`, `low_vision_mode`, `low_vision_level`, `top_bar_hidden`, `guide_v5_shown`, `reader_guide_urdu`.
* `ydk_prefs`: `onboarding_v5_done`, `elpl_first_launch_shown`, and optional donation status flags.

## License

Apache-2.0
