package is.xyz.mpv;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

/** Transparent, explicit-intent adapter. Does not impersonate playback results. */
public final class MPVActivity extends Activity {
    private static final int PLAYER_REQUEST = 100;
    private static final String TARGET_PACKAGE = "app.marlboroadvance.mpvex";
    private static final String TARGET_ACTIVITY = TARGET_PACKAGE + ".ui.player.PlayerActivity";
    private boolean launched;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        if (state != null) {
            launched = state.getBoolean("launched", false);
            if (launched) return;
        }
        Intent incoming = getIntent();
        Uri uri = incoming == null ? null : incoming.getData();
        if (uri == null) { fail("No video URI supplied"); return; }
        Intent outgoing = new Intent(incoming);
        outgoing.setComponent(new ComponentName(TARGET_PACKAGE, TARGET_ACTIVITY));
        outgoing.setAction(Intent.ACTION_VIEW);
        // Preserve original data, MIME type, extras, ClipData, and grant flags.
        // For content URIs, ClipData helps propagate URI permissions.
        if ("content".equals(uri.getScheme()) && outgoing.getClipData() == null) {
            outgoing.setClipData(android.content.ClipData.newRawUri("video", uri));
        }
        outgoing.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try {
            launched = true;
            startActivityForResult(outgoing, PLAYER_REQUEST);
        } catch (ActivityNotFoundException | SecurityException e) {
            launched = false;
            fail("MPV Extended is missing or cannot be opened");
        }
    }

    @Override protected void onSaveInstanceState(Bundle out) {
        out.putBoolean("launched", launched);
        super.onSaveInstanceState(out);
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == PLAYER_REQUEST) {
            // Only forward the actual result. Never synthesize RESULT_OK or progress.
            setResult(result, data);
            finish();
        }
    }

    private void fail(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
        setResult(RESULT_CANCELED);
        finish();
    }
}
