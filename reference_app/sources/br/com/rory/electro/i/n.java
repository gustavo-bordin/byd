package br.com.rory.electro.i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.rory.electro.p000native.NativeLoader;
import java.util.List;

public class n {
    private static n a;
    /* access modifiers changed from: private */
    public Context b;
    private Handler c;
    private Handler d;
    /* access modifiers changed from: private */
    public boolean e = false;
    /* access modifiers changed from: private */
    public String f = null;
    private long g = 0;

    static {
        NativeLoader.classesInit0(369);
    }

    private n(Context context) {
        this.b = context.getApplicationContext();
        this.c = new Handler(Looper.getMainLooper());
        this.d = new Handler(Looper.getMainLooper());
    }

    public static native synchronized n a(Context context);

    public static native List<String> a();

    /* access modifiers changed from: private */
    public native boolean e();

    /* access modifiers changed from: private */
    public native void f();

    /* access modifiers changed from: private */
    public native void g();

    /* access modifiers changed from: private */
    public native void h();

    /* access modifiers changed from: private */
    public native void i();

    /* access modifiers changed from: private */
    public native void j();

    public native String b();

    public native String c();

    public native void d();
}
