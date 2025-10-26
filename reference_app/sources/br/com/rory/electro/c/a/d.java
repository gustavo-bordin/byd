package br.com.rory.electro.c.a;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class d {
    private static d b;
    private static final Object c = new Object();
    private Context a;
    private final List<a> d = new CopyOnWriteArrayList();
    private final Map<String, ExecutorService> e = new ConcurrentHashMap();
    private br.com.rory.electro.e.a f;
    /* access modifiers changed from: private */
    public i g;
    private boolean h = false;
    private int i = 5;
    /* access modifiers changed from: private */
    public int j = 0;
    /* access modifiers changed from: private */
    public int k = 0;
    private long l = 0;
    private int m = 0;
    private boolean n = false;
    /* access modifiers changed from: private */
    public volatile long o = 0;
    private ScheduledExecutorService p;
    private volatile boolean q = false;

    public interface a {
        String a();

        void a(byte[] bArr, int i, int i2, int i3, int i4, long j);

        int b();

        int c();
    }

    public static class b extends ThreadPoolExecutor {
        public b(ThreadFactory threadFactory) {
            super(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(2), threadFactory, new ThreadPoolExecutor.DiscardOldestPolicy());
        }
    }

    static {
        NativeLoader.classesInit0(172);
    }

    private d(Context context) {
        if (context != null) {
            this.a = context.getApplicationContext();
            this.f = br.com.rory.electro.e.a.a(context);
        }
    }

    public static native d a(Context context);

    /* access modifiers changed from: private */
    public native void a(byte[] bArr, int i2, int i3, int i4, int i5, long j2);

    public static native boolean a();

    public static native int[] a(int i2, int i3, int i4);

    public static native int b();

    public static native int c();

    public static native int d();

    private native void d(a aVar);

    public static native int e();

    private native void e(a aVar);

    private static native String h();

    private native void i();

    private native void j();

    private native void k();

    private native void l();

    private native void m();

    private native void n();

    /* access modifiers changed from: private */
    public native void o();

    private native synchronized void p();

    public native synchronized void a(a aVar);

    /* access modifiers changed from: protected */
    public native void a(String str);

    public native synchronized void b(a aVar);

    public native synchronized void c(a aVar);

    public native synchronized void f();

    public native synchronized void g();
}
