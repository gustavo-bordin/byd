package br.com.rory.electro.b.c.a;

import android.content.Context;
import br.com.rory.electro.b.c.a;
import br.com.rory.electro.b.c.b;
import com.rory.electro.p000native.NativeLoader;
import java.io.PrintWriter;

public class g implements b<String> {
    private static String a;
    private static final Object b = new Object();

    static {
        NativeLoader.classesInit0(204);
    }

    public static native String b();

    public native String a();

    public native String a(a aVar);

    public native void a(Context context, PrintWriter printWriter, String str);
}
