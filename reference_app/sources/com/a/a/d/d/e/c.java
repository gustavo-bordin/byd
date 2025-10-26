package com.a.a.d.d.e;

import android.graphics.Bitmap;
import com.a.a.d.c.g;
import com.a.a.d.d.a.l;
import com.a.a.d.d.a.o;
import com.a.a.d.e;
import java.io.InputStream;

public class c implements e<g, a> {
    private static final b a = new b();
    private static final a b = new a();
    private final e<g, Bitmap> c;
    private final e<InputStream, com.a.a.d.d.d.b> d;
    private final com.a.a.d.b.a.c e;
    private final b f;
    private final a g;
    private String h;

    static class a {
        a() {
        }

        public InputStream a(InputStream inputStream, byte[] bArr) {
            return new o(inputStream, bArr);
        }
    }

    static class b {
        b() {
        }

        public l.a a(InputStream inputStream) {
            return new l(inputStream).b();
        }
    }

    public c(e<g, Bitmap> eVar, e<InputStream, com.a.a.d.d.d.b> eVar2, com.a.a.d.b.a.c cVar) {
        this(eVar, eVar2, cVar, a, b);
    }

    c(e<g, Bitmap> eVar, e<InputStream, com.a.a.d.d.d.b> eVar2, com.a.a.d.b.a.c cVar, b bVar, a aVar) {
        this.c = eVar;
        this.d = eVar2;
        this.e = cVar;
        this.f = bVar;
        this.g = aVar;
    }

    private a a(g gVar, int i, int i2, byte[] bArr) {
        return gVar.a() != null ? b(gVar, i, i2, bArr) : b(gVar, i, i2);
    }

    private a a(InputStream inputStream, int i, int i2) {
        com.a.a.d.b.l<com.a.a.d.d.d.b> a2 = this.d.a(inputStream, i, i2);
        if (a2 == null) {
            return null;
        }
        com.a.a.d.d.d.b b2 = a2.b();
        return b2.e() > 1 ? new a((com.a.a.d.b.l<Bitmap>) null, a2) : new a(new com.a.a.d.d.a.c(b2.b(), this.e), (com.a.a.d.b.l<com.a.a.d.d.d.b>) null);
    }

    private a b(g gVar, int i, int i2) {
        com.a.a.d.b.l<Bitmap> a2 = this.c.a(gVar, i, i2);
        if (a2 != null) {
            return new a(a2, (com.a.a.d.b.l<com.a.a.d.d.d.b>) null);
        }
        return null;
    }

    private a b(g gVar, int i, int i2, byte[] bArr) {
        InputStream a2 = this.g.a(gVar.a(), bArr);
        a2.mark(2048);
        l.a a3 = this.f.a(a2);
        a2.reset();
        a a4 = a3 == l.a.GIF ? a(a2, i, i2) : null;
        return a4 == null ? b(new g(a2, gVar.b()), i, i2) : a4;
    }

    public com.a.a.d.b.l<a> a(g gVar, int i, int i2) {
        com.a.a.j.a a2 = com.a.a.j.a.a();
        byte[] b2 = a2.b();
        try {
            a a3 = a(gVar, i, i2, b2);
            if (a3 != null) {
                return new b(a3);
            }
            return null;
        } finally {
            a2.a(b2);
        }
    }

    public String a() {
        if (this.h == null) {
            this.h = this.d.a() + this.c.a();
        }
        return this.h;
    }
}
