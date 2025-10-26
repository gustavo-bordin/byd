package com.a.a.d.d.a;

import android.graphics.Bitmap;
import com.a.a.d.b.a.c;
import com.a.a.d.b.l;
import com.a.a.d.g;
import com.a.a.j.h;

public abstract class d implements g<Bitmap> {
    private c a;

    public d(c cVar) {
        this.a = cVar;
    }

    /* access modifiers changed from: protected */
    public abstract Bitmap a(c cVar, Bitmap bitmap, int i, int i2);

    public final l<Bitmap> a(l<Bitmap> lVar, int i, int i2) {
        if (!h.a(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        Bitmap b = lVar.b();
        if (i == Integer.MIN_VALUE) {
            i = b.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = b.getHeight();
        }
        Bitmap a2 = a(this.a, b, i, i2);
        return b.equals(a2) ? lVar : c.a(a2, this.a);
    }
}
