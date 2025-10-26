package io.socket.engineio.parser;

import java.io.UnsupportedEncodingException;

public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    static abstract class Coder {
        public int op;
        public byte[] output;

        Coder() {
        }

        public abstract int maxOutputSize(int i);

        public abstract boolean process(byte[] bArr, int i, int i2, boolean z);
    }

    static class Decoder extends Coder {
        private static final int[] DECODE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private static final int[] DECODE_WEBSAFE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        private static final int EQUALS = -2;
        private static final int SKIP = -1;
        private final int[] alphabet;
        private int state;
        private int value;

        public Decoder(int i, byte[] bArr) {
            this.output = bArr;
            this.alphabet = (i & 8) == 0 ? DECODE : DECODE_WEBSAFE;
            this.state = 0;
            this.value = 0;
        }

        public int maxOutputSize(int i) {
            return ((i * 3) / 4) + 10;
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0074, code lost:
            r0 = r13;
         */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x00de  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x00e5  */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x00db A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean process(byte[] r12, int r13, int r14, boolean r15) {
            /*
                r11 = this;
                int r0 = r11.state
                r1 = 0
                r2 = 6
                if (r0 != r2) goto L_0x0007
                return r1
            L_0x0007:
                int r14 = r14 + r13
                int r0 = r11.state
                int r3 = r11.value
                byte[] r4 = r11.output
                int[] r5 = r11.alphabet
                r6 = r3
                r3 = r1
            L_0x0012:
                r7 = 4
                if (r13 >= r14) goto L_0x00db
                if (r0 != 0) goto L_0x005c
            L_0x0017:
                int r8 = r13 + 4
                if (r8 > r14) goto L_0x0058
                byte r6 = r12[r13]
                r6 = r6 & 255(0xff, float:3.57E-43)
                r6 = r5[r6]
                int r6 = r6 << 18
                int r9 = r13 + 1
                byte r9 = r12[r9]
                r9 = r9 & 255(0xff, float:3.57E-43)
                r9 = r5[r9]
                int r9 = r9 << 12
                r6 = r6 | r9
                int r9 = r13 + 2
                byte r9 = r12[r9]
                r9 = r9 & 255(0xff, float:3.57E-43)
                r9 = r5[r9]
                int r9 = r9 << r2
                r6 = r6 | r9
                int r9 = r13 + 3
                byte r9 = r12[r9]
                r9 = r9 & 255(0xff, float:3.57E-43)
                r9 = r5[r9]
                r6 = r6 | r9
                if (r6 < 0) goto L_0x0058
                int r13 = r3 + 2
                byte r9 = (byte) r6
                r4[r13] = r9
                int r13 = r3 + 1
                int r9 = r6 >> 8
                byte r9 = (byte) r9
                r4[r13] = r9
                int r13 = r6 >> 16
                byte r13 = (byte) r13
                r4[r3] = r13
                int r3 = r3 + 3
                r13 = r8
                goto L_0x0017
            L_0x0058:
                if (r13 < r14) goto L_0x005c
                goto L_0x00db
            L_0x005c:
                int r8 = r13 + 1
                byte r13 = r12[r13]
                r13 = r13 & 255(0xff, float:3.57E-43)
                r13 = r5[r13]
                r9 = -2
                r10 = -1
                switch(r0) {
                    case 0: goto L_0x00cd;
                    case 1: goto L_0x00c2;
                    case 2: goto L_0x00ae;
                    case 3: goto L_0x007c;
                    case 4: goto L_0x0070;
                    case 5: goto L_0x006b;
                    default: goto L_0x0069;
                }
            L_0x0069:
                goto L_0x00d8
            L_0x006b:
                if (r13 == r10) goto L_0x00d8
                r11.state = r2
                return r1
            L_0x0070:
                if (r13 != r9) goto L_0x0077
                int r13 = r0 + 1
            L_0x0074:
                r0 = r13
                goto L_0x00d8
            L_0x0077:
                if (r13 == r10) goto L_0x00d8
                r11.state = r2
                return r1
            L_0x007c:
                if (r13 < 0) goto L_0x0097
                int r0 = r6 << 6
                r13 = r13 | r0
                int r0 = r3 + 2
                byte r6 = (byte) r13
                r4[r0] = r6
                int r0 = r3 + 1
                int r6 = r13 >> 8
                byte r6 = (byte) r6
                r4[r0] = r6
                int r0 = r13 >> 16
                byte r0 = (byte) r0
                r4[r3] = r0
                int r3 = r3 + 3
                r6 = r13
                r0 = r1
                goto L_0x00d8
            L_0x0097:
                if (r13 != r9) goto L_0x00a9
                int r13 = r3 + 1
                int r0 = r6 >> 2
                byte r0 = (byte) r0
                r4[r13] = r0
                int r13 = r6 >> 10
                byte r13 = (byte) r13
                r4[r3] = r13
                int r3 = r3 + 2
                r13 = 5
                goto L_0x0074
            L_0x00a9:
                if (r13 == r10) goto L_0x00d8
                r11.state = r2
                return r1
            L_0x00ae:
                if (r13 < 0) goto L_0x00b1
                goto L_0x00c4
            L_0x00b1:
                if (r13 != r9) goto L_0x00bd
                int r13 = r3 + 1
                int r0 = r6 >> 4
                byte r0 = (byte) r0
                r4[r3] = r0
                r3 = r13
                r0 = r7
                goto L_0x00d8
            L_0x00bd:
                if (r13 == r10) goto L_0x00d8
                r11.state = r2
                return r1
            L_0x00c2:
                if (r13 < 0) goto L_0x00c8
            L_0x00c4:
                int r6 = r6 << 6
                r13 = r13 | r6
                goto L_0x00cf
            L_0x00c8:
                if (r13 == r10) goto L_0x00d8
                r11.state = r2
                return r1
            L_0x00cd:
                if (r13 < 0) goto L_0x00d3
            L_0x00cf:
                int r0 = r0 + 1
                r6 = r13
                goto L_0x00d8
            L_0x00d3:
                if (r13 == r10) goto L_0x00d8
                r11.state = r2
                return r1
            L_0x00d8:
                r13 = r8
                goto L_0x0012
            L_0x00db:
                r12 = 1
                if (r15 != 0) goto L_0x00e5
                r11.state = r0
                r11.value = r6
            L_0x00e2:
                r11.op = r3
                return r12
            L_0x00e5:
                switch(r0) {
                    case 0: goto L_0x0107;
                    case 1: goto L_0x0104;
                    case 2: goto L_0x00fb;
                    case 3: goto L_0x00ec;
                    case 4: goto L_0x00e9;
                    default: goto L_0x00e8;
                }
            L_0x00e8:
                goto L_0x0107
            L_0x00e9:
                r11.state = r2
                return r1
            L_0x00ec:
                int r13 = r3 + 1
                int r14 = r6 >> 10
                byte r14 = (byte) r14
                r4[r3] = r14
                int r3 = r13 + 1
                int r14 = r6 >> 2
                byte r14 = (byte) r14
                r4[r13] = r14
                goto L_0x0107
            L_0x00fb:
                int r13 = r3 + 1
                int r14 = r6 >> 4
                byte r14 = (byte) r14
                r4[r3] = r14
                r3 = r13
                goto L_0x0107
            L_0x0104:
                r11.state = r2
                return r1
            L_0x0107:
                r11.state = r0
                goto L_0x00e2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.socket.engineio.parser.Base64.Decoder.process(byte[], int, int, boolean):boolean");
        }
    }

    static class Encoder extends Coder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final byte[] ENCODE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        private static final byte[] ENCODE_WEBSAFE = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        public static final int LINE_GROUPS = 19;
        private final byte[] alphabet;
        private int count;
        public final boolean do_cr;
        public final boolean do_newline;
        public final boolean do_padding;
        private final byte[] tail;
        int tailLen;

        static {
            Class<Base64> cls = Base64.class;
        }

        public Encoder(int i, byte[] bArr) {
            this.output = bArr;
            boolean z = true;
            this.do_padding = (i & 1) == 0;
            this.do_newline = (i & 2) == 0;
            this.do_cr = (i & 4) == 0 ? false : z;
            this.alphabet = (i & 8) == 0 ? ENCODE : ENCODE_WEBSAFE;
            this.tail = new byte[2];
            this.tailLen = 0;
            this.count = this.do_newline ? 19 : -1;
        }

        public int maxOutputSize(int i) {
            return ((i * 8) / 5) + 10;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0056, code lost:
            if (r2 == -1) goto L_0x008e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0058, code lost:
            r4[0] = r3[(r2 >> 18) & 63];
            r4[1] = r3[(r2 >> 12) & 63];
            r4[2] = r3[(r2 >> 6) & 63];
            r4[3] = r3[r2 & 63];
            r5 = r5 - 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0079, code lost:
            if (r5 != 0) goto L_0x008b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x007d, code lost:
            if (r0.do_cr == false) goto L_0x0083;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x007f, code lost:
            r2 = 5;
            r4[4] = 13;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0083, code lost:
            r2 = 4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0084, code lost:
            r5 = r2 + 1;
            r4[r2] = 10;
            r2 = 19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x008b, code lost:
            r2 = r5;
            r5 = 4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x008e, code lost:
            r2 = r5;
            r5 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0090, code lost:
            r8 = r7 + 3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0092, code lost:
            if (r8 > r6) goto L_0x00e9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0094, code lost:
            r7 = (r19[r7 + 2] & 255) | (((r19[r7 + 1] & 255) << 8) | ((r19[r7] & 255) << 16));
            r4[r5] = r3[(r7 >> 18) & 63];
            r4[r5 + 1] = r3[(r7 >> 12) & 63];
            r4[r5 + 2] = r3[(r7 >> 6) & 63];
            r4[r5 + 3] = r3[r7 & 63];
            r5 = r5 + 4;
            r2 = r2 - 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x00d2, code lost:
            if (r2 != 0) goto L_0x00e6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x00d6, code lost:
            if (r0.do_cr == false) goto L_0x00dd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00d8, code lost:
            r2 = r5 + 1;
            r4[r5] = 13;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00dd, code lost:
            r2 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00de, code lost:
            r5 = r2 + 1;
            r4[r2] = 10;
            r7 = r8;
            r2 = 19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00e6, code lost:
            r7 = r8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e9, code lost:
            if (r22 == false) goto L_0x01c7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00f1, code lost:
            if ((r7 - r0.tailLen) != (r6 - 1)) goto L_0x013b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00f5, code lost:
            if (r0.tailLen <= 0) goto L_0x00fd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f7, code lost:
            r1 = r0.tail[0];
            r9 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00fd, code lost:
            r1 = r19[r7];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ff, code lost:
            r1 = (r1 & 255) << 4;
            r0.tailLen -= r9;
            r6 = r5 + 1;
            r4[r5] = r3[(r1 >> 6) & 63];
            r5 = r6 + 1;
            r4[r6] = r3[r1 & 63];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x011b, code lost:
            if (r0.do_padding == false) goto L_0x0127;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x011d, code lost:
            r1 = r5 + 1;
            r4[r5] = 61;
            r5 = r1 + 1;
            r4[r1] = 61;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x0129, code lost:
            if (r0.do_newline == false) goto L_0x01c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x012d, code lost:
            if (r0.do_cr == false) goto L_0x0134;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x012f, code lost:
            r1 = r5 + 1;
            r4[r5] = 13;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x0134, code lost:
            r1 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x0135, code lost:
            r5 = r1 + 1;
            r4[r1] = 10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0140, code lost:
            if ((r7 - r0.tailLen) != (r6 - 2)) goto L_0x01ac;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0145, code lost:
            if (r0.tailLen <= 1) goto L_0x014d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x0147, code lost:
            r6 = r0.tail[0];
            r9 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x014d, code lost:
            r17 = r19[r7];
            r7 = r7 + 1;
            r6 = r17;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x0156, code lost:
            r6 = (r6 & 255) << 10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x015b, code lost:
            if (r0.tailLen <= 0) goto L_0x0165;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x015d, code lost:
            r1 = r0.tail[r9];
            r9 = r9 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x0165, code lost:
            r1 = r19[r7];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x0167, code lost:
            r1 = ((r1 & 255) << 2) | r6;
            r0.tailLen -= r9;
            r6 = r5 + 1;
            r4[r5] = r3[(r1 >> 12) & 63];
            r5 = r6 + 1;
            r4[r6] = r3[(r1 >> 6) & 63];
            r6 = r5 + 1;
            r4[r5] = r3[r1 & 63];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:0x018e, code lost:
            if (r0.do_padding == false) goto L_0x0197;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x0190, code lost:
            r1 = r6 + 1;
            r4[r6] = 61;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:0x0197, code lost:
            r1 = r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x019a, code lost:
            if (r0.do_newline == false) goto L_0x01aa;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x019e, code lost:
            if (r0.do_cr == false) goto L_0x01a5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x01a0, code lost:
            r4[r1] = 13;
            r1 = r1 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:68:0x01a5, code lost:
            r4[r1] = 10;
            r1 = r1 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x01aa, code lost:
            r5 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x01ae, code lost:
            if (r0.do_newline == false) goto L_0x01c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x01b0, code lost:
            if (r5 <= 0) goto L_0x01c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x01b4, code lost:
            if (r2 == 19) goto L_0x01c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x01b8, code lost:
            if (r0.do_cr == false) goto L_0x01bf;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x01ba, code lost:
            r1 = r5 + 1;
            r4[r5] = 13;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x01bf, code lost:
            r1 = r5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x01c0, code lost:
            r4[r1] = 10;
            r5 = r1 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x01c5, code lost:
            r6 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:82:0x01c9, code lost:
            if (r7 != (r6 - 1)) goto L_0x01d8;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:83:0x01cb, code lost:
            r3 = r0.tail;
            r4 = r0.tailLen;
            r0.tailLen = r4 + 1;
            r3[r4] = r19[r7];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:85:0x01d9, code lost:
            if (r7 != (r6 - 2)) goto L_0x01c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:86:0x01db, code lost:
            r3 = r0.tail;
            r4 = r0.tailLen;
            r0.tailLen = r4 + 1;
            r3[r4] = r19[r7];
            r3 = r0.tail;
            r4 = r0.tailLen;
            r0.tailLen = r4 + 1;
            r6 = true;
            r3[r4] = r19[r7 + 1];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:87:0x01f5, code lost:
            r0.op = r5;
            r0.count = r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:88:0x01f9, code lost:
            return r6;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x004a, code lost:
            r0.tailLen = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x004d, code lost:
            r7 = r20;
            r2 = -1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean process(byte[] r19, int r20, int r21, boolean r22) {
            /*
                r18 = this;
                r0 = r18
                byte[] r3 = r0.alphabet
                byte[] r4 = r0.output
                int r5 = r0.count
                int r6 = r21 + r20
                int r7 = r0.tailLen
                r8 = -1
                r9 = 0
                r10 = 1
                switch(r7) {
                    case 0: goto L_0x004d;
                    case 1: goto L_0x002e;
                    case 2: goto L_0x0013;
                    default: goto L_0x0012;
                }
            L_0x0012:
                goto L_0x004d
            L_0x0013:
                int r7 = r20 + 1
                if (r7 > r6) goto L_0x004d
                byte[] r11 = r0.tail
                byte r11 = r11[r9]
                r11 = r11 & 255(0xff, float:3.57E-43)
                int r11 = r11 << 16
                byte[] r12 = r0.tail
                byte r12 = r12[r10]
                r12 = r12 & 255(0xff, float:3.57E-43)
                int r12 = r12 << 8
                r11 = r11 | r12
                byte r2 = r19[r20]
                r2 = r2 & 255(0xff, float:3.57E-43)
                r2 = r2 | r11
                goto L_0x004a
            L_0x002e:
                int r7 = r20 + 2
                if (r7 > r6) goto L_0x004d
                byte[] r7 = r0.tail
                byte r7 = r7[r9]
                r7 = r7 & 255(0xff, float:3.57E-43)
                int r7 = r7 << 16
                int r11 = r20 + 1
                byte r2 = r19[r20]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 << 8
                r2 = r2 | r7
                int r7 = r11 + 1
                byte r11 = r19[r11]
                r11 = r11 & 255(0xff, float:3.57E-43)
                r2 = r2 | r11
            L_0x004a:
                r0.tailLen = r9
                goto L_0x0050
            L_0x004d:
                r7 = r20
                r2 = r8
            L_0x0050:
                r12 = 4
                r13 = 13
                r14 = 10
                r15 = 2
                if (r2 == r8) goto L_0x008e
                int r8 = r2 >> 18
                r8 = r8 & 63
                byte r8 = r3[r8]
                r4[r9] = r8
                int r8 = r2 >> 12
                r8 = r8 & 63
                byte r8 = r3[r8]
                r4[r10] = r8
                int r8 = r2 >> 6
                r8 = r8 & 63
                byte r8 = r3[r8]
                r4[r15] = r8
                r2 = r2 & 63
                byte r2 = r3[r2]
                r8 = 3
                r4[r8] = r2
                int r5 = r5 + -1
                if (r5 != 0) goto L_0x008b
                boolean r2 = r0.do_cr
                if (r2 == 0) goto L_0x0083
                r2 = 5
                r4[r12] = r13
                goto L_0x0084
            L_0x0083:
                r2 = r12
            L_0x0084:
                int r5 = r2 + 1
                r4[r2] = r14
                r2 = 19
                goto L_0x0090
            L_0x008b:
                r2 = r5
                r5 = r12
                goto L_0x0090
            L_0x008e:
                r2 = r5
                r5 = r9
            L_0x0090:
                int r8 = r7 + 3
                if (r8 > r6) goto L_0x00e9
                byte r11 = r19[r7]
                r11 = r11 & 255(0xff, float:3.57E-43)
                int r11 = r11 << 16
                int r16 = r7 + 1
                byte r10 = r19[r16]
                r10 = r10 & 255(0xff, float:3.57E-43)
                int r10 = r10 << 8
                r10 = r10 | r11
                int r7 = r7 + 2
                byte r7 = r19[r7]
                r7 = r7 & 255(0xff, float:3.57E-43)
                r7 = r7 | r10
                int r10 = r7 >> 18
                r10 = r10 & 63
                byte r10 = r3[r10]
                r4[r5] = r10
                int r10 = r5 + 1
                int r11 = r7 >> 12
                r11 = r11 & 63
                byte r11 = r3[r11]
                r4[r10] = r11
                int r10 = r5 + 2
                int r11 = r7 >> 6
                r11 = r11 & 63
                byte r11 = r3[r11]
                r4[r10] = r11
                int r10 = r5 + 3
                r7 = r7 & 63
                byte r7 = r3[r7]
                r4[r10] = r7
                int r5 = r5 + 4
                int r2 = r2 + -1
                if (r2 != 0) goto L_0x00e6
                boolean r2 = r0.do_cr
                if (r2 == 0) goto L_0x00dd
                int r2 = r5 + 1
                r4[r5] = r13
                goto L_0x00de
            L_0x00dd:
                r2 = r5
            L_0x00de:
                int r5 = r2 + 1
                r4[r2] = r14
                r7 = r8
                r2 = 19
                goto L_0x00e7
            L_0x00e6:
                r7 = r8
            L_0x00e7:
                r10 = 1
                goto L_0x0090
            L_0x00e9:
                if (r22 == 0) goto L_0x01c7
                int r8 = r0.tailLen
                int r8 = r7 - r8
                int r10 = r6 + -1
                if (r8 != r10) goto L_0x013b
                int r6 = r0.tailLen
                if (r6 <= 0) goto L_0x00fd
                byte[] r1 = r0.tail
                byte r1 = r1[r9]
                r9 = 1
                goto L_0x00ff
            L_0x00fd:
                byte r1 = r19[r7]
            L_0x00ff:
                r1 = r1 & 255(0xff, float:3.57E-43)
                int r1 = r1 << r12
                int r6 = r0.tailLen
                int r6 = r6 - r9
                r0.tailLen = r6
                int r6 = r5 + 1
                int r7 = r1 >> 6
                r7 = r7 & 63
                byte r7 = r3[r7]
                r4[r5] = r7
                int r5 = r6 + 1
                r1 = r1 & 63
                byte r1 = r3[r1]
                r4[r6] = r1
                boolean r1 = r0.do_padding
                if (r1 == 0) goto L_0x0127
                int r1 = r5 + 1
                r3 = 61
                r4[r5] = r3
                int r5 = r1 + 1
                r4[r1] = r3
            L_0x0127:
                boolean r1 = r0.do_newline
                if (r1 == 0) goto L_0x01c5
                boolean r1 = r0.do_cr
                if (r1 == 0) goto L_0x0134
                int r1 = r5 + 1
                r4[r5] = r13
                goto L_0x0135
            L_0x0134:
                r1 = r5
            L_0x0135:
                int r5 = r1 + 1
                r4[r1] = r14
                goto L_0x01c5
            L_0x013b:
                int r8 = r0.tailLen
                int r8 = r7 - r8
                int r6 = r6 - r15
                if (r8 != r6) goto L_0x01ac
                int r6 = r0.tailLen
                r8 = 1
                if (r6 <= r8) goto L_0x014d
                byte[] r6 = r0.tail
                byte r6 = r6[r9]
                r9 = 1
                goto L_0x0156
            L_0x014d:
                int r6 = r7 + 1
                byte r7 = r19[r7]
                r17 = r7
                r7 = r6
                r6 = r17
            L_0x0156:
                r6 = r6 & 255(0xff, float:3.57E-43)
                int r6 = r6 << r14
                int r8 = r0.tailLen
                if (r8 <= 0) goto L_0x0165
                byte[] r1 = r0.tail
                int r7 = r9 + 1
                byte r1 = r1[r9]
                r9 = r7
                goto L_0x0167
            L_0x0165:
                byte r1 = r19[r7]
            L_0x0167:
                r1 = r1 & 255(0xff, float:3.57E-43)
                int r1 = r1 << r15
                r1 = r1 | r6
                int r6 = r0.tailLen
                int r6 = r6 - r9
                r0.tailLen = r6
                int r6 = r5 + 1
                int r7 = r1 >> 12
                r7 = r7 & 63
                byte r7 = r3[r7]
                r4[r5] = r7
                int r5 = r6 + 1
                int r7 = r1 >> 6
                r7 = r7 & 63
                byte r7 = r3[r7]
                r4[r6] = r7
                int r6 = r5 + 1
                r1 = r1 & 63
                byte r1 = r3[r1]
                r4[r5] = r1
                boolean r1 = r0.do_padding
                if (r1 == 0) goto L_0x0197
                int r1 = r6 + 1
                r3 = 61
                r4[r6] = r3
                goto L_0x0198
            L_0x0197:
                r1 = r6
            L_0x0198:
                boolean r3 = r0.do_newline
                if (r3 == 0) goto L_0x01aa
                boolean r3 = r0.do_cr
                if (r3 == 0) goto L_0x01a5
                int r3 = r1 + 1
                r4[r1] = r13
                r1 = r3
            L_0x01a5:
                int r3 = r1 + 1
                r4[r1] = r14
                r1 = r3
            L_0x01aa:
                r5 = r1
                goto L_0x01c5
            L_0x01ac:
                boolean r1 = r0.do_newline
                if (r1 == 0) goto L_0x01c5
                if (r5 <= 0) goto L_0x01c5
                r1 = 19
                if (r2 == r1) goto L_0x01c5
                boolean r1 = r0.do_cr
                if (r1 == 0) goto L_0x01bf
                int r1 = r5 + 1
                r4[r5] = r13
                goto L_0x01c0
            L_0x01bf:
                r1 = r5
            L_0x01c0:
                int r3 = r1 + 1
                r4[r1] = r14
                r5 = r3
            L_0x01c5:
                r6 = 1
                goto L_0x01f5
            L_0x01c7:
                int r3 = r6 + -1
                if (r7 != r3) goto L_0x01d8
                byte[] r3 = r0.tail
                int r4 = r0.tailLen
                int r6 = r4 + 1
                r0.tailLen = r6
                byte r1 = r19[r7]
                r3[r4] = r1
                goto L_0x01c5
            L_0x01d8:
                int r6 = r6 - r15
                if (r7 != r6) goto L_0x01c5
                byte[] r3 = r0.tail
                int r4 = r0.tailLen
                int r6 = r4 + 1
                r0.tailLen = r6
                byte r6 = r19[r7]
                r3[r4] = r6
                byte[] r3 = r0.tail
                int r4 = r0.tailLen
                int r6 = r4 + 1
                r0.tailLen = r6
                r6 = 1
                int r7 = r7 + r6
                byte r1 = r19[r7]
                r3[r4] = r1
            L_0x01f5:
                r0.op = r5
                r0.count = r2
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.socket.engineio.parser.Base64.Encoder.process(byte[], int, int, boolean):boolean");
        }
    }

    private Base64() {
    }

    public static byte[] decode(String str, int i) {
        return decode(str.getBytes(), i);
    }

    public static byte[] decode(byte[] bArr, int i) {
        return decode(bArr, 0, bArr.length, i);
    }

    public static byte[] decode(byte[] bArr, int i, int i2, int i3) {
        Decoder decoder = new Decoder(i3, new byte[((i2 * 3) / 4)]);
        if (!decoder.process(bArr, i, i2, true)) {
            throw new IllegalArgumentException("bad base-64");
        } else if (decoder.op == decoder.output.length) {
            return decoder.output;
        } else {
            byte[] bArr2 = new byte[decoder.op];
            System.arraycopy(decoder.output, 0, bArr2, 0, decoder.op);
            return bArr2;
        }
    }

    public static byte[] encode(byte[] bArr, int i) {
        return encode(bArr, 0, bArr.length, i);
    }

    public static byte[] encode(byte[] bArr, int i, int i2, int i3) {
        Encoder encoder = new Encoder(i3, (byte[]) null);
        int i4 = (i2 / 3) * 4;
        if (!encoder.do_padding) {
            switch (i2 % 3) {
                case 1:
                    i4 += 2;
                    break;
                case 2:
                    i4 += 3;
                    break;
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (encoder.do_newline && i2 > 0) {
            i4 += (((i2 - 1) / 57) + 1) * (encoder.do_cr ? 2 : 1);
        }
        encoder.output = new byte[i4];
        encoder.process(bArr, i, i2, true);
        return encoder.output;
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(encode(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public static String encodeToString(byte[] bArr, int i, int i2, int i3) {
        try {
            return new String(encode(bArr, i, i2, i3), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
