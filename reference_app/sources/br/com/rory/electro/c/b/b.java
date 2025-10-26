package br.com.rory.electro.c.b;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class b {
    /* access modifiers changed from: private */
    public static Context a;
    /* access modifiers changed from: private */
    public static final AtomicBoolean b = new AtomicBoolean(false);
    private static final AtomicInteger c = new AtomicInteger(0);

    static {
        NativeLoader.classesInit0(60);
    }

    public b(Context context) {
        b(context.getApplicationContext());
    }

    /* access modifiers changed from: private */
    public native void a(int i);

    /* access modifiers changed from: private */
    public native void a(int i, int i2);

    public static native void a(Context context);

    public static native boolean a();

    public static native int b();

    private native void b(Context context);

    private native void e();

    /* access modifiers changed from: private */
    public native void f();

    private native void g();

    private native void h();

    private native void i();

    /* access modifiers changed from: private */
    public native void j();
}
