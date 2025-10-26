package com.a.a.d.b;

import android.util.Log;
import com.a.a.d.b.b.a;
import com.a.a.d.g;
import com.a.a.i;
import com.a.a.j.d;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

class a<A, T, Z> {
    private static final b a = new b();
    private final f b;
    private final int c;
    private final int d;
    private final com.a.a.d.a.c<A> e;
    private final com.a.a.g.b<A, T> f;
    private final g<T> g;
    private final com.a.a.d.d.f.c<T, Z> h;
    private final C0008a i;
    private final b j;
    private final i k;
    /* access modifiers changed from: private */
    public final b l;
    private volatile boolean m;

    /* renamed from: com.a.a.d.b.a$a  reason: collision with other inner class name */
    interface C0008a {
        com.a.a.d.b.b.a a();
    }

    static class b {
        b() {
        }

        public OutputStream a(File file) {
            return new BufferedOutputStream(new FileOutputStream(file));
        }
    }

    class c<DataType> implements a.b {
        private final com.a.a.d.b<DataType> b;
        private final DataType c;

        public c(com.a.a.d.b<DataType> bVar, DataType datatype) {
            this.b = bVar;
            this.c = datatype;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x002b A[Catch:{ all -> 0x001f }] */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0034 A[SYNTHETIC, Splitter:B:21:0x0034] */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x003b A[SYNTHETIC, Splitter:B:27:0x003b] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean a(java.io.File r3) {
            /*
                r2 = this;
                r0 = 0
                com.a.a.d.b.a r1 = com.a.a.d.b.a.this     // Catch:{ FileNotFoundException -> 0x0021 }
                com.a.a.d.b.a$b r1 = r1.l     // Catch:{ FileNotFoundException -> 0x0021 }
                java.io.OutputStream r3 = r1.a(r3)     // Catch:{ FileNotFoundException -> 0x0021 }
                com.a.a.d.b<DataType> r0 = r2.b     // Catch:{ FileNotFoundException -> 0x001c, all -> 0x0019 }
                DataType r2 = r2.c     // Catch:{ FileNotFoundException -> 0x001c, all -> 0x0019 }
                boolean r2 = r0.a(r2, r3)     // Catch:{ FileNotFoundException -> 0x001c, all -> 0x0019 }
                if (r3 == 0) goto L_0x0038
                r3.close()     // Catch:{ IOException -> 0x0038 }
                return r2
            L_0x0019:
                r2 = move-exception
                r0 = r3
                goto L_0x0039
            L_0x001c:
                r2 = move-exception
                r0 = r3
                goto L_0x0022
            L_0x001f:
                r2 = move-exception
                goto L_0x0039
            L_0x0021:
                r2 = move-exception
            L_0x0022:
                java.lang.String r3 = "DecodeJob"
                r1 = 3
                boolean r3 = android.util.Log.isLoggable(r3, r1)     // Catch:{ all -> 0x001f }
                if (r3 == 0) goto L_0x0032
                java.lang.String r3 = "DecodeJob"
                java.lang.String r1 = "Failed to find file to write to disk cache"
                android.util.Log.d(r3, r1, r2)     // Catch:{ all -> 0x001f }
            L_0x0032:
                if (r0 == 0) goto L_0x0037
                r0.close()     // Catch:{ IOException -> 0x0037 }
            L_0x0037:
                r2 = 0
            L_0x0038:
                return r2
            L_0x0039:
                if (r0 == 0) goto L_0x003e
                r0.close()     // Catch:{ IOException -> 0x003e }
            L_0x003e:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.b.a.c.a(java.io.File):boolean");
        }
    }

    public a(f fVar, int i2, int i3, com.a.a.d.a.c<A> cVar, com.a.a.g.b<A, T> bVar, g<T> gVar, com.a.a.d.d.f.c<T, Z> cVar2, C0008a aVar, b bVar2, i iVar) {
        this(fVar, i2, i3, cVar, bVar, gVar, cVar2, aVar, bVar2, iVar, a);
    }

    a(f fVar, int i2, int i3, com.a.a.d.a.c<A> cVar, com.a.a.g.b<A, T> bVar, g<T> gVar, com.a.a.d.d.f.c<T, Z> cVar2, C0008a aVar, b bVar2, i iVar, b bVar3) {
        this.b = fVar;
        this.c = i2;
        this.d = i3;
        this.e = cVar;
        this.f = bVar;
        this.g = gVar;
        this.h = cVar2;
        this.i = aVar;
        this.j = bVar2;
        this.k = iVar;
        this.l = bVar3;
    }

    private l<Z> a(l<T> lVar) {
        long a2 = d.a();
        l<T> c2 = c(lVar);
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Transformed resource from source", a2);
        }
        b(c2);
        long a3 = d.a();
        l<Z> d2 = d(c2);
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Transcoded transformed from source", a3);
        }
        return d2;
    }

    private l<T> a(com.a.a.d.c cVar) {
        File a2 = this.i.a().a(cVar);
        if (a2 == null) {
            return null;
        }
        try {
            l<T> a3 = this.f.a().a(a2, this.c, this.d);
            if (a3 == null) {
            }
            return a3;
        } finally {
            this.i.a().b(cVar);
        }
    }

    private l<T> a(A a2) {
        if (this.j.a()) {
            return b(a2);
        }
        long a3 = d.a();
        l<T> a4 = this.f.b().a(a2, this.c, this.d);
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Decoded from source", a3);
        }
        return a4;
    }

    private void a(String str, long j2) {
        Log.v("DecodeJob", str + " in " + d.a(j2) + ", key: " + this.b);
    }

    private l<T> b(A a2) {
        long a3 = d.a();
        this.i.a().a(this.b.a(), new c(this.f.c(), a2));
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Wrote source to cache", a3);
        }
        long a4 = d.a();
        l<T> a5 = a(this.b.a());
        if (Log.isLoggable("DecodeJob", 2) && a5 != null) {
            a("Decoded source from cache", a4);
        }
        return a5;
    }

    private void b(l<T> lVar) {
        if (lVar != null && this.j.b()) {
            long a2 = d.a();
            this.i.a().a(this.b, new c(this.f.d(), lVar));
            if (Log.isLoggable("DecodeJob", 2)) {
                a("Wrote transformed from source to cache", a2);
            }
        }
    }

    private l<T> c(l<T> lVar) {
        if (lVar == null) {
            return null;
        }
        l<T> a2 = this.g.a(lVar, this.c, this.d);
        if (!lVar.equals(a2)) {
            lVar.d();
        }
        return a2;
    }

    private l<Z> d(l<T> lVar) {
        if (lVar == null) {
            return null;
        }
        return this.h.a(lVar);
    }

    private l<T> e() {
        try {
            long a2 = d.a();
            A a3 = this.e.a(this.k);
            if (Log.isLoggable("DecodeJob", 2)) {
                a("Fetched data", a2);
            }
            if (this.m) {
                return null;
            }
            l<T> a4 = a(a3);
            this.e.a();
            return a4;
        } finally {
            this.e.a();
        }
    }

    public l<Z> a() {
        if (!this.j.b()) {
            return null;
        }
        long a2 = d.a();
        l a3 = a((com.a.a.d.c) this.b);
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Decoded transformed from cache", a2);
        }
        long a4 = d.a();
        l<Z> d2 = d(a3);
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Transcoded transformed from cache", a4);
        }
        return d2;
    }

    public l<Z> b() {
        if (!this.j.a()) {
            return null;
        }
        long a2 = d.a();
        l a3 = a(this.b.a());
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Decoded source from cache", a2);
        }
        return a(a3);
    }

    public l<Z> c() {
        return a(e());
    }

    public void d() {
        this.m = true;
        this.e.c();
    }
}
