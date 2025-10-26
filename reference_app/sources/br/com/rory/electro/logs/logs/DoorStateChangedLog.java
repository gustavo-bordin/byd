package br.com.rory.electro.logs.logs;

import br.com.rory.electro.logs.a;
import com.rory.electro.p000native.NativeLoader;

public class DoorStateChangedLog extends a {
    private int area;
    private int state;

    static {
        NativeLoader.classesInit0(115);
    }

    public DoorStateChangedLog(int i, int i2) {
        this.state = i2;
        this.area = i;
    }

    public native int getType();
}
