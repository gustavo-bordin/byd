package org.webrtc;

final /* synthetic */ class VideoSource$$Lambda$0 implements VideoSink {
    private final VideoSource arg$1;

    VideoSource$$Lambda$0(VideoSource videoSource) {
        this.arg$1 = videoSource;
    }

    public void onFrame(VideoFrame videoFrame) {
        this.arg$1.lambda$setVideoProcessor$1$VideoSource(videoFrame);
    }
}
