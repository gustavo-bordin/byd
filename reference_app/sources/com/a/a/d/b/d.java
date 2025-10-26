package com.a.a.d.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.a.a.d.b.i;
import com.a.a.d.c;
import com.a.a.h.e;
import com.a.a.j.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class d implements i.a {
    private static final a a = new a();
    private static final Handler b = new Handler(Looper.getMainLooper(), new b());
    private final List<e> c;
    private final a d;
    private final e e;
    private final c f;
    private final ExecutorService g;
    private final ExecutorService h;
    private final boolean i;
    private boolean j;
    private l<?> k;
    private boolean l;
    private Exception m;
    private boolean n;
    private Set<e> o;
    private i p;
    private h<?> q;
    private volatile Future<?> r;

    static class a {
        a() {
        }

        public <R> h<R> a(l<R> lVar, boolean z) {
            return new h<>(lVar, z);
        }
    }

    private static class b implements Handler.Callback {
        private b() {
        }

        public boolean handleMessage(Message message) {
            if (1 != message.what && 2 != message.what) {
                return false;
            }
            d dVar = (d) message.obj;
            if (1 == message.what) {
                dVar.b();
                return true;
            }
            dVar.c();
            return true;
        }
    }

    public d(c cVar, ExecutorService executorService, ExecutorService executorService2, boolean z, e eVar) {
        this(cVar, executorService, executorService2, z, eVar, a);
    }

    public d(c cVar, ExecutorService executorService, ExecutorService executorService2, boolean z, e eVar, a aVar) {
        this.c = new ArrayList();
        this.f = cVar;
        this.g = executorService;
        this.h = executorService2;
        this.i = z;
        this.e = eVar;
        this.d = aVar;
    }

    /* access modifiers changed from: private */
    public void b() {
        if (this.j) {
            this.k.d();
        } else if (this.c.isEmpty()) {
            throw new IllegalStateException("Received a resource without any callbacks to notify");
        } else {
            this.q = this.d.a(this.k, this.i);
            this.l = true;
            this.q.e();
            this.e.a(this.f, this.q);
            for (e next : this.c) {
                if (!d(next)) {
                    this.q.e();
                    next.a((l<?>) this.q);
                }
            }
            this.q.f();
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        if (!this.j) {
            if (this.c.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            this.n = true;
            this.e.a(this.f, (h<?>) null);
            for (e next : this.c) {
                if (!d(next)) {
                    next.a(this.m);
                }
            }
        }
    }

    private void c(e eVar) {
        if (this.o == null) {
            this.o = new HashSet();
        }
        this.o.add(eVar);
    }

    private boolean d(e eVar) {
        return this.o != null && this.o.contains(eVar);
    }

    /* access modifiers changed from: package-private */
    public void a() {
        if (!this.n && !this.l && !this.j) {
            this.p.a();
            Future<?> future = this.r;
            if (future != null) {
                future.cancel(true);
            }
            this.j = true;
            this.e.a(this, this.f);
        }
    }

    public void a(i iVar) {
        this.p = iVar;
        this.r = this.g.submit(iVar);
    }

    public void a(l<?> lVar) {
        this.k = lVar;
        b.obtainMessage(1, this).sendToTarget();
    }

    public void a(e eVar) {
        h.a();
        if (this.l) {
            eVar.a((l<?>) this.q);
        } else if (this.n) {
            eVar.a(this.m);
        } else {
            this.c.add(eVar);
        }
    }

    public void a(Exception exc) {
        this.m = exc;
        b.obtainMessage(2, this).sendToTarget();
    }

    public void b(i iVar) {
        this.r = this.h.submit(iVar);
    }

    public void b(e eVar) {
        h.a();
        if (this.l || this.n) {
            c(eVar);
            return;
        }
        this.c.remove(eVar);
        if (this.c.isEmpty()) {
            a();
        }
    }
}
