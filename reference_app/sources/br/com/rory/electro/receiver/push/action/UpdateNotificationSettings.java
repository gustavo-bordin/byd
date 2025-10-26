package br.com.rory.electro.receiver.push.action;

import android.content.Context;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

public class UpdateNotificationSettings implements PushAction {
    static {
        NativeLoader.classesInit0(168);
    }

    private static native String getTag();

    public native void execute(Context context, JSONObject jSONObject);
}
