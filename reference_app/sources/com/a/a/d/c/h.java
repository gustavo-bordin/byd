package com.a.a.d.c;

import android.os.ParcelFileDescriptor;
import com.a.a.d.b;
import java.io.InputStream;
import java.io.OutputStream;

public class h implements b<g> {
    private final b<InputStream> a;
    private final b<ParcelFileDescriptor> b;
    private String c;

    public h(b<InputStream> bVar, b<ParcelFileDescriptor> bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public String a() {
        if (this.c == null) {
            this.c = this.a.a() + this.b.a();
        }
        return this.c;
    }

    public boolean a(g gVar, OutputStream outputStream) {
        b bVar;
        Object b2;
        if (gVar.a() != null) {
            bVar = this.a;
            b2 = gVar.a();
        } else {
            bVar = this.b;
            b2 = gVar.b();
        }
        return bVar.a(b2, outputStream);
    }
}
