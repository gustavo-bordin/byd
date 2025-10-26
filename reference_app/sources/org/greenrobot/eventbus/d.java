package org.greenrobot.eventbus;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.a.b;
import org.greenrobot.eventbus.android.a;
import org.greenrobot.eventbus.g;

public class d {
    private static final ExecutorService m = Executors.newCachedThreadPool();
    boolean a = true;
    boolean b = true;
    boolean c = true;
    boolean d = true;
    boolean e;
    boolean f = true;
    boolean g;
    boolean h;
    ExecutorService i = m;
    List<b> j;
    g k;
    h l;

    d() {
    }

    /* access modifiers changed from: package-private */
    public g a() {
        return this.k != null ? this.k : g.a.a();
    }

    /* access modifiers changed from: package-private */
    public h b() {
        if (this.l != null) {
            return this.l;
        }
        if (a.a()) {
            return a.b().b;
        }
        return null;
    }
}
