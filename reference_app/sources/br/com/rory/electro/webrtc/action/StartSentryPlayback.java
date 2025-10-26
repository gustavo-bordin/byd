package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

public class StartSentryPlayback implements Action {
    static {
        NativeLoader.classesInit0(229);
    }

    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
