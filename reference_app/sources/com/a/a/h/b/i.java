package com.a.a.h.b;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.a.a.d.d.b.b;

public class i extends b {
    private b a;
    private a b;
    private boolean c;

    static class a extends Drawable.ConstantState {
        /* access modifiers changed from: private */
        public final Drawable.ConstantState a;
        /* access modifiers changed from: private */
        public final int b;

        a(Drawable.ConstantState constantState, int i) {
            this.a = constantState;
            this.b = i;
        }

        a(a aVar) {
            this(aVar.a, aVar.b);
        }

        public int getChangingConfigurations() {
            return 0;
        }

        public Drawable newDrawable() {
            return newDrawable((Resources) null);
        }

        public Drawable newDrawable(Resources resources) {
            return new i(this, (b) null, resources);
        }
    }

    public i(b bVar, int i) {
        this(new a(bVar.getConstantState(), i), bVar, (Resources) null);
    }

    i(a aVar, b bVar, Resources resources) {
        this.b = aVar;
        if (bVar == null) {
            this.a = (b) (resources != null ? aVar.a.newDrawable(resources) : aVar.a.newDrawable());
        } else {
            this.a = bVar;
        }
    }

    public void a(int i) {
        this.a.a(i);
    }

    public boolean a() {
        return this.a.a();
    }

    public void clearColorFilter() {
        this.a.clearColorFilter();
    }

    public void draw(Canvas canvas) {
        this.a.draw(canvas);
    }

    @TargetApi(19)
    public int getAlpha() {
        return this.a.getAlpha();
    }

    @TargetApi(11)
    public Drawable.Callback getCallback() {
        return this.a.getCallback();
    }

    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    public Drawable.ConstantState getConstantState() {
        return this.b;
    }

    public Drawable getCurrent() {
        return this.a.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.b.b;
    }

    public int getIntrinsicWidth() {
        return this.b.b;
    }

    public int getMinimumHeight() {
        return this.a.getMinimumHeight();
    }

    public int getMinimumWidth() {
        return this.a.getMinimumWidth();
    }

    public int getOpacity() {
        return this.a.getOpacity();
    }

    public boolean getPadding(Rect rect) {
        return this.a.getPadding(rect);
    }

    public void invalidateSelf() {
        super.invalidateSelf();
        this.a.invalidateSelf();
    }

    public boolean isRunning() {
        return this.a.isRunning();
    }

    public Drawable mutate() {
        if (!this.c && super.mutate() == this) {
            this.a = (b) this.a.mutate();
            this.b = new a(this.b);
            this.c = true;
        }
        return this;
    }

    public void scheduleSelf(Runnable runnable, long j) {
        super.scheduleSelf(runnable, j);
        this.a.scheduleSelf(runnable, j);
    }

    public void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.a.setBounds(i, i2, i3, i4);
    }

    public void setBounds(Rect rect) {
        super.setBounds(rect);
        this.a.setBounds(rect);
    }

    public void setChangingConfigurations(int i) {
        this.a.setChangingConfigurations(i);
    }

    public void setColorFilter(int i, PorterDuff.Mode mode) {
        this.a.setColorFilter(i, mode);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    public void setDither(boolean z) {
        this.a.setDither(z);
    }

    public void setFilterBitmap(boolean z) {
        this.a.setFilterBitmap(z);
    }

    public boolean setVisible(boolean z, boolean z2) {
        return this.a.setVisible(z, z2);
    }

    public void start() {
        this.a.start();
    }

    public void stop() {
        this.a.stop();
    }

    public void unscheduleSelf(Runnable runnable) {
        super.unscheduleSelf(runnable);
        this.a.unscheduleSelf(runnable);
    }
}
