package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.annotation.TargetApi;
import android.support.annotation.RequiresApi;
import android.support.annotation.RestrictTo;
import android.support.v4.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@TargetApi(14)
@RequiresApi(14)
abstract class TransitionPort implements Cloneable {
    static final boolean DBG = false;
    private static final String LOG_TAG = "Transition";
    private static ThreadLocal<ArrayMap<Animator, AnimationInfo>> sRunningAnimators = new ThreadLocal<>();
    ArrayList<Animator> mAnimators = new ArrayList<>();
    boolean mCanRemoveViews = false;
    ArrayList<Animator> mCurrentAnimators = new ArrayList<>();
    long mDuration = -1;
    private TransitionValuesMaps mEndValues = new TransitionValuesMaps();
    private boolean mEnded = false;
    TimeInterpolator mInterpolator = null;
    ArrayList<TransitionListener> mListeners = null;
    private String mName = getClass().getName();
    int mNumInstances = 0;
    TransitionSetPort mParent = null;
    boolean mPaused = false;
    ViewGroup mSceneRoot = null;
    long mStartDelay = -1;
    private TransitionValuesMaps mStartValues = new TransitionValuesMaps();
    ArrayList<View> mTargetChildExcludes = null;
    ArrayList<View> mTargetExcludes = null;
    ArrayList<Integer> mTargetIdChildExcludes = null;
    ArrayList<Integer> mTargetIdExcludes = null;
    ArrayList<Integer> mTargetIds = new ArrayList<>();
    ArrayList<Class> mTargetTypeChildExcludes = null;
    ArrayList<Class> mTargetTypeExcludes = null;
    ArrayList<View> mTargets = new ArrayList<>();

    private static class AnimationInfo {
        String name;
        TransitionValues values;
        View view;
        WindowIdPort windowId;

        AnimationInfo(View view2, String str, WindowIdPort windowIdPort, TransitionValues transitionValues) {
            this.view = view2;
            this.name = str;
            this.values = transitionValues;
            this.windowId = windowIdPort;
        }
    }

    private static class ArrayListManager {
        private ArrayListManager() {
        }

        static <T> ArrayList<T> add(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t)) {
                arrayList.add(t);
            }
            return arrayList;
        }

        static <T> ArrayList<T> remove(ArrayList<T> arrayList, T t) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    public interface TransitionListener {
        void onTransitionCancel(TransitionPort transitionPort);

        void onTransitionEnd(TransitionPort transitionPort);

        void onTransitionPause(TransitionPort transitionPort);

        void onTransitionResume(TransitionPort transitionPort);

        void onTransitionStart(TransitionPort transitionPort);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class TransitionListenerAdapter implements TransitionListener {
        public void onTransitionCancel(TransitionPort transitionPort) {
        }

        public void onTransitionEnd(TransitionPort transitionPort) {
        }

        public void onTransitionPause(TransitionPort transitionPort) {
        }

        public void onTransitionResume(TransitionPort transitionPort) {
        }

        public void onTransitionStart(TransitionPort transitionPort) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:80:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void captureHierarchy(android.view.View r9, boolean r10) {
        /*
            r8 = this;
            if (r9 != 0) goto L_0x0003
            return
        L_0x0003:
            android.view.ViewParent r0 = r9.getParent()
            boolean r0 = r0 instanceof android.widget.ListView
            r1 = 0
            if (r0 == 0) goto L_0x000e
            r0 = 1
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            if (r0 == 0) goto L_0x0022
            android.view.ViewParent r2 = r9.getParent()
            android.widget.ListView r2 = (android.widget.ListView) r2
            android.widget.ListAdapter r2 = r2.getAdapter()
            boolean r2 = r2.hasStableIds()
            if (r2 != 0) goto L_0x0022
            return
        L_0x0022:
            r2 = -1
            r3 = -1
            if (r0 != 0) goto L_0x002c
            int r2 = r9.getId()
            goto L_0x003a
        L_0x002c:
            android.view.ViewParent r3 = r9.getParent()
            android.widget.ListView r3 = (android.widget.ListView) r3
            int r4 = r3.getPositionForView(r9)
            long r3 = r3.getItemIdAtPosition(r4)
        L_0x003a:
            java.util.ArrayList<java.lang.Integer> r5 = r8.mTargetIdExcludes
            if (r5 == 0) goto L_0x004b
            java.util.ArrayList<java.lang.Integer> r5 = r8.mTargetIdExcludes
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L_0x004b
            return
        L_0x004b:
            java.util.ArrayList<android.view.View> r5 = r8.mTargetExcludes
            if (r5 == 0) goto L_0x0058
            java.util.ArrayList<android.view.View> r5 = r8.mTargetExcludes
            boolean r5 = r5.contains(r9)
            if (r5 == 0) goto L_0x0058
            return
        L_0x0058:
            java.util.ArrayList<java.lang.Class> r5 = r8.mTargetTypeExcludes
            if (r5 == 0) goto L_0x0079
            if (r9 == 0) goto L_0x0079
            java.util.ArrayList<java.lang.Class> r5 = r8.mTargetTypeExcludes
            int r5 = r5.size()
            r6 = r1
        L_0x0065:
            if (r6 >= r5) goto L_0x0079
            java.util.ArrayList<java.lang.Class> r7 = r8.mTargetTypeExcludes
            java.lang.Object r7 = r7.get(r6)
            java.lang.Class r7 = (java.lang.Class) r7
            boolean r7 = r7.isInstance(r9)
            if (r7 == 0) goto L_0x0076
            return
        L_0x0076:
            int r6 = r6 + 1
            goto L_0x0065
        L_0x0079:
            android.support.transition.TransitionValues r5 = new android.support.transition.TransitionValues
            r5.<init>()
            r5.view = r9
            if (r10 == 0) goto L_0x0086
            r8.captureStartValues(r5)
            goto L_0x0089
        L_0x0086:
            r8.captureEndValues(r5)
        L_0x0089:
            if (r10 == 0) goto L_0x00a6
            if (r0 != 0) goto L_0x009e
            android.support.transition.TransitionValuesMaps r0 = r8.mStartValues
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r0 = r0.viewValues
            r0.put(r9, r5)
            if (r2 < 0) goto L_0x00b7
            android.support.transition.TransitionValuesMaps r0 = r8.mStartValues
        L_0x0098:
            android.util.SparseArray<android.support.transition.TransitionValues> r0 = r0.idValues
            r0.put(r2, r5)
            goto L_0x00b7
        L_0x009e:
            android.support.transition.TransitionValuesMaps r0 = r8.mStartValues
        L_0x00a0:
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r0 = r0.itemIdValues
            r0.put(r3, r5)
            goto L_0x00b7
        L_0x00a6:
            if (r0 != 0) goto L_0x00b4
            android.support.transition.TransitionValuesMaps r0 = r8.mEndValues
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r0 = r0.viewValues
            r0.put(r9, r5)
            if (r2 < 0) goto L_0x00b7
            android.support.transition.TransitionValuesMaps r0 = r8.mEndValues
            goto L_0x0098
        L_0x00b4:
            android.support.transition.TransitionValuesMaps r0 = r8.mEndValues
            goto L_0x00a0
        L_0x00b7:
            boolean r0 = r9 instanceof android.view.ViewGroup
            if (r0 == 0) goto L_0x010c
            java.util.ArrayList<java.lang.Integer> r0 = r8.mTargetIdChildExcludes
            if (r0 == 0) goto L_0x00cc
            java.util.ArrayList<java.lang.Integer> r0 = r8.mTargetIdChildExcludes
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x00cc
            return
        L_0x00cc:
            java.util.ArrayList<android.view.View> r0 = r8.mTargetChildExcludes
            if (r0 == 0) goto L_0x00d9
            java.util.ArrayList<android.view.View> r0 = r8.mTargetChildExcludes
            boolean r0 = r0.contains(r9)
            if (r0 == 0) goto L_0x00d9
            return
        L_0x00d9:
            java.util.ArrayList<java.lang.Class> r0 = r8.mTargetTypeChildExcludes
            if (r0 == 0) goto L_0x00fa
            if (r9 == 0) goto L_0x00fa
            java.util.ArrayList<java.lang.Class> r0 = r8.mTargetTypeChildExcludes
            int r0 = r0.size()
            r2 = r1
        L_0x00e6:
            if (r2 >= r0) goto L_0x00fa
            java.util.ArrayList<java.lang.Class> r3 = r8.mTargetTypeChildExcludes
            java.lang.Object r3 = r3.get(r2)
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r3 = r3.isInstance(r9)
            if (r3 == 0) goto L_0x00f7
            return
        L_0x00f7:
            int r2 = r2 + 1
            goto L_0x00e6
        L_0x00fa:
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
        L_0x00fc:
            int r0 = r9.getChildCount()
            if (r1 >= r0) goto L_0x010c
            android.view.View r0 = r9.getChildAt(r1)
            r8.captureHierarchy(r0, r10)
            int r1 = r1 + 1
            goto L_0x00fc
        L_0x010c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.transition.TransitionPort.captureHierarchy(android.view.View, boolean):void");
    }

    private ArrayList<Integer> excludeId(ArrayList<Integer> arrayList, int i, boolean z) {
        return i > 0 ? z ? ArrayListManager.add(arrayList, Integer.valueOf(i)) : ArrayListManager.remove(arrayList, Integer.valueOf(i)) : arrayList;
    }

    private ArrayList<Class> excludeType(ArrayList<Class> arrayList, Class cls, boolean z) {
        return cls != null ? z ? ArrayListManager.add(arrayList, cls) : ArrayListManager.remove(arrayList, cls) : arrayList;
    }

    private ArrayList<View> excludeView(ArrayList<View> arrayList, View view, boolean z) {
        return view != null ? z ? ArrayListManager.add(arrayList, view) : ArrayListManager.remove(arrayList, view) : arrayList;
    }

    private static ArrayMap<Animator, AnimationInfo> getRunningAnimators() {
        ArrayMap<Animator, AnimationInfo> arrayMap = sRunningAnimators.get();
        if (arrayMap != null) {
            return arrayMap;
        }
        ArrayMap<Animator, AnimationInfo> arrayMap2 = new ArrayMap<>();
        sRunningAnimators.set(arrayMap2);
        return arrayMap2;
    }

    private void runAnimator(Animator animator, final ArrayMap<Animator, AnimationInfo> arrayMap) {
        if (animator != null) {
            animator.addListener(new AnimatorListenerAdapter() {
                public void onAnimationEnd(Animator animator) {
                    arrayMap.remove(animator);
                    TransitionPort.this.mCurrentAnimators.remove(animator);
                }

                public void onAnimationStart(Animator animator) {
                    TransitionPort.this.mCurrentAnimators.add(animator);
                }
            });
            animate(animator);
        }
    }

    public TransitionPort addListener(TransitionListener transitionListener) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(transitionListener);
        return this;
    }

    public TransitionPort addTarget(int i) {
        if (i > 0) {
            this.mTargetIds.add(Integer.valueOf(i));
        }
        return this;
    }

    public TransitionPort addTarget(View view) {
        this.mTargets.add(view);
        return this;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void animate(Animator animator) {
        if (animator == null) {
            end();
            return;
        }
        if (getDuration() >= 0) {
            animator.setDuration(getDuration());
        }
        if (getStartDelay() >= 0) {
            animator.setStartDelay(getStartDelay());
        }
        if (getInterpolator() != null) {
            animator.setInterpolator(getInterpolator());
        }
        animator.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                TransitionPort.this.end();
                animator.removeListener(this);
            }
        });
        animator.start();
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void cancel() {
        for (int size = this.mCurrentAnimators.size() - 1; size >= 0; size--) {
            this.mCurrentAnimators.get(size).cancel();
        }
        if (this.mListeners != null && this.mListeners.size() > 0) {
            ArrayList arrayList = (ArrayList) this.mListeners.clone();
            int size2 = arrayList.size();
            for (int i = 0; i < size2; i++) {
                ((TransitionListener) arrayList.get(i)).onTransitionCancel(this);
            }
        }
    }

    public abstract void captureEndValues(TransitionValues transitionValues);

    public abstract void captureStartValues(TransitionValues transitionValues);

    /* access modifiers changed from: package-private */
    public void captureValues(ViewGroup viewGroup, boolean z) {
        TransitionValuesMaps transitionValuesMaps;
        clearValues(z);
        if (this.mTargetIds.size() > 0 || this.mTargets.size() > 0) {
            if (this.mTargetIds.size() > 0) {
                for (int i = 0; i < this.mTargetIds.size(); i++) {
                    int intValue = this.mTargetIds.get(i).intValue();
                    View findViewById = viewGroup.findViewById(intValue);
                    if (findViewById != null) {
                        TransitionValues transitionValues = new TransitionValues();
                        transitionValues.view = findViewById;
                        if (z) {
                            captureStartValues(transitionValues);
                        } else {
                            captureEndValues(transitionValues);
                        }
                        if (z) {
                            this.mStartValues.viewValues.put(findViewById, transitionValues);
                            if (intValue >= 0) {
                                transitionValuesMaps = this.mStartValues;
                            }
                        } else {
                            this.mEndValues.viewValues.put(findViewById, transitionValues);
                            if (intValue >= 0) {
                                transitionValuesMaps = this.mEndValues;
                            }
                        }
                        transitionValuesMaps.idValues.put(intValue, transitionValues);
                    }
                }
            }
            if (this.mTargets.size() > 0) {
                for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                    View view = this.mTargets.get(i2);
                    if (view != null) {
                        TransitionValues transitionValues2 = new TransitionValues();
                        transitionValues2.view = view;
                        if (z) {
                            captureStartValues(transitionValues2);
                        } else {
                            captureEndValues(transitionValues2);
                        }
                        (z ? this.mStartValues : this.mEndValues).viewValues.put(view, transitionValues2);
                    }
                }
                return;
            }
            return;
        }
        captureHierarchy(viewGroup, z);
    }

    /* access modifiers changed from: package-private */
    public void clearValues(boolean z) {
        TransitionValuesMaps transitionValuesMaps;
        if (z) {
            this.mStartValues.viewValues.clear();
            this.mStartValues.idValues.clear();
            transitionValuesMaps = this.mStartValues;
        } else {
            this.mEndValues.viewValues.clear();
            this.mEndValues.idValues.clear();
            transitionValuesMaps = this.mEndValues;
        }
        transitionValuesMaps.itemIdValues.clear();
    }

    public TransitionPort clone() {
        try {
            TransitionPort transitionPort = (TransitionPort) super.clone();
            try {
                transitionPort.mAnimators = new ArrayList<>();
                transitionPort.mStartValues = new TransitionValuesMaps();
                transitionPort.mEndValues = new TransitionValuesMaps();
                return transitionPort;
            } catch (CloneNotSupportedException unused) {
                return transitionPort;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v26, resolved type: android.view.View} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v20, resolved type: android.support.transition.TransitionValues} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v23, resolved type: android.support.transition.TransitionValues} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0127 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02b2 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f8  */
    @android.support.annotation.RestrictTo({android.support.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void createAnimators(android.view.ViewGroup r20, android.support.transition.TransitionValuesMaps r21, android.support.transition.TransitionValuesMaps r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            android.support.v4.util.ArrayMap r3 = new android.support.v4.util.ArrayMap
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r4 = r2.viewValues
            r3.<init>((android.support.v4.util.SimpleArrayMap) r4)
            android.util.SparseArray r4 = new android.util.SparseArray
            android.util.SparseArray<android.support.transition.TransitionValues> r5 = r2.idValues
            int r5 = r5.size()
            r4.<init>(r5)
            r6 = 0
        L_0x0019:
            android.util.SparseArray<android.support.transition.TransitionValues> r7 = r2.idValues
            int r7 = r7.size()
            if (r6 >= r7) goto L_0x0033
            android.util.SparseArray<android.support.transition.TransitionValues> r7 = r2.idValues
            int r7 = r7.keyAt(r6)
            android.util.SparseArray<android.support.transition.TransitionValues> r8 = r2.idValues
            java.lang.Object r8 = r8.valueAt(r6)
            r4.put(r7, r8)
            int r6 = r6 + 1
            goto L_0x0019
        L_0x0033:
            android.support.v4.util.LongSparseArray r6 = new android.support.v4.util.LongSparseArray
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r7 = r2.itemIdValues
            int r7 = r7.size()
            r6.<init>(r7)
            r7 = 0
        L_0x003f:
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r8 = r2.itemIdValues
            int r8 = r8.size()
            if (r7 >= r8) goto L_0x0059
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r8 = r2.itemIdValues
            long r8 = r8.keyAt(r7)
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r10 = r2.itemIdValues
            java.lang.Object r10 = r10.valueAt(r7)
            r6.put(r8, r10)
            int r7 = r7 + 1
            goto L_0x003f
        L_0x0059:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r9 = r1.viewValues
            java.util.Set r9 = r9.keySet()
            java.util.Iterator r9 = r9.iterator()
        L_0x006d:
            boolean r10 = r9.hasNext()
            r11 = 0
            if (r10 == 0) goto L_0x012b
            java.lang.Object r10 = r9.next()
            android.view.View r10 = (android.view.View) r10
            android.view.ViewParent r12 = r10.getParent()
            boolean r12 = r12 instanceof android.widget.ListView
            if (r12 == 0) goto L_0x0084
            r12 = 1
            goto L_0x0085
        L_0x0084:
            r12 = 0
        L_0x0085:
            if (r12 != 0) goto L_0x00fc
            int r12 = r10.getId()
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r13 = r1.viewValues
            java.lang.Object r13 = r13.get(r10)
            if (r13 == 0) goto L_0x009c
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r13 = r1.viewValues
            java.lang.Object r13 = r13.get(r10)
        L_0x0099:
            android.support.transition.TransitionValues r13 = (android.support.transition.TransitionValues) r13
            goto L_0x00a3
        L_0x009c:
            android.util.SparseArray<android.support.transition.TransitionValues> r13 = r1.idValues
            java.lang.Object r13 = r13.get(r12)
            goto L_0x0099
        L_0x00a3:
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r14 = r2.viewValues
            java.lang.Object r14 = r14.get(r10)
            if (r14 == 0) goto L_0x00b9
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r11 = r2.viewValues
            java.lang.Object r11 = r11.get(r10)
            android.support.transition.TransitionValues r11 = (android.support.transition.TransitionValues) r11
            r3.remove(r10)
        L_0x00b6:
            r17 = r9
            goto L_0x00ee
        L_0x00b9:
            r14 = -1
            if (r12 == r14) goto L_0x00b6
            android.util.SparseArray<android.support.transition.TransitionValues> r14 = r2.idValues
            java.lang.Object r14 = r14.get(r12)
            android.support.transition.TransitionValues r14 = (android.support.transition.TransitionValues) r14
            java.util.Set r15 = r3.keySet()
            java.util.Iterator r15 = r15.iterator()
        L_0x00cc:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L_0x00e6
            java.lang.Object r16 = r15.next()
            r5 = r16
            android.view.View r5 = (android.view.View) r5
            r17 = r9
            int r9 = r5.getId()
            if (r9 != r12) goto L_0x00e3
            r11 = r5
        L_0x00e3:
            r9 = r17
            goto L_0x00cc
        L_0x00e6:
            r17 = r9
            if (r11 == 0) goto L_0x00ed
            r3.remove(r11)
        L_0x00ed:
            r11 = r14
        L_0x00ee:
            r4.remove(r12)
            long r14 = (long) r12
            boolean r5 = r0.isValidTarget(r10, r14)
            if (r5 == 0) goto L_0x0127
            r7.add(r13)
            goto L_0x0124
        L_0x00fc:
            r17 = r9
            android.view.ViewParent r5 = r10.getParent()
            android.widget.ListView r5 = (android.widget.ListView) r5
            android.widget.ListAdapter r9 = r5.getAdapter()
            boolean r9 = r9.hasStableIds()
            if (r9 == 0) goto L_0x0127
            int r9 = r5.getPositionForView(r10)
            long r9 = r5.getItemIdAtPosition(r9)
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r5 = r1.itemIdValues
            java.lang.Object r5 = r5.get(r9)
            android.support.transition.TransitionValues r5 = (android.support.transition.TransitionValues) r5
            r6.remove(r9)
            r7.add(r5)
        L_0x0124:
            r8.add(r11)
        L_0x0127:
            r9 = r17
            goto L_0x006d
        L_0x012b:
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r5 = r1.itemIdValues
            int r5 = r5.size()
            r9 = 0
        L_0x0132:
            if (r9 >= r5) goto L_0x015c
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r10 = r1.itemIdValues
            long r12 = r10.keyAt(r9)
            boolean r10 = r0.isValidTarget(r11, r12)
            if (r10 == 0) goto L_0x0159
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r10 = r1.itemIdValues
            java.lang.Object r10 = r10.get(r12)
            android.support.transition.TransitionValues r10 = (android.support.transition.TransitionValues) r10
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r14 = r2.itemIdValues
            java.lang.Object r14 = r14.get(r12)
            android.support.transition.TransitionValues r14 = (android.support.transition.TransitionValues) r14
            r6.remove(r12)
            r7.add(r10)
            r8.add(r14)
        L_0x0159:
            int r9 = r9 + 1
            goto L_0x0132
        L_0x015c:
            java.util.Set r5 = r3.keySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x0164:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L_0x01a3
            java.lang.Object r9 = r5.next()
            android.view.View r9 = (android.view.View) r9
            int r10 = r9.getId()
            long r12 = (long) r10
            boolean r12 = r0.isValidTarget(r9, r12)
            if (r12 == 0) goto L_0x0164
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r12 = r1.viewValues
            java.lang.Object r12 = r12.get(r9)
            if (r12 == 0) goto L_0x018c
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r12 = r1.viewValues
            java.lang.Object r12 = r12.get(r9)
        L_0x0189:
            android.support.transition.TransitionValues r12 = (android.support.transition.TransitionValues) r12
            goto L_0x0193
        L_0x018c:
            android.util.SparseArray<android.support.transition.TransitionValues> r12 = r1.idValues
            java.lang.Object r12 = r12.get(r10)
            goto L_0x0189
        L_0x0193:
            java.lang.Object r9 = r3.get(r9)
            android.support.transition.TransitionValues r9 = (android.support.transition.TransitionValues) r9
            r4.remove(r10)
            r7.add(r12)
            r8.add(r9)
            goto L_0x0164
        L_0x01a3:
            int r3 = r4.size()
            r5 = 0
        L_0x01a8:
            if (r5 >= r3) goto L_0x01cc
            int r9 = r4.keyAt(r5)
            long r12 = (long) r9
            boolean r10 = r0.isValidTarget(r11, r12)
            if (r10 == 0) goto L_0x01c9
            android.util.SparseArray<android.support.transition.TransitionValues> r10 = r1.idValues
            java.lang.Object r10 = r10.get(r9)
            android.support.transition.TransitionValues r10 = (android.support.transition.TransitionValues) r10
            java.lang.Object r9 = r4.get(r9)
            android.support.transition.TransitionValues r9 = (android.support.transition.TransitionValues) r9
            r7.add(r10)
            r8.add(r9)
        L_0x01c9:
            int r5 = r5 + 1
            goto L_0x01a8
        L_0x01cc:
            int r3 = r6.size()
            r4 = 0
        L_0x01d1:
            if (r4 >= r3) goto L_0x01ee
            long r9 = r6.keyAt(r4)
            android.support.v4.util.LongSparseArray<android.support.transition.TransitionValues> r5 = r1.itemIdValues
            java.lang.Object r5 = r5.get(r9)
            android.support.transition.TransitionValues r5 = (android.support.transition.TransitionValues) r5
            java.lang.Object r9 = r6.get(r9)
            android.support.transition.TransitionValues r9 = (android.support.transition.TransitionValues) r9
            r7.add(r5)
            r8.add(r9)
            int r4 = r4 + 1
            goto L_0x01d1
        L_0x01ee:
            android.support.v4.util.ArrayMap r1 = getRunningAnimators()
            r3 = 0
        L_0x01f3:
            int r4 = r7.size()
            if (r3 >= r4) goto L_0x02b9
            java.lang.Object r4 = r7.get(r3)
            android.support.transition.TransitionValues r4 = (android.support.transition.TransitionValues) r4
            java.lang.Object r5 = r8.get(r3)
            android.support.transition.TransitionValues r5 = (android.support.transition.TransitionValues) r5
            if (r4 != 0) goto L_0x020e
            if (r5 == 0) goto L_0x020a
            goto L_0x020e
        L_0x020a:
            r6 = r20
            goto L_0x02b2
        L_0x020e:
            if (r4 == 0) goto L_0x0216
            boolean r6 = r4.equals(r5)
            if (r6 != 0) goto L_0x020a
        L_0x0216:
            r6 = r20
            android.animation.Animator r9 = r0.createAnimator(r6, r4, r5)
            if (r9 == 0) goto L_0x02b2
            if (r5 == 0) goto L_0x0298
            android.view.View r4 = r5.view
            java.lang.String[] r5 = r19.getTransitionProperties()
            if (r4 == 0) goto L_0x029a
            if (r5 == 0) goto L_0x029a
            int r10 = r5.length
            if (r10 <= 0) goto L_0x029a
            android.support.transition.TransitionValues r10 = new android.support.transition.TransitionValues
            r10.<init>()
            r10.view = r4
            android.support.v4.util.ArrayMap<android.view.View, android.support.transition.TransitionValues> r12 = r2.viewValues
            java.lang.Object r12 = r12.get(r4)
            android.support.transition.TransitionValues r12 = (android.support.transition.TransitionValues) r12
            if (r12 == 0) goto L_0x0257
            r13 = 0
        L_0x023f:
            int r14 = r5.length
            if (r13 >= r14) goto L_0x0257
            java.util.Map<java.lang.String, java.lang.Object> r14 = r10.values
            r15 = r5[r13]
            java.util.Map<java.lang.String, java.lang.Object> r11 = r12.values
            r2 = r5[r13]
            java.lang.Object r2 = r11.get(r2)
            r14.put(r15, r2)
            int r13 = r13 + 1
            r2 = r22
            r11 = 0
            goto L_0x023f
        L_0x0257:
            int r2 = r1.size()
            r5 = 0
        L_0x025c:
            if (r5 >= r2) goto L_0x0296
            java.lang.Object r11 = r1.keyAt(r5)
            android.animation.Animator r11 = (android.animation.Animator) r11
            java.lang.Object r11 = r1.get(r11)
            android.support.transition.TransitionPort$AnimationInfo r11 = (android.support.transition.TransitionPort.AnimationInfo) r11
            android.support.transition.TransitionValues r12 = r11.values
            if (r12 == 0) goto L_0x0293
            android.view.View r12 = r11.view
            if (r12 != r4) goto L_0x0293
            java.lang.String r12 = r11.name
            if (r12 != 0) goto L_0x027c
            java.lang.String r12 = r19.getName()
            if (r12 == 0) goto L_0x0288
        L_0x027c:
            java.lang.String r12 = r11.name
            java.lang.String r13 = r19.getName()
            boolean r12 = r12.equals(r13)
            if (r12 == 0) goto L_0x0293
        L_0x0288:
            android.support.transition.TransitionValues r11 = r11.values
            boolean r11 = r11.equals(r10)
            if (r11 == 0) goto L_0x0293
            r11 = r10
            r9 = 0
            goto L_0x029b
        L_0x0293:
            int r5 = r5 + 1
            goto L_0x025c
        L_0x0296:
            r11 = r10
            goto L_0x029b
        L_0x0298:
            android.view.View r4 = r4.view
        L_0x029a:
            r11 = 0
        L_0x029b:
            if (r9 == 0) goto L_0x02b2
            android.support.transition.TransitionPort$AnimationInfo r2 = new android.support.transition.TransitionPort$AnimationInfo
            java.lang.String r5 = r19.getName()
            android.support.transition.WindowIdPort r10 = android.support.transition.WindowIdPort.getWindowId(r20)
            r2.<init>(r4, r5, r10, r11)
            r1.put(r9, r2)
            java.util.ArrayList<android.animation.Animator> r2 = r0.mAnimators
            r2.add(r9)
        L_0x02b2:
            int r3 = r3 + 1
            r2 = r22
            r11 = 0
            goto L_0x01f3
        L_0x02b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.transition.TransitionPort.createAnimators(android.view.ViewGroup, android.support.transition.TransitionValuesMaps, android.support.transition.TransitionValuesMaps):void");
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void end() {
        this.mNumInstances--;
        if (this.mNumInstances == 0) {
            if (this.mListeners != null && this.mListeners.size() > 0) {
                ArrayList arrayList = (ArrayList) this.mListeners.clone();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((TransitionListener) arrayList.get(i)).onTransitionEnd(this);
                }
            }
            for (int i2 = 0; i2 < this.mStartValues.itemIdValues.size(); i2++) {
                View view = this.mStartValues.itemIdValues.valueAt(i2).view;
            }
            for (int i3 = 0; i3 < this.mEndValues.itemIdValues.size(); i3++) {
                View view2 = this.mEndValues.itemIdValues.valueAt(i3).view;
            }
            this.mEnded = true;
        }
    }

    public TransitionPort excludeChildren(int i, boolean z) {
        this.mTargetIdChildExcludes = excludeId(this.mTargetIdChildExcludes, i, z);
        return this;
    }

    public TransitionPort excludeChildren(View view, boolean z) {
        this.mTargetChildExcludes = excludeView(this.mTargetChildExcludes, view, z);
        return this;
    }

    public TransitionPort excludeChildren(Class cls, boolean z) {
        this.mTargetTypeChildExcludes = excludeType(this.mTargetTypeChildExcludes, cls, z);
        return this;
    }

    public TransitionPort excludeTarget(int i, boolean z) {
        this.mTargetIdExcludes = excludeId(this.mTargetIdExcludes, i, z);
        return this;
    }

    public TransitionPort excludeTarget(View view, boolean z) {
        this.mTargetExcludes = excludeView(this.mTargetExcludes, view, z);
        return this;
    }

    public TransitionPort excludeTarget(Class cls, boolean z) {
        this.mTargetTypeExcludes = excludeType(this.mTargetTypeExcludes, cls, z);
        return this;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }

    public String getName() {
        return this.mName;
    }

    public long getStartDelay() {
        return this.mStartDelay;
    }

    public List<Integer> getTargetIds() {
        return this.mTargetIds;
    }

    public List<View> getTargets() {
        return this.mTargets;
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public TransitionValues getTransitionValues(View view, boolean z) {
        if (this.mParent != null) {
            return this.mParent.getTransitionValues(view, z);
        }
        TransitionValuesMaps transitionValuesMaps = z ? this.mStartValues : this.mEndValues;
        TransitionValues transitionValues = transitionValuesMaps.viewValues.get(view);
        if (transitionValues != null) {
            return transitionValues;
        }
        int id = view.getId();
        if (id >= 0) {
            transitionValues = transitionValuesMaps.idValues.get(id);
        }
        if (transitionValues != null || !(view.getParent() instanceof ListView)) {
            return transitionValues;
        }
        ListView listView = (ListView) view.getParent();
        return transitionValuesMaps.itemIdValues.get(listView.getItemIdAtPosition(listView.getPositionForView(view)));
    }

    /* access modifiers changed from: package-private */
    public boolean isValidTarget(View view, long j) {
        if (this.mTargetIdExcludes != null && this.mTargetIdExcludes.contains(Integer.valueOf((int) j))) {
            return false;
        }
        if (this.mTargetExcludes != null && this.mTargetExcludes.contains(view)) {
            return false;
        }
        if (!(this.mTargetTypeExcludes == null || view == null)) {
            int size = this.mTargetTypeExcludes.size();
            for (int i = 0; i < size; i++) {
                if (this.mTargetTypeExcludes.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.mTargetIds.size() == 0 && this.mTargets.size() == 0) {
            return true;
        }
        if (this.mTargetIds.size() > 0) {
            for (int i2 = 0; i2 < this.mTargetIds.size(); i2++) {
                if (((long) this.mTargetIds.get(i2).intValue()) == j) {
                    return true;
                }
            }
        }
        if (view != null && this.mTargets.size() > 0) {
            for (int i3 = 0; i3 < this.mTargets.size(); i3++) {
                if (this.mTargets.get(i3) == view) {
                    return true;
                }
            }
        }
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void pause(View view) {
        if (!this.mEnded) {
            ArrayMap<Animator, AnimationInfo> runningAnimators = getRunningAnimators();
            int size = runningAnimators.size();
            WindowIdPort windowId = WindowIdPort.getWindowId(view);
            for (int i = size - 1; i >= 0; i--) {
                AnimationInfo valueAt = runningAnimators.valueAt(i);
                if (valueAt.view != null && windowId.equals(valueAt.windowId)) {
                    runningAnimators.keyAt(i).cancel();
                }
            }
            if (this.mListeners != null && this.mListeners.size() > 0) {
                ArrayList arrayList = (ArrayList) this.mListeners.clone();
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((TransitionListener) arrayList.get(i2)).onTransitionPause(this);
                }
            }
            this.mPaused = true;
        }
    }

    /* access modifiers changed from: package-private */
    public void playTransition(ViewGroup viewGroup) {
        AnimationInfo animationInfo;
        ArrayMap<Animator, AnimationInfo> runningAnimators = getRunningAnimators();
        for (int size = runningAnimators.size() - 1; size >= 0; size--) {
            Animator keyAt = runningAnimators.keyAt(size);
            if (!(keyAt == null || (animationInfo = runningAnimators.get(keyAt)) == null || animationInfo.view == null || animationInfo.view.getContext() != viewGroup.getContext())) {
                boolean z = false;
                TransitionValues transitionValues = animationInfo.values;
                View view = animationInfo.view;
                TransitionValues transitionValues2 = this.mEndValues.viewValues != null ? this.mEndValues.viewValues.get(view) : null;
                if (transitionValues2 == null) {
                    transitionValues2 = this.mEndValues.idValues.get(view.getId());
                }
                if (transitionValues != null && transitionValues2 != null) {
                    Iterator<String> it = transitionValues.values.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String next = it.next();
                        Object obj = transitionValues.values.get(next);
                        Object obj2 = transitionValues2.values.get(next);
                        if (obj != null && obj2 != null && !obj.equals(obj2)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    if (keyAt.isRunning() || keyAt.isStarted()) {
                        keyAt.cancel();
                    } else {
                        runningAnimators.remove(keyAt);
                    }
                }
            }
        }
        createAnimators(viewGroup, this.mStartValues, this.mEndValues);
        runAnimators();
    }

    public TransitionPort removeListener(TransitionListener transitionListener) {
        if (this.mListeners == null) {
            return this;
        }
        this.mListeners.remove(transitionListener);
        if (this.mListeners.size() == 0) {
            this.mListeners = null;
        }
        return this;
    }

    public TransitionPort removeTarget(int i) {
        if (i > 0) {
            this.mTargetIds.remove(Integer.valueOf(i));
        }
        return this;
    }

    public TransitionPort removeTarget(View view) {
        if (view != null) {
            this.mTargets.remove(view);
        }
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void resume(View view) {
        if (this.mPaused) {
            if (!this.mEnded) {
                ArrayMap<Animator, AnimationInfo> runningAnimators = getRunningAnimators();
                int size = runningAnimators.size();
                WindowIdPort windowId = WindowIdPort.getWindowId(view);
                for (int i = size - 1; i >= 0; i--) {
                    AnimationInfo valueAt = runningAnimators.valueAt(i);
                    if (valueAt.view != null && windowId.equals(valueAt.windowId)) {
                        runningAnimators.keyAt(i).end();
                    }
                }
                if (this.mListeners != null && this.mListeners.size() > 0) {
                    ArrayList arrayList = (ArrayList) this.mListeners.clone();
                    int size2 = arrayList.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((TransitionListener) arrayList.get(i2)).onTransitionResume(this);
                    }
                }
            }
            this.mPaused = false;
        }
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void runAnimators() {
        start();
        ArrayMap<Animator, AnimationInfo> runningAnimators = getRunningAnimators();
        Iterator<Animator> it = this.mAnimators.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (runningAnimators.containsKey(next)) {
                start();
                runAnimator(next, runningAnimators);
            }
        }
        this.mAnimators.clear();
        end();
    }

    /* access modifiers changed from: package-private */
    public void setCanRemoveViews(boolean z) {
        this.mCanRemoveViews = z;
    }

    public TransitionPort setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public TransitionPort setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
        return this;
    }

    /* access modifiers changed from: package-private */
    public TransitionPort setSceneRoot(ViewGroup viewGroup) {
        this.mSceneRoot = viewGroup;
        return this;
    }

    public TransitionPort setStartDelay(long j) {
        this.mStartDelay = j;
        return this;
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void start() {
        if (this.mNumInstances == 0) {
            if (this.mListeners != null && this.mListeners.size() > 0) {
                ArrayList arrayList = (ArrayList) this.mListeners.clone();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((TransitionListener) arrayList.get(i)).onTransitionStart(this);
                }
            }
            this.mEnded = false;
        }
        this.mNumInstances++;
    }

    public String toString() {
        return toString("");
    }

    /* access modifiers changed from: package-private */
    public String toString(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.mDuration != -1) {
            str2 = str2 + "dur(" + this.mDuration + ") ";
        }
        if (this.mStartDelay != -1) {
            str2 = str2 + "dly(" + this.mStartDelay + ") ";
        }
        if (this.mInterpolator != null) {
            str2 = str2 + "interp(" + this.mInterpolator + ") ";
        }
        if (this.mTargetIds.size() <= 0 && this.mTargets.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.mTargetIds.size() > 0) {
            String str4 = str3;
            for (int i = 0; i < this.mTargetIds.size(); i++) {
                if (i > 0) {
                    str4 = str4 + ", ";
                }
                str4 = str4 + this.mTargetIds.get(i);
            }
            str3 = str4;
        }
        if (this.mTargets.size() > 0) {
            for (int i2 = 0; i2 < this.mTargets.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.mTargets.get(i2);
            }
        }
        return str3 + ")";
    }
}
