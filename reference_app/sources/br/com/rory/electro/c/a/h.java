package br.com.rory.electro.c.a;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.util.Timer;
import java.util.TimerTask;

public class h {
    private static h a;
    private Context b;
    private Timer c;
    private TimerTask d;

    static {
        NativeLoader.classesInit0(177);
    }

    public static native synchronized h a();

    private native void a(String str);

    private static native String d();

    private static native String e();

    /* access modifiers changed from: private */
    public native boolean f();

    /* access modifiers changed from: private */
    public native boolean g();

    public native void a(Context context);

    public native synchronized void b();

    public native synchronized void c();
}
