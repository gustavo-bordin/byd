package br.com.rory.electro.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.rory.electro.p000native.NativeLoader;

public class LoadSeatMemoryReceiver extends BroadcastReceiver {
    static {
        NativeLoader.classesInit0(86);
    }

    public static native String a();

    public native void onReceive(Context context, Intent intent);
}
