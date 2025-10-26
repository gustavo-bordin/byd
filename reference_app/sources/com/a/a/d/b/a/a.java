package com.a.a.d.b.a;

import android.graphics.Bitmap;
import com.a.a.j.h;

class a implements g {
    private final b a = new b();
    private final e<C0009a, Bitmap> b = new e<>();

    /* renamed from: com.a.a.d.b.a.a$a  reason: collision with other inner class name */
    static class C0009a implements h {
        private final b a;
        private int b;
        private int c;
        private Bitmap.Config d;

        public C0009a(b bVar) {
            this.a = bVar;
        }

        public void a() {
            this.a.a(this);
        }

        public void a(int i, int i2, Bitmap.Config config) {
            this.b = i;
            this.c = i2;
            this.d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0009a)) {
                return false;
            }
            C0009a aVar = (C0009a) obj;
            return this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
        }

        public int hashCode() {
            return (31 * ((this.b * 31) + this.c)) + (this.d != null ? this.d.hashCode() : 0);
        }

        public String toString() {
            return a.d(this.b, this.c, this.d);
        }
    }

    static class b extends b<C0009a> {
        b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public C0009a b() {
            return new C0009a(this);
        }

        public C0009a a(int i, int i2, Bitmap.Config config) {
            C0009a aVar = (C0009a) c();
            aVar.a(i, i2, config);
            return aVar;
        }
    }

    a() {
    }

    /* access modifiers changed from: private */
    public static String d(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    private static String d(Bitmap bitmap) {
        return d(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    public Bitmap a() {
        return this.b.a();
    }

    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.b.a(this.a.a(i, i2, config));
    }

    public void a(Bitmap bitmap) {
        this.b.a(this.a.a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    public String b(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }

    public String b(Bitmap bitmap) {
        return d(bitmap);
    }

    public int c(Bitmap bitmap) {
        return h.a(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.b;
    }
}
