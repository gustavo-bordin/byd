package com.a.a;

import android.graphics.Bitmap;
import com.a.a.d.c;
import com.a.a.d.d.d.b;
import com.a.a.d.g;
import com.a.a.g.f;
import com.a.a.h.a.a;
import com.a.a.h.a.d;
import java.io.InputStream;

public class e<ModelType> extends c<ModelType, InputStream, b, b> {
    e(f<ModelType, InputStream, b, b> fVar, Class<b> cls, c<ModelType, ?, ?, ?> cVar) {
        super(fVar, cls, cVar);
    }

    private com.a.a.d.d.d.e[] c(g<Bitmap>[] gVarArr) {
        com.a.a.d.d.d.e[] eVarArr = new com.a.a.d.d.d.e[gVarArr.length];
        for (int i = 0; i < gVarArr.length; i++) {
            eVarArr[i] = new com.a.a.d.d.d.e(gVarArr[i], this.c.a());
        }
        return eVarArr;
    }

    public e<ModelType> a() {
        return a(this.c.c());
    }

    /* renamed from: a */
    public e<ModelType> b(int i, int i2) {
        super.b(i, i2);
        return this;
    }

    /* renamed from: a */
    public e<ModelType> b(com.a.a.d.b.b bVar) {
        super.b(bVar);
        return this;
    }

    /* renamed from: a */
    public e<ModelType> b(com.a.a.d.b<InputStream> bVar) {
        super.b(bVar);
        return this;
    }

    /* renamed from: a */
    public e<ModelType> b(c cVar) {
        super.b(cVar);
        return this;
    }

    /* renamed from: a */
    public e<ModelType> b(com.a.a.d.e<InputStream, b> eVar) {
        super.b(eVar);
        return this;
    }

    /* renamed from: a */
    public e<ModelType> b(d<b> dVar) {
        super.b(dVar);
        return this;
    }

    /* renamed from: a */
    public e<ModelType> b(ModelType modeltype) {
        super.b(modeltype);
        return this;
    }

    /* renamed from: a */
    public e<ModelType> b(boolean z) {
        super.b(z);
        return this;
    }

    public e<ModelType> a(com.a.a.d.d.a.d... dVarArr) {
        return b((g<b>[]) c(dVarArr));
    }

    /* renamed from: a */
    public e<ModelType> b(g<b>... gVarArr) {
        super.b((g<ResourceType>[]) gVarArr);
        return this;
    }

    public e<ModelType> b() {
        return a(this.c.d());
    }

    public e<ModelType> c() {
        super.b(new a());
        return this;
    }

    /* renamed from: d */
    public e<ModelType> g() {
        return (e) super.clone();
    }

    /* access modifiers changed from: package-private */
    public void e() {
        b();
    }

    /* access modifiers changed from: package-private */
    public void f() {
        a();
    }
}
