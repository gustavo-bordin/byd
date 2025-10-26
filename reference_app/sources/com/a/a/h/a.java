package com.a.a.h;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.a.a.d.b.b;
import com.a.a.d.b.c;
import com.a.a.d.b.l;
import com.a.a.d.g;
import com.a.a.g.f;
import com.a.a.h.a.d;
import com.a.a.h.b.h;
import com.a.a.h.b.j;
import com.a.a.i;
import java.util.Queue;

public final class a<A, T, Z, R> implements b, h, e {
    private static final Queue<a<?, ?, ?, ?>> a = com.a.a.j.h.a(0);
    private l<?> A;
    private c.C0012c B;
    private long C;
    private C0015a D;
    private final String b = String.valueOf(hashCode());
    private com.a.a.d.c c;
    private Drawable d;
    private int e;
    private int f;
    private int g;
    private Context h;
    private g<Z> i;
    private f<A, T, Z, R> j;
    private c k;
    private A l;
    private Class<R> m;
    private boolean n;
    private i o;
    private j<R> p;
    private d<? super A, R> q;
    private float r;
    private c s;
    private d<R> t;
    private int u;
    private int v;
    private b w;
    private Drawable x;
    private Drawable y;
    private boolean z;

    /* renamed from: com.a.a.h.a$a  reason: collision with other inner class name */
    private enum C0015a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CANCELLED,
        CLEARED,
        PAUSED
    }

    private a() {
    }

    public static <A, T, Z, R> a<A, T, Z, R> a(f<A, T, Z, R> fVar, A a2, com.a.a.d.c cVar, Context context, i iVar, j<R> jVar, float f2, Drawable drawable, int i2, Drawable drawable2, int i3, Drawable drawable3, int i4, d<? super A, R> dVar, c cVar2, c cVar3, g<Z> gVar, Class<R> cls, boolean z2, d<R> dVar2, int i5, int i6, b bVar) {
        a<A, T, Z, R> poll = a.poll();
        if (poll == null) {
            poll = new a<>();
        }
        poll.b(fVar, a2, cVar, context, iVar, jVar, f2, drawable, i2, drawable2, i3, drawable3, i4, dVar, cVar2, cVar3, gVar, cls, z2, dVar2, i5, i6, bVar);
        return poll;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001c, code lost:
        if (r7.q.a(r9, r7.l, r7.p, r7.z, r6) == false) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.a.a.d.b.l<?> r8, R r9) {
        /*
            r7 = this;
            boolean r6 = r7.p()
            com.a.a.h.a$a r0 = com.a.a.h.a.C0015a.COMPLETE
            r7.D = r0
            r7.A = r8
            com.a.a.h.d<? super A, R> r0 = r7.q
            if (r0 == 0) goto L_0x001e
            com.a.a.h.d<? super A, R> r0 = r7.q
            A r2 = r7.l
            com.a.a.h.b.j<R> r3 = r7.p
            boolean r4 = r7.z
            r1 = r9
            r5 = r6
            boolean r0 = r0.a(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L_0x002b
        L_0x001e:
            com.a.a.h.a.d<R> r0 = r7.t
            boolean r1 = r7.z
            com.a.a.h.a.c r0 = r0.a(r1, r6)
            com.a.a.h.b.j<R> r1 = r7.p
            r1.a(r9, r0)
        L_0x002b:
            r7.q()
            java.lang.String r9 = "GenericRequest"
            r0 = 2
            boolean r9 = android.util.Log.isLoggable(r9, r0)
            if (r9 == 0) goto L_0x006b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "Resource ready in "
            r9.append(r0)
            long r0 = r7.C
            double r0 = com.a.a.j.d.a(r0)
            r9.append(r0)
            java.lang.String r0 = " size: "
            r9.append(r0)
            int r8 = r8.c()
            double r0 = (double) r8
            r2 = 4517110426252607488(0x3eb0000000000000, double:9.5367431640625E-7)
            double r0 = r0 * r2
            r9.append(r0)
            java.lang.String r8 = " fromCache: "
            r9.append(r8)
            boolean r8 = r7.z
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r7.a((java.lang.String) r8)
        L_0x006b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.h.a.a(com.a.a.d.b.l, java.lang.Object):void");
    }

    private void a(String str) {
        Log.v("GenericRequest", str + " this: " + this.b);
    }

    private static void a(String str, Object obj, String str2) {
        if (obj == null) {
            StringBuilder sb = new StringBuilder(str);
            sb.append(" must not be null");
            if (str2 != null) {
                sb.append(", ");
                sb.append(str2);
            }
            throw new NullPointerException(sb.toString());
        }
    }

    private void b(l lVar) {
        this.s.a(lVar);
        this.A = null;
    }

    private void b(f<A, T, Z, R> fVar, A a2, com.a.a.d.c cVar, Context context, i iVar, j<R> jVar, float f2, Drawable drawable, int i2, Drawable drawable2, int i3, Drawable drawable3, int i4, d<? super A, R> dVar, c cVar2, c cVar3, g<Z> gVar, Class<R> cls, boolean z2, d<R> dVar2, int i5, int i6, b bVar) {
        String str;
        Object b2;
        String str2;
        A a3 = a2;
        g<Z> gVar2 = gVar;
        f<A, T, Z, R> fVar2 = fVar;
        this.j = fVar2;
        this.l = a3;
        this.c = cVar;
        this.d = drawable3;
        this.e = i4;
        this.h = context.getApplicationContext();
        this.o = iVar;
        this.p = jVar;
        this.r = f2;
        this.x = drawable;
        this.f = i2;
        this.y = drawable2;
        this.g = i3;
        this.q = dVar;
        this.k = cVar2;
        this.s = cVar3;
        this.i = gVar2;
        this.m = cls;
        this.n = z2;
        this.t = dVar2;
        this.u = i5;
        this.v = i6;
        this.w = bVar;
        this.D = C0015a.PENDING;
        if (a3 != null) {
            a("ModelLoader", fVar2.e(), "try .using(ModelLoader)");
            a("Transcoder", fVar2.f(), "try .as*(Class).transcode(ResourceTranscoder)");
            a("Transformation", gVar2, "try .transform(UnitTransformation.get())");
            if (bVar.a()) {
                str = "SourceEncoder";
                b2 = fVar2.c();
                str2 = "try .sourceEncoder(Encoder) or .diskCacheStrategy(NONE/RESULT)";
            } else {
                str = "SourceDecoder";
                b2 = fVar2.b();
                str2 = "try .decoder/.imageDecoder/.videoDecoder(ResourceDecoder) or .diskCacheStrategy(ALL/SOURCE)";
            }
            a(str, b2, str2);
            if (bVar.a() || bVar.b()) {
                a("CacheDecoder", fVar2.a(), "try .cacheDecoder(ResouceDecoder) or .diskCacheStrategy(NONE)");
            }
            if (bVar.b()) {
                a("Encoder", fVar2.d(), "try .encode(ResourceEncoder) or .diskCacheStrategy(NONE/SOURCE)");
            }
        }
    }

    private void b(Exception exc) {
        if (o()) {
            Drawable k2 = this.l == null ? k() : null;
            if (k2 == null) {
                k2 = l();
            }
            if (k2 == null) {
                k2 = m();
            }
            this.p.a(exc, k2);
        }
    }

    private Drawable k() {
        if (this.d == null && this.e > 0) {
            this.d = this.h.getResources().getDrawable(this.e);
        }
        return this.d;
    }

    private Drawable l() {
        if (this.y == null && this.g > 0) {
            this.y = this.h.getResources().getDrawable(this.g);
        }
        return this.y;
    }

    private Drawable m() {
        if (this.x == null && this.f > 0) {
            this.x = this.h.getResources().getDrawable(this.f);
        }
        return this.x;
    }

    private boolean n() {
        return this.k == null || this.k.a(this);
    }

    private boolean o() {
        return this.k == null || this.k.b(this);
    }

    private boolean p() {
        return this.k == null || !this.k.c();
    }

    private void q() {
        if (this.k != null) {
            this.k.c(this);
        }
    }

    public void a() {
        this.j = null;
        this.l = null;
        this.h = null;
        this.p = null;
        this.x = null;
        this.y = null;
        this.d = null;
        this.q = null;
        this.k = null;
        this.i = null;
        this.t = null;
        this.z = false;
        this.B = null;
        a.offer(this);
    }

    public void a(int i2, int i3) {
        if (Log.isLoggable("GenericRequest", 2)) {
            a("Got onSizeReady in " + com.a.a.j.d.a(this.C));
        }
        if (this.D == C0015a.WAITING_FOR_SIZE) {
            this.D = C0015a.RUNNING;
            int round = Math.round(this.r * ((float) i2));
            int round2 = Math.round(this.r * ((float) i3));
            com.a.a.d.a.c<T> a2 = this.j.e().a(this.l, round, round2);
            if (a2 == null) {
                a(new Exception("Failed to load model: '" + this.l + "'"));
                return;
            }
            com.a.a.d.d.f.c<Z, R> f2 = this.j.f();
            if (Log.isLoggable("GenericRequest", 2)) {
                a("finished setup for calling load in " + com.a.a.j.d.a(this.C));
            }
            boolean z2 = true;
            this.z = true;
            this.B = this.s.a(this.c, round, round2, a2, this.j, this.i, f2, this.o, this.n, this.w, this);
            if (this.A == null) {
                z2 = false;
            }
            this.z = z2;
            if (Log.isLoggable("GenericRequest", 2)) {
                a("finished onSizeReady in " + com.a.a.j.d.a(this.C));
            }
        }
    }

    public void a(l<?> lVar) {
        if (lVar == null) {
            a(new Exception("Expected to receive a Resource<R> with an object of " + this.m + " inside, but instead got null."));
            return;
        }
        Object b2 = lVar.b();
        if (b2 == null || !this.m.isAssignableFrom(b2.getClass())) {
            b((l) lVar);
            StringBuilder sb = new StringBuilder();
            sb.append("Expected to receive an object of ");
            sb.append(this.m);
            sb.append(" but instead got ");
            sb.append(b2 != null ? b2.getClass() : "");
            sb.append("{");
            sb.append(b2);
            sb.append("}");
            sb.append(" inside Resource{");
            sb.append(lVar);
            sb.append("}.");
            sb.append(b2 != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
            a(new Exception(sb.toString()));
        } else if (!n()) {
            b((l) lVar);
            this.D = C0015a.COMPLETE;
        } else {
            a(lVar, b2);
        }
    }

    public void a(Exception exc) {
        if (Log.isLoggable("GenericRequest", 3)) {
            Log.d("GenericRequest", "load failed", exc);
        }
        this.D = C0015a.FAILED;
        if (this.q == null || !this.q.a(exc, this.l, this.p, p())) {
            b(exc);
        }
    }

    public void b() {
        this.C = com.a.a.j.d.a();
        if (this.l == null) {
            a((Exception) null);
            return;
        }
        this.D = C0015a.WAITING_FOR_SIZE;
        if (com.a.a.j.h.a(this.u, this.v)) {
            a(this.u, this.v);
        } else {
            this.p.a((h) this);
        }
        if (!g() && !j() && o()) {
            this.p.c(m());
        }
        if (Log.isLoggable("GenericRequest", 2)) {
            a("finished run method in " + com.a.a.j.d.a(this.C));
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        this.D = C0015a.CANCELLED;
        if (this.B != null) {
            this.B.a();
            this.B = null;
        }
    }

    public void d() {
        com.a.a.j.h.a();
        if (this.D != C0015a.CLEARED) {
            c();
            if (this.A != null) {
                b((l) this.A);
            }
            if (o()) {
                this.p.b(m());
            }
            this.D = C0015a.CLEARED;
        }
    }

    public void e() {
        d();
        this.D = C0015a.PAUSED;
    }

    public boolean f() {
        return this.D == C0015a.RUNNING || this.D == C0015a.WAITING_FOR_SIZE;
    }

    public boolean g() {
        return this.D == C0015a.COMPLETE;
    }

    public boolean h() {
        return g();
    }

    public boolean i() {
        return this.D == C0015a.CANCELLED || this.D == C0015a.CLEARED;
    }

    public boolean j() {
        return this.D == C0015a.FAILED;
    }
}
