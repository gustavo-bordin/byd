package io.socket.engineio.parser;

import java.util.HashMap;
import java.util.Map;

public class Parser {
    public static final int PROTOCOL = 4;
    private static final char SEPARATOR = '\u001e';
    private static final Packet<String> err = new Packet<>("error", "parser error");
    private static final Map<String, Integer> packets = new HashMap<String, Integer>() {
        {
            put("open", 0);
            put("close", 1);
            put("ping", 2);
            put("pong", 3);
            put("message", 4);
            put("upgrade", 5);
            put(Packet.NOOP, 6);
        }
    };
    private static final Map<Integer, String> packetslist = new HashMap();

    public interface DecodePayloadCallback<T> {
        boolean call(Packet<T> packet, int i, int i2);
    }

    public interface EncodeCallback<T> {
        void call(T t);
    }

    static {
        for (Map.Entry next : packets.entrySet()) {
            packetslist.put(next.getValue(), next.getKey());
        }
    }

    private Parser() {
    }

    public static Packet decodeBase64Packet(String str) {
        return str == null ? err : str.charAt(0) == 'b' ? new Packet("message", Base64.decode(str.substring(1), 0)) : decodePacket(str);
    }

    public static Packet<String> decodePacket(String str) {
        int i;
        if (str == null) {
            return err;
        }
        try {
            i = Character.getNumericValue(str.charAt(0));
        } catch (IndexOutOfBoundsException unused) {
            i = -1;
        }
        return (i < 0 || i >= packetslist.size()) ? err : str.length() > 1 ? new Packet<>(packetslist.get(Integer.valueOf(i)), str.substring(1)) : new Packet<>(packetslist.get(Integer.valueOf(i)));
    }

    public static Packet<byte[]> decodePacket(byte[] bArr) {
        return new Packet<>("message", bArr);
    }

    public static void decodePayload(String str, DecodePayloadCallback<String> decodePayloadCallback) {
        if (!(str == null || str.length() == 0)) {
            String[] split = str.split(String.valueOf(SEPARATOR));
            int length = split.length;
            int i = 0;
            while (i < length) {
                Packet decodeBase64Packet = decodeBase64Packet(split[i]);
                if (!err.type.equals(decodeBase64Packet.type) || !((String) err.data).equals(decodeBase64Packet.data)) {
                    if (decodePayloadCallback.call(decodeBase64Packet, i, length)) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
            return;
        }
        decodePayloadCallback.call(err, 0, 1);
    }

    public static void encodePacket(Packet packet, EncodeCallback encodeCallback) {
        T t;
        if (packet.data instanceof byte[]) {
            t = packet.data;
        } else {
            t = String.valueOf(packets.get(packet.type)) + (packet.data != null ? String.valueOf(packet.data) : "");
        }
        encodeCallback.call(t);
    }

    private static void encodePacketAsBase64(Packet packet, EncodeCallback<String> encodeCallback) {
        if (packet.data instanceof byte[]) {
            encodeCallback.call("b" + Base64.encodeToString((byte[]) packet.data, 0));
            return;
        }
        encodePacket(packet, encodeCallback);
    }

    public static void encodePayload(Packet[] packetArr, EncodeCallback<String> encodeCallback) {
        String sb;
        if (packetArr.length == 0) {
            sb = "0:";
        } else {
            final StringBuilder sb2 = new StringBuilder();
            int length = packetArr.length;
            int i = 0;
            while (i < length) {
                final boolean z = i == length + -1;
                encodePacketAsBase64(packetArr[i], new EncodeCallback<String>() {
                    public void call(String str) {
                        sb2.append(str);
                        if (!z) {
                            sb2.append(Parser.SEPARATOR);
                        }
                    }
                });
                i++;
            }
            sb = sb2.toString();
        }
        encodeCallback.call(sb);
    }
}
