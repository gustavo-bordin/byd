package br.com.rory.electro.c.a.a.b;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import br.com.rory.electro.c.a.b.d;
import br.com.rory.electro.c.a.b.e;
import br.com.rory.electro.c.a.c.f;
import br.com.rory.electro.c.a.i;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import okhttp3.internal.http.StatusLine;

public class a {
    private volatile boolean A = false;
    private volatile boolean B = false;
    private volatile c C = c.IDLE;
    private C0001a[] D;
    private int E = 0;
    private int F = 0;
    private boolean G = false;
    private long H = 0;
    private MediaMuxer I;
    private boolean J = false;
    private int K = -1;
    private String L;
    private long M;
    private long N = -1;
    private long O = -1;
    private long P = 0;
    private long Q = 0;
    private long R = 0;
    private long S = 0;
    private long T = 0;
    private long U = 0;
    private long V = 0;
    private volatile int W = 0;
    private final Context a;
    private final br.com.rory.electro.e.a b;
    private final boolean c;
    private i d;
    private f e;
    private MediaCodec f;
    private volatile boolean g = false;
    private MediaFormat h;
    private volatile boolean i = false;
    private volatile boolean j = false;
    private MediaCodec k;
    private MediaCodec l;
    private MediaFormat m;
    private d n;
    private e o;
    private long p = -1;
    private long q = -1;
    private long r = 0;
    private int s = -1;
    private int t = -1;
    private ExecutorService u;
    private volatile boolean v = false;
    private final Object w = new Object();
    private BlockingQueue<b> x;
    private ExecutorService y;
    private volatile boolean z = false;

    /* renamed from: br.com.rory.electro.c.a.a.b.a$a  reason: collision with other inner class name */
    private static class C0001a {
        ByteBuffer a;
        MediaCodec.BufferInfo b = new MediaCodec.BufferInfo();
        long c;
        boolean d;

        static {
            NativeLoader.classesInit0(40);
        }

        C0001a() {
        }

        /* access modifiers changed from: package-private */
        public native void a();

        /* access modifiers changed from: package-private */
        public native void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j);
    }

    private static class b {
        ByteBuffer a;
        MediaCodec.BufferInfo b = new MediaCodec.BufferInfo();
        long c;
        boolean d;

        static {
            NativeLoader.classesInit0(39);
        }

        b() {
        }

        /* access modifiers changed from: package-private */
        public native void a();

        /* access modifiers changed from: package-private */
        public native void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j, boolean z);
    }

    private enum c {
        IDLE,
        BUFFERING,
        RECORDING
    }

    static {
        NativeLoader.classesInit0(StatusLine.HTTP_TEMP_REDIRECT);
    }

    public a(Context context) {
        this.a = context.getApplicationContext();
        this.b = br.com.rory.electro.e.a.a(this.a);
        this.c = br.com.rory.electro.c.a.d.a();
        m();
    }

    private native int a(int i2);

    private native int a(MediaCodec.BufferInfo bufferInfo);

    private static native File a(Context context);

    private native String a(Context context, String str);

    private native void a(MediaFormat mediaFormat);

    private native void a(f fVar);

    private native void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j2);

    private native void a(C0001a[] aVarArr);

    private native int b(String str);

    private native boolean b(C0001a[] aVarArr);

    private native int c(String str);

    private native String c(C0001a[] aVarArr);

    private static native String j();

    private native int k();

    private native int l();

    private native void m();

    private native void n();

    private native C0001a[] o();

    private native void p();

    private native void q();

    private native void r();

    private native void s();

    /* access modifiers changed from: private */
    public native void t();

    /* access modifiers changed from: private */
    public native void u();

    private native float v();

    /* access modifiers changed from: protected */
    public native void a(String str);

    public native synchronized boolean a();

    public native synchronized boolean a(int i2, int i3);

    public native synchronized boolean b();

    public native boolean c();

    public native String d();

    public native String e();

    public native synchronized boolean f();

    public native String g();

    public native synchronized void h();

    public native synchronized void i();
}
