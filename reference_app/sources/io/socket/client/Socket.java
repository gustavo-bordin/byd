package io.socket.client;

import io.socket.client.Manager;
import io.socket.client.On;
import io.socket.emitter.Emitter;
import io.socket.parser.Packet;
import io.socket.thread.EventThread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Socket extends Emitter {
    public static final String EVENT_CONNECT = "connect";
    public static final String EVENT_CONNECT_ERROR = "connect_error";
    public static final String EVENT_DISCONNECT = "disconnect";
    static final String EVENT_MESSAGE = "message";
    protected static Map<String, Integer> RESERVED_EVENTS = new HashMap<String, Integer>() {
        {
            put(Socket.EVENT_CONNECT, 1);
            put(Socket.EVENT_CONNECT_ERROR, 1);
            put(Socket.EVENT_DISCONNECT, 1);
            put("disconnecting", 1);
            put("newListener", 1);
            put("removeListener", 1);
        }
    };
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(Socket.class.getName());
    /* access modifiers changed from: private */
    public Map<Integer, Ack> acks = new HashMap();
    private Map<String, String> auth;
    /* access modifiers changed from: private */
    public volatile boolean connected;
    String id;
    /* access modifiers changed from: private */
    public int ids;
    /* access modifiers changed from: private */

    /* renamed from: io  reason: collision with root package name */
    public Manager f1io;
    /* access modifiers changed from: private */
    public String nsp;
    private ConcurrentLinkedQueue<Emitter.Listener> onAnyIncomingListeners = new ConcurrentLinkedQueue<>();
    private ConcurrentLinkedQueue<Emitter.Listener> onAnyOutgoingListeners = new ConcurrentLinkedQueue<>();
    private final Queue<List<Object>> receiveBuffer = new ConcurrentLinkedQueue();
    /* access modifiers changed from: private */
    public final Queue<Packet<JSONArray>> sendBuffer = new ConcurrentLinkedQueue();
    private Queue<On.Handle> subs;

    public Socket(Manager manager, String str, Manager.Options options) {
        this.f1io = manager;
        this.nsp = str;
        if (options != null) {
            this.auth = options.auth;
        }
    }

    static /* synthetic */ int access$708(Socket socket) {
        int i = socket.ids;
        socket.ids = i + 1;
        return i;
    }

    private Ack ack(final int i) {
        final boolean[] zArr = {false};
        return new Ack() {
            public void call(final Object... objArr) {
                EventThread.exec(new Runnable() {
                    public void run() {
                        if (!zArr[0]) {
                            zArr[0] = true;
                            if (Socket.logger.isLoggable(Level.FINE)) {
                                Socket.logger.fine(String.format("sending ack %s", objArr.length != 0 ? objArr : null));
                            }
                            JSONArray jSONArray = new JSONArray();
                            for (Object put : objArr) {
                                jSONArray.put(put);
                            }
                            Packet packet = new Packet(3, jSONArray);
                            packet.id = i;
                            this.packet(packet);
                        }
                    }
                });
            }
        };
    }

    private void clearAcks() {
        for (Ack next : this.acks.values()) {
            if (next instanceof AckWithTimeout) {
                ((AckWithTimeout) next).onTimeout();
            }
        }
        this.acks.clear();
    }

    /* access modifiers changed from: private */
    public void destroy() {
        if (this.subs != null) {
            for (On.Handle destroy : this.subs) {
                destroy.destroy();
            }
            this.subs = null;
        }
        this.f1io.destroy();
    }

    private void emitBuffered() {
        while (true) {
            List poll = this.receiveBuffer.poll();
            if (poll == null) {
                break;
            }
            super.emit((String) poll.get(0), poll.toArray());
        }
        this.receiveBuffer.clear();
        while (true) {
            Packet poll2 = this.sendBuffer.poll();
            if (poll2 != null) {
                packet(poll2);
            } else {
                this.sendBuffer.clear();
                return;
            }
        }
    }

    private void onack(Packet<JSONArray> packet) {
        Ack remove = this.acks.remove(Integer.valueOf(packet.id));
        if (remove != null) {
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(String.format("calling ack %s with %s", new Object[]{Integer.valueOf(packet.id), packet.data}));
            }
            remove.call(toArray((JSONArray) packet.data));
        } else if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("bad ack %s", new Object[]{Integer.valueOf(packet.id)}));
        }
    }

    /* access modifiers changed from: private */
    public void onclose(String str) {
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("close (%s)", new Object[]{str}));
        }
        this.connected = false;
        this.id = null;
        super.emit(EVENT_DISCONNECT, str);
        clearAcks();
    }

    private void onconnect(String str) {
        this.connected = true;
        this.id = str;
        emitBuffered();
        super.emit(EVENT_CONNECT, new Object[0]);
    }

    private void ondisconnect() {
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("server disconnect (%s)", new Object[]{this.nsp}));
        }
        destroy();
        onclose("io server disconnect");
    }

    private void onevent(Packet<JSONArray> packet) {
        ArrayList arrayList = new ArrayList(Arrays.asList(toArray((JSONArray) packet.data)));
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(String.format("emitting event %s", new Object[]{arrayList}));
        }
        if (packet.id >= 0) {
            logger.fine("attaching ack callback to event");
            arrayList.add(ack(packet.id));
        }
        if (!this.connected) {
            this.receiveBuffer.add(arrayList);
        } else if (!arrayList.isEmpty()) {
            if (!this.onAnyIncomingListeners.isEmpty()) {
                Object[] array = arrayList.toArray();
                Iterator<Emitter.Listener> it = this.onAnyIncomingListeners.iterator();
                while (it.hasNext()) {
                    it.next().call(array);
                }
            }
            super.emit(arrayList.remove(0).toString(), arrayList.toArray());
        }
    }

    /* access modifiers changed from: private */
    public void onopen() {
        logger.fine("transport is open - connecting");
        packet(this.auth != null ? new Packet(0, new JSONObject((Map) this.auth)) : new Packet(0));
    }

    /* access modifiers changed from: private */
    public void onpacket(Packet<?> packet) {
        if (this.nsp.equals(packet.nsp)) {
            switch (packet.type) {
                case 0:
                    if (!(packet.data instanceof JSONObject) || !((JSONObject) packet.data).has("sid")) {
                        super.emit(EVENT_CONNECT_ERROR, new SocketIOException("It seems you are trying to reach a Socket.IO server in v2.x with a v3.x client, which is not possible"));
                        return;
                    }
                    try {
                        onconnect(((JSONObject) packet.data).getString("sid"));
                        return;
                    } catch (JSONException unused) {
                        return;
                    }
                case 1:
                    ondisconnect();
                    return;
                case 2:
                case 5:
                    onevent(packet);
                    return;
                case 3:
                case 6:
                    onack(packet);
                    return;
                case 4:
                    destroy();
                    super.emit(EVENT_CONNECT_ERROR, packet.data);
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public void packet(Packet packet) {
        if (packet.type == 2 && !this.onAnyOutgoingListeners.isEmpty()) {
            Object[] array = toArray((JSONArray) packet.data);
            Iterator<Emitter.Listener> it = this.onAnyOutgoingListeners.iterator();
            while (it.hasNext()) {
                it.next().call(array);
            }
        }
        packet.nsp = this.nsp;
        this.f1io.packet(packet);
    }

    /* access modifiers changed from: private */
    public void subEvents() {
        if (this.subs == null) {
            final Manager manager = this.f1io;
            this.subs = new LinkedList<On.Handle>() {
                {
                    add(On.on(manager, "open", new Emitter.Listener() {
                        public void call(Object... objArr) {
                            Socket.this.onopen();
                        }
                    }));
                    add(On.on(manager, "packet", new Emitter.Listener() {
                        public void call(Object... objArr) {
                            Socket.this.onpacket(objArr[0]);
                        }
                    }));
                    add(On.on(manager, "error", new Emitter.Listener() {
                        public void call(Object... objArr) {
                            if (!Socket.this.connected) {
                                Emitter unused = AnonymousClass2.super.emit(Socket.EVENT_CONNECT_ERROR, objArr[0]);
                            }
                        }
                    }));
                    add(On.on(manager, "close", new Emitter.Listener() {
                        public void call(Object... objArr) {
                            Socket.this.onclose(objArr.length > 0 ? objArr[0] : null);
                        }
                    }));
                }
            };
        }
    }

    private static Object[] toArray(JSONArray jSONArray) {
        Object obj;
        int length = jSONArray.length();
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            Object obj2 = null;
            try {
                obj = jSONArray.get(i);
            } catch (JSONException e) {
                logger.log(Level.WARNING, "An error occured while retrieving data from JSONArray", e);
                obj = null;
            }
            if (!JSONObject.NULL.equals(obj)) {
                obj2 = obj;
            }
            objArr[i] = obj2;
        }
        return objArr;
    }

    public Socket close() {
        EventThread.exec(new Runnable() {
            public void run() {
                if (Socket.this.connected) {
                    if (Socket.logger.isLoggable(Level.FINE)) {
                        Socket.logger.fine(String.format("performing disconnect (%s)", new Object[]{Socket.this.nsp}));
                    }
                    Socket.this.packet(new Packet(1));
                }
                Socket.this.destroy();
                if (Socket.this.connected) {
                    Socket.this.onclose("io client disconnect");
                }
            }
        });
        return this;
    }

    public Socket connect() {
        return open();
    }

    public boolean connected() {
        return this.connected;
    }

    public Socket disconnect() {
        return close();
    }

    public Emitter emit(final String str, final Object... objArr) {
        if (RESERVED_EVENTS.containsKey(str)) {
            throw new RuntimeException("'" + str + "' is a reserved event name");
        }
        EventThread.exec(new Runnable() {
            public void run() {
                Object[] objArr;
                Ack ack;
                int length = objArr.length - 1;
                if (objArr.length <= 0 || !(objArr[length] instanceof Ack)) {
                    objArr = objArr;
                    ack = null;
                } else {
                    objArr = new Object[length];
                    for (int i = 0; i < length; i++) {
                        objArr[i] = objArr[i];
                    }
                    ack = (Ack) objArr[length];
                }
                Socket.this.emit(str, objArr, ack);
            }
        });
        return this;
    }

    public Emitter emit(final String str, final Object[] objArr, final Ack ack) {
        EventThread.exec(new Runnable() {
            public void run() {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put((Object) str);
                if (objArr != null) {
                    for (Object put : objArr) {
                        jSONArray.put(put);
                    }
                }
                Packet packet = new Packet(2, jSONArray);
                if (ack != null) {
                    final int access$700 = Socket.this.ids;
                    Socket.logger.fine(String.format("emitting packet with ack id %d", new Object[]{Integer.valueOf(access$700)}));
                    if (ack instanceof AckWithTimeout) {
                        final AckWithTimeout ackWithTimeout = (AckWithTimeout) ack;
                        ackWithTimeout.schedule(new TimerTask() {
                            public void run() {
                                Socket.this.acks.remove(Integer.valueOf(access$700));
                                Iterator it = Socket.this.sendBuffer.iterator();
                                while (it.hasNext()) {
                                    if (((Packet) it.next()).id == access$700) {
                                        it.remove();
                                    }
                                }
                                ackWithTimeout.onTimeout();
                            }
                        });
                    }
                    Socket.this.acks.put(Integer.valueOf(access$700), ack);
                    packet.id = Socket.access$708(Socket.this);
                }
                if (Socket.this.connected) {
                    Socket.this.packet(packet);
                } else {
                    Socket.this.sendBuffer.add(packet);
                }
            }
        });
        return this;
    }

    public String id() {
        return this.id;
    }

    public Manager io() {
        return this.f1io;
    }

    public boolean isActive() {
        return this.subs != null;
    }

    public Socket offAnyIncoming() {
        this.onAnyIncomingListeners.clear();
        return this;
    }

    public Socket offAnyIncoming(Emitter.Listener listener) {
        Iterator<Emitter.Listener> it = this.onAnyIncomingListeners.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next() == listener) {
                    it.remove();
                    break;
                }
            } else {
                break;
            }
        }
        return this;
    }

    public Socket offAnyOutgoing() {
        this.onAnyOutgoingListeners.clear();
        return this;
    }

    public Socket offAnyOutgoing(Emitter.Listener listener) {
        Iterator<Emitter.Listener> it = this.onAnyOutgoingListeners.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next() == listener) {
                    it.remove();
                    break;
                }
            } else {
                break;
            }
        }
        return this;
    }

    public Socket onAnyIncoming(Emitter.Listener listener) {
        this.onAnyIncomingListeners.add(listener);
        return this;
    }

    public Socket onAnyOutgoing(Emitter.Listener listener) {
        this.onAnyOutgoingListeners.add(listener);
        return this;
    }

    public Socket open() {
        EventThread.exec(new Runnable() {
            public void run() {
                if (!Socket.this.connected && !Socket.this.f1io.isReconnecting()) {
                    Socket.this.subEvents();
                    Socket.this.f1io.open();
                    if (Manager.ReadyState.OPEN == Socket.this.f1io.readyState) {
                        Socket.this.onopen();
                    }
                }
            }
        });
        return this;
    }

    public Socket send(final Object... objArr) {
        EventThread.exec(new Runnable() {
            public void run() {
                Socket.this.emit("message", objArr);
            }
        });
        return this;
    }
}
