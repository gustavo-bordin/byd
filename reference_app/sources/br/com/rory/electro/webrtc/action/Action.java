package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import org.json.JSONObject;

public interface Action {
    void execute(Context context, d dVar, JSONObject jSONObject);
}
