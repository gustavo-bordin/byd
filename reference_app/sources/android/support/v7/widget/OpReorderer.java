package android.support.v7.widget;

import android.support.v7.widget.AdapterHelper;
import java.util.List;

class OpReorderer {
    final Callback mCallback;

    interface Callback {
        AdapterHelper.UpdateOp obtainUpdateOp(int i, int i2, int i3, Object obj);

        void recycleUpdateOp(AdapterHelper.UpdateOp updateOp);
    }

    public OpReorderer(Callback callback) {
        this.mCallback = callback;
    }

    private int getLastMoveOutOfOrder(List<AdapterHelper.UpdateOp> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).cmd != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    private void swapMoveAdd(List<AdapterHelper.UpdateOp> list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        int i3 = updateOp.itemCount < updateOp2.positionStart ? -1 : 0;
        if (updateOp.positionStart < updateOp2.positionStart) {
            i3++;
        }
        if (updateOp2.positionStart <= updateOp.positionStart) {
            updateOp.positionStart += updateOp2.itemCount;
        }
        if (updateOp2.positionStart <= updateOp.itemCount) {
            updateOp.itemCount += updateOp2.itemCount;
        }
        updateOp2.positionStart += i3;
        list.set(i, updateOp2);
        list.set(i2, updateOp);
    }

    private void swapMoveOp(List<AdapterHelper.UpdateOp> list, int i, int i2) {
        AdapterHelper.UpdateOp updateOp = list.get(i);
        AdapterHelper.UpdateOp updateOp2 = list.get(i2);
        int i3 = updateOp2.cmd;
        if (i3 != 4) {
            switch (i3) {
                case 1:
                    swapMoveAdd(list, i, updateOp, i2, updateOp2);
                    return;
                case 2:
                    swapMoveRemove(list, i, updateOp, i2, updateOp2);
                    return;
                default:
                    return;
            }
        } else {
            swapMoveUpdate(list, i, updateOp, i2, updateOp2);
        }
    }

    /* access modifiers changed from: package-private */
    public void reorderOps(List<AdapterHelper.UpdateOp> list) {
        while (true) {
            int lastMoveOutOfOrder = getLastMoveOutOfOrder(list);
            if (lastMoveOutOfOrder != -1) {
                swapMoveOp(list, lastMoveOutOfOrder, lastMoveOutOfOrder + 1);
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c7, code lost:
        if (r11.itemCount > r13.positionStart) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fe, code lost:
        if (r11.itemCount >= r13.positionStart) goto L_0x00c9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void swapMoveRemove(java.util.List<android.support.v7.widget.AdapterHelper.UpdateOp> r9, int r10, android.support.v7.widget.AdapterHelper.UpdateOp r11, int r12, android.support.v7.widget.AdapterHelper.UpdateOp r13) {
        /*
            r8 = this;
            int r0 = r11.positionStart
            int r1 = r11.itemCount
            r2 = 0
            r3 = 1
            if (r0 >= r1) goto L_0x001c
            int r0 = r13.positionStart
            int r1 = r11.positionStart
            if (r0 != r1) goto L_0x001a
            int r0 = r13.itemCount
            int r1 = r11.itemCount
            int r4 = r11.positionStart
            int r1 = r1 - r4
            if (r0 != r1) goto L_0x001a
            r0 = r2
            r2 = r3
            goto L_0x0030
        L_0x001a:
            r0 = r2
            goto L_0x0030
        L_0x001c:
            int r0 = r13.positionStart
            int r1 = r11.itemCount
            int r1 = r1 + r3
            if (r0 != r1) goto L_0x002f
            int r0 = r13.itemCount
            int r1 = r11.positionStart
            int r4 = r11.itemCount
            int r1 = r1 - r4
            if (r0 != r1) goto L_0x002f
            r0 = r3
            r2 = r0
            goto L_0x0030
        L_0x002f:
            r0 = r3
        L_0x0030:
            int r1 = r11.itemCount
            int r4 = r13.positionStart
            r5 = 2
            if (r1 >= r4) goto L_0x003d
            int r1 = r13.positionStart
            int r1 = r1 - r3
            r13.positionStart = r1
            goto L_0x005c
        L_0x003d:
            int r1 = r11.itemCount
            int r4 = r13.positionStart
            int r6 = r13.itemCount
            int r4 = r4 + r6
            if (r1 >= r4) goto L_0x005c
            int r10 = r13.itemCount
            int r10 = r10 - r3
            r13.itemCount = r10
            r11.cmd = r5
            r11.itemCount = r3
            int r10 = r13.itemCount
            if (r10 != 0) goto L_0x005b
            r9.remove(r12)
            android.support.v7.widget.OpReorderer$Callback r8 = r8.mCallback
            r8.recycleUpdateOp(r13)
        L_0x005b:
            return
        L_0x005c:
            int r1 = r11.positionStart
            int r4 = r13.positionStart
            r6 = 0
            if (r1 > r4) goto L_0x0069
            int r1 = r13.positionStart
            int r1 = r1 + r3
            r13.positionStart = r1
            goto L_0x008a
        L_0x0069:
            int r1 = r11.positionStart
            int r4 = r13.positionStart
            int r7 = r13.itemCount
            int r4 = r4 + r7
            if (r1 >= r4) goto L_0x008a
            int r1 = r13.positionStart
            int r4 = r13.itemCount
            int r1 = r1 + r4
            int r4 = r11.positionStart
            int r1 = r1 - r4
            android.support.v7.widget.OpReorderer$Callback r4 = r8.mCallback
            int r7 = r11.positionStart
            int r7 = r7 + r3
            android.support.v7.widget.AdapterHelper$UpdateOp r6 = r4.obtainUpdateOp(r5, r7, r1, r6)
            int r1 = r11.positionStart
            int r3 = r13.positionStart
            int r1 = r1 - r3
            r13.itemCount = r1
        L_0x008a:
            if (r2 == 0) goto L_0x0098
            r9.set(r10, r13)
            r9.remove(r12)
            android.support.v7.widget.OpReorderer$Callback r8 = r8.mCallback
            r8.recycleUpdateOp(r11)
            return
        L_0x0098:
            if (r0 == 0) goto L_0x00d1
            if (r6 == 0) goto L_0x00b6
            int r8 = r11.positionStart
            int r0 = r6.positionStart
            if (r8 <= r0) goto L_0x00a9
            int r8 = r11.positionStart
            int r0 = r6.itemCount
            int r8 = r8 - r0
            r11.positionStart = r8
        L_0x00a9:
            int r8 = r11.itemCount
            int r0 = r6.positionStart
            if (r8 <= r0) goto L_0x00b6
            int r8 = r11.itemCount
            int r0 = r6.itemCount
            int r8 = r8 - r0
            r11.itemCount = r8
        L_0x00b6:
            int r8 = r11.positionStart
            int r0 = r13.positionStart
            if (r8 <= r0) goto L_0x00c3
            int r8 = r11.positionStart
            int r0 = r13.itemCount
            int r8 = r8 - r0
            r11.positionStart = r8
        L_0x00c3:
            int r8 = r11.itemCount
            int r0 = r13.positionStart
            if (r8 <= r0) goto L_0x0101
        L_0x00c9:
            int r8 = r11.itemCount
            int r0 = r13.itemCount
            int r8 = r8 - r0
            r11.itemCount = r8
            goto L_0x0101
        L_0x00d1:
            if (r6 == 0) goto L_0x00ed
            int r8 = r11.positionStart
            int r0 = r6.positionStart
            if (r8 < r0) goto L_0x00e0
            int r8 = r11.positionStart
            int r0 = r6.itemCount
            int r8 = r8 - r0
            r11.positionStart = r8
        L_0x00e0:
            int r8 = r11.itemCount
            int r0 = r6.positionStart
            if (r8 < r0) goto L_0x00ed
            int r8 = r11.itemCount
            int r0 = r6.itemCount
            int r8 = r8 - r0
            r11.itemCount = r8
        L_0x00ed:
            int r8 = r11.positionStart
            int r0 = r13.positionStart
            if (r8 < r0) goto L_0x00fa
            int r8 = r11.positionStart
            int r0 = r13.itemCount
            int r8 = r8 - r0
            r11.positionStart = r8
        L_0x00fa:
            int r8 = r11.itemCount
            int r0 = r13.positionStart
            if (r8 < r0) goto L_0x0101
            goto L_0x00c9
        L_0x0101:
            r9.set(r10, r13)
            int r8 = r11.positionStart
            int r13 = r11.itemCount
            if (r8 == r13) goto L_0x010e
            r9.set(r12, r11)
            goto L_0x0111
        L_0x010e:
            r9.remove(r12)
        L_0x0111:
            if (r6 == 0) goto L_0x0116
            r9.add(r10, r6)
        L_0x0116:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v7.widget.OpReorderer.swapMoveRemove(java.util.List, int, android.support.v7.widget.AdapterHelper$UpdateOp, int, android.support.v7.widget.AdapterHelper$UpdateOp):void");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void swapMoveUpdate(java.util.List<android.support.v7.widget.AdapterHelper.UpdateOp> r8, int r9, android.support.v7.widget.AdapterHelper.UpdateOp r10, int r11, android.support.v7.widget.AdapterHelper.UpdateOp r12) {
        /*
            r7 = this;
            int r0 = r10.itemCount
            int r1 = r12.positionStart
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto L_0x000f
            int r0 = r12.positionStart
            int r0 = r0 - r4
            r12.positionStart = r0
            goto L_0x0028
        L_0x000f:
            int r0 = r10.itemCount
            int r1 = r12.positionStart
            int r5 = r12.itemCount
            int r1 = r1 + r5
            if (r0 >= r1) goto L_0x0028
            int r0 = r12.itemCount
            int r0 = r0 - r4
            r12.itemCount = r0
            android.support.v7.widget.OpReorderer$Callback r0 = r7.mCallback
            int r1 = r10.positionStart
            java.lang.Object r5 = r12.payload
            android.support.v7.widget.AdapterHelper$UpdateOp r0 = r0.obtainUpdateOp(r2, r1, r4, r5)
            goto L_0x0029
        L_0x0028:
            r0 = r3
        L_0x0029:
            int r1 = r10.positionStart
            int r5 = r12.positionStart
            if (r1 > r5) goto L_0x0035
            int r1 = r12.positionStart
            int r1 = r1 + r4
            r12.positionStart = r1
            goto L_0x0056
        L_0x0035:
            int r1 = r10.positionStart
            int r5 = r12.positionStart
            int r6 = r12.itemCount
            int r5 = r5 + r6
            if (r1 >= r5) goto L_0x0056
            int r1 = r12.positionStart
            int r3 = r12.itemCount
            int r1 = r1 + r3
            int r3 = r10.positionStart
            int r1 = r1 - r3
            android.support.v7.widget.OpReorderer$Callback r3 = r7.mCallback
            int r5 = r10.positionStart
            int r5 = r5 + r4
            java.lang.Object r4 = r12.payload
            android.support.v7.widget.AdapterHelper$UpdateOp r3 = r3.obtainUpdateOp(r2, r5, r1, r4)
            int r2 = r12.itemCount
            int r2 = r2 - r1
            r12.itemCount = r2
        L_0x0056:
            r8.set(r11, r10)
            int r10 = r12.itemCount
            if (r10 <= 0) goto L_0x0061
            r8.set(r9, r12)
            goto L_0x0069
        L_0x0061:
            r8.remove(r9)
            android.support.v7.widget.OpReorderer$Callback r7 = r7.mCallback
            r7.recycleUpdateOp(r12)
        L_0x0069:
            if (r0 == 0) goto L_0x006e
            r8.add(r9, r0)
        L_0x006e:
            if (r3 == 0) goto L_0x0073
            r8.add(r9, r3)
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v7.widget.OpReorderer.swapMoveUpdate(java.util.List, int, android.support.v7.widget.AdapterHelper$UpdateOp, int, android.support.v7.widget.AdapterHelper$UpdateOp):void");
    }
}
