package br.com.rory.electro.f;

import com.rory.electro.p000native.NativeLoader;

public class c {
    private Integer a;

    static {
        NativeLoader.classesInit0(280);
    }

    public c(Integer num) {
        this.a = num;
    }

    public native Integer a();
}
