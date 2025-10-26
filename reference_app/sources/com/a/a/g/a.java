package com.a.a.g;

import com.a.a.d.b;
import com.a.a.d.c.l;
import com.a.a.d.d.f.c;
import com.a.a.d.e;
import com.a.a.d.f;
import java.io.File;

public class a<A, T, Z, R> implements f<A, T, Z, R>, Cloneable {
    private final f<A, T, Z, R> a;
    private e<File, Z> b;
    private e<T, Z> c;
    private f<Z> d;
    private c<Z, R> e;
    private b<T> f;

    public a(f<A, T, Z, R> fVar) {
        this.a = fVar;
    }

    public e<File, Z> a() {
        return this.b != null ? this.b : this.a.a();
    }

    public void a(b<T> bVar) {
        this.f = bVar;
    }

    public void a(e<T, Z> eVar) {
        this.c = eVar;
    }

    public e<T, Z> b() {
        return this.c != null ? this.c : this.a.b();
    }

    public b<T> c() {
        return this.f != null ? this.f : this.a.c();
    }

    public f<Z> d() {
        return this.d != null ? this.d : this.a.d();
    }

    public l<A, T> e() {
        return this.a.e();
    }

    public c<Z, R> f() {
        return this.e != null ? this.e : this.a.f();
    }

    /* renamed from: g */
    public a<A, T, Z, R> clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }
}
