package okhttp3.internal.connection;

import android.support.v7.widget.ActivityChooserView;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import okhttp3.internal.http.HttpCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http1.Http1Codec;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Codec;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

public final class RealConnection extends Http2Connection.Listener implements Connection {
    private static final int MAX_TUNNEL_ATTEMPTS = 21;
    private static final String NPE_THROW_WITH_NULL = "throw with null exception";
    public int allocationLimit = 1;
    public final List<Reference<StreamAllocation>> allocations = new ArrayList();
    private final ConnectionPool connectionPool;
    private Handshake handshake;
    private Http2Connection http2Connection;
    public long idleAtNanos = Long.MAX_VALUE;
    public boolean noNewStreams;
    private Protocol protocol;
    private Socket rawSocket;
    private final Route route;
    private BufferedSink sink;
    private Socket socket;
    private BufferedSource source;
    public int successCount;

    public RealConnection(ConnectionPool connectionPool2, Route route2) {
        this.connectionPool = connectionPool2;
        this.route = route2;
    }

    private void connectSocket(int i, int i2, Call call, EventListener eventListener) {
        Proxy proxy = this.route.proxy();
        this.rawSocket = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? this.route.address().socketFactory().createSocket() : new Socket(proxy);
        eventListener.connectStart(call, this.route.socketAddress(), proxy);
        this.rawSocket.setSoTimeout(i2);
        try {
            Platform.get().connectSocket(this.rawSocket, this.route.socketAddress(), i);
            try {
                this.source = Okio.buffer(Okio.source(this.rawSocket));
                this.sink = Okio.buffer(Okio.sink(this.rawSocket));
            } catch (NullPointerException e) {
                if (NPE_THROW_WITH_NULL.equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.route.socketAddress());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x013b A[Catch:{ all -> 0x0131 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0141 A[Catch:{ all -> 0x0131 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0144  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void connectTls(okhttp3.internal.connection.ConnectionSpecSelector r8) {
        /*
            r7 = this;
            okhttp3.Route r0 = r7.route
            okhttp3.Address r0 = r0.address()
            javax.net.ssl.SSLSocketFactory r1 = r0.sslSocketFactory()
            r2 = 0
            java.net.Socket r3 = r7.rawSocket     // Catch:{ AssertionError -> 0x0134 }
            okhttp3.HttpUrl r4 = r0.url()     // Catch:{ AssertionError -> 0x0134 }
            java.lang.String r4 = r4.host()     // Catch:{ AssertionError -> 0x0134 }
            okhttp3.HttpUrl r5 = r0.url()     // Catch:{ AssertionError -> 0x0134 }
            int r5 = r5.port()     // Catch:{ AssertionError -> 0x0134 }
            r6 = 1
            java.net.Socket r1 = r1.createSocket(r3, r4, r5, r6)     // Catch:{ AssertionError -> 0x0134 }
            javax.net.ssl.SSLSocket r1 = (javax.net.ssl.SSLSocket) r1     // Catch:{ AssertionError -> 0x0134 }
            okhttp3.ConnectionSpec r8 = r8.configureSecureSocket(r1)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            boolean r3 = r8.supportsTlsExtensions()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            if (r3 == 0) goto L_0x0041
            okhttp3.internal.platform.Platform r3 = okhttp3.internal.platform.Platform.get()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okhttp3.HttpUrl r4 = r0.url()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r4 = r4.host()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.util.List r5 = r0.protocols()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r3.configureTlsExtensions(r1, r4, r5)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
        L_0x0041:
            r1.startHandshake()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            javax.net.ssl.SSLSession r3 = r1.getSession()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okhttp3.Handshake r4 = okhttp3.Handshake.get(r3)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            javax.net.ssl.HostnameVerifier r5 = r0.hostnameVerifier()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okhttp3.HttpUrl r6 = r0.url()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r6 = r6.host()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            boolean r3 = r5.verify(r6, r3)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            if (r3 != 0) goto L_0x00da
            java.util.List r7 = r4.peerCertificates()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            boolean r8 = r7.isEmpty()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            if (r8 != 0) goto L_0x00b6
            r8 = 0
            java.lang.Object r7 = r7.get(r8)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.security.cert.X509Certificate r7 = (java.security.cert.X509Certificate) r7     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            javax.net.ssl.SSLPeerUnverifiedException r8 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r2.<init>()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r3 = "Hostname "
            r2.append(r3)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okhttp3.HttpUrl r0 = r0.url()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = r0.host()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r2.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = " not verified:\n    certificate: "
            r2.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = okhttp3.CertificatePinner.pin(r7)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r2.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = "\n    DN: "
            r2.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.security.Principal r0 = r7.getSubjectDN()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = r0.getName()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r2.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = "\n    subjectAltNames: "
            r2.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.util.List r7 = okhttp3.internal.tls.OkHostnameVerifier.allSubjectAltNames(r7)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r2.append(r7)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r7 = r2.toString()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r8.<init>(r7)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            throw r8     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
        L_0x00b6:
            javax.net.ssl.SSLPeerUnverifiedException r7 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r8.<init>()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r2 = "Hostname "
            r8.append(r2)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okhttp3.HttpUrl r0 = r0.url()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = r0.host()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r8.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = " not verified (no certificates)"
            r8.append(r0)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r8 = r8.toString()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r7.<init>(r8)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            throw r7     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
        L_0x00da:
            okhttp3.CertificatePinner r3 = r0.certificatePinner()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okhttp3.HttpUrl r0 = r0.url()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r0 = r0.host()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.util.List r5 = r4.peerCertificates()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r3.check((java.lang.String) r0, (java.util.List<java.security.cert.Certificate>) r5)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            boolean r8 = r8.supportsTlsExtensions()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            if (r8 == 0) goto L_0x00fb
            okhttp3.internal.platform.Platform r8 = okhttp3.internal.platform.Platform.get()     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.lang.String r2 = r8.getSelectedProtocol(r1)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
        L_0x00fb:
            r7.socket = r1     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.net.Socket r8 = r7.socket     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okio.Source r8 = okio.Okio.source((java.net.Socket) r8)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okio.BufferedSource r8 = okio.Okio.buffer((okio.Source) r8)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r7.source = r8     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            java.net.Socket r8 = r7.socket     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okio.Sink r8 = okio.Okio.sink((java.net.Socket) r8)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            okio.BufferedSink r8 = okio.Okio.buffer((okio.Sink) r8)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r7.sink = r8     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            r7.handshake = r4     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            if (r2 == 0) goto L_0x011e
            okhttp3.Protocol r8 = okhttp3.Protocol.get(r2)     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            goto L_0x0120
        L_0x011e:
            okhttp3.Protocol r8 = okhttp3.Protocol.HTTP_1_1     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
        L_0x0120:
            r7.protocol = r8     // Catch:{ AssertionError -> 0x012e, all -> 0x012c }
            if (r1 == 0) goto L_0x012b
            okhttp3.internal.platform.Platform r7 = okhttp3.internal.platform.Platform.get()
            r7.afterHandshake(r1)
        L_0x012b:
            return
        L_0x012c:
            r7 = move-exception
            goto L_0x0142
        L_0x012e:
            r7 = move-exception
            r2 = r1
            goto L_0x0135
        L_0x0131:
            r7 = move-exception
            r1 = r2
            goto L_0x0142
        L_0x0134:
            r7 = move-exception
        L_0x0135:
            boolean r8 = okhttp3.internal.Util.isAndroidGetsocknameError(r7)     // Catch:{ all -> 0x0131 }
            if (r8 == 0) goto L_0x0141
            java.io.IOException r8 = new java.io.IOException     // Catch:{ all -> 0x0131 }
            r8.<init>(r7)     // Catch:{ all -> 0x0131 }
            throw r8     // Catch:{ all -> 0x0131 }
        L_0x0141:
            throw r7     // Catch:{ all -> 0x0131 }
        L_0x0142:
            if (r1 == 0) goto L_0x014b
            okhttp3.internal.platform.Platform r8 = okhttp3.internal.platform.Platform.get()
            r8.afterHandshake(r1)
        L_0x014b:
            okhttp3.internal.Util.closeQuietly((java.net.Socket) r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.connectTls(okhttp3.internal.connection.ConnectionSpecSelector):void");
    }

    private void connectTunnel(int i, int i2, int i3, Call call, EventListener eventListener) {
        Request createTunnelRequest = createTunnelRequest();
        HttpUrl url = createTunnelRequest.url();
        int i4 = 0;
        while (i4 < 21) {
            connectSocket(i, i2, call, eventListener);
            createTunnelRequest = createTunnel(i2, i3, createTunnelRequest, url);
            if (createTunnelRequest != null) {
                Util.closeQuietly(this.rawSocket);
                this.rawSocket = null;
                this.sink = null;
                this.source = null;
                eventListener.connectEnd(call, this.route.socketAddress(), this.route.proxy(), (Protocol) null);
                i4++;
            } else {
                return;
            }
        }
    }

    private Request createTunnel(int i, int i2, Request request, HttpUrl httpUrl) {
        String str = "CONNECT " + Util.hostHeader(httpUrl, true) + " HTTP/1.1";
        while (true) {
            Http1Codec http1Codec = new Http1Codec((OkHttpClient) null, (StreamAllocation) null, this.source, this.sink);
            this.source.timeout().timeout((long) i, TimeUnit.MILLISECONDS);
            this.sink.timeout().timeout((long) i2, TimeUnit.MILLISECONDS);
            http1Codec.writeRequest(request.headers(), str);
            http1Codec.finishRequest();
            Response build = http1Codec.readResponseHeaders(false).request(request).build();
            long contentLength = HttpHeaders.contentLength(build);
            if (contentLength == -1) {
                contentLength = 0;
            }
            Source newFixedLengthSource = http1Codec.newFixedLengthSource(contentLength);
            Util.skipAll(newFixedLengthSource, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, TimeUnit.MILLISECONDS);
            newFixedLengthSource.close();
            int code = build.code();
            if (code != 200) {
                if (code != 407) {
                    throw new IOException("Unexpected response code for CONNECT: " + build.code());
                }
                Request authenticate = this.route.address().proxyAuthenticator().authenticate(this.route, build);
                if (authenticate == null) {
                    throw new IOException("Failed to authenticate with proxy");
                } else if ("close".equalsIgnoreCase(build.header("Connection"))) {
                    return authenticate;
                } else {
                    request = authenticate;
                }
            } else if (this.source.buffer().exhausted() && this.sink.buffer().exhausted()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    private Request createTunnelRequest() {
        Request build = new Request.Builder().url(this.route.address().url()).method("CONNECT", (RequestBody) null).header("Host", Util.hostHeader(this.route.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", Version.userAgent()).build();
        Request authenticate = this.route.address().proxyAuthenticator().authenticate(this.route, new Response.Builder().request(build).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.EMPTY_RESPONSE).sentRequestAtMillis(-1).receivedResponseAtMillis(-1).header("Proxy-Authenticate", "OkHttp-Preemptive").build());
        return authenticate != null ? authenticate : build;
    }

    private void establishProtocol(ConnectionSpecSelector connectionSpecSelector, int i, Call call, EventListener eventListener) {
        if (this.route.address().sslSocketFactory() != null) {
            eventListener.secureConnectStart(call);
            connectTls(connectionSpecSelector);
            eventListener.secureConnectEnd(call, this.handshake);
            if (this.protocol == Protocol.HTTP_2) {
                startHttp2(i);
            }
        } else if (this.route.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.socket = this.rawSocket;
            this.protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            startHttp2(i);
        } else {
            this.socket = this.rawSocket;
            this.protocol = Protocol.HTTP_1_1;
        }
    }

    private void startHttp2(int i) {
        this.socket.setSoTimeout(0);
        this.http2Connection = new Http2Connection.Builder(true).socket(this.socket, this.route.address().url().host(), this.source, this.sink).listener(this).pingIntervalMillis(i).build();
        this.http2Connection.start();
    }

    public static RealConnection testConnection(ConnectionPool connectionPool2, Route route2, Socket socket2, long j) {
        RealConnection realConnection = new RealConnection(connectionPool2, route2);
        realConnection.socket = socket2;
        realConnection.idleAtNanos = j;
        return realConnection;
    }

    public void cancel() {
        Util.closeQuietly(this.rawSocket);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00a4 A[Catch:{ IOException -> 0x010a }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0149  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void connect(int r18, int r19, int r20, int r21, boolean r22, okhttp3.Call r23, okhttp3.EventListener r24) {
        /*
            r17 = this;
            r7 = r17
            r8 = r23
            r9 = r24
            okhttp3.Protocol r1 = r7.protocol
            if (r1 == 0) goto L_0x0012
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "already connected"
            r1.<init>(r2)
            throw r1
        L_0x0012:
            okhttp3.Route r1 = r7.route
            okhttp3.Address r1 = r1.address()
            java.util.List r1 = r1.connectionSpecs()
            okhttp3.internal.connection.ConnectionSpecSelector r10 = new okhttp3.internal.connection.ConnectionSpecSelector
            r10.<init>(r1)
            okhttp3.Route r2 = r7.route
            okhttp3.Address r2 = r2.address()
            javax.net.ssl.SSLSocketFactory r2 = r2.sslSocketFactory()
            if (r2 != 0) goto L_0x007b
            okhttp3.ConnectionSpec r2 = okhttp3.ConnectionSpec.CLEARTEXT
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L_0x0042
            okhttp3.internal.connection.RouteException r1 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.String r3 = "CLEARTEXT communication not enabled for client"
            r2.<init>(r3)
            r1.<init>(r2)
            throw r1
        L_0x0042:
            okhttp3.Route r1 = r7.route
            okhttp3.Address r1 = r1.address()
            okhttp3.HttpUrl r1 = r1.url()
            java.lang.String r1 = r1.host()
            okhttp3.internal.platform.Platform r2 = okhttp3.internal.platform.Platform.get()
            boolean r2 = r2.isCleartextTrafficPermitted(r1)
            if (r2 != 0) goto L_0x009a
            okhttp3.internal.connection.RouteException r2 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r3 = new java.net.UnknownServiceException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "CLEARTEXT communication to "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = " not permitted by network security policy"
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.<init>(r1)
            r2.<init>(r3)
            throw r2
        L_0x007b:
            okhttp3.Route r1 = r7.route
            okhttp3.Address r1 = r1.address()
            java.util.List r1 = r1.protocols()
            okhttp3.Protocol r2 = okhttp3.Protocol.H2_PRIOR_KNOWLEDGE
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L_0x009a
            okhttp3.internal.connection.RouteException r1 = new okhttp3.internal.connection.RouteException
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.String r3 = "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"
            r2.<init>(r3)
            r1.<init>(r2)
            throw r1
        L_0x009a:
            r11 = 0
            r12 = r11
        L_0x009c:
            okhttp3.Route r1 = r7.route     // Catch:{ IOException -> 0x010a }
            boolean r1 = r1.requiresTunnel()     // Catch:{ IOException -> 0x010a }
            if (r1 == 0) goto L_0x00ba
            r1 = r7
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r8
            r6 = r9
            r1.connectTunnel(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x010a }
            java.net.Socket r1 = r7.rawSocket     // Catch:{ IOException -> 0x010a }
            if (r1 != 0) goto L_0x00b5
            goto L_0x00d7
        L_0x00b5:
            r13 = r18
            r14 = r19
            goto L_0x00c1
        L_0x00ba:
            r13 = r18
            r14 = r19
            r7.connectSocket(r13, r14, r8, r9)     // Catch:{ IOException -> 0x0108 }
        L_0x00c1:
            r15 = r21
            r7.establishProtocol(r10, r15, r8, r9)     // Catch:{ IOException -> 0x0106 }
            okhttp3.Route r1 = r7.route     // Catch:{ IOException -> 0x0106 }
            java.net.InetSocketAddress r1 = r1.socketAddress()     // Catch:{ IOException -> 0x0106 }
            okhttp3.Route r2 = r7.route     // Catch:{ IOException -> 0x0106 }
            java.net.Proxy r2 = r2.proxy()     // Catch:{ IOException -> 0x0106 }
            okhttp3.Protocol r3 = r7.protocol     // Catch:{ IOException -> 0x0106 }
            r9.connectEnd(r8, r1, r2, r3)     // Catch:{ IOException -> 0x0106 }
        L_0x00d7:
            okhttp3.Route r1 = r7.route
            boolean r1 = r1.requiresTunnel()
            if (r1 == 0) goto L_0x00f0
            java.net.Socket r1 = r7.rawSocket
            if (r1 != 0) goto L_0x00f0
            java.net.ProtocolException r1 = new java.net.ProtocolException
            java.lang.String r2 = "Too many tunnel connections attempted: 21"
            r1.<init>(r2)
            okhttp3.internal.connection.RouteException r2 = new okhttp3.internal.connection.RouteException
            r2.<init>(r1)
            throw r2
        L_0x00f0:
            okhttp3.internal.http2.Http2Connection r1 = r7.http2Connection
            if (r1 == 0) goto L_0x0105
            okhttp3.ConnectionPool r1 = r7.connectionPool
            monitor-enter(r1)
            okhttp3.internal.http2.Http2Connection r2 = r7.http2Connection     // Catch:{ all -> 0x0101 }
            int r2 = r2.maxConcurrentStreams()     // Catch:{ all -> 0x0101 }
            r7.allocationLimit = r2     // Catch:{ all -> 0x0101 }
            monitor-exit(r1)     // Catch:{ all -> 0x0101 }
            return
        L_0x0101:
            r0 = move-exception
            r2 = r0
            monitor-exit(r1)     // Catch:{ all -> 0x0101 }
            throw r2
        L_0x0105:
            return
        L_0x0106:
            r0 = move-exception
            goto L_0x0111
        L_0x0108:
            r0 = move-exception
            goto L_0x010f
        L_0x010a:
            r0 = move-exception
            r13 = r18
            r14 = r19
        L_0x010f:
            r15 = r21
        L_0x0111:
            r6 = r0
            java.net.Socket r1 = r7.socket
            okhttp3.internal.Util.closeQuietly((java.net.Socket) r1)
            java.net.Socket r1 = r7.rawSocket
            okhttp3.internal.Util.closeQuietly((java.net.Socket) r1)
            r7.socket = r11
            r7.rawSocket = r11
            r7.source = r11
            r7.sink = r11
            r7.handshake = r11
            r7.protocol = r11
            r7.http2Connection = r11
            okhttp3.Route r1 = r7.route
            java.net.InetSocketAddress r3 = r1.socketAddress()
            okhttp3.Route r1 = r7.route
            java.net.Proxy r4 = r1.proxy()
            r5 = 0
            r1 = r9
            r2 = r8
            r16 = r6
            r1.connectFailed(r2, r3, r4, r5, r6)
            if (r12 != 0) goto L_0x0149
            okhttp3.internal.connection.RouteException r1 = new okhttp3.internal.connection.RouteException
            r2 = r16
            r1.<init>(r2)
            r12 = r1
            goto L_0x014e
        L_0x0149:
            r2 = r16
            r12.addConnectException(r2)
        L_0x014e:
            if (r22 == 0) goto L_0x0156
            boolean r2 = r10.connectionFailed(r2)
            if (r2 != 0) goto L_0x009c
        L_0x0156:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.connect(int, int, int, int, boolean, okhttp3.Call, okhttp3.EventListener):void");
    }

    public Handshake handshake() {
        return this.handshake;
    }

    public boolean isEligible(Address address, @Nullable Route route2) {
        if (this.allocations.size() >= this.allocationLimit || this.noNewStreams || !Internal.instance.equalsNonHost(this.route.address(), address)) {
            return false;
        }
        if (address.url().host().equals(route().address().url().host())) {
            return true;
        }
        if (this.http2Connection == null || route2 == null || route2.proxy().type() != Proxy.Type.DIRECT || this.route.proxy().type() != Proxy.Type.DIRECT || !this.route.socketAddress().equals(route2.socketAddress()) || route2.address().hostnameVerifier() != OkHostnameVerifier.INSTANCE || !supportsUrl(address.url())) {
            return false;
        }
        try {
            address.certificatePinner().check(address.url().host(), handshake().peerCertificates());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean isHealthy(boolean z) {
        int soTimeout;
        if (this.socket.isClosed() || this.socket.isInputShutdown() || this.socket.isOutputShutdown()) {
            return false;
        }
        if (this.http2Connection != null) {
            return this.http2Connection.isHealthy(System.nanoTime());
        }
        if (z) {
            try {
                soTimeout = this.socket.getSoTimeout();
                this.socket.setSoTimeout(1);
                if (this.source.exhausted()) {
                    this.socket.setSoTimeout(soTimeout);
                    return false;
                }
                this.socket.setSoTimeout(soTimeout);
                return true;
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            } catch (Throwable th) {
                this.socket.setSoTimeout(soTimeout);
                throw th;
            }
        }
        return true;
    }

    public boolean isMultiplexed() {
        return this.http2Connection != null;
    }

    public HttpCodec newCodec(OkHttpClient okHttpClient, Interceptor.Chain chain, StreamAllocation streamAllocation) {
        if (this.http2Connection != null) {
            return new Http2Codec(okHttpClient, chain, streamAllocation, this.http2Connection);
        }
        this.socket.setSoTimeout(chain.readTimeoutMillis());
        this.source.timeout().timeout((long) chain.readTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.sink.timeout().timeout((long) chain.writeTimeoutMillis(), TimeUnit.MILLISECONDS);
        return new Http1Codec(okHttpClient, streamAllocation, this.source, this.sink);
    }

    public RealWebSocket.Streams newWebSocketStreams(StreamAllocation streamAllocation) {
        final StreamAllocation streamAllocation2 = streamAllocation;
        return new RealWebSocket.Streams(true, this.source, this.sink) {
            public void close() {
                streamAllocation2.streamFinished(true, streamAllocation2.codec(), -1, (IOException) null);
            }
        };
    }

    public void onSettings(Http2Connection http2Connection2) {
        synchronized (this.connectionPool) {
            this.allocationLimit = http2Connection2.maxConcurrentStreams();
        }
    }

    public void onStream(Http2Stream http2Stream) {
        http2Stream.close(ErrorCode.REFUSED_STREAM);
    }

    public Protocol protocol() {
        return this.protocol;
    }

    public Route route() {
        return this.route;
    }

    public Socket socket() {
        return this.socket;
    }

    public boolean supportsUrl(HttpUrl httpUrl) {
        if (httpUrl.port() != this.route.address().url().port()) {
            return false;
        }
        if (!httpUrl.host().equals(this.route.address().url().host())) {
            return this.handshake != null && OkHostnameVerifier.INSTANCE.verify(httpUrl.host(), (X509Certificate) this.handshake.peerCertificates().get(0));
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.route.address().url().host());
        sb.append(":");
        sb.append(this.route.address().url().port());
        sb.append(", proxy=");
        sb.append(this.route.proxy());
        sb.append(" hostAddress=");
        sb.append(this.route.socketAddress());
        sb.append(" cipherSuite=");
        sb.append(this.handshake != null ? this.handshake.cipherSuite() : "none");
        sb.append(" protocol=");
        sb.append(this.protocol);
        sb.append('}');
        return sb.toString();
    }
}
