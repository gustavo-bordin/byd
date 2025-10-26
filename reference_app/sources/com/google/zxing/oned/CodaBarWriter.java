package com.google.zxing.oned;

public final class CodaBarWriter extends OneDimensionalCodeWriter {
    private static final char[] ALT_START_END_CHARS = {'T', 'N', '*', 'E'};
    private static final char[] CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED = {'/', ':', '+', '.'};
    private static final char DEFAULT_GUARD = START_END_CHARS[0];
    private static final char[] START_END_CHARS = {'A', 'B', 'C', 'D'};

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00f0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean[] encode(java.lang.String r10) {
        /*
            r9 = this;
            int r9 = r10.length()
            r0 = 0
            r1 = 1
            r2 = 2
            if (r9 >= r2) goto L_0x0020
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
        L_0x000e:
            char r2 = DEFAULT_GUARD
            r9.append(r2)
            r9.append(r10)
            char r10 = DEFAULT_GUARD
            r9.append(r10)
            java.lang.String r10 = r9.toString()
            goto L_0x0089
        L_0x0020:
            char r9 = r10.charAt(r0)
            char r9 = java.lang.Character.toUpperCase(r9)
            int r2 = r10.length()
            int r2 = r2 - r1
            char r2 = r10.charAt(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            char[] r3 = START_END_CHARS
            boolean r3 = com.google.zxing.oned.CodaBarReader.arrayContains(r3, r9)
            char[] r4 = START_END_CHARS
            boolean r4 = com.google.zxing.oned.CodaBarReader.arrayContains(r4, r2)
            char[] r5 = ALT_START_END_CHARS
            boolean r9 = com.google.zxing.oned.CodaBarReader.arrayContains(r5, r9)
            char[] r5 = ALT_START_END_CHARS
            boolean r2 = com.google.zxing.oned.CodaBarReader.arrayContains(r5, r2)
            if (r3 == 0) goto L_0x0065
            if (r4 != 0) goto L_0x0089
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid start/end guards: "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r9.<init>(r10)
            throw r9
        L_0x0065:
            if (r9 == 0) goto L_0x007d
            if (r2 != 0) goto L_0x0089
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid start/end guards: "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r9.<init>(r10)
            throw r9
        L_0x007d:
            if (r4 != 0) goto L_0x0160
            if (r2 == 0) goto L_0x0083
            goto L_0x0160
        L_0x0083:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            goto L_0x000e
        L_0x0089:
            r9 = 20
            r2 = r9
            r9 = r1
        L_0x008d:
            int r3 = r10.length()
            int r3 = r3 - r1
            if (r9 >= r3) goto L_0x00e0
            char r3 = r10.charAt(r9)
            boolean r3 = java.lang.Character.isDigit(r3)
            if (r3 != 0) goto L_0x00db
            char r3 = r10.charAt(r9)
            r4 = 45
            if (r3 == r4) goto L_0x00db
            char r3 = r10.charAt(r9)
            r4 = 36
            if (r3 != r4) goto L_0x00af
            goto L_0x00db
        L_0x00af:
            char[] r3 = CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED
            char r4 = r10.charAt(r9)
            boolean r3 = com.google.zxing.oned.CodaBarReader.arrayContains(r3, r4)
            if (r3 == 0) goto L_0x00be
            int r2 = r2 + 10
            goto L_0x00dd
        L_0x00be:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot encode : '"
            r1.<init>(r2)
            char r9 = r10.charAt(r9)
            r1.append(r9)
            r9 = 39
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L_0x00db:
            int r2 = r2 + 9
        L_0x00dd:
            int r9 = r9 + 1
            goto L_0x008d
        L_0x00e0:
            int r9 = r10.length()
            int r9 = r9 - r1
            int r2 = r2 + r9
            boolean[] r9 = new boolean[r2]
            r2 = r0
            r3 = r2
        L_0x00ea:
            int r4 = r10.length()
            if (r2 >= r4) goto L_0x015f
            char r4 = r10.charAt(r2)
            char r4 = java.lang.Character.toUpperCase(r4)
            if (r2 == 0) goto L_0x0101
            int r5 = r10.length()
            int r5 = r5 - r1
            if (r2 != r5) goto L_0x011d
        L_0x0101:
            r5 = 42
            if (r4 == r5) goto L_0x011b
            r5 = 69
            if (r4 == r5) goto L_0x0118
            r5 = 78
            if (r4 == r5) goto L_0x0115
            r5 = 84
            if (r4 == r5) goto L_0x0112
            goto L_0x011d
        L_0x0112:
            r4 = 65
            goto L_0x011d
        L_0x0115:
            r4 = 66
            goto L_0x011d
        L_0x0118:
            r4 = 68
            goto L_0x011d
        L_0x011b:
            r4 = 67
        L_0x011d:
            r5 = r0
        L_0x011e:
            char[] r6 = com.google.zxing.oned.CodaBarReader.ALPHABET
            int r6 = r6.length
            if (r5 >= r6) goto L_0x0131
            char[] r6 = com.google.zxing.oned.CodaBarReader.ALPHABET
            char r6 = r6[r5]
            if (r4 != r6) goto L_0x012e
            int[] r4 = com.google.zxing.oned.CodaBarReader.CHARACTER_ENCODINGS
            r4 = r4[r5]
            goto L_0x0132
        L_0x012e:
            int r5 = r5 + 1
            goto L_0x011e
        L_0x0131:
            r4 = r0
        L_0x0132:
            r7 = r0
            r6 = r1
            r5 = r3
            r3 = r7
        L_0x0136:
            r8 = 7
            if (r3 >= r8) goto L_0x0150
            r9[r5] = r6
            int r5 = r5 + 1
            int r8 = 6 - r3
            int r8 = r4 >> r8
            r8 = r8 & r1
            if (r8 == 0) goto L_0x014a
            if (r7 != r1) goto L_0x0147
            goto L_0x014a
        L_0x0147:
            int r7 = r7 + 1
            goto L_0x0136
        L_0x014a:
            r6 = r6 ^ 1
            int r3 = r3 + 1
            r7 = r0
            goto L_0x0136
        L_0x0150:
            int r3 = r10.length()
            int r3 = r3 - r1
            if (r2 >= r3) goto L_0x015b
            r9[r5] = r0
            int r5 = r5 + 1
        L_0x015b:
            r3 = r5
            int r2 = r2 + 1
            goto L_0x00ea
        L_0x015f:
            return r9
        L_0x0160:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid start/end guards: "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.CodaBarWriter.encode(java.lang.String):boolean[]");
    }
}
