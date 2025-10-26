package com.a.a.d.d.c;

import com.a.a.d.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

public class c<T> implements e<File, T> {
    private static final a a = new a();
    private e<InputStream, T> b;
    private final a c;

    static class a {
        a() {
        }

        public InputStream a(File file) {
            return new FileInputStream(file);
        }
    }

    public c(e<InputStream, T> eVar) {
        this(eVar, a);
    }

    c(e<InputStream, T> eVar, a aVar) {
        this.b = eVar;
        this.c = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0019 A[SYNTHETIC, Splitter:B:14:0x0019] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.a.a.d.b.l<T> a(java.io.File r3, int r4, int r5) {
        /*
            r2 = this;
            r0 = 0
            com.a.a.d.d.c.c$a r1 = r2.c     // Catch:{ all -> 0x0015 }
            java.io.InputStream r3 = r1.a(r3)     // Catch:{ all -> 0x0015 }
            com.a.a.d.e<java.io.InputStream, T> r2 = r2.b     // Catch:{ all -> 0x0013 }
            com.a.a.d.b.l r2 = r2.a(r3, r4, r5)     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0012
            r3.close()     // Catch:{ IOException -> 0x0012 }
        L_0x0012:
            return r2
        L_0x0013:
            r2 = move-exception
            goto L_0x0017
        L_0x0015:
            r2 = move-exception
            r3 = r0
        L_0x0017:
            if (r3 == 0) goto L_0x001c
            r3.close()     // Catch:{ IOException -> 0x001c }
        L_0x001c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.d.c.c.a(java.io.File, int, int):com.a.a.d.b.l");
    }

    public String a() {
        return "";
    }
}
