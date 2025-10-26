package com.a.a.h;

public class f implements b, c {
    private b a;
    private b b;
    private c c;

    public f() {
        this((c) null);
    }

    public f(c cVar) {
        this.c = cVar;
    }

    private boolean j() {
        return this.c == null || this.c.a(this);
    }

    private boolean k() {
        return this.c == null || this.c.b(this);
    }

    private boolean l() {
        return this.c != null && this.c.c();
    }

    public void a() {
        this.a.a();
        this.b.a();
    }

    public void a(b bVar, b bVar2) {
        this.a = bVar;
        this.b = bVar2;
    }

    public boolean a(b bVar) {
        if (j()) {
            return bVar.equals(this.a) || !this.a.h();
        }
        return false;
    }

    public void b() {
        if (!this.b.f()) {
            this.b.b();
        }
        if (!this.a.f()) {
            this.a.b();
        }
    }

    public boolean b(b bVar) {
        return k() && bVar.equals(this.a) && !c();
    }

    public void c(b bVar) {
        if (!bVar.equals(this.b)) {
            if (this.c != null) {
                this.c.c(this);
            }
            if (!this.b.g()) {
                this.b.d();
            }
        }
    }

    public boolean c() {
        return l() || h();
    }

    public void d() {
        this.b.d();
        this.a.d();
    }

    public void e() {
        this.a.e();
        this.b.e();
    }

    public boolean f() {
        return this.a.f();
    }

    public boolean g() {
        return this.a.g() || this.b.g();
    }

    public boolean h() {
        return this.a.h() || this.b.h();
    }

    public boolean i() {
        return this.a.i();
    }
}
