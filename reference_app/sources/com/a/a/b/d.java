package com.a.a.b;

import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public class d {
    private final byte[] a = new byte[256];
    private ByteBuffer b;
    private c c;
    private int d = 0;

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int[] a(int r11) {
        /*
            r10 = this;
            r0 = 3
            int r1 = r0 * r11
            byte[] r1 = new byte[r1]
            r2 = 0
            java.nio.ByteBuffer r3 = r10.b     // Catch:{ BufferUnderflowException -> 0x0037 }
            r3.get(r1)     // Catch:{ BufferUnderflowException -> 0x0037 }
            r3 = 256(0x100, float:3.59E-43)
            int[] r3 = new int[r3]     // Catch:{ BufferUnderflowException -> 0x0037 }
            r2 = 0
            r4 = r2
        L_0x0011:
            if (r2 >= r11) goto L_0x004d
            int r5 = r4 + 1
            byte r4 = r1[r4]     // Catch:{ BufferUnderflowException -> 0x0035 }
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r6 = r5 + 1
            byte r5 = r1[r5]     // Catch:{ BufferUnderflowException -> 0x0035 }
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r7 = r6 + 1
            byte r6 = r1[r6]     // Catch:{ BufferUnderflowException -> 0x0035 }
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r8 = r2 + 1
            r9 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r4 = r4 << 16
            r4 = r4 | r9
            int r5 = r5 << 8
            r4 = r4 | r5
            r4 = r4 | r6
            r3[r2] = r4     // Catch:{ BufferUnderflowException -> 0x0035 }
            r4 = r7
            r2 = r8
            goto L_0x0011
        L_0x0035:
            r11 = move-exception
            goto L_0x0039
        L_0x0037:
            r11 = move-exception
            r3 = r2
        L_0x0039:
            java.lang.String r1 = "GifHeaderParser"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto L_0x0048
            java.lang.String r0 = "GifHeaderParser"
            java.lang.String r1 = "Format Error Reading Color Table"
            android.util.Log.d(r0, r1, r11)
        L_0x0048:
            com.a.a.b.c r10 = r10.c
            r11 = 1
            r10.b = r11
        L_0x004d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.b.d.a(int):int[]");
    }

    private void c() {
        this.b = null;
        Arrays.fill(this.a, (byte) 0);
        this.c = new c();
        this.d = 0;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d() {
        /*
            r5 = this;
            r0 = 0
            r1 = r0
        L_0x0002:
            if (r1 != 0) goto L_0x0081
            boolean r2 = r5.o()
            if (r2 != 0) goto L_0x0081
            int r2 = r5.m()
            r3 = 33
            r4 = 1
            if (r2 == r3) goto L_0x0035
            r3 = 44
            if (r2 == r3) goto L_0x0022
            r3 = 59
            if (r2 == r3) goto L_0x0020
            com.a.a.b.c r2 = r5.c
            r2.b = r4
            goto L_0x0002
        L_0x0020:
            r1 = r4
            goto L_0x0002
        L_0x0022:
            com.a.a.b.c r2 = r5.c
            com.a.a.b.b r2 = r2.d
            if (r2 != 0) goto L_0x0031
            com.a.a.b.c r2 = r5.c
            com.a.a.b.b r3 = new com.a.a.b.b
            r3.<init>()
            r2.d = r3
        L_0x0031:
            r5.f()
            goto L_0x0002
        L_0x0035:
            int r2 = r5.m()
            if (r2 == r4) goto L_0x0042
            r3 = 249(0xf9, float:3.49E-43)
            if (r2 == r3) goto L_0x0074
            switch(r2) {
                case 254: goto L_0x0042;
                case 255: goto L_0x0046;
                default: goto L_0x0042;
            }
        L_0x0042:
            r5.k()
            goto L_0x0002
        L_0x0046:
            r5.l()
            java.lang.String r2 = ""
            r3 = r2
            r2 = r0
        L_0x004d:
            r4 = 11
            if (r2 >= r4) goto L_0x0068
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            byte[] r3 = r5.a
            byte r3 = r3[r2]
            char r3 = (char) r3
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            int r2 = r2 + 1
            goto L_0x004d
        L_0x0068:
            java.lang.String r2 = "NETSCAPE2.0"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0042
            r5.g()
            goto L_0x0002
        L_0x0074:
            com.a.a.b.c r2 = r5.c
            com.a.a.b.b r3 = new com.a.a.b.b
            r3.<init>()
            r2.d = r3
            r5.e()
            goto L_0x0002
        L_0x0081:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.b.d.d():void");
    }

    private void e() {
        m();
        int m = m();
        this.c.d.g = (m & 28) >> 2;
        boolean z = true;
        if (this.c.d.g == 0) {
            this.c.d.g = 1;
        }
        b bVar = this.c.d;
        if ((m & 1) == 0) {
            z = false;
        }
        bVar.f = z;
        int n = n();
        if (n < 3) {
            n = 10;
        }
        this.c.d.i = n * 10;
        this.c.d.h = m();
        m();
    }

    private void f() {
        b bVar;
        int[] iArr;
        this.c.d.a = n();
        this.c.d.b = n();
        this.c.d.c = n();
        this.c.d.d = n();
        int m = m();
        boolean z = false;
        boolean z2 = (m & 128) != 0;
        int pow = (int) Math.pow(2.0d, (double) ((m & 7) + 1));
        b bVar2 = this.c.d;
        if ((m & 64) != 0) {
            z = true;
        }
        bVar2.e = z;
        if (z2) {
            bVar = this.c.d;
            iArr = a(pow);
        } else {
            bVar = this.c.d;
            iArr = null;
        }
        bVar.k = iArr;
        this.c.d.j = this.b.position();
        j();
        if (!o()) {
            this.c.c++;
            this.c.e.add(this.c.d);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g() {
        /*
            r3 = this;
        L_0x0000:
            r3.l()
            byte[] r0 = r3.a
            r1 = 0
            byte r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L_0x001f
            byte[] r0 = r3.a
            byte r0 = r0[r1]
            r0 = r0 & 255(0xff, float:3.57E-43)
            byte[] r1 = r3.a
            r2 = 2
            byte r1 = r1[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            com.a.a.b.c r2 = r3.c
            int r1 = r1 << 8
            r0 = r0 | r1
            r2.m = r0
        L_0x001f:
            int r0 = r3.d
            if (r0 <= 0) goto L_0x0029
            boolean r0 = r3.o()
            if (r0 == 0) goto L_0x0000
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.b.d.g():void");
    }

    private void h() {
        String str = "";
        for (int i = 0; i < 6; i++) {
            str = str + ((char) m());
        }
        if (!str.startsWith("GIF")) {
            this.c.b = 1;
            return;
        }
        i();
        if (this.c.h && !o()) {
            this.c.a = a(this.c.i);
            this.c.l = this.c.a[this.c.j];
        }
    }

    private void i() {
        this.c.f = n();
        this.c.g = n();
        int m = m();
        this.c.h = (m & 128) != 0;
        this.c.i = 2 << (m & 7);
        this.c.j = m();
        this.c.k = m();
    }

    private void j() {
        m();
        k();
    }

    private void k() {
        int m;
        do {
            m = m();
            this.b.position(this.b.position() + m);
        } while (m > 0);
    }

    private int l() {
        this.d = m();
        int i = 0;
        if (this.d > 0) {
            int i2 = 0;
            while (i < this.d) {
                try {
                    i2 = this.d - i;
                    this.b.get(this.a, i, i2);
                    i += i2;
                } catch (Exception e) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.d, e);
                    }
                    this.c.b = 1;
                }
            }
        }
        return i;
    }

    private int m() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    private int n() {
        return this.b.getShort();
    }

    private boolean o() {
        return this.c.b != 0;
    }

    public d a(byte[] bArr) {
        c();
        if (bArr != null) {
            this.b = ByteBuffer.wrap(bArr);
            this.b.rewind();
            this.b.order(ByteOrder.LITTLE_ENDIAN);
            return this;
        }
        this.b = null;
        this.c.b = 2;
        return this;
    }

    public void a() {
        this.b = null;
        this.c = null;
    }

    public c b() {
        if (this.b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (o()) {
            return this.c;
        } else {
            h();
            if (!o()) {
                d();
                if (this.c.c < 0) {
                    this.c.b = 1;
                }
            }
            return this.c;
        }
    }
}
