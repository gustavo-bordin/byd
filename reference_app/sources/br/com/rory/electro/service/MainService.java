package br.com.rory.electro.service;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.PowerManager;
import android.support.annotation.Nullable;
import br.com.rory.electro.c.a.a.e;
import br.com.rory.electro.f.b;
import br.com.rory.electro.f.d;
import br.com.rory.electro.f.f;
import br.com.rory.electro.i.l;
import com.rory.electro.p000native.NativeLoader;
import org.greenrobot.eventbus.m;

public class MainService extends Service {
    private static boolean c;
    private static boolean d;
    private static l e;
    private static String i;
    private PowerManager.WakeLock a;
    private WifiManager.WifiLock b;
    private boolean f = false;
    private Handler g;
    private Handler h;
    /* access modifiers changed from: private */
    public e j;

    static {
        NativeLoader.classesInit0(320);
    }

    public static native String a();

    public static native void a(Context context);

    public static native void a(String str);

    private native void a(boolean z, boolean z2);

    public static native void b(Context context);

    public static native boolean b();

    public static native boolean c();

    public static native String d();

    private native Notification e();

    private native void f();

    private native void g();

    private native void h();

    /* access modifiers changed from: private */
    public native void i();

    private native void j();

    /* access modifiers changed from: private */
    public native void k();

    @Nullable
    public native IBinder onBind(Intent intent);

    public native void onCreate();

    public native void onDestroy();

    @m
    public native void onHBSInit(b bVar);

    @m
    public native void onProvisionKeysCreated(d dVar);

    @m
    public native void onSSBGSInit(f fVar);

    public native int onStartCommand(Intent intent, int i2, int i3);
}
