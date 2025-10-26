package br.com.rory.electro.service;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;

public class h {

    private static class a implements Runnable {
        private Context a;

        static {
            NativeLoader.classesInit0(183);
        }

        public a(Context context) {
            this.a = context;
        }

        public native void run();
    }

    private static class b implements Runnable {
        static {
            NativeLoader.classesInit0(184);
        }

        private b() {
        }

        public native void run();
    }

    static {
        NativeLoader.classesInit0(96);
    }

    public static native Context a();

    /* access modifiers changed from: private */
    public static native String c();

    public static native void main(String[] strArr);
}
