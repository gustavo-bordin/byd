package br.com.rory.electro.receiver.push.action;

import android.content.Context;
import org.json.JSONObject;

public interface PushAction {
    void execute(Context context, JSONObject jSONObject);
}
