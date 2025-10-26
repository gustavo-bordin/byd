package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.a.b;

class p {
    private static final Map<Class<?>, List<o>> a = new ConcurrentHashMap();
    private static final a[] e = new a[4];
    private List<b> b;
    private final boolean c;
    private final boolean d;

    static class a {
        final List<o> a = new ArrayList();
        final Map<Class, Object> b = new HashMap();
        final Map<String, Class> c = new HashMap();
        final StringBuilder d = new StringBuilder(128);
        Class<?> e;
        Class<?> f;
        boolean g;
        org.greenrobot.eventbus.a.a h;

        a() {
        }

        private boolean b(Method method, Class<?> cls) {
            this.d.setLength(0);
            this.d.append(method.getName());
            StringBuilder sb = this.d;
            sb.append('>');
            sb.append(cls.getName());
            String sb2 = this.d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class put = this.c.put(sb2, declaringClass);
            if (put == null || put.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.c.put(sb2, put);
            return false;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.a.clear();
            this.b.clear();
            this.c.clear();
            this.d.setLength(0);
            this.e = null;
            this.f = null;
            this.g = false;
            this.h = null;
        }

        /* access modifiers changed from: package-private */
        public void a(Class<?> cls) {
            this.f = cls;
            this.e = cls;
            this.g = false;
            this.h = null;
        }

        /* access modifiers changed from: package-private */
        public boolean a(Method method, Class<?> cls) {
            Object put = this.b.put(cls, method);
            if (put == null) {
                return true;
            }
            if (put instanceof Method) {
                if (!b((Method) put, cls)) {
                    throw new IllegalStateException();
                }
                this.b.put(cls, this);
            }
            return b(method, cls);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (!this.g) {
                this.f = this.f.getSuperclass();
                String name = this.f.getName();
                if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.") && !name.startsWith("androidx.")) {
                    return;
                }
            }
            this.f = null;
        }
    }

    p(List<b> list, boolean z, boolean z2) {
        this.b = list;
        this.c = z;
        this.d = z2;
    }

    private List<o> a(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.a);
        aVar.a();
        synchronized (e) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                try {
                    if (e[i] == null) {
                        e[i] = aVar;
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    private a a() {
        synchronized (e) {
            int i = 0;
            while (i < 4) {
                try {
                    a aVar = e[i];
                    if (aVar != null) {
                        e[i] = null;
                        return aVar;
                    }
                    i++;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            return new a();
        }
    }

    private List<o> b(Class<?> cls) {
        a a2 = a();
        a2.a(cls);
        while (a2.f != null) {
            a2.h = b(a2);
            if (a2.h != null) {
                for (o oVar : a2.h.b()) {
                    if (a2.a(oVar.a, oVar.c)) {
                        a2.a.add(oVar);
                    }
                }
            } else {
                c(a2);
            }
            a2.b();
        }
        return a(a2);
    }

    private org.greenrobot.eventbus.a.a b(a aVar) {
        if (!(aVar.h == null || aVar.h.c() == null)) {
            org.greenrobot.eventbus.a.a c2 = aVar.h.c();
            if (aVar.f == c2.a()) {
                return c2;
            }
        }
        if (this.b == null) {
            return null;
        }
        for (b a2 : this.b) {
            org.greenrobot.eventbus.a.a a3 = a2.a(aVar.f);
            if (a3 != null) {
                return a3;
            }
        }
        return null;
    }

    private List<o> c(Class<?> cls) {
        a a2 = a();
        a2.a(cls);
        while (a2.f != null) {
            c(a2);
            a2.b();
        }
        return a(a2);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:3|4|5) */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ed, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ee, code lost:
        r15 = "Could not inspect methods of " + r15.f.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0107, code lost:
        if (r14.d != false) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0109, code lost:
        r14 = new java.lang.StringBuilder();
        r14.append(r15);
        r15 = ". Please consider using EventBus annotation processor to avoid reflection.";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0113, code lost:
        r14.append(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x011b, code lost:
        r14 = new java.lang.StringBuilder();
        r14.append(r15);
        r15 = ". Please make this class visible to EventBus annotation processor to avoid reflection.";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x012b, code lost:
        throw new org.greenrobot.eventbus.e(r14.toString(), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:?, code lost:
        r1 = r15.f.getMethods();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        r15.g = true;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0008 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c(org.greenrobot.eventbus.p.a r15) {
        /*
            r14 = this;
            r0 = 1
            java.lang.Class<?> r1 = r15.f     // Catch:{ Throwable -> 0x0008 }
            java.lang.reflect.Method[] r1 = r1.getDeclaredMethods()     // Catch:{ Throwable -> 0x0008 }
            goto L_0x0010
        L_0x0008:
            java.lang.Class<?> r1 = r15.f     // Catch:{ LinkageError -> 0x00ed }
            java.lang.reflect.Method[] r1 = r1.getMethods()     // Catch:{ LinkageError -> 0x00ed }
            r15.g = r0
        L_0x0010:
            int r2 = r1.length
            r3 = 0
            r4 = r3
        L_0x0013:
            if (r4 >= r2) goto L_0x00ec
            r6 = r1[r4]
            int r5 = r6.getModifiers()
            r7 = r5 & 1
            if (r7 == 0) goto L_0x00a5
            r5 = r5 & 5192(0x1448, float:7.276E-42)
            if (r5 != 0) goto L_0x00a5
            java.lang.Class[] r5 = r6.getParameterTypes()
            int r7 = r5.length
            if (r7 != r0) goto L_0x0059
            java.lang.Class<org.greenrobot.eventbus.m> r7 = org.greenrobot.eventbus.m.class
            java.lang.annotation.Annotation r7 = r6.getAnnotation(r7)
            org.greenrobot.eventbus.m r7 = (org.greenrobot.eventbus.m) r7
            if (r7 == 0) goto L_0x00e8
            r8 = r5[r3]
            boolean r5 = r15.a(r6, r8)
            if (r5 == 0) goto L_0x00e8
            org.greenrobot.eventbus.ThreadMode r9 = r7.a()
            java.util.List<org.greenrobot.eventbus.o> r11 = r15.a
            org.greenrobot.eventbus.o r12 = new org.greenrobot.eventbus.o
            int r10 = r7.c()
            boolean r13 = r7.b()
            r5 = r12
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            r11.add(r12)
            goto L_0x00e8
        L_0x0059:
            boolean r7 = r14.c
            if (r7 == 0) goto L_0x00e8
            java.lang.Class<org.greenrobot.eventbus.m> r7 = org.greenrobot.eventbus.m.class
            boolean r7 = r6.isAnnotationPresent(r7)
            if (r7 == 0) goto L_0x00e8
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.Class r15 = r6.getDeclaringClass()
            java.lang.String r15 = r15.getName()
            r14.append(r15)
            java.lang.String r15 = "."
            r14.append(r15)
            java.lang.String r15 = r6.getName()
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            org.greenrobot.eventbus.e r15 = new org.greenrobot.eventbus.e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "@Subscribe method "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r14 = "must have exactly 1 parameter but has "
            r0.append(r14)
            int r14 = r5.length
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            r15.<init>(r14)
            throw r15
        L_0x00a5:
            boolean r5 = r14.c
            if (r5 == 0) goto L_0x00e8
            java.lang.Class<org.greenrobot.eventbus.m> r5 = org.greenrobot.eventbus.m.class
            boolean r5 = r6.isAnnotationPresent(r5)
            if (r5 == 0) goto L_0x00e8
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.Class r15 = r6.getDeclaringClass()
            java.lang.String r15 = r15.getName()
            r14.append(r15)
            java.lang.String r15 = "."
            r14.append(r15)
            java.lang.String r15 = r6.getName()
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            org.greenrobot.eventbus.e r15 = new org.greenrobot.eventbus.e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r14)
            java.lang.String r14 = " is a illegal @Subscribe method: must be public, non-static, and non-abstract"
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            r15.<init>(r14)
            throw r15
        L_0x00e8:
            int r4 = r4 + 1
            goto L_0x0013
        L_0x00ec:
            return
        L_0x00ed:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Could not inspect methods of "
            r1.append(r2)
            java.lang.Class<?> r15 = r15.f
            java.lang.String r15 = r15.getName()
            r1.append(r15)
            java.lang.String r15 = r1.toString()
            boolean r14 = r14.d
            if (r14 == 0) goto L_0x011b
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r15)
            java.lang.String r15 = ". Please consider using EventBus annotation processor to avoid reflection."
        L_0x0113:
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            goto L_0x0126
        L_0x011b:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r15)
            java.lang.String r15 = ". Please make this class visible to EventBus annotation processor to avoid reflection."
            goto L_0x0113
        L_0x0126:
            org.greenrobot.eventbus.e r15 = new org.greenrobot.eventbus.e
            r15.<init>(r14, r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eventbus.p.c(org.greenrobot.eventbus.p$a):void");
    }

    /* access modifiers changed from: package-private */
    public List<o> a(Class<?> cls) {
        List<o> list = a.get(cls);
        if (list != null) {
            return list;
        }
        List<o> c2 = this.d ? c(cls) : b(cls);
        if (c2.isEmpty()) {
            throw new e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
        }
        a.put(cls, c2);
        return c2;
    }
}
