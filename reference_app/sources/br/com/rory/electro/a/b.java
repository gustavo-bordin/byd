package br.com.rory.electro.a;

import com.rory.electro.p000native.NativeLoader;

public class b implements Runnable {
    private boolean a = true;

    static {
        NativeLoader.classesInit0(180);
    }

    public native void run();
}
