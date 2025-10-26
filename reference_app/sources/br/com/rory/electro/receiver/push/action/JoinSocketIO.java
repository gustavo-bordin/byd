package br.com.rory.electro.receiver.push.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.webrtc.PeerConnection;

public class JoinSocketIO implements PushAction {
    public static final Map<String, PeerConnection> rtcRooms = new HashMap();
    public static final Map<String, d> socketRooms = new HashMap();

    static {
        NativeLoader.classesInit0(286);
    }

    private native synchronized boolean validateRTCConnections(String str);

    private native synchronized boolean validateSocketConnections(String str);

    public native void execute(Context context, JSONObject jSONObject);
}
