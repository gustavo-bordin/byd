package br.com.rory.electro.activity.init;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.rory.electro.p000native.NativeLoader;

public class EnableAutoStartActivity extends AppCompatActivity {
    static {
        NativeLoader.classesInit0(83);
    }

    /* access modifiers changed from: protected */
    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onResume();
}
