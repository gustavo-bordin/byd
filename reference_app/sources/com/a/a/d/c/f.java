package com.a.a.d.c;

import android.os.ParcelFileDescriptor;
import com.a.a.d.a.c;
import java.io.InputStream;

public class f<A> implements l<A, g> {
    private final l<A, InputStream> a;
    private final l<A, ParcelFileDescriptor> b;

    static class a implements c<g> {
        private final c<InputStream> a;
        private final c<ParcelFileDescriptor> b;

        public a(c<InputStream> cVar, c<ParcelFileDescriptor> cVar2) {
            this.a = cVar;
            this.b = cVar2;
        }

        public void a() {
            if (this.a != null) {
                this.a.a();
            }
            if (this.b != null) {
                this.b.a();
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0029 A[SYNTHETIC, Splitter:B:14:0x0029] */
        /* renamed from: b */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.a.a.d.c.g a(com.a.a.i r6) {
            /*
                r5 = this;
                com.a.a.d.a.c<java.io.InputStream> r0 = r5.a
                r1 = 2
                r2 = 0
                if (r0 == 0) goto L_0x0024
                com.a.a.d.a.c<java.io.InputStream> r0 = r5.a     // Catch:{ Exception -> 0x000f }
                java.lang.Object r0 = r0.a(r6)     // Catch:{ Exception -> 0x000f }
                java.io.InputStream r0 = (java.io.InputStream) r0     // Catch:{ Exception -> 0x000f }
                goto L_0x0025
            L_0x000f:
                r0 = move-exception
                java.lang.String r3 = "IVML"
                boolean r3 = android.util.Log.isLoggable(r3, r1)
                if (r3 == 0) goto L_0x001f
                java.lang.String r3 = "IVML"
                java.lang.String r4 = "Exception fetching input stream, trying ParcelFileDescriptor"
                android.util.Log.v(r3, r4, r0)
            L_0x001f:
                com.a.a.d.a.c<android.os.ParcelFileDescriptor> r3 = r5.b
                if (r3 != 0) goto L_0x0024
                throw r0
            L_0x0024:
                r0 = r2
            L_0x0025:
                com.a.a.d.a.c<android.os.ParcelFileDescriptor> r3 = r5.b
                if (r3 == 0) goto L_0x0045
                com.a.a.d.a.c<android.os.ParcelFileDescriptor> r5 = r5.b     // Catch:{ Exception -> 0x0032 }
                java.lang.Object r5 = r5.a(r6)     // Catch:{ Exception -> 0x0032 }
                android.os.ParcelFileDescriptor r5 = (android.os.ParcelFileDescriptor) r5     // Catch:{ Exception -> 0x0032 }
                goto L_0x0046
            L_0x0032:
                r5 = move-exception
                java.lang.String r6 = "IVML"
                boolean r6 = android.util.Log.isLoggable(r6, r1)
                if (r6 == 0) goto L_0x0042
                java.lang.String r6 = "IVML"
                java.lang.String r1 = "Exception fetching ParcelFileDescriptor"
                android.util.Log.v(r6, r1, r5)
            L_0x0042:
                if (r0 != 0) goto L_0x0045
                throw r5
            L_0x0045:
                r5 = r2
            L_0x0046:
                com.a.a.d.c.g r6 = new com.a.a.d.c.g
                r6.<init>(r0, r5)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.c.f.a.a(com.a.a.i):com.a.a.d.c.g");
        }

        public String b() {
            return (this.a != null ? this.a : this.b).b();
        }

        public void c() {
            if (this.a != null) {
                this.a.c();
            }
            if (this.b != null) {
                this.b.c();
            }
        }
    }

    public f(l<A, InputStream> lVar, l<A, ParcelFileDescriptor> lVar2) {
        if (lVar == null && lVar2 == null) {
            throw new NullPointerException("At least one of streamLoader and fileDescriptorLoader must be non null");
        }
        this.a = lVar;
        this.b = lVar2;
    }

    public c<g> a(A a2, int i, int i2) {
        c<InputStream> a3 = this.a != null ? this.a.a(a2, i, i2) : null;
        c<ParcelFileDescriptor> a4 = this.b != null ? this.b.a(a2, i, i2) : null;
        if (a3 == null && a4 == null) {
            return null;
        }
        return new a(a3, a4);
    }
}
