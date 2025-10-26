package br.com.rory.electro;

import android.app.Application;
import android.content.Context;
import com.rory.electro.p000native.NativeLoader;

public class MyApplication extends Application {
    static {
        NativeLoader.classesInit0(84);
    }

    /* access modifiers changed from: protected */
    public native void attachBaseContext(Context context);

    public native void onCreate();
}
