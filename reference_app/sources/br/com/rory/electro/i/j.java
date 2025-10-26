package br.com.rory.electro.i;

import android.content.Context;
import br.com.rory.electro.common.a;
import com.rory.electro.p000native.NativeLoader;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class j {
    private static final ScheduledExecutorService a = Executors.newScheduledThreadPool(1);

    static {
        NativeLoader.classesInit0(365);
    }

    public static native long a(String str, int i);

    public static native void a(Context context, a<String> aVar);

    public static native void a(Context context, String str);
}
