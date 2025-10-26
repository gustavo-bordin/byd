package com.a.a.j;

import java.io.FilterInputStream;
import java.io.InputStream;

public class f extends FilterInputStream {
    private int a = Integer.MIN_VALUE;

    public f(InputStream inputStream) {
        super(inputStream);
    }

    private long a(long j) {
        if (this.a == 0) {
            return -1;
        }
        return (this.a == Integer.MIN_VALUE || j <= ((long) this.a)) ? j : (long) this.a;
    }

    private void b(long j) {
        if (this.a != Integer.MIN_VALUE && j != -1) {
            this.a = (int) (((long) this.a) - j);
        }
    }

    public int available() {
        return this.a == Integer.MIN_VALUE ? super.available() : Math.min(this.a, super.available());
    }

    public void mark(int i) {
        super.mark(i);
        this.a = i;
    }

    public int read() {
        if (a(1) == -1) {
            return -1;
        }
        int read = super.read();
        b(1);
        return read;
    }

    public int read(byte[] bArr, int i, int i2) {
        int a2 = (int) a((long) i2);
        if (a2 == -1) {
            return -1;
        }
        int read = super.read(bArr, i, a2);
        b((long) read);
        return read;
    }

    public void reset() {
        super.reset();
        this.a = Integer.MIN_VALUE;
    }

    public long skip(long j) {
        long a2 = a(j);
        if (a2 == -1) {
            return -1;
        }
        long skip = super.skip(a2);
        b(skip);
        return skip;
    }
}
