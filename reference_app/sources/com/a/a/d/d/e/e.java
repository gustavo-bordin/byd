package com.a.a.d.d.e;

import android.os.ParcelFileDescriptor;
import com.a.a.d.b.l;
import com.a.a.d.c.g;
import java.io.InputStream;

public class e implements com.a.a.d.e<InputStream, a> {
    private final com.a.a.d.e<g, a> a;

    public e(com.a.a.d.e<g, a> eVar) {
        this.a = eVar;
    }

    public l<a> a(InputStream inputStream, int i, int i2) {
        return this.a.a(new g(inputStream, (ParcelFileDescriptor) null), i, i2);
    }

    public String a() {
        return this.a.a();
    }
}
