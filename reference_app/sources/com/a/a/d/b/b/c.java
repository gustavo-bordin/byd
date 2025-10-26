package com.a.a.d.b.b;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

final class c {
    private final Map<com.a.a.d.c, a> a = new HashMap();
    private final b b = new b();

    private static class a {
        final Lock a;
        int b;

        private a() {
            this.a = new ReentrantLock();
        }
    }

    private static class b {
        private final Queue<a> a;

        private b() {
            this.a = new ArrayDeque();
        }

        /* access modifiers changed from: package-private */
        public a a() {
            a poll;
            synchronized (this.a) {
                poll = this.a.poll();
            }
            return poll == null ? new a() : poll;
        }

        /* access modifiers changed from: package-private */
        public void a(a aVar) {
            synchronized (this.a) {
                if (this.a.size() < 10) {
                    this.a.offer(aVar);
                }
            }
        }
    }

    c() {
    }

    /* access modifiers changed from: package-private */
    public void a(com.a.a.d.c cVar) {
        a aVar;
        synchronized (this) {
            aVar = this.a.get(cVar);
            if (aVar == null) {
                aVar = this.b.a();
                this.a.put(cVar, aVar);
            }
            aVar.b++;
        }
        aVar.a.lock();
    }

    /* access modifiers changed from: package-private */
    public void b(com.a.a.d.c cVar) {
        a aVar;
        synchronized (this) {
            aVar = this.a.get(cVar);
            if (aVar != null) {
                if (aVar.b > 0) {
                    int i = aVar.b - 1;
                    aVar.b = i;
                    if (i == 0) {
                        a remove = this.a.remove(cVar);
                        if (!remove.equals(aVar)) {
                            throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", key: " + cVar);
                        }
                        this.b.a(remove);
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot release a lock that is not held, key: ");
            sb.append(cVar);
            sb.append(", interestedThreads: ");
            sb.append(aVar == null ? 0 : aVar.b);
            throw new IllegalArgumentException(sb.toString());
        }
        aVar.a.unlock();
    }
}
