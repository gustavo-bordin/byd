package br.com.rory.electro.webrtc.action;

import android.content.Context;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

public class DownloadSentryVideo implements Action {
    private static final int CHUNK_SIZE = 65536;
    private static File currentFile = null;
    private static String currentFilePath = "";
    private static ExecutorService executor = Executors.newSingleThreadExecutor();
    private static volatile boolean isCancelled;

    static {
        NativeLoader.classesInit0(194);
    }

    public static native void cancelDownload();

    public static native int getChunkSize();

    public static native File getCurrentFile();

    private static native String getTag();

    /* access modifiers changed from: private */
    public native void prepareVideoDownload(d dVar, String str);

    /* access modifiers changed from: private */
    public native void sendError(d dVar, String str);

    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
