package br.com.rory.electro.logs.logs;

import br.com.rory.electro.logs.a;
import com.rory.electro.p000native.NativeLoader;

public class GearboxModeChangedLog extends a {
    private boolean isDriving;

    static {
        NativeLoader.classesInit0(405);
    }

    public GearboxModeChangedLog(boolean z) {
        this.isDriving = z;
    }

    public native int getType();
}
