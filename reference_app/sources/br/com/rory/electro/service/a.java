package br.com.rory.electro.service;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;

public class a implements Runnable {
    Context a;

    static {
        NativeLoader.classesInit0(91);
    }

    public a(Context context) {
        this.a = context;
    }

    public static native void a(Context context);

    public native void run();
}
