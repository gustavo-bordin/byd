package br.com.rory.electro.c.a.a;

import android.content.Context;
import br.com.rory.electro.c.a.d;
import com.rory.electro.p000native.NativeLoader;
import java.util.concurrent.ExecutorService;

public class c implements d.a {
    private Context a;
    private d b;
    private d c;
    private ExecutorService d;
    private int e = 1;
    private boolean f = false;
    private String g;
    private final Object h = new Object();

    static {
        NativeLoader.classesInit0(109);
    }

    public c(Context context, String str) {
        this.a = context;
        this.g = str == null ? "default" : str;
        this.b = d.a(context);
        g();
    }

    /* access modifiers changed from: private */
    public native void a(byte[] bArr, int i, int i2, int i3, long j);

    private native void g();

    public native String a();

    public native void a(int i);

    public native void a(d dVar);

    public native void a(byte[] bArr, int i, int i2, int i3, int i4, long j);

    public native int b();

    public native int c();

    public native void d();

    public native void e();

    public native void f();
}
