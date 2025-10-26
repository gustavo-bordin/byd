package org.webrtc;

final /* synthetic */ class VideoSource$$Lambda$1 implements Runnable {
    private final VideoSource arg$1;
    private final VideoFrame arg$2;

    VideoSource$$Lambda$1(VideoSource videoSource, VideoFrame videoFrame) {
        this.arg$1 = videoSource;
        this.arg$2 = videoFrame;
    }

    public void run() {
        this.arg$1.lambda$setVideoProcessor$0$VideoSource(this.arg$2);
    }
}
