package com.a.a.d.d.e;

import android.graphics.Bitmap;
import com.a.a.d.b.l;
import com.a.a.d.d.d.b;

public class a {
    private final l<b> a;
    private final l<Bitmap> b;

    public a(l<Bitmap> lVar, l<b> lVar2) {
        if (lVar != null && lVar2 != null) {
            throw new IllegalArgumentException("Can only contain either a bitmap resource or a gif resource, not both");
        } else if (lVar == null && lVar2 == null) {
            throw new IllegalArgumentException("Must contain either a bitmap resource or a gif resource");
        } else {
            this.b = lVar;
            this.a = lVar2;
        }
    }

    public int a() {
        return (this.b != null ? this.b : this.a).c();
    }

    public l<Bitmap> b() {
        return this.b;
    }

    public l<b> c() {
        return this.a;
    }
}
