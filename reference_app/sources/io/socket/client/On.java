package io.socket.client;

import io.socket.emitter.Emitter;

public class On {

    public interface Handle {
        void destroy();
    }

    private On() {
    }

    public static Handle on(final Emitter emitter, final String str, final Emitter.Listener listener) {
        emitter.on(str, listener);
        return new Handle() {
            public void destroy() {
                Emitter.this.off(str, listener);
            }
        };
    }
}
