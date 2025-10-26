package com.a.a.e;

import com.a.a.j.h;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

class a implements g {
    private final Set<h> a = Collections.newSetFromMap(new WeakHashMap());
    private boolean b;
    private boolean c;

    a() {
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.b = true;
        for (T d : h.a(this.a)) {
            d.d();
        }
    }

    public void a(h hVar) {
        this.a.add(hVar);
        if (this.c) {
            hVar.f();
        } else if (this.b) {
            hVar.d();
        } else {
            hVar.e();
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.b = false;
        for (T e : h.a(this.a)) {
            e.e();
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        this.c = true;
        for (T f : h.a(this.a)) {
            f.f();
        }
    }
}
