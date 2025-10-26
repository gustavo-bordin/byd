package br.com.rory.electro.c.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import br.com.rory.electro.c.a.d;
import br.com.rory.electro.common.MOG2Utils;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

public class e implements d.a {
    private static volatile e a;
    private static volatile boolean ah;
    private static volatile boolean ai;
    private static final Object b = new Object();
    private static final a g = a.LIVE_CAMERA;
    private volatile boolean A;
    private ExecutorService B;
    /* access modifiers changed from: private */
    public final AtomicBoolean C;
    private long D;
    private a E;
    private int F;
    /* access modifiers changed from: private */
    public int G;
    private long H;
    private long I;
    private long J;
    private long K;
    private long L;
    private long M;
    private long N;
    private boolean O;
    private byte[] P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private MOG2Utils.a V;
    private byte[] W;
    private boolean X;
    private boolean Y;
    private float Z;
    /* access modifiers changed from: private */
    public boolean aa;
    /* access modifiers changed from: private */
    public long ab;
    private long ac;
    /* access modifiers changed from: private */
    public int ad;
    private int ae;
    /* access modifiers changed from: private */
    public long af;
    /* access modifiers changed from: private */
    public int ag;
    private HandlerThread c;
    private Handler d;
    private boolean e;
    private int f;
    /* access modifiers changed from: private */
    public Context h;
    private br.com.rory.electro.c.a.a.a.a i;
    private d j;
    private boolean k;
    /* access modifiers changed from: private */
    public volatile boolean l;
    /* access modifiers changed from: private */
    public br.com.rory.electro.c.a.a.b.a m;
    private ExecutorService n;
    /* access modifiers changed from: private */
    public boolean o;
    private String p;
    /* access modifiers changed from: private */
    public volatile boolean q;
    private ScheduledExecutorService r;
    private ScheduledFuture<?> s;
    /* access modifiers changed from: private */
    public boolean t;
    private ScheduledExecutorService u;
    private ScheduledFuture<?> v;
    private ScheduledExecutorService w;
    private ScheduledFuture<?> x;
    private volatile long y;
    /* access modifiers changed from: private */
    public volatile boolean z;

    public enum a {
        LIVE_CAMERA,
        SESSION_REPLAY
    }

    static {
        NativeLoader.classesInit0(124);
    }

    private e() {
        this(g, 1);
    }

    private e(a aVar) {
        this(aVar, 1);
    }

    private e(a aVar, int i2) {
        this.f = -1;
        this.k = false;
        this.l = false;
        this.o = false;
        this.p = null;
        this.q = false;
        this.t = false;
        this.y = 0;
        this.z = false;
        this.A = false;
        this.C = new AtomicBoolean(false);
        this.D = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = null;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = null;
        this.W = null;
        this.X = false;
        this.Y = true;
        this.Z = 0.0f;
        this.aa = false;
        this.ab = 0;
        this.ac = 0;
        this.ad = 0;
        this.ae = 0;
        this.af = 0;
        this.ag = -1;
        this.E = aVar;
        this.F = i2;
    }

    private native void A();

    /* access modifiers changed from: private */
    public native void B();

    /* access modifiers changed from: private */
    public native void C();

    /* access modifiers changed from: private */
    public native synchronized void D();

    private native boolean E();

    private native void F();

    /* access modifiers changed from: private */
    public native void G();

    private native void H();

    /* access modifiers changed from: private */
    public native void I();

    private native void J();

    private native void K();

    /* access modifiers changed from: private */
    public native void L();

    private native List<File> a(File file);

    private native void a(float f2);

    private native void a(long j2);

    private native void a(File file, List<File> list);

    private native void a(byte[] bArr, int i2, int i3);

    private native void a(byte[] bArr, int i2, int i3, long j2);

    private native boolean a(int i2, int i3);

    public static native void b(Context context);

    /* access modifiers changed from: private */
    public native void b(String str);

    private native void b(byte[] bArr, int i2, int i3);

    /* access modifiers changed from: private */
    public native void b(byte[] bArr, int i2, int i3, int i4, int i5, long j2);

    /* access modifiers changed from: private */
    public native void b(byte[] bArr, int i2, int i3, long j2);

    private native boolean b(File file);

    private native void c(String str);

    private native void c(byte[] bArr, int i2, int i3);

    private native void c(byte[] bArr, int i2, int i3, long j2);

    /* access modifiers changed from: private */
    public native void d(String str);

    public static native synchronized e e();

    static /* synthetic */ int m(e eVar) {
        int i2 = eVar.ae;
        eVar.ae = i2 + 1;
        return i2;
    }

    private static final native String n();

    private native int o();

    private native int p();

    private native long q();

    /* access modifiers changed from: private */
    public native long r();

    private native float s();

    private native float t();

    private native float u();

    /* access modifiers changed from: private */
    public native int v();

    private native boolean w();

    private native void x();

    private native void y();

    private native void z();

    public native String a();

    public native void a(Context context);

    /* access modifiers changed from: protected */
    public native void a(String str);

    public native void a(Date date);

    public native void a(byte[] bArr, int i2, int i3, int i4, int i5, long j2);

    public native int b();

    public native int c();

    public native synchronized void d();

    public native synchronized void f();

    public native synchronized void g();

    public native String h();

    public native int i();

    public native boolean j();

    /* access modifiers changed from: protected */
    public native boolean k();

    public native void l();

    public native void m();
}
