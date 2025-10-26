package com.a.a.d.b;

import android.os.Looper;
import android.os.MessageQueue;
import android.util.Log;
import com.a.a.d.b.a;
import com.a.a.d.b.b.a;
import com.a.a.d.b.b.h;
import com.a.a.d.b.h;
import com.a.a.d.g;
import com.a.a.i;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class c implements h.a, e, h.a {
    private final Map<com.a.a.d.c, d> a;
    private final g b;
    private final com.a.a.d.b.b.h c;
    private final a d;
    private final Map<com.a.a.d.c, WeakReference<h<?>>> e;
    private final m f;
    private final b g;
    private ReferenceQueue<h<?>> h;

    static class a {
        private final ExecutorService a;
        private final ExecutorService b;
        private final e c;

        public a(ExecutorService executorService, ExecutorService executorService2, e eVar) {
            this.a = executorService;
            this.b = executorService2;
            this.c = eVar;
        }

        public d a(com.a.a.d.c cVar, boolean z) {
            return new d(cVar, this.a, this.b, z, this.c);
        }
    }

    private static class b implements a.C0008a {
        private final a.C0010a a;
        private volatile com.a.a.d.b.b.a b;

        public b(a.C0010a aVar) {
            this.a = aVar;
        }

        public com.a.a.d.b.b.a a() {
            if (this.b == null) {
                synchronized (this) {
                    if (this.b == null) {
                        this.b = this.a.a();
                    }
                    if (this.b == null) {
                        this.b = new com.a.a.d.b.b.b();
                    }
                }
            }
            return this.b;
        }
    }

    /* renamed from: com.a.a.d.b.c$c  reason: collision with other inner class name */
    public static class C0012c {
        private final d a;
        private final com.a.a.h.e b;

        public C0012c(com.a.a.h.e eVar, d dVar) {
            this.b = eVar;
            this.a = dVar;
        }

        public void a() {
            this.a.b(this.b);
        }
    }

    private static class d implements MessageQueue.IdleHandler {
        private final Map<com.a.a.d.c, WeakReference<h<?>>> a;
        private final ReferenceQueue<h<?>> b;

        public d(Map<com.a.a.d.c, WeakReference<h<?>>> map, ReferenceQueue<h<?>> referenceQueue) {
            this.a = map;
            this.b = referenceQueue;
        }

        public boolean queueIdle() {
            e eVar = (e) this.b.poll();
            if (eVar == null) {
                return true;
            }
            this.a.remove(eVar.a);
            return true;
        }
    }

    private static class e extends WeakReference<h<?>> {
        /* access modifiers changed from: private */
        public final com.a.a.d.c a;

        public e(com.a.a.d.c cVar, h<?> hVar, ReferenceQueue<? super h<?>> referenceQueue) {
            super(hVar, referenceQueue);
            this.a = cVar;
        }
    }

    public c(com.a.a.d.b.b.h hVar, a.C0010a aVar, ExecutorService executorService, ExecutorService executorService2) {
        this(hVar, aVar, executorService, executorService2, (Map<com.a.a.d.c, d>) null, (g) null, (Map<com.a.a.d.c, WeakReference<h<?>>>) null, (a) null, (m) null);
    }

    c(com.a.a.d.b.b.h hVar, a.C0010a aVar, ExecutorService executorService, ExecutorService executorService2, Map<com.a.a.d.c, d> map, g gVar, Map<com.a.a.d.c, WeakReference<h<?>>> map2, a aVar2, m mVar) {
        this.c = hVar;
        this.g = new b(aVar);
        this.e = map2 == null ? new HashMap<>() : map2;
        this.b = gVar == null ? new g() : gVar;
        this.a = map == null ? new HashMap<>() : map;
        this.d = aVar2 == null ? new a(executorService, executorService2, this) : aVar2;
        this.f = mVar == null ? new m() : mVar;
        hVar.a((h.a) this);
    }

    private h<?> a(com.a.a.d.c cVar) {
        l<?> a2 = this.c.a(cVar);
        if (a2 == null) {
            return null;
        }
        return a2 instanceof h ? (h) a2 : new h<>(a2, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.a.a.d.b.h<?>} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.a.a.d.b.h<?> a(com.a.a.d.c r2, boolean r3) {
        /*
            r1 = this;
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.util.Map<com.a.a.d.c, java.lang.ref.WeakReference<com.a.a.d.b.h<?>>> r3 = r1.e
            java.lang.Object r3 = r3.get(r2)
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            if (r3 == 0) goto L_0x0020
            java.lang.Object r3 = r3.get()
            r0 = r3
            com.a.a.d.b.h r0 = (com.a.a.d.b.h) r0
            if (r0 == 0) goto L_0x001b
            r0.e()
            return r0
        L_0x001b:
            java.util.Map<com.a.a.d.c, java.lang.ref.WeakReference<com.a.a.d.b.h<?>>> r1 = r1.e
            r1.remove(r2)
        L_0x0020:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.b.c.a(com.a.a.d.c, boolean):com.a.a.d.b.h");
    }

    private ReferenceQueue<h<?>> a() {
        if (this.h == null) {
            this.h = new ReferenceQueue<>();
            Looper.myQueue().addIdleHandler(new d(this.e, this.h));
        }
        return this.h;
    }

    private static void a(String str, long j, com.a.a.d.c cVar) {
        Log.v("Engine", str + " in " + com.a.a.j.d.a(j) + "ms, key: " + cVar);
    }

    private h<?> b(com.a.a.d.c cVar, boolean z) {
        if (!z) {
            return null;
        }
        h<?> a2 = a(cVar);
        if (a2 != null) {
            a2.e();
            this.e.put(cVar, new e(cVar, a2, a()));
        }
        return a2;
    }

    public <T, Z, R> C0012c a(com.a.a.d.c cVar, int i, int i2, com.a.a.d.a.c<T> cVar2, com.a.a.g.b<T, Z> bVar, g<Z> gVar, com.a.a.d.d.f.c<Z, R> cVar3, i iVar, boolean z, b bVar2, com.a.a.h.e eVar) {
        boolean z2 = z;
        com.a.a.h.e eVar2 = eVar;
        com.a.a.j.h.a();
        long a2 = com.a.a.j.d.a();
        f a3 = this.b.a(cVar2.b(), cVar, i, i2, bVar.a(), bVar.b(), gVar, bVar.d(), cVar3, bVar.c());
        h<?> b2 = b((com.a.a.d.c) a3, z2);
        if (b2 != null) {
            eVar2.a((l<?>) b2);
            if (Log.isLoggable("Engine", 2)) {
                a("Loaded resource from cache", a2, a3);
            }
            return null;
        }
        h<?> a4 = a((com.a.a.d.c) a3, z2);
        if (a4 != null) {
            eVar2.a((l<?>) a4);
            if (Log.isLoggable("Engine", 2)) {
                a("Loaded resource from active resources", a2, a3);
            }
            return null;
        }
        d dVar = this.a.get(a3);
        if (dVar != null) {
            dVar.a(eVar2);
            if (Log.isLoggable("Engine", 2)) {
                a("Added to existing load", a2, a3);
            }
            return new C0012c(eVar2, dVar);
        }
        d a5 = this.d.a(a3, z2);
        i iVar2 = new i(a5, new a(a3, i, i2, cVar2, bVar, gVar, cVar3, this.g, bVar2, iVar), iVar);
        this.a.put(a3, a5);
        a5.a(eVar2);
        a5.a(iVar2);
        if (Log.isLoggable("Engine", 2)) {
            a("Started new load", a2, a3);
        }
        return new C0012c(eVar2, a5);
    }

    public void a(d dVar, com.a.a.d.c cVar) {
        com.a.a.j.h.a();
        if (dVar.equals(this.a.get(cVar))) {
            this.a.remove(cVar);
        }
    }

    public void a(l lVar) {
        com.a.a.j.h.a();
        if (lVar instanceof h) {
            ((h) lVar).f();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    public void a(com.a.a.d.c cVar, h<?> hVar) {
        com.a.a.j.h.a();
        if (hVar != null) {
            hVar.a(cVar, this);
            if (hVar.a()) {
                this.e.put(cVar, new e(cVar, hVar, a()));
            }
        }
        this.a.remove(cVar);
    }

    public void b(l<?> lVar) {
        com.a.a.j.h.a();
        this.f.a(lVar);
    }

    public void b(com.a.a.d.c cVar, h hVar) {
        com.a.a.j.h.a();
        this.e.remove(cVar);
        if (hVar.a()) {
            this.c.b(cVar, hVar);
        } else {
            this.f.a(hVar);
        }
    }
}
