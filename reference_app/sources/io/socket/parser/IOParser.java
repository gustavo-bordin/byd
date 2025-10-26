package io.socket.parser;

import io.socket.hasbinary.HasBinary;
import io.socket.parser.Binary;
import io.socket.parser.Parser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class IOParser implements Parser {
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(IOParser.class.getName());

    static class BinaryReconstructor {
        List<byte[]> buffers = new ArrayList();
        public Packet reconPack;

        BinaryReconstructor(Packet packet) {
            this.reconPack = packet;
        }

        public void finishReconstruction() {
            this.reconPack = null;
            this.buffers = new ArrayList();
        }

        public Packet takeBinaryData(byte[] bArr) {
            this.buffers.add(bArr);
            if (this.buffers.size() != this.reconPack.attachments) {
                return null;
            }
            Packet reconstructPacket = Binary.reconstructPacket(this.reconPack, (byte[][]) this.buffers.toArray(new byte[this.buffers.size()][]));
            finishReconstruction();
            return reconstructPacket;
        }
    }

    public static final class Decoder implements Parser.Decoder {
        private Parser.Decoder.Callback onDecodedCallback;
        BinaryReconstructor reconstructor = null;

        private static Packet decodeString(String str) {
            int i;
            String str2;
            int length = str.length();
            Packet packet = new Packet(Character.getNumericValue(str.charAt(0)));
            if (packet.type < 0 || packet.type > Parser.types.length - 1) {
                throw new DecodingException("unknown packet type " + packet.type);
            }
            if (5 != packet.type && 6 != packet.type) {
                i = 0;
            } else if (!str.contains("-") || length <= 1) {
                throw new DecodingException("illegal attachments");
            } else {
                StringBuilder sb = new StringBuilder();
                i = 0;
                while (true) {
                    i++;
                    if (str.charAt(i) == '-') {
                        break;
                    }
                    sb.append(str.charAt(i));
                }
                packet.attachments = Integer.parseInt(sb.toString());
            }
            int i2 = i + 1;
            if (length <= i2 || '/' != str.charAt(i2)) {
                str2 = "/";
            } else {
                StringBuilder sb2 = new StringBuilder();
                do {
                    i++;
                    char charAt = str.charAt(i);
                    if (',' == charAt) {
                        break;
                    }
                    sb2.append(charAt);
                } while (i + 1 != length);
                str2 = sb2.toString();
            }
            packet.nsp = str2;
            int i3 = i + 1;
            if (length > i3 && Character.getNumericValue(Character.valueOf(str.charAt(i3)).charValue()) > -1) {
                StringBuilder sb3 = new StringBuilder();
                while (true) {
                    i++;
                    char charAt2 = str.charAt(i);
                    if (Character.getNumericValue(charAt2) < 0) {
                        i--;
                        break;
                    }
                    sb3.append(charAt2);
                    

                    public static final class Encoder implements Parser.Encoder {
                        private void encodeAsBinary(Packet packet, Parser.Encoder.Callback callback) {
                            Binary.DeconstructedPacket deconstructPacket = Binary.deconstructPacket(packet);
                            String encodeAsString = encodeAsString(deconstructPacket.packet);
                            ArrayList arrayList = new ArrayList(Arrays.asList(deconstructPacket.buffers));
                            arrayList.add(0, encodeAsString);
                            callback.call(arrayList.toArray());
                        }

                        private String encodeAsString(Packet packet) {
                            StringBuilder sb = new StringBuilder("" + packet.type);
                            if (5 == packet.type || 6 == packet.type) {
                                sb.append(packet.attachments);
                                sb.append("-");
                            }
                            if (!(packet.nsp == null || packet.nsp.length() == 0 || "/".equals(packet.nsp))) {
                                sb.append(packet.nsp);
                                sb.append(",");
                            }
                            if (packet.id >= 0) {
                                sb.append(packet.id);
                            }
                            if (packet.data != null) {
                                sb.append(packet.data);
                            }
                            if (IOParser.logger.isLoggable(Level.FINE)) {
                                IOParser.logger.fine(String.format("encoded %s as %s", new Object[]{packet, sb}));
                            }
                            return sb.toString();
                        }

                        public void encode(Packet packet, Parser.Encoder.Callback callback) {
                            if ((packet.type == 2 || packet.type == 3) && HasBinary.hasBinary(packet.data)) {
                                packet.type = packet.type == 2 ? 5 : 6;
                            }
                            if (IOParser.logger.isLoggable(Level.FINE)) {
                                IOParser.logger.fine(String.format("encoding packet %s", new Object[]{packet}));
                            }
                            if (5 == packet.type || 6 == packet.type) {
                                encodeAsBinary(packet, callback);
                            } else {
                                callback.call(new String[]{encodeAsString(packet)});
                            }
                        }
                    }

                    private IOParser() {
                    }
                }
