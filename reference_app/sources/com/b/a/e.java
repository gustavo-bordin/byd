package com.b.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class e {
    public static byte[] a;

    static final class a {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public byte[] g;

        a() {
        }

        public static a a(InputStream inputStream) {
            a aVar = new a();
            ByteBuffer order = ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN);
            int i = 0;
            int i2 = 0;
            do {
                int read = inputStream.read(order.array(), i2, 24 - i2);
                if (read < 0) {
                    throw new IOException("Stream closed");
                }
                i2 += read;
            } while (i2 < 24);
            aVar.a = order.getInt();
            aVar.b = order.getInt();
            aVar.c = order.getInt();
            aVar.d = order.getInt();
            aVar.e = order.getInt();
            aVar.f = order.getInt();
            if (aVar.d != 0) {
                aVar.g = new byte[aVar.d];
                do {
                    int read2 = inputStream.read(aVar.g, i, aVar.d - i);
                    if (read2 < 0) {
                        throw new IOException("Stream closed");
                    }
                    i += read2;
                } while (i < aVar.d);
            }
            return aVar;
        }
    }

    static {
        try {
            a = "host::\u0000".getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int a(byte[] r4) {
        /*
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L_0x0003:
            if (r1 >= r0) goto L_0x0011
            byte r3 = r4[r1]
            if (r3 < 0) goto L_0x000b
        L_0x0009:
            int r2 = r2 + r3
            goto L_0x000e
        L_0x000b:
            int r3 = r3 + 256
            goto L_0x0009
        L_0x000e:
            int r1 = r1 + 1
            goto L_0x0003
        L_0x0011:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.b.a.e.a(byte[]):int");
    }

    public static boolean a(a aVar) {
        if (aVar.a != (~aVar.f)) {
            return false;
        }
        return aVar.d == 0 || a(aVar.g) == aVar.e;
    }

    public static byte[] a() {
        return a(1314410051, 16777216, 4096, a);
    }

    public static byte[] a(int i, int i2) {
        return a(1163086915, i, i2, (byte[]) null);
    }

    public static byte[] a(int i, int i2, int i3, byte[] bArr) {
        int i4;
        int i5 = 24;
        if (bArr != null) {
            i5 = 24 + bArr.length;
        }
        ByteBuffer order = ByteBuffer.allocate(i5).order(ByteOrder.LITTLE_ENDIAN);
        order.putInt(i);
        order.putInt(i2);
        order.putInt(i3);
        if (bArr != null) {
            order.putInt(bArr.length);
            i4 = a(bArr);
        } else {
            i4 = 0;
            order.putInt(0);
        }
        order.putInt(i4);
        order.putInt(~i);
        if (bArr != null) {
            order.put(bArr);
        }
        return order.array();
    }

    public static byte[] a(int i, String str) {
        ByteBuffer allocate = ByteBuffer.allocate(str.length() + 1);
        allocate.put(str.getBytes("UTF-8"));
        allocate.put((byte) 0);
        return a(1313165391, i, 0, allocate.array());
    }

    public static byte[] a(int i, byte[] bArr) {
        return a(1213486401, i, 0, bArr);
    }

    public static byte[] b(int i, int i2) {
        return a(1497451343, i, i2, (byte[]) null);
    }
}
