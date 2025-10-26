package br.com.rory.electro.service;

import com.rory.electro.p000native.NativeLoader;
import java.net.Socket;

public class Loader {
    /* access modifiers changed from: private */
    public static boolean a = true;

    private static class a implements Runnable {
        private Socket a;

        static {
            NativeLoader.classesInit0(321);
        }

        public a(Socket socket) {
            this.a = socket;
        }

        public native void run();
    }

    static {
        NativeLoader.classesInit0(318);
    }

    public static native int a();

    public static native void main(String[] strArr);
}
