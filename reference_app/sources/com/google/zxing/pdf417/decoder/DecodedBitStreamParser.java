package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.pdf417.PDF417ResultMetadata;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.Arrays;

final class DecodedBitStreamParser {
    private static final int AL = 28;
    private static final int AS = 27;
    private static final int BEGIN_MACRO_PDF417_CONTROL_BLOCK = 928;
    private static final int BEGIN_MACRO_PDF417_OPTIONAL_FIELD = 923;
    private static final int BYTE_COMPACTION_MODE_LATCH = 901;
    private static final int BYTE_COMPACTION_MODE_LATCH_6 = 924;
    private static final Charset DEFAULT_ENCODING = Charset.forName("ISO-8859-1");
    private static final int ECI_CHARSET = 927;
    private static final int ECI_GENERAL_PURPOSE = 926;
    private static final int ECI_USER_DEFINED = 925;
    private static final BigInteger[] EXP900;
    private static final int LL = 27;
    private static final int MACRO_PDF417_TERMINATOR = 922;
    private static final int MAX_NUMERIC_CODEWORDS = 15;
    private static final char[] MIXED_CHARS = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    private static final int ML = 28;
    private static final int MODE_SHIFT_TO_BYTE_COMPACTION_MODE = 913;
    private static final int NUMBER_OF_SEQUENCE_CODEWORDS = 2;
    private static final int NUMERIC_COMPACTION_MODE_LATCH = 902;
    private static final int PAL = 29;
    private static final int PL = 25;
    private static final int PS = 29;
    private static final char[] PUNCT_CHARS = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    private static final int TEXT_COMPACTION_MODE_LATCH = 900;

    private enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        EXP900 = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900);
        EXP900[1] = valueOf;
        for (int i = 2; i < EXP900.length; i++) {
            EXP900[i] = EXP900[i - 1].multiply(valueOf);
        }
    }

    private DecodedBitStreamParser() {
    }

    private static int byteCompaction(int i, int[] iArr, Charset charset, int i2, StringBuilder sb) {
        int i3;
        char c;
        char c2;
        int i4;
        int i5 = i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i6 = MACRO_PDF417_TERMINATOR;
        int i7 = BEGIN_MACRO_PDF417_OPTIONAL_FIELD;
        int i8 = 928;
        int i9 = NUMERIC_COMPACTION_MODE_LATCH;
        long j = 900;
        if (i5 == BYTE_COMPACTION_MODE_LATCH) {
            int[] iArr2 = new int[6];
            int i10 = iArr[i2];
            int i11 = 0;
            i3 = i2 + 1;
            long j2 = 0;
            boolean z = false;
            while (i3 < iArr[0] && !z) {
                int i12 = i11 + 1;
                iArr2[i11] = i10;
                j2 = (j2 * j) + ((long) i10);
                int i13 = i3 + 1;
                i10 = iArr[i3];
                if (i10 == TEXT_COMPACTION_MODE_LATCH || i10 == BYTE_COMPACTION_MODE_LATCH || i10 == NUMERIC_COMPACTION_MODE_LATCH || i10 == BYTE_COMPACTION_MODE_LATCH_6 || i10 == 928 || i10 == i7 || i10 == i6) {
                    i3 = i13 - 1;
                    i11 = i12;
                    z = true;
                } else if (i12 % 5 != 0 || i12 <= 0) {
                    i11 = i12;
                    i3 = i13;
                } else {
                    int i14 = 0;
                    while (i14 < 6) {
                        byteArrayOutputStream.write((byte) ((int) (j2 >> ((5 - i14) * 8))));
                        i14++;
                        i6 = MACRO_PDF417_TERMINATOR;
                        i7 = BEGIN_MACRO_PDF417_OPTIONAL_FIELD;
                    }
                    i3 = i13;
                    i11 = 0;
                    j = 900;
                    j2 = 0;
                }
                i6 = MACRO_PDF417_TERMINATOR;
                i7 = BEGIN_MACRO_PDF417_OPTIONAL_FIELD;
                j = 900;
            }
            if (i3 != iArr[0] || i10 >= TEXT_COMPACTION_MODE_LATCH) {
                i4 = i11;
            } else {
                i4 = i11 + 1;
                iArr2[i11] = i10;
            }
            for (int i15 = 0; i15 < i4; i15++) {
                byteArrayOutputStream.write((byte) iArr2[i15]);
            }
        } else if (i5 == BYTE_COMPACTION_MODE_LATCH_6) {
            int i16 = i2;
            boolean z2 = false;
            int i17 = 0;
            long j3 = 0;
            while (i3 < iArr[0] && !z2) {
                int i18 = i3 + 1;
                int i19 = iArr[i3];
                if (i19 < TEXT_COMPACTION_MODE_LATCH) {
                    i17++;
                    j3 = (j3 * 900) + ((long) i19);
                    i16 = i18;
                    c = 924;
                } else {
                    if (i19 == TEXT_COMPACTION_MODE_LATCH || i19 == BYTE_COMPACTION_MODE_LATCH || i19 == i9) {
                        c = 924;
                    } else {
                        c = 924;
                        if (!(i19 == BYTE_COMPACTION_MODE_LATCH_6 || i19 == i8)) {
                            if (i19 != BEGIN_MACRO_PDF417_OPTIONAL_FIELD) {
                                if (i19 != MACRO_PDF417_TERMINATOR) {
                                    i16 = i18;
                                }
                                i16 = i18 - 1;
                                z2 = true;
                            }
                            i16 = i18 - 1;
                            z2 = true;
                        }
                    }
                    i16 = i18 - 1;
                    z2 = true;
                }
                if (i17 % 5 != 0 || i17 <= 0) {
                    c2 = 6;
                } else {
                    c2 = 6;
                    for (int i20 = 0; i20 < 6; i20++) {
                        byteArrayOutputStream.write((byte) ((int) (j3 >> ((5 - i20) * 8))));
                    }
                    i17 = 0;
                    j3 = 0;
                }
                char c3 = c2;
                char c4 = c;
                i8 = 928;
                i9 = NUMERIC_COMPACTION_MODE_LATCH;
            }
        } else {
            i3 = i2;
        }
        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return i3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004e, code lost:
        r2 = byteCompaction(r2, r6, r1, r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        r2 = textCompaction(r6, r4, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.google.zxing.common.DecoderResult decode(int[] r6, java.lang.String r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.length
            r2 = 1
            int r1 = r1 << r2
            r0.<init>(r1)
            java.nio.charset.Charset r1 = DEFAULT_ENCODING
            r2 = r6[r2]
            com.google.zxing.pdf417.PDF417ResultMetadata r3 = new com.google.zxing.pdf417.PDF417ResultMetadata
            r3.<init>()
            r4 = 2
        L_0x0012:
            r5 = 0
            r5 = r6[r5]
            if (r4 >= r5) goto L_0x0068
            r5 = 913(0x391, float:1.28E-42)
            if (r2 == r5) goto L_0x0053
            switch(r2) {
                case 900: goto L_0x0023;
                case 901: goto L_0x004e;
                case 902: goto L_0x0049;
                default: goto L_0x001e;
            }
        L_0x001e:
            switch(r2) {
                case 922: goto L_0x0044;
                case 923: goto L_0x0044;
                case 924: goto L_0x004e;
                case 925: goto L_0x0041;
                case 926: goto L_0x003e;
                case 927: goto L_0x002d;
                case 928: goto L_0x0028;
                default: goto L_0x0021;
            }
        L_0x0021:
            int r4 = r4 + -1
        L_0x0023:
            int r2 = textCompaction(r6, r4, r0)
            goto L_0x005b
        L_0x0028:
            int r2 = decodeMacroBlock(r6, r4, r3)
            goto L_0x005b
        L_0x002d:
            int r2 = r4 + 1
            r1 = r6[r4]
            com.google.zxing.common.CharacterSetECI r1 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByValue(r1)
            java.lang.String r1 = r1.name()
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            goto L_0x005b
        L_0x003e:
            int r2 = r4 + 2
            goto L_0x005b
        L_0x0041:
            int r2 = r4 + 1
            goto L_0x005b
        L_0x0044:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L_0x0049:
            int r2 = numericCompaction(r6, r4, r0)
            goto L_0x005b
        L_0x004e:
            int r2 = byteCompaction(r2, r6, r1, r4, r0)
            goto L_0x005b
        L_0x0053:
            int r2 = r4 + 1
            r4 = r6[r4]
            char r4 = (char) r4
            r0.append(r4)
        L_0x005b:
            int r4 = r6.length
            if (r2 >= r4) goto L_0x0063
            int r4 = r2 + 1
            r2 = r6[r2]
            goto L_0x0012
        L_0x0063:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L_0x0068:
            int r6 = r0.length()
            if (r6 != 0) goto L_0x0073
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.getFormatInstance()
            throw r6
        L_0x0073:
            com.google.zxing.common.DecoderResult r6 = new com.google.zxing.common.DecoderResult
            java.lang.String r0 = r0.toString()
            r1 = 0
            r6.<init>(r1, r0, r1, r7)
            r6.setOther(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.decode(int[], java.lang.String):com.google.zxing.common.DecoderResult");
    }

    private static String decodeBase900toBase10(int[] iArr, int i) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigInteger = bigInteger.add(EXP900[(i - i2) - 1].multiply(BigInteger.valueOf((long) iArr[i2])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    private static int decodeMacroBlock(int[] iArr, int i, PDF417ResultMetadata pDF417ResultMetadata) {
        if (i + 2 > iArr[0]) {
            throw FormatException.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i2 = i;
        int i3 = 0;
        while (i3 < 2) {
            iArr2[i3] = iArr[i2];
            i3++;
            i2++;
        }
        pDF417ResultMetadata.setSegmentIndex(Integer.parseInt(decodeBase900toBase10(iArr2, 2)));
        StringBuilder sb = new StringBuilder();
        int textCompaction = textCompaction(iArr, i2, sb);
        pDF417ResultMetadata.setFileId(sb.toString());
        if (iArr[textCompaction] == BEGIN_MACRO_PDF417_OPTIONAL_FIELD) {
            int i4 = textCompaction + 1;
            int[] iArr3 = new int[(iArr[0] - i4)];
            boolean z = false;
            int i5 = 0;
            while (i4 < iArr[0] && !z) {
                int i6 = i4 + 1;
                int i7 = iArr[i4];
                if (i7 < TEXT_COMPACTION_MODE_LATCH) {
                    iArr3[i5] = i7;
                    i4 = i6;
                    i5++;
                } else if (i7 != MACRO_PDF417_TERMINATOR) {
                    throw FormatException.getFormatInstance();
                } else {
                    pDF417ResultMetadata.setLastSegment(true);
                    i4 = i6 + 1;
                    z = true;
                }
            }
            pDF417ResultMetadata.setOptionalData(Arrays.copyOf(iArr3, i5));
            return i4;
        } else if (iArr[textCompaction] != MACRO_PDF417_TERMINATOR) {
            return textCompaction;
        } else {
            pDF417ResultMetadata.setLastSegment(true);
            return textCompaction + 1;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0045, code lost:
        r4 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004d, code lost:
        if (r6 == TEXT_COMPACTION_MODE_LATCH) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0050, code lost:
        r4 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005d, code lost:
        r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0064, code lost:
        r0.append((char) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006a, code lost:
        if (r6 == TEXT_COMPACTION_MODE_LATCH) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007b, code lost:
        r4 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x008f, code lost:
        if (r6 == TEXT_COMPACTION_MODE_LATCH) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x009e, code lost:
        r5 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ab, code lost:
        if (r6 == TEXT_COMPACTION_MODE_LATCH) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00b2, code lost:
        r3 = (char) r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00b6, code lost:
        r3 = ' ';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ba, code lost:
        r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.LOWER;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00bf, code lost:
        r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.MIXED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00c4, code lost:
        r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.PUNCT_SHIFT;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00cc, code lost:
        if (r6 == TEXT_COMPACTION_MODE_LATCH) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00cf, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00d0, code lost:
        if (r3 == 0) goto L_0x00d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00d2, code lost:
        r0.append(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00d5, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        if (r6 == TEXT_COMPACTION_MODE_LATCH) goto L_0x005d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void decodeTextCompaction(int[] r15, int[] r16, int r17, java.lang.StringBuilder r18) {
        /*
            r0 = r18
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r1 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r2 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA
            r4 = r1
            r5 = r2
            r2 = 0
            r1 = r17
        L_0x000b:
            if (r2 >= r1) goto L_0x00d9
            r6 = r15[r2]
            int[] r7 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode
            int r8 = r4.ordinal()
            r7 = r7[r8]
            r8 = 28
            r9 = 27
            r10 = 32
            r11 = 913(0x391, float:1.28E-42)
            r12 = 900(0x384, float:1.261E-42)
            r13 = 26
            r3 = 29
            switch(r7) {
                case 1: goto L_0x00ae;
                case 2: goto L_0x0092;
                case 3: goto L_0x006d;
                case 4: goto L_0x0053;
                case 5: goto L_0x0040;
                case 6: goto L_0x002a;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x00cf
        L_0x002a:
            if (r6 >= r3) goto L_0x0031
            char[] r3 = PUNCT_CHARS
            char r3 = r3[r6]
            goto L_0x0045
        L_0x0031:
            if (r6 != r3) goto L_0x0034
            goto L_0x005d
        L_0x0034:
            if (r6 != r11) goto L_0x003d
            r3 = r16[r2]
            char r3 = (char) r3
            r0.append(r3)
            goto L_0x0050
        L_0x003d:
            if (r6 != r12) goto L_0x0050
            goto L_0x005d
        L_0x0040:
            if (r6 >= r13) goto L_0x0048
            int r6 = r6 + 65
            char r3 = (char) r6
        L_0x0045:
            r4 = r5
            goto L_0x00d0
        L_0x0048:
            if (r6 != r13) goto L_0x004d
            r4 = r5
            goto L_0x00b6
        L_0x004d:
            if (r6 != r12) goto L_0x0050
            goto L_0x005d
        L_0x0050:
            r4 = r5
            goto L_0x00cf
        L_0x0053:
            if (r6 >= r3) goto L_0x005b
            char[] r3 = PUNCT_CHARS
            char r3 = r3[r6]
            goto L_0x00d0
        L_0x005b:
            if (r6 != r3) goto L_0x0060
        L_0x005d:
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA
            goto L_0x007b
        L_0x0060:
            if (r6 != r11) goto L_0x006a
            r3 = r16[r2]
        L_0x0064:
            char r3 = (char) r3
            r0.append(r3)
            goto L_0x00cf
        L_0x006a:
            if (r6 != r12) goto L_0x00cf
            goto L_0x005d
        L_0x006d:
            r7 = 25
            if (r6 >= r7) goto L_0x0077
            char[] r3 = MIXED_CHARS
            char r3 = r3[r6]
            goto L_0x00d0
        L_0x0077:
            if (r6 != r7) goto L_0x007e
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.PUNCT
        L_0x007b:
            r4 = r3
            goto L_0x00cf
        L_0x007e:
            if (r6 != r13) goto L_0x0081
            goto L_0x00b6
        L_0x0081:
            if (r6 != r9) goto L_0x0084
            goto L_0x00ba
        L_0x0084:
            if (r6 != r8) goto L_0x0087
            goto L_0x005d
        L_0x0087:
            if (r6 != r3) goto L_0x008a
            goto L_0x00c4
        L_0x008a:
            if (r6 != r11) goto L_0x008f
            r3 = r16[r2]
            goto L_0x0064
        L_0x008f:
            if (r6 != r12) goto L_0x00cf
            goto L_0x005d
        L_0x0092:
            if (r6 >= r13) goto L_0x0097
            int r6 = r6 + 97
            goto L_0x00b2
        L_0x0097:
            if (r6 != r13) goto L_0x009a
            goto L_0x00b6
        L_0x009a:
            if (r6 != r9) goto L_0x00a0
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.ALPHA_SHIFT
        L_0x009e:
            r5 = r4
            goto L_0x007b
        L_0x00a0:
            if (r6 != r8) goto L_0x00a3
            goto L_0x00bf
        L_0x00a3:
            if (r6 != r3) goto L_0x00a6
            goto L_0x00c4
        L_0x00a6:
            if (r6 != r11) goto L_0x00ab
            r3 = r16[r2]
            goto L_0x0064
        L_0x00ab:
            if (r6 != r12) goto L_0x00cf
            goto L_0x005d
        L_0x00ae:
            if (r6 >= r13) goto L_0x00b4
            int r6 = r6 + 65
        L_0x00b2:
            char r3 = (char) r6
            goto L_0x00d0
        L_0x00b4:
            if (r6 != r13) goto L_0x00b8
        L_0x00b6:
            r3 = r10
            goto L_0x00d0
        L_0x00b8:
            if (r6 != r9) goto L_0x00bd
        L_0x00ba:
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.LOWER
            goto L_0x007b
        L_0x00bd:
            if (r6 != r8) goto L_0x00c2
        L_0x00bf:
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.MIXED
            goto L_0x007b
        L_0x00c2:
            if (r6 != r3) goto L_0x00c7
        L_0x00c4:
            com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode r3 = com.google.zxing.pdf417.decoder.DecodedBitStreamParser.Mode.PUNCT_SHIFT
            goto L_0x009e
        L_0x00c7:
            if (r6 != r11) goto L_0x00cc
            r3 = r16[r2]
            goto L_0x0064
        L_0x00cc:
            if (r6 != r12) goto L_0x00cf
            goto L_0x005d
        L_0x00cf:
            r3 = 0
        L_0x00d0:
            if (r3 == 0) goto L_0x00d5
            r0.append(r3)
        L_0x00d5:
            int r2 = r2 + 1
            goto L_0x000b
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.decodeTextCompaction(int[], int[], int, java.lang.StringBuilder):void");
    }

    private static int numericCompaction(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[15];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i3 == iArr[0]) {
                z = true;
            }
            if (i4 < TEXT_COMPACTION_MODE_LATCH) {
                iArr2[i2] = i4;
                i2++;
            } else if (i4 == TEXT_COMPACTION_MODE_LATCH || i4 == BYTE_COMPACTION_MODE_LATCH || i4 == BYTE_COMPACTION_MODE_LATCH_6 || i4 == 928 || i4 == BEGIN_MACRO_PDF417_OPTIONAL_FIELD || i4 == MACRO_PDF417_TERMINATOR) {
                i3--;
                z = true;
            }
            if ((i2 % 15 == 0 || i4 == NUMERIC_COMPACTION_MODE_LATCH || z) && i2 > 0) {
                sb.append(decodeBase900toBase10(iArr2, i2));
                i2 = 0;
            }
            i = i3;
        }
        return i;
    }

    private static int textCompaction(int[] iArr, int i, StringBuilder sb) {
        int[] iArr2 = new int[((iArr[0] - i) << 1)];
        int[] iArr3 = new int[((iArr[0] - i) << 1)];
        boolean z = false;
        int i2 = 0;
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i4 < TEXT_COMPACTION_MODE_LATCH) {
                iArr2[i2] = i4 / 30;
                iArr2[i2 + 1] = i4 % 30;
                i2 += 2;
            } else if (i4 != MODE_SHIFT_TO_BYTE_COMPACTION_MODE) {
                if (i4 != 928) {
                    switch (i4) {
                        case TEXT_COMPACTION_MODE_LATCH /*900*/:
                            iArr2[i2] = TEXT_COMPACTION_MODE_LATCH;
                            i2++;
                            break;
                        case BYTE_COMPACTION_MODE_LATCH /*901*/:
                        case NUMERIC_COMPACTION_MODE_LATCH /*902*/:
                            break;
                        default:
                            switch (i4) {
                                case MACRO_PDF417_TERMINATOR /*922*/:
                                case BEGIN_MACRO_PDF417_OPTIONAL_FIELD /*923*/:
                                case BYTE_COMPACTION_MODE_LATCH_6 /*924*/:
                                    break;
                            }
                    }
                }
                i = i3 - 1;
                z = true;
            } else {
                iArr2[i2] = MODE_SHIFT_TO_BYTE_COMPACTION_MODE;
                i = i3 + 1;
                iArr3[i2] = iArr[i3];
                i2++;
            }
            i = i3;
        }
        decodeTextCompaction(iArr2, iArr3, i2, sb);
        return i;
    }
}
