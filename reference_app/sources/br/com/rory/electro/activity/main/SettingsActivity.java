package br.com.rory.electro.activity.main;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.rory.electro.p000native.NativeLoader;

public class SettingsActivity extends AppCompatActivity {
    static {
        NativeLoader.classesInit0(176);
    }

    /* access modifiers changed from: private */
    public native String a(boolean z);

    private native void a();

    private native void b();

    private native void c();

    private native void d();

    public native void onCreate(Bundle bundle);
}
