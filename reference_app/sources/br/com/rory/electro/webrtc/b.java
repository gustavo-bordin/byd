package br.com.rory.electro.webrtc;

import com.rory.electro.p000native.NativeLoader;
import org.webrtc.SdpObserver;
import org.webrtc.SessionDescription;

public class b implements SdpObserver {
    static {
        NativeLoader.classesInit0(323);
    }

    public native void onCreateFailure(String str);

    public native void onCreateSuccess(SessionDescription sessionDescription);

    public native void onSetFailure(String str);

    public native void onSetSuccess();
}
