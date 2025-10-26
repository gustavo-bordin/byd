package org.webrtc;

import org.webrtc.VideoFrame;

final /* synthetic */ class VideoFileRenderer$$Lambda$1 implements Runnable {
    private final VideoFileRenderer arg$1;
    private final VideoFrame.I420Buffer arg$2;
    private final VideoFrame arg$3;

    VideoFileRenderer$$Lambda$1(VideoFileRenderer videoFileRenderer, VideoFrame.I420Buffer i420Buffer, VideoFrame videoFrame) {
        this.arg$1 = videoFileRenderer;
        this.arg$2 = i420Buffer;
        this.arg$3 = videoFrame;
    }

    public void run() {
        this.arg$1.lambda$renderFrameOnRenderThread$1$VideoFileRenderer(this.arg$2, this.arg$3);
    }
}
