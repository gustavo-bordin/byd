package org.webrtc;

import org.webrtc.VideoEncoder;

final /* synthetic */ class VideoEncoderWrapper$$Lambda$0 implements VideoEncoder.Callback {
    private final long arg$1;

    VideoEncoderWrapper$$Lambda$0(long j) {
        this.arg$1 = j;
    }

    public void onEncodedFrame(EncodedImage encodedImage, VideoEncoder.CodecSpecificInfo codecSpecificInfo) {
        VideoEncoderWrapper.nativeOnEncodedFrame(this.arg$1, encodedImage);
    }
}
