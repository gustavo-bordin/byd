package org.json;

import java.util.Iterator;

public class HTTP {
    public static final String CRLF = "\r\n";

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject toJSONObject(java.lang.String r4) {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.HTTPTokener r1 = new org.json.HTTPTokener
            r1.<init>(r4)
            java.lang.String r4 = r1.nextToken()
            java.lang.String r2 = r4.toUpperCase()
            java.lang.String r3 = "HTTP"
            boolean r2 = r2.startsWith(r3)
            r3 = 0
            if (r2 == 0) goto L_0x0036
            java.lang.String r2 = "HTTP-Version"
            r0.put((java.lang.String) r2, (java.lang.Object) r4)
            java.lang.String r4 = "Status-Code"
            java.lang.String r2 = r1.nextToken()
            r0.put((java.lang.String) r4, (java.lang.Object) r2)
            java.lang.String r4 = "Reason-Phrase"
            java.lang.String r2 = r1.nextTo((char) r3)
            r0.put((java.lang.String) r4, (java.lang.Object) r2)
        L_0x0032:
            r1.next()
            goto L_0x004d
        L_0x0036:
            java.lang.String r2 = "Method"
            r0.put((java.lang.String) r2, (java.lang.Object) r4)
            java.lang.String r4 = "Request-URI"
            java.lang.String r2 = r1.nextToken()
            r0.put((java.lang.String) r4, (java.lang.Object) r2)
            java.lang.String r4 = "HTTP-Version"
            java.lang.String r2 = r1.nextToken()
            r0.put((java.lang.String) r4, (java.lang.Object) r2)
        L_0x004d:
            boolean r4 = r1.more()
            if (r4 == 0) goto L_0x0064
            r4 = 58
            java.lang.String r2 = r1.nextTo((char) r4)
            r1.next((char) r4)
            java.lang.String r4 = r1.nextTo((char) r3)
            r0.put((java.lang.String) r2, (java.lang.Object) r4)
            goto L_0x0032
        L_0x0064:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.HTTP.toJSONObject(java.lang.String):org.json.JSONObject");
    }

    public static String toString(JSONObject jSONObject) {
        String str;
        Iterator keys = jSONObject.keys();
        StringBuffer stringBuffer = new StringBuffer();
        if (jSONObject.has("Status-Code") && jSONObject.has("Reason-Phrase")) {
            stringBuffer.append(jSONObject.getString("HTTP-Version"));
            stringBuffer.append(' ');
            stringBuffer.append(jSONObject.getString("Status-Code"));
            stringBuffer.append(' ');
            str = "Reason-Phrase";
        } else if (!jSONObject.has("Method") || !jSONObject.has("Request-URI")) {
            throw new JSONException("Not enough material for an HTTP header.");
        } else {
            stringBuffer.append(jSONObject.getString("Method"));
            stringBuffer.append(' ');
            stringBuffer.append('\"');
            stringBuffer.append(jSONObject.getString("Request-URI"));
            stringBuffer.append('\"');
            stringBuffer.append(' ');
            str = "HTTP-Version";
        }
        while (true) {
            stringBuffer.append(jSONObject.getString(str));
            stringBuffer.append(CRLF);
            while (keys.hasNext()) {
                str = keys.next().toString();
                if (!str.equals("HTTP-Version") && !str.equals("Status-Code") && !str.equals("Reason-Phrase") && !str.equals("Method") && !str.equals("Request-URI") && !jSONObject.isNull(str)) {
                    stringBuffer.append(str);
                    stringBuffer.append(": ");
                }
            }
            stringBuffer.append(CRLF);
            return stringBuffer.toString();
        }
    }
}
