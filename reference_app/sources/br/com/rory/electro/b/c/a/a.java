package br.com.rory.electro.b.c.a;

import android.content.Context;
import br.com.rory.electro.b.c.b;
import com.rory.electro.p000native.NativeLoader;
import java.io.PrintWriter;

public class a implements b<String> {
    private static final String a = "a";

    static {
        NativeLoader.classesInit0(196);
    }

    public native String a();

    public native void a(Context context, PrintWriter printWriter, String str);
}
