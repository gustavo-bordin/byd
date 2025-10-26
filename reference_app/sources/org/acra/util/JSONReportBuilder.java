package org.acra.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;
import org.acra.ACRA;
import org.acra.ReportField;
import org.acra.collector.CollectorUtil;
import org.acra.collector.CrashReportData;
import org.acra.log.ACRALog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class JSONReportBuilder {

    public static class JSONReportException extends Exception {
        private static final long serialVersionUID = -694684023635442219L;

        public JSONReportException(String str, Throwable th) {
            super(str, th);
        }
    }

    private static void addJSONFromProperty(JSONObject jSONObject, String str) {
        int indexOf = str.indexOf(61);
        if (indexOf > 0) {
            String trim = str.substring(0, indexOf).trim();
            Object guessType = guessType(str.substring(indexOf + 1).trim());
            if (guessType instanceof String) {
                guessType = ((String) guessType).replaceAll("\\\\n", "\n");
            }
            String[] split = trim.split("\\.");
            if (split.length > 1) {
                addJSONSubTree(jSONObject, split, guessType);
            } else {
                jSONObject.accumulate(trim, guessType);
            }
        } else {
            jSONObject.put(str.trim(), true);
        }
    }

    private static void addJSONSubTree(JSONObject jSONObject, String[] strArr, Object obj) {
        JSONObject jSONObject2 = jSONObject;
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (i < strArr.length - 1) {
                JSONObject jSONObject3 = null;
                if (jSONObject2.isNull(str)) {
                    jSONObject3 = new JSONObject();
                    jSONObject2.accumulate(str, jSONObject3);
                } else {
                    Object obj2 = jSONObject2.get(str);
                    if (obj2 instanceof JSONObject) {
                        jSONObject3 = jSONObject2.getJSONObject(str);
                    } else if (obj2 instanceof JSONArray) {
                        JSONArray jSONArray = jSONObject2.getJSONArray(str);
                        int i2 = 0;
                        while (i2 < jSONArray.length() && (jSONObject3 = jSONArray.optJSONObject(i2)) == null) {
                            i2++;
                        }
                    }
                    if (jSONObject3 == null) {
                        ACRA.log.e(ACRA.LOG_TAG, "Unknown json subtree type, see issue #186");
                        return;
                    }
                }
                jSONObject2 = jSONObject3;
            } else {
                jSONObject2.accumulate(str, obj);
            }
        }
    }

    public static JSONObject buildJSONReport(CrashReportData crashReportData) {
        JSONObject jSONObject = new JSONObject();
        BufferedReader bufferedReader = null;
        for (ReportField reportField : crashReportData.keySet()) {
            try {
                if (reportField.containsKeyValuePairs()) {
                    JSONObject jSONObject2 = new JSONObject();
                    BufferedReader bufferedReader2 = new BufferedReader(new StringReader(crashReportData.getProperty(reportField)), 1024);
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            addJSONFromProperty(jSONObject2, readLine);
                        } catch (IOException e) {
                            try {
                                ACRALog aCRALog = ACRA.log;
                                String str = ACRA.LOG_TAG;
                                aCRALog.e(str, "Error while converting " + reportField.name() + " to JSON.", e);
                            } catch (JSONException e2) {
                                e = e2;
                                bufferedReader = bufferedReader2;
                                try {
                                    throw new JSONReportException("Could not create JSON object for key " + reportField, e);
                                } catch (Throwable th) {
                                    th = th;
                                    CollectorUtil.safeClose(bufferedReader);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = bufferedReader2;
                                CollectorUtil.safeClose(bufferedReader);
                                throw th;
                            }
                        }
                    }
                    jSONObject.accumulate(reportField.name(), jSONObject2);
                    bufferedReader = bufferedReader2;
                } else {
                    jSONObject.accumulate(reportField.name(), guessType(crashReportData.getProperty(reportField)));
                }
                CollectorUtil.safeClose(bufferedReader);
            } catch (JSONException e3) {
                e = e3;
            }
        }
        return jSONObject;
    }

    private static Object guessType(String str) {
        boolean z;
        if (str.equalsIgnoreCase("true")) {
            z = true;
        } else if (str.equalsIgnoreCase("false")) {
            z = false;
        } else {
            if (str.matches("(?:^|\\s)([1-9](?:\\d*|(?:\\d{0,2})(?:,\\d{3})*)(?:\\.\\d*[1-9])?|0?\\.\\d*[1-9]|0)(?:\\s|$)")) {
                try {
                    return NumberFormat.getInstance(Locale.US).parse(str);
                } catch (ParseException unused) {
                }
            }
            return str;
        }
        return Boolean.valueOf(z);
    }
}
