package br.com.rory.electro.webrtc;

import android.content.Context;
import br.com.rory.electro.c.a.a.d;
import br.com.rory.electro.c.a.a.f;
import br.com.rory.electro.c.a.a.g;
import br.com.rory.electro.i.b;
import com.rory.electro.p000native.NativeLoader;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.webrtc.DataChannel;
import org.webrtc.EglBase;
import org.webrtc.IceCandidate;
import org.webrtc.MediaConstraints;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SessionDescription;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

public class c implements d, g {
    private PeerConnectionFactory a;
    /* access modifiers changed from: private */
    public PeerConnection b;
    private MediaConstraints c;
    /* access modifiers changed from: private */
    public DataChannel d;
    private EglBase e;
    private SurfaceTextureHelper f;
    private VideoSource g;
    private VideoTrack h;
    private ExecutorService i;
    private br.com.rory.electro.c.a.a.c j;
    private f k;
    private Context l;
    /* access modifiers changed from: private */
    public br.com.rory.electro.k.a.d m;
    /* access modifiers changed from: private */
    public String n;
    /* access modifiers changed from: private */
    public boolean o = false;
    private int p = 1;
    private boolean q = false;

    static {
        NativeLoader.classesInit0(324);
    }

    public c(Context context, br.com.rory.electro.k.a.d dVar, String str) {
        this.l = context;
        this.m = dVar;
        this.n = str;
        this.j = new br.com.rory.electro.c.a.a.c(context, str);
        this.j.a((d) this);
        this.k = new f(context, str + "_video");
        this.k.a((g) this);
        a(b.a());
    }

    private native void a(EglBase eglBase);

    /* access modifiers changed from: private */
    public native void b(IceCandidate iceCandidate);

    /* access modifiers changed from: private */
    public native void b(SessionDescription sessionDescription);

    /* access modifiers changed from: private */
    public native void b(byte[] bArr, int i2, int i3, long j2);

    private static native String l();

    private native void m();

    private native void n();

    public native void a();

    public native void a(int i2);

    public native void a(String str);

    public native void a(JSONArray jSONArray);

    public native void a(IceCandidate iceCandidate);

    public native void a(SessionDescription sessionDescription);

    public native void a(byte[] bArr, int i2, int i3, long j2);

    public native void b();

    public native void b(String str);

    public native void c();

    public native boolean c(String str);

    public native void d();

    public native boolean e();

    public native void f();

    public native void g();

    public native void h();

    public native void i();

    public native void j();

    public native void k();
}
