package br.com.rory.electro.i;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.net.Socket;
import org.json.JSONObject;

public class l {
    /* access modifiers changed from: private */
    public Context a;
    /* access modifiers changed from: private */
    public Socket b;
    private Thread c;
    private Thread d;
    /* access modifiers changed from: private */
    public boolean e;
    /* access modifiers changed from: private */
    public long f = 0;

    static {
        NativeLoader.classesInit0(372);
    }

    public l(Context context) {
        this.a = context;
        this.e = false;
    }

    /* access modifiers changed from: private */
    public native String e();

    /* access modifiers changed from: private */
    public static native int f();

    /* access modifiers changed from: private */
    public native synchronized void g();

    /* access modifiers changed from: private */
    public native synchronized void h();

    /* access modifiers changed from: private */
    public native synchronized void i();

    /* access modifiers changed from: private */
    public native synchronized void j();

    public native synchronized void a();

    public native void a(String str, JSONObject jSONObject);

    public native synchronized void b();

    public native synchronized void c();
}
