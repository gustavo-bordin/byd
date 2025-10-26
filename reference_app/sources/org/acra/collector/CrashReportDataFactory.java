package org.acra.collector;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.format.Time;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.acra.ACRA;
import org.acra.ACRAConfiguration;
import org.acra.ACRAConstants;
import org.acra.ReportField;

public final class CrashReportDataFactory {
    private final Time appStartDate;
    private final Context context;
    private final Map<String, String> customParameters = new LinkedHashMap();
    private final String initialConfiguration;
    private final SharedPreferences prefs;

    public CrashReportDataFactory(Context context2, SharedPreferences sharedPreferences, Time time, String str) {
        this.context = context2;
        this.prefs = sharedPreferences;
        this.appStartDate = time;
        this.initialConfiguration = str;
    }

    private String createCustomInfoString(Map<String, String> map) {
        Map<String, String> map2 = this.customParameters;
        if (map != null) {
            HashMap hashMap = new HashMap(map2);
            hashMap.putAll(map);
            map2 = hashMap;
        }
        StringBuilder sb = new StringBuilder();
        for (String next : map2.keySet()) {
            String str = map2.get(next);
            sb.append(next);
            sb.append(" = ");
            if (str != null) {
                str = str.replaceAll("\n", "\\\\n");
            }
            sb.append(str);
            sb.append("\n");
        }
        return sb.toString();
    }

    private Class<?> getBuildConfigClass() {
        Class<?> buildConfigClass = ACRA.getConfig().buildConfigClass();
        if (buildConfigClass != null && !buildConfigClass.equals(Object.class)) {
            return buildConfigClass;
        }
        String str = this.context.getClass().getPackage().getName() + ".BuildConfig";
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            Log.e(ACRA.LOG_TAG, "Not adding buildConfig to log. Class Not found : " + str + ". Please configure 'buildConfigClass' in your ACRA config");
            throw e;
        }
    }

    private List<ReportField> getReportFields() {
        ACRAConfiguration config = ACRA.getConfig();
        ReportField[] customReportContent = config.customReportContent();
        if (customReportContent.length != 0) {
            Log.d(ACRA.LOG_TAG, "Using custom Report Fields");
        } else if (config.mailTo() == null || "".equals(config.mailTo())) {
            Log.d(ACRA.LOG_TAG, "Using default Report Fields");
            customReportContent = ACRAConstants.DEFAULT_REPORT_FIELDS;
        } else {
            Log.d(ACRA.LOG_TAG, "Using default Mail Report Fields");
            customReportContent = ACRAConstants.DEFAULT_MAIL_REPORT_FIELDS;
        }
        return Arrays.asList(customReportContent);
    }

    private String getStackTrace(String str, Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        if (str != null && !str.isEmpty()) {
            printWriter.println(str);
        }
        while (th != null) {
            th.printStackTrace(printWriter);
            th = th.getCause();
        }
        String obj = stringWriter.toString();
        printWriter.close();
        return obj;
    }

    private String getStackTraceHash(Throwable th) {
        StringBuilder sb = new StringBuilder();
        while (th != null) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                sb.append(stackTraceElement.getClassName());
                sb.append(stackTraceElement.getMethodName());
            }
            th = th.getCause();
        }
        return Integer.toHexString(sb.toString().hashCode());
    }

    public void clearCustomData() {
        this.customParameters.clear();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(70:1|2|(1:4)|5|(1:7)|8|(1:10)|11|(1:13)|14|(1:16)|17|(1:19)|20|(1:24)|25|(1:27)|28|(1:30)|31|(1:33)|34|(1:36)|37|(1:39)|40|(1:42)|43|(1:45)|46|(1:48)|49|(1:51)|52|(1:54)|55|(1:57)|58|(1:60)|61|(2:63|64)|65|66|(1:68)|69|(1:71)|72|(1:74)|75|(1:77)|78|(1:80)|81|(1:83)|84|(1:86)|87|(4:89|(1:91)|92|(3:94|(1:96)(1:97)|98))(1:99)|100|(1:108)|109|(1:127)(8:115|(1:117)|118|(1:120)|121|(1:123)|124|(1:126))|128|(2:130|131)|135|(1:137)|138|(1:140)|141|(2:143|144)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x019e */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x02a7 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0302 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0311 A[SYNTHETIC, Splitter:B:130:0x0311] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0354 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0365 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0376 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01a6 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01bd A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01d0 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01e3 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01f6 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0209 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x021c A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0234 A[Catch:{ RuntimeException -> 0x0380 }] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x025e A[Catch:{ RuntimeException -> 0x0380 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.acra.collector.CrashReportData createCrashData(java.lang.String r5, java.lang.Throwable r6, java.util.Map<java.lang.String, java.lang.String> r7, boolean r8, java.lang.Thread r9) {
        /*
            r4 = this;
            org.acra.collector.CrashReportData r0 = new org.acra.collector.CrashReportData
            r0.<init>()
            java.util.List r1 = r4.getReportFields()     // Catch:{ RuntimeException -> 0x0380 }
            org.acra.ReportField r2 = org.acra.ReportField.STACK_TRACE     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r5 = r4.getStackTrace(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r2, r5)     // Catch:{ RuntimeException -> 0x0380 }
            org.acra.ReportField r5 = org.acra.ReportField.USER_APP_START_DATE     // Catch:{ RuntimeException -> 0x0380 }
            android.text.format.Time r2 = r4.appStartDate     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r2 = org.acra.util.ReportUtils.getTimeString(r2)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r2)     // Catch:{ RuntimeException -> 0x0380 }
            if (r8 == 0) goto L_0x0026
            org.acra.ReportField r5 = org.acra.ReportField.IS_SILENT     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = "true"
            r0.put(r5, r8)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0026:
            org.acra.ReportField r5 = org.acra.ReportField.STACK_TRACE_HASH     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0037
            org.acra.ReportField r5 = org.acra.ReportField.STACK_TRACE_HASH     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = r4.getStackTraceHash(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r8)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0037:
            org.acra.ReportField r5 = org.acra.ReportField.REPORT_ID     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x004c
            org.acra.ReportField r5 = org.acra.ReportField.REPORT_ID     // Catch:{ RuntimeException -> 0x0380 }
            java.util.UUID r8 = java.util.UUID.randomUUID()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = r8.toString()     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r8)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x004c:
            org.acra.ReportField r5 = org.acra.ReportField.INSTALLATION_ID     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x005f
            org.acra.ReportField r5 = org.acra.ReportField.INSTALLATION_ID     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r8 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = org.acra.util.Installation.id(r8)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r8)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x005f:
            org.acra.ReportField r5 = org.acra.ReportField.INITIAL_CONFIGURATION     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x006e
            org.acra.ReportField r5 = org.acra.ReportField.INITIAL_CONFIGURATION     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = r4.initialConfiguration     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r8)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x006e:
            org.acra.ReportField r5 = org.acra.ReportField.CRASH_CONFIGURATION     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0081
            org.acra.ReportField r5 = org.acra.ReportField.CRASH_CONFIGURATION     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r8 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = org.acra.collector.ConfigurationCollector.collectConfiguration(r8)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r8)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0081:
            boolean r5 = r6 instanceof java.lang.OutOfMemoryError     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 != 0) goto L_0x0096
            org.acra.ReportField r5 = org.acra.ReportField.DUMPSYS_MEMINFO     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0096
            org.acra.ReportField r5 = org.acra.ReportField.DUMPSYS_MEMINFO     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.DumpSysCollector.collectMemInfo()     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0096:
            org.acra.ReportField r5 = org.acra.ReportField.PACKAGE_NAME     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x00a9
            org.acra.ReportField r5 = org.acra.ReportField.PACKAGE_NAME     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = r6.getPackageName()     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x00a9:
            org.acra.ReportField r5 = org.acra.ReportField.BUILD     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x00d3
            org.acra.ReportField r5 = org.acra.ReportField.BUILD     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0380 }
            r6.<init>()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.Class<android.os.Build> r8 = android.os.Build.class
            java.lang.String r8 = org.acra.collector.ReflectionCollector.collectConstants(r8)     // Catch:{ RuntimeException -> 0x0380 }
            r6.append(r8)     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.Class<android.os.Build$VERSION> r8 = android.os.Build.VERSION.class
            java.lang.String r2 = "VERSION"
            java.lang.String r8 = org.acra.collector.ReflectionCollector.collectConstants(r8, r2)     // Catch:{ RuntimeException -> 0x0380 }
            r6.append(r8)     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = r6.toString()     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x00d3:
            org.acra.ReportField r5 = org.acra.ReportField.PHONE_MODEL     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x00e2
            org.acra.ReportField r5 = org.acra.ReportField.PHONE_MODEL     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = android.os.Build.MODEL     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x00e2:
            org.acra.ReportField r5 = org.acra.ReportField.ANDROID_VERSION     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x00f1
            org.acra.ReportField r5 = org.acra.ReportField.ANDROID_VERSION     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = android.os.Build.VERSION.RELEASE     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x00f1:
            org.acra.ReportField r5 = org.acra.ReportField.BRAND     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0100
            org.acra.ReportField r5 = org.acra.ReportField.BRAND     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = android.os.Build.BRAND     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0100:
            org.acra.ReportField r5 = org.acra.ReportField.PRODUCT     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x010f
            org.acra.ReportField r5 = org.acra.ReportField.PRODUCT     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = android.os.Build.PRODUCT     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x010f:
            org.acra.ReportField r5 = org.acra.ReportField.TOTAL_MEM_SIZE     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0124
            org.acra.ReportField r5 = org.acra.ReportField.TOTAL_MEM_SIZE     // Catch:{ RuntimeException -> 0x0380 }
            long r2 = org.acra.util.ReportUtils.getTotalInternalMemorySize()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = java.lang.Long.toString(r2)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0124:
            org.acra.ReportField r5 = org.acra.ReportField.AVAILABLE_MEM_SIZE     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0139
            org.acra.ReportField r5 = org.acra.ReportField.AVAILABLE_MEM_SIZE     // Catch:{ RuntimeException -> 0x0380 }
            long r2 = org.acra.util.ReportUtils.getAvailableInternalMemorySize()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = java.lang.Long.toString(r2)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0139:
            org.acra.ReportField r5 = org.acra.ReportField.FILE_PATH     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x014c
            org.acra.ReportField r5 = org.acra.ReportField.FILE_PATH     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.util.ReportUtils.getApplicationFilePath(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x014c:
            org.acra.ReportField r5 = org.acra.ReportField.DISPLAY     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x015f
            org.acra.ReportField r5 = org.acra.ReportField.DISPLAY     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.DisplayManagerCollector.collectDisplays(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x015f:
            org.acra.ReportField r5 = org.acra.ReportField.USER_CRASH_DATE     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0178
            android.text.format.Time r5 = new android.text.format.Time     // Catch:{ RuntimeException -> 0x0380 }
            r5.<init>()     // Catch:{ RuntimeException -> 0x0380 }
            r5.setToNow()     // Catch:{ RuntimeException -> 0x0380 }
            org.acra.ReportField r6 = org.acra.ReportField.USER_CRASH_DATE     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r5 = org.acra.util.ReportUtils.getTimeString(r5)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r6, r5)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0178:
            org.acra.ReportField r5 = org.acra.ReportField.CUSTOM_DATA     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0189
            org.acra.ReportField r5 = org.acra.ReportField.CUSTOM_DATA     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = r4.createCustomInfoString(r7)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0189:
            org.acra.ReportField r5 = org.acra.ReportField.BUILD_CONFIG     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x019e
            java.lang.Class r5 = r4.getBuildConfigClass()     // Catch:{ ClassNotFoundException -> 0x019e }
            org.acra.ReportField r6 = org.acra.ReportField.BUILD_CONFIG     // Catch:{ ClassNotFoundException -> 0x019e }
            java.lang.String r5 = org.acra.collector.ReflectionCollector.collectConstants(r5)     // Catch:{ ClassNotFoundException -> 0x019e }
            r0.put(r6, r5)     // Catch:{ ClassNotFoundException -> 0x019e }
        L_0x019e:
            org.acra.ReportField r5 = org.acra.ReportField.USER_EMAIL     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x01b5
            org.acra.ReportField r5 = org.acra.ReportField.USER_EMAIL     // Catch:{ RuntimeException -> 0x0380 }
            android.content.SharedPreferences r6 = r4.prefs     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r7 = "acra.user.email"
            java.lang.String r8 = "N/A"
            java.lang.String r6 = r6.getString(r7, r8)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x01b5:
            org.acra.ReportField r5 = org.acra.ReportField.DEVICE_FEATURES     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x01c8
            org.acra.ReportField r5 = org.acra.ReportField.DEVICE_FEATURES     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.DeviceFeaturesCollector.getFeatures(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x01c8:
            org.acra.ReportField r5 = org.acra.ReportField.ENVIRONMENT     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x01db
            org.acra.ReportField r5 = org.acra.ReportField.ENVIRONMENT     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.Class<android.os.Environment> r6 = android.os.Environment.class
            java.lang.String r6 = org.acra.collector.ReflectionCollector.collectStaticGettersResults(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x01db:
            org.acra.ReportField r5 = org.acra.ReportField.SETTINGS_SYSTEM     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x01ee
            org.acra.ReportField r5 = org.acra.ReportField.SETTINGS_SYSTEM     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.SettingsCollector.collectSystemSettings(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x01ee:
            org.acra.ReportField r5 = org.acra.ReportField.SETTINGS_SECURE     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0201
            org.acra.ReportField r5 = org.acra.ReportField.SETTINGS_SECURE     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.SettingsCollector.collectSecureSettings(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0201:
            org.acra.ReportField r5 = org.acra.ReportField.SETTINGS_GLOBAL     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0214
            org.acra.ReportField r5 = org.acra.ReportField.SETTINGS_GLOBAL     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.SettingsCollector.collectGlobalSettings(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0214:
            org.acra.ReportField r5 = org.acra.ReportField.SHARED_PREFERENCES     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0227
            org.acra.ReportField r5 = org.acra.ReportField.SHARED_PREFERENCES     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.SharedPreferencesCollector.collect(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0227:
            org.acra.util.PackageManagerWrapper r5 = new org.acra.util.PackageManagerWrapper     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            r5.<init>(r6)     // Catch:{ RuntimeException -> 0x0380 }
            android.content.pm.PackageInfo r6 = r5.getPackageInfo()     // Catch:{ RuntimeException -> 0x0380 }
            if (r6 == 0) goto L_0x025e
            org.acra.ReportField r7 = org.acra.ReportField.APP_VERSION_CODE     // Catch:{ RuntimeException -> 0x0380 }
            boolean r7 = r1.contains(r7)     // Catch:{ RuntimeException -> 0x0380 }
            if (r7 == 0) goto L_0x0247
            org.acra.ReportField r7 = org.acra.ReportField.APP_VERSION_CODE     // Catch:{ RuntimeException -> 0x0380 }
            int r8 = r6.versionCode     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = java.lang.Integer.toString(r8)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r7, r8)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0247:
            org.acra.ReportField r7 = org.acra.ReportField.APP_VERSION_NAME     // Catch:{ RuntimeException -> 0x0380 }
            boolean r7 = r1.contains(r7)     // Catch:{ RuntimeException -> 0x0380 }
            if (r7 == 0) goto L_0x0265
            org.acra.ReportField r7 = org.acra.ReportField.APP_VERSION_NAME     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = r6.versionName     // Catch:{ RuntimeException -> 0x0380 }
            if (r8 == 0) goto L_0x0258
            java.lang.String r6 = r6.versionName     // Catch:{ RuntimeException -> 0x0380 }
            goto L_0x025a
        L_0x0258:
            java.lang.String r6 = "not set"
        L_0x025a:
            r0.put(r7, r6)     // Catch:{ RuntimeException -> 0x0380 }
            goto L_0x0265
        L_0x025e:
            org.acra.ReportField r6 = org.acra.ReportField.APP_VERSION_NAME     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r7 = "Package info unavailable"
            r0.put(r6, r7)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0265:
            org.acra.ReportField r6 = org.acra.ReportField.DEVICE_ID     // Catch:{ RuntimeException -> 0x0380 }
            boolean r6 = r1.contains(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r7 = 1
            if (r6 == 0) goto L_0x028d
            android.content.SharedPreferences r6 = r4.prefs     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = "acra.deviceid.enable"
            boolean r6 = r6.getBoolean(r8, r7)     // Catch:{ RuntimeException -> 0x0380 }
            if (r6 == 0) goto L_0x028d
            java.lang.String r6 = "android.permission.READ_PHONE_STATE"
            boolean r6 = r5.hasPermission(r6)     // Catch:{ RuntimeException -> 0x0380 }
            if (r6 == 0) goto L_0x028d
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.util.ReportUtils.getDeviceId(r6)     // Catch:{ RuntimeException -> 0x0380 }
            if (r6 == 0) goto L_0x028d
            org.acra.ReportField r8 = org.acra.ReportField.DEVICE_ID     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r8, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x028d:
            android.content.SharedPreferences r6 = r4.prefs     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r8 = "acra.syslog.enable"
            boolean r6 = r6.getBoolean(r8, r7)     // Catch:{ RuntimeException -> 0x0380 }
            if (r6 == 0) goto L_0x029f
            java.lang.String r6 = "android.permission.READ_LOGS"
            boolean r5 = r5.hasPermission(r6)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 != 0) goto L_0x02a7
        L_0x029f:
            int r5 = org.acra.collector.Compatibility.getAPILevel()     // Catch:{ RuntimeException -> 0x0380 }
            r6 = 16
            if (r5 < r6) goto L_0x0302
        L_0x02a7:
            java.lang.String r5 = org.acra.ACRA.LOG_TAG     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = "READ_LOGS granted! ACRA can include LogCat and DropBox data."
            android.util.Log.i(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
            org.acra.ReportField r5 = org.acra.ReportField.LOGCAT     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x02c0
            org.acra.ReportField r5 = org.acra.ReportField.LOGCAT     // Catch:{ RuntimeException -> 0x0380 }
            r6 = 0
            java.lang.String r6 = org.acra.collector.LogCatCollector.collectLogCat(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x02c0:
            org.acra.ReportField r5 = org.acra.ReportField.EVENTSLOG     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x02d3
            org.acra.ReportField r5 = org.acra.ReportField.EVENTSLOG     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = "events"
            java.lang.String r6 = org.acra.collector.LogCatCollector.collectLogCat(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x02d3:
            org.acra.ReportField r5 = org.acra.ReportField.RADIOLOG     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x02e6
            org.acra.ReportField r5 = org.acra.ReportField.RADIOLOG     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = "radio"
            java.lang.String r6 = org.acra.collector.LogCatCollector.collectLogCat(r6)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x02e6:
            org.acra.ReportField r5 = org.acra.ReportField.DROPBOX     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x0309
            org.acra.ReportField r5 = org.acra.ReportField.DROPBOX     // Catch:{ RuntimeException -> 0x0380 }
            android.content.Context r6 = r4.context     // Catch:{ RuntimeException -> 0x0380 }
            org.acra.ACRAConfiguration r7 = org.acra.ACRA.getConfig()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String[] r7 = r7.additionalDropBoxTags()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = org.acra.collector.DropBoxCollector.read(r6, r7)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
            goto L_0x0309
        L_0x0302:
            java.lang.String r5 = org.acra.ACRA.LOG_TAG     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = "READ_LOGS not allowed. ACRA will not include LogCat and DropBox data."
            android.util.Log.i(r5, r6)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x0309:
            org.acra.ReportField r5 = org.acra.ReportField.APPLICATION_LOG     // Catch:{ RuntimeException -> 0x0380 }
            boolean r5 = r1.contains(r5)     // Catch:{ RuntimeException -> 0x0380 }
            if (r5 == 0) goto L_0x034c
            android.content.Context r4 = r4.context     // Catch:{ IOException -> 0x032d }
            org.acra.ACRAConfiguration r5 = org.acra.ACRA.getConfig()     // Catch:{ IOException -> 0x032d }
            java.lang.String r5 = r5.applicationLogFile()     // Catch:{ IOException -> 0x032d }
            org.acra.ACRAConfiguration r6 = org.acra.ACRA.getConfig()     // Catch:{ IOException -> 0x032d }
            int r6 = r6.applicationLogFileLines()     // Catch:{ IOException -> 0x032d }
            java.lang.String r4 = org.acra.collector.LogFileCollector.collectLogFile(r4, r5, r6)     // Catch:{ IOException -> 0x032d }
            org.acra.ReportField r5 = org.acra.ReportField.APPLICATION_LOG     // Catch:{ IOException -> 0x032d }
            r0.put(r5, r4)     // Catch:{ IOException -> 0x032d }
            goto L_0x034c
        L_0x032d:
            r4 = move-exception
            java.lang.String r5 = org.acra.ACRA.LOG_TAG     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0380 }
            r6.<init>()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r7 = "Error while reading application log file "
            r6.append(r7)     // Catch:{ RuntimeException -> 0x0380 }
            org.acra.ACRAConfiguration r7 = org.acra.ACRA.getConfig()     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r7 = r7.applicationLogFile()     // Catch:{ RuntimeException -> 0x0380 }
            r6.append(r7)     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r6 = r6.toString()     // Catch:{ RuntimeException -> 0x0380 }
            android.util.Log.e(r5, r6, r4)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x034c:
            org.acra.ReportField r4 = org.acra.ReportField.MEDIA_CODEC_LIST     // Catch:{ RuntimeException -> 0x0380 }
            boolean r4 = r1.contains(r4)     // Catch:{ RuntimeException -> 0x0380 }
            if (r4 == 0) goto L_0x035d
            org.acra.ReportField r4 = org.acra.ReportField.MEDIA_CODEC_LIST     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r5 = org.acra.collector.MediaCodecListCollector.collecMediaCodecList()     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r4, r5)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x035d:
            org.acra.ReportField r4 = org.acra.ReportField.THREAD_DETAILS     // Catch:{ RuntimeException -> 0x0380 }
            boolean r4 = r1.contains(r4)     // Catch:{ RuntimeException -> 0x0380 }
            if (r4 == 0) goto L_0x036e
            org.acra.ReportField r4 = org.acra.ReportField.THREAD_DETAILS     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r5 = org.acra.collector.ThreadCollector.collect(r9)     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r4, r5)     // Catch:{ RuntimeException -> 0x0380 }
        L_0x036e:
            org.acra.ReportField r4 = org.acra.ReportField.USER_IP     // Catch:{ RuntimeException -> 0x0380 }
            boolean r4 = r1.contains(r4)     // Catch:{ RuntimeException -> 0x0380 }
            if (r4 == 0) goto L_0x0388
            org.acra.ReportField r4 = org.acra.ReportField.USER_IP     // Catch:{ RuntimeException -> 0x0380 }
            java.lang.String r5 = org.acra.util.ReportUtils.getLocalIpAddress()     // Catch:{ RuntimeException -> 0x0380 }
            r0.put(r4, r5)     // Catch:{ RuntimeException -> 0x0380 }
            return r0
        L_0x0380:
            r4 = move-exception
            java.lang.String r5 = org.acra.ACRA.LOG_TAG
            java.lang.String r6 = "Error while retrieving crash data"
            android.util.Log.e(r5, r6, r4)
        L_0x0388:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.acra.collector.CrashReportDataFactory.createCrashData(java.lang.String, java.lang.Throwable, java.util.Map, boolean, java.lang.Thread):org.acra.collector.CrashReportData");
    }

    public String getCustomData(String str) {
        return this.customParameters.get(str);
    }

    public String putCustomData(String str, String str2) {
        return this.customParameters.put(str, str2);
    }

    public String removeCustomData(String str) {
        return this.customParameters.remove(str);
    }
}
