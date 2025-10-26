package br.com.rory.electro;

import android.support.v7.app.AppCompatActivity;
import com.rory.electro.p000native.NativeLoader;

public class a extends AppCompatActivity {
    static {
        NativeLoader.classesInit0(362);
    }

    /* access modifiers changed from: protected */
    public native void onResume();
}
