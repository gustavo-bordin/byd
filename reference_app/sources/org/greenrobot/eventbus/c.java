package org.greenrobot.eventbus;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.android.b;

public class c {
    public static String a = "EventBus";
    static volatile c b;
    private static final d c = new d();
    private static final Map<Class<?>, List<Class<?>>> d = new HashMap();
    private final Map<Class<?>, CopyOnWriteArrayList<q>> e;
    private final Map<Object, List<Class<?>>> f;
    private final Map<Class<?>, Object> g;
    private final ThreadLocal<a> h;
    private final h i;
    private final l j;
    private final b k;
    private final a l;
    private final p m;
    private final ExecutorService n;
    private final boolean o;
    private final boolean p;
    private final boolean q;
    private final boolean r;
    private final boolean s;
    private final boolean t;
    private final int u;
    private final g v;

    static final class a {
        final List<Object> a = new ArrayList();
        boolean b;
        boolean c;
        q d;
        Object e;
        boolean f;

        a() {
        }
    }

    public c() {
        this(c);
    }

    c(d dVar) {
        this.h = new ThreadLocal<a>() {
            /* access modifiers changed from: protected */
            /* renamed from: a */
            public a initialValue() {
                return new a();
            }
        };
        this.v = dVar.a();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new ConcurrentHashMap();
        this.i = dVar.b();
        this.j = this.i != null ? this.i.a(this) : null;
        this.k = new b(this);
        this.l = new a(this);
        this.u = dVar.j != null ? dVar.j.size() : 0;
        this.m = new p(dVar.j, dVar.h, dVar.g);
        this.p = dVar.a;
        this.q = dVar.b;
        this.r = dVar.c;
        this.s = dVar.d;
        this.o = dVar.e;
        this.t = dVar.f;
        this.n = dVar.i;
    }

    private static List<Class<?>> a(Class<?> cls) {
        List<Class<?>> list;
        synchronized (d) {
            list = d.get(cls);
            if (list == null) {
                list = new ArrayList<>();
                for (Class<?> cls2 = cls; cls2 != null; cls2 = cls2.getSuperclass()) {
                    list.add(cls2);
                    a(list, (Class<?>[]) cls2.getInterfaces());
                }
                d.put(cls, list);
            }
        }
        return list;
    }

    public static c a() {
        c cVar;
        c cVar2 = b;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (c.class) {
            cVar = b;
            if (cVar == null) {
                cVar = new c();
                b = cVar;
            }
        }
        return cVar;
    }

    private void a(Object obj, Class<?> cls) {
        List list = this.e.get(cls);
        if (list != null) {
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                q qVar = (q) list.get(i2);
                if (qVar.a == obj) {
                    qVar.c = false;
                    list.remove(i2);
                    i2--;
                    size--;
                }
                i2++;
            }
        }
    }

    private void a(Object obj, a aVar) {
        boolean z;
        Class<?> cls = obj.getClass();
        if (this.t) {
            List<Class<?>> a2 = a(cls);
            int size = a2.size();
            z = false;
            for (int i2 = 0; i2 < size; i2++) {
                z |= a(obj, aVar, a2.get(i2));
            }
        } else {
            z = a(obj, aVar, cls);
        }
        if (!z) {
            if (this.q) {
                this.v.a(Level.FINE, "No subscribers registered for event " + cls);
            }
            if (this.s && cls != i.class && cls != n.class) {
                c(new i(this, obj));
            }
        }
    }

    private void a(Object obj, o oVar) {
        Class<?> cls = oVar.c;
        q qVar = new q(obj, oVar);
        CopyOnWriteArrayList copyOnWriteArrayList = this.e.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.e.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(qVar)) {
            throw new e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 > size) {
                break;
            } else if (i2 == size || oVar.d > ((q) copyOnWriteArrayList.get(i2)).b.d) {
                copyOnWriteArrayList.add(i2, qVar);
            } else {
                i2++;
            }
        }
        copyOnWriteArrayList.add(i2, qVar);
        List list = this.f.get(obj);
        if (list == null) {
            list = new ArrayList();
            this.f.put(obj, list);
        }
        list.add(cls);
        if (!oVar.e) {
            return;
        }
        if (this.t) {
            for (Map.Entry next : this.g.entrySet()) {
                if (cls.isAssignableFrom((Class) next.getKey())) {
                    b(qVar, next.getValue());
                }
            }
            return;
        }
        b(qVar, this.g.get(cls));
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, (Class<?>[]) cls.getInterfaces());
            }
        }
    }

    private void a(q qVar, Object obj, Throwable th) {
        if (obj instanceof n) {
            if (this.p) {
                g gVar = this.v;
                Level level = Level.SEVERE;
                gVar.a(level, "SubscriberExceptionEvent subscriber " + qVar.a.getClass() + " threw an exception", th);
                n nVar = (n) obj;
                g gVar2 = this.v;
                Level level2 = Level.SEVERE;
                gVar2.a(level2, "Initial event " + nVar.c + " caused exception in " + nVar.d, nVar.b);
            }
        } else if (this.o) {
            throw new e("Invoking subscriber failed", th);
        } else {
            if (this.p) {
                g gVar3 = this.v;
                Level level3 = Level.SEVERE;
                gVar3.a(level3, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + qVar.a.getClass(), th);
            }
            if (this.r) {
                c(new n(this, th, obj, qVar.a));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003a, code lost:
        if (r2.j != null) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003d, code lost:
        if (r5 != false) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0040, code lost:
        r2.j.a(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0045, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0046, code lost:
        a(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0049, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(org.greenrobot.eventbus.q r3, java.lang.Object r4, boolean r5) {
        /*
            r2 = this;
            int[] r0 = org.greenrobot.eventbus.c.AnonymousClass2.a
            org.greenrobot.eventbus.o r1 = r3.b
            org.greenrobot.eventbus.ThreadMode r1 = r1.b
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L_0x0046;
                case 2: goto L_0x003d;
                case 3: goto L_0x0038;
                case 4: goto L_0x0030;
                case 5: goto L_0x002a;
                default: goto L_0x000f;
            }
        L_0x000f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unknown thread mode: "
            r4.append(r5)
            org.greenrobot.eventbus.o r3 = r3.b
            org.greenrobot.eventbus.ThreadMode r3 = r3.b
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3)
            throw r2
        L_0x002a:
            org.greenrobot.eventbus.a r2 = r2.l
            r2.a(r3, r4)
            return
        L_0x0030:
            if (r5 == 0) goto L_0x0046
            org.greenrobot.eventbus.b r2 = r2.k
            r2.a(r3, r4)
            return
        L_0x0038:
            org.greenrobot.eventbus.l r5 = r2.j
            if (r5 == 0) goto L_0x0046
            goto L_0x0040
        L_0x003d:
            if (r5 == 0) goto L_0x0040
            goto L_0x0046
        L_0x0040:
            org.greenrobot.eventbus.l r2 = r2.j
            r2.a(r3, r4)
            return
        L_0x0046:
            r2.a((org.greenrobot.eventbus.q) r3, (java.lang.Object) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.c.a(org.greenrobot.eventbus.q, java.lang.Object, boolean):void");
    }

    private boolean a(Object obj, a aVar, Class<?> cls) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.e.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            aVar.e = obj;
            aVar.d = qVar;
            try {
                a(qVar, obj, aVar.c);
                if (aVar.f) {
                    return true;
                }
            } finally {
                aVar.e = null;
                aVar.d = null;
                aVar.f = false;
            }
        }
        return true;
    }

    private void b(q qVar, Object obj) {
        if (obj != null) {
            a(qVar, obj, d());
        }
    }

    private boolean d() {
        return this.i == null || this.i.a();
    }

    public void a(Object obj) {
        if (!b.a() || b.b()) {
            List<o> a2 = this.m.a(obj.getClass());
            synchronized (this) {
                for (o a3 : a2) {
                    a(obj, a3);
                }
            }
            return;
        }
        throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
    }

    /* access modifiers changed from: package-private */
    public void a(j jVar) {
        Object obj = jVar.a;
        q qVar = jVar.b;
        j.a(jVar);
        if (qVar.c) {
            a(qVar, obj);
        }
    }

    /* access modifiers changed from: package-private */
    public void a(q qVar, Object obj) {
        try {
            qVar.b.a.invoke(qVar.a, new Object[]{obj});
        } catch (InvocationTargetException e2) {
            a(qVar, obj, e2.getCause());
        } catch (IllegalAccessException e3) {
            throw new IllegalStateException("Unexpected exception", e3);
        }
    }

    /* access modifiers changed from: package-private */
    public ExecutorService b() {
        return this.n;
    }

    public synchronized void b(Object obj) {
        List<Class> list = this.f.get(obj);
        if (list != null) {
            for (Class a2 : list) {
                a(obj, (Class<?>) a2);
            }
            this.f.remove(obj);
        } else {
            g gVar = this.v;
            Level level = Level.WARNING;
            gVar.a(level, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    public g c() {
        return this.v;
    }

    public void c(Object obj) {
        a aVar = this.h.get();
        List<Object> list = aVar.a;
        list.add(obj);
        if (!aVar.b) {
            aVar.c = d();
            aVar.b = true;
            if (aVar.f) {
                throw new e("Internal error. Abort state was not reset");
            }
            while (!list.isEmpty()) {
                try {
                    a(list.remove(0), aVar);
                } finally {
                    aVar.b = false;
                    aVar.c = false;
                }
            }
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.u + ", eventInheritance=" + this.t + "]";
    }
}
