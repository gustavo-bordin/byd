package org.greenrobot.eventbus.android;

import android.util.Log;
import java.util.logging.Level;
import org.greenrobot.eventbus.g;

public class c implements g {
    private final String a;

    public c(String str) {
        this.a = str;
    }

    private int a(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            return intValue < 500 ? 2 : 3;
        }
        if (intValue < 900) {
            return 4;
        }
        return intValue < 1000 ? 5 : 6;
    }

    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(a(level), this.a, str);
        }
    }

    public void a(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int a2 = a(level);
            String str2 = this.a;
            Log.println(a2, str2, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
