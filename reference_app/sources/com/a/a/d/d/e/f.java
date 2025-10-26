package com.a.a.d.d.e;

import android.graphics.Bitmap;
import com.a.a.d.b.a.c;
import com.a.a.d.b.l;
import com.a.a.d.d.d.b;
import com.a.a.d.d.d.e;
import com.a.a.d.g;

public class f implements g<a> {
    private final g<Bitmap> a;
    private final g<b> b;

    public f(c cVar, g<Bitmap> gVar) {
        this(gVar, (g<b>) new e(gVar, cVar));
    }

    f(g<Bitmap> gVar, g<b> gVar2) {
        this.a = gVar;
        this.b = gVar2;
    }

    public l<a> a(l<a> lVar, int i, int i2) {
        l<Bitmap> b2 = lVar.b().b();
        l<b> c = lVar.b().c();
        if (b2 != null && this.a != null) {
            l<Bitmap> a2 = this.a.a(b2, i, i2);
            if (!b2.equals(a2)) {
                return new b(new a(a2, lVar.b().c()));
            }
        } else if (!(c == null || this.b == null)) {
            l<b> a3 = this.b.a(c, i, i2);
            if (!c.equals(a3)) {
                return new b(new a(lVar.b().b(), a3));
            }
        }
        return lVar;
    }

    public String a() {
        return this.a.a();
    }
}
