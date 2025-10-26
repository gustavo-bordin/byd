package br.com.rory.electro.i;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;

public class p {
    private static p b;
    long a = 0;
    /* access modifiers changed from: private */
    public String c;
    /* access modifiers changed from: private */
    public int d;
    /* access modifiers changed from: private */
    public String e;
    /* access modifiers changed from: private */
    public String f;
    /* access modifiers changed from: private */
    public Context g;

    public static class a {
        public String a;
        public int b;
        public String c;
        public String d;

        public a(String str, int i, String str2, String str3) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = str3;
        }
    }

    static {
        NativeLoader.classesInit0(376);
    }

    private p(Context context) {
        this.g = context;
    }

    public static native p a(Context context);

    public static native File b();

    private native boolean l();

    private native String m();

    /* access modifiers changed from: private */
    public native void n();

    /* access modifiers changed from: private */
    public native void o();

    private static native String p();

    public native void a();

    public native void c();

    public native void d();

    public native a e();

    public native boolean f();

    public native void g();

    public native boolean h();

    public native void i();

    public native void j();

    public native void k();
}
