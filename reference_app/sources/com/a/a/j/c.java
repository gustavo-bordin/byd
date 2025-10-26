package com.a.a.j;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

public class c extends InputStream {
    private static final Queue<c> a = h.a(0);
    private InputStream b;
    private IOException c;

    c() {
    }

    public static c a(InputStream inputStream) {
        c poll;
        synchronized (a) {
            poll = a.poll();
        }
        if (poll == null) {
            poll = new c();
        }
        poll.b(inputStream);
        return poll;
    }

    public IOException a() {
        return this.c;
    }

    public int available() {
        return this.b.available();
    }

    public void b() {
        this.c = null;
        this.b = null;
        synchronized (a) {
            a.offer(this);
        }
    }

    /* access modifiers changed from: package-private */
    public void b(InputStream inputStream) {
        this.b = inputStream;
    }

    public void close() {
        this.b.close();
    }

    public void mark(int i) {
        this.b.mark(i);
    }

    public boolean markSupported() {
        return this.b.markSupported();
    }

    public int read() {
        try {
            return this.b.read();
        } catch (IOException e) {
            this.c = e;
            return -1;
        }
    }

    public int read(byte[] bArr) {
        try {
            return this.b.read(bArr);
        } catch (IOException e) {
            this.c = e;
            return -1;
        }
    }

    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.b.read(bArr, i, i2);
        } catch (IOException e) {
            this.c = e;
            return -1;
        }
    }

    public synchronized void reset() {
        this.b.reset();
    }

    public long skip(long j) {
        try {
            return this.b.skip(j);
        } catch (IOException e) {
            this.c = e;
            return 0;
        }
    }
}
