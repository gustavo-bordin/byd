package org.json;

import java.util.Iterator;

public class JSONML {
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x019d, code lost:
        r5 = r7.nextToken();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01a3, code lost:
        if ((r5 instanceof java.lang.String) != false) goto L_0x01ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01ab, code lost:
        throw r7.syntaxError("Missing value");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0087, code lost:
        throw r7.syntaxError("Expected 'CDATA['");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Object parse(org.json.XMLTokener r7, boolean r8, org.json.JSONArray r9) {
        /*
        L_0x0000:
            java.lang.Object r0 = r7.nextContent()
            java.lang.Character r1 = org.json.XML.LT
            if (r0 != r1) goto L_0x01bf
            java.lang.Object r0 = r7.nextToken()
            boolean r1 = r0 instanceof java.lang.Character
            if (r1 == 0) goto L_0x00b9
            java.lang.Character r1 = org.json.XML.SLASH
            if (r0 != r1) goto L_0x0048
            java.lang.Object r8 = r7.nextToken()
            boolean r9 = r8 instanceof java.lang.String
            if (r9 != 0) goto L_0x0038
            org.json.JSONException r7 = new org.json.JSONException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "Expected a closing name instead of '"
            r9.append(r0)
            r9.append(r8)
            java.lang.String r8 = "'."
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r7.<init>((java.lang.String) r8)
            throw r7
        L_0x0038:
            java.lang.Object r9 = r7.nextToken()
            java.lang.Character r0 = org.json.XML.GT
            if (r9 == r0) goto L_0x0047
            java.lang.String r8 = "Misshaped close tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x0047:
            return r8
        L_0x0048:
            java.lang.Character r1 = org.json.XML.BANG
            if (r0 != r1) goto L_0x00a7
            char r0 = r7.next()
            r1 = 45
            if (r0 != r1) goto L_0x0063
            char r0 = r7.next()
            if (r0 != r1) goto L_0x005f
            java.lang.String r0 = "-->"
            r7.skipPast(r0)
        L_0x005f:
            r7.back()
            goto L_0x0000
        L_0x0063:
            r1 = 91
            if (r0 != r1) goto L_0x0088
            java.lang.Object r0 = r7.nextToken()
            java.lang.String r2 = "CDATA"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0081
            char r0 = r7.next()
            if (r0 != r1) goto L_0x0081
            if (r9 == 0) goto L_0x0000
            java.lang.String r0 = r7.nextCDATA()
            goto L_0x01cb
        L_0x0081:
            java.lang.String r8 = "Expected 'CDATA['"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x0088:
            r0 = 1
        L_0x0089:
            java.lang.Object r1 = r7.nextMeta()
            if (r1 != 0) goto L_0x0096
            java.lang.String r8 = "Missing '>' after '<!'."
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x0096:
            java.lang.Character r2 = org.json.XML.LT
            if (r1 != r2) goto L_0x009d
            int r0 = r0 + 1
            goto L_0x00a3
        L_0x009d:
            java.lang.Character r2 = org.json.XML.GT
            if (r1 != r2) goto L_0x00a3
            int r0 = r0 + -1
        L_0x00a3:
            if (r0 > 0) goto L_0x0089
            goto L_0x0000
        L_0x00a7:
            java.lang.Character r1 = org.json.XML.QUEST
            if (r0 != r1) goto L_0x00b2
            java.lang.String r0 = "?>"
            r7.skipPast(r0)
            goto L_0x0000
        L_0x00b2:
            java.lang.String r8 = "Misshaped tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x00b9:
            boolean r1 = r0 instanceof java.lang.String
            if (r1 != 0) goto L_0x00d8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Bad tagName '"
            r8.append(r9)
            r8.append(r0)
            java.lang.String r9 = "'."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x00d8:
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            if (r8 == 0) goto L_0x00f0
            r2.put((java.lang.Object) r1)
            if (r9 == 0) goto L_0x00fa
            r9.put((java.lang.Object) r2)
            goto L_0x00fa
        L_0x00f0:
            java.lang.String r0 = "tagName"
            r3.put((java.lang.String) r0, (java.lang.Object) r1)
            if (r9 == 0) goto L_0x00fa
            r9.put((java.lang.Object) r3)
        L_0x00fa:
            r4 = 0
        L_0x00fb:
            r0 = r4
        L_0x00fc:
            if (r0 != 0) goto L_0x0102
            java.lang.Object r0 = r7.nextToken()
        L_0x0102:
            if (r0 != 0) goto L_0x010b
            java.lang.String r8 = "Misshaped tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x010b:
            boolean r5 = r0 instanceof java.lang.String
            if (r5 != 0) goto L_0x0182
            if (r8 == 0) goto L_0x011a
            int r4 = r3.length()
            if (r4 <= 0) goto L_0x011a
            r2.put((java.lang.Object) r3)
        L_0x011a:
            java.lang.Character r4 = org.json.XML.SLASH
            if (r0 != r4) goto L_0x0133
            java.lang.Object r0 = r7.nextToken()
            java.lang.Character r1 = org.json.XML.GT
            if (r0 == r1) goto L_0x012d
            java.lang.String r8 = "Misshaped tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x012d:
            if (r9 != 0) goto L_0x0000
            if (r8 == 0) goto L_0x0132
            return r2
        L_0x0132:
            return r3
        L_0x0133:
            java.lang.Character r4 = org.json.XML.GT
            if (r0 == r4) goto L_0x013e
            java.lang.String r8 = "Misshaped tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x013e:
            java.lang.Object r0 = parse(r7, r8, r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0000
            boolean r4 = r0.equals(r1)
            if (r4 != 0) goto L_0x016f
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Mismatched '"
            r8.append(r9)
            r8.append(r1)
            java.lang.String r9 = "' and '"
            r8.append(r9)
            r8.append(r0)
            java.lang.String r9 = "'"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x016f:
            if (r8 != 0) goto L_0x017c
            int r0 = r2.length()
            if (r0 <= 0) goto L_0x017c
            java.lang.String r0 = "childNodes"
            r3.put((java.lang.String) r0, (java.lang.Object) r2)
        L_0x017c:
            if (r9 != 0) goto L_0x0000
            if (r8 == 0) goto L_0x0181
            return r2
        L_0x0181:
            return r3
        L_0x0182:
            java.lang.String r0 = (java.lang.String) r0
            if (r8 != 0) goto L_0x0195
            java.lang.String r5 = "tagName"
            if (r0 == r5) goto L_0x018e
            java.lang.String r5 = "childNode"
            if (r0 != r5) goto L_0x0195
        L_0x018e:
            java.lang.String r8 = "Reserved attribute."
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x0195:
            java.lang.Object r5 = r7.nextToken()
            java.lang.Character r6 = org.json.XML.EQ
            if (r5 != r6) goto L_0x01b7
            java.lang.Object r5 = r7.nextToken()
            boolean r6 = r5 instanceof java.lang.String
            if (r6 != 0) goto L_0x01ac
            java.lang.String r8 = "Missing value"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x01ac:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = org.json.JSONObject.stringToValue(r5)
            r3.accumulate(r0, r5)
            goto L_0x00fb
        L_0x01b7:
            java.lang.String r6 = ""
            r3.accumulate(r0, r6)
            r0 = r5
            goto L_0x00fc
        L_0x01bf:
            if (r9 == 0) goto L_0x0000
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L_0x01cb
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = org.json.JSONObject.stringToValue(r0)
        L_0x01cb:
            r9.put((java.lang.Object) r0)
            goto L_0x0000
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.JSONML.parse(org.json.XMLTokener, boolean, org.json.JSONArray):java.lang.Object");
    }

    public static JSONArray toJSONArray(String str) {
        return toJSONArray(new XMLTokener(str));
    }

    public static JSONArray toJSONArray(XMLTokener xMLTokener) {
        return (JSONArray) parse(xMLTokener, true, (JSONArray) null);
    }

    public static JSONObject toJSONObject(String str) {
        return toJSONObject(new XMLTokener(str));
    }

    public static JSONObject toJSONObject(XMLTokener xMLTokener) {
        return (JSONObject) parse(xMLTokener, false, (JSONArray) null);
    }

    public static String toString(JSONArray jSONArray) {
        int i;
        String jsonml;
        StringBuffer stringBuffer = new StringBuffer();
        String string = jSONArray.getString(0);
        XML.noSpace(string);
        String escape = XML.escape(string);
        stringBuffer.append('<');
        stringBuffer.append(escape);
        Object opt = jSONArray.opt(1);
        if (opt instanceof JSONObject) {
            i = 2;
            JSONObject jSONObject = (JSONObject) opt;
            Iterator keys = jSONObject.keys();
            while (keys.hasNext()) {
                String obj = keys.next().toString();
                XML.noSpace(obj);
                String optString = jSONObject.optString(obj);
                if (optString != null) {
                    stringBuffer.append(' ');
                    stringBuffer.append(XML.escape(obj));
                    stringBuffer.append('=');
                    stringBuffer.append('\"');
                    stringBuffer.append(XML.escape(optString));
                    stringBuffer.append('\"');
                }
            }
        } else {
            i = 1;
        }
        int length = jSONArray.length();
        if (i >= length) {
            stringBuffer.append('/');
        } else {
            stringBuffer.append('>');
            do {
                Object obj2 = jSONArray.get(i);
                i++;
                if (obj2 != null) {
                    if (obj2 instanceof String) {
                        jsonml = XML.escape(obj2.toString());
                    } else if (obj2 instanceof JSONObject) {
                        jsonml = toString((JSONObject) obj2);
                    } else if (obj2 instanceof JSONArray) {
                        jsonml = toString((JSONArray) obj2);
                    } else {
                        continue;
                    }
                    stringBuffer.append(jsonml);
                    continue;
                }
            } while (i < length);
            stringBuffer.append('<');
            stringBuffer.append('/');
            stringBuffer.append(escape);
        }
        stringBuffer.append('>');
        return stringBuffer.toString();
    }

    public static String toString(JSONObject jSONObject) {
        String jsonml;
        StringBuffer stringBuffer = new StringBuffer();
        String optString = jSONObject.optString("tagName");
        if (optString == null) {
            return XML.escape(jSONObject.toString());
        }
        XML.noSpace(optString);
        String escape = XML.escape(optString);
        stringBuffer.append('<');
        stringBuffer.append(escape);
        Iterator keys = jSONObject.keys();
        while (keys.hasNext()) {
            String obj = keys.next().toString();
            if (!obj.equals("tagName") && !obj.equals("childNodes")) {
                XML.noSpace(obj);
                String optString2 = jSONObject.optString(obj);
                if (optString2 != null) {
                    stringBuffer.append(' ');
                    stringBuffer.append(XML.escape(obj));
                    stringBuffer.append('=');
                    stringBuffer.append('\"');
                    stringBuffer.append(XML.escape(optString2));
                    stringBuffer.append('\"');
                }
            }
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("childNodes");
        if (optJSONArray == null) {
            stringBuffer.append('/');
        } else {
            stringBuffer.append('>');
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj2 = optJSONArray.get(i);
                if (obj2 != null) {
                    if (obj2 instanceof String) {
                        jsonml = XML.escape(obj2.toString());
                    } else if (obj2 instanceof JSONObject) {
                        jsonml = toString((JSONObject) obj2);
                    } else if (obj2 instanceof JSONArray) {
                        jsonml = toString((JSONArray) obj2);
                    }
                    stringBuffer.append(jsonml);
                }
            }
            stringBuffer.append('<');
            stringBuffer.append('/');
            stringBuffer.append(escape);
        }
        stringBuffer.append('>');
        return stringBuffer.toString();
    }
}
