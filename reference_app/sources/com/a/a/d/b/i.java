package com.a.a.d.b;

import android.util.Log;
import com.a.a.h.e;

class i implements com.a.a.d.b.c.b, Runnable {
    private final com.a.a.i a;
    private final a b;
    private final a<?, ?, ?> c;
    private b d = b.CACHE;
    private volatile boolean e;

    interface a extends e {
        void b(i iVar);
    }

    private enum b {
        CACHE,
        SOURCE
    }

    public i(a aVar, a<?, ?, ?> aVar2, com.a.a.i iVar) {
        this.b = aVar;
        this.c = aVar2;
        this.a = iVar;
    }

    private void a(l lVar) {
        this.b.a((l<?>) lVar);
    }

    private void a(Exception exc) {
        if (c()) {
            this.d = b.SOURCE;
            this.b.b(this);
            return;
        }
        this.b.a(exc);
    }

    private boolean c() {
        return this.d == b.CACHE;
    }

    private l<?> d() {
        return c() ? e() : f();
    }

    private l<?> e() {
        l<?> lVar;
        try {
            lVar = this.c.a();
        } catch (Exception e2) {
            if (Log.isLoggable("EngineRunnable", 3)) {
                Log.d("EngineRunnable", "Exception decoding result from cache: " + e2);
            }
            lVar = null;
        }
        return lVar == null ? this.c.b() : lVar;
    }

    private l<?> f() {
        return this.c.c();
    }

    public void a() {
        this.e = true;
        this.c.d();
    }

    public int b() {
        return this.a.ordinal();
    }

    public void run() {
        Exception exc;
        if (!this.e) {
            l<?> lVar = null;
            try {
                exc = null;
                lVar = d();
            } catch (OutOfMemoryError e2) {
                if (Log.isLoggable("EngineRunnable", 2)) {
                    Log.v("EngineRunnable", "Out Of Memory Error decoding", e2);
                }
                exc = new j(e2);
            } catch (Exception e3) {
                if (Log.isLoggable("EngineRunnable", 2)) {
                    Log.v("EngineRunnable", "Exception decoding", e3);
                }
                exc = e3;
            }
            if (this.e) {
                if (lVar != null) {
                    lVar.d();
                }
            } else if (lVar == null) {
                a(exc);
            } else {
                a((l) lVar);
            }
        }
    }
}
