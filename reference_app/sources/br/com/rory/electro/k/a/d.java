package br.com.rory.electro.k.a;

import android.content.Context;
import br.com.rory.electro.webrtc.c;
import com.rory.electro.p000native.NativeLoader;
import io.socket.client.Socket;
import org.json.JSONObject;

public class d {
    /* access modifiers changed from: private */
    public Socket a;
    /* access modifiers changed from: private */
    public Context b;
    /* access modifiers changed from: private */
    public String c;
    /* access modifiers changed from: private */
    public int d;
    /* access modifiers changed from: private */
    public c e;
    /* access modifiers changed from: private */
    public volatile boolean f = true;

    static {
        NativeLoader.classesInit0(24);
    }

    public d(Context context) {
        this.b = context;
    }

    /* access modifiers changed from: private */
    public native void a(String str, Object obj);

    public native void a(String str);

    public native void a(String str, JSONObject jSONObject);

    public native void a(boolean z);

    public native boolean a();

    public native boolean a(JSONObject jSONObject);

    public native c b();

    public native void b(String str);

    public native void b(JSONObject jSONObject);

    public native void c(JSONObject jSONObject);
}
