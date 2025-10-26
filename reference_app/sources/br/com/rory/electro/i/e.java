package br.com.rory.electro.i;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class e {
    private final ExecutorService a = Executors.newSingleThreadExecutor();
    private final ExecutorService b = Executors.newCachedThreadPool();
    private final Map<String, Consumer<String>> c = new ConcurrentHashMap();
    /* access modifiers changed from: private */
    public Process d;
    /* access modifiers changed from: private */
    public Context e;

    static {
        NativeLoader.classesInit0(393);
    }

    public e(Context context) {
        this.e = context;
        a();
    }

    static final /* synthetic */ String a(String str) {
        return "-e \"" + str.replace("\"", "\\\"") + "\"";
    }

    /* access modifiers changed from: private */
    /* renamed from: c */
    public native void b();

    private static native String d();

    private static native String e();

    public native void a();

    public native void a(String str, Consumer<String> consumer);
}
