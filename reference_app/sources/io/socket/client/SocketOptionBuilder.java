package io.socket.client;

import io.socket.client.IO;
import java.util.List;
import java.util.Map;

public class SocketOptionBuilder {
    private final IO.Options options;

    protected SocketOptionBuilder() {
        this((IO.Options) null);
    }

    protected SocketOptionBuilder(IO.Options options2) {
        this.options = new IO.Options();
        if (options2 != null) {
            setForceNew(options2.forceNew).setMultiplex(options2.multiplex).setReconnection(options2.reconnection).setReconnectionAttempts(options2.reconnectionAttempts).setReconnectionDelay(options2.reconnectionDelay).setReconnectionDelayMax(options2.reconnectionDelayMax).setRandomizationFactor(options2.randomizationFactor).setTimeout(options2.timeout).setTransports(options2.transports).setUpgrade(options2.upgrade).setRememberUpgrade(options2.rememberUpgrade).setHost(options2.host).setHostname(options2.hostname).setPort(options2.port).setPolicyPort(options2.policyPort).setSecure(options2.secure).setPath(options2.path).setQuery(options2.query).setAuth(options2.auth).setExtraHeaders(options2.extraHeaders);
        }
    }

    public static SocketOptionBuilder builder() {
        return new SocketOptionBuilder();
    }

    public static SocketOptionBuilder builder(IO.Options options2) {
        return new SocketOptionBuilder(options2);
    }

    public IO.Options build() {
        return this.options;
    }

    public SocketOptionBuilder setAuth(Map<String, String> map) {
        this.options.auth = map;
        return this;
    }

    public SocketOptionBuilder setExtraHeaders(Map<String, List<String>> map) {
        this.options.extraHeaders = map;
        return this;
    }

    public SocketOptionBuilder setForceNew(boolean z) {
        this.options.forceNew = z;
        return this;
    }

    public SocketOptionBuilder setHost(String str) {
        this.options.host = str;
        return this;
    }

    public SocketOptionBuilder setHostname(String str) {
        this.options.hostname = str;
        return this;
    }

    public SocketOptionBuilder setMultiplex(boolean z) {
        this.options.multiplex = z;
        return this;
    }

    public SocketOptionBuilder setPath(String str) {
        this.options.path = str;
        return this;
    }

    public SocketOptionBuilder setPolicyPort(int i) {
        this.options.policyPort = i;
        return this;
    }

    public SocketOptionBuilder setPort(int i) {
        this.options.port = i;
        return this;
    }

    public SocketOptionBuilder setQuery(String str) {
        this.options.query = str;
        return this;
    }

    public SocketOptionBuilder setRandomizationFactor(double d) {
        this.options.randomizationFactor = d;
        return this;
    }

    public SocketOptionBuilder setReconnection(boolean z) {
        this.options.reconnection = z;
        return this;
    }

    public SocketOptionBuilder setReconnectionAttempts(int i) {
        this.options.reconnectionAttempts = i;
        return this;
    }

    public SocketOptionBuilder setReconnectionDelay(long j) {
        this.options.reconnectionDelay = j;
        return this;
    }

    public SocketOptionBuilder setReconnectionDelayMax(long j) {
        this.options.reconnectionDelayMax = j;
        return this;
    }

    public SocketOptionBuilder setRememberUpgrade(boolean z) {
        this.options.rememberUpgrade = z;
        return this;
    }

    public SocketOptionBuilder setSecure(boolean z) {
        this.options.secure = z;
        return this;
    }

    public SocketOptionBuilder setTimeout(long j) {
        this.options.timeout = j;
        return this;
    }

    public SocketOptionBuilder setTransports(String[] strArr) {
        this.options.transports = strArr;
        return this;
    }

    public SocketOptionBuilder setUpgrade(boolean z) {
        this.options.upgrade = z;
        return this;
    }
}
