package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public final class Code128Reader extends OneDReader {
    private static final int CODE_CODE_A = 101;
    private static final int CODE_CODE_B = 100;
    private static final int CODE_CODE_C = 99;
    private static final int CODE_FNC_1 = 102;
    private static final int CODE_FNC_2 = 97;
    private static final int CODE_FNC_3 = 96;
    private static final int CODE_FNC_4_A = 101;
    private static final int CODE_FNC_4_B = 100;
    static final int[][] CODE_PATTERNS = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};
    private static final int CODE_SHIFT = 98;
    private static final int CODE_START_A = 103;
    private static final int CODE_START_B = 104;
    private static final int CODE_START_C = 105;
    private static final int CODE_STOP = 106;
    private static final float MAX_AVG_VARIANCE = 0.25f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.7f;

    private static int decodeCode(BitArray bitArray, int[] iArr, int i) {
        recordPattern(bitArray, i, iArr);
        float f = MAX_AVG_VARIANCE;
        int i2 = -1;
        for (int i3 = 0; i3 < CODE_PATTERNS.length; i3++) {
            float patternMatchVariance = patternMatchVariance(iArr, CODE_PATTERNS[i3], MAX_INDIVIDUAL_VARIANCE);
            if (patternMatchVariance < f) {
                i2 = i3;
                f = patternMatchVariance;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int[] findStartPattern(BitArray bitArray) {
        int size = bitArray.getSize();
        int nextSet = bitArray.getNextSet(0);
        int[] iArr = new int[6];
        boolean z = false;
        int i = 0;
        int i2 = nextSet;
        while (nextSet < size) {
            if (bitArray.get(nextSet) ^ z) {
                iArr[i] = iArr[i] + 1;
            } else {
                if (i == 5) {
                    float f = MAX_AVG_VARIANCE;
                    int i3 = -1;
                    for (int i4 = 103; i4 <= 105; i4++) {
                        float patternMatchVariance = patternMatchVariance(iArr, CODE_PATTERNS[i4], MAX_INDIVIDUAL_VARIANCE);
                        if (patternMatchVariance < f) {
                            i3 = i4;
                            f = patternMatchVariance;
                        }
                    }
                    if (i3 < 0 || !bitArray.isRange(Math.max(0, i2 - ((nextSet - i2) / 2)), i2, false)) {
                        i2 += iArr[0] + iArr[1];
                        System.arraycopy(iArr, 2, iArr, 0, 4);
                        iArr[4] = 0;
                        iArr[5] = 0;
                        i--;
                    } else {
                        return new int[]{i2, nextSet, i3};
                    }
                } else {
                    i++;
                }
                iArr[i] = 1;
                z = !z;
            }
            nextSet++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0168, code lost:
        r15 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0169, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x016a, code lost:
        if (r8 == false) goto L_0x0174;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x016e, code lost:
        if (r3 != 'e') goto L_0x0172;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0170, code lost:
        r3 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0172, code lost:
        r3 = 'e';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0176, code lost:
        r8 = r5;
        r5 = r15;
        r15 = 6;
        r21 = r12;
        r12 = r9;
        r9 = r14;
        r14 = r18;
        r18 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b9, code lost:
        if (r13.length() == 0) goto L_0x00bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00bb, code lost:
        r13.append("]C1");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c2, code lost:
        r13.append(29);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00d0, code lost:
        if (r5 != false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00e1, code lost:
        r13.append((char) r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00eb, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00ec, code lost:
        r11 = 'd';
        r15 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0103, code lost:
        if (r13.length() == 0) goto L_0x00bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x010e, code lost:
        r5 = false;
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0113, code lost:
        if (r5 != false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0115, code lost:
        r5 = false;
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0118, code lost:
        r5 = false;
        r11 = 'd';
        r15 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x011d, code lost:
        r15 = r5;
        r3 = 'c';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0124, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0126, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0127, code lost:
        r15 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0128, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0129, code lost:
        r11 = 'd';
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.zxing.Result decodeRow(int r23, com.google.zxing.common.BitArray r24, java.util.Map<com.google.zxing.DecodeHintType, ?> r25) {
        /*
            r22 = this;
            r0 = r24
            r1 = r25
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0012
            com.google.zxing.DecodeHintType r4 = com.google.zxing.DecodeHintType.ASSUME_GS1
            boolean r1 = r1.containsKey(r4)
            if (r1 == 0) goto L_0x0012
            r1 = r2
            goto L_0x0013
        L_0x0012:
            r1 = r3
        L_0x0013:
            int[] r4 = findStartPattern(r24)
            r5 = 2
            r6 = r4[r5]
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = 20
            r7.<init>(r8)
            byte r9 = (byte) r6
            java.lang.Byte r9 = java.lang.Byte.valueOf(r9)
            r7.add(r9)
            switch(r6) {
                case 103: goto L_0x0037;
                case 104: goto L_0x0034;
                case 105: goto L_0x0031;
                default: goto L_0x002c;
            }
        L_0x002c:
            com.google.zxing.FormatException r0 = com.google.zxing.FormatException.getFormatInstance()
            throw r0
        L_0x0031:
            r12 = 99
            goto L_0x0039
        L_0x0034:
            r12 = 100
            goto L_0x0039
        L_0x0037:
            r12 = 101(0x65, float:1.42E-43)
        L_0x0039:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r8)
            r8 = r4[r3]
            r14 = r4[r2]
            r15 = 6
            int[] r2 = new int[r15]
            r5 = r3
            r10 = r5
            r17 = r10
            r18 = r17
            r16 = r6
            r9 = r8
            r19 = 1
            r6 = r18
            r8 = r6
            r3 = r12
            r12 = r8
        L_0x0055:
            if (r6 != 0) goto L_0x0183
            int r9 = decodeCode(r0, r2, r14)
            byte r11 = (byte) r9
            java.lang.Byte r11 = java.lang.Byte.valueOf(r11)
            r7.add(r11)
            r11 = 106(0x6a, float:1.49E-43)
            if (r9 == r11) goto L_0x0069
            r19 = 1
        L_0x0069:
            if (r9 == r11) goto L_0x0071
            int r17 = r17 + 1
            int r18 = r17 * r9
            int r16 = r16 + r18
        L_0x0071:
            r18 = r14
            r11 = 0
        L_0x0074:
            if (r11 >= r15) goto L_0x007d
            r20 = r2[r11]
            int r18 = r18 + r20
            int r11 = r11 + 1
            goto L_0x0074
        L_0x007d:
            switch(r9) {
                case 103: goto L_0x0089;
                case 104: goto L_0x0089;
                case 105: goto L_0x0089;
                default: goto L_0x0080;
            }
        L_0x0080:
            r11 = 96
            switch(r3) {
                case 99: goto L_0x012c;
                case 100: goto L_0x00db;
                case 101: goto L_0x008e;
                default: goto L_0x0085;
            }
        L_0x0085:
            r11 = 100
            goto L_0x0168
        L_0x0089:
            com.google.zxing.FormatException r0 = com.google.zxing.FormatException.getFormatInstance()
            throw r0
        L_0x008e:
            r15 = 64
            if (r9 >= r15) goto L_0x009c
            if (r5 != r10) goto L_0x0097
            int r5 = r9 + 32
            goto L_0x00e1
        L_0x0097:
            int r5 = r9 + 32
            int r5 = r5 + 128
            goto L_0x00e1
        L_0x009c:
            if (r9 >= r11) goto L_0x00a6
            if (r5 != r10) goto L_0x00a3
            int r5 = r9 + -64
            goto L_0x00e1
        L_0x00a3:
            int r5 = r9 + 64
            goto L_0x00e1
        L_0x00a6:
            r11 = 106(0x6a, float:1.49E-43)
            if (r9 == r11) goto L_0x00ac
            r19 = 0
        L_0x00ac:
            if (r9 == r11) goto L_0x0126
            switch(r9) {
                case 96: goto L_0x0127;
                case 97: goto L_0x0127;
                case 98: goto L_0x00d7;
                case 99: goto L_0x011d;
                case 100: goto L_0x00d3;
                case 101: goto L_0x00c9;
                case 102: goto L_0x00b3;
                default: goto L_0x00b1;
            }
        L_0x00b1:
            goto L_0x0127
        L_0x00b3:
            if (r1 == 0) goto L_0x0127
            int r11 = r13.length()
            if (r11 != 0) goto L_0x00c2
        L_0x00bb:
            java.lang.String r11 = "]C1"
            r13.append(r11)
            goto L_0x0127
        L_0x00c2:
            r11 = 29
            r13.append(r11)
            goto L_0x0127
        L_0x00c9:
            if (r10 != 0) goto L_0x00ce
            if (r5 == 0) goto L_0x00ce
            goto L_0x010e
        L_0x00ce:
            if (r10 == 0) goto L_0x0118
            if (r5 == 0) goto L_0x0118
            goto L_0x0115
        L_0x00d3:
            r15 = r5
            r3 = 100
            goto L_0x0128
        L_0x00d7:
            r15 = r5
            r3 = 100
            goto L_0x0124
        L_0x00db:
            if (r9 >= r11) goto L_0x00f1
            if (r5 != r10) goto L_0x00e6
            int r5 = r9 + 32
        L_0x00e1:
            char r5 = (char) r5
            r13.append(r5)
            goto L_0x00eb
        L_0x00e6:
            int r5 = r9 + 32
            int r5 = r5 + 128
            goto L_0x00e1
        L_0x00eb:
            r5 = 0
        L_0x00ec:
            r11 = 100
            r15 = 0
            goto L_0x016a
        L_0x00f1:
            r11 = 106(0x6a, float:1.49E-43)
            if (r9 == r11) goto L_0x00f7
            r19 = 0
        L_0x00f7:
            if (r9 == r11) goto L_0x0126
            switch(r9) {
                case 96: goto L_0x0127;
                case 97: goto L_0x0127;
                case 98: goto L_0x0121;
                case 99: goto L_0x011d;
                case 100: goto L_0x010a;
                case 101: goto L_0x0106;
                case 102: goto L_0x00fd;
                default: goto L_0x00fc;
            }
        L_0x00fc:
            goto L_0x0127
        L_0x00fd:
            if (r1 == 0) goto L_0x0127
            int r11 = r13.length()
            if (r11 != 0) goto L_0x00c2
            goto L_0x00bb
        L_0x0106:
            r15 = r5
            r3 = 101(0x65, float:1.42E-43)
            goto L_0x0128
        L_0x010a:
            if (r10 != 0) goto L_0x0111
            if (r5 == 0) goto L_0x0111
        L_0x010e:
            r5 = 0
            r10 = 1
            goto L_0x00ec
        L_0x0111:
            if (r10 == 0) goto L_0x0118
            if (r5 == 0) goto L_0x0118
        L_0x0115:
            r5 = 0
            r10 = 0
            goto L_0x00ec
        L_0x0118:
            r5 = 0
            r11 = 100
            r15 = 1
            goto L_0x016a
        L_0x011d:
            r15 = r5
            r3 = 99
            goto L_0x0128
        L_0x0121:
            r15 = r5
            r3 = 101(0x65, float:1.42E-43)
        L_0x0124:
            r5 = 1
            goto L_0x0129
        L_0x0126:
            r6 = 1
        L_0x0127:
            r15 = r5
        L_0x0128:
            r5 = 0
        L_0x0129:
            r11 = 100
            goto L_0x016a
        L_0x012c:
            r11 = 100
            if (r9 >= r11) goto L_0x013d
            r15 = 10
            if (r9 >= r15) goto L_0x0139
            r15 = 48
            r13.append(r15)
        L_0x0139:
            r13.append(r9)
            goto L_0x0168
        L_0x013d:
            r15 = 106(0x6a, float:1.49E-43)
            if (r9 == r15) goto L_0x0143
            r19 = 0
        L_0x0143:
            if (r9 == r15) goto L_0x0164
            switch(r9) {
                case 100: goto L_0x0161;
                case 101: goto L_0x015d;
                case 102: goto L_0x0149;
                default: goto L_0x0148;
            }
        L_0x0148:
            goto L_0x0168
        L_0x0149:
            if (r1 == 0) goto L_0x0168
            int r15 = r13.length()
            if (r15 != 0) goto L_0x0157
            java.lang.String r15 = "]C1"
            r13.append(r15)
            goto L_0x0168
        L_0x0157:
            r15 = 29
            r13.append(r15)
            goto L_0x0168
        L_0x015d:
            r15 = r5
            r3 = 101(0x65, float:1.42E-43)
            goto L_0x0169
        L_0x0161:
            r15 = r5
            r3 = r11
            goto L_0x0169
        L_0x0164:
            r15 = r5
            r5 = 0
            r6 = 1
            goto L_0x016a
        L_0x0168:
            r15 = r5
        L_0x0169:
            r5 = 0
        L_0x016a:
            if (r8 == 0) goto L_0x0174
            r8 = 101(0x65, float:1.42E-43)
            if (r3 != r8) goto L_0x0172
            r3 = r11
            goto L_0x0176
        L_0x0172:
            r3 = r8
            goto L_0x0176
        L_0x0174:
            r8 = 101(0x65, float:1.42E-43)
        L_0x0176:
            r8 = r5
            r5 = r15
            r15 = 6
            r21 = r12
            r12 = r9
            r9 = r14
            r14 = r18
            r18 = r21
            goto L_0x0055
        L_0x0183:
            int r1 = r14 - r9
            int r2 = r0.getNextUnset(r14)
            int r5 = r24.getSize()
            int r6 = r2 - r9
            r8 = 2
            int r6 = r6 / r8
            int r6 = r6 + r2
            int r5 = java.lang.Math.min(r5, r6)
            r6 = 0
            boolean r0 = r0.isRange(r2, r5, r6)
            if (r0 != 0) goto L_0x01a2
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        L_0x01a2:
            r12 = r18
            int r17 = r17 * r12
            int r16 = r16 - r17
            int r0 = r16 % 103
            if (r0 == r12) goto L_0x01b1
            com.google.zxing.ChecksumException r0 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r0
        L_0x01b1:
            int r0 = r13.length()
            if (r0 != 0) goto L_0x01bc
            com.google.zxing.NotFoundException r0 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r0
        L_0x01bc:
            if (r0 <= 0) goto L_0x01cd
            if (r19 == 0) goto L_0x01cd
            r2 = 99
            if (r3 != r2) goto L_0x01ca
            int r2 = r0 + -2
        L_0x01c6:
            r13.delete(r2, r0)
            goto L_0x01cd
        L_0x01ca:
            int r2 = r0 + -1
            goto L_0x01c6
        L_0x01cd:
            r0 = 1
            r2 = r4[r0]
            r0 = 0
            r3 = r4[r0]
            int r2 = r2 + r3
            float r0 = (float) r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            float r3 = (float) r9
            float r1 = (float) r1
            float r1 = r1 / r2
            float r3 = r3 + r1
            int r1 = r7.size()
            byte[] r2 = new byte[r1]
            r4 = 0
        L_0x01e3:
            if (r4 >= r1) goto L_0x01f4
            java.lang.Object r5 = r7.get(r4)
            java.lang.Byte r5 = (java.lang.Byte) r5
            byte r5 = r5.byteValue()
            r2[r4] = r5
            int r4 = r4 + 1
            goto L_0x01e3
        L_0x01f4:
            com.google.zxing.Result r1 = new com.google.zxing.Result
            java.lang.String r4 = r13.toString()
            r5 = 2
            com.google.zxing.ResultPoint[] r5 = new com.google.zxing.ResultPoint[r5]
            com.google.zxing.ResultPoint r6 = new com.google.zxing.ResultPoint
            r7 = r23
            float r7 = (float) r7
            r6.<init>(r0, r7)
            r0 = 0
            r5[r0] = r6
            com.google.zxing.ResultPoint r0 = new com.google.zxing.ResultPoint
            r0.<init>(r3, r7)
            r3 = 1
            r5[r3] = r0
            com.google.zxing.BarcodeFormat r0 = com.google.zxing.BarcodeFormat.CODE_128
            r1.<init>(r4, r2, r5, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.Code128Reader.decodeRow(int, com.google.zxing.common.BitArray, java.util.Map):com.google.zxing.Result");
    }
}
