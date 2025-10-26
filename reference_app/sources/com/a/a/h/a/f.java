package com.a.a.h.a;

import android.view.View;
import android.view.animation.Animation;
import com.a.a.h.a.c;

public class f<R> implements c<R> {
    private final a a;

    interface a {
        Animation a();
    }

    f(a aVar) {
        this.a = aVar;
    }

    public boolean a(R r, c.a aVar) {
        View a2 = aVar.a();
        if (a2 == null) {
            return false;
        }
        a2.clearAnimation();
        a2.startAnimation(this.a.a());
        return false;
    }
}
