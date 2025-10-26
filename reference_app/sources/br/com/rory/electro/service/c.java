package br.com.rory.electro.service;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.support.v4.media.TransportMediator;
import br.com.rory.electro.database.a.d;
import br.com.rory.electro.database.b;
import com.rory.electro.p000native.NativeLoader;

public class c {
    private static c a;
    /* access modifiers changed from: private */
    public final br.com.rory.electro.database.a.c b;
    /* access modifiers changed from: private */
    public final d c;
    /* access modifiers changed from: private */
    public Thread d;
    /* access modifiers changed from: private */
    public boolean e = false;
    /* access modifiers changed from: private */
    public volatile boolean f = false;
    /* access modifiers changed from: private */
    public long g = -1;
    /* access modifiers changed from: private */
    public Context h;
    /* access modifiers changed from: private */
    public final Object i = new Object();

    private class a implements Runnable {
        static {
            NativeLoader.classesInit0(TransportMediator.KEYCODE_MEDIA_RECORD);
        }

        private a() {
        }

        public native void run();
    }

    static {
        NativeLoader.classesInit0(94);
    }

    private c(Context context) {
        SQLiteDatabase a2 = b.a();
        this.b = new br.com.rory.electro.database.a.c(a2);
        this.c = new d(a2);
        this.h = context;
    }

    public static native synchronized c a(Context context);

    private native String c();

    public native boolean a();

    public native boolean b();
}
