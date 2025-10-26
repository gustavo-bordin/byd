package br.com.rory.electro.activity.init;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.rory.electro.p000native.NativeLoader;

public class ADBAuthActivity extends AppCompatActivity {
    static {
        NativeLoader.classesInit0(291);
    }

    private static native String a();

    public static native boolean a(Context context);

    private static native String b();

    /* access modifiers changed from: private */
    public native void c();

    /* access modifiers changed from: protected */
    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onResume();
}
