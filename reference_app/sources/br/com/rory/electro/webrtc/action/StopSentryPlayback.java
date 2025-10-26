package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

public class StopSentryPlayback implements Action {
    static {
        NativeLoader.classesInit0(267);
    }

    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
