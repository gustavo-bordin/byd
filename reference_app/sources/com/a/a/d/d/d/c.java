package com.a.a.d.d.d;

import android.content.Context;
import com.a.a.d.c.o;
import com.a.a.d.e;
import com.a.a.d.f;
import com.a.a.g.b;
import java.io.File;
import java.io.InputStream;

public class c implements b<InputStream, b> {
    private final i a;
    private final j b;
    private final o c;
    private final com.a.a.d.d.c.c<b> d = new com.a.a.d.d.c.c<>(this.a);

    public c(Context context, com.a.a.d.b.a.c cVar) {
        this.a = new i(context, cVar);
        this.b = new j(cVar);
        this.c = new o();
    }

    public e<File, b> a() {
        return this.d;
    }

    public e<InputStream, b> b() {
        return this.a;
    }

    public com.a.a.d.b<InputStream> c() {
        return this.c;
    }

    public f<b> d() {
        return this.b;
    }
}
