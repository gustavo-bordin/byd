package br.com.rory.electro.c.a;

import com.rory.electro.p000native.NativeLoader;
import java.util.function.ToIntFunction;

final /* synthetic */ class f implements ToIntFunction {
    static final ToIntFunction a = new f();

    static {
        NativeLoader.classesInit0(170);
    }

    private f() {
    }

    public native int applyAsInt(Object obj);
}
