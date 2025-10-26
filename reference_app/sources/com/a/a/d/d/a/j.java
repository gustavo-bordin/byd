package com.a.a.d.d.a;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import com.a.a.d.d.b.b;

public class j extends b {
    private final Rect a;
    private int b;
    private int c;
    private boolean d;
    private boolean e;
    private a f;

    static class a extends Drawable.ConstantState {
        private static final Paint d = new Paint(6);
        final Bitmap a;
        int b;
        Paint c;

        public a(Bitmap bitmap) {
            this.c = d;
            this.a = bitmap;
        }

        a(a aVar) {
            this(aVar.a);
            this.b = aVar.b;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (d == this.c) {
                this.c = new Paint(6);
            }
        }

        /* access modifiers changed from: package-private */
        public void a(int i) {
            a();
            this.c.setAlpha(i);
        }

        /* access modifiers changed from: package-private */
        public void a(ColorFilter colorFilter) {
            a();
            this.c.setColorFilter(colorFilter);
        }

        public int getChangingConfigurations() {
            return 0;
        }

        public Drawable newDrawable() {
            return new j((Resources) null, this);
        }

        public Drawable newDrawable(Resources resources) {
            return new j(resources, this);
        }
    }

    public j(Resources resources, Bitmap bitmap) {
        this(resources, new a(bitmap));
    }

    j(Resources resources, a aVar) {
        int i;
        this.a = new Rect();
        if (aVar == null) {
            throw new NullPointerException("BitmapState must not be null");
        }
        this.f = aVar;
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
            i = i == 0 ? 160 : i;
            aVar.b = i;
        } else {
            i = aVar.b;
        }
        this.b = aVar.a.getScaledWidth(i);
        this.c = aVar.a.getScaledHeight(i);
    }

    public void a(int i) {
    }

    public boolean a() {
        return false;
    }

    public Bitmap b() {
        return this.f.a;
    }

    public void draw(Canvas canvas) {
        if (this.d) {
            Gravity.apply(119, this.b, this.c, getBounds(), this.a);
            this.d = false;
        }
        canvas.drawBitmap(this.f.a, (Rect) null, this.a, this.f.c);
    }

    public Drawable.ConstantState getConstantState() {
        return this.f;
    }

    public int getIntrinsicHeight() {
        return this.c;
    }

    public int getIntrinsicWidth() {
        return this.b;
    }

    public int getOpacity() {
        Bitmap bitmap = this.f.a;
        return (bitmap == null || bitmap.hasAlpha() || this.f.c.getAlpha() < 255) ? -3 : -1;
    }

    public boolean isRunning() {
        return false;
    }

    public Drawable mutate() {
        if (!this.e && super.mutate() == this) {
            this.f = new a(this.f);
            this.e = true;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.d = true;
    }

    public void setAlpha(int i) {
        if (this.f.c.getAlpha() != i) {
            this.f.a(i);
            invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f.a(colorFilter);
        invalidateSelf();
    }

    public void start() {
    }

    public void stop() {
    }
}
