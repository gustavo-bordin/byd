package com.a.a.d.c.b;

import android.content.Context;
import com.a.a.d.a.f;
import com.a.a.d.c.c;
import com.a.a.d.c.d;
import com.a.a.d.c.k;
import com.a.a.d.c.l;
import com.a.a.d.c.m;
import java.io.InputStream;

public class a implements d<d> {
    private final k<d, d> a;

    /* renamed from: com.a.a.d.c.b.a$a  reason: collision with other inner class name */
    public static class C0014a implements m<d, InputStream> {
        private final k<d, d> a = new k<>(500);

        public l<d, InputStream> a(Context context, c cVar) {
            return new a(this.a);
        }

        public void a() {
        }
    }

    public a() {
        this((k<d, d>) null);
    }

    public a(k<d, d> kVar) {
        this.a = kVar;
    }

    public com.a.a.d.a.c<InputStream> a(d dVar, int i, int i2) {
        if (this.a != null) {
            d a2 = this.a.a(dVar, 0, 0);
            if (a2 == null) {
                this.a.a(dVar, 0, 0, dVar);
            } else {
                dVar = a2;
            }
        }
        return new f(dVar);
    }
}
