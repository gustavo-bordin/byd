package org.webrtc.audio;

import android.media.AudioRecord;
import java.util.concurrent.Callable;

final /* synthetic */ class WebRtcAudioRecord$$Lambda$0 implements Callable {
    private final WebRtcAudioRecord arg$1;
    private final AudioRecord arg$2;

    WebRtcAudioRecord$$Lambda$0(WebRtcAudioRecord webRtcAudioRecord, AudioRecord audioRecord) {
        this.arg$1 = webRtcAudioRecord;
        this.arg$2 = audioRecord;
    }

    public Object call() {
        return this.arg$1.lambda$scheduleLogRecordingConfigurationsTask$0$WebRtcAudioRecord(this.arg$2);
    }
}
