package org.acra;

import android.content.Context;
import android.support.v7.widget.ActivityChooserView;
import android.support.v7.widget.helper.ItemTouchHelper;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.util.Map;
import org.acra.collector.CrashReportData;

final class CrashReportPersister {
    private static final int CONTINUE = 3;
    private static final int IGNORE = 5;
    private static final int KEY_DONE = 4;
    private static final String LINE_SEPARATOR = "\n";
    private static final int NONE = 0;
    private static final int SLASH = 1;
    private static final int UNICODE = 2;
    private final Context context;

    CrashReportPersister(Context context2) {
        this.context = context2;
    }

    private void dumpString(StringBuilder sb, String str, boolean z) {
        int i;
        String str2;
        if (z || str.length() <= 0 || str.charAt(0) != ' ') {
            i = 0;
        } else {
            sb.append("\\ ");
            i = 1;
        }
        while (i < str.length()) {
            char charAt = str.charAt(i);
            switch (charAt) {
                case 9:
                    str2 = "\\t";
                    break;
                case 10:
                    str2 = "\\n";
                    break;
                case 12:
                    str2 = "\\f";
                    break;
                case 13:
                    str2 = "\\r";
                    break;
                default:
                    if ("\\#!=:".indexOf(charAt) >= 0 || (z && charAt == ' ')) {
                        sb.append('\\');
                    }
                    if (charAt < ' ' || charAt > '~') {
                        str2 = Integer.toHexString(charAt);
                        sb.append("\\u");
                        for (int i2 = 0; i2 < 4 - str2.length(); i2++) {
                            sb.append("0");
                        }
                        break;
                    } else {
                        sb.append(charAt);
                        continue;
                    }
                    break;
            }
            sb.append(str2);
            i++;
        }
    }

    private boolean isEbcdic(BufferedInputStream bufferedInputStream) {
        byte read;
        do {
            read = (byte) bufferedInputStream.read();
            if (read == -1 || read == 35 || read == 10 || read == 61) {
                return false;
            }
        } while (read != 21);
        return true;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0088, code lost:
        if (r14 < r8) goto L_0x008a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0140 A[Catch:{ all -> 0x01aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0158 A[Catch:{ all -> 0x01aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x015c A[Catch:{ all -> 0x01aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0163 A[Catch:{ all -> 0x01aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0166 A[Catch:{ all -> 0x01aa }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized org.acra.collector.CrashReportData load(java.io.Reader r19) {
        /*
            r18 = this;
            monitor-enter(r18)
            r1 = 40
            char[] r1 = new char[r1]     // Catch:{ all -> 0x01aa }
            org.acra.collector.CrashReportData r2 = new org.acra.collector.CrashReportData     // Catch:{ all -> 0x01aa }
            r2.<init>()     // Catch:{ all -> 0x01aa }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ all -> 0x01aa }
            r4 = 8192(0x2000, float:1.14794E-41)
            r5 = r19
            r3.<init>(r5, r4)     // Catch:{ all -> 0x01aa }
            r6 = 2
            r8 = 4
            r9 = 1
            r10 = -1
            r11 = 0
            r12 = r1
            r16 = r9
            r7 = r10
            r1 = r11
            r13 = r1
            r14 = r13
            r15 = r14
        L_0x0020:
            int r4 = r3.read()     // Catch:{ all -> 0x01aa }
            if (r4 != r10) goto L_0x0069
            if (r13 != r6) goto L_0x0032
            if (r14 > r8) goto L_0x0032
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x01aa }
            java.lang.String r2 = "luni.08"
            r1.<init>(r2)     // Catch:{ all -> 0x01aa }
            throw r1     // Catch:{ all -> 0x01aa }
        L_0x0032:
            if (r7 != r10) goto L_0x0037
            if (r1 <= 0) goto L_0x0037
            r7 = r1
        L_0x0037:
            if (r7 < 0) goto L_0x0064
            java.lang.String r3 = new java.lang.String     // Catch:{ all -> 0x01aa }
            r3.<init>(r12, r11, r1)     // Catch:{ all -> 0x01aa }
            java.lang.Class<org.acra.ReportField> r1 = org.acra.ReportField.class
            java.lang.String r4 = r3.substring(r11, r7)     // Catch:{ all -> 0x01aa }
            java.lang.Enum r1 = java.lang.Enum.valueOf(r1, r4)     // Catch:{ all -> 0x01aa }
            org.acra.ReportField r1 = (org.acra.ReportField) r1     // Catch:{ all -> 0x01aa }
            java.lang.String r3 = r3.substring(r7)     // Catch:{ all -> 0x01aa }
            if (r13 != r9) goto L_0x0061
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x01aa }
            r4.<init>()     // Catch:{ all -> 0x01aa }
            r4.append(r3)     // Catch:{ all -> 0x01aa }
            java.lang.String r3 = "\u0000"
            r4.append(r3)     // Catch:{ all -> 0x01aa }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x01aa }
        L_0x0061:
            r2.put(r1, r3)     // Catch:{ all -> 0x01aa }
        L_0x0064:
            org.acra.collector.CollectorUtil.safeClose(r19)     // Catch:{ all -> 0x01aa }
            monitor-exit(r18)
            return r2
        L_0x0069:
            char r4 = (char) r4
            int r10 = r12.length     // Catch:{ all -> 0x01aa }
            if (r1 != r10) goto L_0x0075
            int r10 = r12.length     // Catch:{ all -> 0x01aa }
            int r10 = r10 * r6
            char[] r10 = new char[r10]     // Catch:{ all -> 0x01aa }
            java.lang.System.arraycopy(r12, r11, r10, r11, r1)     // Catch:{ all -> 0x01aa }
            r12 = r10
        L_0x0075:
            r10 = 133(0x85, float:1.86E-43)
            r11 = 10
            if (r13 != r6) goto L_0x00ad
            r6 = 16
            int r6 = java.lang.Character.digit(r4, r6)     // Catch:{ all -> 0x01aa }
            if (r6 < 0) goto L_0x0090
            int r15 = r15 << 4
            int r15 = r15 + r6
            int r14 = r14 + 1
            if (r14 >= r8) goto L_0x008e
        L_0x008a:
            r6 = 2
        L_0x008b:
            r10 = -1
            r11 = 0
            goto L_0x0020
        L_0x008e:
            r6 = r15
            goto L_0x009a
        L_0x0090:
            if (r14 > r8) goto L_0x008e
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x01aa }
            java.lang.String r2 = "luni.09"
            r1.<init>(r2)     // Catch:{ all -> 0x01aa }
            throw r1     // Catch:{ all -> 0x01aa }
        L_0x009a:
            int r13 = r1 + 1
            char r8 = (char) r6     // Catch:{ all -> 0x01aa }
            r12[r1] = r8     // Catch:{ all -> 0x01aa }
            if (r4 == r11) goto L_0x00aa
            if (r4 == r10) goto L_0x00aa
            r15 = r6
            r1 = r13
            r6 = 2
            r8 = 4
            r10 = -1
            goto L_0x0122
        L_0x00aa:
            r15 = r6
            r1 = r13
            r13 = 0
        L_0x00ad:
            r6 = 13
            if (r13 != r9) goto L_0x00f3
            if (r4 == r11) goto L_0x00ec
            if (r4 == r6) goto L_0x00e5
            r8 = 98
            if (r4 == r8) goto L_0x00de
            r8 = 102(0x66, float:1.43E-43)
            if (r4 == r8) goto L_0x00db
            r8 = 110(0x6e, float:1.54E-43)
            if (r4 == r8) goto L_0x00d9
            r8 = 114(0x72, float:1.6E-43)
            if (r4 == r8) goto L_0x00d7
            if (r4 == r10) goto L_0x00ec
            switch(r4) {
                case 116: goto L_0x00d4;
                case 117: goto L_0x00cb;
                default: goto L_0x00ca;
            }     // Catch:{ all -> 0x01aa }
        L_0x00ca:
            goto L_0x00e0
        L_0x00cb:
            r6 = 2
            r8 = 4
            r10 = -1
            r11 = 0
            r13 = 2
            r14 = 0
            r15 = 0
            goto L_0x0020
        L_0x00d4:
            r4 = 9
            goto L_0x00e0
        L_0x00d7:
            r4 = r6
            goto L_0x00e0
        L_0x00d9:
            r4 = r11
            goto L_0x00e0
        L_0x00db:
            r4 = 12
            goto L_0x00e0
        L_0x00de:
            r4 = 8
        L_0x00e0:
            r6 = 5
        L_0x00e1:
            r8 = 4
            r11 = 0
            goto L_0x0161
        L_0x00e5:
            r6 = 2
            r8 = 4
            r10 = -1
            r11 = 0
            r13 = 3
            goto L_0x0020
        L_0x00ec:
            r6 = 2
            r8 = 4
            r10 = -1
            r11 = 0
            r13 = 5
            goto L_0x0020
        L_0x00f3:
            if (r4 == r11) goto L_0x0175
            if (r4 == r6) goto L_0x010e
            r8 = 33
            if (r4 == r8) goto L_0x0126
            r8 = 35
            if (r4 == r8) goto L_0x0126
            r6 = 58
            if (r4 == r6) goto L_0x011b
            r6 = 61
            if (r4 == r6) goto L_0x011b
            r6 = 92
            if (r4 == r6) goto L_0x0112
            if (r4 == r10) goto L_0x010e
            goto L_0x013a
        L_0x010e:
            r6 = 5
            r8 = 4
            goto L_0x0173
        L_0x0112:
            r4 = 4
            if (r13 != r4) goto L_0x0116
            r7 = r1
        L_0x0116:
            r13 = r9
        L_0x0117:
            r6 = 2
            r8 = 4
            goto L_0x008b
        L_0x011b:
            r8 = -1
            if (r7 != r8) goto L_0x013a
            r7 = r1
            r10 = r8
            r6 = 2
            r8 = 4
        L_0x0122:
            r11 = 0
            r13 = 0
            goto L_0x0020
        L_0x0126:
            r8 = -1
            if (r16 == 0) goto L_0x013a
        L_0x0129:
            int r4 = r3.read()     // Catch:{ all -> 0x01aa }
            if (r4 != r8) goto L_0x0130
            goto L_0x0117
        L_0x0130:
            char r4 = (char) r4     // Catch:{ all -> 0x01aa }
            if (r4 == r6) goto L_0x0117
            if (r4 == r11) goto L_0x0117
            if (r4 != r10) goto L_0x0138
            goto L_0x0117
        L_0x0138:
            r8 = -1
            goto L_0x0129
        L_0x013a:
            boolean r6 = java.lang.Character.isWhitespace(r4)     // Catch:{ all -> 0x01aa }
            if (r6 == 0) goto L_0x0158
            r6 = 3
            if (r13 != r6) goto L_0x0144
            r13 = 5
        L_0x0144:
            if (r1 == 0) goto L_0x0156
            if (r1 == r7) goto L_0x0156
            r6 = 5
            if (r13 != r6) goto L_0x014c
            goto L_0x0117
        L_0x014c:
            r8 = -1
            if (r7 != r8) goto L_0x0159
            r10 = r8
            r6 = 2
            r8 = 4
            r11 = 0
            r13 = 4
            goto L_0x0020
        L_0x0156:
            r6 = 5
            goto L_0x0117
        L_0x0158:
            r6 = 5
        L_0x0159:
            r11 = r13
            if (r11 == r6) goto L_0x00e1
            r8 = 3
            if (r11 != r8) goto L_0x0160
            goto L_0x00e1
        L_0x0160:
            r8 = 4
        L_0x0161:
            if (r11 != r8) goto L_0x0166
            r7 = r1
            r13 = 0
            goto L_0x0167
        L_0x0166:
            r13 = r11
        L_0x0167:
            int r10 = r1 + 1
            r12[r1] = r4     // Catch:{ all -> 0x01aa }
            r1 = r10
            r6 = 2
            r10 = -1
            r11 = 0
            r16 = 0
            goto L_0x0020
        L_0x0173:
            r4 = 3
            goto L_0x017d
        L_0x0175:
            r4 = 3
            r6 = 5
            r8 = 4
            if (r13 != r4) goto L_0x017d
            r13 = r6
            goto L_0x008a
        L_0x017d:
            if (r1 > 0) goto L_0x0187
            if (r1 != 0) goto L_0x0184
            if (r7 != 0) goto L_0x0184
            goto L_0x0187
        L_0x0184:
            r10 = -1
            r13 = 0
            goto L_0x01a2
        L_0x0187:
            r10 = -1
            if (r7 != r10) goto L_0x018b
            r7 = r1
        L_0x018b:
            java.lang.String r11 = new java.lang.String     // Catch:{ all -> 0x01aa }
            r13 = 0
            r11.<init>(r12, r13, r1)     // Catch:{ all -> 0x01aa }
            java.lang.Class<org.acra.ReportField> r1 = org.acra.ReportField.class
            java.lang.String r4 = r11.substring(r13, r7)     // Catch:{ all -> 0x01aa }
            java.lang.Enum r1 = java.lang.Enum.valueOf(r1, r4)     // Catch:{ all -> 0x01aa }
            java.lang.String r4 = r11.substring(r7)     // Catch:{ all -> 0x01aa }
            r2.put(r1, r4)     // Catch:{ all -> 0x01aa }
        L_0x01a2:
            r16 = r9
            r7 = r10
            r1 = r13
            r11 = r1
            r6 = 2
            goto L_0x0020
        L_0x01aa:
            r0 = move-exception
            r1 = r0
            monitor-exit(r18)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.acra.CrashReportPersister.load(java.io.Reader):org.acra.collector.CrashReportData");
    }

    public CrashReportData load(String str) {
        FileInputStream openFileInput = this.context.openFileInput(str);
        if (openFileInput == null) {
            throw new IllegalArgumentException("Invalid crash report fileName : " + str);
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(openFileInput, 8192);
            bufferedInputStream.mark(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            boolean isEbcdic = isEbcdic(bufferedInputStream);
            bufferedInputStream.reset();
            if (!isEbcdic) {
                return load((Reader) new InputStreamReader(bufferedInputStream, "ISO8859-1"));
            }
            CrashReportData load = load((Reader) new InputStreamReader(bufferedInputStream));
            openFileInput.close();
            return load;
        } finally {
            openFileInput.close();
        }
    }

    public void store(CrashReportData crashReportData, String str) {
        FileOutputStream openFileOutput = this.context.openFileOutput(str, 0);
        try {
            StringBuilder sb = new StringBuilder(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(openFileOutput, "ISO8859_1");
            for (Map.Entry entry : crashReportData.entrySet()) {
                dumpString(sb, ((ReportField) entry.getKey()).toString(), true);
                sb.append('=');
                dumpString(sb, (String) entry.getValue(), false);
                sb.append(LINE_SEPARATOR);
                outputStreamWriter.write(sb.toString());
                sb.setLength(0);
            }
            outputStreamWriter.flush();
        } finally {
            openFileOutput.close();
        }
    }
}
