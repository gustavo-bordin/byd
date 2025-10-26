package br.com.rory.electro.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.rory.electro.p000native.NativeLoader;

public class BootReceiver extends BroadcastReceiver {
    static {
        NativeLoader.classesInit0(152);
    }

    public native void onReceive(Context context, Intent intent);
}
