package com.a.a.d.d.c;

import com.a.a.d.b.l;
import com.a.a.d.c.o;
import com.a.a.d.e;
import com.a.a.d.f;
import com.a.a.g.b;
import java.io.File;
import java.io.InputStream;

public class d implements b<InputStream, File> {
    private static final a a = new a();
    private final e<File, File> b = new a();
    private final com.a.a.d.b<InputStream> c = new o();

    private static class a implements e<InputStream, File> {
        private a() {
        }

        public l<File> a(InputStream inputStream, int i, int i2) {
            throw new Error("You cannot decode a File from an InputStream by default, try either #diskCacheStratey(DiskCacheStrategy.SOURCE) to avoid this call or #decoder(ResourceDecoder) to replace this Decoder");
        }

        public String a() {
            return "";
        }
    }

    public e<File, File> a() {
        return this.b;
    }

    public e<InputStream, File> b() {
        return a;
    }

    public com.a.a.d.b<InputStream> c() {
        return this.c;
    }

    public f<File> d() {
        return com.a.a.d.d.b.b();
    }
}
