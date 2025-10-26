package br.com.rory.electro.b.c.a;

import android.content.Context;
import android.support.v7.widget.helper.ItemTouchHelper;
import br.com.rory.electro.b.c.a;
import br.com.rory.electro.b.c.b;
import com.rory.electro.p000native.NativeLoader;
import java.io.PrintWriter;

public class d implements b<String> {
    static {
        NativeLoader.classesInit0(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
    }

    public native String a();

    public native String a(a aVar);

    public native void a(Context context, PrintWriter printWriter, String str);
}
