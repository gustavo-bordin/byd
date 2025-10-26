package okhttp3.internal.cache2;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

final class Relay {
    private static final long FILE_HEADER_SIZE = 32;
    static final ByteString PREFIX_CLEAN = ByteString.encodeUtf8("OkHttp cache v1\n");
    static final ByteString PREFIX_DIRTY = ByteString.encodeUtf8("OkHttp DIRTY :(\n");
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    final Buffer buffer = new Buffer();
    final long bufferMaxSize;
    boolean complete;
    RandomAccessFile file;
    private final ByteString metadata;
    int sourceCount;
    Source upstream;
    final Buffer upstreamBuffer = new Buffer();
    long upstreamPos;
    Thread upstreamReader;

    class RelaySource implements Source {
        private FileOperator fileOperator = new FileOperator(Relay.this.file.getChannel());
        private long sourcePos;
        private final Timeout timeout = new Timeout();

        RelaySource() {
        }

        public void close() {
            if (this.fileOperator != null) {
                RandomAccessFile randomAccessFile = null;
                this.fileOperator = null;
                synchronized (Relay.this) {
                    Relay relay = Relay.this;
                    relay.sourceCount--;
                    if (Relay.this.sourceCount == 0) {
                        RandomAccessFile randomAccessFile2 = Relay.this.file;
                        Relay.this.file = null;
                        randomAccessFile = randomAccessFile2;
                    }
                }
                if (randomAccessFile != null) {
                    Util.closeQuietly((Closeable) randomAccessFile);
                }
            }
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0041, code lost:
            r11 = r7 - r1.this$0.buffer.size();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x004f, code lost:
            if (r1.sourcePos >= r11) goto L_0x0128;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0052, code lost:
            r5 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
            r2 = java.lang.Math.min(r2, r7 - r1.sourcePos);
            r1.this$0.buffer.copyTo(r22, r1.sourcePos - r11, r2);
            r1.sourcePos += r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:82:0x0144, code lost:
            return r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long read(okio.Buffer r22, long r23) {
            /*
                r21 = this;
                r1 = r21
                r2 = r23
                okhttp3.internal.cache2.FileOperator r4 = r1.fileOperator
                if (r4 != 0) goto L_0x0010
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "closed"
                r1.<init>(r2)
                throw r1
            L_0x0010:
                okhttp3.internal.cache2.Relay r4 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r4)
            L_0x0013:
                long r5 = r1.sourcePos     // Catch:{ all -> 0x0145 }
                okhttp3.internal.cache2.Relay r7 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0145 }
                long r7 = r7.upstreamPos     // Catch:{ all -> 0x0145 }
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                r6 = 2
                r9 = -1
                if (r5 != 0) goto L_0x0041
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0145 }
                boolean r5 = r5.complete     // Catch:{ all -> 0x0145 }
                if (r5 == 0) goto L_0x0028
                monitor-exit(r4)     // Catch:{ all -> 0x0145 }
                return r9
            L_0x0028:
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0145 }
                java.lang.Thread r5 = r5.upstreamReader     // Catch:{ all -> 0x0145 }
                if (r5 == 0) goto L_0x0036
                okio.Timeout r5 = r1.timeout     // Catch:{ all -> 0x0145 }
                okhttp3.internal.cache2.Relay r6 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0145 }
                r5.waitUntilNotified(r6)     // Catch:{ all -> 0x0145 }
                goto L_0x0013
            L_0x0036:
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0145 }
                java.lang.Thread r11 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0145 }
                r5.upstreamReader = r11     // Catch:{ all -> 0x0145 }
                r5 = 1
                monitor-exit(r4)     // Catch:{ all -> 0x0145 }
                goto L_0x0053
            L_0x0041:
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0145 }
                okio.Buffer r5 = r5.buffer     // Catch:{ all -> 0x0145 }
                long r11 = r5.size()     // Catch:{ all -> 0x0145 }
                long r11 = r7 - r11
                long r13 = r1.sourcePos     // Catch:{ all -> 0x0145 }
                int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r5 >= 0) goto L_0x0128
                monitor-exit(r4)     // Catch:{ all -> 0x0145 }
                r5 = r6
            L_0x0053:
                r11 = 32
                if (r5 != r6) goto L_0x0071
                long r4 = r1.sourcePos
                long r7 = r7 - r4
                long r2 = java.lang.Math.min(r2, r7)
                okhttp3.internal.cache2.FileOperator r13 = r1.fileOperator
                long r4 = r1.sourcePos
                long r14 = r11 + r4
                r16 = r22
                r17 = r2
                r13.read(r14, r16, r17)
                long r4 = r1.sourcePos
                long r4 = r4 + r2
                r1.sourcePos = r4
                return r2
            L_0x0071:
                r4 = 0
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0114 }
                okio.Source r5 = r5.upstream     // Catch:{ all -> 0x0114 }
                okhttp3.internal.cache2.Relay r6 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0114 }
                okio.Buffer r6 = r6.upstreamBuffer     // Catch:{ all -> 0x0114 }
                okhttp3.internal.cache2.Relay r13 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0114 }
                long r13 = r13.bufferMaxSize     // Catch:{ all -> 0x0114 }
                long r5 = r5.read(r6, r13)     // Catch:{ all -> 0x0114 }
                int r13 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                if (r13 != 0) goto L_0x009d
                okhttp3.internal.cache2.Relay r2 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0114 }
                r2.commit(r7)     // Catch:{ all -> 0x0114 }
                okhttp3.internal.cache2.Relay r2 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r2)
                okhttp3.internal.cache2.Relay r3 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0099 }
                r3.upstreamReader = r4     // Catch:{ all -> 0x0099 }
                okhttp3.internal.cache2.Relay r1 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0099 }
                r1.notifyAll()     // Catch:{ all -> 0x0099 }
                monitor-exit(r2)     // Catch:{ all -> 0x0099 }
                return r9
            L_0x0099:
                r0 = move-exception
                r1 = r0
                monitor-exit(r2)     // Catch:{ all -> 0x0099 }
                throw r1
            L_0x009d:
                long r2 = java.lang.Math.min(r5, r2)     // Catch:{ all -> 0x0114 }
                okhttp3.internal.cache2.Relay r9 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0114 }
                okio.Buffer r13 = r9.upstreamBuffer     // Catch:{ all -> 0x0114 }
                r15 = 0
                r14 = r22
                r17 = r2
                r13.copyTo((okio.Buffer) r14, (long) r15, (long) r17)     // Catch:{ all -> 0x0114 }
                long r9 = r1.sourcePos     // Catch:{ all -> 0x0114 }
                long r9 = r9 + r2
                r1.sourcePos = r9     // Catch:{ all -> 0x0114 }
                okhttp3.internal.cache2.FileOperator r15 = r1.fileOperator     // Catch:{ all -> 0x0114 }
                long r16 = r11 + r7
                okhttp3.internal.cache2.Relay r7 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0114 }
                okio.Buffer r7 = r7.upstreamBuffer     // Catch:{ all -> 0x0114 }
                okio.Buffer r18 = r7.clone()     // Catch:{ all -> 0x0114 }
                r19 = r5
                r15.write(r16, r18, r19)     // Catch:{ all -> 0x0114 }
                okhttp3.internal.cache2.Relay r7 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0114 }
                monitor-enter(r7)     // Catch:{ all -> 0x0114 }
                okhttp3.internal.cache2.Relay r8 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                okio.Buffer r8 = r8.buffer     // Catch:{ all -> 0x0110 }
                okhttp3.internal.cache2.Relay r9 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                okio.Buffer r9 = r9.upstreamBuffer     // Catch:{ all -> 0x0110 }
                r8.write((okio.Buffer) r9, (long) r5)     // Catch:{ all -> 0x0110 }
                okhttp3.internal.cache2.Relay r8 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                okio.Buffer r8 = r8.buffer     // Catch:{ all -> 0x0110 }
                long r8 = r8.size()     // Catch:{ all -> 0x0110 }
                okhttp3.internal.cache2.Relay r10 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                long r10 = r10.bufferMaxSize     // Catch:{ all -> 0x0110 }
                int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r8 <= 0) goto L_0x00f6
                okhttp3.internal.cache2.Relay r8 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                okio.Buffer r8 = r8.buffer     // Catch:{ all -> 0x0110 }
                okhttp3.internal.cache2.Relay r9 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                okio.Buffer r9 = r9.buffer     // Catch:{ all -> 0x0110 }
                long r9 = r9.size()     // Catch:{ all -> 0x0110 }
                okhttp3.internal.cache2.Relay r11 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                long r11 = r11.bufferMaxSize     // Catch:{ all -> 0x0110 }
                long r9 = r9 - r11
                r8.skip(r9)     // Catch:{ all -> 0x0110 }
            L_0x00f6:
                okhttp3.internal.cache2.Relay r8 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0110 }
                long r9 = r8.upstreamPos     // Catch:{ all -> 0x0110 }
                long r9 = r9 + r5
                r8.upstreamPos = r9     // Catch:{ all -> 0x0110 }
                monitor-exit(r7)     // Catch:{ all -> 0x0110 }
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r5)
                okhttp3.internal.cache2.Relay r6 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x010c }
                r6.upstreamReader = r4     // Catch:{ all -> 0x010c }
                okhttp3.internal.cache2.Relay r1 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x010c }
                r1.notifyAll()     // Catch:{ all -> 0x010c }
                monitor-exit(r5)     // Catch:{ all -> 0x010c }
                return r2
            L_0x010c:
                r0 = move-exception
                r1 = r0
                monitor-exit(r5)     // Catch:{ all -> 0x010c }
                throw r1
            L_0x0110:
                r0 = move-exception
                r2 = r0
                monitor-exit(r7)     // Catch:{ all -> 0x0110 }
                throw r2     // Catch:{ all -> 0x0114 }
            L_0x0114:
                r0 = move-exception
                r2 = r0
                okhttp3.internal.cache2.Relay r3 = okhttp3.internal.cache2.Relay.this
                monitor-enter(r3)
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                r5.upstreamReader = r4     // Catch:{ all -> 0x0124 }
                okhttp3.internal.cache2.Relay r1 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0124 }
                r1.notifyAll()     // Catch:{ all -> 0x0124 }
                monitor-exit(r3)     // Catch:{ all -> 0x0124 }
                throw r2
            L_0x0124:
                r0 = move-exception
                r1 = r0
                monitor-exit(r3)     // Catch:{ all -> 0x0124 }
                throw r1
            L_0x0128:
                long r5 = r1.sourcePos     // Catch:{ all -> 0x0145 }
                long r7 = r7 - r5
                long r2 = java.lang.Math.min(r2, r7)     // Catch:{ all -> 0x0145 }
                okhttp3.internal.cache2.Relay r5 = okhttp3.internal.cache2.Relay.this     // Catch:{ all -> 0x0145 }
                okio.Buffer r13 = r5.buffer     // Catch:{ all -> 0x0145 }
                long r5 = r1.sourcePos     // Catch:{ all -> 0x0145 }
                long r15 = r5 - r11
                r14 = r22
                r17 = r2
                r13.copyTo((okio.Buffer) r14, (long) r15, (long) r17)     // Catch:{ all -> 0x0145 }
                long r5 = r1.sourcePos     // Catch:{ all -> 0x0145 }
                long r5 = r5 + r2
                r1.sourcePos = r5     // Catch:{ all -> 0x0145 }
                monitor-exit(r4)     // Catch:{ all -> 0x0145 }
                return r2
            L_0x0145:
                r0 = move-exception
                r1 = r0
                monitor-exit(r4)     // Catch:{ all -> 0x0145 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.Relay.RelaySource.read(okio.Buffer, long):long");
        }

        public Timeout timeout() {
            return this.timeout;
        }
    }

    private Relay(RandomAccessFile randomAccessFile, Source source, long j, ByteString byteString, long j2) {
        this.file = randomAccessFile;
        this.upstream = source;
        this.complete = source == null;
        this.upstreamPos = j;
        this.metadata = byteString;
        this.bufferMaxSize = j2;
    }

    public static Relay edit(File file2, Source source, ByteString byteString, long j) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        Relay relay = new Relay(randomAccessFile, source, 0, byteString, j);
        randomAccessFile.setLength(0);
        relay.writeHeader(PREFIX_DIRTY, -1, -1);
        return relay;
    }

    public static Relay read(File file2) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        FileOperator fileOperator = new FileOperator(randomAccessFile.getChannel());
        Buffer buffer2 = new Buffer();
        fileOperator.read(0, buffer2, 32);
        if (!buffer2.readByteString((long) PREFIX_CLEAN.size()).equals(PREFIX_CLEAN)) {
            throw new IOException("unreadable cache file");
        }
        long readLong = buffer2.readLong();
        long readLong2 = buffer2.readLong();
        Buffer buffer3 = new Buffer();
        fileOperator.read(32 + readLong, buffer3, readLong2);
        return new Relay(randomAccessFile, (Source) null, readLong, buffer3.readByteString(), 0);
    }

    private void writeHeader(ByteString byteString, long j, long j2) {
        Buffer buffer2 = new Buffer();
        buffer2.write(byteString);
        buffer2.writeLong(j);
        buffer2.writeLong(j2);
        if (buffer2.size() != 32) {
            throw new IllegalArgumentException();
        }
        new FileOperator(this.file.getChannel()).write(0, buffer2, 32);
    }

    private void writeMetadata(long j) {
        Buffer buffer2 = new Buffer();
        buffer2.write(this.metadata);
        new FileOperator(this.file.getChannel()).write(32 + j, buffer2, (long) this.metadata.size());
    }

    /* access modifiers changed from: package-private */
    public void commit(long j) {
        writeMetadata(j);
        this.file.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j, (long) this.metadata.size());
        this.file.getChannel().force(false);
        synchronized (this) {
            this.complete = true;
        }
        Util.closeQuietly((Closeable) this.upstream);
        this.upstream = null;
    }

    /* access modifiers changed from: package-private */
    public boolean isClosed() {
        return this.file == null;
    }

    public ByteString metadata() {
        return this.metadata;
    }

    public Source newSource() {
        synchronized (this) {
            if (this.file == null) {
                return null;
            }
            this.sourceCount++;
            return new RelaySource();
        }
    }
}
