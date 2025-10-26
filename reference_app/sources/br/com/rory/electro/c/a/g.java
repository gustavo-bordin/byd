package br.com.rory.electro.c.a;

import com.rory.electro.p000native.NativeLoader;
import java.util.function.ToIntFunction;

final /* synthetic */ class g implements ToIntFunction {
    static final ToIntFunction a = new g();

    static {
        NativeLoader.classesInit0(175);
    }

    private g() {
    }

    public native int applyAsInt(Object obj);
}
