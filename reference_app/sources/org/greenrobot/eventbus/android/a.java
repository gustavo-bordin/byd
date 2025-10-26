package org.greenrobot.eventbus.android;

import org.greenrobot.eventbus.g;
import org.greenrobot.eventbus.h;

public abstract class a {
    private static final a c = (b.a() ? b.c() : null);
    public final g a;
    public final h b;

    public a(g gVar, h hVar) {
        this.a = gVar;
        this.b = hVar;
    }

    public static boolean a() {
        return c != null;
    }

    public static a b() {
        return c;
    }
}
