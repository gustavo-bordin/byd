package org.webrtc;

final /* synthetic */ class SurfaceTextureHelper$$Lambda$4 implements Runnable {
    private final SurfaceTextureHelper arg$1;
    private final int arg$2;

    SurfaceTextureHelper$$Lambda$4(SurfaceTextureHelper surfaceTextureHelper, int i) {
        this.arg$1 = surfaceTextureHelper;
        this.arg$2 = i;
    }

    public void run() {
        this.arg$1.lambda$setFrameRotation$4$SurfaceTextureHelper(this.arg$2);
    }
}
