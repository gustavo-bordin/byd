package com.google.zxing.datamatrix.encoder;

class C40Encoder implements Encoder {
    C40Encoder() {
    }

    private int backtrackOneCharacter(EncoderContext encoderContext, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        encoderContext.pos--;
        int encodeChar = encodeChar(encoderContext.getCurrentChar(), sb2);
        encoderContext.resetSymbolInfo();
        return encodeChar;
    }

    private static String encodeToCodewords(CharSequence charSequence, int i) {
        int charAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)});
    }

    static void writeNextTriplet(EncoderContext encoderContext, StringBuilder sb) {
        encoderContext.writeCodewords(encodeToCodewords(sb, 0));
        sb.delete(0, 3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0055, code lost:
        if (r2 != 1) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0057, code lost:
        if (r1 > 3) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0046, code lost:
        if (r2 > 2) goto L_0x0048;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void encode(com.google.zxing.datamatrix.encoder.EncoderContext r9) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L_0x0005:
            boolean r1 = r9.hasMoreCharacters()
            if (r1 == 0) goto L_0x0078
            char r1 = r9.getCurrentChar()
            int r2 = r9.pos
            r3 = 1
            int r2 = r2 + r3
            r9.pos = r2
            int r1 = r8.encodeChar(r1, r0)
            int r2 = r0.length()
            r4 = 3
            int r2 = r2 / r4
            int r2 = r2 << r3
            int r5 = r9.getCodewordCount()
            int r5 = r5 + r2
            r9.updateSymbolInfo(r5)
            com.google.zxing.datamatrix.encoder.SymbolInfo r2 = r9.getSymbolInfo()
            int r2 = r2.getDataCapacity()
            int r2 = r2 - r5
            boolean r5 = r9.hasMoreCharacters()
            if (r5 != 0) goto L_0x005a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r0.length()
            int r6 = r6 % r4
            r7 = 2
            if (r6 != r7) goto L_0x004c
            if (r2 < r7) goto L_0x0048
            if (r2 <= r7) goto L_0x004c
        L_0x0048:
            int r1 = r8.backtrackOneCharacter(r9, r0, r5, r1)
        L_0x004c:
            int r6 = r0.length()
            int r6 = r6 % r4
            if (r6 != r3) goto L_0x0078
            if (r1 > r4) goto L_0x0057
            if (r2 != r3) goto L_0x0048
        L_0x0057:
            if (r1 <= r4) goto L_0x0078
            goto L_0x0048
        L_0x005a:
            int r1 = r0.length()
            int r1 = r1 % r4
            if (r1 != 0) goto L_0x0005
            java.lang.String r1 = r9.getMessage()
            int r2 = r9.pos
            int r3 = r8.getEncodingMode()
            int r1 = com.google.zxing.datamatrix.encoder.HighLevelEncoder.lookAheadTest(r1, r2, r3)
            int r2 = r8.getEncodingMode()
            if (r1 == r2) goto L_0x0005
            r9.signalEncoderChange(r1)
        L_0x0078:
            r8.handleEOD(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.encode(com.google.zxing.datamatrix.encoder.EncoderContext):void");
    }

    /* access modifiers changed from: package-private */
    public int encodeChar(char c, StringBuilder sb) {
        int i;
        char c2;
        if (c == ' ') {
            c2 = 3;
        } else {
            if (c >= '0' && c <= '9') {
                i = (c - '0') + 4;
            } else if (c >= 'A' && c <= 'Z') {
                i = (c - 'A') + 14;
            } else if (c >= 0 && c <= 31) {
                sb.append(0);
                sb.append(c);
                return 2;
            } else if (c >= '!' && c <= '/') {
                sb.append(1);
                sb.append((char) (c - '!'));
                return 2;
            } else if (c >= ':' && c <= '@') {
                sb.append(1);
                sb.append((char) ((c - ':') + 15));
                return 2;
            } else if (c >= '[' && c <= '_') {
                sb.append(1);
                sb.append((char) ((c - '[') + 22));
                return 2;
            } else if (c >= '`' && c <= 127) {
                sb.append(2);
                sb.append((char) (c - '`'));
                return 2;
            } else if (c >= 128) {
                sb.append("\u0001\u001e");
                return 2 + encodeChar((char) (c - 128), sb);
            } else {
                throw new IllegalArgumentException("Illegal character: " + c);
            }
            c2 = (char) i;
        }
        sb.append(c2);
        return 1;
    }

    public int getEncodingMode() {
        return 1;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006a, code lost:
        if (r7.hasMoreCharacters() == false) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0035, code lost:
        if (r7.hasMoreCharacters() != false) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext r7, java.lang.StringBuilder r8) {
        /*
            r6 = this;
            int r6 = r8.length()
            r0 = 3
            int r6 = r6 / r0
            r1 = 1
            int r6 = r6 << r1
            int r2 = r8.length()
            int r2 = r2 % r0
            int r3 = r7.getCodewordCount()
            int r3 = r3 + r6
            r7.updateSymbolInfo(r3)
            com.google.zxing.datamatrix.encoder.SymbolInfo r6 = r7.getSymbolInfo()
            int r6 = r6.getDataCapacity()
            int r6 = r6 - r3
            r3 = 0
            r4 = 254(0xfe, float:3.56E-43)
            r5 = 2
            if (r2 != r5) goto L_0x003b
            r8.append(r3)
        L_0x0027:
            int r6 = r8.length()
            if (r6 < r0) goto L_0x0031
            writeNextTriplet(r7, r8)
            goto L_0x0027
        L_0x0031:
            boolean r6 = r7.hasMoreCharacters()
            if (r6 == 0) goto L_0x006d
        L_0x0037:
            r7.writeCodeword(r4)
            goto L_0x006d
        L_0x003b:
            if (r6 != r1) goto L_0x0058
            if (r2 != r1) goto L_0x0058
        L_0x003f:
            int r6 = r8.length()
            if (r6 < r0) goto L_0x0049
            writeNextTriplet(r7, r8)
            goto L_0x003f
        L_0x0049:
            boolean r6 = r7.hasMoreCharacters()
            if (r6 == 0) goto L_0x0052
            r7.writeCodeword(r4)
        L_0x0052:
            int r6 = r7.pos
            int r6 = r6 - r1
            r7.pos = r6
            goto L_0x006d
        L_0x0058:
            if (r2 != 0) goto L_0x0071
        L_0x005a:
            int r1 = r8.length()
            if (r1 < r0) goto L_0x0064
            writeNextTriplet(r7, r8)
            goto L_0x005a
        L_0x0064:
            if (r6 > 0) goto L_0x0037
            boolean r6 = r7.hasMoreCharacters()
            if (r6 == 0) goto L_0x006d
            goto L_0x0037
        L_0x006d:
            r7.signalEncoderChange(r3)
            return
        L_0x0071:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Unexpected case. Please report!"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.datamatrix.encoder.C40Encoder.handleEOD(com.google.zxing.datamatrix.encoder.EncoderContext, java.lang.StringBuilder):void");
    }
}
