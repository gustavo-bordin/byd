package br.com.rory.electro.activity.update;

import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import br.com.rory.electro.f.c;
import com.rory.electro.p000native.NativeLoader;
import org.greenrobot.eventbus.m;

public class LicenseExpired extends AppCompatActivity {
    private TextView a;
    /* access modifiers changed from: private */
    public Button b;
    /* access modifiers changed from: private */
    public ProgressBar c;
    private Handler d;

    static {
        NativeLoader.classesInit0(282);
    }

    /* access modifiers changed from: private */
    public native void a();

    /* access modifiers changed from: private */
    public native void b();

    /* access modifiers changed from: private */
    public native void c();

    private native void d();

    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onDestroy();

    @m
    public native void onPingParsed(c cVar);
}
