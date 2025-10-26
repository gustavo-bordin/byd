package br.com.rory.electro.service;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.lang.Thread;
import java.net.Socket;

public class SSBGS {
    /* access modifiers changed from: private */
    public static String a;
    private static Thread b;

    private static class a implements Runnable {
        private Socket a;
        /* access modifiers changed from: private */
        public Context b;

        static {
            NativeLoader.classesInit0(333);
        }

        public a(Socket socket, Context context) {
            this.a = socket;
            this.b = context;
        }

        public native void run();
    }

    private static class b implements Thread.UncaughtExceptionHandler {
        static {
            NativeLoader.classesInit0(332);
        }

        private b() {
        }

        public native void uncaughtException(Thread thread, Throwable th);
    }

    static {
        NativeLoader.classesInit0(329);
    }

    public static native int a();

    public static native void a(Context context);

    public static native Context b();

    private static native void b(Context context);

    public static native String c();

    private static native void c(Context context);

    private static native void d();

    public static native void main(String[] strArr);
}
