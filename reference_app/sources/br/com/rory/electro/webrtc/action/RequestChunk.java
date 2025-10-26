package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

public class RequestChunk implements Action {
    static {
        NativeLoader.classesInit0(331);
    }

    private static native String getTag();

    private native void sendError(d dVar, String str);

    private native void sendRequestedChunks(d dVar, String str, int i, int i2);

    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
