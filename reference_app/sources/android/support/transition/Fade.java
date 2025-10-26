package android.support.transition;

import android.animation.Animator;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.ViewGroup;

public class Fade extends Visibility {
    public static final int IN = 1;
    public static final int OUT = 2;

    public Fade() {
        this(-1);
    }

    public Fade(int i) {
        super(true);
        TransitionImpl fadeIcs;
        TransitionImpl fadeIcs2;
        if (Build.VERSION.SDK_INT >= 19) {
            if (i > 0) {
                fadeIcs2 = new FadeKitKat(this, i);
            } else {
                fadeIcs = new FadeKitKat(this);
                this.mImpl = fadeIcs;
                return;
            }
        } else if (i > 0) {
            fadeIcs2 = new FadeIcs(this, i);
        } else {
            fadeIcs = new FadeIcs(this);
            this.mImpl = fadeIcs;
            return;
        }
        this.mImpl = fadeIcs2;
    }

    public void captureEndValues(@NonNull TransitionValues transitionValues) {
        this.mImpl.captureEndValues(transitionValues);
    }

    public void captureStartValues(@NonNull TransitionValues transitionValues) {
        this.mImpl.captureStartValues(transitionValues);
    }

    @Nullable
    public Animator createAnimator(@NonNull ViewGroup viewGroup, @NonNull TransitionValues transitionValues, @NonNull TransitionValues transitionValues2) {
        return this.mImpl.createAnimator(viewGroup, transitionValues, transitionValues2);
    }
}
