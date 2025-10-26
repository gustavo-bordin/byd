package br.com.rory.electro.b.c.a;

import android.content.Context;
import br.com.rory.electro.b.c.a;
import br.com.rory.electro.b.c.b;
import com.rory.electro.p000native.NativeLoader;
import java.io.PrintWriter;

public class h implements b<String> {
    static {
        NativeLoader.classesInit0(137);
    }

    /* access modifiers changed from: private */
    public native String b();

    public native String a();

    public native String a(a aVar, String str, Throwable th);

    public native void a(Context context, PrintWriter printWriter, String str);
}
