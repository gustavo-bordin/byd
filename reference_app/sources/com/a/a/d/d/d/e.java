package com.a.a.d.d.d;

import android.graphics.Bitmap;
import com.a.a.d.b.a.c;
import com.a.a.d.b.l;
import com.a.a.d.g;

public class e implements g<b> {
    private final g<Bitmap> a;
    private final c b;

    public e(g<Bitmap> gVar, c cVar) {
        this.a = gVar;
        this.b = cVar;
    }

    public l<b> a(l<b> lVar, int i, int i2) {
        b b2 = lVar.b();
        Bitmap b3 = lVar.b().b();
        Bitmap b4 = this.a.a(new com.a.a.d.d.a.c(b3, this.b), i, i2).b();
        return !b4.equals(b3) ? new d(new b(b2, b4, this.a)) : lVar;
    }

    public String a() {
        return this.a.a();
    }
}
