package br.com.rory.electro.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.b.a.b;
import com.b.a.c;
import com.b.a.d;
import com.rory.electro.p000native.NativeLoader;

public class a {
    private static a a;
    /* access modifiers changed from: private */
    public c b;
    private Handler c = new Handler(Looper.getMainLooper());
    private Context d;
    private Runnable e = new Runnable() {
        static {
            NativeLoader.classesInit0(245);
        }

        public native void run();
    };

    static {
        NativeLoader.classesInit0(292);
    }

    private a(Context context) {
        this.d = context.getApplicationContext();
    }

    public static native int a();

    public static native synchronized a a(Context context);

    private native d a(String str, String str2);

    public static native String b();

    private native b d();

    private native void e();

    private native void f();

    public native String a(String str);

    public native void c();
}
