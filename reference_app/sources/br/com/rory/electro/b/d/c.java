package br.com.rory.electro.b.d;

import android.content.Context;
import br.com.rory.electro.b.d.b.b;
import br.com.rory.electro.b.d.b.d;
import br.com.rory.electro.b.d.b.e;
import br.com.rory.electro.b.d.b.f;
import br.com.rory.electro.b.d.b.g;
import com.rory.electro.p000native.NativeLoader;
import java.net.Socket;

public class c implements Runnable {
    /* access modifiers changed from: private */
    public static final Class<? extends b>[] b = {b.class, br.com.rory.electro.b.d.b.c.class, d.class, e.class, f.class, g.class, br.com.rory.electro.b.d.b.a.class};
    /* access modifiers changed from: private */
    public Context a;

    class a implements Runnable {
        private Socket b;

        static {
            NativeLoader.classesInit0(384);
        }

        public a(Socket socket) {
            this.b = socket;
        }

        public native void run();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Class<? extends br.com.rory.electro.b.d.b>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 85
            com.rory.electro.p000native.NativeLoader.classesInit0(r0)
            r0 = 7
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Class<br.com.rory.electro.b.d.b.b> r1 = br.com.rory.electro.b.d.b.b.class
            r2 = 0
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.d.b.c> r1 = br.com.rory.electro.b.d.b.c.class
            r2 = 1
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.d.b.d> r1 = br.com.rory.electro.b.d.b.d.class
            r2 = 2
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.d.b.e> r1 = br.com.rory.electro.b.d.b.e.class
            r2 = 3
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.d.b.f> r1 = br.com.rory.electro.b.d.b.f.class
            r2 = 4
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.d.b.g> r1 = br.com.rory.electro.b.d.b.g.class
            r2 = 5
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.d.b.a> r1 = br.com.rory.electro.b.d.b.a.class
            r2 = 6
            r0[r2] = r1
            b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.rory.electro.b.d.c.<clinit>():void");
    }

    public c(Context context) {
        this.a = context;
    }

    public static native int a();

    public native void run();
}
