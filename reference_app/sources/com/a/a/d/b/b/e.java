package com.a.a.d.b.b;

import android.util.Log;
import com.a.a.a.a;
import com.a.a.d.b.b.a;
import com.a.a.d.c;
import java.io.File;
import java.io.IOException;

public class e implements a {
    private static e a;
    private final c b = new c();
    private final j c;
    private final File d;
    private final int e;
    private a f;

    protected e(File file, int i) {
        this.d = file;
        this.e = i;
        this.c = new j();
    }

    private synchronized a a() {
        if (this.f == null) {
            this.f = a.a(this.d, 1, 1, (long) this.e);
        }
        return this.f;
    }

    public static synchronized a a(File file, int i) {
        e eVar;
        synchronized (e.class) {
            if (a == null) {
                a = new e(file, i);
            }
            eVar = a;
        }
        return eVar;
    }

    public File a(c cVar) {
        try {
            a.c a2 = a().a(this.c.a(cVar));
            if (a2 != null) {
                return a2.a(0);
            }
        } catch (IOException e2) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            }
        }
        return null;
    }

    public void a(c cVar, a.b bVar) {
        a.C0006a b2;
        String a2 = this.c.a(cVar);
        this.b.a(cVar);
        try {
            b2 = a().b(a2);
            if (b2 != null) {
                if (bVar.a(b2.a(0))) {
                    b2.a();
                }
                b2.c();
            }
        } catch (IOException e2) {
            try {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            } catch (Throwable th) {
                this.b.b(cVar);
                throw th;
            }
        } catch (Throwable th2) {
            b2.c();
            throw th2;
        }
        this.b.b(cVar);
    }

    public void b(c cVar) {
        try {
            a().c(this.c.a(cVar));
        } catch (IOException e2) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", e2);
            }
        }
    }
}
