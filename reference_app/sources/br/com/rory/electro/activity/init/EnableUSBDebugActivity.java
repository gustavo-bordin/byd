package br.com.rory.electro.activity.init;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.rory.electro.p000native.NativeLoader;

public class EnableUSBDebugActivity extends AppCompatActivity {
    /* access modifiers changed from: private */
    public TextView a;
    /* access modifiers changed from: private */
    public CheckBox b;
    /* access modifiers changed from: private */
    public Button c;

    static {
        NativeLoader.classesInit0(335);
    }

    /* access modifiers changed from: protected */
    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onResume();
}
