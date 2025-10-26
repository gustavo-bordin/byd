package br.com.rory.electro.a;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;

public class a {
    public static boolean a;
    private Socket b;
    private CountDownLatch c;

    static {
        NativeLoader.classesInit0(181);
    }

    public static native String a(Context context, String str, String str2);

    public static native String a(Context context, String str, String str2, String str3);

    public static native void a(Context context, boolean z);

    public static native boolean a();

    private static native String b();

    public static native boolean b(int i);

    private static native int c();

    public native void a(Context context);

    public native boolean a(int i);
}
