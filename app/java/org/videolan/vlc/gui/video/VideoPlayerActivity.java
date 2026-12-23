package org.videolan.vlc.gui.video;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/** Receives what an app sends to VLC and passes it on to Glass Media's player. */
public class VideoPlayerActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Intent in = getIntent();
        Log.d("VlcShim", "got " + in + " type=" + in.getType() + " extras=" + dump(in.getExtras()));
        Uri data = in.getData();
        if (data == null && in.getExtras() != null) { // some apps put the link in an extra instead
            for (String k : in.getExtras().keySet()) {
                Object v = in.getExtras().get(k);
                if (v instanceof Uri) { data = (Uri) v; break; }
                if (v instanceof String && ((String) v).startsWith("http")) { data = Uri.parse((String) v); break; }
            }
        }
        if (data != null) {
            String title = in.getStringExtra("title");
            if (title == null) title = in.getStringExtra("android.intent.extra.TITLE");
            Intent out = new Intent(Intent.ACTION_VIEW, data)
                    .setComponent(new ComponentName("com.mo.glassmedia", "com.mo.glassmedia.PlayerActivity"))
                    .putExtra("live", false); // a movie, not a live channel: keep the seek bar
            if (title != null) out.putExtra("title", title);
            if (in.hasExtra("position") && !in.getBooleanExtra("from_start", false)) { // "Play" = from the start, "Resume" = from position
                Object pos = in.getExtras().get("position"); // milliseconds, as an int or a long
                if (pos instanceof Number) out.putExtra("position", ((Number) pos).longValue());
            }
            try { startActivity(out); } catch (Exception e) { Log.w("VlcShim", "Glass Media is not installed", e); }
        }
        finish();
    }

    private static String dump(Bundle e) {
        if (e == null) return "none";
        StringBuilder s = new StringBuilder();
        for (String k : e.keySet()) s.append(k).append('=').append(e.get(k)).append(' ');
        return s.toString();
    }
}
