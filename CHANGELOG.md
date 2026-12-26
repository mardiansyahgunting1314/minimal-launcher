# Changelog

All notable changes to this project are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and the
project uses [Semantic Versioning](https://semver.org/).

## [1.6.0] - 2026-12-26

**This version is signed with a new key, because the old one was lost. Uninstall Minimal
first, then install 1.6.0:** Android does not install it over 1.5.0 or older. Pinned apps
and settings start fresh. Later versions update normally.

### Added
- Indonesian and English for all text, dates included. Follows the phone (Indonesian if
  the phone is, English otherwise) until a language is chosen in Launcher settings.
- A short introduction on the first start: offline, no internet, no login, open source.
  It is shown once; Start, Back, Home or a tap outside closes it.
- About links to the author's GitHub page.

### Changed
- The app icon is adaptive, so it fills the launcher's shape on every supported Android
  version, and follows the wallpaper colours with themed icons on Android 13+.
- The lock screen notification has its own flat icon.

### Fixed
- After a phone-sized screen became tablet-sized, such as when a foldable opens, the
  launcher stayed locked to portrait in a narrow column. It now switches to the tablet
  layout and rotates.

## [1.5.0] - 2026-12-13

### Added
- Calendar sheet with *Day*, *Week* and *Month* views, previous/next and *Today*. Each
  lists the events of that period by day; tap a day in the grid for its schedule, an
  event to open it in the calendar app. Days with events have a dot, on Home too.
- Lock screen: date, clock and the next three events over the system lock screen when
  the screen turns on; swipe up to unlock with the system PIN or fingerprint. Turned on
  in Launcher settings; needs *Display over other apps*.
- Always-on clock: the same face as a screen saver while charging or docked, dimmed and
  moving slightly every minute.
- The setup and install scripts grant calendar access and *Display over other apps*,
  and set the always-on clock as screen saver.
- *Set as default launcher* in Launcher settings: the system's Home app dialog on
  Android 10+, the Home app setting otherwise (or when the dialog is refused). Shows a
  check mark once Minimal is the Home app.

### Fixed
- In the app list, a tap on an empty part of the screen, such as the side margins on a
  tablet in landscape, reached the hidden Home screen below and opened the calendar or
  screen time. The app list now keeps every touch, and Home is hidden while it is open.

## [1.4.0] - 2026-12-13

### Added
- Screen time per day or per week: a *Day* / *Week* switch on Home and in the detail
  sheet. Heavy and Addictive tags use the average per day in the week view.
- Calendar on Home: this week on phones, the month on tablets; tap for a month view
  with previous/next and a shortcut to the calendar app.
- About sheet with the credit "Aplikasi ini dibuat oleh Mardiansyah Gunting".

### Changed
- Every menu (long-press on an app, settings, screen time, essential apps, about) is
  now one bottom sheet with a grab handle, title and full-width rows.

### Fixed
- Swiping sideways over a pinned app opened it. Any move past the touch slop now
  cancels the tap, so only a real tap opens an app.
- Default pins find Phone, Messages and Calculator on Google and AOSP devices too.

## [1.3.0] - 2026-12-13

### Added
- Screen time on the Home screen: today's total with a level (Balanced, Moderate,
  High), the 7-day average, and the three most used apps tagged Heavy (1h+) or
  Addictive (2h+). Tap it for the full list of today's apps.
- Tablet layout: rotates freely, keeps content to a readable width, and in landscape
  shows the clock and screen time on the left with apps on the right.
- Launcher settings (long-press the clock): icon style, essential apps, screen time
  access, default home app.
- Essential apps: shows whether Brave, F-Droid and FUTO Keyboard are installed, and
  opens them or their official download page.
- `scripts/setup-device.sh`: installs the launcher, F-Droid and FUTO Keyboard (each
  APK checked against its signing certificate), opens Brave in the Play Store, and
  sets the default Home app, keyboard and browser.

### Changed
- All text is in English.
- New clock: date in small capitals above a large light-weight time; follows the
  device's 12/24-hour setting.
- Quieter typography and spacing throughout; a hairline under the search field.



### Added
- Coloured icons, drawn from the app's adaptive icon layers in a uniform circle.
- Icon style setting: long-press the clock to choose coloured or black-and-white icons.
- The keyboard opens as soon as the app list is shown; scrolling the list hides it.

## [1.1.0] - 2026-12-13

### Added
- Black-and-white theme on a solid black background.
- Flat white icons: the themed (monochrome) icon on Android 13+, otherwise a glyph
  traced from the icon.

### Changed
- Default pinned apps: Phone, Messaging, WhatsApp, Calculator.

## [1.0.0] - 2026-12-13

### Added
- Text-only home screen with clock, date and pinned apps over the wallpaper.
- Searchable A–Z app list opened by swiping up.
- Swipe down for notifications; long-press menu to pin, inspect or uninstall apps.

[1.6.0]: https://github.com/mardiansyahgunting1314/minimal-launcher/releases/tag/v1.6.0
[1.5.0]: https://github.com/mardiansyahgunting1314/minimal-launcher/releases/tag/v1.5.0
[1.4.0]: https://github.com/mardiansyah-gunting/android-launcher/releases/tag/v1.4.0
[1.3.0]: https://github.com/mardiansyah-gunting/android-launcher/releases/tag/v1.3.0
[1.2.0]: https://github.com/mardiansyah-gunting/android-launcher/releases/tag/v1.2.0
[1.1.0]: https://github.com/mardiansyah-gunting/android-launcher/releases/tag/v1.1.0
[1.0.0]: https://github.com/mardiansyah-gunting/android-launcher/releases/tag/v1.0.0
