package br.com.rory.electro.c.a.a;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import com.rory.electro.p000native.NativeLoader;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

public class f {
    private Context a;
    private g b;
    private ExecutorService c;
    private Handler d;
    private AtomicBoolean e = new AtomicBoolean(false);
    private AtomicBoolean f = new AtomicBoolean(false);
    private String g;
    private String h;
    private MediaExtractor i;
    private MediaCodec j;
    private MediaFormat k;
    private int l = -1;
    private long m = 0;
    private int n = 0;
    private int o = 0;
    private int p = 30;
    private long q = 0;
    private int r = -1;
    private boolean s = false;
    private boolean t = false;
    private long u = 0;
    private long v = 0;

    static {
        NativeLoader.classesInit0(125);
    }

    public f(Context context, String str) {
        this.a = context;
        this.h = str == null ? "default" : str;
        this.d = new Handler(Looper.getMainLooper());
        c();
    }

    private native String a(int i2);

    private native void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j2);

    private native byte[] a(byte[] bArr, int i2, int i3);

    private native byte[] a(byte[] bArr, int i2, int i3, int i4, int i5);

    private native void c();

    private native boolean d();

    private native boolean e();

    private native boolean f();

    /* access modifiers changed from: private */
    public native void g();

    private native void h();

    public native void a();

    public native void a(g gVar);

    public native boolean a(String str);

    public native void b();
}
