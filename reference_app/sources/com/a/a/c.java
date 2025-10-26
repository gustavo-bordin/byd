package com.a.a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.a.a.d.b.b;
import com.a.a.e.g;
import com.a.a.e.m;
import com.a.a.g.a;
import com.a.a.g.f;
import com.a.a.h.a.e;
import com.a.a.h.b.j;
import com.a.a.h.d;
import com.a.a.j.h;

public class c<ModelType, DataType, ResourceType, TranscodeType> implements Cloneable {
    private boolean A;
    private Drawable B;
    private int C;
    protected final Class<ModelType> a;
    protected final Context b;
    protected final g c;
    protected final Class<TranscodeType> d;
    protected final m e;
    protected final g f;
    private a<ModelType, DataType, ResourceType, TranscodeType> g;
    private ModelType h;
    private com.a.a.d.c i;
    private boolean j;
    private int k;
    private int l;
    private d<? super ModelType, TranscodeType> m;
    private Float n;
    private c<?, ?, ?, TranscodeType> o;
    private Float p;
    private Drawable q;
    private Drawable r;
    private i s;
    private boolean t;
    private com.a.a.h.a.d<TranscodeType> u;
    private int v;
    private int w;
    private b x;
    private com.a.a.d.g<ResourceType> y;
    private boolean z;

    /* renamed from: com.a.a.c$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = new int[ImageView.ScaleType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|1|2|3|4|5|6|7|8|10) */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        static {
            /*
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0014 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x0014 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0014 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0014 }
            L_0x0014:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001f }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x001f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001f }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001f }
            L_0x001f:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x002a }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x002a }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0035 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x0035 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0035 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0035 }
            L_0x0035:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.a.a.c.AnonymousClass1.<clinit>():void");
        }
    }

    c(Context context, Class<ModelType> cls, f<ModelType, DataType, ResourceType, TranscodeType> fVar, Class<TranscodeType> cls2, g gVar, m mVar, g gVar2) {
        this.i = com.a.a.i.a.a();
        this.p = Float.valueOf(1.0f);
        a<ModelType, DataType, ResourceType, TranscodeType> aVar = null;
        this.s = null;
        this.t = true;
        this.u = e.a();
        this.v = -1;
        this.w = -1;
        this.x = b.RESULT;
        this.y = com.a.a.d.d.d.b();
        this.b = context;
        this.a = cls;
        this.d = cls2;
        this.c = gVar;
        this.e = mVar;
        this.f = gVar2;
        this.g = fVar != null ? new a<>(fVar) : aVar;
        if (context == null) {
            throw new NullPointerException("Context can't be null");
        } else if (cls != null && fVar == null) {
            throw new NullPointerException("LoadProvider must not be null");
        }
    }

    c(f<ModelType, DataType, ResourceType, TranscodeType> fVar, Class<TranscodeType> cls, c<ModelType, ?, ?, ?> cVar) {
        this(cVar.b, cVar.a, fVar, cls, cVar.c, cVar.e, cVar.f);
        this.h = cVar.h;
        this.j = cVar.j;
        this.i = cVar.i;
        this.x = cVar.x;
        this.t = cVar.t;
    }

    private com.a.a.h.b a(j<TranscodeType> jVar, float f2, i iVar, com.a.a.h.c cVar) {
        a<ModelType, DataType, ResourceType, TranscodeType> aVar = this.g;
        ModelType modeltype = this.h;
        com.a.a.d.c cVar2 = this.i;
        Context context = this.b;
        Drawable drawable = this.q;
        int i2 = this.k;
        Drawable drawable2 = this.r;
        int i3 = this.l;
        Drawable drawable3 = this.B;
        int i4 = this.C;
        d<? super ModelType, TranscodeType> dVar = this.m;
        com.a.a.d.b.c b2 = this.c.b();
        com.a.a.d.g<ResourceType> gVar = this.y;
        Class<TranscodeType> cls = this.d;
        boolean z2 = this.t;
        com.a.a.d.b.c cVar3 = b2;
        com.a.a.h.a.d<TranscodeType> dVar2 = this.u;
        int i5 = this.w;
        int i6 = this.v;
        int i7 = i6;
        return com.a.a.h.a.a(aVar, modeltype, cVar2, context, iVar, jVar, f2, drawable, i2, drawable2, i3, drawable3, i4, dVar, cVar, cVar3, gVar, cls, z2, dVar2, i5, i7, this.x);
    }

    private com.a.a.h.b a(j<TranscodeType> jVar, com.a.a.h.f fVar) {
        if (this.o != null) {
            if (this.A) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            if (this.o.u.equals(e.a())) {
                this.o.u = this.u;
            }
            if (this.o.s == null) {
                this.o.s = a();
            }
            if (h.a(this.w, this.v) && !h.a(this.o.w, this.o.v)) {
                this.o.b(this.w, this.v);
            }
            com.a.a.h.f fVar2 = new com.a.a.h.f(fVar);
            com.a.a.h.b a2 = a(jVar, this.p.floatValue(), this.s, fVar2);
            this.A = true;
            com.a.a.h.b a3 = this.o.a(jVar, fVar2);
            this.A = false;
            fVar2.a(a2, a3);
            return fVar2;
        } else if (this.n == null) {
            return a(jVar, this.p.floatValue(), this.s, fVar);
        } else {
            com.a.a.h.f fVar3 = new com.a.a.h.f(fVar);
            fVar3.a(a(jVar, this.p.floatValue(), this.s, fVar3), a(jVar, this.n.floatValue(), a(), fVar3));
            return fVar3;
        }
    }

    private i a() {
        return this.s == i.LOW ? i.NORMAL : this.s == i.NORMAL ? i.HIGH : i.IMMEDIATE;
    }

    private com.a.a.h.b b(j<TranscodeType> jVar) {
        if (this.s == null) {
            this.s = i.NORMAL;
        }
        return a(jVar, (com.a.a.h.f) null);
    }

    public j<TranscodeType> a(ImageView imageView) {
        h.a();
        if (imageView == null) {
            throw new IllegalArgumentException("You must pass in a non null View");
        }
        if (!this.z && imageView.getScaleType() != null) {
            switch (AnonymousClass1.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    f();
                    break;
                case 2:
                case 3:
                case 4:
                    e();
                    break;
            }
        }
        return a(this.c.a(imageView, this.d));
    }

    public <Y extends j<TranscodeType>> Y a(Y y2) {
        h.a();
        if (y2 == null) {
            throw new IllegalArgumentException("You must pass in a non null Target");
        } else if (!this.j) {
            throw new IllegalArgumentException("You must first set a model (try #load())");
        } else {
            com.a.a.h.b c2 = y2.c();
            if (c2 != null) {
                c2.d();
                this.e.b(c2);
                c2.a();
            }
            com.a.a.h.b b2 = b(y2);
            y2.a(b2);
            this.f.a(y2);
            this.e.a(b2);
            return y2;
        }
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(int i2, int i3) {
        if (!h.a(i2, i3)) {
            throw new IllegalArgumentException("Width and height must be Target#SIZE_ORIGINAL or > 0");
        }
        this.w = i2;
        this.v = i3;
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(b bVar) {
        this.x = bVar;
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(com.a.a.d.b<DataType> bVar) {
        if (this.g != null) {
            this.g.a(bVar);
        }
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(com.a.a.d.c cVar) {
        if (cVar == null) {
            throw new NullPointerException("Signature must not be null");
        }
        this.i = cVar;
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(com.a.a.d.e<DataType, ResourceType> eVar) {
        if (this.g != null) {
            this.g.a(eVar);
        }
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(com.a.a.h.a.d<TranscodeType> dVar) {
        if (dVar == null) {
            throw new NullPointerException("Animation factory must not be null!");
        }
        this.u = dVar;
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(ModelType modeltype) {
        this.h = modeltype;
        this.j = true;
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(boolean z2) {
        this.t = !z2;
        return this;
    }

    public c<ModelType, DataType, ResourceType, TranscodeType> b(com.a.a.d.g<ResourceType>... gVarArr) {
        this.z = true;
        if (gVarArr.length == 1) {
            this.y = gVarArr[0];
            return this;
        }
        this.y = new com.a.a.d.d(gVarArr);
        return this;
    }

    /* access modifiers changed from: package-private */
    public void e() {
    }

    /* access modifiers changed from: package-private */
    public void f() {
    }

    /* renamed from: g */
    public c<ModelType, DataType, ResourceType, TranscodeType> clone() {
        try {
            c<ModelType, DataType, ResourceType, TranscodeType> cVar = (c) super.clone();
            cVar.g = this.g != null ? this.g.clone() : null;
            return cVar;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }
}
