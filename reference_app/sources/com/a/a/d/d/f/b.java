package com.a.a.d.d.f;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.a.a.d.b.a.c;
import com.a.a.d.b.l;
import com.a.a.d.d.a.j;
import com.a.a.d.d.a.k;

public class b implements c<Bitmap, j> {
    private final Resources a;
    private final c b;

    public b(Resources resources, c cVar) {
        this.a = resources;
        this.b = cVar;
    }

    public l<j> a(l<Bitmap> lVar) {
        return new k(new j(this.a, lVar.b()), this.b);
    }

    public String a() {
        return "GlideBitmapDrawableTranscoder.com.bumptech.glide.load.resource.transcode";
    }
}
