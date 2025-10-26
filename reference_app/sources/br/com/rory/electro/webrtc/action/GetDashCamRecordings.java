package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.webrtc.a.a;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.Date;
import java.util.List;

public class GetDashCamRecordings extends a {
    static {
        NativeLoader.classesInit0(298);
    }

    /* access modifiers changed from: protected */
    public native void beforeExecute(Context context, Date date);

    /* access modifiers changed from: protected */
    public native String getActionName();

    /* access modifiers changed from: protected */
    public native List<File> getAllRecordingDirectories(Context context, Date date);

    /* access modifiers changed from: protected */
    public native File getRecordingDirectory(Context context, Date date);
}
