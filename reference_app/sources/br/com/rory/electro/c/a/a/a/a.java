package br.com.rory.electro.c.a.a.a;

import android.content.Context;
import br.com.rory.electro.c.a.d;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class a implements d.a {
    private C0000a a = C0000a.IDLE;
    private Context b;
    private int c = 1;
    private AtomicInteger d = new AtomicInteger(0);
    private AtomicBoolean e = new AtomicBoolean(false);
    private ExecutorService f;
    private Timer g;
    private d.a h;
    private b i;
    private AtomicInteger j = new AtomicInteger(0);
    private File k;

    /* renamed from: br.com.rory.electro.c.a.a.a.a$a  reason: collision with other inner class name */
    public enum C0000a {
        IDLE,
        RECORDING,
        REPLAYING
    }

    public static class b {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public long g;
        public long h;
        public String i = "1.0";

        public b() {
        }

        public b(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.a = i2;
            this.b = i3;
            this.c = i4;
            this.d = i5;
            this.e = i6;
            this.f = i7;
            this.g = System.currentTimeMillis();
        }
    }

    static {
        NativeLoader.classesInit0(287);
    }

    public a(Context context) {
        this.b = context;
        this.f = Executors.newSingleThreadExecutor();
        this.c = l();
    }

    private native b a(File file);

    private native void a(File file, b bVar);

    /* access modifiers changed from: private */
    public native void a(byte[] bArr, int i2, int i3, int i4, int i5, long j2, int i6);

    private native boolean a(long j2);

    private static native String f();

    private static native String g();

    private static native String h();

    private static native String i();

    private native void j();

    /* access modifiers changed from: private */
    public native void k();

    private native int l();

    public native String a();

    public native void a(byte[] bArr, int i2, int i3, int i4, int i5, long j2);

    public native boolean a(int i2, d.a aVar);

    public native int b();

    public native int c();

    public native void d();

    public native void e();
}
