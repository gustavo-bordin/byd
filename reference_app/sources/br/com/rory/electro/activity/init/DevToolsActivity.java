package br.com.rory.electro.activity.init;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.rory.electro.p000native.NativeLoader;

public class DevToolsActivity extends AppCompatActivity {
    static {
        NativeLoader.classesInit0(336);
    }

    public static native boolean a(Context context);

    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onResume();
}
