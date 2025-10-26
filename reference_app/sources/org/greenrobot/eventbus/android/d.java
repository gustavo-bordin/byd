package org.greenrobot.eventbus.android;

import android.os.Looper;
import org.greenrobot.eventbus.c;
import org.greenrobot.eventbus.f;
import org.greenrobot.eventbus.h;
import org.greenrobot.eventbus.l;

public class d implements h {
    public l a(c cVar) {
        return new f(cVar, Looper.getMainLooper(), 10);
    }

    public boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
