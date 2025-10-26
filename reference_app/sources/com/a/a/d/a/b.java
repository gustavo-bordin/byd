package com.a.a.d.a;

import com.a.a.i;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class b implements c<InputStream> {
    private final byte[] a;
    private final String b;

    public b(byte[] bArr, String str) {
        this.a = bArr;
        this.b = str;
    }

    public void a() {
    }

    /* renamed from: b */
    public InputStream a(i iVar) {
        return new ByteArrayInputStream(this.a);
    }

    public String b() {
        return this.b;
    }

    public void c() {
    }
}
