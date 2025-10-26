package com.a.a.d.b;

import android.os.Looper;
import com.a.a.d.c;

class h<Z> implements l<Z> {
    private final l<Z> a;
    private final boolean b;
    private a c;
    private c d;
    private int e;
    private boolean f;

    interface a {
        void b(c cVar, h<?> hVar);
    }

    h(l<Z> lVar, boolean z) {
        if (lVar == null) {
            throw new NullPointerException("Wrapped resource must not be null");
        }
        this.a = lVar;
        this.b = z;
    }

    /* access modifiers changed from: package-private */
    public void a(c cVar, a aVar) {
        this.d = cVar;
        this.c = aVar;
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        return this.b;
    }

    public Z b() {
        return this.a.b();
    }

    public int c() {
        return this.a.c();
    }

    public void d() {
        if (this.e > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (this.f) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        } else {
            this.f = true;
            this.a.d();
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (this.f) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        } else if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new IllegalThreadStateException("Must call acquire on the main thread");
        } else {
            this.e++;
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        if (this.e <= 0) {
            throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
        } else if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new IllegalThreadStateException("Must call release on the main thread");
        } else {
            int i = this.e - 1;
            this.e = i;
            if (i == 0) {
                this.c.b(this.d, this);
            }
        }
    }
}
