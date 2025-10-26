package io.socket.engineio.client.transports;

import io.socket.emitter.Emitter;
import io.socket.engineio.client.Transport;
import io.socket.engineio.parser.Packet;
import io.socket.engineio.parser.Parser;
import io.socket.parseqs.ParseQS;
import io.socket.thread.EventThread;
import io.socket.yeast.Yeast;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class Polling extends Transport {
    public static final String EVENT_POLL = "poll";
    public static final String EVENT_POLL_COMPLETE = "pollComplete";
    public static final String NAME = "polling";
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(Polling.class.getName());
    /* access modifiers changed from: private */
    public boolean polling;

    public Polling(Transport.Options options) {
        super(options);
        this.name = NAME;
    }

    private void _onData(Object obj) {
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("polling got data %s", new Object[]{obj}));
        }
        Parser.decodePayload((String) obj, new Parser.DecodePayloadCallback() {
            public boolean call(Packet packet, int i, int i2) {
                if (this.readyState == Transport.ReadyState.OPENING && "open".equals(packet.type)) {
                    this.onOpen();
                }
                if ("close".equals(packet.type)) {
                    this.onClose();
                    return false;
                }
                this.onPacket(packet);
                return true;
            }
        });
        if (this.readyState != Transport.ReadyState.CLOSED) {
            this.polling = false;
            emit(EVENT_POLL_COMPLETE, new Object[0]);
            if (this.readyState == Transport.ReadyState.OPEN) {
                poll();
            } else if (logger.isLoggable(Level.FINE)) {
                logger.fine(String.format("ignoring poll - transport state '%s'", new Object[]{this.readyState}));
            }
        }
    }

    private void poll() {
        logger.fine(NAME);
        this.polling = true;
        doPoll();
        emit(EVENT_POLL, new Object[0]);
    }

    /* access modifiers changed from: protected */
    public void doClose() {
        AnonymousClass3 r0 = new Emitter.Listener() {
            public void call(Object... objArr) {
                Polling.logger.fine("writing close packet");
                this.write(new Packet[]{new Packet("close")});
            }
        };
        if (this.readyState == Transport.ReadyState.OPEN) {
            logger.fine("transport open - closing");
            r0.call(new Object[0]);
            return;
        }
        logger.fine("transport not open - deferring close");
        once("open", r0);
    }

    /* access modifiers changed from: protected */
    public void doOpen() {
        poll();
    }

    /* access modifiers changed from: protected */
    public abstract void doPoll();

    /* access modifiers changed from: protected */
    public abstract void doWrite(String str, Runnable runnable);

    /* access modifiers changed from: protected */
    public void onData(String str) {
        _onData(str);
    }

    /* access modifiers changed from: protected */
    public void onData(byte[] bArr) {
        _onData(bArr);
    }

    public void pause(final Runnable runnable) {
        EventThread.exec(new Runnable() {
            public void run() {
                final Polling polling = Polling.this;
                Transport.ReadyState unused = Polling.this.readyState = Transport.ReadyState.PAUSED;
                final AnonymousClass1 r1 = new Runnable() {
                    public void run() {
                        Polling.logger.fine("paused");
                        Transport.ReadyState unused = polling.readyState = Transport.ReadyState.PAUSED;
                        runnable.run();
                    }
                };
                if (Polling.this.polling || !Polling.this.writable) {
                    final int[] iArr = {0};
                    if (Polling.this.polling) {
                        Polling.logger.fine("we are currently polling - waiting to pause");
                        iArr[0] = iArr[0] + 1;
                        Polling.this.once(Polling.EVENT_POLL_COMPLETE, new Emitter.Listener() {
                            public void call(Object... objArr) {
                                Polling.logger.fine("pre-pause polling complete");
                                int[] iArr = iArr;
                                int i = iArr[0] - 1;
                                iArr[0] = i;
                                if (i == 0) {
                                    r1.run();
                                }
                            }
                        });
                    }
                    if (!Polling.this.writable) {
                        Polling.logger.fine("we are currently writing - waiting to pause");
                        iArr[0] = iArr[0] + 1;
                        Polling.this.once("drain", new Emitter.Listener() {
                            public void call(Object... objArr) {
                                Polling.logger.fine("pre-pause writing complete");
                                int[] iArr = iArr;
                                int i = iArr[0] - 1;
                                iArr[0] = i;
                                if (i == 0) {
                                    r1.run();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                r1.run();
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
        String str2 = this.secure ? "https" : "http";
        String str3 = "";
        if (this.timestampRequests) {
            map.put(this.timestampParam, Yeast.yeast());
        }
        String encode = ParseQS.encode(map);
        if (this.port > 0 && (("https".equals(str2) && this.port != 443) || ("http".equals(str2) && this.port != 80))) {
            str3 = ":" + this.port;
        }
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
        this.writable = false;
        final AnonymousClass4 r0 = new Runnable() {
            public void run() {
                this.writable = true;
                this.emit("drain", new Object[0]);
            }
        };
        Parser.encodePayload(packetArr, new Parser.EncodeCallback<String>() {
            public void call(String str) {
                this.doWrite(str, r0);
            }
        });
    }
}
