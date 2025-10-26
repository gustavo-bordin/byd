package com.a.a.d.d.a;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.a.a.d.a;
import com.a.a.d.b.a.c;
import com.a.a.d.b.l;
import com.a.a.d.e;

public class h implements e<ParcelFileDescriptor, Bitmap> {
    private final s a;
    private final c b;
    private a c;

    public h(c cVar, a aVar) {
        this(new s(), cVar, aVar);
    }

    public h(s sVar, c cVar, a aVar) {
        this.a = sVar;
        this.b = cVar;
        this.c = aVar;
    }

    public l<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2) {
        return c.a(this.a.a(parcelFileDescriptor, this.b, i, i2, this.c), this.b);
    }

    public String a() {
        return "FileDescriptorBitmapDecoder.com.bumptech.glide.load.data.bitmap";
    }
}
