package br.com.rory.electro.c;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.lang.reflect.Method;

public class a {
    private static Class<?> a;
    private static Object b;
    private static Class<?> c;
    private static Method d;
    private static Method e;
    private static Method f;
    private static Method g;
    private static Method h;
    private static Method i;
    private static Method j;
    private static Method k;

    static {
        NativeLoader.classesInit0(147);
    }

    public static native int a(Context context, int i2, int i3);

    public static native Context a(Context context);

    public static native boolean a(String str);

    private static native synchronized void b(Context context);
}
