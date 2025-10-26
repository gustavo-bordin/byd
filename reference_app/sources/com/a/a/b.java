package com.a.a;

import android.os.ParcelFileDescriptor;
import com.a.a.d.c.f;
import com.a.a.d.c.g;
import com.a.a.d.c.l;
import com.a.a.d.d.f.c;
import com.a.a.g.e;
import com.a.a.j;
import java.io.InputStream;

public class b<ModelType> extends a<ModelType> {
    private final l<ModelType, InputStream> g;
    private final l<ModelType, ParcelFileDescriptor> h;
    private final j.c i;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    b(java.lang.Class<ModelType> r9, com.a.a.d.c.l<ModelType, java.io.InputStream> r10, com.a.a.d.c.l<ModelType, android.os.ParcelFileDescriptor> r11, android.content.Context r12, com.a.a.g r13, com.a.a.e.m r14, com.a.a.e.g r15, com.a.a.j.c r16) {
        /*
            r8 = this;
            r7 = r8
            java.lang.Class<com.a.a.d.d.e.a> r3 = com.a.a.d.d.e.a.class
            java.lang.Class<com.a.a.d.d.b.b> r4 = com.a.a.d.d.b.b.class
            r5 = 0
            r0 = r13
            r1 = r10
            r2 = r11
            com.a.a.g.e r3 = a(r0, r1, r2, r3, r4, r5)
            r0 = r7
            r1 = r12
            r2 = r9
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = r10
            r7.g = r0
            r0 = r11
            r7.h = r0
            r0 = r16
            r7.i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.b.<init>(java.lang.Class, com.a.a.d.c.l, com.a.a.d.c.l, android.content.Context, com.a.a.g, com.a.a.e.m, com.a.a.e.g, com.a.a.j$c):void");
    }

    private static <A, Z, R> e<A, g, Z, R> a(g gVar, l<A, InputStream> lVar, l<A, ParcelFileDescriptor> lVar2, Class<Z> cls, Class<R> cls2, c<Z, R> cVar) {
        if (lVar == null && lVar2 == null) {
            return null;
        }
        if (cVar == null) {
            cVar = gVar.a(cls, cls2);
        }
        return new e<>(new f(lVar, lVar2), cVar, gVar.b(g.class, cls));
    }

    public f<ModelType> h() {
        return (f) this.i.a(new f(this, this.g, this.i));
    }
}
