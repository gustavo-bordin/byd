package com.rory.electro.p000native;

/* renamed from: com.rory.electro.native.NativeLoader  reason: invalid package */
public class NativeLoader {
    static {
        System.loadLibrary("electropkg");
    }

    public static native void classesInit0(int i);
}
