# GLASS Player Bridge

**This is not VLC**, and it is not affiliated with or endorsed by VideoLAN. It contains no VLC code. If you want VLC, get it from [videolan.org](https://www.videolan.org/vlc/).

Some Android TV apps offer VLC as their only external player and start it by its exact package and activity name. This one-class app answers to those names and passes the video to [GLASS Media Player](https://github.com/mo-adel889999/glass-media-player).

## Read this first

- Its package name is `org.videolan.vlc`, because that is what the other apps look for. **It therefore cannot be installed next to the real VLC**, and must never be offered to anyone as VLC.
- For that reason there is no ready-made APK here, only the source.

## What it passes on

| From the calling app | To GLASS Media Player |
|---|---|
| The video address (intent data, or the first `Uri` or `http…` text among the extras) | intent data |
| `title` or `android.intent.extra.TITLE` | `title` |
| `position` in milliseconds, unless `from_start` is true | `position` |

If GLASS Media Player is not installed, it writes a warning to the log and closes. It does not report the final position back to the calling app.

## Build

Needs JDK 17, Android SDK platform 36, and Android 9 (API 28) or later on the TV.

```bash
./gradlew :app:assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Licence

No licence has been chosen yet, so all rights are reserved. VLC and VideoLAN are trademarks of their owner.
