package app.template.extension;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import java.time.LocalDate;

public class ShortsLimit {
    private static final int LIMIT_SEC = 10 * 60;

    public static void start(final Activity a) {
        final Handler h = new Handler(Looper.getMainLooper());
        h.post(new Runnable() {
            public void run() {
                if (a.isDestroyed()) return;
                tick(a);
                h.postDelayed(this, 1000);
            }
        });
    }

    private static void tick(Activity a) {
        if (!a.hasWindowFocus()) return;
        int id = a.getResources().getIdentifier("reel_recycler", "id", a.getPackageName());
        View shorts = id == 0 ? null : a.findViewById(id);
        if (shorts == null || !shorts.isShown()) return;

        SharedPreferences p = a.getSharedPreferences("shorts_limit", 0);
        String today = LocalDate.now().toString();
        int used = today.equals(p.getString("day", "")) ? p.getInt("used", 0) : 0;

        if (used >= LIMIT_SEC) {
            Toast.makeText(a, "Bas bro, aaj ke Shorts khatam", Toast.LENGTH_SHORT).show();
            a.onBackPressed();
            return;
        }
        p.edit().putString("day", today).putInt("used", used + 1).apply();
    }
}
