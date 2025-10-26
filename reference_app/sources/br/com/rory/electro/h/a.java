package br.com.rory.electro.h;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

public class a {
    private static a a;
    private Context b;
    private Handler c;
    private boolean d = false;

    static {
        NativeLoader.classesInit0(418);
    }

    private a(Context context) {
        this.b = context.getApplicationContext();
        this.c = new Handler(Looper.getMainLooper());
    }

    public static native synchronized a a(Context context);

    public static native void a(Context context, JSONObject jSONObject);

    /* access modifiers changed from: private */
    public native void a(String str);

    /* access modifiers changed from: private */
    public native void d();

    /* access modifiers changed from: private */
    public native void e();

    /* access modifiers changed from: private */
    public native String f();

    public native void a();

    public native void b();

    public native void c();
}
