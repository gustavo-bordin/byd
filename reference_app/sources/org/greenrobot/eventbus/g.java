package org.greenrobot.eventbus;

import java.io.PrintStream;
import java.util.logging.Level;

public interface g {

    public static class a {
        public static g a() {
            return org.greenrobot.eventbus.android.a.a() ? org.greenrobot.eventbus.android.a.b().a : new b();
        }
    }

    public static class b implements g {
        public void a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        public void a(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    void a(Level level, String str);

    void a(Level level, String str, Throwable th);
}
