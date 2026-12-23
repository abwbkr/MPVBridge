# MPV Bridge for AnimeTail

A minimal Android adapter with package `is.xyz.mpv` and exported `is.xyz.mpv.MPVActivity`. It forwards explicit VIEW requests to the unmodified MPV Extended package `app.marlboroadvance.mpvex`, activity `app.marlboroadvance.mpvex.ui.player.PlayerActivity`.

## Build from a phone using GitHub
1. Create an empty GitHub repository, upload all files preserving their paths, and commit to `main`.
2. Open Actions > Build APK > Run workflow (or push to main).
3. Download `MPVBridge-debug-APK` from the successful workflow run's Artifacts.
4. Install official MPV Extended, then install the bridge. Do not install original mpv-android simultaneously: both use `is.xyz.mpv`.
5. In AnimeTail select the mpv-android external player and test a simple public video URL first.

## Limitations and safety
- No original APK is modified; future updates of AnimeTail and MPV Extended can continue normally.
- The bridge forwards the Intent, including headers and subtitle extras, unchanged except for the destination and URI read grant. MPV Extended must actually support those extras for them to work.
- The bridge forwards the **actual** result code and data from MPV Extended. It never invents playback progress. AnimeTail may not update watched progress if MPV Extended does not return the expected RESULT_OK and extras.
- Content URI permissions can depend on how the originating provider grants access and may require testing.
- Debug APK is signed by the GitHub runner's debug keystore. A subsequent build may have a different signature and require uninstalling the previous bridge first.
- The project is untested on a real Android device. Verify behavior before relying on it for progress tracking.
