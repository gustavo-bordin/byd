package com.a.a.d.d.e;

import android.graphics.Bitmap;
import com.a.a.d.b.l;
import com.a.a.d.d.d.b;
import com.a.a.d.f;
import java.io.OutputStream;

public class d implements f<a> {
    private final f<Bitmap> a;
    private final f<b> b;
    private String c;

    public d(f<Bitmap> fVar, f<b> fVar2) {
        this.a = fVar;
        this.b = fVar2;
    }

    public String a() {
        if (this.c == null) {
            this.c = this.a.a() + this.b.a();
        }
        return this.c;
    }

    public boolean a(l<a> lVar, OutputStream outputStream) {
        a b2 = lVar.b();
        l<Bitmap> b3 = b2.b();
        return b3 != null ? this.a.a(b3, outputStream) : this.b.a(b2.c(), outputStream);
    }
}
