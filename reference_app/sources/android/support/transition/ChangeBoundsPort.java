package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.support.annotation.RequiresApi;
import android.support.transition.TransitionPort;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

@TargetApi(14)
@RequiresApi(14)
class ChangeBoundsPort extends TransitionPort {
    private static final String LOG_TAG = "ChangeBounds";
    private static final String PROPNAME_BOUNDS = "android:changeBounds:bounds";
    private static final String PROPNAME_PARENT = "android:changeBounds:parent";
    private static final String PROPNAME_WINDOW_X = "android:changeBounds:windowX";
    private static final String PROPNAME_WINDOW_Y = "android:changeBounds:windowY";
    private static RectEvaluator sRectEvaluator = new RectEvaluator();
    private static final String[] sTransitionProperties = {PROPNAME_BOUNDS, PROPNAME_PARENT, PROPNAME_WINDOW_X, PROPNAME_WINDOW_Y};
    boolean mReparent = false;
    boolean mResizeClip = false;
    int[] tempLocation = new int[2];

    ChangeBoundsPort() {
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        transitionValues.values.put(PROPNAME_BOUNDS, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        transitionValues.values.put(PROPNAME_PARENT, transitionValues.view.getParent());
        transitionValues.view.getLocationInWindow(this.tempLocation);
        transitionValues.values.put(PROPNAME_WINDOW_X, Integer.valueOf(this.tempLocation[0]));
        transitionValues.values.put(PROPNAME_WINDOW_Y, Integer.valueOf(this.tempLocation[1]));
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        char c;
        char c2;
        int i;
        char c3;
        char c4;
        char c5;
        int i2;
        int i3;
        final ViewGroup viewGroup2 = viewGroup;
        TransitionValues transitionValues3 = transitionValues;
        TransitionValues transitionValues4 = transitionValues2;
        if (transitionValues3 == null || transitionValues4 == null) {
            return null;
        }
        Map<String, Object> map = transitionValues3.values;
        Map<String, Object> map2 = transitionValues4.values;
        ViewGroup viewGroup3 = (ViewGroup) map.get(PROPNAME_PARENT);
        ViewGroup viewGroup4 = (ViewGroup) map2.get(PROPNAME_PARENT);
        if (viewGroup3 == null || viewGroup4 == null) {
            return null;
        }
        final View view = transitionValues4.view;
        int i4 = 0;
        boolean z = viewGroup3 == viewGroup4 || viewGroup3.getId() == viewGroup4.getId();
        if (!this.mReparent || z) {
            Rect rect = (Rect) transitionValues3.values.get(PROPNAME_BOUNDS);
            Rect rect2 = (Rect) transitionValues4.values.get(PROPNAME_BOUNDS);
            int i5 = rect.left;
            int i6 = rect2.left;
            int i7 = rect.top;
            int i8 = rect2.top;
            int i9 = rect.right;
            int i10 = rect2.right;
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            int i13 = i9 - i5;
            int i14 = i11 - i7;
            int i15 = i10 - i6;
            int i16 = i12 - i8;
            if (!(i13 == 0 || i14 == 0 || i15 == 0 || i16 == 0)) {
                int i17 = i5 != i6 ? 1 : 0;
                if (i7 != i8) {
                    i17++;
                }
                if (i9 != i10) {
                    i17++;
                }
                if (i11 != i12) {
                    i17++;
                }
                i4 = i17;
            }
            if (i4 <= 0) {
                return null;
            }
            if (!this.mResizeClip) {
                PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[i4];
                if (i5 != i6) {
                    view.setLeft(i5);
                }
                if (i7 != i8) {
                    view.setTop(i7);
                }
                if (i9 != i10) {
                    view.setRight(i9);
                }
                if (i11 != i12) {
                    view.setBottom(i11);
                }
                if (i5 != i6) {
                    i2 = 2;
                    c4 = 0;
                    c5 = 1;
                    propertyValuesHolderArr[0] = PropertyValuesHolder.ofInt("left", new int[]{i5, i6});
                    i3 = 1;
                } else {
                    i2 = 2;
                    c5 = 1;
                    c4 = 0;
                    i3 = 0;
                }
                if (i7 != i8) {
                    int[] iArr = new int[i2];
                    iArr[c4] = i7;
                    iArr[c5] = i8;
                    propertyValuesHolderArr[i3] = PropertyValuesHolder.ofInt("top", iArr);
                    i3++;
                }
                if (i9 != i10) {
                    int[] iArr2 = new int[i2];
                    iArr2[c4] = i9;
                    iArr2[c5] = i10;
                    propertyValuesHolderArr[i3] = PropertyValuesHolder.ofInt("right", iArr2);
                    i3++;
                }
                if (i11 != i12) {
                    int[] iArr3 = new int[i2];
                    iArr3[c4] = i11;
                    iArr3[c5] = i12;
                    propertyValuesHolderArr[i3] = PropertyValuesHolder.ofInt("bottom", iArr3);
                }
                ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderArr);
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup5 = (ViewGroup) view.getParent();
                    addListener(new TransitionPort.TransitionListenerAdapter() {
                        boolean mCanceled = false;

                        public void onTransitionCancel(TransitionPort transitionPort) {
                            this.mCanceled = true;
                        }

                        public void onTransitionEnd(TransitionPort transitionPort) {
                            boolean z = this.mCanceled;
                        }

                        public void onTransitionPause(TransitionPort transitionPort) {
                        }

                        public void onTransitionResume(TransitionPort transitionPort) {
                        }
                    });
                }
                return ofPropertyValuesHolder;
            }
            if (i13 != i15) {
                view.setRight(Math.max(i13, i15) + i6);
            }
            if (i14 != i16) {
                view.setBottom(Math.max(i14, i16) + i8);
            }
            if (i5 != i6) {
                view.setTranslationX((float) (i5 - i6));
            }
            if (i7 != i8) {
                view.setTranslationY((float) (i7 - i8));
            }
            float f = (float) (i6 - i5);
            float f2 = (float) (i8 - i7);
            int i18 = i15 - i13;
            int i19 = i16 - i14;
            int i20 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            int i21 = i20 != 0 ? 1 : 0;
            int i22 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i22 != 0) {
                i21++;
            }
            if (!(i18 == 0 && i19 == 0)) {
                i21++;
            }
            PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[i21];
            if (i20 != 0) {
                i = 2;
                c = 0;
                c2 = 1;
                propertyValuesHolderArr2[0] = PropertyValuesHolder.ofFloat("translationX", new float[]{view.getTranslationX(), 0.0f});
                c3 = 1;
            } else {
                i = 2;
                c2 = 1;
                c = 0;
                c3 = 0;
            }
            if (i22 != 0) {
                float[] fArr = new float[i];
                fArr[c] = view.getTranslationY();
                fArr[c2] = 0.0f;
                propertyValuesHolderArr2[c3] = PropertyValuesHolder.ofFloat("translationY", fArr);
            }
            if (!(i18 == 0 && i19 == 0)) {
                new Rect(0, 0, i13, i14);
                new Rect(0, 0, i15, i16);
            }
            ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderArr2);
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup6 = (ViewGroup) view.getParent();
                addListener(new TransitionPort.TransitionListenerAdapter() {
                    boolean mCanceled = false;

                    public void onTransitionCancel(TransitionPort transitionPort) {
                        this.mCanceled = true;
                    }

                    public void onTransitionEnd(TransitionPort transitionPort) {
                        boolean z = this.mCanceled;
                    }

                    public void onTransitionPause(TransitionPort transitionPort) {
                    }

                    public void onTransitionResume(TransitionPort transitionPort) {
                    }
                });
            }
            ofPropertyValuesHolder2.addListener(new AnimatorListenerAdapter() {
                public void onAnimationEnd(Animator animator) {
                }
            });
            return ofPropertyValuesHolder2;
        }
        int intValue = ((Integer) transitionValues3.values.get(PROPNAME_WINDOW_X)).intValue();
        int intValue2 = ((Integer) transitionValues3.values.get(PROPNAME_WINDOW_Y)).intValue();
        int intValue3 = ((Integer) transitionValues4.values.get(PROPNAME_WINDOW_X)).intValue();
        int intValue4 = ((Integer) transitionValues4.values.get(PROPNAME_WINDOW_Y)).intValue();
        if (intValue == intValue3 && intValue2 == intValue4) {
            return null;
        }
        viewGroup2.getLocationInWindow(this.tempLocation);
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(createBitmap));
        final BitmapDrawable bitmapDrawable = new BitmapDrawable(createBitmap);
        view.setVisibility(4);
        ViewOverlay.createFrom(viewGroup).add(bitmapDrawable);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(bitmapDrawable, "bounds", sRectEvaluator, new Object[]{new Rect(intValue - this.tempLocation[0], intValue2 - this.tempLocation[1], (intValue - this.tempLocation[0]) + view.getWidth(), (intValue2 - this.tempLocation[1]) + view.getHeight()), new Rect(intValue3 - this.tempLocation[0], intValue4 - this.tempLocation[1], (intValue3 - this.tempLocation[0]) + view.getWidth(), (intValue4 - this.tempLocation[1]) + view.getHeight())});
        ofObject.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                ViewOverlay.createFrom(viewGroup2).remove(bitmapDrawable);
                view.setVisibility(0);
            }
        });
        return ofObject;
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public void setReparent(boolean z) {
        this.mReparent = z;
    }

    public void setResizeClip(boolean z) {
        this.mResizeClip = z;
    }
}
