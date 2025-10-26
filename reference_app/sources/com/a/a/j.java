package com.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import com.a.a.e.c;
import com.a.a.e.g;
import com.a.a.e.h;
import com.a.a.e.l;
import com.a.a.e.m;
import java.io.InputStream;

public class j implements h {
    /* access modifiers changed from: private */
    public final Context a;
    /* access modifiers changed from: private */
    public final g b;
    private final l c;
    /* access modifiers changed from: private */
    public final m d;
    /* access modifiers changed from: private */
    public final g e;
    /* access modifiers changed from: private */
    public final c f;
    /* access modifiers changed from: private */
    public a g;

    public interface a {
        <T> void a(c<T, ?, ?, ?> cVar);
    }

    public final class b<A, T> {
        /* access modifiers changed from: private */
        public final com.a.a.d.c.l<A, T> b;
        /* access modifiers changed from: private */
        public final Class<T> c;

        public final class a {
            private final A b;
            private final Class<A> c;
            private final boolean d = true;

            a(A a2) {
                this.b = a2;
                this.c = j.b(a2);
            }

            public <Z> d<A, T, Z> a(Class<Z> cls) {
                d<A, T, Z> dVar = (d) j.this.f.a(new d(j.this.a, j.this.e, this.c, b.this.b, b.this.c, cls, j.this.d, j.this.b, j.this.f));
                if (this.d) {
                    dVar.b(this.b);
                }
                return dVar;
            }
        }

        b(com.a.a.d.c.l<A, T> lVar, Class<T> cls) {
            this.b = lVar;
            this.c = cls;
        }

        public b<A, T>.a a(A a2) {
            return new a(a2);
        }
    }

    class c {
        c() {
        }

        public <A, X extends c<A, ?, ?, ?>> X a(X x) {
            if (j.this.g != null) {
                j.this.g.a(x);
            }
            return x;
        }
    }

    private static class d implements c.a {
        private final m a;

        public d(m mVar) {
            this.a = mVar;
        }

        public void a(boolean z) {
            if (z) {
                this.a.d();
            }
        }
    }

    public j(Context context, g gVar, l lVar) {
        this(context, gVar, lVar, new m(), new com.a.a.e.d());
    }

    j(Context context, final g gVar, l lVar, m mVar, com.a.a.e.d dVar) {
        this.a = context.getApplicationContext();
        this.b = gVar;
        this.c = lVar;
        this.d = mVar;
        this.e = g.a(context);
        this.f = new c();
        com.a.a.e.c a2 = dVar.a(context, new d(mVar));
        if (com.a.a.j.h.c()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                public void run() {
                    gVar.a(j.this);
                }
            });
        } else {
            gVar.a(this);
        }
        gVar.a(a2);
    }

    private <T> b<T> a(Class<T> cls) {
        com.a.a.d.c.l<T, InputStream> a2 = g.a(cls, this.a);
        com.a.a.d.c.l<T, ParcelFileDescriptor> b2 = g.b(cls, this.a);
        if (cls != null && a2 == null && b2 == null) {
            throw new IllegalArgumentException("Unknown type " + cls + ". You must provide a Model of a type for" + " which there is a registered ModelLoader, if you are using a custom model, you must first call" + " Glide#register with a ModelLoaderFactory for your custom model class");
        }
        return (b) this.f.a(new b(cls, a2, b2, this.a, this.e, this.d, this.b, this.f));
    }

    /* access modifiers changed from: private */
    public static <T> Class<T> b(T t) {
        if (t != null) {
            return t.getClass();
        }
        return null;
    }

    public b<String> a(String str) {
        return (b) g().b(str);
    }

    public <A, T> b<A, T> a(com.a.a.d.c.l<A, T> lVar, Class<T> cls) {
        return new b<>(lVar, cls);
    }

    public void a() {
        this.e.g();
    }

    public void a(int i) {
        this.e.a(i);
    }

    public void b() {
        com.a.a.j.h.a();
        this.d.a();
    }

    public void c() {
        com.a.a.j.h.a();
        this.d.b();
    }

    public void d() {
        c();
    }

    public void e() {
        b();
    }

    public void f() {
        this.d.c();
    }

    public b<String> g() {
        return a(String.class);
    }
}
