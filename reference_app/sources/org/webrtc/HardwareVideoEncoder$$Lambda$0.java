package org.webrtc;

final /* synthetic */ class HardwareVideoEncoder$$Lambda$0 implements Runnable {
    private final HardwareVideoEncoder arg$1;
    private final int arg$2;

    HardwareVideoEncoder$$Lambda$0(HardwareVideoEncoder hardwareVideoEncoder, int i) {
        this.arg$1 = hardwareVideoEncoder;
        this.arg$2 = i;
    }

    public void run() {
        this.arg$1.lambda$deliverEncodedImage$0$HardwareVideoEncoder(this.arg$2);
    }
}
