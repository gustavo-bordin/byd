package org.webrtc;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLException;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.Nullable;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.webrtc.EglBase;
import org.webrtc.EglBase10;

class EglBase10Impl implements EglBase10 {
    private static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
    private static final String TAG = "EglBase10Impl";
    private final EGL10 egl = ((EGL10) EGLContext.getEGL());
    @Nullable
    private EGLConfig eglConfig;
    private EGLContext eglContext;
    private EGLDisplay eglDisplay = getEglDisplay();
    private EGLSurface eglSurface = EGL10.EGL_NO_SURFACE;

    private static class Context implements EglBase10.Context {
        private final EGL10 egl;
        private final EGLContext eglContext;
        private final EGLConfig eglContextConfig;

        public Context(EGL10 egl10, EGLContext eGLContext, EGLConfig eGLConfig) {
            this.egl = egl10;
            this.eglContext = eGLContext;
            this.eglContextConfig = eGLConfig;
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x0083  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long getNativeEglContext() {
            /*
                r10 = this;
                javax.microedition.khronos.egl.EGL10 r0 = r10.egl
                javax.microedition.khronos.egl.EGLContext r0 = r0.eglGetCurrentContext()
                javax.microedition.khronos.egl.EGL10 r1 = r10.egl
                javax.microedition.khronos.egl.EGLDisplay r1 = r1.eglGetCurrentDisplay()
                javax.microedition.khronos.egl.EGL10 r2 = r10.egl
                r3 = 12377(0x3059, float:1.7344E-41)
                javax.microedition.khronos.egl.EGLSurface r2 = r2.eglGetCurrentSurface(r3)
                javax.microedition.khronos.egl.EGL10 r3 = r10.egl
                r4 = 12378(0x305a, float:1.7345E-41)
                javax.microedition.khronos.egl.EGLSurface r3 = r3.eglGetCurrentSurface(r4)
                javax.microedition.khronos.egl.EGLDisplay r4 = javax.microedition.khronos.egl.EGL10.EGL_NO_DISPLAY
                if (r1 != r4) goto L_0x0028
                javax.microedition.khronos.egl.EGL10 r1 = r10.egl
                java.lang.Object r4 = javax.microedition.khronos.egl.EGL10.EGL_DEFAULT_DISPLAY
                javax.microedition.khronos.egl.EGLDisplay r1 = r1.eglGetDisplay(r4)
            L_0x0028:
                r4 = 0
                javax.microedition.khronos.egl.EGLContext r5 = r10.eglContext     // Catch:{ all -> 0x007d }
                if (r0 == r5) goto L_0x006c
                r5 = 5
                int[] r5 = new int[r5]     // Catch:{ all -> 0x007d }
                r5 = {12375, 1, 12374, 1, 12344} // fill-array     // Catch:{ all -> 0x007d }
                javax.microedition.khronos.egl.EGL10 r6 = r10.egl     // Catch:{ all -> 0x007d }
                javax.microedition.khronos.egl.EGLConfig r7 = r10.eglContextConfig     // Catch:{ all -> 0x007d }
                javax.microedition.khronos.egl.EGLSurface r5 = r6.eglCreatePbufferSurface(r1, r7, r5)     // Catch:{ all -> 0x007d }
                javax.microedition.khronos.egl.EGL10 r4 = r10.egl     // Catch:{ all -> 0x006a }
                javax.microedition.khronos.egl.EGLContext r6 = r10.eglContext     // Catch:{ all -> 0x006a }
                boolean r4 = r4.eglMakeCurrent(r1, r5, r5, r6)     // Catch:{ all -> 0x006a }
                if (r4 != 0) goto L_0x0068
                android.opengl.GLException r4 = new android.opengl.GLException     // Catch:{ all -> 0x006a }
                javax.microedition.khronos.egl.EGL10 r6 = r10.egl     // Catch:{ all -> 0x006a }
                int r6 = r6.eglGetError()     // Catch:{ all -> 0x006a }
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x006a }
                r7.<init>()     // Catch:{ all -> 0x006a }
                java.lang.String r8 = "Failed to make temporary EGL surface active: "
                r7.append(r8)     // Catch:{ all -> 0x006a }
                javax.microedition.khronos.egl.EGL10 r8 = r10.egl     // Catch:{ all -> 0x006a }
                int r8 = r8.eglGetError()     // Catch:{ all -> 0x006a }
                r7.append(r8)     // Catch:{ all -> 0x006a }
                java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x006a }
                r4.<init>(r6, r7)     // Catch:{ all -> 0x006a }
                throw r4     // Catch:{ all -> 0x006a }
            L_0x0068:
                r4 = r5
                goto L_0x006c
            L_0x006a:
                r4 = move-exception
                goto L_0x0081
            L_0x006c:
                long r5 = org.webrtc.EglBase10Impl.nativeGetCurrentNativeEGLContext()     // Catch:{ all -> 0x007d }
                if (r4 == 0) goto L_0x007c
                javax.microedition.khronos.egl.EGL10 r7 = r10.egl
                r7.eglMakeCurrent(r1, r2, r3, r0)
                javax.microedition.khronos.egl.EGL10 r10 = r10.egl
                r10.eglDestroySurface(r1, r4)
            L_0x007c:
                return r5
            L_0x007d:
                r5 = move-exception
                r9 = r5
                r5 = r4
                r4 = r9
            L_0x0081:
                if (r5 == 0) goto L_0x008d
                javax.microedition.khronos.egl.EGL10 r6 = r10.egl
                r6.eglMakeCurrent(r1, r2, r3, r0)
                javax.microedition.khronos.egl.EGL10 r10 = r10.egl
                r10.eglDestroySurface(r1, r5)
            L_0x008d:
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: org.webrtc.EglBase10Impl.Context.getNativeEglContext():long");
        }

        public EGLContext getRawContext() {
            return this.eglContext;
        }
    }

    public EglBase10Impl(EGLContext eGLContext, int[] iArr) {
        this.eglConfig = getEglConfig(this.egl, this.eglDisplay, iArr);
        int openGlesVersionFromConfig = EglBase.getOpenGlesVersionFromConfig(iArr);
        Logging.d(TAG, "Using OpenGL ES version " + openGlesVersionFromConfig);
        this.eglContext = createEglContext(eGLContext, this.eglDisplay, this.eglConfig, openGlesVersionFromConfig);
    }

    private void checkIsNotReleased() {
        if (this.eglDisplay == EGL10.EGL_NO_DISPLAY || this.eglContext == EGL10.EGL_NO_CONTEXT || this.eglConfig == null) {
            throw new RuntimeException("This object has been released");
        }
    }

    private EGLContext createEglContext(@Nullable EGLContext eGLContext, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        EGLContext eglCreateContext;
        if (eGLContext == null || eGLContext != EGL10.EGL_NO_CONTEXT) {
            int[] iArr = {EGL_CONTEXT_CLIENT_VERSION, i, 12344};
            if (eGLContext == null) {
                eGLContext = EGL10.EGL_NO_CONTEXT;
            }
            synchronized (EglBase.lock) {
                eglCreateContext = this.egl.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
            }
            if (eglCreateContext != EGL10.EGL_NO_CONTEXT) {
                return eglCreateContext;
            }
            int eglGetError = this.egl.eglGetError();
            throw new GLException(eglGetError, "Failed to create EGL context: 0x" + Integer.toHexString(this.egl.eglGetError()));
        }
        throw new RuntimeException("Invalid sharedContext");
    }

    private void createSurfaceInternal(Object obj) {
        if ((obj instanceof SurfaceHolder) || (obj instanceof SurfaceTexture)) {
            checkIsNotReleased();
            if (this.eglSurface != EGL10.EGL_NO_SURFACE) {
                throw new RuntimeException("Already has an EGLSurface");
            }
            this.eglSurface = this.egl.eglCreateWindowSurface(this.eglDisplay, this.eglConfig, obj, new int[]{12344});
            if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
                int eglGetError = this.egl.eglGetError();
                throw new GLException(eglGetError, "Failed to create window surface: 0x" + Integer.toHexString(this.egl.eglGetError()));
            }
            return;
        }
        throw new IllegalStateException("Input must be either a SurfaceHolder or SurfaceTexture");
    }

    private static EGLConfig getEglConfig(EGL10 egl10, EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        if (!egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, eGLConfigArr.length, iArr2)) {
            int eglGetError = egl10.eglGetError();
            throw new GLException(eglGetError, "eglChooseConfig failed: 0x" + Integer.toHexString(egl10.eglGetError()));
        } else if (iArr2[0] <= 0) {
            throw new RuntimeException("Unable to find any matching EGL config");
        } else {
            EGLConfig eGLConfig = eGLConfigArr[0];
            if (eGLConfig != null) {
                return eGLConfig;
            }
            throw new RuntimeException("eglChooseConfig returned null");
        }
    }

    private EGLDisplay getEglDisplay() {
        EGLDisplay eglGetDisplay = this.egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            int eglGetError = this.egl.eglGetError();
            throw new GLException(eglGetError, "Unable to get EGL10 display: 0x" + Integer.toHexString(this.egl.eglGetError()));
        }
        if (this.egl.eglInitialize(eglGetDisplay, new int[2])) {
            return eglGetDisplay;
        }
        int eglGetError2 = this.egl.eglGetError();
        throw new GLException(eglGetError2, "Unable to initialize EGL10: 0x" + Integer.toHexString(this.egl.eglGetError()));
    }

    /* access modifiers changed from: private */
    public static native long nativeGetCurrentNativeEGLContext();

    public void createDummyPbufferSurface() {
        createPbufferSurface(1, 1);
    }

    public void createPbufferSurface(int i, int i2) {
        checkIsNotReleased();
        if (this.eglSurface != EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("Already has an EGLSurface");
        }
        this.eglSurface = this.egl.eglCreatePbufferSurface(this.eglDisplay, this.eglConfig, new int[]{12375, i, 12374, i2, 12344});
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
            int eglGetError = this.egl.eglGetError();
            throw new GLException(eglGetError, "Failed to create pixel buffer surface with size " + i + "x" + i2 + ": 0x" + Integer.toHexString(this.egl.eglGetError()));
        }
    }

    public void createSurface(SurfaceTexture surfaceTexture) {
        createSurfaceInternal(surfaceTexture);
    }

    public void createSurface(Surface surface) {
        createSurfaceInternal(new SurfaceHolder(surface) {
            private final Surface surface;

            {
                this.surface = r2;
            }

            public void addCallback(SurfaceHolder.Callback callback) {
            }

            public Surface getSurface() {
                return this.surface;
            }

            @Nullable
            public Rect getSurfaceFrame() {
                return null;
            }

            public boolean isCreating() {
                return false;
            }

            @Nullable
            public Canvas lockCanvas() {
                return null;
            }

            @Nullable
            public Canvas lockCanvas(Rect rect) {
                return null;
            }

            public void removeCallback(SurfaceHolder.Callback callback) {
            }

            public void setFixedSize(int i, int i2) {
            }

            public void setFormat(int i) {
            }

            public void setKeepScreenOn(boolean z) {
            }

            public void setSizeFromLayout() {
            }

            @Deprecated
            public void setType(int i) {
            }

            public void unlockCanvasAndPost(Canvas canvas) {
            }
        });
    }

    public void detachCurrent() {
        synchronized (EglBase.lock) {
            if (!this.egl.eglMakeCurrent(this.eglDisplay, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT)) {
                int eglGetError = this.egl.eglGetError();
                throw new GLException(eglGetError, "eglDetachCurrent failed: 0x" + Integer.toHexString(this.egl.eglGetError()));
            }
        }
    }

    public EglBase.Context getEglBaseContext() {
        return new Context(this.egl, this.eglContext, this.eglConfig);
    }

    public boolean hasSurface() {
        return this.eglSurface != EGL10.EGL_NO_SURFACE;
    }

    public void makeCurrent() {
        checkIsNotReleased();
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't make current");
        }
        synchronized (EglBase.lock) {
            if (!this.egl.eglMakeCurrent(this.eglDisplay, this.eglSurface, this.eglSurface, this.eglContext)) {
                int eglGetError = this.egl.eglGetError();
                throw new GLException(eglGetError, "eglMakeCurrent failed: 0x" + Integer.toHexString(this.egl.eglGetError()));
            }
        }
    }

    public void release() {
        checkIsNotReleased();
        releaseSurface();
        detachCurrent();
        this.egl.eglDestroyContext(this.eglDisplay, this.eglContext);
        this.egl.eglTerminate(this.eglDisplay);
        this.eglContext = EGL10.EGL_NO_CONTEXT;
        this.eglDisplay = EGL10.EGL_NO_DISPLAY;
        this.eglConfig = null;
    }

    public void releaseSurface() {
        if (this.eglSurface != EGL10.EGL_NO_SURFACE) {
            this.egl.eglDestroySurface(this.eglDisplay, this.eglSurface);
            this.eglSurface = EGL10.EGL_NO_SURFACE;
        }
    }

    public int surfaceHeight() {
        int[] iArr = new int[1];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12374, iArr);
        return iArr[0];
    }

    public int surfaceWidth() {
        int[] iArr = new int[1];
        this.egl.eglQuerySurface(this.eglDisplay, this.eglSurface, 12375, iArr);
        return iArr[0];
    }

    public void swapBuffers() {
        checkIsNotReleased();
        if (this.eglSurface == EGL10.EGL_NO_SURFACE) {
            throw new RuntimeException("No EGLSurface - can't swap buffers");
        }
        synchronized (EglBase.lock) {
            this.egl.eglSwapBuffers(this.eglDisplay, this.eglSurface);
        }
    }

    public void swapBuffers(long j) {
        swapBuffers();
    }
}
