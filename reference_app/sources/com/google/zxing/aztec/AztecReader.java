package com.google.zxing.aztec;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import java.util.Map;

public final class AztecReader implements Reader {
    public Result decode(BinaryBitmap binaryBitmap) {
        return decode(binaryBitmap, (Map<DecodeHintType, ?>) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x005c A[LOOP:0: B:29:0x005a->B:30:0x005c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r12, java.util.Map<com.google.zxing.DecodeHintType, ?> r13) {
        /*
            r11 = this;
            com.google.zxing.aztec.detector.Detector r11 = new com.google.zxing.aztec.detector.Detector
            com.google.zxing.common.BitMatrix r12 = r12.getBlackMatrix()
            r11.<init>(r12)
            r12 = 0
            r0 = 0
            com.google.zxing.aztec.AztecDetectorResult r1 = r11.detect(r12)     // Catch:{ NotFoundException -> 0x002b, FormatException -> 0x0025 }
            com.google.zxing.ResultPoint[] r2 = r1.getPoints()     // Catch:{ NotFoundException -> 0x002b, FormatException -> 0x0025 }
            com.google.zxing.aztec.decoder.Decoder r3 = new com.google.zxing.aztec.decoder.Decoder     // Catch:{ NotFoundException -> 0x0023, FormatException -> 0x0021 }
            r3.<init>()     // Catch:{ NotFoundException -> 0x0023, FormatException -> 0x0021 }
            com.google.zxing.common.DecoderResult r1 = r3.decode(r1)     // Catch:{ NotFoundException -> 0x0023, FormatException -> 0x0021 }
            r3 = r2
            r2 = r0
            r0 = r1
            r1 = r2
            goto L_0x002f
        L_0x0021:
            r1 = move-exception
            goto L_0x0027
        L_0x0023:
            r1 = move-exception
            goto L_0x002d
        L_0x0025:
            r1 = move-exception
            r2 = r0
        L_0x0027:
            r3 = r2
            r2 = r1
            r1 = r0
            goto L_0x002f
        L_0x002b:
            r1 = move-exception
            r2 = r0
        L_0x002d:
            r3 = r2
            r2 = r0
        L_0x002f:
            if (r0 != 0) goto L_0x004c
            r0 = 1
            com.google.zxing.aztec.AztecDetectorResult r11 = r11.detect(r0)     // Catch:{ FormatException | NotFoundException -> 0x0044 }
            com.google.zxing.ResultPoint[] r3 = r11.getPoints()     // Catch:{ FormatException | NotFoundException -> 0x0044 }
            com.google.zxing.aztec.decoder.Decoder r0 = new com.google.zxing.aztec.decoder.Decoder     // Catch:{ FormatException | NotFoundException -> 0x0044 }
            r0.<init>()     // Catch:{ FormatException | NotFoundException -> 0x0044 }
            com.google.zxing.common.DecoderResult r0 = r0.decode(r11)     // Catch:{ FormatException | NotFoundException -> 0x0044 }
            goto L_0x004c
        L_0x0044:
            r11 = move-exception
            if (r1 == 0) goto L_0x0048
            throw r1
        L_0x0048:
            if (r2 == 0) goto L_0x004b
            throw r2
        L_0x004b:
            throw r11
        L_0x004c:
            r7 = r3
            if (r13 == 0) goto L_0x0064
            com.google.zxing.DecodeHintType r11 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            java.lang.Object r11 = r13.get(r11)
            com.google.zxing.ResultPointCallback r11 = (com.google.zxing.ResultPointCallback) r11
            if (r11 == 0) goto L_0x0064
            int r13 = r7.length
        L_0x005a:
            if (r12 >= r13) goto L_0x0064
            r1 = r7[r12]
            r11.foundPossibleResultPoint(r1)
            int r12 = r12 + 1
            goto L_0x005a
        L_0x0064:
            com.google.zxing.Result r11 = new com.google.zxing.Result
            java.lang.String r4 = r0.getText()
            byte[] r5 = r0.getRawBytes()
            int r6 = r0.getNumBits()
            com.google.zxing.BarcodeFormat r8 = com.google.zxing.BarcodeFormat.AZTEC
            long r9 = java.lang.System.currentTimeMillis()
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.util.List r12 = r0.getByteSegments()
            if (r12 == 0) goto L_0x0087
            com.google.zxing.ResultMetadataType r13 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS
            r11.putMetadata(r13, r12)
        L_0x0087:
            java.lang.String r12 = r0.getECLevel()
            if (r12 == 0) goto L_0x0092
            com.google.zxing.ResultMetadataType r13 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r11.putMetadata(r13, r12)
        L_0x0092:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.AztecReader.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
    }

    public void reset() {
    }
}
