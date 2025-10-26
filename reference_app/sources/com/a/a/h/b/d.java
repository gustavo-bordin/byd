package com.a.a.h.b;

import android.widget.ImageView;
import com.a.a.d.d.b.b;
import com.a.a.h.a.c;

public class d extends e<b> {
    private int b;
    private b c;

    public d(ImageView imageView) {
        this(imageView, -1);
    }

    public d(ImageView imageView, int i) {
        super(imageView);
        this.b = i;
    }

    /* access modifiers changed from: protected */
    public void a(b bVar) {
        ((ImageView) this.a).setImageDrawable(bVar);
    }

    public void a(b bVar, c<? super b> cVar) {
        if (!bVar.a()) {
            float width = ((float) ((ImageView) this.a).getWidth()) / ((float) ((ImageView) this.a).getHeight());
            float intrinsicWidth = ((float) bVar.getIntrinsicWidth()) / ((float) bVar.getIntrinsicHeight());
            if (Math.abs(width - 1.0f) <= 0.05f && Math.abs(intrinsicWidth - 1.0f) <= 0.05f) {
                bVar = new i(bVar, ((ImageView) this.a).getWidth());
            }
        }
        super.a(bVar, cVar);
        this.c = bVar;
        bVar.a(this.b);
        bVar.start();
    }

    public void d() {
        if (this.c != null) {
            this.c.start();
        }
    }

    public void e() {
        if (this.c != null) {
            this.c.stop();
        }
    }
}
