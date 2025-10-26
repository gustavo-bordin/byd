package android.support.constraint.solver.widgets;

import android.support.constraint.solver.LinearSystem;
import android.support.constraint.solver.widgets.ConstraintWidget;

public class Optimizer {
    static final int FLAG_CHAIN_DANGLING = 1;
    static final int FLAG_RECOMPUTE_BOUNDS = 2;
    static final int FLAG_USE_OPTIMIZE = 0;
    public static final int OPTIMIZATION_BARRIER = 2;
    public static final int OPTIMIZATION_CHAIN = 4;
    public static final int OPTIMIZATION_DIMENSIONS = 8;
    public static final int OPTIMIZATION_DIRECT = 1;
    public static final int OPTIMIZATION_NONE = 0;
    public static final int OPTIMIZATION_RATIO = 16;
    public static final int OPTIMIZATION_STANDARD = 3;
    static boolean[] flags = new boolean[3];

    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0288, code lost:
        if (r13 != false) goto L_0x028a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0292, code lost:
        r3.dependsOn(r1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0295, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x02a2, code lost:
        if (r13 != false) goto L_0x028a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004c, code lost:
        if (r13 != false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0072, code lost:
        if (r13 != false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x010d, code lost:
        if (r13 != false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011d, code lost:
        if (r13 != false) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x012d, code lost:
        if (r13 != false) goto L_0x0091;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void analyze(int r13, android.support.constraint.solver.widgets.ConstraintWidget r14) {
        /*
            r14.updateResolutionNodes()
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mLeft
            android.support.constraint.solver.widgets.ResolutionAnchor r0 = r0.getResolutionNode()
            android.support.constraint.solver.widgets.ConstraintAnchor r1 = r14.mTop
            android.support.constraint.solver.widgets.ResolutionAnchor r1 = r1.getResolutionNode()
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mRight
            android.support.constraint.solver.widgets.ResolutionAnchor r2 = r2.getResolutionNode()
            android.support.constraint.solver.widgets.ConstraintAnchor r3 = r14.mBottom
            android.support.constraint.solver.widgets.ResolutionAnchor r3 = r3.getResolutionNode()
            r4 = 8
            r13 = r13 & r4
            r5 = 0
            r6 = 1
            if (r13 != r4) goto L_0x0024
            r13 = r6
            goto L_0x0025
        L_0x0024:
            r13 = r5
        L_0x0025:
            int r4 = r0.type
            r7 = 3
            r8 = 4
            r9 = 0
            r10 = -1
            r11 = 2
            if (r4 == r8) goto L_0x0172
            int r4 = r2.type
            if (r4 == r8) goto L_0x0172
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r14.mListDimensionBehaviors
            r4 = r4[r5]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r12 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r4 != r12) goto L_0x00e9
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 != 0) goto L_0x0060
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 != 0) goto L_0x0060
            r0.setType(r6)
            r2.setType(r6)
            if (r13 == 0) goto L_0x0057
        L_0x004e:
            android.support.constraint.solver.widgets.ResolutionDimension r4 = r14.getResolutionWidth()
            r2.dependsOn((android.support.constraint.solver.widgets.ResolutionAnchor) r0, (int) r6, (android.support.constraint.solver.widgets.ResolutionDimension) r4)
            goto L_0x0172
        L_0x0057:
            int r4 = r14.getWidth()
        L_0x005b:
            r2.dependsOn(r0, r4)
            goto L_0x0172
        L_0x0060:
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 == 0) goto L_0x0075
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 != 0) goto L_0x0075
            r0.setType(r6)
            r2.setType(r6)
            if (r13 == 0) goto L_0x0057
            goto L_0x004e
        L_0x0075:
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 != 0) goto L_0x00a4
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 == 0) goto L_0x00a4
            r0.setType(r6)
            r2.setType(r6)
            int r4 = r14.getWidth()
            int r4 = -r4
            r0.dependsOn(r2, r4)
            if (r13 == 0) goto L_0x009a
        L_0x0091:
            android.support.constraint.solver.widgets.ResolutionDimension r4 = r14.getResolutionWidth()
            r0.dependsOn((android.support.constraint.solver.widgets.ResolutionAnchor) r2, (int) r10, (android.support.constraint.solver.widgets.ResolutionDimension) r4)
            goto L_0x0172
        L_0x009a:
            int r4 = r14.getWidth()
        L_0x009e:
            int r4 = -r4
            r0.dependsOn(r2, r4)
            goto L_0x0172
        L_0x00a4:
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 == 0) goto L_0x0172
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 == 0) goto L_0x0172
            r0.setType(r11)
            r2.setType(r11)
            if (r13 == 0) goto L_0x00d6
            android.support.constraint.solver.widgets.ResolutionDimension r4 = r14.getResolutionWidth()
            r4.addDependent(r0)
            android.support.constraint.solver.widgets.ResolutionDimension r4 = r14.getResolutionWidth()
            r4.addDependent(r2)
            android.support.constraint.solver.widgets.ResolutionDimension r4 = r14.getResolutionWidth()
            r0.setOpposite(r2, r10, r4)
            android.support.constraint.solver.widgets.ResolutionDimension r4 = r14.getResolutionWidth()
            r2.setOpposite(r0, r6, r4)
            goto L_0x0172
        L_0x00d6:
            int r4 = r14.getWidth()
            int r4 = -r4
            float r4 = (float) r4
            r0.setOpposite(r2, r4)
            int r4 = r14.getWidth()
            float r4 = (float) r4
            r2.setOpposite(r0, r4)
            goto L_0x0172
        L_0x00e9:
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r4 = r14.mListDimensionBehaviors
            r4 = r4[r5]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r12 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r4 != r12) goto L_0x0172
            boolean r4 = optimizableMatchConstraint(r14, r5)
            if (r4 == 0) goto L_0x0172
            int r4 = r14.getWidth()
            r0.setType(r6)
            r2.setType(r6)
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 != 0) goto L_0x0111
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 != 0) goto L_0x0111
            if (r13 == 0) goto L_0x005b
            goto L_0x004e
        L_0x0111:
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 == 0) goto L_0x0121
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 != 0) goto L_0x0121
            if (r13 == 0) goto L_0x005b
            goto L_0x004e
        L_0x0121:
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 != 0) goto L_0x0131
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 == 0) goto L_0x0131
            if (r13 == 0) goto L_0x009e
            goto L_0x0091
        L_0x0131:
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mLeft
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 == 0) goto L_0x0172
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r14.mRight
            android.support.constraint.solver.widgets.ConstraintAnchor r5 = r5.mTarget
            if (r5 == 0) goto L_0x0172
            if (r13 == 0) goto L_0x014d
            android.support.constraint.solver.widgets.ResolutionDimension r5 = r14.getResolutionWidth()
            r5.addDependent(r0)
            android.support.constraint.solver.widgets.ResolutionDimension r5 = r14.getResolutionWidth()
            r5.addDependent(r2)
        L_0x014d:
            float r5 = r14.mDimensionRatio
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x0160
            r0.setType(r7)
            r2.setType(r7)
            r0.setOpposite(r2, r9)
            r2.setOpposite(r0, r9)
            goto L_0x0172
        L_0x0160:
            r0.setType(r11)
            r2.setType(r11)
            int r5 = -r4
            float r5 = (float) r5
            r0.setOpposite(r2, r5)
            float r5 = (float) r4
            r2.setOpposite(r0, r5)
            r14.setWidth(r4)
        L_0x0172:
            int r0 = r1.type
            if (r0 == r8) goto L_0x0307
            int r0 = r3.type
            if (r0 == r8) goto L_0x0307
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r14.mListDimensionBehaviors
            r0 = r0[r6]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            if (r0 != r2) goto L_0x0264
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 != 0) goto L_0x01c1
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 != 0) goto L_0x01c1
            r1.setType(r6)
            r3.setType(r6)
            if (r13 == 0) goto L_0x019e
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r3.dependsOn((android.support.constraint.solver.widgets.ResolutionAnchor) r1, (int) r6, (android.support.constraint.solver.widgets.ResolutionDimension) r13)
            goto L_0x01a5
        L_0x019e:
            int r13 = r14.getHeight()
            r3.dependsOn(r1, r13)
        L_0x01a5:
            android.support.constraint.solver.widgets.ConstraintAnchor r13 = r14.mBaseline
            android.support.constraint.solver.widgets.ConstraintAnchor r13 = r13.mTarget
            if (r13 == 0) goto L_0x0307
            android.support.constraint.solver.widgets.ConstraintAnchor r13 = r14.mBaseline
            android.support.constraint.solver.widgets.ResolutionAnchor r13 = r13.getResolutionNode()
            r13.setType(r6)
            android.support.constraint.solver.widgets.ConstraintAnchor r13 = r14.mBaseline
            android.support.constraint.solver.widgets.ResolutionAnchor r13 = r13.getResolutionNode()
            int r14 = r14.mBaselineDistance
            int r14 = -r14
            r1.dependsOn((int) r6, (android.support.constraint.solver.widgets.ResolutionAnchor) r13, (int) r14)
            return
        L_0x01c1:
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 == 0) goto L_0x01f4
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 != 0) goto L_0x01f4
            r1.setType(r6)
            r3.setType(r6)
            if (r13 == 0) goto L_0x01dd
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r3.dependsOn((android.support.constraint.solver.widgets.ResolutionAnchor) r1, (int) r6, (android.support.constraint.solver.widgets.ResolutionDimension) r13)
            goto L_0x01e4
        L_0x01dd:
            int r13 = r14.getHeight()
            r3.dependsOn(r1, r13)
        L_0x01e4:
            int r13 = r14.mBaselineDistance
            if (r13 <= 0) goto L_0x0307
        L_0x01e8:
            android.support.constraint.solver.widgets.ConstraintAnchor r13 = r14.mBaseline
            android.support.constraint.solver.widgets.ResolutionAnchor r13 = r13.getResolutionNode()
            int r14 = r14.mBaselineDistance
            r13.dependsOn((int) r6, (android.support.constraint.solver.widgets.ResolutionAnchor) r1, (int) r14)
            return
        L_0x01f4:
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 != 0) goto L_0x021d
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 == 0) goto L_0x021d
            r1.setType(r6)
            r3.setType(r6)
            if (r13 == 0) goto L_0x0210
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r1.dependsOn((android.support.constraint.solver.widgets.ResolutionAnchor) r3, (int) r10, (android.support.constraint.solver.widgets.ResolutionDimension) r13)
            goto L_0x0218
        L_0x0210:
            int r13 = r14.getHeight()
            int r13 = -r13
            r1.dependsOn(r3, r13)
        L_0x0218:
            int r13 = r14.mBaselineDistance
            if (r13 <= 0) goto L_0x0307
            goto L_0x01e8
        L_0x021d:
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 == 0) goto L_0x0307
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r0 = r0.mTarget
            if (r0 == 0) goto L_0x0307
            r1.setType(r11)
            r3.setType(r11)
            if (r13 == 0) goto L_0x024e
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r1.setOpposite(r3, r10, r13)
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r3.setOpposite(r1, r6, r13)
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r13.addDependent(r1)
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionWidth()
            r13.addDependent(r3)
            goto L_0x025f
        L_0x024e:
            int r13 = r14.getHeight()
            int r13 = -r13
            float r13 = (float) r13
            r1.setOpposite(r3, r13)
            int r13 = r14.getHeight()
            float r13 = (float) r13
            r3.setOpposite(r1, r13)
        L_0x025f:
            int r13 = r14.mBaselineDistance
            if (r13 <= 0) goto L_0x0307
            goto L_0x01e8
        L_0x0264:
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r14.mListDimensionBehaviors
            r0 = r0[r6]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r2 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r2) goto L_0x0307
            boolean r0 = optimizableMatchConstraint(r14, r6)
            if (r0 == 0) goto L_0x0307
            int r0 = r14.getHeight()
            r1.setType(r6)
            r3.setType(r6)
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 != 0) goto L_0x0296
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 != 0) goto L_0x0296
            if (r13 == 0) goto L_0x0292
        L_0x028a:
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r3.dependsOn((android.support.constraint.solver.widgets.ResolutionAnchor) r1, (int) r6, (android.support.constraint.solver.widgets.ResolutionDimension) r13)
            return
        L_0x0292:
            r3.dependsOn(r1, r0)
            return
        L_0x0296:
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 == 0) goto L_0x02a5
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 != 0) goto L_0x02a5
            if (r13 == 0) goto L_0x0292
            goto L_0x028a
        L_0x02a5:
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 != 0) goto L_0x02c0
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 == 0) goto L_0x02c0
            if (r13 == 0) goto L_0x02bb
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r1.dependsOn((android.support.constraint.solver.widgets.ResolutionAnchor) r3, (int) r10, (android.support.constraint.solver.widgets.ResolutionDimension) r13)
            return
        L_0x02bb:
            int r13 = -r0
            r1.dependsOn(r3, r13)
            return
        L_0x02c0:
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mTop
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 == 0) goto L_0x0307
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r14.mBottom
            android.support.constraint.solver.widgets.ConstraintAnchor r2 = r2.mTarget
            if (r2 == 0) goto L_0x0307
            if (r13 == 0) goto L_0x02dc
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionHeight()
            r13.addDependent(r1)
            android.support.constraint.solver.widgets.ResolutionDimension r13 = r14.getResolutionWidth()
            r13.addDependent(r3)
        L_0x02dc:
            float r13 = r14.mDimensionRatio
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 != 0) goto L_0x02ef
            r1.setType(r7)
            r3.setType(r7)
            r1.setOpposite(r3, r9)
            r3.setOpposite(r1, r9)
            return
        L_0x02ef:
            r1.setType(r11)
            r3.setType(r11)
            int r13 = -r0
            float r13 = (float) r13
            r1.setOpposite(r3, r13)
            float r13 = (float) r0
            r3.setOpposite(r1, r13)
            r14.setHeight(r0)
            int r13 = r14.mBaselineDistance
            if (r13 <= 0) goto L_0x0307
            goto L_0x01e8
        L_0x0307:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.widgets.Optimizer.analyze(int, android.support.constraint.solver.widgets.ConstraintWidget):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0035, code lost:
        if (r6.mListAnchors[r23].mTarget.mOwner == r5) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0053, code lost:
        if (r5.mHorizontalChainStyle == 2) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0057, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0069, code lost:
        if (r5.mVerticalChainStyle == 2) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x012c, code lost:
        if (r3.mListAnchors[r23].mTarget.mOwner == r9) goto L_0x012f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static boolean applyChainOptimized(android.support.constraint.solver.widgets.ConstraintWidgetContainer r20, android.support.constraint.solver.LinearSystem r21, int r22, int r23, android.support.constraint.solver.widgets.ConstraintWidget r24) {
        /*
            r0 = r21
            r1 = r20
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r2 = r1.mListDimensionBehaviors
            r2 = r2[r22]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r3 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            r2 = 0
            r4 = 1
            if (r22 != 0) goto L_0x003e
            boolean r1 = r20.isRtl()
            if (r1 == 0) goto L_0x003e
            r5 = r24
            r1 = 0
        L_0x0017:
            if (r1 != 0) goto L_0x0040
            android.support.constraint.solver.widgets.ConstraintAnchor[] r6 = r5.mListAnchors
            int r7 = r23 + 1
            r6 = r6[r7]
            android.support.constraint.solver.widgets.ConstraintAnchor r6 = r6.mTarget
            if (r6 == 0) goto L_0x0037
            android.support.constraint.solver.widgets.ConstraintWidget r6 = r6.mOwner
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r6.mListAnchors
            r7 = r7[r23]
            android.support.constraint.solver.widgets.ConstraintAnchor r7 = r7.mTarget
            if (r7 == 0) goto L_0x0037
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r6.mListAnchors
            r7 = r7[r23]
            android.support.constraint.solver.widgets.ConstraintAnchor r7 = r7.mTarget
            android.support.constraint.solver.widgets.ConstraintWidget r7 = r7.mOwner
            if (r7 == r5) goto L_0x0038
        L_0x0037:
            r6 = r2
        L_0x0038:
            if (r6 == 0) goto L_0x003c
            r5 = r6
            goto L_0x0017
        L_0x003c:
            r1 = r4
            goto L_0x0017
        L_0x003e:
            r5 = r24
        L_0x0040:
            r1 = 2
            if (r22 != 0) goto L_0x0059
            int r6 = r5.mHorizontalChainStyle
            if (r6 != 0) goto L_0x0049
            r6 = r4
            goto L_0x004a
        L_0x0049:
            r6 = 0
        L_0x004a:
            int r7 = r5.mHorizontalChainStyle
            if (r7 != r4) goto L_0x0050
            r7 = r4
            goto L_0x0051
        L_0x0050:
            r7 = 0
        L_0x0051:
            int r5 = r5.mHorizontalChainStyle
            if (r5 != r1) goto L_0x0057
        L_0x0055:
            r1 = r4
            goto L_0x006c
        L_0x0057:
            r1 = 0
            goto L_0x006c
        L_0x0059:
            int r6 = r5.mVerticalChainStyle
            if (r6 != 0) goto L_0x005f
            r6 = r4
            goto L_0x0060
        L_0x005f:
            r6 = 0
        L_0x0060:
            int r7 = r5.mVerticalChainStyle
            if (r7 != r4) goto L_0x0066
            r7 = r4
            goto L_0x0067
        L_0x0066:
            r7 = 0
        L_0x0067:
            int r5 = r5.mVerticalChainStyle
            if (r5 != r1) goto L_0x0057
            goto L_0x0055
        L_0x006c:
            r9 = r24
            r5 = r2
            r10 = r5
            r11 = r10
            r17 = r11
            r8 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
        L_0x007a:
            if (r8 != 0) goto L_0x0137
            android.support.constraint.solver.widgets.ConstraintWidget[] r4 = r9.mListNextVisibleWidget
            r4[r22] = r2
            int r4 = r9.getVisibility()
            r3 = 8
            if (r4 == r3) goto L_0x00c4
            if (r10 == 0) goto L_0x008e
            android.support.constraint.solver.widgets.ConstraintWidget[] r4 = r10.mListNextVisibleWidget
            r4[r22] = r9
        L_0x008e:
            if (r11 != 0) goto L_0x0091
            r11 = r9
        L_0x0091:
            int r12 = r12 + 1
            if (r22 != 0) goto L_0x009c
            int r4 = r9.getWidth()
        L_0x0099:
            float r4 = (float) r4
            float r14 = r14 + r4
            goto L_0x00a1
        L_0x009c:
            int r4 = r9.getHeight()
            goto L_0x0099
        L_0x00a1:
            if (r9 == r11) goto L_0x00ad
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r9.mListAnchors
            r4 = r4[r23]
            int r4 = r4.getMargin()
            float r4 = (float) r4
            float r14 = r14 + r4
        L_0x00ad:
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r9.mListAnchors
            r4 = r4[r23]
            int r4 = r4.getMargin()
            float r4 = (float) r4
            float r15 = r15 + r4
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r9.mListAnchors
            int r10 = r23 + 1
            r4 = r4[r10]
            int r4 = r4.getMargin()
            float r4 = (float) r4
            float r15 = r15 + r4
            r10 = r9
        L_0x00c4:
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r9.mListAnchors
            r4 = r4[r23]
            android.support.constraint.solver.widgets.ConstraintWidget[] r4 = r9.mListNextMatchConstraintsWidget
            r4[r22] = r2
            int r4 = r9.getVisibility()
            if (r4 == r3) goto L_0x0110
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r3 = r9.mListDimensionBehaviors
            r3 = r3[r22]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r4 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r4) goto L_0x0110
            int r13 = r13 + 1
            if (r22 != 0) goto L_0x00ee
            int r3 = r9.mMatchConstraintDefaultWidth
            if (r3 == 0) goto L_0x00e4
            r3 = 0
            return r3
        L_0x00e4:
            r3 = 0
            int r4 = r9.mMatchConstraintMinWidth
            if (r4 != 0) goto L_0x00ed
            int r4 = r9.mMatchConstraintMaxWidth
            if (r4 == 0) goto L_0x00fd
        L_0x00ed:
            return r3
        L_0x00ee:
            r3 = 0
            int r4 = r9.mMatchConstraintDefaultHeight
            if (r4 == 0) goto L_0x00f4
            return r3
        L_0x00f4:
            int r3 = r9.mMatchConstraintMinHeight
            if (r3 != 0) goto L_0x010e
            int r3 = r9.mMatchConstraintMaxHeight
            if (r3 == 0) goto L_0x00fd
            goto L_0x010e
        L_0x00fd:
            float[] r3 = r9.mWeight
            r3 = r3[r22]
            float r16 = r16 + r3
            if (r17 != 0) goto L_0x0108
            r17 = r9
            goto L_0x010c
        L_0x0108:
            android.support.constraint.solver.widgets.ConstraintWidget[] r3 = r5.mListNextMatchConstraintsWidget
            r3[r22] = r9
        L_0x010c:
            r5 = r9
            goto L_0x0110
        L_0x010e:
            r0 = 0
            return r0
        L_0x0110:
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r9.mListAnchors
            int r4 = r23 + 1
            r3 = r3[r4]
            android.support.constraint.solver.widgets.ConstraintAnchor r3 = r3.mTarget
            if (r3 == 0) goto L_0x012e
            android.support.constraint.solver.widgets.ConstraintWidget r3 = r3.mOwner
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r3.mListAnchors
            r4 = r4[r23]
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            if (r4 == 0) goto L_0x012e
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r3.mListAnchors
            r4 = r4[r23]
            android.support.constraint.solver.widgets.ConstraintAnchor r4 = r4.mTarget
            android.support.constraint.solver.widgets.ConstraintWidget r4 = r4.mOwner
            if (r4 == r9) goto L_0x012f
        L_0x012e:
            r3 = r2
        L_0x012f:
            if (r3 == 0) goto L_0x0133
            r9 = r3
            goto L_0x0134
        L_0x0133:
            r8 = 1
        L_0x0134:
            r4 = 1
            goto L_0x007a
        L_0x0137:
            r3 = r24
            android.support.constraint.solver.widgets.ConstraintAnchor[] r2 = r3.mListAnchors
            r2 = r2[r23]
            android.support.constraint.solver.widgets.ResolutionAnchor r2 = r2.getResolutionNode()
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r9.mListAnchors
            int r5 = r23 + 1
            r4 = r4[r5]
            android.support.constraint.solver.widgets.ResolutionAnchor r4 = r4.getResolutionNode()
            android.support.constraint.solver.widgets.ResolutionAnchor r8 = r2.target
            if (r8 == 0) goto L_0x038d
            android.support.constraint.solver.widgets.ResolutionAnchor r8 = r4.target
            if (r8 != 0) goto L_0x0155
            goto L_0x038d
        L_0x0155:
            android.support.constraint.solver.widgets.ResolutionAnchor r8 = r2.target
            int r8 = r8.state
            r3 = 1
            if (r8 == r3) goto L_0x0164
            android.support.constraint.solver.widgets.ResolutionAnchor r8 = r4.target
            int r8 = r8.state
            if (r8 == r3) goto L_0x0164
            r3 = 0
            return r3
        L_0x0164:
            r3 = 0
            if (r13 <= 0) goto L_0x016a
            if (r13 == r12) goto L_0x016a
            return r3
        L_0x016a:
            if (r1 != 0) goto L_0x0173
            if (r6 != 0) goto L_0x0173
            if (r7 == 0) goto L_0x0171
            goto L_0x0173
        L_0x0171:
            r3 = 0
            goto L_0x018c
        L_0x0173:
            if (r11 == 0) goto L_0x017f
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r23]
            int r3 = r3.getMargin()
            float r3 = (float) r3
            goto L_0x0180
        L_0x017f:
            r3 = 0
        L_0x0180:
            if (r10 == 0) goto L_0x018c
            android.support.constraint.solver.widgets.ConstraintAnchor[] r8 = r10.mListAnchors
            r8 = r8[r5]
            int r8 = r8.getMargin()
            float r8 = (float) r8
            float r3 = r3 + r8
        L_0x018c:
            android.support.constraint.solver.widgets.ResolutionAnchor r8 = r2.target
            float r8 = r8.resolvedOffset
            android.support.constraint.solver.widgets.ResolutionAnchor r4 = r4.target
            float r4 = r4.resolvedOffset
            int r17 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r17 >= 0) goto L_0x019b
            float r4 = r4 - r8
        L_0x0199:
            float r4 = r4 - r14
            goto L_0x019e
        L_0x019b:
            float r4 = r8 - r4
            goto L_0x0199
        L_0x019e:
            r18 = 1
            if (r13 <= 0) goto L_0x025b
            if (r13 != r12) goto L_0x025b
            android.support.constraint.solver.widgets.ConstraintWidget r1 = r9.getParent()
            if (r1 == 0) goto L_0x01b8
            android.support.constraint.solver.widgets.ConstraintWidget r1 = r9.getParent()
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r1 = r1.mListDimensionBehaviors
            r1 = r1[r22]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r7 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r1 != r7) goto L_0x01b8
            r1 = 0
            return r1
        L_0x01b8:
            float r4 = r4 + r14
            float r4 = r4 - r15
            if (r6 == 0) goto L_0x01be
            float r15 = r15 - r3
            float r4 = r4 - r15
        L_0x01be:
            if (r6 == 0) goto L_0x01da
            android.support.constraint.solver.widgets.ConstraintAnchor[] r1 = r11.mListAnchors
            r1 = r1[r5]
            int r1 = r1.getMargin()
            float r1 = (float) r1
            float r8 = r8 + r1
            android.support.constraint.solver.widgets.ConstraintWidget[] r1 = r11.mListNextVisibleWidget
            r1 = r1[r22]
            if (r1 == 0) goto L_0x01da
            android.support.constraint.solver.widgets.ConstraintAnchor[] r1 = r1.mListAnchors
            r1 = r1[r23]
            int r1 = r1.getMargin()
            float r1 = (float) r1
            float r8 = r8 + r1
        L_0x01da:
            if (r11 == 0) goto L_0x0259
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            if (r1 == 0) goto L_0x01f8
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            long r6 = r1.nonresolvedWidgets
            long r6 = r6 - r18
            r1.nonresolvedWidgets = r6
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            long r6 = r1.resolvedWidgets
            long r6 = r6 + r18
            r1.resolvedWidgets = r6
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            long r6 = r1.chainConnectionResolved
            long r6 = r6 + r18
            r1.chainConnectionResolved = r6
        L_0x01f8:
            android.support.constraint.solver.widgets.ConstraintWidget[] r1 = r11.mListNextVisibleWidget
            r1 = r1[r22]
            if (r1 != 0) goto L_0x0203
            if (r11 != r10) goto L_0x0201
            goto L_0x0203
        L_0x0201:
            r6 = 0
            goto L_0x0257
        L_0x0203:
            float r3 = (float) r13
            float r3 = r4 / r3
            r6 = 0
            int r7 = (r16 > r6 ? 1 : (r16 == r6 ? 0 : -1))
            if (r7 <= 0) goto L_0x0212
            float[] r3 = r11.mWeight
            r3 = r3[r22]
            float r3 = r3 * r4
            float r3 = r3 / r16
        L_0x0212:
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r11.mListAnchors
            r7 = r7[r23]
            int r7 = r7.getMargin()
            float r7 = (float) r7
            float r8 = r8 + r7
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r11.mListAnchors
            r7 = r7[r23]
            android.support.constraint.solver.widgets.ResolutionAnchor r7 = r7.getResolutionNode()
            android.support.constraint.solver.widgets.ResolutionAnchor r9 = r2.resolvedTarget
            r7.resolve(r9, r8)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r11.mListAnchors
            r7 = r7[r5]
            android.support.constraint.solver.widgets.ResolutionAnchor r7 = r7.getResolutionNode()
            android.support.constraint.solver.widgets.ResolutionAnchor r9 = r2.resolvedTarget
            float r8 = r8 + r3
            r7.resolve(r9, r8)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r23]
            android.support.constraint.solver.widgets.ResolutionAnchor r3 = r3.getResolutionNode()
            r3.addResolvedValue(r0)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r5]
            android.support.constraint.solver.widgets.ResolutionAnchor r3 = r3.getResolutionNode()
            r3.addResolvedValue(r0)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r5]
            int r3 = r3.getMargin()
            float r3 = (float) r3
            float r8 = r8 + r3
        L_0x0257:
            r11 = r1
            goto L_0x01da
        L_0x0259:
            r1 = 1
            return r1
        L_0x025b:
            int r9 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r9 >= 0) goto L_0x0261
            r9 = 0
            return r9
        L_0x0261:
            if (r1 == 0) goto L_0x02e6
            float r4 = r4 - r3
            float r1 = r24.getHorizontalBiasPercent()
            float r4 = r4 * r1
            float r8 = r8 + r4
        L_0x026a:
            if (r11 == 0) goto L_0x02e4
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            if (r1 == 0) goto L_0x0288
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            long r3 = r1.nonresolvedWidgets
            long r3 = r3 - r18
            r1.nonresolvedWidgets = r3
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            long r3 = r1.resolvedWidgets
            long r3 = r3 + r18
            r1.resolvedWidgets = r3
            android.support.constraint.solver.Metrics r1 = android.support.constraint.solver.LinearSystem.sMetrics
            long r3 = r1.chainConnectionResolved
            long r3 = r3 + r18
            r1.chainConnectionResolved = r3
        L_0x0288:
            android.support.constraint.solver.widgets.ConstraintWidget[] r1 = r11.mListNextVisibleWidget
            r1 = r1[r22]
            if (r1 != 0) goto L_0x0290
            if (r11 != r10) goto L_0x02e2
        L_0x0290:
            if (r22 != 0) goto L_0x0298
            int r3 = r11.getWidth()
        L_0x0296:
            float r3 = (float) r3
            goto L_0x029d
        L_0x0298:
            int r3 = r11.getHeight()
            goto L_0x0296
        L_0x029d:
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r11.mListAnchors
            r4 = r4[r23]
            int r4 = r4.getMargin()
            float r4 = (float) r4
            float r8 = r8 + r4
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r11.mListAnchors
            r4 = r4[r23]
            android.support.constraint.solver.widgets.ResolutionAnchor r4 = r4.getResolutionNode()
            android.support.constraint.solver.widgets.ResolutionAnchor r6 = r2.resolvedTarget
            r4.resolve(r6, r8)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r11.mListAnchors
            r4 = r4[r5]
            android.support.constraint.solver.widgets.ResolutionAnchor r4 = r4.getResolutionNode()
            android.support.constraint.solver.widgets.ResolutionAnchor r6 = r2.resolvedTarget
            float r8 = r8 + r3
            r4.resolve(r6, r8)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r23]
            android.support.constraint.solver.widgets.ResolutionAnchor r3 = r3.getResolutionNode()
            r3.addResolvedValue(r0)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r5]
            android.support.constraint.solver.widgets.ResolutionAnchor r3 = r3.getResolutionNode()
            r3.addResolvedValue(r0)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r5]
            int r3 = r3.getMargin()
            float r3 = (float) r3
            float r8 = r8 + r3
        L_0x02e2:
            r11 = r1
            goto L_0x026a
        L_0x02e4:
            r0 = 1
            return r0
        L_0x02e6:
            if (r6 != 0) goto L_0x02ea
            if (r7 == 0) goto L_0x02e4
        L_0x02ea:
            if (r6 == 0) goto L_0x02ee
        L_0x02ec:
            float r4 = r4 - r3
            goto L_0x02f1
        L_0x02ee:
            if (r7 == 0) goto L_0x02f1
            goto L_0x02ec
        L_0x02f1:
            int r1 = r12 + 1
            float r1 = (float) r1
            float r1 = r4 / r1
            if (r7 == 0) goto L_0x0304
            r3 = 1
            if (r12 <= r3) goto L_0x0301
            int r1 = r12 + -1
            float r1 = (float) r1
        L_0x02fe:
            float r1 = r4 / r1
            goto L_0x0304
        L_0x0301:
            r1 = 1073741824(0x40000000, float:2.0)
            goto L_0x02fe
        L_0x0304:
            float r3 = r8 + r1
            if (r7 == 0) goto L_0x0315
            r4 = 1
            if (r12 <= r4) goto L_0x0315
            android.support.constraint.solver.widgets.ConstraintAnchor[] r3 = r11.mListAnchors
            r3 = r3[r23]
            int r3 = r3.getMargin()
            float r3 = (float) r3
            float r3 = r3 + r8
        L_0x0315:
            if (r6 == 0) goto L_0x0323
            if (r11 == 0) goto L_0x0323
            android.support.constraint.solver.widgets.ConstraintAnchor[] r4 = r11.mListAnchors
            r4 = r4[r23]
            int r4 = r4.getMargin()
            float r4 = (float) r4
            float r3 = r3 + r4
        L_0x0323:
            if (r11 == 0) goto L_0x02e4
            android.support.constraint.solver.Metrics r4 = android.support.constraint.solver.LinearSystem.sMetrics
            if (r4 == 0) goto L_0x0341
            android.support.constraint.solver.Metrics r4 = android.support.constraint.solver.LinearSystem.sMetrics
            long r6 = r4.nonresolvedWidgets
            long r6 = r6 - r18
            r4.nonresolvedWidgets = r6
            android.support.constraint.solver.Metrics r4 = android.support.constraint.solver.LinearSystem.sMetrics
            long r6 = r4.resolvedWidgets
            long r6 = r6 + r18
            r4.resolvedWidgets = r6
            android.support.constraint.solver.Metrics r4 = android.support.constraint.solver.LinearSystem.sMetrics
            long r6 = r4.chainConnectionResolved
            long r6 = r6 + r18
            r4.chainConnectionResolved = r6
        L_0x0341:
            android.support.constraint.solver.widgets.ConstraintWidget[] r4 = r11.mListNextVisibleWidget
            r4 = r4[r22]
            if (r4 != 0) goto L_0x0349
            if (r11 != r10) goto L_0x038a
        L_0x0349:
            if (r22 != 0) goto L_0x0351
            int r6 = r11.getWidth()
        L_0x034f:
            float r6 = (float) r6
            goto L_0x0356
        L_0x0351:
            int r6 = r11.getHeight()
            goto L_0x034f
        L_0x0356:
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r11.mListAnchors
            r7 = r7[r23]
            android.support.constraint.solver.widgets.ResolutionAnchor r7 = r7.getResolutionNode()
            android.support.constraint.solver.widgets.ResolutionAnchor r8 = r2.resolvedTarget
            r7.resolve(r8, r3)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r11.mListAnchors
            r7 = r7[r5]
            android.support.constraint.solver.widgets.ResolutionAnchor r7 = r7.getResolutionNode()
            android.support.constraint.solver.widgets.ResolutionAnchor r8 = r2.resolvedTarget
            float r9 = r3 + r6
            r7.resolve(r8, r9)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r11.mListAnchors
            r7 = r7[r23]
            android.support.constraint.solver.widgets.ResolutionAnchor r7 = r7.getResolutionNode()
            r7.addResolvedValue(r0)
            android.support.constraint.solver.widgets.ConstraintAnchor[] r7 = r11.mListAnchors
            r7 = r7[r5]
            android.support.constraint.solver.widgets.ResolutionAnchor r7 = r7.getResolutionNode()
            r7.addResolvedValue(r0)
            float r6 = r6 + r1
            float r3 = r3 + r6
        L_0x038a:
            r11 = r4
            goto L_0x0323
            return r0
        L_0x038d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.widgets.Optimizer.applyChainOptimized(android.support.constraint.solver.widgets.ConstraintWidgetContainer, android.support.constraint.solver.LinearSystem, int, int, android.support.constraint.solver.widgets.ConstraintWidget):boolean");
    }

    static void checkMatchParent(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ConstraintWidget constraintWidget) {
        if (constraintWidgetContainer.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.mLeft.mMargin;
            int width = constraintWidgetContainer.getWidth() - constraintWidget.mRight.mMargin;
            constraintWidget.mLeft.mSolverVariable = linearSystem.createObjectVariable(constraintWidget.mLeft);
            constraintWidget.mRight.mSolverVariable = linearSystem.createObjectVariable(constraintWidget.mRight);
            linearSystem.addEquality(constraintWidget.mLeft.mSolverVariable, i);
            linearSystem.addEquality(constraintWidget.mRight.mSolverVariable, width);
            constraintWidget.mHorizontalResolution = 2;
            constraintWidget.setHorizontalDimension(i, width);
        }
        if (constraintWidgetContainer.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.mTop.mMargin;
            int height = constraintWidgetContainer.getHeight() - constraintWidget.mBottom.mMargin;
            constraintWidget.mTop.mSolverVariable = linearSystem.createObjectVariable(constraintWidget.mTop);
            constraintWidget.mBottom.mSolverVariable = linearSystem.createObjectVariable(constraintWidget.mBottom);
            linearSystem.addEquality(constraintWidget.mTop.mSolverVariable, i2);
            linearSystem.addEquality(constraintWidget.mBottom.mSolverVariable, height);
            if (constraintWidget.mBaselineDistance > 0 || constraintWidget.getVisibility() == 8) {
                constraintWidget.mBaseline.mSolverVariable = linearSystem.createObjectVariable(constraintWidget.mBaseline);
                linearSystem.addEquality(constraintWidget.mBaseline.mSolverVariable, constraintWidget.mBaselineDistance + i2);
            }
            constraintWidget.mVerticalResolution = 2;
            constraintWidget.setVerticalDimension(i2, height);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x003d A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean optimizableMatchConstraint(android.support.constraint.solver.widgets.ConstraintWidget r3, int r4) {
        /*
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r3.mListDimensionBehaviors
            r0 = r0[r4]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r1 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            r2 = 0
            if (r0 == r1) goto L_0x000a
            return r2
        L_0x000a:
            float r0 = r3.mDimensionRatio
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto L_0x001f
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour[] r3 = r3.mListDimensionBehaviors
            if (r4 != 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r1 = r2
        L_0x0018:
            r3 = r3[r1]
            android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour r4 = android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r3 != r4) goto L_0x001e
        L_0x001e:
            return r2
        L_0x001f:
            if (r4 != 0) goto L_0x002f
            int r4 = r3.mMatchConstraintDefaultWidth
            if (r4 == 0) goto L_0x0026
            return r2
        L_0x0026:
            int r4 = r3.mMatchConstraintMinWidth
            if (r4 != 0) goto L_0x002e
            int r3 = r3.mMatchConstraintMaxWidth
            if (r3 == 0) goto L_0x003d
        L_0x002e:
            return r2
        L_0x002f:
            int r4 = r3.mMatchConstraintDefaultHeight
            if (r4 == 0) goto L_0x0034
            return r2
        L_0x0034:
            int r4 = r3.mMatchConstraintMinHeight
            if (r4 != 0) goto L_0x003e
            int r3 = r3.mMatchConstraintMaxHeight
            if (r3 == 0) goto L_0x003d
            return r2
        L_0x003d:
            return r1
        L_0x003e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.widgets.Optimizer.optimizableMatchConstraint(android.support.constraint.solver.widgets.ConstraintWidget, int):boolean");
    }
}
