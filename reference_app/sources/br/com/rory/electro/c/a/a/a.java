package br.com.rory.electro.c.a.a;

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
import java.util.concurrent.ExecutorService;

public abstract class a {
    private long A;
    private long B = -1;
    private long C = -1;
    private long D = 0;
    private long E = -1;
    private long F = -1;
    private long G = 0;
    private MediaFormat H;
    private boolean I;
    private MediaCodec J;
    private MediaCodec K;
    private MediaFormat L;
    private volatile boolean M;
    private int N;
    private int O;
    private d P;
    private e Q;
    protected int a;
    protected int b;
    protected int c;
    protected String d;
    protected String e;
    protected Context f;
    protected br.com.rory.electro.e.a g;
    protected boolean h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private volatile boolean p = false;
    private int q = 0;
    private boolean r = false;
    private ExecutorService s;
    /* access modifiers changed from: private */
    public i t;
    private f u;
    private MediaCodec v;
    private MediaMuxer w;
    private boolean x;
    private int y;
    /* access modifiers changed from: private */
    public String z;

    static {
        NativeLoader.classesInit0(114);
    }

    private native void a(MediaFormat mediaFormat);

    private native File b(Context context);

    protected static native String b();

    /* access modifiers changed from: private */
    public native void b(String str);

    private native int c(String str);

    protected static native String c();

    private native void c(int i2);

    private native int d(String str);

    private static final native String n();

    private native void o();

    /* access modifiers changed from: private */
    public native void p();

    private native String q();

    /* access modifiers changed from: protected */
    public native int a(int i2);

    /* access modifiers changed from: protected */
    public abstract f a(f fVar);

    /* access modifiers changed from: protected */
    public native File a(Context context, int i2);

    /* access modifiers changed from: protected */
    public abstract String a();

    /* access modifiers changed from: protected */
    public native String a(Context context, int i2, int i3);

    /* access modifiers changed from: protected */
    public native String a(Context context, int i2, int i3, int i4);

    /* access modifiers changed from: protected */
    public native String a(Context context, String str);

    public native void a(Context context);

    /* access modifiers changed from: protected */
    public native void a(String str);

    /* access modifiers changed from: protected */
    public native int b(int i2);

    /* access modifiers changed from: protected */
    public native String b(Context context, int i2, int i3);

    /* access modifiers changed from: protected */
    public native int d();

    /* access modifiers changed from: protected */
    public native synchronized boolean e();

    public native synchronized void f();

    /* access modifiers changed from: protected */
    public native boolean g();

    /* access modifiers changed from: protected */
    public native File h();

    /* access modifiers changed from: protected */
    public abstract String i();

    /* access modifiers changed from: protected */
    public abstract int j();

    /* access modifiers changed from: protected */
    public abstract int k();

    /* access modifiers changed from: protected */
    public native String l();

    /* access modifiers changed from: protected */
    public native void m();
}
