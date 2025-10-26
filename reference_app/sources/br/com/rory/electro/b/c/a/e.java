package br.com.rory.electro.b.c.a;

import android.content.Context;
import br.com.rory.electro.b.c.b;
import com.rory.electro.p000native.NativeLoader;
import java.io.PrintWriter;

public class e implements b<String> {
    static {
        NativeLoader.classesInit0(202);
    }

    public native String a();

    public native void a(Context context, PrintWriter printWriter, String str);
}
