package br.com.rory.electro.activity.sentry;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.rory.electro.p000native.NativeLoader;

public class SentryMessageActivity extends AppCompatActivity {
    private BroadcastReceiver a;
    /* access modifiers changed from: private */
    public Handler b;
    private Runnable c;
    /* access modifiers changed from: private */
    public int d;
    /* access modifiers changed from: private */
    public int e;
    /* access modifiers changed from: private */
    public boolean f = false;
    /* access modifiers changed from: private */
    public TextView g;
    private ImageView h;
    /* access modifiers changed from: private */
    public FrameLayout i;

    static {
        NativeLoader.classesInit0(342);
    }

    private native String a(String str);

    private native void a(int i2);

    private native void a(TextView textView, boolean z);

    /* access modifiers changed from: private */
    public native boolean a(String str, TextView textView, int i2);

    /* access modifiers changed from: private */
    public native boolean a(String str, TextView textView, int i2, int i3);

    private static native String b();

    /* access modifiers changed from: private */
    public static native String c();

    private native void d();

    private native void e();

    private native void f();

    private native void g();

    private native void h();

    private native void i();

    /* access modifiers changed from: protected */
    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onDestroy();

    /* access modifiers changed from: protected */
    public native void onResume();

    public native void onWindowFocusChanged(boolean z);
}
