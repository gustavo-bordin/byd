package com.a.a.d.d.a;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.a.a.d.c.g;
import com.a.a.d.e;
import java.io.InputStream;

public class m implements e<g, Bitmap> {
    private final e<InputStream, Bitmap> a;
    private final e<ParcelFileDescriptor, Bitmap> b;

    public m(e<InputStream, Bitmap> eVar, e<ParcelFileDescriptor, Bitmap> eVar2) {
        this.a = eVar;
        this.b = eVar2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        r4 = r4.b();
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.a.a.d.b.l<android.graphics.Bitmap> a(com.a.a.d.c.g r4, int r5, int r6) {
        /*
            r3 = this;
            java.io.InputStream r0 = r4.a()
            if (r0 == 0) goto L_0x001e
            com.a.a.d.e<java.io.InputStream, android.graphics.Bitmap> r1 = r3.a     // Catch:{ IOException -> 0x000d }
            com.a.a.d.b.l r0 = r1.a(r0, r5, r6)     // Catch:{ IOException -> 0x000d }
            goto L_0x001f
        L_0x000d:
            r0 = move-exception
            java.lang.String r1 = "ImageVideoDecoder"
            r2 = 2
            boolean r1 = android.util.Log.isLoggable(r1, r2)
            if (r1 == 0) goto L_0x001e
            java.lang.String r1 = "ImageVideoDecoder"
            java.lang.String r2 = "Failed to load image from stream, trying FileDescriptor"
            android.util.Log.v(r1, r2, r0)
        L_0x001e:
            r0 = 0
        L_0x001f:
            if (r0 != 0) goto L_0x002d
            android.os.ParcelFileDescriptor r4 = r4.b()
            if (r4 == 0) goto L_0x002d
            com.a.a.d.e<android.os.ParcelFileDescriptor, android.graphics.Bitmap> r3 = r3.b
            com.a.a.d.b.l r0 = r3.a(r4, r5, r6)
        L_0x002d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.d.a.m.a(com.a.a.d.c.g, int, int):com.a.a.d.b.l");
    }

    public String a() {
        return "ImageVideoBitmapDecoder.com.bumptech.glide.load.resource.bitmap";
    }
}
