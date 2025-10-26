package org.json;

import java.util.Iterator;

public class XML {
    public static final Character AMP = new Character('&');
    public static final Character APOS = new Character('\'');
    public static final Character BANG = new Character('!');
    public static final Character EQ = new Character('=');
    public static final Character GT = new Character('>');
    public static final Character LT = new Character('<');
    public static final Character QUEST = new Character('?');
    public static final Character QUOT = new Character('\"');
    public static final Character SLASH = new Character('/');

    public static String escape(String str) {
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                str2 = "&quot;";
            } else if (charAt == '&') {
                str2 = "&amp;";
            } else if (charAt == '<') {
                str2 = "&lt;";
            } else if (charAt != '>') {
                stringBuffer.append(charAt);
            } else {
                str2 = "&gt;";
            }
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    public static void noSpace(String str) {
        int length = str.length();
        if (length == 0) {
            throw new JSONException("Empty string.");
        }
        for (int i = 0; i < length; i++) {
            if (Character.isWhitespace(str.charAt(i))) {
                throw new JSONException("'" + str + "' contains a space character.");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00ef, code lost:
        r5 = r7.nextToken();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00f5, code lost:
        if ((r5 instanceof java.lang.String) != false) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00fd, code lost:
        throw r7.syntaxError("Missing value");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean parse(org.json.XMLTokener r7, org.json.JSONObject r8, java.lang.String r9) {
        /*
            java.lang.Object r0 = r7.nextToken()
            java.lang.Character r1 = BANG
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L_0x006c
            char r9 = r7.next()
            r0 = 45
            if (r9 != r0) goto L_0x0022
            char r8 = r7.next()
            if (r8 != r0) goto L_0x001e
            java.lang.String r8 = "-->"
        L_0x001a:
            r7.skipPast(r8)
            return r3
        L_0x001e:
            r7.back()
            goto L_0x004f
        L_0x0022:
            r0 = 91
            if (r9 != r0) goto L_0x004f
            java.lang.Object r9 = r7.nextToken()
            java.lang.String r1 = "CDATA"
            boolean r9 = r9.equals(r1)
            if (r9 == 0) goto L_0x0048
            char r9 = r7.next()
            if (r9 != r0) goto L_0x0048
            java.lang.String r7 = r7.nextCDATA()
            int r9 = r7.length()
            if (r9 <= 0) goto L_0x0047
            java.lang.String r9 = "content"
            r8.accumulate(r9, r7)
        L_0x0047:
            return r3
        L_0x0048:
            java.lang.String r8 = "Expected 'CDATA['"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x004f:
            java.lang.Object r8 = r7.nextMeta()
            if (r8 != 0) goto L_0x005c
            java.lang.String r8 = "Missing '>' after '<!'."
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x005c:
            java.lang.Character r9 = LT
            if (r8 != r9) goto L_0x0063
            int r2 = r2 + 1
            goto L_0x0069
        L_0x0063:
            java.lang.Character r9 = GT
            if (r8 != r9) goto L_0x0069
            int r2 = r2 + -1
        L_0x0069:
            if (r2 > 0) goto L_0x004f
            return r3
        L_0x006c:
            java.lang.Character r1 = QUEST
            if (r0 != r1) goto L_0x0073
            java.lang.String r8 = "?>"
            goto L_0x001a
        L_0x0073:
            java.lang.Character r1 = SLASH
            if (r0 != r1) goto L_0x00c7
            java.lang.Object r8 = r7.nextToken()
            if (r9 != 0) goto L_0x0093
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "Mismatched close tag"
            r9.append(r0)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x0093:
            boolean r0 = r8.equals(r9)
            if (r0 != 0) goto L_0x00b7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Mismatched "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = " and "
            r0.append(r9)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x00b7:
            java.lang.Object r8 = r7.nextToken()
            java.lang.Character r9 = GT
            if (r8 == r9) goto L_0x00c6
            java.lang.String r8 = "Misshaped close tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x00c6:
            return r2
        L_0x00c7:
            boolean r9 = r0 instanceof java.lang.Character
            if (r9 == 0) goto L_0x00d2
            java.lang.String r8 = "Misshaped tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x00d2:
            java.lang.String r0 = (java.lang.String) r0
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            r1 = 0
        L_0x00da:
            r4 = r1
        L_0x00db:
            if (r4 != 0) goto L_0x00e1
            java.lang.Object r4 = r7.nextToken()
        L_0x00e1:
            boolean r5 = r4 instanceof java.lang.String
            if (r5 == 0) goto L_0x010f
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r7.nextToken()
            java.lang.Character r6 = EQ
            if (r5 != r6) goto L_0x0108
            java.lang.Object r5 = r7.nextToken()
            boolean r6 = r5 instanceof java.lang.String
            if (r6 != 0) goto L_0x00fe
            java.lang.String r8 = "Missing value"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x00fe:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = org.json.JSONObject.stringToValue(r5)
            r9.accumulate(r4, r5)
            goto L_0x00da
        L_0x0108:
            java.lang.String r6 = ""
            r9.accumulate(r4, r6)
            r4 = r5
            goto L_0x00db
        L_0x010f:
            java.lang.Character r1 = SLASH
            if (r4 != r1) goto L_0x0126
            java.lang.Object r1 = r7.nextToken()
            java.lang.Character r2 = GT
            if (r1 == r2) goto L_0x0122
            java.lang.String r8 = "Misshaped tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x0122:
            r8.accumulate(r0, r9)
            return r3
        L_0x0126:
            java.lang.Character r1 = GT
            if (r4 != r1) goto L_0x018e
        L_0x012a:
            java.lang.Object r1 = r7.nextContent()
            if (r1 != 0) goto L_0x0149
            if (r0 == 0) goto L_0x0148
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Unclosed tag "
            r8.append(r9)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        L_0x0148:
            return r3
        L_0x0149:
            boolean r4 = r1 instanceof java.lang.String
            if (r4 == 0) goto L_0x015f
            java.lang.String r1 = (java.lang.String) r1
            int r4 = r1.length()
            if (r4 <= 0) goto L_0x012a
            java.lang.String r4 = "content"
            java.lang.Object r1 = org.json.JSONObject.stringToValue(r1)
            r9.accumulate(r4, r1)
            goto L_0x012a
        L_0x015f:
            java.lang.Character r4 = LT
            if (r1 != r4) goto L_0x012a
            boolean r1 = parse(r7, r9, r0)
            if (r1 == 0) goto L_0x012a
            int r7 = r9.length()
            if (r7 != 0) goto L_0x0175
            java.lang.String r7 = ""
        L_0x0171:
            r8.accumulate(r0, r7)
            return r3
        L_0x0175:
            int r7 = r9.length()
            if (r7 != r2) goto L_0x018a
            java.lang.String r7 = "content"
            java.lang.Object r7 = r9.opt(r7)
            if (r7 == 0) goto L_0x018a
            java.lang.String r7 = "content"
            java.lang.Object r7 = r9.opt(r7)
            goto L_0x0171
        L_0x018a:
            r8.accumulate(r0, r9)
            return r3
        L_0x018e:
            java.lang.String r8 = "Misshaped tag"
            org.json.JSONException r7 = r7.syntaxError(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.XML.parse(org.json.XMLTokener, org.json.JSONObject, java.lang.String):boolean");
    }

    public static JSONObject toJSONObject(String str) {
        JSONObject jSONObject = new JSONObject();
        XMLTokener xMLTokener = new XMLTokener(str);
        while (xMLTokener.more() && xMLTokener.skipPast("<")) {
            parse(xMLTokener, jSONObject, (String) null);
        }
        return jSONObject;
    }

    public static String toString(Object obj) {
        return toString(obj, (String) null);
    }

    public static String toString(Object obj, String str) {
        String xml;
        StringBuffer stringBuffer = new StringBuffer();
        if (obj instanceof JSONObject) {
            if (str != null) {
                stringBuffer.append('<');
                stringBuffer.append(str);
                stringBuffer.append('>');
            }
            JSONObject jSONObject = (JSONObject) obj;
            Iterator keys = jSONObject.keys();
            while (keys.hasNext()) {
                String obj2 = keys.next().toString();
                Object opt = jSONObject.opt(obj2);
                if (opt == null) {
                    opt = "";
                }
                if (opt instanceof String) {
                    String str2 = (String) opt;
                }
                if (obj2.equals("content")) {
                    if (opt instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) opt;
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (i > 0) {
                                stringBuffer.append(10);
                            }
                            stringBuffer.append(escape(jSONArray.get(i).toString()));
                        }
                    } else {
                        xml = escape(opt.toString());
                    }
                } else if (opt instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) opt;
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        Object obj3 = jSONArray2.get(i2);
                        if (obj3 instanceof JSONArray) {
                            stringBuffer.append('<');
                            stringBuffer.append(obj2);
                            stringBuffer.append('>');
                            stringBuffer.append(toString(obj3));
                            stringBuffer.append("</");
                            stringBuffer.append(obj2);
                            stringBuffer.append('>');
                        } else {
                            stringBuffer.append(toString(obj3, obj2));
                        }
                    }
                } else if (opt.equals("")) {
                    stringBuffer.append('<');
                    stringBuffer.append(obj2);
                    xml = "/>";
                } else {
                    xml = toString(opt, obj2);
                }
                stringBuffer.append(xml);
            }
            if (str != null) {
                stringBuffer.append("</");
                stringBuffer.append(str);
                stringBuffer.append('>');
            }
            return stringBuffer.toString();
        } else if (obj instanceof JSONArray) {
            JSONArray jSONArray3 = (JSONArray) obj;
            int length3 = jSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                stringBuffer.append(toString(jSONArray3.opt(i3), str == null ? "array" : str));
            }
            return stringBuffer.toString();
        } else {
            String escape = obj == null ? "null" : escape(obj.toString());
            if (str == null) {
                return "\"" + escape + "\"";
            } else if (escape.length() == 0) {
                return "<" + str + "/>";
            } else {
                return "<" + str + ">" + escape + "</" + str + ">";
            }
        }
    }
}
