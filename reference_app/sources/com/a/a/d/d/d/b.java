package com.a.a.d.d.d;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Gravity;
import com.a.a.b.a;
import com.a.a.b.c;
import com.a.a.d.d.d.f;
import com.a.a.d.g;

public class b extends com.a.a.d.d.b.b implements f.b {
    private final Paint a;
    private final Rect b;
    private final a c;
    private final com.a.a.b.a d;
    private final f e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private int j;
    private int k;
    private boolean l;

    static class a extends Drawable.ConstantState {
        c a;
        byte[] b;
        Context c;
        g<Bitmap> d;
        int e;
        int f;
        a.C0007a g;
        com.a.a.d.b.a.c h;
        Bitmap i;

        public a(c cVar, byte[] bArr, Context context, g<Bitmap> gVar, int i2, int i3, a.C0007a aVar, com.a.a.d.b.a.c cVar2, Bitmap bitmap) {
            if (bitmap == null) {
                throw new NullPointerException("The first frame of the GIF must not be null");
            }
            this.a = cVar;
            this.b = bArr;
            this.h = cVar2;
            this.i = bitmap;
            this.c = context.getApplicationContext();
            this.d = gVar;
            this.e = i2;
            this.f = i3;
            this.g = aVar;
        }

        public int getChangingConfigurations() {
            return 0;
        }

        public Drawable newDrawable() {
            return new b(this);
        }

        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public b(Context context, a.C0007a aVar, com.a.a.d.b.a.c cVar, g<Bitmap> gVar, int i2, int i3, c cVar2, byte[] bArr, Bitmap bitmap) {
        this(new a(cVar2, bArr, context, gVar, i2, i3, aVar, cVar, bitmap));
    }

    b(a aVar) {
        this.b = new Rect();
        this.i = true;
        this.k = -1;
        if (aVar == null) {
            throw new NullPointerException("GifState must not be null");
        }
        this.c = aVar;
        this.d = new com.a.a.b.a(aVar.g);
        this.a = new Paint();
        this.d.a(aVar.a, aVar.b);
        this.e = new f(aVar.c, this, this.d, aVar.e, aVar.f);
        this.e.a(aVar.d);
    }

    public b(b bVar, Bitmap bitmap, g<Bitmap> gVar) {
        this(new a(bVar.c.a, bVar.c.b, bVar.c.c, gVar, bVar.c.e, bVar.c.f, bVar.c.g, bVar.c.h, bitmap));
    }

    private void g() {
        this.j = 0;
    }

    private void h() {
        this.e.c();
        invalidateSelf();
    }

    private void i() {
        if (this.d.c() != 1) {
            if (!this.f) {
                this.f = true;
                this.e.a();
            } else {
                return;
            }
        }
        invalidateSelf();
    }

    private void j() {
        this.f = false;
        this.e.b();
    }

    public void a(int i2) {
        if (i2 > 0 || i2 == -1 || i2 == 0) {
            if (i2 == 0 && (i2 = this.d.e()) == 0) {
                i2 = -1;
            }
            this.k = i2;
            return;
        }
        throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
    }

    public boolean a() {
        return true;
    }

    public Bitmap b() {
        return this.c.i;
    }

    @TargetApi(11)
    public void b(int i2) {
        if (Build.VERSION.SDK_INT < 11 || getCallback() != null) {
            invalidateSelf();
            if (i2 == this.d.c() - 1) {
                this.j++;
            }
            if (this.k != -1 && this.j >= this.k) {
                stop();
                return;
            }
            return;
        }
        stop();
        h();
    }

    public g<Bitmap> c() {
        return this.c.d;
    }

    public byte[] d() {
        return this.c.b;
    }

    public void draw(Canvas canvas) {
        if (!this.h) {
            if (this.l) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), this.b);
                this.l = false;
            }
            Bitmap d2 = this.e.d();
            if (d2 == null) {
                d2 = this.c.i;
            }
            canvas.drawBitmap(d2, (Rect) null, this.b, this.a);
        }
    }

    public int e() {
        return this.d.c();
    }

    public void f() {
        this.h = true;
        this.c.h.a(this.c.i);
        this.e.c();
        this.e.b();
    }

    public Drawable.ConstantState getConstantState() {
        return this.c;
    }

    public int getIntrinsicHeight() {
        return this.c.i.getHeight();
    }

    public int getIntrinsicWidth() {
        return this.c.i.getWidth();
    }

    public int getOpacity() {
        return -2;
    }

    public boolean isRunning() {
        return this.f;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.l = true;
    }

    public void setAlpha(int i2) {
        this.a.setAlpha(i2);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    public boolean setVisible(boolean z, boolean z2) {
        this.i = z;
        if (!z) {
            j();
        } else if (this.g) {
            i();
        }
        return super.setVisible(z, z2);
    }

    public void start() {
        this.g = true;
        g();
        if (this.i) {
            i();
        }
    }

    public void stop() {
        this.g = false;
        j();
        if (Build.VERSION.SDK_INT < 11) {
            h();
        }
    }
}
