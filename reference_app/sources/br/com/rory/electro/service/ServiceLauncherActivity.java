package br.com.rory.electro.service;

import android.app.Activity;
import android.os.Bundle;
import com.rory.electro.p000native.NativeLoader;

public class ServiceLauncherActivity extends Activity {
    static {
        NativeLoader.classesInit0(403);
    }

    /* access modifiers changed from: protected */
    public native void onCreate(Bundle bundle);
}
