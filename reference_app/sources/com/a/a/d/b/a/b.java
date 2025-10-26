package com.a.a.d.b.a;

import com.a.a.d.b.a.h;
import java.util.Queue;

abstract class b<T extends h> {
    private final Queue<T> a = com.a.a.j.h.a(20);

    b() {
    }

    public void a(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }

    /* access modifiers changed from: protected */
    public abstract T b();

    /* access modifiers changed from: protected */
    public T c() {
        T t = (h) this.a.poll();
        return t == null ? b() : t;
    }
}
