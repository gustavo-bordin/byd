package br.com.rory.electro.i;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.rory.electro.p000native.NativeLoader;

public class d {
    private static LocationManager a;
    /* access modifiers changed from: private */
    public static Location b;
    private static float c;

    static {
        NativeLoader.classesInit0(396);
    }

    private static native String a();

    public static native void a(Context context);

    public static native Location b(Context context);

    /* access modifiers changed from: private */
    public static native void b(Context context, Location location, Location location2);

    public static native float c(Context context);

    private static native float c(Context context, Location location, Location location2);

    private static native LocationManager g(Context context);

    /* access modifiers changed from: private */
    public static native void h(Context context);

    /* access modifiers changed from: private */
    public static native Location i(Context context);

    /* access modifiers changed from: private */
    public static native void j(Context context);
}
