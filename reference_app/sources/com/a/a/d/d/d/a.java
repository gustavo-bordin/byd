package com.a.a.d.d.d;

import android.graphics.Bitmap;
import com.a.a.b.a;
import com.a.a.d.b.a.c;

class a implements a.C0007a {
    private final c a;

    public a(c cVar) {
        this.a = cVar;
    }

    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.a.b(i, i2, config);
    }

    public void a(Bitmap bitmap) {
        if (!this.a.a(bitmap)) {
            bitmap.recycle();
        }
    }
}
