package org.acra.sender;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.acra.ACRA;
import org.acra.ACRAConfiguration;
import org.acra.ACRAConstants;
import org.acra.ReportField;
import org.acra.collector.CrashReportData;
import org.acra.util.HttpRequest;
import org.acra.util.JSONReportBuilder;

public class HttpSender implements ReportSender {
    private final Uri mFormUri;
    private final Map<ReportField, String> mMapping;
    private final Method mMethod;
    private String mPassword;
    private final Type mType;
    private String mUsername;

    /* renamed from: org.acra.sender.HttpSender$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$acra$sender$HttpSender$Type = new int[Type.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|(2:5|6)|7|9|10|11|12|14) */
        /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0032 */
        static {
            /*
                org.acra.sender.HttpSender$Method[] r0 = org.acra.sender.HttpSender.Method.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$org$acra$sender$HttpSender$Method = r0
                r0 = 1
                int[] r1 = $SwitchMap$org$acra$sender$HttpSender$Method     // Catch:{ NoSuchFieldError -> 0x0014 }
                org.acra.sender.HttpSender$Method r2 = org.acra.sender.HttpSender.Method.POST     // Catch:{ NoSuchFieldError -> 0x0014 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0014 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0014 }
            L_0x0014:
                r1 = 2
                int[] r2 = $SwitchMap$org$acra$sender$HttpSender$Method     // Catch:{ NoSuchFieldError -> 0x001f }
                org.acra.sender.HttpSender$Method r3 = org.acra.sender.HttpSender.Method.PUT     // Catch:{ NoSuchFieldError -> 0x001f }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001f }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x001f }
            L_0x001f:
                org.acra.sender.HttpSender$Type[] r2 = org.acra.sender.HttpSender.Type.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                $SwitchMap$org$acra$sender$HttpSender$Type = r2
                int[] r2 = $SwitchMap$org$acra$sender$HttpSender$Type     // Catch:{ NoSuchFieldError -> 0x0032 }
                org.acra.sender.HttpSender$Type r3 = org.acra.sender.HttpSender.Type.JSON     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                int[] r0 = $SwitchMap$org$acra$sender$HttpSender$Type     // Catch:{ NoSuchFieldError -> 0x003c }
                org.acra.sender.HttpSender$Type r2 = org.acra.sender.HttpSender.Type.FORM     // Catch:{ NoSuchFieldError -> 0x003c }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x003c }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x003c }
            L_0x003c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.acra.sender.HttpSender.AnonymousClass1.<clinit>():void");
        }
    }

    public enum Method {
        POST,
        PUT
    }

    public enum Type {
        FORM {
            public String getContentType() {
                return "application/x-www-form-urlencoded";
            }
        },
        JSON {
            public String getContentType() {
                return "application/json";
            }
        };

        public abstract String getContentType();
    }

    public HttpSender(Method method, Type type, String str, Map<ReportField, String> map) {
        this.mMethod = method;
        this.mFormUri = Uri.parse(str);
        this.mMapping = map;
        this.mType = type;
        this.mUsername = null;
        this.mPassword = null;
    }

    public HttpSender(Method method, Type type, Map<ReportField, String> map) {
        this.mMethod = method;
        this.mFormUri = null;
        this.mMapping = map;
        this.mType = type;
        this.mUsername = null;
        this.mPassword = null;
    }

    private Map<String, String> remap(Map<ReportField, String> map) {
        ReportField[] customReportContent = ACRA.getConfig().customReportContent();
        if (customReportContent.length == 0) {
            customReportContent = ACRAConstants.DEFAULT_REPORT_FIELDS;
        }
        HashMap hashMap = new HashMap(map.size());
        for (ReportField reportField : customReportContent) {
            hashMap.put((this.mMapping == null || this.mMapping.get(reportField) == null) ? reportField.toString() : this.mMapping.get(reportField), map.get(reportField));
        }
        return hashMap;
    }

    public void send(Context context, CrashReportData crashReportData) {
        URL url;
        try {
            URL url2 = this.mFormUri == null ? new URL(ACRA.getConfig().formUri()) : new URL(this.mFormUri.toString());
            String str = ACRA.LOG_TAG;
            Log.d(str, "Connect to " + url2.toString());
            String str2 = null;
            String formUriBasicAuthLogin = this.mUsername != null ? this.mUsername : ACRAConfiguration.isNull(ACRA.getConfig().formUriBasicAuthLogin()) ? null : ACRA.getConfig().formUriBasicAuthLogin();
            if (this.mPassword != null) {
                str2 = this.mPassword;
            } else if (!ACRAConfiguration.isNull(ACRA.getConfig().formUriBasicAuthPassword())) {
                str2 = ACRA.getConfig().formUriBasicAuthPassword();
            }
            HttpRequest httpRequest = new HttpRequest();
            httpRequest.setConnectionTimeOut(ACRA.getConfig().connectionTimeout());
            httpRequest.setSocketTimeOut(ACRA.getConfig().socketTimeout());
            httpRequest.setMaxNrRetries(ACRA.getConfig().maxNumberOfRequestRetries());
            httpRequest.setLogin(formUriBasicAuthLogin);
            httpRequest.setPassword(str2);
            httpRequest.setHeaders(ACRA.getConfig().getHttpHeaders());
            String paramsAsFormString = AnonymousClass1.$SwitchMap$org$acra$sender$HttpSender$Type[this.mType.ordinal()] != 1 ? HttpRequest.getParamsAsFormString(remap(crashReportData)) : crashReportData.toJSON().toString();
            switch (this.mMethod) {
                case POST:
                    url = url2;
                    break;
                case PUT:
                    url = new URL(url2.toString() + '/' + crashReportData.getProperty(ReportField.REPORT_ID));
                    break;
                default:
                    throw new UnsupportedOperationException("Unknown method: " + this.mMethod.name());
            }
            httpRequest.send(context, url, this.mMethod, paramsAsFormString, this.mType);
        } catch (IOException e) {
            throw new ReportSenderException("Error while sending " + ACRA.getConfig().reportType() + " report via Http " + this.mMethod.name(), e);
        } catch (JSONReportBuilder.JSONReportException e2) {
            throw new ReportSenderException("Error while sending " + ACRA.getConfig().reportType() + " report via Http " + this.mMethod.name(), e2);
        }
    }

    public void setBasicAuth(String str, String str2) {
        this.mUsername = str;
        this.mPassword = str2;
    }
}
