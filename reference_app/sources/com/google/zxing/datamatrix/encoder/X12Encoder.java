package com.google.zxing.datamatrix.encoder;

final class X12Encoder extends C40Encoder {
    X12Encoder() {
    }

    public void encode(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!encoderContext.hasMoreCharacters()) {
                break;
            }
            char currentChar = encoderContext.getCurrentChar();
            encoderContext.pos++;
            encodeChar(currentChar, sb);
            if (sb.length() % 3 == 0) {
                writeNextTriplet(encoderContext, sb);
                int lookAheadTest = HighLevelEncoder.lookAheadTest(encoderContext.getMessage(), encoderContext.pos, getEncodingMode());
                if (lookAheadTest != getEncodingMode()) {
                    encoderContext.signalEncoderChange(lookAheadTest);
                    break;
                }
            }
        }
        handleEOD(encoderContext, sb);
    }

    /* access modifiers changed from: package-private */
    public int encodeChar(char c, StringBuilder sb) {
        int i;
        char c2;
        if (c == 13) {
            c2 = 0;
        } else if (c == '*') {
            sb.append(1);
            return 1;
        } else if (c == '>') {
            c2 = 2;
        } else if (c == ' ') {
            c2 = 3;
        } else {
            if (c >= '0' && c <= '9') {
                i = (c - '0') + 4;
            } else if (c < 'A' || c > 'Z') {
                HighLevelEncoder.illegalCharacter(c);
                return 1;
            } else {
                i = (c - 'A') + 14;
            }
            c2 = (char) i;
        }
        sb.append(c2);
        return 1;
    }

    public int getEncodingMode() {
        return 3;
    }

    /* access modifiers changed from: package-private */
    public void handleEOD(EncoderContext encoderContext, StringBuilder sb) {
        encoderContext.updateSymbolInfo();
        int dataCapacity = encoderContext.getSymbolInfo().getDataCapacity() - encoderContext.getCodewordCount();
        encoderContext.pos -= sb.length();
        if (encoderContext.getRemainingCharacters() > 1 || dataCapacity > 1 || encoderContext.getRemainingCharacters() != dataCapacity) {
            encoderContext.writeCodeword(254);
        }
        if (encoderContext.getNewEncoding() < 0) {
            encoderContext.signalEncoderChange(0);
        }
    }
}
