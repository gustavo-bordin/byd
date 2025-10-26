package com.a.a.d.d.a;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.a.a.d.b.a.c;
import com.a.a.d.d.a;
import com.a.a.d.e;
import com.a.a.d.f;
import com.a.a.g.b;
import java.io.File;

public class g implements b<ParcelFileDescriptor, Bitmap> {
    private final e<File, Bitmap> a;
    private final h b;
    private final b c = new b();
    private final com.a.a.d.b<ParcelFileDescriptor> d = a.b();

    public g(c cVar, com.a.a.d.a aVar) {
        this.a = new com.a.a.d.d.c.c(new q(cVar, aVar));
        this.b = new h(cVar, aVar);
    }

    public e<File, Bitmap> a() {
        return this.a;
    }

    public e<ParcelFileDescriptor, Bitmap> b() {
        return this.b;
    }

    public com.a.a.d.b<ParcelFileDescriptor> c() {
        return this.d;
    }

    public f<Bitmap> d() {
        return this.c;
    }
}
