package org.greenrobot.eventbus;

final class k {
    private j a;
    private j b;

    k() {
    }

    /* access modifiers changed from: package-private */
    public synchronized j a() {
        j jVar;
        jVar = this.a;
        if (this.a != null) {
            this.a = this.a.c;
            if (this.a == null) {
                this.b = null;
            }
        }
        return jVar;
    }

    /* access modifiers changed from: package-private */
    public synchronized j a(int i) {
        if (this.a == null) {
            wait((long) i);
        }
        return a();
    }

    /* access modifiers changed from: package-private */
    public synchronized void a(j jVar) {
        if (jVar == null) {
            try {
                throw new NullPointerException("null cannot be enqueued");
            } catch (Throwable th) {
                throw th;
            }
        } else {
            if (this.b != null) {
                this.b.c = jVar;
                this.b = jVar;
            } else if (this.a == null) {
                this.b = jVar;
                this.a = jVar;
            } else {
                throw new IllegalStateException("Head present, but no tail");
            }
            notifyAll();
        }
    }
}
