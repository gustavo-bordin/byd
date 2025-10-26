package br.com.rory.electro;

import android.app.Activity;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import br.com.rory.electro.d.a.a.a;
import br.com.rory.electro.d.a.a.b;
import br.com.rory.electro.f.e;
import com.rory.electro.p000native.NativeLoader;
import java.util.List;
import org.greenrobot.eventbus.m;

public class MainActivity extends a {
    a a;
    List<b> b;
    TextView c;
    ProgressBar d;
    RecyclerView e;
    LinearLayout f;
    LinearLayout g;
    TextView h;

    static {
        NativeLoader.classesInit0(378);
    }

    private native void a();

    public static native void a(Activity activity);

    /* access modifiers changed from: private */
    public native void a(boolean z);

    private native void b();

    private native void c();

    private native void d();

    /* access modifiers changed from: private */
    public native void e();

    private native void f();

    private native void g();

    @m
    public native void onCheckIfInitializing(br.com.rory.electro.f.a aVar);

    /* access modifiers changed from: protected */
    public native void onCreate(Bundle bundle);

    /* access modifiers changed from: protected */
    public native void onDestroy();

    @m
    public native void onRefreshUserListEvent(e eVar);

    /* access modifiers changed from: protected */
    public native void onResume();
}
