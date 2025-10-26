package org.webrtc;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.webrtc.EglBase;
import org.webrtc.RendererCommon;

public class EglRenderer implements VideoSink {
    private static final long LOG_INTERVAL_SEC = 4;
    private static final String TAG = "EglRenderer";
    private final GlTextureFrameBuffer bitmapTextureFramebuffer;
    private final Matrix drawMatrix;
    @Nullable
    private RendererCommon.GlDrawer drawer;
    /* access modifiers changed from: private */
    @Nullable
    public EglBase eglBase;
    private final EglSurfaceCreation eglSurfaceCreationRunnable;
    private volatile ErrorCallback errorCallback;
    private final Object fpsReductionLock;
    private final VideoFrameDrawer frameDrawer;
    private final ArrayList<FrameListenerAndParams> frameListeners;
    private final Object frameLock;
    private int framesDropped;
    private int framesReceived;
    private int framesRendered;
    /* access modifiers changed from: private */
    public final Object handlerLock;
    private float layoutAspectRatio;
    private final Object layoutLock;
    /* access modifiers changed from: private */
    public final Runnable logStatisticsRunnable;
    private long minRenderPeriodNs;
    private boolean mirrorHorizontally;
    private boolean mirrorVertically;
    protected final String name;
    private long nextFrameTimeNs;
    @Nullable
    private VideoFrame pendingFrame;
    private long renderSwapBufferTimeNs;
    /* access modifiers changed from: private */
    @Nullable
    public Handler renderThreadHandler;
    private long renderTimeNs;
    private final Object statisticsLock;
    private long statisticsStartTimeNs;
    private boolean usePresentationTimeStamp;

    private class EglSurfaceCreation implements Runnable {
        private Object surface;

        private EglSurfaceCreation() {
        }

        public synchronized void run() {
            if (!(this.surface == null || EglRenderer.this.eglBase == null || EglRenderer.this.eglBase.hasSurface())) {
                if (this.surface instanceof Surface) {
                    EglRenderer.this.eglBase.createSurface((Surface) this.surface);
                } else if (this.surface instanceof SurfaceTexture) {
                    EglRenderer.this.eglBase.createSurface((SurfaceTexture) this.surface);
                } else {
                    throw new IllegalStateException("Invalid surface: " + this.surface);
                }
                EglRenderer.this.eglBase.makeCurrent();
                GLES20.glPixelStorei(3317, 1);
            }
        }

        public synchronized void setSurface(Object obj) {
            this.surface = obj;
        }
    }

    public interface ErrorCallback {
        void onGlOutOfMemory();
    }

    public interface FrameListener {
        void onFrame(Bitmap bitmap);
    }

    private static class FrameListenerAndParams {
        public final boolean applyFpsReduction;
        public final RendererCommon.GlDrawer drawer;
        public final FrameListener listener;
        public final float scale;

        public FrameListenerAndParams(FrameListener frameListener, float f, RendererCommon.GlDrawer glDrawer, boolean z) {
            this.listener = frameListener;
            this.scale = f;
            this.drawer = glDrawer;
            this.applyFpsReduction = z;
        }
    }

    private static class HandlerWithExceptionCallback extends Handler {
        private final Runnable exceptionCallback;

        public HandlerWithExceptionCallback(Looper looper, Runnable runnable) {
            super(looper);
            this.exceptionCallback = runnable;
        }

        public void dispatchMessage(Message message) {
            try {
                super.dispatchMessage(message);
            } catch (Exception e) {
                Logging.e(EglRenderer.TAG, "Exception on EglRenderer thread", e);
                this.exceptionCallback.run();
                throw e;
            }
        }
    }

    public EglRenderer(String str) {
        this(str, new VideoFrameDrawer());
    }

    public EglRenderer(String str, VideoFrameDrawer videoFrameDrawer) {
        this.handlerLock = new Object();
        this.frameListeners = new ArrayList<>();
        this.fpsReductionLock = new Object();
        this.drawMatrix = new Matrix();
        this.frameLock = new Object();
        this.layoutLock = new Object();
        this.statisticsLock = new Object();
        this.bitmapTextureFramebuffer = new GlTextureFrameBuffer(6408);
        this.logStatisticsRunnable = new Runnable() {
            public void run() {
                EglRenderer.this.logStatistics();
                synchronized (EglRenderer.this.handlerLock) {
                    if (EglRenderer.this.renderThreadHandler != null) {
                        EglRenderer.this.renderThreadHandler.removeCallbacks(EglRenderer.this.logStatisticsRunnable);
                        EglRenderer.this.renderThreadHandler.postDelayed(EglRenderer.this.logStatisticsRunnable, TimeUnit.SECONDS.toMillis(4));
                    }
                }
            }
        };
        this.eglSurfaceCreationRunnable = new EglSurfaceCreation();
        this.name = str;
        this.frameDrawer = videoFrameDrawer;
    }

    private String averageTimeAsString(long j, int i) {
        if (i <= 0) {
            return "NA";
        }
        return TimeUnit.NANOSECONDS.toMicros(j / ((long) i)) + " us";
    }

    /* access modifiers changed from: private */
    /* renamed from: clearSurfaceOnRenderThread */
    public void lambda$clearImage$6$EglRenderer(float f, float f2, float f3, float f4) {
        if (this.eglBase != null && this.eglBase.hasSurface()) {
            logD("clearSurface");
            GLES20.glClearColor(f, f2, f3, f4);
            GLES20.glClear(16384);
            this.eglBase.swapBuffers();
        }
    }

    private void createEglSurfaceInternal(Object obj) {
        this.eglSurfaceCreationRunnable.setSurface(obj);
        postToRenderThread(this.eglSurfaceCreationRunnable);
    }

    private void logD(String str) {
        Logging.d(TAG, this.name + str);
    }

    private void logE(String str, Throwable th) {
        Logging.e(TAG, this.name + str, th);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x00a8, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void logStatistics() {
        /*
            r11 = this;
            java.text.DecimalFormat r0 = new java.text.DecimalFormat
            java.lang.String r1 = "#.0"
            r0.<init>(r1)
            long r1 = java.lang.System.nanoTime()
            java.lang.Object r3 = r11.statisticsLock
            monitor-enter(r3)
            long r4 = r11.statisticsStartTimeNs     // Catch:{ all -> 0x00a9 }
            long r4 = r1 - r4
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x00a7
            long r6 = r11.minRenderPeriodNs     // Catch:{ all -> 0x00a9 }
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L_0x0029
            int r6 = r11.framesReceived     // Catch:{ all -> 0x00a9 }
            if (r6 != 0) goto L_0x0029
            goto L_0x00a7
        L_0x0029:
            int r6 = r11.framesRendered     // Catch:{ all -> 0x00a9 }
            long r6 = (long) r6     // Catch:{ all -> 0x00a9 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x00a9 }
            r9 = 1
            long r8 = r8.toNanos(r9)     // Catch:{ all -> 0x00a9 }
            long r6 = r6 * r8
            float r6 = (float) r6     // Catch:{ all -> 0x00a9 }
            float r7 = (float) r4     // Catch:{ all -> 0x00a9 }
            float r6 = r6 / r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a9 }
            r7.<init>()     // Catch:{ all -> 0x00a9 }
            java.lang.String r8 = "Duration: "
            r7.append(r8)     // Catch:{ all -> 0x00a9 }
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x00a9 }
            long r4 = r8.toMillis(r4)     // Catch:{ all -> 0x00a9 }
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            java.lang.String r4 = " ms. Frames received: "
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            int r4 = r11.framesReceived     // Catch:{ all -> 0x00a9 }
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            java.lang.String r4 = ". Dropped: "
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            int r4 = r11.framesDropped     // Catch:{ all -> 0x00a9 }
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            java.lang.String r4 = ". Rendered: "
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            int r4 = r11.framesRendered     // Catch:{ all -> 0x00a9 }
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            java.lang.String r4 = ". Render fps: "
            r7.append(r4)     // Catch:{ all -> 0x00a9 }
            double r4 = (double) r6     // Catch:{ all -> 0x00a9 }
            java.lang.String r0 = r0.format(r4)     // Catch:{ all -> 0x00a9 }
            r7.append(r0)     // Catch:{ all -> 0x00a9 }
            java.lang.String r0 = ". Average render time: "
            r7.append(r0)     // Catch:{ all -> 0x00a9 }
            long r4 = r11.renderTimeNs     // Catch:{ all -> 0x00a9 }
            int r0 = r11.framesRendered     // Catch:{ all -> 0x00a9 }
            java.lang.String r0 = r11.averageTimeAsString(r4, r0)     // Catch:{ all -> 0x00a9 }
            r7.append(r0)     // Catch:{ all -> 0x00a9 }
            java.lang.String r0 = ". Average swapBuffer time: "
            r7.append(r0)     // Catch:{ all -> 0x00a9 }
            long r4 = r11.renderSwapBufferTimeNs     // Catch:{ all -> 0x00a9 }
            int r0 = r11.framesRendered     // Catch:{ all -> 0x00a9 }
            java.lang.String r0 = r11.averageTimeAsString(r4, r0)     // Catch:{ all -> 0x00a9 }
            r7.append(r0)     // Catch:{ all -> 0x00a9 }
            java.lang.String r0 = "."
            r7.append(r0)     // Catch:{ all -> 0x00a9 }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x00a9 }
            r11.logD(r0)     // Catch:{ all -> 0x00a9 }
            r11.resetStatistics(r1)     // Catch:{ all -> 0x00a9 }
            monitor-exit(r3)     // Catch:{ all -> 0x00a9 }
            return
        L_0x00a7:
            monitor-exit(r3)     // Catch:{ all -> 0x00a9 }
            return
        L_0x00a9:
            r11 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00a9 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.EglRenderer.logStatistics():void");
    }

    private void logW(String str) {
        Logging.w(TAG, this.name + str);
    }

    private void notifyCallbacks(VideoFrame videoFrame, boolean z) {
        Bitmap bitmap;
        FrameListener frameListener;
        if (!this.frameListeners.isEmpty()) {
            this.drawMatrix.reset();
            this.drawMatrix.preTranslate(0.5f, 0.5f);
            this.drawMatrix.preScale(this.mirrorHorizontally ? -1.0f : 1.0f, this.mirrorVertically ? -1.0f : 1.0f);
            this.drawMatrix.preScale(1.0f, -1.0f);
            this.drawMatrix.preTranslate(-0.5f, -0.5f);
            Iterator<FrameListenerAndParams> it = this.frameListeners.iterator();
            while (it.hasNext()) {
                FrameListenerAndParams next = it.next();
                if (z || !next.applyFpsReduction) {
                    it.remove();
                    int rotatedWidth = (int) (next.scale * ((float) videoFrame.getRotatedWidth()));
                    int rotatedHeight = (int) (next.scale * ((float) videoFrame.getRotatedHeight()));
                    if (rotatedWidth == 0 || rotatedHeight == 0) {
                        frameListener = next.listener;
                        bitmap = null;
                    } else {
                        this.bitmapTextureFramebuffer.setSize(rotatedWidth, rotatedHeight);
                        GLES20.glBindFramebuffer(36160, this.bitmapTextureFramebuffer.getFrameBufferId());
                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.bitmapTextureFramebuffer.getTextureId(), 0);
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        GLES20.glClear(16384);
                        this.frameDrawer.drawFrame(videoFrame, next.drawer, this.drawMatrix, 0, 0, rotatedWidth, rotatedHeight);
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(rotatedWidth * rotatedHeight * 4);
                        GLES20.glViewport(0, 0, rotatedWidth, rotatedHeight);
                        GLES20.glReadPixels(0, 0, rotatedWidth, rotatedHeight, 6408, 5121, allocateDirect);
                        GLES20.glBindFramebuffer(36160, 0);
                        GlUtil.checkNoGLES2Error("EglRenderer.notifyCallbacks");
                        bitmap = Bitmap.createBitmap(rotatedWidth, rotatedHeight, Bitmap.Config.ARGB_8888);
                        bitmap.copyPixelsFromBuffer(allocateDirect);
                        frameListener = next.listener;
                    }
                    frameListener.onFrame(bitmap);
                }
            }
        }
    }

    private void postToRenderThread(Runnable runnable) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                this.renderThreadHandler.post(runnable);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
        if (r14.eglBase == null) goto L_0x0139;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0019, code lost:
        if (r14.eglBase.hasSurface() != false) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        r0 = r14.fpsReductionLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001f, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002b, code lost:
        if (r14.minRenderPeriodNs != Long.MAX_VALUE) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002d, code lost:
        r11 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0035, code lost:
        if (r14.minRenderPeriodNs > 0) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0037, code lost:
        r11 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0039, code lost:
        r3 = java.lang.System.nanoTime();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0041, code lost:
        if (r3 >= r14.nextFrameTimeNs) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0043, code lost:
        logD("Skipping frame rendering - fps reduction is active.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0049, code lost:
        r14.nextFrameTimeNs += r14.minRenderPeriodNs;
        r14.nextFrameTimeNs = java.lang.Math.max(r14.nextFrameTimeNs, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0059, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005a, code lost:
        r12 = java.lang.System.nanoTime();
        r0 = ((float) r9.getRotatedWidth()) / ((float) r9.getRotatedHeight());
        r1 = r14.layoutLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006b, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0071, code lost:
        if (r14.layoutAspectRatio == 0.0f) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0073, code lost:
        r2 = r14.layoutAspectRatio;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0076, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0077, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0078, code lost:
        r4 = 1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x007c, code lost:
        if (r0 <= r2) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x007e, code lost:
        r0 = r2 / r0;
        r1 = 1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0082, code lost:
        r1 = r0 / r2;
        r0 = 1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0085, code lost:
        r14.drawMatrix.reset();
        r14.drawMatrix.preTranslate(0.5f, 0.5f);
        r2 = r14.drawMatrix;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0097, code lost:
        if (r14.mirrorHorizontally == false) goto L_0x009b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0099, code lost:
        r5 = -1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x009b, code lost:
        r5 = 1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x009e, code lost:
        if (r14.mirrorVertically == false) goto L_0x00a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a0, code lost:
        r4 = -1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a1, code lost:
        r2.preScale(r5, r4);
        r14.drawMatrix.preScale(r0, r1);
        r14.drawMatrix.preTranslate(-0.5f, -0.5f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b0, code lost:
        if (r11 == false) goto L_0x010b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        android.opengl.GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        android.opengl.GLES20.glClear(16384);
        r14.frameDrawer.drawFrame(r9, r14.drawer, r14.drawMatrix, 0, 0, r14.eglBase.surfaceWidth(), r14.eglBase.surfaceHeight());
        r0 = java.lang.System.nanoTime();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d8, code lost:
        if (r14.usePresentationTimeStamp == false) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00da, code lost:
        r14.eglBase.swapBuffers(r9.getTimestampNs());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e4, code lost:
        r14.eglBase.swapBuffers();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e9, code lost:
        r2 = java.lang.System.nanoTime();
        r4 = r14.statisticsLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00ef, code lost:
        monitor-enter(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
        r14.framesRendered++;
        r14.renderTimeNs += r2 - r12;
        r14.renderSwapBufferTimeNs += r2 - r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0102, code lost:
        monitor-exit(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0107, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0109, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x010b, code lost:
        notifyCallbacks(r9, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x010e, code lost:
        r9.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0111, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        logE("Error while drawing frame", r0);
        r0 = r14.errorCallback;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0119, code lost:
        if (r0 != null) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x011b, code lost:
        r0.onGlOutOfMemory();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x011e, code lost:
        r14.drawer.release();
        r14.frameDrawer.release();
        r14.bitmapTextureFramebuffer.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x012f, code lost:
        r9.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0132, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0139, code lost:
        logD("Dropping frame - No surface");
        r9.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0141, code lost:
        return;
     */
    /* renamed from: renderFrameOnRenderThread */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void bridge$lambda$0$EglRenderer() {
        /*
            r14 = this;
            java.lang.Object r0 = r14.frameLock
            monitor-enter(r0)
            org.webrtc.VideoFrame r1 = r14.pendingFrame     // Catch:{ all -> 0x0142 }
            if (r1 != 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0142 }
            return
        L_0x0009:
            org.webrtc.VideoFrame r9 = r14.pendingFrame     // Catch:{ all -> 0x0142 }
            r1 = 0
            r14.pendingFrame = r1     // Catch:{ all -> 0x0142 }
            monitor-exit(r0)     // Catch:{ all -> 0x0142 }
            org.webrtc.EglBase r0 = r14.eglBase
            if (r0 == 0) goto L_0x0139
            org.webrtc.EglBase r0 = r14.eglBase
            boolean r0 = r0.hasSurface()
            if (r0 != 0) goto L_0x001d
            goto L_0x0139
        L_0x001d:
            java.lang.Object r0 = r14.fpsReductionLock
            monitor-enter(r0)
            long r1 = r14.minRenderPeriodNs     // Catch:{ all -> 0x0136 }
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            r10 = 1
            if (r1 != 0) goto L_0x002f
        L_0x002d:
            r11 = r2
            goto L_0x0059
        L_0x002f:
            long r3 = r14.minRenderPeriodNs     // Catch:{ all -> 0x0136 }
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L_0x0039
        L_0x0037:
            r11 = r10
            goto L_0x0059
        L_0x0039:
            long r3 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0136 }
            long r5 = r14.nextFrameTimeNs     // Catch:{ all -> 0x0136 }
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x0049
            java.lang.String r1 = "Skipping frame rendering - fps reduction is active."
            r14.logD(r1)     // Catch:{ all -> 0x0136 }
            goto L_0x002d
        L_0x0049:
            long r1 = r14.nextFrameTimeNs     // Catch:{ all -> 0x0136 }
            long r5 = r14.minRenderPeriodNs     // Catch:{ all -> 0x0136 }
            long r1 = r1 + r5
            r14.nextFrameTimeNs = r1     // Catch:{ all -> 0x0136 }
            long r1 = r14.nextFrameTimeNs     // Catch:{ all -> 0x0136 }
            long r1 = java.lang.Math.max(r1, r3)     // Catch:{ all -> 0x0136 }
            r14.nextFrameTimeNs = r1     // Catch:{ all -> 0x0136 }
            goto L_0x0037
        L_0x0059:
            monitor-exit(r0)     // Catch:{ all -> 0x0136 }
            long r12 = java.lang.System.nanoTime()
            int r0 = r9.getRotatedWidth()
            float r0 = (float) r0
            int r1 = r9.getRotatedHeight()
            float r1 = (float) r1
            float r0 = r0 / r1
            java.lang.Object r1 = r14.layoutLock
            monitor-enter(r1)
            float r2 = r14.layoutAspectRatio     // Catch:{ all -> 0x0133 }
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x0076
            float r2 = r14.layoutAspectRatio     // Catch:{ all -> 0x0133 }
            goto L_0x0077
        L_0x0076:
            r2 = r0
        L_0x0077:
            monitor-exit(r1)     // Catch:{ all -> 0x0133 }
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r1 <= 0) goto L_0x0082
            float r0 = r2 / r0
            r1 = r4
            goto L_0x0085
        L_0x0082:
            float r0 = r0 / r2
            r1 = r0
            r0 = r4
        L_0x0085:
            android.graphics.Matrix r2 = r14.drawMatrix
            r2.reset()
            android.graphics.Matrix r2 = r14.drawMatrix
            r5 = 1056964608(0x3f000000, float:0.5)
            r2.preTranslate(r5, r5)
            android.graphics.Matrix r2 = r14.drawMatrix
            boolean r5 = r14.mirrorHorizontally
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r5 == 0) goto L_0x009b
            r5 = r6
            goto L_0x009c
        L_0x009b:
            r5 = r4
        L_0x009c:
            boolean r7 = r14.mirrorVertically
            if (r7 == 0) goto L_0x00a1
            r4 = r6
        L_0x00a1:
            r2.preScale(r5, r4)
            android.graphics.Matrix r2 = r14.drawMatrix
            r2.preScale(r0, r1)
            android.graphics.Matrix r0 = r14.drawMatrix
            r1 = -1090519040(0xffffffffbf000000, float:-0.5)
            r0.preTranslate(r1, r1)
            if (r11 == 0) goto L_0x010b
            android.opengl.GLES20.glClearColor(r3, r3, r3, r3)     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            r0 = 16384(0x4000, float:2.2959E-41)
            android.opengl.GLES20.glClear(r0)     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            org.webrtc.VideoFrameDrawer r1 = r14.frameDrawer     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            org.webrtc.RendererCommon$GlDrawer r3 = r14.drawer     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            android.graphics.Matrix r4 = r14.drawMatrix     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            r5 = 0
            r6 = 0
            org.webrtc.EglBase r0 = r14.eglBase     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            int r7 = r0.surfaceWidth()     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            org.webrtc.EglBase r0 = r14.eglBase     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            int r8 = r0.surfaceHeight()     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            r2 = r9
            r1.drawFrame(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            long r0 = java.lang.System.nanoTime()     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            boolean r2 = r14.usePresentationTimeStamp     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            if (r2 == 0) goto L_0x00e4
            org.webrtc.EglBase r2 = r14.eglBase     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            long r3 = r9.getTimestampNs()     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            r2.swapBuffers(r3)     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            goto L_0x00e9
        L_0x00e4:
            org.webrtc.EglBase r2 = r14.eglBase     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            r2.swapBuffers()     // Catch:{ GlOutOfMemoryException -> 0x0109 }
        L_0x00e9:
            long r2 = java.lang.System.nanoTime()     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            java.lang.Object r4 = r14.statisticsLock     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            monitor-enter(r4)     // Catch:{ GlOutOfMemoryException -> 0x0109 }
            int r5 = r14.framesRendered     // Catch:{ all -> 0x0104 }
            int r5 = r5 + r10
            r14.framesRendered = r5     // Catch:{ all -> 0x0104 }
            long r5 = r14.renderTimeNs     // Catch:{ all -> 0x0104 }
            long r7 = r2 - r12
            long r5 = r5 + r7
            r14.renderTimeNs = r5     // Catch:{ all -> 0x0104 }
            long r5 = r14.renderSwapBufferTimeNs     // Catch:{ all -> 0x0104 }
            long r2 = r2 - r0
            long r5 = r5 + r2
            r14.renderSwapBufferTimeNs = r5     // Catch:{ all -> 0x0104 }
            monitor-exit(r4)     // Catch:{ all -> 0x0104 }
            goto L_0x010b
        L_0x0104:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0104 }
            throw r0     // Catch:{ GlOutOfMemoryException -> 0x0109 }
        L_0x0107:
            r14 = move-exception
            goto L_0x012f
        L_0x0109:
            r0 = move-exception
            goto L_0x0112
        L_0x010b:
            r14.notifyCallbacks(r9, r11)     // Catch:{ GlOutOfMemoryException -> 0x0109 }
        L_0x010e:
            r9.release()
            return
        L_0x0112:
            java.lang.String r1 = "Error while drawing frame"
            r14.logE(r1, r0)     // Catch:{ all -> 0x0107 }
            org.webrtc.EglRenderer$ErrorCallback r0 = r14.errorCallback     // Catch:{ all -> 0x0107 }
            if (r0 == 0) goto L_0x011e
            r0.onGlOutOfMemory()     // Catch:{ all -> 0x0107 }
        L_0x011e:
            org.webrtc.RendererCommon$GlDrawer r0 = r14.drawer     // Catch:{ all -> 0x0107 }
            r0.release()     // Catch:{ all -> 0x0107 }
            org.webrtc.VideoFrameDrawer r0 = r14.frameDrawer     // Catch:{ all -> 0x0107 }
            r0.release()     // Catch:{ all -> 0x0107 }
            org.webrtc.GlTextureFrameBuffer r14 = r14.bitmapTextureFramebuffer     // Catch:{ all -> 0x0107 }
            r14.release()     // Catch:{ all -> 0x0107 }
            goto L_0x010e
            return
        L_0x012f:
            r9.release()
            throw r14
        L_0x0133:
            r14 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0133 }
            throw r14
        L_0x0136:
            r14 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0136 }
            throw r14
        L_0x0139:
            java.lang.String r0 = "Dropping frame - No surface"
            r14.logD(r0)
            r9.release()
            return
        L_0x0142:
            r14 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0142 }
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.EglRenderer.bridge$lambda$0$EglRenderer():void");
    }

    private void resetStatistics(long j) {
        synchronized (this.statisticsLock) {
            this.statisticsStartTimeNs = j;
            this.framesReceived = 0;
            this.framesDropped = 0;
            this.framesRendered = 0;
            this.renderTimeNs = 0;
            this.renderSwapBufferTimeNs = 0;
        }
    }

    public void addFrameListener(FrameListener frameListener, float f) {
        addFrameListener(frameListener, f, (RendererCommon.GlDrawer) null, false);
    }

    public void addFrameListener(FrameListener frameListener, float f, RendererCommon.GlDrawer glDrawer) {
        addFrameListener(frameListener, f, glDrawer, false);
    }

    public void addFrameListener(FrameListener frameListener, float f, @Nullable RendererCommon.GlDrawer glDrawer, boolean z) {
        postToRenderThread(new EglRenderer$$Lambda$3(this, glDrawer, frameListener, f, z));
    }

    public void clearImage() {
        clearImage(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void clearImage(float f, float f2, float f3, float f4) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                this.renderThreadHandler.postAtFrontOfQueue(new EglRenderer$$Lambda$7(this, f, f2, f3, f4));
            }
        }
    }

    public void createEglSurface(SurfaceTexture surfaceTexture) {
        createEglSurfaceInternal(surfaceTexture);
    }

    public void createEglSurface(Surface surface) {
        createEglSurfaceInternal(surface);
    }

    public void disableFpsReduction() {
        setFpsReduction(Float.POSITIVE_INFINITY);
    }

    public void init(@Nullable EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        init(context, iArr, glDrawer, false);
    }

    public void init(@Nullable EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer, boolean z) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                throw new IllegalStateException(this.name + "Already initialized");
            }
            logD("Initializing EglRenderer");
            this.drawer = glDrawer;
            this.usePresentationTimeStamp = z;
            HandlerThread handlerThread = new HandlerThread(this.name + TAG);
            handlerThread.start();
            this.renderThreadHandler = new HandlerWithExceptionCallback(handlerThread.getLooper(), new Runnable() {
                public void run() {
                    synchronized (EglRenderer.this.handlerLock) {
                        Handler unused = EglRenderer.this.renderThreadHandler = null;
                    }
                }
            });
            ThreadUtils.invokeAtFrontUninterruptibly(this.renderThreadHandler, (Runnable) new EglRenderer$$Lambda$0(this, context, iArr));
            this.renderThreadHandler.post(this.eglSurfaceCreationRunnable);
            resetStatistics(System.nanoTime());
            this.renderThreadHandler.postDelayed(this.logStatisticsRunnable, TimeUnit.SECONDS.toMillis(4));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$addFrameListener$3$EglRenderer(RendererCommon.GlDrawer glDrawer, FrameListener frameListener, float f, boolean z) {
        if (glDrawer == null) {
            glDrawer = this.drawer;
        }
        this.frameListeners.add(new FrameListenerAndParams(frameListener, f, glDrawer, z));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$init$0$EglRenderer(EglBase.Context context, int[] iArr) {
        EglBase create;
        if (context == null) {
            logD("EglBase10.create context");
            create = EglBase.createEgl10(iArr);
        } else {
            logD("EglBase.create shared context");
            create = EglBase.create(context, iArr);
        }
        this.eglBase = create;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$release$1$EglRenderer(CountDownLatch countDownLatch) {
        synchronized (EglBase.lock) {
            GLES20.glUseProgram(0);
        }
        if (this.drawer != null) {
            this.drawer.release();
            this.drawer = null;
        }
        this.frameDrawer.release();
        this.bitmapTextureFramebuffer.release();
        if (this.eglBase != null) {
            logD("eglBase detach and release.");
            this.eglBase.detachCurrent();
            this.eglBase.release();
            this.eglBase = null;
        }
        this.frameListeners.clear();
        countDownLatch.countDown();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$release$2$EglRenderer(Looper looper) {
        logD("Quitting render thread.");
        looper.quit();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$releaseEglSurface$5$EglRenderer(Runnable runnable) {
        if (this.eglBase != null) {
            this.eglBase.detachCurrent();
            this.eglBase.releaseSurface();
        }
        runnable.run();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$removeFrameListener$4$EglRenderer(CountDownLatch countDownLatch, FrameListener frameListener) {
        countDownLatch.countDown();
        Iterator<FrameListenerAndParams> it = this.frameListeners.iterator();
        while (it.hasNext()) {
            if (it.next().listener == frameListener) {
                it.remove();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003c, code lost:
        if (r3 == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x003e, code lost:
        r6 = r5.statisticsLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0040, code lost:
        monitor-enter(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r5.framesDropped++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0046, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0047, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x004b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onFrame(org.webrtc.VideoFrame r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.statisticsLock
            monitor-enter(r0)
            int r1 = r5.framesReceived     // Catch:{ all -> 0x0052 }
            r2 = 1
            int r1 = r1 + r2
            r5.framesReceived = r1     // Catch:{ all -> 0x0052 }
            monitor-exit(r0)     // Catch:{ all -> 0x0052 }
            java.lang.Object r1 = r5.handlerLock
            monitor-enter(r1)
            android.os.Handler r0 = r5.renderThreadHandler     // Catch:{ all -> 0x004f }
            if (r0 != 0) goto L_0x0018
            java.lang.String r6 = "Dropping frame - Not initialized or already released."
            r5.logD(r6)     // Catch:{ all -> 0x004f }
            monitor-exit(r1)     // Catch:{ all -> 0x004f }
            return
        L_0x0018:
            java.lang.Object r0 = r5.frameLock     // Catch:{ all -> 0x004f }
            monitor-enter(r0)     // Catch:{ all -> 0x004f }
            org.webrtc.VideoFrame r3 = r5.pendingFrame     // Catch:{ all -> 0x004c }
            if (r3 == 0) goto L_0x0021
            r3 = r2
            goto L_0x0022
        L_0x0021:
            r3 = 0
        L_0x0022:
            if (r3 == 0) goto L_0x0029
            org.webrtc.VideoFrame r4 = r5.pendingFrame     // Catch:{ all -> 0x004c }
            r4.release()     // Catch:{ all -> 0x004c }
        L_0x0029:
            r5.pendingFrame = r6     // Catch:{ all -> 0x004c }
            org.webrtc.VideoFrame r6 = r5.pendingFrame     // Catch:{ all -> 0x004c }
            r6.retain()     // Catch:{ all -> 0x004c }
            android.os.Handler r6 = r5.renderThreadHandler     // Catch:{ all -> 0x004c }
            org.webrtc.EglRenderer$$Lambda$5 r4 = new org.webrtc.EglRenderer$$Lambda$5     // Catch:{ all -> 0x004c }
            r4.<init>(r5)     // Catch:{ all -> 0x004c }
            r6.post(r4)     // Catch:{ all -> 0x004c }
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            monitor-exit(r1)     // Catch:{ all -> 0x004f }
            if (r3 == 0) goto L_0x004b
            java.lang.Object r6 = r5.statisticsLock
            monitor-enter(r6)
            int r0 = r5.framesDropped     // Catch:{ all -> 0x0048 }
            int r0 = r0 + r2
            r5.framesDropped = r0     // Catch:{ all -> 0x0048 }
            monitor-exit(r6)     // Catch:{ all -> 0x0048 }
            return
        L_0x0048:
            r5 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0048 }
            throw r5
        L_0x004b:
            return
        L_0x004c:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            throw r5     // Catch:{ all -> 0x004f }
        L_0x004f:
            r5 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x004f }
            throw r5
        L_0x0052:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0052 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.EglRenderer.onFrame(org.webrtc.VideoFrame):void");
    }

    public void pauseVideo() {
        setFpsReduction(0.0f);
    }

    public void printStackTrace() {
        synchronized (this.handlerLock) {
            Thread thread = this.renderThreadHandler == null ? null : this.renderThreadHandler.getLooper().getThread();
            if (thread != null) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace.length > 0) {
                    logW("EglRenderer stack trace:");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        logW(stackTraceElement.toString());
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003e, code lost:
        org.webrtc.ThreadUtils.awaitUninterruptibly(r0);
        r0 = r5.frameLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0043, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0046, code lost:
        if (r5.pendingFrame == null) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0048, code lost:
        r5.pendingFrame.release();
        r5.pendingFrame = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004f, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0050, code lost:
        logD("Releasing done.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0055, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void release() {
        /*
            r5 = this;
            java.lang.String r0 = "Releasing."
            r5.logD(r0)
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            java.lang.Object r1 = r5.handlerLock
            monitor-enter(r1)
            android.os.Handler r2 = r5.renderThreadHandler     // Catch:{ all -> 0x0059 }
            if (r2 != 0) goto L_0x0019
            java.lang.String r0 = "Already released"
            r5.logD(r0)     // Catch:{ all -> 0x0059 }
            monitor-exit(r1)     // Catch:{ all -> 0x0059 }
            return
        L_0x0019:
            android.os.Handler r2 = r5.renderThreadHandler     // Catch:{ all -> 0x0059 }
            java.lang.Runnable r3 = r5.logStatisticsRunnable     // Catch:{ all -> 0x0059 }
            r2.removeCallbacks(r3)     // Catch:{ all -> 0x0059 }
            android.os.Handler r2 = r5.renderThreadHandler     // Catch:{ all -> 0x0059 }
            org.webrtc.EglRenderer$$Lambda$1 r3 = new org.webrtc.EglRenderer$$Lambda$1     // Catch:{ all -> 0x0059 }
            r3.<init>(r5, r0)     // Catch:{ all -> 0x0059 }
            r2.postAtFrontOfQueue(r3)     // Catch:{ all -> 0x0059 }
            android.os.Handler r2 = r5.renderThreadHandler     // Catch:{ all -> 0x0059 }
            android.os.Looper r2 = r2.getLooper()     // Catch:{ all -> 0x0059 }
            android.os.Handler r3 = r5.renderThreadHandler     // Catch:{ all -> 0x0059 }
            org.webrtc.EglRenderer$$Lambda$2 r4 = new org.webrtc.EglRenderer$$Lambda$2     // Catch:{ all -> 0x0059 }
            r4.<init>(r5, r2)     // Catch:{ all -> 0x0059 }
            r3.post(r4)     // Catch:{ all -> 0x0059 }
            r2 = 0
            r5.renderThreadHandler = r2     // Catch:{ all -> 0x0059 }
            monitor-exit(r1)     // Catch:{ all -> 0x0059 }
            org.webrtc.ThreadUtils.awaitUninterruptibly(r0)
            java.lang.Object r0 = r5.frameLock
            monitor-enter(r0)
            org.webrtc.VideoFrame r1 = r5.pendingFrame     // Catch:{ all -> 0x0056 }
            if (r1 == 0) goto L_0x004f
            org.webrtc.VideoFrame r1 = r5.pendingFrame     // Catch:{ all -> 0x0056 }
            r1.release()     // Catch:{ all -> 0x0056 }
            r5.pendingFrame = r2     // Catch:{ all -> 0x0056 }
        L_0x004f:
            monitor-exit(r0)     // Catch:{ all -> 0x0056 }
            java.lang.String r0 = "Releasing done."
            r5.logD(r0)
            return
        L_0x0056:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0056 }
            throw r5
        L_0x0059:
            r5 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0059 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.EglRenderer.release():void");
    }

    public void releaseEglSurface(Runnable runnable) {
        this.eglSurfaceCreationRunnable.setSurface((Object) null);
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                this.renderThreadHandler.removeCallbacks(this.eglSurfaceCreationRunnable);
                this.renderThreadHandler.postAtFrontOfQueue(new EglRenderer$$Lambda$6(this, runnable));
                return;
            }
            runnable.run();
        }
    }

    public void removeFrameListener(FrameListener frameListener) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler != null) {
                if (Thread.currentThread() == this.renderThreadHandler.getLooper().getThread()) {
                    throw new RuntimeException("removeFrameListener must not be called on the render thread.");
                }
                postToRenderThread(new EglRenderer$$Lambda$4(this, countDownLatch, frameListener));
                ThreadUtils.awaitUninterruptibly(countDownLatch);
            }
        }
    }

    public void setErrorCallback(ErrorCallback errorCallback2) {
        this.errorCallback = errorCallback2;
    }

    public void setFpsReduction(float f) {
        logD("setFpsReduction: " + f);
        synchronized (this.fpsReductionLock) {
            long j = this.minRenderPeriodNs;
            if (f <= 0.0f) {
                this.minRenderPeriodNs = Long.MAX_VALUE;
            } else {
                this.minRenderPeriodNs = (long) (((float) TimeUnit.SECONDS.toNanos(1)) / f);
            }
            if (this.minRenderPeriodNs != j) {
                this.nextFrameTimeNs = System.nanoTime();
            }
        }
    }

    public void setLayoutAspectRatio(float f) {
        logD("setLayoutAspectRatio: " + f);
        synchronized (this.layoutLock) {
            this.layoutAspectRatio = f;
        }
    }

    public void setMirror(boolean z) {
        logD("setMirrorHorizontally: " + z);
        synchronized (this.layoutLock) {
            this.mirrorHorizontally = z;
        }
    }

    public void setMirrorVertically(boolean z) {
        logD("setMirrorVertically: " + z);
        synchronized (this.layoutLock) {
            this.mirrorVertically = z;
        }
    }
}
