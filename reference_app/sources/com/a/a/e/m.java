package com.a.a.e;

import com.a.a.h.b;
import com.a.a.j.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

public class m {
    private final Set<b> a = Collections.newSetFromMap(new WeakHashMap());
    private final List<b> b = new ArrayList();
    private boolean c;

    public void a() {
        this.c = true;
        for (T t : h.a(this.a)) {
            if (t.f()) {
                t.e();
                this.b.add(t);
            }
        }
    }

    public void a(b bVar) {
        this.a.add(bVar);
        if (!this.c) {
            bVar.b();
        } else {
            this.b.add(bVar);
        }
    }

    public void b() {
        this.c = false;
        for (T t : h.a(this.a)) {
            if (!t.g() && !t.i() && !t.f()) {
                t.b();
            }
        }
        this.b.clear();
    }

    public void b(b bVar) {
        this.a.remove(bVar);
        this.b.remove(bVar);
    }

    public void c() {
        for (T d : h.a(this.a)) {
            d.d();
        }
        this.b.clear();
    }

    public void d() {
        for (T t : h.a(this.a)) {
            if (!t.g() && !t.i()) {
                t.e();
                if (!this.c) {
                    t.b();
                } else {
                    this.b.add(t);
                }
            }
        }
    }
}
