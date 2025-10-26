package com.a.a.d.b.b;

import android.annotation.SuppressLint;
import com.a.a.d.b.b.h;
import com.a.a.d.b.l;
import com.a.a.d.c;
import com.a.a.j.e;

public class g extends e<c, l<?>> implements h {
    private h.a a;

    public g(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public int a(l<?> lVar) {
        return lVar.c();
    }

    public /* synthetic */ l a(c cVar) {
        return (l) super.c(cVar);
    }

    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 60) {
            a();
        } else if (i >= 40) {
            b(b() / 2);
        }
    }

    public void a(h.a aVar) {
        this.a = aVar;
    }

    /* access modifiers changed from: protected */
    public void a(c cVar, l<?> lVar) {
        if (this.a != null) {
            this.a.b(lVar);
        }
    }

    public /* bridge */ /* synthetic */ l b(c cVar, l lVar) {
        return (l) super.b(cVar, lVar);
    }
}
