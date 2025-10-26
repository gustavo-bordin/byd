package com.b.a;

import com.b.a.e;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class c implements Closeable {
    volatile OutputStream a;
    private Socket b;
    private int c = 0;
    /* access modifiers changed from: private */
    public volatile InputStream d;
    /* access modifiers changed from: private */
    public volatile Thread e = b();
    /* access modifiers changed from: private */
    public volatile boolean f;
    /* access modifiers changed from: private */
    public volatile boolean g;
    /* access modifiers changed from: private */
    public volatile boolean h;
    /* access modifiers changed from: private */
    public volatile boolean i;
    /* access modifiers changed from: private */
    public volatile int j;
    /* access modifiers changed from: private */
    public volatile d k;
    /* access modifiers changed from: private */
    public boolean l;
    /* access modifiers changed from: private */
    public volatile ConcurrentHashMap<Integer, f> m = new ConcurrentHashMap<>();

    private c() {
    }

    public static c a(Socket socket, d dVar) {
        c cVar = new c();
        cVar.k = dVar;
        cVar.b = socket;
        cVar.d = socket.getInputStream();
        cVar.a = socket.getOutputStream();
        socket.setTcpNoDelay(true);
        return cVar;
    }

    private boolean a(long j2, TimeUnit timeUnit) {
        synchronized (this) {
            long currentTimeMillis = System.currentTimeMillis() + timeUnit.toMillis(j2);
            while (!this.i && this.f && currentTimeMillis - System.currentTimeMillis() > 0) {
                wait(currentTimeMillis - System.currentTimeMillis());
            }
            if (this.i) {
                return true;
            }
            if (this.f) {
                return false;
            }
            if (this.h) {
                throw new a();
            }
            throw new IOException("Connection failed");
        }
    }

    private Thread b() {
        return new Thread(new Runnable() {
            public void run() {
                byte[] bArr;
                while (!c.this.e.isInterrupted()) {
                    try {
                        e.a a2 = e.a.a(c.this.d);
                        if (e.a(a2)) {
                            switch (a2.a) {
                                case 1163086915:
                                case 1163154007:
                                case 1497451343:
                                    if (this.i) {
                                        f fVar = (f) c.this.m.get(Integer.valueOf(a2.c));
                                        if (fVar != null) {
                                            synchronized (fVar) {
                                                if (a2.a == 1497451343) {
                                                    fVar.a(a2.b);
                                                    fVar.b();
                                                    fVar.notify();
                                                } else if (a2.a == 1163154007) {
                                                    fVar.a(a2.g);
                                                    fVar.a();
                                                } else if (a2.a == 1163086915) {
                                                    this.m.remove(Integer.valueOf(a2.c));
                                                    fVar.a(true);
                                                }
                                            }
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                case 1213486401:
                                    if (a2.b == 1) {
                                        if (!this.l) {
                                            bArr = e.a(2, this.k.a(a2.g));
                                            boolean unused = this.l = true;
                                        } else if (c.this.g) {
                                            boolean unused2 = c.this.h = true;
                                            throw new RuntimeException();
                                        } else {
                                            bArr = e.a(3, this.k.a());
                                        }
                                        synchronized (this.a) {
                                            this.a.write(bArr);
                                            this.a.flush();
                                        }
                                        break;
                                    } else {
                                        continue;
                                    }
                                case 1314410051:
                                    synchronized (this) {
                                        int unused3 = this.j = a2.c;
                                        boolean unused4 = this.i = true;
                                        this.notifyAll();
                                    }
                                    break;
                            }
                        }
                    } catch (Exception unused5) {
                    }
                }
                synchronized (this) {
                    c.this.c();
                    this.notifyAll();
                    boolean unused6 = this.f = false;
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void c() {
        for (f close : this.m.values()) {
            try {
                close.close();
            } catch (IOException unused) {
            }
        }
        this.m.clear();
    }

    public f a(String str) {
        int i2 = this.c + 1;
        this.c = i2;
        if (!this.f) {
            throw new IllegalStateException("connect() must be called first");
        }
        a(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
        f fVar = new f(this, i2);
        this.m.put(Integer.valueOf(i2), fVar);
        synchronized (this.a) {
            this.a.write(e.a(i2, str));
            this.a.flush();
        }
        synchronized (fVar) {
            fVar.wait();
        }
        if (!fVar.d()) {
            return fVar;
        }
        throw new ConnectException("Stream open actively rejected by remote peer");
    }

    public void a() {
        a(Long.MAX_VALUE, TimeUnit.MILLISECONDS, false);
    }

    public boolean a(long j2, TimeUnit timeUnit, boolean z) {
        if (this.i) {
            throw new IllegalStateException("Already connected");
        }
        synchronized (this.a) {
            this.a.write(e.a());
            this.a.flush();
        }
        this.f = true;
        this.g = z;
        this.h = false;
        this.e.start();
        return a(j2, timeUnit);
    }

    public void close() {
        if (this.e != null) {
            this.b.close();
            this.e.interrupt();
            try {
                this.e.join();
            } catch (InterruptedException unused) {
            }
        }
    }
}
