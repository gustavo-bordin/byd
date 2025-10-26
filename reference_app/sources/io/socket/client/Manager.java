package io.socket.client;

import android.support.v7.widget.ActivityChooserView;
import io.socket.backo.Backoff;
import io.socket.client.On;
import io.socket.emitter.Emitter;
import io.socket.engineio.client.Socket;
import io.socket.parser.DecodingException;
import io.socket.parser.IOParser;
import io.socket.parser.Packet;
import io.socket.parser.Parser;
import io.socket.thread.EventThread;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.Call;
import okhttp3.WebSocket;

public class Manager extends Emitter {
    public static final String EVENT_CLOSE = "close";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_OPEN = "open";
    public static final String EVENT_PACKET = "packet";
    public static final String EVENT_RECONNECT = "reconnect";
    public static final String EVENT_RECONNECT_ATTEMPT = "reconnect_attempt";
    public static final String EVENT_RECONNECT_ERROR = "reconnect_error";
    public static final String EVENT_RECONNECT_FAILED = "reconnect_failed";
    public static final String EVENT_TRANSPORT = "transport";
    static Call.Factory defaultCallFactory;
    static WebSocket.Factory defaultWebSocketFactory;
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(Manager.class.getName());
    private double _randomizationFactor;
    private boolean _reconnection;
    private int _reconnectionAttempts;
    private long _reconnectionDelay;
    private long _reconnectionDelayMax;
    /* access modifiers changed from: private */
    public long _timeout;
    /* access modifiers changed from: private */
    public Backoff backoff;
    /* access modifiers changed from: private */
    public Parser.Decoder decoder;
    private Parser.Encoder encoder;
    /* access modifiers changed from: private */
    public boolean encoding;
    Socket engine;
    ConcurrentHashMap<String, Socket> nsps;
    /* access modifiers changed from: private */
    public Options opts;
    private List<Packet> packetBuffer;
    ReadyState readyState;
    /* access modifiers changed from: private */
    public boolean reconnecting;
    /* access modifiers changed from: private */
    public boolean skipReconnect;
    /* access modifiers changed from: private */
    public Queue<On.Handle> subs;
    /* access modifiers changed from: private */
    public URI uri;

    private static class Engine extends Socket {
        Engine(URI uri, Socket.Options options) {
            super(uri, options);
        }
    }

    public interface OpenCallback {
        void call(Exception exc);
    }

    public static class Options extends Socket.Options {
        public Map<String, String> auth;
        public Parser.Decoder decoder;
        public Parser.Encoder encoder;
        public double randomizationFactor;
        public boolean reconnection = true;
        public int reconnectionAttempts;
        public long reconnectionDelay;
        public long reconnectionDelayMax;
        public long timeout = 20000;
    }

    enum ReadyState {
        CLOSED,
        OPENING,
        OPEN
    }

    public Manager() {
        this((URI) null, (Options) null);
    }

    public Manager(Options options) {
        this((URI) null, options);
    }

    public Manager(URI uri2) {
        this(uri2, (Options) null);
    }

    public Manager(URI uri2, Options options) {
        options = options == null ? new Options() : options;
        if (options.path == null) {
            options.path = "/socket.io";
        }
        if (options.webSocketFactory == null) {
            options.webSocketFactory = defaultWebSocketFactory;
        }
        if (options.callFactory == null) {
            options.callFactory = defaultCallFactory;
        }
        this.opts = options;
        this.nsps = new ConcurrentHashMap<>();
        this.subs = new LinkedList();
        reconnection(options.reconnection);
        reconnectionAttempts(options.reconnectionAttempts != 0 ? options.reconnectionAttempts : ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        reconnectionDelay(options.reconnectionDelay != 0 ? options.reconnectionDelay : 1000);
        reconnectionDelayMax(options.reconnectionDelayMax != 0 ? options.reconnectionDelayMax : 5000);
        randomizationFactor(options.randomizationFactor != 0.0d ? options.randomizationFactor : 0.5d);
        this.backoff = new Backoff().setMin(reconnectionDelay()).setMax(reconnectionDelayMax()).setJitter(randomizationFactor());
        timeout(options.timeout);
        this.readyState = ReadyState.CLOSED;
        this.uri = uri2;
        this.encoding = false;
        this.packetBuffer = new ArrayList();
        this.encoder = options.encoder != null ? options.encoder : new IOParser.Encoder();
        this.decoder = options.decoder != null ? options.decoder : new IOParser.Decoder();
    }

    /* access modifiers changed from: private */
    public void cleanup() {
        logger.fine("cleanup");
        while (true) {
            On.Handle poll = this.subs.poll();
            if (poll != null) {
                poll.destroy();
            } else {
                this.decoder.onDecoded((Parser.Decoder.Callback) null);
                this.packetBuffer.clear();
                this.encoding = false;
                this.decoder.destroy();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public void maybeReconnectOnOpen() {
        if (!this.reconnecting && this._reconnection && this.backoff.getAttempts() == 0) {
            reconnect();
        }
    }

    /* access modifiers changed from: private */
    public void onclose(String str) {
        logger.fine("onclose");
        cleanup();
        this.backoff.reset();
        this.readyState = ReadyState.CLOSED;
        emit("close", str);
        if (this._reconnection && !this.skipReconnect) {
            reconnect();
        }
    }

    /* access modifiers changed from: private */
    public void ondecoded(Packet packet) {
        emit("packet", packet);
    }

    /* access modifiers changed from: private */
    public void onerror(Exception exc) {
        logger.log(Level.FINE, "error", exc);
        emit("error", exc);
    }

    /* access modifiers changed from: private */
    public void onopen() {
        logger.fine("open");
        cleanup();
        this.readyState = ReadyState.OPEN;
        emit("open", new Object[0]);
        Socket socket = this.engine;
        this.subs.add(On.on(socket, "data", new Emitter.Listener() {
            public void call(Object... objArr) {
                String str = objArr[0];
                try {
                    if (str instanceof String) {
                        Manager.this.decoder.add(str);
                    } else if (str instanceof byte[]) {
                        Manager.this.decoder.add((byte[]) str);
                    }
                } catch (DecodingException e) {
                    Logger access$000 = Manager.logger;
                    access$000.fine("error while decoding the packet: " + e.getMessage());
                }
            }
        }));
        this.subs.add(On.on(socket, "error", new Emitter.Listener() {
            public void call(Object... objArr) {
                Manager.this.onerror(objArr[0]);
            }
        }));
        this.subs.add(On.on(socket, "close", new Emitter.Listener() {
            public void call(Object... objArr) {
                Manager.this.onclose(objArr[0]);
            }
        }));
        this.decoder.onDecoded(new Parser.Decoder.Callback() {
            public void call(Packet packet) {
                Manager.this.ondecoded(packet);
            }
        });
    }

    /* access modifiers changed from: private */
    public void onreconnect() {
        int attempts = this.backoff.getAttempts();
        this.reconnecting = false;
        this.backoff.reset();
        emit(EVENT_RECONNECT, Integer.valueOf(attempts));
    }

    /* access modifiers changed from: private */
    public void processPacketQueue() {
        if (!this.packetBuffer.isEmpty() && !this.encoding) {
            packet(this.packetBuffer.remove(0));
        }
    }

    /* access modifiers changed from: private */
    public void reconnect() {
        if (!this.reconnecting && !this.skipReconnect) {
            if (this.backoff.getAttempts() >= this._reconnectionAttempts) {
                logger.fine("reconnect failed");
                this.backoff.reset();
                emit(EVENT_RECONNECT_FAILED, new Object[0]);
                this.reconnecting = false;
                return;
            }
            long duration = this.backoff.duration();
            logger.fine(String.format("will wait %dms before reconnect attempt", new Object[]{Long.valueOf(duration)}));
            this.reconnecting = true;
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                public void run() {
                    EventThread.exec(new Runnable() {
                        public void run() {
                            if (!this.skipReconnect) {
                                Manager.logger.fine("attempting reconnect");
                                int attempts = this.backoff.getAttempts();
                                this.emit(Manager.EVENT_RECONNECT_ATTEMPT, Integer.valueOf(attempts));
                                if (!this.skipReconnect) {
                                    this.open(new OpenCallback() {
                                        public void call(Exception exc) {
                                            if (exc != null) {
                                                Manager.logger.fine("reconnect attempt error");
                                                boolean unused = this.reconnecting = false;
                                                this.reconnect();
                                                this.emit(Manager.EVENT_RECONNECT_ERROR, exc);
                                                return;
                                            }
                                            Manager.logger.fine("reconnect success");
                                            this.onreconnect();
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
            }, duration);
            this.subs.add(new On.Handle() {
                public void destroy() {
                    timer.cancel();
                }
            });
        }
    }

    /* access modifiers changed from: package-private */
    public void close() {
        logger.fine(Socket.EVENT_DISCONNECT);
        this.skipReconnect = true;
        this.reconnecting = false;
        if (this.readyState != ReadyState.OPEN) {
            cleanup();
        }
        this.backoff.reset();
        this.readyState = ReadyState.CLOSED;
        if (this.engine != null) {
            this.engine.close();
        }
    }

    /* access modifiers changed from: package-private */
    public void destroy() {
        synchronized (this.nsps) {
            for (Socket isActive : this.nsps.values()) {
                if (isActive.isActive()) {
                    logger.fine("socket is still active, skipping close");
                    return;
                }
            }
            close();
        }
    }

    public boolean isReconnecting() {
        return this.reconnecting;
    }

    public Manager open() {
        return open((OpenCallback) null);
    }

    public Manager open(final OpenCallback openCallback) {
        EventThread.exec(new Runnable() {
            public void run() {
                if (Manager.logger.isLoggable(Level.FINE)) {
                    Manager.logger.fine(String.format("readyState %s", new Object[]{Manager.this.readyState}));
                }
                if (Manager.this.readyState != ReadyState.OPEN && Manager.this.readyState != ReadyState.OPENING) {
                    if (Manager.logger.isLoggable(Level.FINE)) {
                        Manager.logger.fine(String.format("opening %s", new Object[]{Manager.this.uri}));
                    }
                    Manager.this.engine = new Engine(Manager.this.uri, Manager.this.opts);
                    final Socket socket = Manager.this.engine;
                    final Manager manager = Manager.this;
                    Manager.this.readyState = ReadyState.OPENING;
                    boolean unused = Manager.this.skipReconnect = false;
                    socket.on("transport", new Emitter.Listener() {
                        public void call(Object... objArr) {
                            manager.emit("transport", objArr);
                        }
                    });
                    On.Handle on = On.on(socket, "open", new Emitter.Listener() {
                        public void call(Object... objArr) {
                            manager.onopen();
                            if (openCallback != null) {
                                openCallback.call((Exception) null);
                            }
                        }
                    });
                    On.Handle on2 = On.on(socket, "error", new Emitter.Listener() {
                        public void call(Object... objArr) {
                            Exception exc = null;
                            Exception exc2 = objArr.length > 0 ? objArr[0] : null;
                            Manager.logger.fine(Socket.EVENT_CONNECT_ERROR);
                            manager.cleanup();
                            manager.readyState = ReadyState.CLOSED;
                            manager.emit("error", exc2);
                            if (openCallback != null) {
                                if (exc2 instanceof Exception) {
                                    exc = exc2;
                                }
                                openCallback.call(new SocketIOException("Connection error", exc));
                                return;
                            }
                            manager.maybeReconnectOnOpen();
                        }
                    });
                    long access$700 = Manager.this._timeout;
                    final long j = access$700;
                    final On.Handle handle = on;
                    final AnonymousClass4 r3 = new Runnable() {
                        public void run() {
                            Manager.logger.fine(String.format("connect attempt timed out after %d", new Object[]{Long.valueOf(j)}));
                            handle.destroy();
                            socket.close();
                            socket.emit("error", new SocketIOException("timeout"));
                        }
                    };
                    if (access$700 == 0) {
                        EventThread.exec(r3);
                        return;
                    }
                    if (Manager.this._timeout > 0) {
                        Manager.logger.fine(String.format("connection attempt will timeout after %d", new Object[]{Long.valueOf(access$700)}));
                        final Timer timer = new Timer();
                        timer.schedule(new TimerTask() {
                            public void run() {
                                EventThread.exec(r3);
                            }
                        }, access$700);
                        Manager.this.subs.add(new On.Handle() {
                            public void destroy() {
                                timer.cancel();
                            }
                        });
                    }
                    Manager.this.subs.add(on);
                    Manager.this.subs.add(on2);
                    Manager.this.engine.open();
                }
            }
        });
        return this;
    }

    /* access modifiers changed from: package-private */
    public void packet(Packet packet) {
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("writing packet %s", new Object[]{packet}));
        }
        if (!this.encoding) {
            this.encoding = true;
            this.encoder.encode(packet, new Parser.Encoder.Callback() {
                public void call(Object[] objArr) {
                    for (String str : objArr) {
                        if (str instanceof String) {
                            this.engine.write(str);
                        } else if (str instanceof byte[]) {
                            this.engine.write((byte[]) str);
                        }
                    }
                    boolean unused = this.encoding = false;
                    this.processPacketQueue();
                }
            });
            return;
        }
        this.packetBuffer.add(packet);
    }

    public final double randomizationFactor() {
        return this._randomizationFactor;
    }

    public Manager randomizationFactor(double d) {
        this._randomizationFactor = d;
        if (this.backoff != null) {
            this.backoff.setJitter(d);
        }
        return this;
    }

    public Manager reconnection(boolean z) {
        this._reconnection = z;
        return this;
    }

    public boolean reconnection() {
        return this._reconnection;
    }

    public int reconnectionAttempts() {
        return this._reconnectionAttempts;
    }

    public Manager reconnectionAttempts(int i) {
        this._reconnectionAttempts = i;
        return this;
    }

    public final long reconnectionDelay() {
        return this._reconnectionDelay;
    }

    public Manager reconnectionDelay(long j) {
        this._reconnectionDelay = j;
        if (this.backoff != null) {
            this.backoff.setMin(j);
        }
        return this;
    }

    public final long reconnectionDelayMax() {
        return this._reconnectionDelayMax;
    }

    public Manager reconnectionDelayMax(long j) {
        this._reconnectionDelayMax = j;
        if (this.backoff != null) {
            this.backoff.setMax(j);
        }
        return this;
    }

    public Socket socket(String str) {
        return socket(str, (Options) null);
    }

    public Socket socket(String str, Options options) {
        Socket socket;
        synchronized (this.nsps) {
            socket = this.nsps.get(str);
            if (socket == null) {
                socket = new Socket(this, str, options);
                this.nsps.put(str, socket);
            }
        }
        return socket;
    }

    public long timeout() {
        return this._timeout;
    }

    public Manager timeout(long j) {
        this._timeout = j;
        return this;
    }
}
