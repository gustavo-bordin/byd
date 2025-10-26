package com.b.a;

import java.io.Closeable;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

public class f implements Closeable {
    private final c a;
    private final int b;
    private volatile int c;
    private final AtomicBoolean d = new AtomicBoolean(false);
    private final Queue<byte[]> e = new ConcurrentLinkedQueue();
    private volatile boolean f = false;
    private volatile boolean g;

    public f(c cVar, int i) {
        this.a = cVar;
        this.b = i;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        byte[] b2 = e.b(this.b, this.c);
        synchronized (this.a.a) {
            this.a.a.write(b2);
            this.a.a.flush();
        }
    }

    /* access modifiers changed from: package-private */
    public void a(int i) {
        this.c = i;
    }

    /* access modifiers changed from: package-private */
    public void a(boolean z) {
        if (!z || this.e.isEmpty()) {
            this.f = true;
        } else {
            this.g = true;
        }
        synchronized (this) {
            notifyAll();
        }
        synchronized (this.e) {
            this.e.notifyAll();
        }
    }

    /* access modifiers changed from: package-private */
    public void a(byte[] bArr) {
        synchronized (this.e) {
            this.e.add(bArr);
            this.e.notifyAll();
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.d.set(true);
    }

    public byte[] c() {
        byte[] poll;
        synchronized (this.e) {
            while (true) {
                poll = this.e.poll();
                if (poll == null && !this.f) {
                    this.e.wait();
                }
            }
            if (this.f) {
                throw new IOException("Stream closed");
            } else if (this.g && this.e.isEmpty()) {
                this.f = true;
            }
        }
        return poll;
    }

    public void close() {
        synchronized (this) {
            if (!this.f) {
                a(false);
                byte[] a2 = e.a(this.b, this.c);
                synchronized (this.a.a) {
                    this.a.a.write(a2);
                    this.a.a.flush();
                }
            }
        }
    }

    public boolean d() {
        return this.f;
    }
}
