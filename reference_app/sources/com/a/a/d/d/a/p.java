package com.a.a.d.d.a;

import android.graphics.Bitmap;
import com.a.a.d.a;
import com.a.a.d.c.o;
import com.a.a.d.d.c.c;
import com.a.a.d.e;
import com.a.a.d.f;
import com.a.a.g.b;
import java.io.File;
import java.io.InputStream;

public class p implements b<InputStream, Bitmap> {
    private final q a;
    private final b b;
    private final o c = new o();
    private final c<Bitmap> d;

    public p(com.a.a.d.b.a.c cVar, a aVar) {
        this.a = new q(cVar, aVar);
        this.b = new b();
        this.d = new c<>(this.a);
    }

    public e<File, Bitmap> a() {
        return this.d;
    }

    public e<InputStream, Bitmap> b() {
        return this.a;
    }

    public com.a.a.d.b<InputStream> c() {
        return this.c;
    }

    public f<Bitmap> d() {
        return this.b;
    }
}
