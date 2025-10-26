package com.a.a.h.b;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.a.a.h.a.c;

public abstract class e<Z> extends k<ImageView, Z> implements c.a {
    public e(ImageView imageView) {
        super(imageView);
    }

    public void a(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    public void a(Exception exc, Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    /* access modifiers changed from: protected */
    public abstract void a(Z z);

    public void a(Z z, c<? super Z> cVar) {
        if (cVar == null || !cVar.a(z, this)) {
            a(z);
        }
    }

    public Drawable b() {
        return ((ImageView) this.a).getDrawable();
    }

    public void b(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    public void c(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }
}
