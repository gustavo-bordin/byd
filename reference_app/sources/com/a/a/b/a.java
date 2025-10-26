package com.a.a.b;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

public class a {
    private static final String a = "a";
    private static final Bitmap.Config b = Bitmap.Config.ARGB_8888;
    private int[] c;
    private final int[] d = new int[256];
    private ByteBuffer e;
    private final byte[] f = new byte[256];
    private short[] g;
    private byte[] h;
    private byte[] i;
    private byte[] j;
    private int[] k;
    private int l;
    private byte[] m;
    private c n;
    private C0007a o;
    private Bitmap p;
    private boolean q;
    private int r;

    /* renamed from: com.a.a.b.a$a  reason: collision with other inner class name */
    public interface C0007a {
        Bitmap a(int i, int i2, Bitmap.Config config);

        void a(Bitmap bitmap);
    }

    public a(C0007a aVar) {
        this.o = aVar;
        this.n = new c();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r13.n.j == r14.h) goto L_0x002f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Bitmap a(com.a.a.b.b r14, com.a.a.b.b r15) {
        /*
            r13 = this;
            com.a.a.b.c r0 = r13.n
            int r0 = r0.f
            com.a.a.b.c r1 = r13.n
            int r9 = r1.g
            int[] r10 = r13.k
            r11 = 0
            if (r15 != 0) goto L_0x0010
            java.util.Arrays.fill(r10, r11)
        L_0x0010:
            r12 = 2
            if (r15 == 0) goto L_0x005e
            int r1 = r15.g
            if (r1 <= 0) goto L_0x005e
            int r1 = r15.g
            if (r1 != r12) goto L_0x0049
            boolean r1 = r14.f
            if (r1 != 0) goto L_0x002f
            com.a.a.b.c r1 = r13.n
            int r1 = r1.l
            int[] r2 = r14.k
            if (r2 == 0) goto L_0x0030
            com.a.a.b.c r2 = r13.n
            int r2 = r2.j
            int r3 = r14.h
            if (r2 != r3) goto L_0x0030
        L_0x002f:
            r1 = r11
        L_0x0030:
            int r2 = r15.b
            int r2 = r2 * r0
            int r3 = r15.a
            int r2 = r2 + r3
            int r3 = r15.d
            int r3 = r3 * r0
            int r3 = r3 + r2
        L_0x003a:
            if (r2 >= r3) goto L_0x005e
            int r4 = r15.c
            int r4 = r4 + r2
            r5 = r2
        L_0x0040:
            if (r5 >= r4) goto L_0x0047
            r10[r5] = r1
            int r5 = r5 + 1
            goto L_0x0040
        L_0x0047:
            int r2 = r2 + r0
            goto L_0x003a
        L_0x0049:
            int r15 = r15.g
            r1 = 3
            if (r15 != r1) goto L_0x005e
            android.graphics.Bitmap r15 = r13.p
            if (r15 == 0) goto L_0x005e
            android.graphics.Bitmap r1 = r13.p
            r3 = 0
            r5 = 0
            r6 = 0
            r2 = r10
            r4 = r0
            r7 = r0
            r8 = r9
            r1.getPixels(r2, r3, r4, r5, r6, r7, r8)
        L_0x005e:
            r13.a((com.a.a.b.b) r14)
            r15 = 8
            r1 = 1
            r3 = r15
            r2 = r1
            r15 = r11
        L_0x0067:
            int r4 = r14.d
            if (r11 >= r4) goto L_0x00c3
            boolean r4 = r14.e
            if (r4 == 0) goto L_0x0084
            int r4 = r14.d
            r5 = 4
            if (r15 < r4) goto L_0x0081
            int r2 = r2 + 1
            switch(r2) {
                case 2: goto L_0x0080;
                case 3: goto L_0x007d;
                case 4: goto L_0x007a;
                default: goto L_0x0079;
            }
        L_0x0079:
            goto L_0x0081
        L_0x007a:
            r15 = r1
            r3 = r12
            goto L_0x0081
        L_0x007d:
            r3 = r5
            r15 = r12
            goto L_0x0081
        L_0x0080:
            r15 = r5
        L_0x0081:
            int r4 = r15 + r3
            goto L_0x0086
        L_0x0084:
            r4 = r15
            r15 = r11
        L_0x0086:
            int r5 = r14.b
            int r15 = r15 + r5
            com.a.a.b.c r5 = r13.n
            int r5 = r5.g
            if (r15 >= r5) goto L_0x00bf
            com.a.a.b.c r5 = r13.n
            int r5 = r5.f
            int r15 = r15 * r5
            int r5 = r14.a
            int r5 = r5 + r15
            int r6 = r14.c
            int r6 = r6 + r5
            com.a.a.b.c r7 = r13.n
            int r7 = r7.f
            int r7 = r7 + r15
            if (r7 >= r6) goto L_0x00a6
            com.a.a.b.c r6 = r13.n
            int r6 = r6.f
            int r6 = r6 + r15
        L_0x00a6:
            int r15 = r14.c
            int r15 = r15 * r11
        L_0x00a9:
            if (r5 >= r6) goto L_0x00bf
            byte[] r7 = r13.j
            int r8 = r15 + 1
            byte r15 = r7[r15]
            r15 = r15 & 255(0xff, float:3.57E-43)
            int[] r7 = r13.c
            r15 = r7[r15]
            if (r15 == 0) goto L_0x00bb
            r10[r5] = r15
        L_0x00bb:
            int r5 = r5 + 1
            r15 = r8
            goto L_0x00a9
        L_0x00bf:
            int r11 = r11 + 1
            r15 = r4
            goto L_0x0067
        L_0x00c3:
            boolean r15 = r13.q
            if (r15 == 0) goto L_0x00e5
            int r15 = r14.g
            if (r15 == 0) goto L_0x00cf
            int r14 = r14.g
            if (r14 != r1) goto L_0x00e5
        L_0x00cf:
            android.graphics.Bitmap r14 = r13.p
            if (r14 != 0) goto L_0x00d9
            android.graphics.Bitmap r14 = r13.j()
            r13.p = r14
        L_0x00d9:
            android.graphics.Bitmap r1 = r13.p
            r3 = 0
            r5 = 0
            r6 = 0
            r2 = r10
            r4 = r0
            r7 = r0
            r8 = r9
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
        L_0x00e5:
            android.graphics.Bitmap r13 = r13.j()
            r3 = 0
            r5 = 0
            r6 = 0
            r1 = r13
            r2 = r10
            r4 = r0
            r7 = r0
            r8 = r9
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.b.a.a(com.a.a.b.b, com.a.a.b.b):android.graphics.Bitmap");
    }

    @TargetApi(12)
    private static void a(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 12) {
            bitmap.setHasAlpha(true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v7, resolved type: byte} */
    /* JADX WARNING: Incorrect type for immutable var: ssa=short, code=int, for r2v17, types: [short] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.a.a.b.b r29) {
        /*
            r28 = this;
            r0 = r28
            r1 = r29
            if (r1 == 0) goto L_0x000d
            java.nio.ByteBuffer r2 = r0.e
            int r3 = r1.j
            r2.position(r3)
        L_0x000d:
            if (r1 != 0) goto L_0x0019
            com.a.a.b.c r1 = r0.n
            int r1 = r1.f
            com.a.a.b.c r2 = r0.n
            int r2 = r2.g
            int r1 = r1 * r2
            goto L_0x001e
        L_0x0019:
            int r2 = r1.c
            int r1 = r1.d
            int r1 = r1 * r2
        L_0x001e:
            byte[] r2 = r0.j
            if (r2 == 0) goto L_0x0027
            byte[] r2 = r0.j
            int r2 = r2.length
            if (r2 >= r1) goto L_0x002b
        L_0x0027:
            byte[] r2 = new byte[r1]
            r0.j = r2
        L_0x002b:
            short[] r2 = r0.g
            r3 = 4096(0x1000, float:5.74E-42)
            if (r2 != 0) goto L_0x0035
            short[] r2 = new short[r3]
            r0.g = r2
        L_0x0035:
            byte[] r2 = r0.h
            if (r2 != 0) goto L_0x003d
            byte[] r2 = new byte[r3]
            r0.h = r2
        L_0x003d:
            byte[] r2 = r0.i
            if (r2 != 0) goto L_0x0047
            r2 = 4097(0x1001, float:5.741E-42)
            byte[] r2 = new byte[r2]
            r0.i = r2
        L_0x0047:
            int r2 = r28.h()
            r4 = 1
            int r5 = r4 << r2
            int r6 = r5 + 1
            int r7 = r5 + 2
            int r2 = r2 + r4
            int r8 = r4 << r2
            int r8 = r8 - r4
            r9 = 0
            r10 = r9
        L_0x0058:
            if (r10 >= r5) goto L_0x0066
            short[] r11 = r0.g
            r11[r10] = r9
            byte[] r11 = r0.h
            byte r12 = (byte) r10
            r11[r10] = r12
            int r10 = r10 + 1
            goto L_0x0058
        L_0x0066:
            r10 = -1
            r21 = r2
            r19 = r7
            r20 = r8
            r11 = r9
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = r17
            r22 = r10
        L_0x007a:
            if (r11 >= r1) goto L_0x0177
            r9 = 3
            if (r12 != 0) goto L_0x008a
            int r12 = r28.i()
            if (r12 > 0) goto L_0x0089
            r0.r = r9
            goto L_0x0177
        L_0x0089:
            r15 = 0
        L_0x008a:
            byte[] r3 = r0.f
            byte r3 = r3[r15]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << r16
            int r14 = r14 + r3
            int r16 = r16 + 8
            int r15 = r15 + r4
            int r12 = r12 + r10
            r3 = r16
            r23 = r17
            r4 = r22
            r16 = r11
            r17 = r13
            r13 = r19
            r11 = r21
        L_0x00a5:
            if (r3 < r11) goto L_0x015b
            r10 = r14 & r20
            int r14 = r14 >> r11
            int r3 = r3 - r11
            if (r10 != r5) goto L_0x00b4
            r11 = r2
            r13 = r7
            r20 = r8
            r4 = -1
        L_0x00b2:
            r10 = -1
            goto L_0x00a5
        L_0x00b4:
            if (r10 <= r13) goto L_0x00b9
            r0.r = r9
            goto L_0x00bb
        L_0x00b9:
            if (r10 != r6) goto L_0x00ce
        L_0x00bb:
            r22 = r4
            r21 = r11
            r19 = r13
            r11 = r16
            r13 = r17
            r17 = r23
            r4 = 1
            r9 = 0
            r10 = -1
            r16 = r3
            goto L_0x0173
        L_0x00ce:
            r9 = -1
            if (r4 != r9) goto L_0x00e2
            byte[] r4 = r0.i
            int r19 = r18 + 1
            byte[] r9 = r0.h
            byte r9 = r9[r10]
            r4[r18] = r9
            r4 = r10
            r23 = r4
            r18 = r19
        L_0x00e0:
            r9 = 3
            goto L_0x00b2
        L_0x00e2:
            if (r10 < r13) goto L_0x00f3
            byte[] r9 = r0.i
            int r19 = r18 + 1
            r24 = r2
            r2 = r23
            byte r2 = (byte) r2
            r9[r18] = r2
            r2 = r4
            r18 = r19
            goto L_0x00f6
        L_0x00f3:
            r24 = r2
            r2 = r10
        L_0x00f6:
            if (r2 < r5) goto L_0x010d
            byte[] r9 = r0.i
            int r19 = r18 + 1
            r25 = r3
            byte[] r3 = r0.h
            byte r3 = r3[r2]
            r9[r18] = r3
            short[] r3 = r0.g
            short r2 = r3[r2]
            r18 = r19
            r3 = r25
            goto L_0x00f6
        L_0x010d:
            r25 = r3
            byte[] r3 = r0.h
            byte r2 = r3[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            byte[] r3 = r0.i
            int r9 = r18 + 1
            r26 = r5
            byte r5 = (byte) r2
            r3[r18] = r5
            r3 = 4096(0x1000, float:5.74E-42)
            if (r13 >= r3) goto L_0x013c
            short[] r3 = r0.g
            short r4 = (short) r4
            r3[r13] = r4
            byte[] r3 = r0.h
            r3[r13] = r5
            int r13 = r13 + 1
            r3 = r13 & r20
            if (r3 != 0) goto L_0x013a
            r3 = 4096(0x1000, float:5.74E-42)
            if (r13 >= r3) goto L_0x013c
            int r11 = r11 + 1
            int r20 = r20 + r13
            goto L_0x013c
        L_0x013a:
            r3 = 4096(0x1000, float:5.74E-42)
        L_0x013c:
            r18 = r9
        L_0x013e:
            if (r18 <= 0) goto L_0x0151
            int r18 = r18 + -1
            byte[] r4 = r0.j
            int r5 = r17 + 1
            byte[] r9 = r0.i
            byte r9 = r9[r18]
            r4[r17] = r9
            int r16 = r16 + 1
            r17 = r5
            goto L_0x013e
        L_0x0151:
            r23 = r2
            r4 = r10
            r2 = r24
            r3 = r25
            r5 = r26
            goto L_0x00e0
        L_0x015b:
            r24 = r2
            r26 = r5
            r2 = r23
            r22 = r4
            r21 = r11
            r19 = r13
            r11 = r16
            r13 = r17
            r4 = 1
            r9 = 0
            r17 = r2
            r16 = r3
            r2 = r24
        L_0x0173:
            r3 = 4096(0x1000, float:5.74E-42)
            goto L_0x007a
        L_0x0177:
            if (r13 >= r1) goto L_0x0181
            byte[] r2 = r0.j
            r3 = 0
            r2[r13] = r3
            int r13 = r13 + 1
            goto L_0x0177
        L_0x0181:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.b.a.a(com.a.a.b.b):void");
    }

    private int h() {
        try {
            return this.e.get() & 255;
        } catch (Exception unused) {
            this.r = 1;
            return 0;
        }
    }

    private int i() {
        int h2 = h();
        int i2 = 0;
        if (h2 > 0) {
            while (i2 < h2) {
                int i3 = h2 - i2;
                try {
                    this.e.get(this.f, i2, i3);
                    i2 += i3;
                } catch (Exception e2) {
                    Log.w(a, "Error Reading Block", e2);
                    this.r = 1;
                }
            }
        }
        return i2;
    }

    private Bitmap j() {
        Bitmap a2 = this.o.a(this.n.f, this.n.g, b);
        if (a2 == null) {
            a2 = Bitmap.createBitmap(this.n.f, this.n.g, b);
        }
        a(a2);
        return a2;
    }

    public int a(int i2) {
        if (i2 < 0 || i2 >= this.n.c) {
            return -1;
        }
        return this.n.e.get(i2).i;
    }

    public void a() {
        this.l = (this.l + 1) % this.n.c;
    }

    public void a(c cVar, byte[] bArr) {
        this.n = cVar;
        this.m = bArr;
        this.r = 0;
        this.l = -1;
        this.e = ByteBuffer.wrap(bArr);
        this.e.rewind();
        this.e.order(ByteOrder.LITTLE_ENDIAN);
        this.q = false;
        Iterator<b> it = cVar.e.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().g == 3) {
                    this.q = true;
                    break;
                }
            } else {
                break;
            }
        }
        this.j = new byte[(cVar.f * cVar.g)];
        this.k = new int[(cVar.f * cVar.g)];
    }

    public int b() {
        if (this.n.c <= 0 || this.l < 0) {
            return -1;
        }
        return a(this.l);
    }

    public int c() {
        return this.n.c;
    }

    public int d() {
        return this.l;
    }

    public int e() {
        if (this.n.m == -1) {
            return 1;
        }
        if (this.n.m == 0) {
            return 0;
        }
        return this.n.m + 1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c9, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized android.graphics.Bitmap f() {
        /*
            r7 = this;
            monitor-enter(r7)
            com.a.a.b.c r0 = r7.n     // Catch:{ all -> 0x00ca }
            int r0 = r0.c     // Catch:{ all -> 0x00ca }
            r1 = 3
            r2 = 1
            if (r0 <= 0) goto L_0x000d
            int r0 = r7.l     // Catch:{ all -> 0x00ca }
            if (r0 >= 0) goto L_0x003b
        L_0x000d:
            java.lang.String r0 = a     // Catch:{ all -> 0x00ca }
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00ca }
            if (r0 == 0) goto L_0x0039
            java.lang.String r0 = a     // Catch:{ all -> 0x00ca }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ca }
            r3.<init>()     // Catch:{ all -> 0x00ca }
            java.lang.String r4 = "unable to decode frame, frameCount="
            r3.append(r4)     // Catch:{ all -> 0x00ca }
            com.a.a.b.c r4 = r7.n     // Catch:{ all -> 0x00ca }
            int r4 = r4.c     // Catch:{ all -> 0x00ca }
            r3.append(r4)     // Catch:{ all -> 0x00ca }
            java.lang.String r4 = " framePointer="
            r3.append(r4)     // Catch:{ all -> 0x00ca }
            int r4 = r7.l     // Catch:{ all -> 0x00ca }
            r3.append(r4)     // Catch:{ all -> 0x00ca }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00ca }
            android.util.Log.d(r0, r3)     // Catch:{ all -> 0x00ca }
        L_0x0039:
            r7.r = r2     // Catch:{ all -> 0x00ca }
        L_0x003b:
            int r0 = r7.r     // Catch:{ all -> 0x00ca }
            r3 = 0
            if (r0 == r2) goto L_0x00a8
            int r0 = r7.r     // Catch:{ all -> 0x00ca }
            r4 = 2
            if (r0 != r4) goto L_0x0046
            goto L_0x00a8
        L_0x0046:
            r0 = 0
            r7.r = r0     // Catch:{ all -> 0x00ca }
            com.a.a.b.c r4 = r7.n     // Catch:{ all -> 0x00ca }
            java.util.List<com.a.a.b.b> r4 = r4.e     // Catch:{ all -> 0x00ca }
            int r5 = r7.l     // Catch:{ all -> 0x00ca }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x00ca }
            com.a.a.b.b r4 = (com.a.a.b.b) r4     // Catch:{ all -> 0x00ca }
            int r5 = r7.l     // Catch:{ all -> 0x00ca }
            int r5 = r5 - r2
            if (r5 < 0) goto L_0x0065
            com.a.a.b.c r6 = r7.n     // Catch:{ all -> 0x00ca }
            java.util.List<com.a.a.b.b> r6 = r6.e     // Catch:{ all -> 0x00ca }
            java.lang.Object r5 = r6.get(r5)     // Catch:{ all -> 0x00ca }
            com.a.a.b.b r5 = (com.a.a.b.b) r5     // Catch:{ all -> 0x00ca }
            goto L_0x0066
        L_0x0065:
            r5 = r3
        L_0x0066:
            int[] r6 = r4.k     // Catch:{ all -> 0x00ca }
            if (r6 == 0) goto L_0x006d
            int[] r6 = r4.k     // Catch:{ all -> 0x00ca }
            goto L_0x0071
        L_0x006d:
            com.a.a.b.c r6 = r7.n     // Catch:{ all -> 0x00ca }
            int[] r6 = r6.a     // Catch:{ all -> 0x00ca }
        L_0x0071:
            r7.c = r6     // Catch:{ all -> 0x00ca }
            int[] r6 = r7.c     // Catch:{ all -> 0x00ca }
            if (r6 != 0) goto L_0x008a
            java.lang.String r0 = a     // Catch:{ all -> 0x00ca }
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00ca }
            if (r0 == 0) goto L_0x0086
            java.lang.String r0 = a     // Catch:{ all -> 0x00ca }
            java.lang.String r1 = "No Valid Color Table"
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x00ca }
        L_0x0086:
            r7.r = r2     // Catch:{ all -> 0x00ca }
            monitor-exit(r7)
            return r3
        L_0x008a:
            boolean r1 = r4.f     // Catch:{ all -> 0x00ca }
            if (r1 == 0) goto L_0x00a2
            int[] r1 = r7.c     // Catch:{ all -> 0x00ca }
            int[] r2 = r7.d     // Catch:{ all -> 0x00ca }
            int[] r3 = r7.c     // Catch:{ all -> 0x00ca }
            int r3 = r3.length     // Catch:{ all -> 0x00ca }
            java.lang.System.arraycopy(r1, r0, r2, r0, r3)     // Catch:{ all -> 0x00ca }
            int[] r1 = r7.d     // Catch:{ all -> 0x00ca }
            r7.c = r1     // Catch:{ all -> 0x00ca }
            int[] r1 = r7.c     // Catch:{ all -> 0x00ca }
            int r2 = r4.h     // Catch:{ all -> 0x00ca }
            r1[r2] = r0     // Catch:{ all -> 0x00ca }
        L_0x00a2:
            android.graphics.Bitmap r0 = r7.a((com.a.a.b.b) r4, (com.a.a.b.b) r5)     // Catch:{ all -> 0x00ca }
            monitor-exit(r7)
            return r0
        L_0x00a8:
            java.lang.String r0 = a     // Catch:{ all -> 0x00ca }
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00ca }
            if (r0 == 0) goto L_0x00c8
            java.lang.String r0 = a     // Catch:{ all -> 0x00ca }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ca }
            r1.<init>()     // Catch:{ all -> 0x00ca }
            java.lang.String r2 = "Unable to decode frame, status="
            r1.append(r2)     // Catch:{ all -> 0x00ca }
            int r2 = r7.r     // Catch:{ all -> 0x00ca }
            r1.append(r2)     // Catch:{ all -> 0x00ca }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00ca }
            android.util.Log.d(r0, r1)     // Catch:{ all -> 0x00ca }
        L_0x00c8:
            monitor-exit(r7)
            return r3
        L_0x00ca:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.b.a.f():android.graphics.Bitmap");
    }

    public void g() {
        this.n = null;
        this.m = null;
        this.j = null;
        this.k = null;
        if (this.p != null) {
            this.o.a(this.p);
        }
        this.p = null;
        this.e = null;
    }
}
