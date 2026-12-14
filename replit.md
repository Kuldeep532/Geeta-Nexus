# Gita Nexus

A focused Bhagavad Gita reading app with a built-in mantra japa counter.

## App scope

The app is intentionally limited to the following user-facing features:

- Bhagavad Gita: all 18 chapters and 700 verses.
- Verse reader: Sanskrit text, transliteration and translation where available.
- Daily verse.
- Search across Gita verses.
- Bookmarks saved on the device for guests and synced to the signed-in account when available.
- Optional account access for sign-in and sign-out.
- Continue reading from the last opened verse.
- Mantra japa with an editable mantra, persistent counter and 108-count progress.
- Essential privacy, terms and app information screens.

Temple, other scripture libraries, AI chat, quiz, notes, reading plans, deity discovery, profile and social/community sections are not part of the app experience.

## Architecture

| Module | Purpose |
| --- | --- |
| `shared/` | Kotlin Multiplatform models, repository contracts and network data access |
| `androidApp/` | Android application and Jetpack Compose screens |
| `iosApp/` | iOS app entry point |

## Data and privacy

- Mantra text, japa count and last-read verse are stored locally on the device.
- Guest bookmarks are stored locally; signed-in bookmarks are synced to the account.
- API credentials must never be committed to source control.
- Existing public Bhagavad Gita data source is configured in `AppConfig.kt`.

## Accessibility

- Use Jetpack Compose Material 3.
- Interactive controls must have clear labels for TalkBack.
- Keep reading controls, focus order and text sizing accessible.
- Avoid decorative emoji-only labels.

## Build

Android debug build:

```bash
gradle :androidApp:assembleDebug (Gradle 8.7)
```

The GitHub Actions workflow builds the Android debug APK on pushes and pull requests targeting `main`.
