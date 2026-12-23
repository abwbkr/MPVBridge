# MPV Bridge for AnimeTail

A minimal Android adapter with package `is.xyz.mpv` and exported `is.xyz.mpv.MPVActivity`. It forwards explicit VIEW requests to the unmodified MPV Extended package `app.marlboroadvance.mpvex`, activity `app.marlboroadvance.mpvex.ui.player.PlayerActivity`.

## Using MPVBridge
1. Download `MPVBridge` from the successful workflow run's Artifacts.
2. Install official MPV Extended, then install the bridge. Do not install original mpv-android simultaneously: both use `is.xyz.mpv`.
3. In AnimeTail select the mpv-android external player and test a simple public video URL first.

## Limitations and safety
- The bridge forwards the Intent, including headers and subtitle extras, unchanged except for the destination and URI read grant.
- The bridge forwards the **actual** result code and data from MPV Extended. It never invents playback progress. AnimeTail may not update watched progress if MPV Extended does not return the expected RESULT_OK and extras.
-Do not install original mpv-android simultaneously: both use `is.xyz.mpv`.
