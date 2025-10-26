package com.a.a.d.d.a;

import android.support.v4.internal.view.SupportMenu;
import android.support.v4.view.MotionEventCompat;
import android.util.Log;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class l {
    private static final byte[] a;
    private static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    private final c c;

    public enum a {
        GIF(true),
        JPEG(false),
        PNG_A(true),
        PNG(false),
        UNKNOWN(false);
        
        private final boolean f;

        private a(boolean z) {
            this.f = z;
        }

        public boolean a() {
            return this.f;
        }
    }

    private static class b {
        private final ByteBuffer a;

        public b(byte[] bArr) {
            this.a = ByteBuffer.wrap(bArr);
            this.a.order(ByteOrder.BIG_ENDIAN);
        }

        public int a() {
            return this.a.array().length;
        }

        public int a(int i) {
            return this.a.getInt(i);
        }

        public void a(ByteOrder byteOrder) {
            this.a.order(byteOrder);
        }

        public short b(int i) {
            return this.a.getShort(i);
        }
    }

    private static class c {
        private final InputStream a;

        public c(InputStream inputStream) {
            this.a = inputStream;
        }

        public int a() {
            return (this.a.read() & 255) | ((this.a.read() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        }

        public int a(byte[] bArr) {
            int length = bArr.length;
            while (length > 0) {
                int read = this.a.read(bArr, bArr.length - length, length);
                if (read == -1) {
                    break;
                }
                length -= read;
            }
            return bArr.length - length;
        }

        public long a(long j) {
            if (j < 0) {
                return 0;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.a.skip(j2);
                if (skip <= 0) {
                    if (this.a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }

        public short b() {
            return (short) (this.a.read() & 255);
        }

        public int c() {
            return this.a.read();
        }
    }

    static {
        byte[] bArr = new byte[0];
        try {
            bArr = "Exif\u0000\u0000".getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
        a = bArr;
    }

    public l(InputStream inputStream) {
        this.c = new c(inputStream);
    }

    private static int a(int i, int i2) {
        return i + 2 + (12 * i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int a(com.a.a.d.d.a.l.b r11) {
        /*
            java.lang.String r0 = "Exif\u0000\u0000"
            int r0 = r0.length()
            short r1 = r11.b(r0)
            r2 = 3
            r3 = 19789(0x4d4d, float:2.773E-41)
            if (r1 != r3) goto L_0x0012
        L_0x000f:
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            goto L_0x0038
        L_0x0012:
            r3 = 18761(0x4949, float:2.629E-41)
            if (r1 != r3) goto L_0x0019
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            goto L_0x0038
        L_0x0019:
            java.lang.String r3 = "ImageHeaderParser"
            boolean r3 = android.util.Log.isLoggable(r3, r2)
            if (r3 == 0) goto L_0x000f
            java.lang.String r3 = "ImageHeaderParser"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unknown endianness = "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            android.util.Log.d(r3, r1)
            goto L_0x000f
        L_0x0038:
            r11.a((java.nio.ByteOrder) r1)
            int r1 = r0 + 4
            int r1 = r11.a((int) r1)
            int r1 = r1 + r0
            short r0 = r11.b(r1)
            r3 = 0
        L_0x0047:
            if (r3 >= r0) goto L_0x014c
            int r4 = a(r1, r3)
            short r5 = r11.b(r4)
            r6 = 274(0x112, float:3.84E-43)
            if (r5 == r6) goto L_0x0057
            goto L_0x0148
        L_0x0057:
            int r6 = r4 + 2
            short r6 = r11.b(r6)
            r7 = 1
            if (r6 < r7) goto L_0x012a
            r7 = 12
            if (r6 <= r7) goto L_0x0066
            goto L_0x012a
        L_0x0066:
            int r7 = r4 + 4
            int r7 = r11.a((int) r7)
            if (r7 >= 0) goto L_0x007c
            java.lang.String r4 = "ImageHeaderParser"
            boolean r4 = android.util.Log.isLoggable(r4, r2)
            if (r4 == 0) goto L_0x0148
            java.lang.String r4 = "ImageHeaderParser"
            java.lang.String r5 = "Negative tiff component count"
            goto L_0x0145
        L_0x007c:
            java.lang.String r8 = "ImageHeaderParser"
            boolean r8 = android.util.Log.isLoggable(r8, r2)
            if (r8 == 0) goto L_0x00b2
            java.lang.String r8 = "ImageHeaderParser"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Got tagIndex="
            r9.append(r10)
            r9.append(r3)
            java.lang.String r10 = " tagType="
            r9.append(r10)
            r9.append(r5)
            java.lang.String r10 = " formatCode="
            r9.append(r10)
            r9.append(r6)
            java.lang.String r10 = " componentCount="
            r9.append(r10)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r8, r9)
        L_0x00b2:
            int[] r8 = b
            r8 = r8[r6]
            int r7 = r7 + r8
            r8 = 4
            if (r7 <= r8) goto L_0x00cd
            java.lang.String r4 = "ImageHeaderParser"
            boolean r4 = android.util.Log.isLoggable(r4, r2)
            if (r4 == 0) goto L_0x0148
            java.lang.String r4 = "ImageHeaderParser"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "Got byte count > 4, not orientation, continuing, formatCode="
            goto L_0x013b
        L_0x00cd:
            int r4 = r4 + 8
            if (r4 < 0) goto L_0x0103
            int r6 = r11.a()
            if (r4 <= r6) goto L_0x00d8
            goto L_0x0103
        L_0x00d8:
            if (r7 < 0) goto L_0x00e7
            int r7 = r7 + r4
            int r6 = r11.a()
            if (r7 <= r6) goto L_0x00e2
            goto L_0x00e7
        L_0x00e2:
            short r11 = r11.b(r4)
            return r11
        L_0x00e7:
            java.lang.String r4 = "ImageHeaderParser"
            boolean r4 = android.util.Log.isLoggable(r4, r2)
            if (r4 == 0) goto L_0x0148
            java.lang.String r4 = "ImageHeaderParser"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Illegal number of bytes for TI tag data tagType="
            r6.append(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            goto L_0x0145
        L_0x0103:
            java.lang.String r6 = "ImageHeaderParser"
            boolean r6 = android.util.Log.isLoggable(r6, r2)
            if (r6 == 0) goto L_0x0148
            java.lang.String r6 = "ImageHeaderParser"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Illegal tagValueOffset="
            r7.append(r8)
            r7.append(r4)
            java.lang.String r4 = " tagType="
            r7.append(r4)
            r7.append(r5)
            java.lang.String r4 = r7.toString()
            android.util.Log.d(r6, r4)
            goto L_0x0148
        L_0x012a:
            java.lang.String r4 = "ImageHeaderParser"
            boolean r4 = android.util.Log.isLoggable(r4, r2)
            if (r4 == 0) goto L_0x0148
            java.lang.String r4 = "ImageHeaderParser"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "Got invalid format code="
        L_0x013b:
            r5.append(r7)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
        L_0x0145:
            android.util.Log.d(r4, r5)
        L_0x0148:
            int r3 = r3 + 1
            goto L_0x0047
        L_0x014c:
            r11 = -1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.d.a.l.a(com.a.a.d.d.a.l$b):int");
    }

    private static boolean a(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    private byte[] d() {
        short b2;
        int a2;
        long j;
        long a3;
        do {
            short b3 = this.c.b();
            if (b3 != 255) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unknown segmentId=" + b3);
                }
                return null;
            }
            b2 = this.c.b();
            if (b2 == 218) {
                return null;
            }
            if (b2 == 217) {
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return null;
            }
            a2 = this.c.a() - 2;
            if (b2 != 225) {
                j = (long) a2;
                a3 = this.c.a(j);
            } else {
                byte[] bArr = new byte[a2];
                int a4 = this.c.a(bArr);
                if (a4 == a2) {
                    return bArr;
                }
                if (Log.isLoggable("ImageHeaderParser", 3)) {
                    Log.d("ImageHeaderParser", "Unable to read segment data, type: " + b2 + ", length: " + a2 + ", actually read: " + a4);
                }
                return null;
            }
        } while (a3 == j);
        if (Log.isLoggable("ImageHeaderParser", 3)) {
            Log.d("ImageHeaderParser", "Unable to skip enough data, type: " + b2 + ", wanted to skip: " + a2 + ", but actually skipped: " + a3);
        }
        return null;
    }

    public boolean a() {
        return b().a();
    }

    public a b() {
        int a2 = this.c.a();
        if (a2 == 65496) {
            return a.JPEG;
        }
        int a3 = ((a2 << 16) & SupportMenu.CATEGORY_MASK) | (this.c.a() & SupportMenu.USER_MASK);
        if (a3 != -1991225785) {
            return (a3 >> 8) == 4671814 ? a.GIF : a.UNKNOWN;
        }
        this.c.a(21);
        return this.c.c() >= 3 ? a.PNG_A : a.PNG;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003f A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int c() {
        /*
            r6 = this;
            com.a.a.d.d.a.l$c r0 = r6.c
            int r0 = r0.a()
            boolean r0 = a((int) r0)
            r1 = -1
            if (r0 != 0) goto L_0x000e
            return r1
        L_0x000e:
            byte[] r6 = r6.d()
            r0 = 0
            if (r6 == 0) goto L_0x001d
            int r2 = r6.length
            byte[] r3 = a
            int r3 = r3.length
            if (r2 <= r3) goto L_0x001d
            r2 = 1
            goto L_0x001e
        L_0x001d:
            r2 = r0
        L_0x001e:
            if (r2 == 0) goto L_0x0032
            r3 = r0
        L_0x0021:
            byte[] r4 = a
            int r4 = r4.length
            if (r3 >= r4) goto L_0x0032
            byte r4 = r6[r3]
            byte[] r5 = a
            byte r5 = r5[r3]
            if (r4 == r5) goto L_0x002f
            goto L_0x0033
        L_0x002f:
            int r3 = r3 + 1
            goto L_0x0021
        L_0x0032:
            r0 = r2
        L_0x0033:
            if (r0 == 0) goto L_0x003f
            com.a.a.d.d.a.l$b r0 = new com.a.a.d.d.a.l$b
            r0.<init>(r6)
            int r6 = a((com.a.a.d.d.a.l.b) r0)
            return r6
        L_0x003f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.d.d.a.l.c():int");
    }
}
