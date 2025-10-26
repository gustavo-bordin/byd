package org.webrtc;

import android.graphics.SurfaceTexture;

final /* synthetic */ class SurfaceTextureHelper$$Lambda$0 implements SurfaceTexture.OnFrameAvailableListener {
    private final SurfaceTextureHelper arg$1;

    SurfaceTextureHelper$$Lambda$0(SurfaceTextureHelper surfaceTextureHelper) {
        this.arg$1 = surfaceTextureHelper;
    }

    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.arg$1.lambda$new$0$SurfaceTextureHelper(surfaceTexture);
    }
}
