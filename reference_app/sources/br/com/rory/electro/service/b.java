package br.com.rory.electro.service;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.io.BufferedReader;
import java.io.PrintWriter;

public class b {
    private static final Object a = new Object();
    private static boolean b;
    private static int c;
    private static Thread d;

    private interface a {
        void a(PrintWriter printWriter, BufferedReader bufferedReader);
    }

    static {
        NativeLoader.classesInit0(92);
    }

    public static native void a();

    public static native void a(Context context);

    private static native void b(Context context);

    /* access modifiers changed from: private */
    public static native void c(Context context, a aVar);

    /* access modifiers changed from: private */
    public static native void d(Context context, a aVar);
}
