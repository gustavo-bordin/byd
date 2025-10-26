package com.a.a.d.d.a;

import android.graphics.Bitmap;
import com.a.a.d.b.l;
import com.a.a.j.h;

public class c implements l<Bitmap> {
    private final Bitmap a;
    private final com.a.a.d.b.a.c b;

    public c(Bitmap bitmap, com.a.a.d.b.a.c cVar) {
        if (bitmap == null) {
            throw new NullPointerException("Bitmap must not be null");
        } else if (cVar == null) {
            throw new NullPointerException("BitmapPool must not be null");
        } else {
            this.a = bitmap;
            this.b = cVar;
        }
    }

    public static c a(Bitmap bitmap, com.a.a.d.b.a.c cVar) {
        if (bitmap == null) {
            return null;
        }
        return new c(bitmap, cVar);
    }

    /* renamed from: a */
    public Bitmap b() {
        return this.a;
    }

    public int c() {
        return h.a(this.a);
    }

    public void d() {
        if (!this.b.a(this.a)) {
            this.a.recycle();
        }
    }
}
