package android.support.transition;

import android.animation.Animator;
import android.annotation.TargetApi;
import android.support.annotation.RequiresApi;
import android.view.View;
import android.view.ViewGroup;

@TargetApi(14)
@RequiresApi(14)
abstract class VisibilityPort extends TransitionPort {
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};

    private static class VisibilityInfo {
        ViewGroup endParent;
        int endVisibility;
        boolean fadeIn;
        ViewGroup startParent;
        int startVisibility;
        boolean visibilityChange;

        VisibilityInfo() {
        }
    }

    VisibilityPort() {
    }

    private void captureValues(TransitionValues transitionValues) {
        transitionValues.values.put(PROPNAME_VISIBILITY, Integer.valueOf(transitionValues.view.getVisibility()));
        transitionValues.values.put(PROPNAME_PARENT, transitionValues.view.getParent());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0074, code lost:
        if (r5.endVisibility == 0) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0076, code lost:
        r5.fadeIn = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0086, code lost:
        if (r5.startParent == null) goto L_0x0076;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.support.transition.VisibilityPort.VisibilityInfo getVisibilityChangeInfo(android.support.transition.TransitionValues r6, android.support.transition.TransitionValues r7) {
        /*
            r5 = this;
            android.support.transition.VisibilityPort$VisibilityInfo r5 = new android.support.transition.VisibilityPort$VisibilityInfo
            r5.<init>()
            r0 = 0
            r5.visibilityChange = r0
            r5.fadeIn = r0
            r1 = 0
            r2 = -1
            if (r6 == 0) goto L_0x002b
            java.util.Map<java.lang.String, java.lang.Object> r3 = r6.values
            java.lang.String r4 = "android:visibility:visibility"
            java.lang.Object r3 = r3.get(r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r5.startVisibility = r3
            java.util.Map<java.lang.String, java.lang.Object> r3 = r6.values
            java.lang.String r4 = "android:visibility:parent"
            java.lang.Object r3 = r3.get(r4)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r5.startParent = r3
            goto L_0x002f
        L_0x002b:
            r5.startVisibility = r2
            r5.startParent = r1
        L_0x002f:
            if (r7 == 0) goto L_0x004e
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7.values
            java.lang.String r2 = "android:visibility:visibility"
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r5.endVisibility = r1
            java.util.Map<java.lang.String, java.lang.Object> r1 = r7.values
            java.lang.String r2 = "android:visibility:parent"
            java.lang.Object r1 = r1.get(r2)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L_0x004b:
            r5.endParent = r1
            goto L_0x0051
        L_0x004e:
            r5.endVisibility = r2
            goto L_0x004b
        L_0x0051:
            r1 = 1
            if (r6 == 0) goto L_0x0089
            if (r7 == 0) goto L_0x0089
            int r2 = r5.startVisibility
            int r3 = r5.endVisibility
            if (r2 != r3) goto L_0x0063
            android.view.ViewGroup r2 = r5.startParent
            android.view.ViewGroup r3 = r5.endParent
            if (r2 != r3) goto L_0x0063
            return r5
        L_0x0063:
            int r2 = r5.startVisibility
            int r3 = r5.endVisibility
            if (r2 == r3) goto L_0x0079
            int r2 = r5.startVisibility
            if (r2 != 0) goto L_0x0072
        L_0x006d:
            r5.fadeIn = r0
        L_0x006f:
            r5.visibilityChange = r1
            goto L_0x0089
        L_0x0072:
            int r2 = r5.endVisibility
            if (r2 != 0) goto L_0x0089
        L_0x0076:
            r5.fadeIn = r1
            goto L_0x006f
        L_0x0079:
            android.view.ViewGroup r2 = r5.startParent
            android.view.ViewGroup r3 = r5.endParent
            if (r2 == r3) goto L_0x0089
            android.view.ViewGroup r2 = r5.endParent
            if (r2 != 0) goto L_0x0084
            goto L_0x006d
        L_0x0084:
            android.view.ViewGroup r2 = r5.startParent
            if (r2 != 0) goto L_0x0089
            goto L_0x0076
        L_0x0089:
            if (r6 != 0) goto L_0x0090
            r5.fadeIn = r1
        L_0x008d:
            r5.visibilityChange = r1
            return r5
        L_0x0090:
            if (r7 != 0) goto L_0x0095
            r5.fadeIn = r0
            goto L_0x008d
        L_0x0095:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.transition.VisibilityPort.getVisibilityChangeInfo(android.support.transition.TransitionValues, android.support.transition.TransitionValues):android.support.transition.VisibilityPort$VisibilityInfo");
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityChangeInfo = getVisibilityChangeInfo(transitionValues, transitionValues2);
        if (visibilityChangeInfo.visibilityChange) {
            boolean z = false;
            if (this.mTargets.size() > 0 || this.mTargetIds.size() > 0) {
                View view = transitionValues != null ? transitionValues.view : null;
                View view2 = transitionValues2 != null ? transitionValues2.view : null;
                int i = -1;
                int id = view != null ? view.getId() : -1;
                if (view2 != null) {
                    i = view2.getId();
                }
                if (isValidTarget(view, (long) id) || isValidTarget(view2, (long) i)) {
                    z = true;
                }
            }
            if (!(!z && visibilityChangeInfo.startParent == null && visibilityChangeInfo.endParent == null)) {
                if (visibilityChangeInfo.fadeIn) {
                    return onAppear(viewGroup, transitionValues, visibilityChangeInfo.startVisibility, transitionValues2, visibilityChangeInfo.endVisibility);
                }
                return onDisappear(viewGroup, transitionValues, visibilityChangeInfo.startVisibility, transitionValues2, visibilityChangeInfo.endVisibility);
            }
        }
        return null;
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public boolean isVisible(TransitionValues transitionValues) {
        if (transitionValues == null) {
            return false;
        }
        return ((Integer) transitionValues.values.get(PROPNAME_VISIBILITY)).intValue() == 0 && ((View) transitionValues.values.get(PROPNAME_PARENT)) != null;
    }

    public Animator onAppear(ViewGroup viewGroup, TransitionValues transitionValues, int i, TransitionValues transitionValues2, int i2) {
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup, TransitionValues transitionValues, int i, TransitionValues transitionValues2, int i2) {
        return null;
    }
}
