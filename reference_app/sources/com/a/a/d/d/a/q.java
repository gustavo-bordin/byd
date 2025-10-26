package com.a.a.d.d.a;

import android.graphics.Bitmap;
import com.a.a.d.a;
import com.a.a.d.b.a.c;
import com.a.a.d.b.l;
import com.a.a.d.e;
import java.io.InputStream;

public class q implements e<InputStream, Bitmap> {
    private final f a;
    private c b;
    private a c;
    private String d;

    public q(c cVar, a aVar) {
        this(f.a, cVar, aVar);
    }

    public q(f fVar, c cVar, a aVar) {
        this.a = fVar;
        this.b = cVar;
        this.c = aVar;
    }

    public l<Bitmap> a(InputStream inputStream, int i, int i2) {
        return c.a(this.a.a(inputStream, this.b, i, i2, this.c), this.b);
    }

    public String a() {
        if (this.d == null) {
            this.d = "StreamBitmapDecoder.com.bumptech.glide.load.resource.bitmap" + this.a.a() + this.c.name();
        }
        return this.d;
    }
}
