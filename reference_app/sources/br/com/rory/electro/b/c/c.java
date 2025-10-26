package br.com.rory.electro.b.c;

import android.content.Context;
import br.com.rory.electro.b.c.a.b;
import br.com.rory.electro.b.c.a.d;
import br.com.rory.electro.b.c.a.e;
import br.com.rory.electro.b.c.a.f;
import br.com.rory.electro.b.c.a.g;
import br.com.rory.electro.b.c.a.h;
import br.com.rory.electro.b.c.a.i;
import br.com.rory.electro.b.c.a.j;
import br.com.rory.electro.b.c.a.k;
import com.rory.electro.p000native.NativeLoader;
import java.net.Socket;

public class c implements Runnable {
    /* access modifiers changed from: private */
    public static Context a;
    /* access modifiers changed from: private */
    public static final Class<? extends b<?>>[] b = {f.class, g.class, b.class, br.com.rory.electro.b.c.a.a.class, h.class, e.class, d.class, br.com.rory.electro.b.c.a.c.class, i.class, k.class, j.class};

    class a implements Runnable {
        private Socket b;

        static {
            NativeLoader.classesInit0(339);
        }

        public a(Socket socket) {
            this.b = socket;
        }

        public native void run();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Class<? extends br.com.rory.electro.b.c.b<?>>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 186(0xba, float:2.6E-43)
            com.rory.electro.p000native.NativeLoader.classesInit0(r0)
            r0 = 11
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Class<br.com.rory.electro.b.c.a.f> r1 = br.com.rory.electro.b.c.a.f.class
            r2 = 0
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.g> r1 = br.com.rory.electro.b.c.a.g.class
            r2 = 1
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.b> r1 = br.com.rory.electro.b.c.a.b.class
            r2 = 2
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.a> r1 = br.com.rory.electro.b.c.a.a.class
            r2 = 3
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.h> r1 = br.com.rory.electro.b.c.a.h.class
            r2 = 4
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.e> r1 = br.com.rory.electro.b.c.a.e.class
            r2 = 5
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.d> r1 = br.com.rory.electro.b.c.a.d.class
            r2 = 6
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.c> r1 = br.com.rory.electro.b.c.a.c.class
            r2 = 7
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.i> r1 = br.com.rory.electro.b.c.a.i.class
            r2 = 8
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.k> r1 = br.com.rory.electro.b.c.a.k.class
            r2 = 9
            r0[r2] = r1
            java.lang.Class<br.com.rory.electro.b.c.a.j> r1 = br.com.rory.electro.b.c.a.j.class
            r2 = 10
            r0[r2] = r1
            b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.rory.electro.b.c.c.<clinit>():void");
    }

    public c(Context context) {
        a = context;
    }

    public static native int a();

    public native void run();
}
