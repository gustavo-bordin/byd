package br.com.rory.electro.webrtc.action;

import android.content.Context;
import android.os.AsyncTask;
import br.com.rory.electro.k.a.d;
import com.rory.electro.p000native.NativeLoader;
import org.json.JSONObject;

public class DownloadGif implements Action {
    private static DownloadTask currentDownloadTask;
    /* access modifiers changed from: private */
    public static boolean isCancelled;
    /* access modifiers changed from: private */
    public static boolean isDownloading;

    private class DownloadTask extends AsyncTask<String, Integer, String> {
        private String fileName;
        private d socketIOManager;

        static {
            NativeLoader.classesInit0(288);
        }

        public DownloadTask(d dVar, String str) {
            this.socketIOManager = dVar;
            this.fileName = str;
        }

        /* access modifiers changed from: protected */
        public native String doInBackground(String... strArr);

        /* access modifiers changed from: protected */
        public native void onCancelled();

        /* access modifiers changed from: protected */
        public native void onPostExecute(String str);

        /* access modifiers changed from: protected */
        public native void onProgressUpdate(Integer... numArr);
    }

    static {
        NativeLoader.classesInit0(155);
    }

    private native String getBaseUrl(Context context);

    /* access modifiers changed from: private */
    public static native String getTag();

    private native void handleCancelDownload(d dVar);

    /* access modifiers changed from: private */
    public native void resetDownloadState();

    /* access modifiers changed from: private */
    public native void sendCompleteResponse(d dVar, String str);

    /* access modifiers changed from: private */
    public native void sendErrorResponse(d dVar, String str);

    /* access modifiers changed from: private */
    public native void sendProgressResponse(d dVar, int i);

    private native void sendStartAckResponse(d dVar);

    private native void startDownload(Context context, d dVar, String str, String str2);

    public native void execute(Context context, d dVar, JSONObject jSONObject);
}
