package com.a.a.d.d.a;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.a.a.d.c.g;
import com.a.a.d.c.h;
import com.a.a.d.e;
import com.a.a.d.f;
import com.a.a.g.b;
import java.io.File;
import java.io.InputStream;

public class n implements b<g, Bitmap> {
    private final m a;
    private final e<File, Bitmap> b;
    private final f<Bitmap> c;
    private final h d;

    public n(b<InputStream, Bitmap> bVar, b<ParcelFileDescriptor, Bitmap> bVar2) {
        this.c = bVar.d();
        this.d = new h(bVar.c(), bVar2.c());
        this.b = bVar.a();
        this.a = new m(bVar.b(), bVar2.b());
    }

    public e<File, Bitmap> a() {
        return this.b;
    }

    public e<g, Bitmap> b() {
        return this.a;
    }

    public com.a.a.d.b<g> c() {
        return this.d;
    }

    public f<Bitmap> d() {
        return this.c;
    }
}
