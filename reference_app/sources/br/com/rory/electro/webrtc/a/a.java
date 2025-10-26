package br.com.rory.electro.webrtc.a;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import br.com.rory.electro.webrtc.action.Action;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.Date;
import java.util.List;
import org.json.JSONObject;

public abstract class a implements Action {
    static {
        NativeLoader.classesInit0(42);
    }

    private static native String getLOG_TAG();

    private native long getVideoDuration(String str);

    private native boolean isToday(Date date);

    /* access modifiers changed from: protected */
    public native void beforeExecute(Context context, Date date);

    public native void execute(Context context, d dVar, JSONObject jSONObject);

    /* access modifiers changed from: protected */
    public abstract String getActionName();

    /* access modifiers changed from: protected */
    public abstract List<File> getAllRecordingDirectories(Context context, Date date);

    /* access modifiers changed from: protected */
    public abstract File getRecordingDirectory(Context context, Date date);
}
