package org.webrtc;

import android.hardware.Camera;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraVideoCapturer;

public class Camera1Enumerator implements CameraEnumerator {
    private static final String TAG = "Camera1Enumerator";
    private static List<List<CameraEnumerationAndroid.CaptureFormat>> cachedSupportedFormats;
    private final boolean captureToTexture;

    public Camera1Enumerator() {
        this(true);
    }

    public Camera1Enumerator(boolean z) {
        this.captureToTexture = z;
    }

    static List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> convertFramerates(List<int[]> list) {
        ArrayList arrayList = new ArrayList();
        for (int[] next : list) {
            arrayList.add(new CameraEnumerationAndroid.CaptureFormat.FramerateRange(next[0], next[1]));
        }
        return arrayList;
    }

    static List<Size> convertSizes(List<Camera.Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Camera.Size next : list) {
            arrayList.add(new Size(next.width, next.height));
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.List<org.webrtc.CameraEnumerationAndroid.CaptureFormat> enumerateFormats(int r9) {
        /*
            java.lang.String r0 = "Camera1Enumerator"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Get supported formats for camera index "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r2 = "."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            org.webrtc.Logging.d(r0, r1)
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2 = 0
            java.lang.String r3 = "Camera1Enumerator"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x00ca }
            r4.<init>()     // Catch:{ RuntimeException -> 0x00ca }
            java.lang.String r5 = "Opening camera with index "
            r4.append(r5)     // Catch:{ RuntimeException -> 0x00ca }
            r4.append(r9)     // Catch:{ RuntimeException -> 0x00ca }
            java.lang.String r4 = r4.toString()     // Catch:{ RuntimeException -> 0x00ca }
            org.webrtc.Logging.d(r3, r4)     // Catch:{ RuntimeException -> 0x00ca }
            android.hardware.Camera r3 = android.hardware.Camera.open(r9)     // Catch:{ RuntimeException -> 0x00ca }
            android.hardware.Camera$Parameters r2 = r3.getParameters()     // Catch:{ RuntimeException -> 0x00c5, all -> 0x00c2 }
            if (r3 == 0) goto L_0x0043
            r3.release()
        L_0x0043:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r4 = r2.getSupportedPreviewFpsRange()     // Catch:{ Exception -> 0x0082 }
            r5 = 0
            if (r4 == 0) goto L_0x0060
            int r6 = r4.size()     // Catch:{ Exception -> 0x0082 }
            r7 = 1
            int r6 = r6 - r7
            java.lang.Object r4 = r4.get(r6)     // Catch:{ Exception -> 0x0082 }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x0082 }
            r5 = r4[r5]     // Catch:{ Exception -> 0x0082 }
            r4 = r4[r7]     // Catch:{ Exception -> 0x0082 }
            goto L_0x0061
        L_0x0060:
            r4 = r5
        L_0x0061:
            java.util.List r2 = r2.getSupportedPreviewSizes()     // Catch:{ Exception -> 0x0082 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x0082 }
        L_0x0069:
            boolean r6 = r2.hasNext()     // Catch:{ Exception -> 0x0082 }
            if (r6 == 0) goto L_0x0099
            java.lang.Object r6 = r2.next()     // Catch:{ Exception -> 0x0082 }
            android.hardware.Camera$Size r6 = (android.hardware.Camera.Size) r6     // Catch:{ Exception -> 0x0082 }
            org.webrtc.CameraEnumerationAndroid$CaptureFormat r7 = new org.webrtc.CameraEnumerationAndroid$CaptureFormat     // Catch:{ Exception -> 0x0082 }
            int r8 = r6.width     // Catch:{ Exception -> 0x0082 }
            int r6 = r6.height     // Catch:{ Exception -> 0x0082 }
            r7.<init>(r8, r6, r5, r4)     // Catch:{ Exception -> 0x0082 }
            r3.add(r7)     // Catch:{ Exception -> 0x0082 }
            goto L_0x0069
        L_0x0082:
            r2 = move-exception
            java.lang.String r4 = "Camera1Enumerator"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "getSupportedFormats() failed on camera index "
            r5.append(r6)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            org.webrtc.Logging.e(r4, r5, r2)
        L_0x0099:
            long r4 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r2 = "Camera1Enumerator"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Get supported formats for camera index "
            r6.append(r7)
            r6.append(r9)
            java.lang.String r9 = " done. Time spent: "
            r6.append(r9)
            long r4 = r4 - r0
            r6.append(r4)
            java.lang.String r9 = " ms."
            r6.append(r9)
            java.lang.String r9 = r6.toString()
            org.webrtc.Logging.d(r2, r9)
            return r3
        L_0x00c2:
            r9 = move-exception
            r2 = r3
            goto L_0x00ec
        L_0x00c5:
            r0 = move-exception
            r2 = r3
            goto L_0x00cb
        L_0x00c8:
            r9 = move-exception
            goto L_0x00ec
        L_0x00ca:
            r0 = move-exception
        L_0x00cb:
            java.lang.String r1 = "Camera1Enumerator"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c8 }
            r3.<init>()     // Catch:{ all -> 0x00c8 }
            java.lang.String r4 = "Open camera failed on camera index "
            r3.append(r4)     // Catch:{ all -> 0x00c8 }
            r3.append(r9)     // Catch:{ all -> 0x00c8 }
            java.lang.String r9 = r3.toString()     // Catch:{ all -> 0x00c8 }
            org.webrtc.Logging.e(r1, r9, r0)     // Catch:{ all -> 0x00c8 }
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ all -> 0x00c8 }
            r9.<init>()     // Catch:{ all -> 0x00c8 }
            if (r2 == 0) goto L_0x00eb
            r2.release()
        L_0x00eb:
            return r9
        L_0x00ec:
            if (r2 == 0) goto L_0x00f1
            r2.release()
        L_0x00f1:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.Camera1Enumerator.enumerateFormats(int):java.util.List");
    }

    static int getCameraIndex(String str) {
        Logging.d(TAG, "getCameraIndex: " + str);
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            if (str.equals(getDeviceName(i))) {
                return i;
            }
        }
        throw new IllegalArgumentException("No such camera: " + str);
    }

    @Nullable
    private static Camera.CameraInfo getCameraInfo(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (Exception e) {
            Logging.e(TAG, "getCameraInfo failed on index " + i, e);
            return null;
        }
    }

    @Nullable
    static String getDeviceName(int i) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i);
        if (cameraInfo == null) {
            return null;
        }
        String str = cameraInfo.facing == 1 ? "front" : "back";
        return "Camera " + i + ", Facing " + str + ", Orientation " + cameraInfo.orientation;
    }

    static synchronized List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(int i) {
        List<CameraEnumerationAndroid.CaptureFormat> list;
        synchronized (Camera1Enumerator.class) {
            if (cachedSupportedFormats == null) {
                cachedSupportedFormats = new ArrayList();
                for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
                    cachedSupportedFormats.add(enumerateFormats(i2));
                }
            }
            list = cachedSupportedFormats.get(i);
        }
        return list;
    }

    public CameraVideoCapturer createCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler) {
        return new Camera1Capturer(str, cameraEventsHandler, this.captureToTexture);
    }

    public String[] getDeviceNames() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            String deviceName = getDeviceName(i);
            if (deviceName != null) {
                arrayList.add(deviceName);
                Logging.d(TAG, "Index: " + i + ". " + deviceName);
            } else {
                Logging.e(TAG, "Index: " + i + ". Failed to query camera name.");
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String str) {
        return getSupportedFormats(getCameraIndex(str));
    }

    public boolean isBackFacing(String str) {
        Camera.CameraInfo cameraInfo = getCameraInfo(getCameraIndex(str));
        return cameraInfo != null && cameraInfo.facing == 0;
    }

    public boolean isFrontFacing(String str) {
        Camera.CameraInfo cameraInfo = getCameraInfo(getCameraIndex(str));
        return cameraInfo != null && cameraInfo.facing == 1;
    }
}
