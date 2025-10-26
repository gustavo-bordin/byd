package com.a.a.d.d.e;

import android.graphics.Bitmap;
import com.a.a.d.b.a.c;
import com.a.a.d.e;
import com.a.a.d.f;
import com.a.a.g.b;
import java.io.File;
import java.io.InputStream;

public class g implements b<com.a.a.d.c.g, a> {
    private final e<File, a> a;
    private final e<com.a.a.d.c.g, a> b;
    private final f<a> c;
    private final com.a.a.d.b<com.a.a.d.c.g> d;

    public g(b<com.a.a.d.c.g, Bitmap> bVar, b<InputStream, com.a.a.d.d.d.b> bVar2, c cVar) {
        c cVar2 = new c(bVar.b(), bVar2.b(), cVar);
        this.a = new com.a.a.d.d.c.c(new e(cVar2));
        this.b = cVar2;
        this.c = new d(bVar.d(), bVar2.d());
        this.d = bVar.c();
    }

    public e<File, a> a() {
        return this.a;
    }

    public e<com.a.a.d.c.g, a> b() {
        return this.b;
    }

    public com.a.a.d.b<com.a.a.d.c.g> c() {
        return this.d;
    }

    public f<a> d() {
        return this.c;
    }
}
