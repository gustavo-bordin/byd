package org.greenrobot.eventbus;

import java.util.logging.Level;

final class b implements Runnable, l {
    private final k a = new k();
    private final c b;
    private volatile boolean c;

    b(c cVar) {
        this.b = cVar;
    }

    public void a(q qVar, Object obj) {
        j a2 = j.a(qVar, obj);
        synchronized (this) {
            this.a.a(a2);
            if (!this.c) {
                this.c = true;
                this.b.b().execute(this);
            }
        }
    }

    public void run() {
        while (true) {
            try {
                j a2 = this.a.a(1000);
                if (a2 == null) {
                    synchronized (this) {
                        a2 = this.a.a();
                        if (a2 == null) {
                            this.c = false;
                            this.c = false;
                            return;
                        }
                    }
                }
                this.b.a(a2);
            } catch (InterruptedException e) {
                try {
                    g c2 = this.b.c();
                    Level level = Level.WARNING;
                    c2.a(level, Thread.currentThread().getName() + " was interruppted", e);
                    return;
                } finally {
                    this.c = false;
                }
            }
        }
    }
}
