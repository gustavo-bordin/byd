package org.webrtc;

final /* synthetic */ class MediaSource$$Lambda$0 implements Runnable {
    private final long arg$1;

    MediaSource$$Lambda$0(long j) {
        this.arg$1 = j;
    }

    public void run() {
        JniCommon.nativeReleaseRef(this.arg$1);
    }
}
