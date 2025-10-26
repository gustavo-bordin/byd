package br.com.rory.electro.logs.logs;

import br.com.rory.electro.logs.a;
import com.rory.electro.p000native.NativeLoader;

public class MCURebootLog extends a {
    static {
        NativeLoader.classesInit0(90);
    }

    public native int getType();
}
