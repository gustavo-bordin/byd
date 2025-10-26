package br.com.rory.electro.webrtc;

import com.rory.electro.p000native.NativeLoader;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpTransceiver;

public class a implements PeerConnection.Observer {
    static {
        NativeLoader.classesInit0(322);
    }

    public native void onAddStream(MediaStream mediaStream);

    public native void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr);

    public native void onConnectionChange(PeerConnection.PeerConnectionState peerConnectionState);

    public native void onDataChannel(DataChannel dataChannel);

    public native void onIceCandidate(IceCandidate iceCandidate);

    public native void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr);

    public native void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState);

    public native void onIceConnectionReceivingChange(boolean z);

    public native void onIceGatheringChange(PeerConnection.IceGatheringState iceGatheringState);

    public native void onRemoveStream(MediaStream mediaStream);

    public native void onRemoveTrack(RtpReceiver rtpReceiver);

    public native void onRenegotiationNeeded();

    public native void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent);

    public native void onSignalingChange(PeerConnection.SignalingState signalingState);

    public native void onStandardizedIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState);

    public native void onTrack(RtpTransceiver rtpTransceiver);
}
