package com.a.a.d.d.a;

import android.graphics.Bitmap;
import android.util.Log;
import com.a.a.d.b.l;
import com.a.a.d.f;
import com.a.a.j.d;
import com.a.a.j.h;
import java.io.OutputStream;

public class b implements f<Bitmap> {
    private Bitmap.CompressFormat a;
    private int b;

    public b() {
        this((Bitmap.CompressFormat) null, 90);
    }

    public b(Bitmap.CompressFormat compressFormat, int i) {
        this.a = compressFormat;
        this.b = i;
    }

    private Bitmap.CompressFormat a(Bitmap bitmap) {
        return this.a != null ? this.a : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    public String a() {
        return "BitmapEncoder.com.bumptech.glide.load.resource.bitmap";
    }

    public boolean a(l<Bitmap> lVar, OutputStream outputStream) {
        Bitmap b2 = lVar.b();
        long a2 = d.a();
        Bitmap.CompressFormat a3 = a(b2);
        b2.compress(a3, this.b, outputStream);
        if (!Log.isLoggable("BitmapEncoder", 2)) {
            return true;
        }
        Log.v("BitmapEncoder", "Compressed with type: " + a3 + " of size " + h.a(b2) + " in " + d.a(a2));
        return true;
    }
}
