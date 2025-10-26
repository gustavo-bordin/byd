package okio;

import java.io.IOException;
import javax.annotation.Nullable;

public final class Pipe {
    final Buffer buffer = new Buffer();
    /* access modifiers changed from: private */
    @Nullable
    public Sink foldedSink;
    final long maxBufferSize;
    private final Sink sink = new PipeSink();
    boolean sinkClosed;
    private final Source source = new PipeSource();
    boolean sourceClosed;

    final class PipeSink implements Sink {
        final PushableTimeout timeout = new PushableTimeout();

        PipeSink() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0046, code lost:
            if (r1 == null) goto L_0x0061;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0048, code lost:
            r5.timeout.push(r1.timeout());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            r1.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0059, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x005a, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x005b, code lost:
            r5.timeout.pop();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0060, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0061, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void close() {
            /*
                r5 = this;
                okio.Pipe r0 = okio.Pipe.this
                okio.Buffer r0 = r0.buffer
                monitor-enter(r0)
                okio.Pipe r1 = okio.Pipe.this     // Catch:{ all -> 0x0062 }
                boolean r1 = r1.sinkClosed     // Catch:{ all -> 0x0062 }
                if (r1 == 0) goto L_0x000d
                monitor-exit(r0)     // Catch:{ all -> 0x0062 }
                return
            L_0x000d:
                okio.Pipe r1 = okio.Pipe.this     // Catch:{ all -> 0x0062 }
                okio.Sink r1 = r1.foldedSink     // Catch:{ all -> 0x0062 }
                if (r1 == 0) goto L_0x001c
                okio.Pipe r1 = okio.Pipe.this     // Catch:{ all -> 0x0062 }
                okio.Sink r1 = r1.foldedSink     // Catch:{ all -> 0x0062 }
                goto L_0x0045
            L_0x001c:
                okio.Pipe r1 = okio.Pipe.this     // Catch:{ all -> 0x0062 }
                boolean r1 = r1.sourceClosed     // Catch:{ all -> 0x0062 }
                if (r1 == 0) goto L_0x0038
                okio.Pipe r1 = okio.Pipe.this     // Catch:{ all -> 0x0062 }
                okio.Buffer r1 = r1.buffer     // Catch:{ all -> 0x0062 }
                long r1 = r1.size()     // Catch:{ all -> 0x0062 }
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 <= 0) goto L_0x0038
                java.io.IOException r5 = new java.io.IOException     // Catch:{ all -> 0x0062 }
                java.lang.String r1 = "source is closed"
                r5.<init>(r1)     // Catch:{ all -> 0x0062 }
                throw r5     // Catch:{ all -> 0x0062 }
            L_0x0038:
                okio.Pipe r1 = okio.Pipe.this     // Catch:{ all -> 0x0062 }
                r2 = 1
                r1.sinkClosed = r2     // Catch:{ all -> 0x0062 }
                okio.Pipe r1 = okio.Pipe.this     // Catch:{ all -> 0x0062 }
                okio.Buffer r1 = r1.buffer     // Catch:{ all -> 0x0062 }
                r1.notifyAll()     // Catch:{ all -> 0x0062 }
                r1 = 0
            L_0x0045:
                monitor-exit(r0)     // Catch:{ all -> 0x0062 }
                if (r1 == 0) goto L_0x0061
                okio.PushableTimeout r0 = r5.timeout
                okio.Timeout r2 = r1.timeout()
                r0.push(r2)
                r1.close()     // Catch:{ all -> 0x005a }
                okio.PushableTimeout r5 = r5.timeout
                r5.pop()
                return
            L_0x005a:
                r0 = move-exception
                okio.PushableTimeout r5 = r5.timeout
                r5.pop()
                throw r0
            L_0x0061:
                return
            L_0x0062:
                r5 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0062 }
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.PipeSink.close():void");
        }

        public void flush() {
            Sink sink;
            synchronized (Pipe.this.buffer) {
                if (Pipe.this.sinkClosed) {
                    throw new IllegalStateException("closed");
                } else if (Pipe.this.foldedSink != null) {
                    sink = Pipe.this.foldedSink;
                } else if (!Pipe.this.sourceClosed || Pipe.this.buffer.size() <= 0) {
                    sink = null;
                } else {
                    throw new IOException("source is closed");
                }
            }
            if (sink != null) {
                this.timeout.push(sink.timeout());
                try {
                    sink.flush();
                } finally {
                    this.timeout.pop();
                }
            }
        }

        public Timeout timeout() {
            return this.timeout;
        }

        public void write(Buffer buffer, long j) {
            Sink sink;
            synchronized (Pipe.this.buffer) {
                if (!Pipe.this.sinkClosed) {
                    while (true) {
                        if (j <= 0) {
                            sink = null;
                            break;
                        } else if (Pipe.this.foldedSink != null) {
                            sink = Pipe.this.foldedSink;
                            break;
                        } else if (Pipe.this.sourceClosed) {
                            throw new IOException("source is closed");
                        } else {
                            long size = Pipe.this.maxBufferSize - Pipe.this.buffer.size();
                            if (size == 0) {
                                this.timeout.waitUntilNotified(Pipe.this.buffer);
                            } else {
                                long min = Math.min(size, j);
                                Pipe.this.buffer.write(buffer, min);
                                j -= min;
                                Pipe.this.buffer.notifyAll();
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException("closed");
                }
            }
            if (sink != null) {
                this.timeout.push(sink.timeout());
                try {
                    sink.write(buffer, j);
                } finally {
                    this.timeout.pop();
                }
            }
        }
    }

    final class PipeSource implements Source {
        final Timeout timeout = new Timeout();

        PipeSource() {
        }

        public void close() {
            synchronized (Pipe.this.buffer) {
                Pipe.this.sourceClosed = true;
                Pipe.this.buffer.notifyAll();
            }
        }

        public long read(Buffer buffer, long j) {
            synchronized (Pipe.this.buffer) {
                if (Pipe.this.sourceClosed) {
                    throw new IllegalStateException("closed");
                }
                while (Pipe.this.buffer.size() == 0) {
                    if (Pipe.this.sinkClosed) {
                        return -1;
                    }
                    this.timeout.waitUntilNotified(Pipe.this.buffer);
                }
                long read = Pipe.this.buffer.read(buffer, j);
                Pipe.this.buffer.notifyAll();
                return read;
            }
        }

        public Timeout timeout() {
            return this.timeout;
        }
    }

    public Pipe(long j) {
        if (j < 1) {
            throw new IllegalArgumentException("maxBufferSize < 1: " + j);
        }
        this.maxBufferSize = j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r8.write(r3, r3.size);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r1 == false) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003b, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003f, code lost:
        r8.flush();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0043, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0046, code lost:
        monitor-enter(r7.buffer);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r7.sourceClosed = true;
        r7.buffer.notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0053, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void fold(okio.Sink r8) {
        /*
            r7 = this;
        L_0x0000:
            okio.Buffer r0 = r7.buffer
            monitor-enter(r0)
            okio.Sink r1 = r7.foldedSink     // Catch:{ all -> 0x0054 }
            if (r1 == 0) goto L_0x000f
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0054 }
            java.lang.String r8 = "sink already folded"
            r7.<init>(r8)     // Catch:{ all -> 0x0054 }
            throw r7     // Catch:{ all -> 0x0054 }
        L_0x000f:
            okio.Buffer r1 = r7.buffer     // Catch:{ all -> 0x0054 }
            boolean r1 = r1.exhausted()     // Catch:{ all -> 0x0054 }
            r2 = 1
            if (r1 == 0) goto L_0x001e
            r7.sourceClosed = r2     // Catch:{ all -> 0x0054 }
            r7.foldedSink = r8     // Catch:{ all -> 0x0054 }
            monitor-exit(r0)     // Catch:{ all -> 0x0054 }
            return
        L_0x001e:
            boolean r1 = r7.sinkClosed     // Catch:{ all -> 0x0054 }
            okio.Buffer r3 = new okio.Buffer     // Catch:{ all -> 0x0054 }
            r3.<init>()     // Catch:{ all -> 0x0054 }
            okio.Buffer r4 = r7.buffer     // Catch:{ all -> 0x0054 }
            okio.Buffer r5 = r7.buffer     // Catch:{ all -> 0x0054 }
            long r5 = r5.size     // Catch:{ all -> 0x0054 }
            r3.write((okio.Buffer) r4, (long) r5)     // Catch:{ all -> 0x0054 }
            okio.Buffer r4 = r7.buffer     // Catch:{ all -> 0x0054 }
            r4.notifyAll()     // Catch:{ all -> 0x0054 }
            monitor-exit(r0)     // Catch:{ all -> 0x0054 }
            long r4 = r3.size     // Catch:{ all -> 0x0043 }
            r8.write(r3, r4)     // Catch:{ all -> 0x0043 }
            if (r1 == 0) goto L_0x003f
            r8.close()     // Catch:{ all -> 0x0043 }
            goto L_0x0000
        L_0x003f:
            r8.flush()     // Catch:{ all -> 0x0043 }
            goto L_0x0000
        L_0x0043:
            r8 = move-exception
            okio.Buffer r1 = r7.buffer
            monitor-enter(r1)
            r7.sourceClosed = r2     // Catch:{ all -> 0x0050 }
            okio.Buffer r7 = r7.buffer     // Catch:{ all -> 0x0050 }
            r7.notifyAll()     // Catch:{ all -> 0x0050 }
            monitor-exit(r1)     // Catch:{ all -> 0x0050 }
            goto L_0x0053
        L_0x0050:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0050 }
            throw r7
        L_0x0053:
            throw r8
        L_0x0054:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0054 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Pipe.fold(okio.Sink):void");
    }

    public final Sink sink() {
        return this.sink;
    }

    public final Source source() {
        return this.source;
    }
}
