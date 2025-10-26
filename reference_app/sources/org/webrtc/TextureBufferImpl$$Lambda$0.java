package org.webrtc;

import org.webrtc.TextureBufferImpl;

final /* synthetic */ class TextureBufferImpl$$Lambda$0 implements Runnable {
    private final TextureBufferImpl arg$1;
    private final TextureBufferImpl.RefCountMonitor arg$2;

    TextureBufferImpl$$Lambda$0(TextureBufferImpl textureBufferImpl, TextureBufferImpl.RefCountMonitor refCountMonitor) {
        this.arg$1 = textureBufferImpl;
        this.arg$2 = refCountMonitor;
    }

    public void run() {
        this.arg$1.lambda$new$0$TextureBufferImpl(this.arg$2);
    }
}
