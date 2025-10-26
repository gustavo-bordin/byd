package com.a.a.d.d.e;

import android.graphics.Bitmap;
import com.a.a.d.b.l;

public class b implements l<a> {
    private final a a;

    public b(a aVar) {
        if (aVar == null) {
            throw new NullPointerException("Data must not be null");
        }
        this.a = aVar;
    }

    /* renamed from: a */
    public a b() {
        return this.a;
    }

    public int c() {
        return this.a.a();
    }

    public void d() {
        l<Bitmap> b = this.a.b();
        if (b != null) {
            b.d();
        }
        l<com.a.a.d.d.d.b> c = this.a.c();
        if (c != null) {
            c.d();
        }
    }
}
