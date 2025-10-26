package br.com.rory.electro.b.b;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import java.net.Socket;

public class c implements Runnable {
    /* access modifiers changed from: private */
    public static Context a;
    /* access modifiers changed from: private */
    public static final Class<? extends b<?>>[] b = {br.com.rory.electro.b.b.a.a.class};

    class a implements Runnable {
        private Socket b;

        static {
            NativeLoader.classesInit0(69);
        }

        public a(Socket socket) {
            this.b = socket;
        }

        public native void run();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Class<? extends br.com.rory.electro.b.b.b<?>>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 207(0xcf, float:2.9E-43)
            com.rory.electro.p000native.NativeLoader.classesInit0(r0)
            r0 = 1
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Class<br.com.rory.electro.b.b.a.a> r1 = br.com.rory.electro.b.b.a.a.class
            r2 = 0
            r0[r2] = r1
            b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.rory.electro.b.b.c.<clinit>():void");
    }

    public c(Context context) {
        a = context;
    }

    public static native int a();

    public native void run();
}
