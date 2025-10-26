package com.google.zxing.common.detector;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

@Deprecated
public final class MonochromeRectangleDetector {
    private static final int MAX_MODULES = 32;
    private final BitMatrix image;

    public MonochromeRectangleDetector(BitMatrix bitMatrix) {
        this.image = bitMatrix;
    }

    private int[] blackWhiteRange(int i, int i2, int i3, int i4, boolean z) {
        int i5 = (i3 + i4) / 2;
        int i6 = i5;
        while (i6 >= i3) {
            if (!z ? !this.image.get(i, i6) : !this.image.get(i6, i)) {
                int i7 = i6;
                while (true) {
                    i7--;
                    if (i7 < i3) {
                        break;
                    } else if (z) {
                        if (this.image.get(i7, i)) {
                            break;
                        }
                    } else if (this.image.get(i, i7)) {
                        break;
                    }
                }
                int i8 = i6 - i7;
                if (i7 < i3 || i8 > i2) {
                    break;
                }
                i6 = i7;
            } else {
                i6--;
            }
        }
        int i9 = i6 + 1;
        while (i5 < i4) {
            if (!z ? !this.image.get(i, i5) : !this.image.get(i5, i)) {
                int i10 = i5;
                while (true) {
                    i10++;
                    if (i10 >= i4) {
                        break;
                    } else if (z) {
                        if (this.image.get(i10, i)) {
                            break;
                        }
                    } else if (this.image.get(i, i10)) {
                        break;
                    }
                }
                int i11 = i10 - i5;
                if (i10 >= i4 || i11 > i2) {
                    break;
                }
                i5 = i10;
            } else {
                i5++;
            }
        }
        int i12 = i5 - 1;
        if (i12 <= i9) {
            return null;
        }
        return new int[]{i9, i12};
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0010: MOVE  (r14v0 int) = (r20v0 int)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    private com.google.zxing.ResultPoint findCornerFromCenter(int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25) {
        /*
            r16 = this;
            r0 = r17
            r2 = r21
            r3 = 0
            r11 = r0
            r10 = r2
            r12 = r3
            r3 = r24
        L_0x000a:
            if (r10 >= r3) goto L_0x009b
            r13 = r23
            if (r10 < r13) goto L_0x009b
            r14 = r20
            if (r11 >= r14) goto L_0x009b
            r9 = r19
            if (r11 < r9) goto L_0x009b
            if (r18 != 0) goto L_0x0028
            r15 = 1
            r4 = r16
            r5 = r10
            r6 = r25
            r7 = r9
            r8 = r14
            r9 = r15
        L_0x0023:
            int[] r4 = r4.blackWhiteRange(r5, r6, r7, r8, r9)
            goto L_0x0031
        L_0x0028:
            r9 = 0
            r4 = r16
            r5 = r11
            r6 = r25
            r7 = r13
            r8 = r3
            goto L_0x0023
        L_0x0031:
            if (r4 != 0) goto L_0x0094
            if (r12 != 0) goto L_0x003a
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        L_0x003a:
            r3 = 1
            r4 = 0
            if (r18 != 0) goto L_0x0069
            int r10 = r10 - r22
            r1 = r12[r4]
            if (r1 >= r0) goto L_0x005f
            r1 = r12[r3]
            if (r1 <= r0) goto L_0x0055
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            if (r22 <= 0) goto L_0x004d
            r3 = r4
        L_0x004d:
            r1 = r12[r3]
            float r1 = (float) r1
            float r2 = (float) r10
            r0.<init>(r1, r2)
            return r0
        L_0x0055:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            r1 = r12[r4]
            float r1 = (float) r1
            float r2 = (float) r10
            r0.<init>(r1, r2)
            return r0
        L_0x005f:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            r1 = r12[r3]
            float r1 = (float) r1
            float r2 = (float) r10
            r0.<init>(r1, r2)
            return r0
        L_0x0069:
            int r11 = r11 - r18
            r0 = r12[r4]
            if (r0 >= r2) goto L_0x008a
            r0 = r12[r3]
            if (r0 <= r2) goto L_0x0080
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r2 = (float) r11
            if (r18 >= 0) goto L_0x0079
            r3 = r4
        L_0x0079:
            r1 = r12[r3]
            float r1 = (float) r1
            r0.<init>(r2, r1)
            return r0
        L_0x0080:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r1 = (float) r11
            r2 = r12[r4]
            float r2 = (float) r2
            r0.<init>(r1, r2)
            return r0
        L_0x008a:
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            float r1 = (float) r11
            r2 = r12[r3]
            float r2 = (float) r2
            r0.<init>(r1, r2)
            return r0
        L_0x0094:
            int r10 = r10 + r22
            int r11 = r11 + r18
            r12 = r4
            goto L_0x000a
        L_0x009b:
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.detector.MonochromeRectangleDetector.findCornerFromCenter(int, int, int, int, int, int, int, int, int):com.google.zxing.ResultPoint");
    }

    public ResultPoint[] detect() {
        int height = this.image.getHeight();
        int width = this.image.getWidth();
        int i = height / 2;
        int i2 = width / 2;
        int max = Math.max(1, height / 256);
        int i3 = -max;
        int i4 = i2 / 2;
        int i5 = i2;
        int i6 = width;
        int i7 = i;
        int i8 = i3;
        int i9 = height;
        int i10 = max;
        int max2 = Math.max(1, width / 256);
        int i11 = i / 2;
        int y = ((int) findCornerFromCenter(i5, 0, 0, i6, i7, i3, 0, i9, i4).getY()) - 1;
        int i12 = max2;
        ResultPoint findCornerFromCenter = findCornerFromCenter(i5, -max2, 0, i6, i7, 0, y, i9, i11);
        int x = ((int) findCornerFromCenter.getX()) - 1;
        ResultPoint resultPoint = findCornerFromCenter;
        ResultPoint findCornerFromCenter2 = findCornerFromCenter(i5, i12, x, i6, i7, 0, y, i9, i11);
        int x2 = ((int) findCornerFromCenter2.getX()) + 1;
        ResultPoint resultPoint2 = findCornerFromCenter2;
        ResultPoint findCornerFromCenter3 = findCornerFromCenter(i5, 0, x, x2, i7, i10, y, i9, i4);
        return new ResultPoint[]{findCornerFromCenter(i5, 0, x, x2, i7, i8, y, ((int) findCornerFromCenter3.getY()) + 1, i2 / 4), resultPoint, resultPoint2, findCornerFromCenter3};
    }
}
