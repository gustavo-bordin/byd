package br.com.rory.electro.activity.update;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.rory.electro.p000native.NativeLoader;

public class UpdateRequired extends AppCompatActivity {
    static {
        NativeLoader.classesInit0(392);
    }

    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onResume();
}
