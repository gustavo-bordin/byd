package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

public class Status implements Action {
    static {
        NativeLoader.classesInit0(157);
    }

    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
