package io.socket.engineio.client.transports;

import io.socket.engineio.client.Transport;
import io.socket.engineio.parser.Packet;
import io.socket.engineio.parser.Parser;
import io.socket.parseqs.ParseQS;
import io.socket.thread.EventThread;
import io.socket.yeast.Yeast;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocketListener;
import okio.ByteString;

public class WebSocket extends Transport {
    public static final String NAME = "websocket";
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(PollingXHR.class.getName());
    /* access modifiers changed from: private */
    public okhttp3.WebSocket ws;

    public WebSocket(Transport.Options options) {
        super(options);
        this.name = NAME;
    }

    /* access modifiers changed from: protected */
    public void doClose() {
        if (this.ws != null) {
            this.ws.close(1000, "");
            this.ws = null;
        }
    }

    /* access modifiers changed from: protected */
    public void doOpen() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        if (this.extraHeaders != null) {
            treeMap.putAll(this.extraHeaders);
        }
        emit("requestHeaders", treeMap);
        Request.Builder url = new Request.Builder().url(uri());
        for (Map.Entry entry : treeMap.entrySet()) {
            for (String addHeader : (List) entry.getValue()) {
                url.addHeader((String) entry.getKey(), addHeader);
            }
        }
        this.ws = this.webSocketFactory.newWebSocket(url.build(), new WebSocketListener() {
            public void onClosed(okhttp3.WebSocket webSocket, int i, String str) {
                EventThread.exec(new Runnable() {
                    public void run() {
                        this.onClose();
                    }
                });
            }

            public void onFailure(okhttp3.WebSocket webSocket, final Throwable th, Response response) {
                if (th instanceof Exception) {
                    EventThread.exec(new Runnable() {
                        public void run() {
                            Transport unused = this.onError("websocket error", (Exception) th);
                        }
                    });
                }
            }

            public void onMessage(okhttp3.WebSocket webSocket, final String str) {
                if (str != null) {
                    EventThread.exec(new Runnable() {
                        public void run() {
                            this.onData(str);
                        }
                    });
                }
            }

            public void onMessage(okhttp3.WebSocket webSocket, final ByteString byteString) {
                if (byteString != null) {
                    EventThread.exec(new Runnable() {
                        public void run() {
                            this.onData(byteString.toByteArray());
                        }
                    });
                }
            }

            public void onOpen(okhttp3.WebSocket webSocket, Response response) {
                final Map<String, List<String>> multimap = response.headers().toMultimap();
                EventThread.exec(new Runnable() {
                    public void run() {
                        this.emit("responseHeaders", multimap);
                        this.onOpen();
                    }
                });
            }
        });
    }

    /* access modifiers changed from: protected */
    public String uri() {
        String str;
        Map map = this.query;
        if (map == null) {
            map = new HashMap();
        }
        String str2 = this.secure ? "wss" : "ws";
        String str3 = "";
        if (this.port > 0 && (("wss".equals(str2) && this.port != 443) || ("ws".equals(str2) && this.port != 80))) {
            str3 = ":" + this.port;
        }
        if (this.timestampRequests) {
            map.put(this.timestampParam, Yeast.yeast());
        }
        String encode = ParseQS.encode(map);
        if (encode.length() > 0) {
            encode = "?" + encode;
        }
        boolean contains = this.hostname.contains(":");
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("://");
        if (contains) {
            str = "[" + this.hostname + "]";
        } else {
            str = this.hostname;
        }
        sb.append(str);
        sb.append(str3);
        sb.append(this.path);
        sb.append(encode);
        return sb.toString();
    }

    /* access modifiers changed from: protected */
    public void write(Packet[] packetArr) {
        int i = 0;
        this.writable = false;
        final AnonymousClass2 r1 = new Runnable() {
            public void run() {
                EventThread.nextTick(new Runnable() {
                    public void run() {
                        this.writable = true;
                        this.emit("drain", new Object[0]);
                    }
                });
            }
        };
        final int[] iArr = {packetArr.length};
        int length = packetArr.length;
        while (i < length) {
            Packet packet = packetArr[i];
            if (this.readyState == Transport.ReadyState.OPENING || this.readyState == Transport.ReadyState.OPEN) {
                Parser.encodePacket(packet, new Parser.EncodeCallback() {
                    public void call(Object obj) {
                        try {
                            if (obj instanceof String) {
                                this.ws.send((String) obj);
                            } else if (obj instanceof byte[]) {
                                this.ws.send(ByteString.of((byte[]) obj));
                            }
                        } catch (IllegalStateException unused) {
                            WebSocket.logger.fine("websocket closed before we could write");
                        }
                        int[] iArr = iArr;
                        int i = iArr[0] - 1;
                        iArr[0] = i;
                        if (i == 0) {
                            r1.run();
                        }
                    }
                });
                i++;
            } else {
                return;
            }
        }
    }
}
