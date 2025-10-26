package com.a.a.d;

import com.a.a.d.b.l;
import java.util.Arrays;
import java.util.Collection;

public class d<T> implements g<T> {
    private final Collection<? extends g<T>> a;
    private String b;

    @SafeVarargs
    public d(g<T>... gVarArr) {
        if (gVarArr.length < 1) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.a = Arrays.asList(gVarArr);
    }

    public l<T> a(l<T> lVar, int i, int i2) {
        l<T> lVar2 = lVar;
        for (g a2 : this.a) {
            l<T> a3 = a2.a(lVar2, i, i2);
            if (lVar2 != null && !lVar2.equals(lVar) && !lVar2.equals(a3)) {
                lVar2.d();
            }
            lVar2 = a3;
        }
        return lVar2;
    }

    public String a() {
        if (this.b == null) {
            StringBuilder sb = new StringBuilder();
            for (g a2 : this.a) {
                sb.append(a2.a());
            }
            this.b = sb.toString();
        }
        return this.b;
    }
}
