package br.com.rory.electro.b.c.a;

import android.content.Context;
import br.com.rory.electro.b.c.b;
import com.rory.electro.p000native.NativeLoader;
import java.io.PrintWriter;

public class i implements b<String> {
    private static final String a = "i";

    static {
        NativeLoader.classesInit0(138);
    }

    /* access modifiers changed from: private */
    public native String b();

    public native String a();

    public native void a(Context context, PrintWriter printWriter, String str);
}
