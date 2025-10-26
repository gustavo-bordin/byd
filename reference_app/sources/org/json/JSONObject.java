package org.json;

import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

public class JSONObject {
    public static final Object NULL = new Null();
    private Map map;

    private static final class Null {
        private Null() {
        }

        /* access modifiers changed from: protected */
        public final Object clone() {
            return this;
        }

        public boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public String toString() {
            return "null";
        }
    }

    public JSONObject() {
        this.map = new HashMap();
    }

    public JSONObject(Object obj) {
        this();
        populateInternalMap(obj, false);
    }

    public JSONObject(Object obj, boolean z) {
        this();
        populateInternalMap(obj, z);
    }

    public JSONObject(Object obj, String[] strArr) {
        this();
        Class<?> cls = obj.getClass();
        for (String str : strArr) {
            try {
                putOpt(str, cls.getField(str).get(obj));
            } catch (Exception unused) {
            }
        }
    }

    public JSONObject(String str) {
        this(new JSONTokener(str));
    }

    public JSONObject(Map map2) {
        this.map = map2 == null ? new HashMap() : map2;
    }

    public JSONObject(Map map2, boolean z) {
        this.map = new HashMap();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                this.map.put(entry.getKey(), new JSONObject(entry.getValue(), z));
            }
        }
    }

    public JSONObject(JSONObject jSONObject, String[] strArr) {
        this();
        for (int i = 0; i < strArr.length; i++) {
            putOnce(strArr[i], jSONObject.opt(strArr[i]));
        }
    }

    public JSONObject(JSONTokener jSONTokener) {
        this();
        if (jSONTokener.nextClean() != '{') {
            throw jSONTokener.syntaxError("A JSONObject text must begin with '{'");
        }
        while (true) {
            char nextClean = jSONTokener.nextClean();
            if (nextClean == 0) {
                throw jSONTokener.syntaxError("A JSONObject text must end with '}'");
            } else if (nextClean != '}') {
                jSONTokener.back();
                String obj = jSONTokener.nextValue().toString();
                char nextClean2 = jSONTokener.nextClean();
                if (nextClean2 == '=') {
                    if (jSONTokener.next() != '>') {
                        jSONTokener.back();
                    }
                } else if (nextClean2 != ':') {
                    throw jSONTokener.syntaxError("Expected a ':' after a key");
                }
                putOnce(obj, jSONTokener.nextValue());
                char nextClean3 = jSONTokener.nextClean();
                if (nextClean3 == ',' || nextClean3 == ';') {
                    if (jSONTokener.nextClean() != '}') {
                        jSONTokener.back();
                    } else {
                        return;
                    }
                } else if (nextClean3 != '}') {
                    throw jSONTokener.syntaxError("Expected a ',' or '}'");
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public static String doubleToString(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            return "null";
        }
        String d2 = Double.toString(d);
        if (d2.indexOf(46) <= 0 || d2.indexOf(101) >= 0 || d2.indexOf(69) >= 0) {
            return d2;
        }
        while (d2.endsWith("0")) {
            d2 = d2.substring(0, d2.length() - 1);
        }
        return d2.endsWith(".") ? d2.substring(0, d2.length() - 1) : d2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        r4 = r4.getClass().getFields();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] getNames(java.lang.Object r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.Class r4 = r4.getClass()
            java.lang.reflect.Field[] r4 = r4.getFields()
            int r1 = r4.length
            if (r1 != 0) goto L_0x0010
            return r0
        L_0x0010:
            java.lang.String[] r0 = new java.lang.String[r1]
            r2 = 0
        L_0x0013:
            if (r2 >= r1) goto L_0x0020
            r3 = r4[r2]
            java.lang.String r3 = r3.getName()
            r0[r2] = r3
            int r2 = r2 + 1
            goto L_0x0013
        L_0x0020:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.JSONObject.getNames(java.lang.Object):java.lang.String[]");
    }

    public static String[] getNames(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length == 0) {
            return null;
        }
        Iterator keys = jSONObject.keys();
        String[] strArr = new String[length];
        int i = 0;
        while (keys.hasNext()) {
            strArr[i] = (String) keys.next();
            i++;
        }
        return strArr;
    }

    private boolean isStandardProperty(Class cls) {
        return cls.isPrimitive() || cls.isAssignableFrom(Byte.class) || cls.isAssignableFrom(Short.class) || cls.isAssignableFrom(Integer.class) || cls.isAssignableFrom(Long.class) || cls.isAssignableFrom(Float.class) || cls.isAssignableFrom(Double.class) || cls.isAssignableFrom(Character.class) || cls.isAssignableFrom(String.class) || cls.isAssignableFrom(Boolean.class);
    }

    public static String numberToString(Number number) {
        if (number == null) {
            throw new JSONException("Null pointer");
        }
        testValidity(number);
        String obj = number.toString();
        if (obj.indexOf(46) <= 0 || obj.indexOf(101) >= 0 || obj.indexOf(69) >= 0) {
            return obj;
        }
        while (obj.endsWith("0")) {
            obj = obj.substring(0, obj.length() - 1);
        }
        return obj.endsWith(".") ? obj.substring(0, obj.length() - 1) : obj;
    }

    private void populateInternalMap(Object obj, boolean z) {
        Map map2;
        Map map3;
        Object jSONObject;
        Class<?> cls = obj.getClass();
        if (cls.getClassLoader() == null) {
            z = false;
        }
        Method[] methods = z ? cls.getMethods() : cls.getDeclaredMethods();
        int i = 0;
        while (i < methods.length) {
            try {
                Method method = methods[i];
                String name = method.getName();
                String str = "";
                if (name.startsWith("get")) {
                    str = name.substring(3);
                } else if (name.startsWith("is")) {
                    str = name.substring(2);
                }
                if (str.length() > 0 && Character.isUpperCase(str.charAt(0)) && method.getParameterTypes().length == 0) {
                    if (str.length() == 1) {
                        str = str.toLowerCase();
                    } else if (!Character.isUpperCase(str.charAt(1))) {
                        str = str.substring(0, 1).toLowerCase() + str.substring(1);
                    }
                    Object invoke = method.invoke(obj, (Object[]) null);
                    if (invoke == null) {
                        this.map.put(str, NULL);
                    } else {
                        if (invoke.getClass().isArray()) {
                            map3 = this.map;
                            jSONObject = new JSONArray(invoke, z);
                        } else if (invoke instanceof Collection) {
                            map3 = this.map;
                            jSONObject = new JSONArray((Collection) invoke, z);
                        } else if (invoke instanceof Map) {
                            map3 = this.map;
                            jSONObject = new JSONObject((Map) invoke, z);
                        } else {
                            if (isStandardProperty(invoke.getClass())) {
                                map2 = this.map;
                            } else {
                                if (!invoke.getClass().getPackage().getName().startsWith("java")) {
                                    if (invoke.getClass().getClassLoader() != null) {
                                        map3 = this.map;
                                        jSONObject = new JSONObject(invoke, z);
                                    }
                                }
                                map2 = this.map;
                                invoke = invoke.toString();
                            }
                            map2.put(str, invoke);
                        }
                        map3.put(str, jSONObject);
                    }
                }
                i++;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0085, code lost:
        r1.append(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008b, code lost:
        if (r4 == '<') goto L_0x008d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String quote(java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x009f
            int r0 = r8.length()
            if (r0 != 0) goto L_0x000a
            goto L_0x009f
        L_0x000a:
            int r0 = r8.length()
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            int r2 = r0 + 4
            r1.<init>(r2)
            r2 = 34
            r1.append(r2)
            r3 = 0
            r4 = r3
        L_0x001c:
            if (r3 >= r0) goto L_0x0097
            char r5 = r8.charAt(r3)
            r6 = 92
            if (r5 == r2) goto L_0x008d
            r7 = 47
            if (r5 == r7) goto L_0x0089
            if (r5 == r6) goto L_0x008d
            switch(r5) {
                case 8: goto L_0x0083;
                case 9: goto L_0x0080;
                case 10: goto L_0x007d;
                default: goto L_0x002f;
            }
        L_0x002f:
            switch(r5) {
                case 12: goto L_0x007a;
                case 13: goto L_0x0077;
                default: goto L_0x0032;
            }
        L_0x0032:
            r4 = 32
            if (r5 < r4) goto L_0x0046
            r4 = 128(0x80, float:1.794E-43)
            if (r5 < r4) goto L_0x003e
            r4 = 160(0xa0, float:2.24E-43)
            if (r5 < r4) goto L_0x0046
        L_0x003e:
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r5 < r4) goto L_0x0090
            r4 = 8448(0x2100, float:1.1838E-41)
            if (r5 >= r4) goto L_0x0090
        L_0x0046:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "000"
            r4.append(r6)
            java.lang.String r6 = java.lang.Integer.toHexString(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "\\u"
            r6.append(r7)
            int r7 = r4.length()
            int r7 = r7 + -4
            java.lang.String r4 = r4.substring(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            goto L_0x0085
        L_0x0077:
            java.lang.String r4 = "\\r"
            goto L_0x0085
        L_0x007a:
            java.lang.String r4 = "\\f"
            goto L_0x0085
        L_0x007d:
            java.lang.String r4 = "\\n"
            goto L_0x0085
        L_0x0080:
            java.lang.String r4 = "\\t"
            goto L_0x0085
        L_0x0083:
            java.lang.String r4 = "\\b"
        L_0x0085:
            r1.append(r4)
            goto L_0x0093
        L_0x0089:
            r7 = 60
            if (r4 != r7) goto L_0x0090
        L_0x008d:
            r1.append(r6)
        L_0x0090:
            r1.append(r5)
        L_0x0093:
            int r3 = r3 + 1
            r4 = r5
            goto L_0x001c
        L_0x0097:
            r1.append(r2)
            java.lang.String r8 = r1.toString()
            return r8
        L_0x009f:
            java.lang.String r8 = "\"\""
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.JSONObject.quote(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:40|41|42) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:43|44|45) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:(2:26|(2:35|36)(3:32|33|34))|37|38|39) */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0084, code lost:
        return new java.lang.Long(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x008a, code lost:
        return new java.lang.Double(r4);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0079 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x007f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0085 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object stringToValue(java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x0009
            return r4
        L_0x0009:
            java.lang.String r0 = "true"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x0014
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L_0x0014:
            java.lang.String r0 = "false"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x001f
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L_0x001f:
            java.lang.String r0 = "null"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x002a
            java.lang.Object r4 = NULL
            return r4
        L_0x002a:
            r0 = 0
            char r0 = r4.charAt(r0)
            r1 = 48
            if (r0 < r1) goto L_0x0037
            r2 = 57
            if (r0 <= r2) goto L_0x0043
        L_0x0037:
            r2 = 46
            if (r0 == r2) goto L_0x0043
            r2 = 45
            if (r0 == r2) goto L_0x0043
            r2 = 43
            if (r0 != r2) goto L_0x008b
        L_0x0043:
            if (r0 != r1) goto L_0x0079
            int r0 = r4.length()
            r1 = 2
            if (r0 <= r1) goto L_0x006d
            r0 = 1
            char r2 = r4.charAt(r0)
            r3 = 120(0x78, float:1.68E-43)
            if (r2 == r3) goto L_0x005d
            char r0 = r4.charAt(r0)
            r2 = 88
            if (r0 != r2) goto L_0x006d
        L_0x005d:
            java.lang.Integer r0 = new java.lang.Integer     // Catch:{ Exception -> 0x0079 }
            java.lang.String r1 = r4.substring(r1)     // Catch:{ Exception -> 0x0079 }
            r2 = 16
            int r1 = java.lang.Integer.parseInt(r1, r2)     // Catch:{ Exception -> 0x0079 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0079 }
            return r0
        L_0x006d:
            java.lang.Integer r0 = new java.lang.Integer     // Catch:{ Exception -> 0x0079 }
            r1 = 8
            int r1 = java.lang.Integer.parseInt(r4, r1)     // Catch:{ Exception -> 0x0079 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0079 }
            return r0
        L_0x0079:
            java.lang.Integer r0 = new java.lang.Integer     // Catch:{ Exception -> 0x007f }
            r0.<init>(r4)     // Catch:{ Exception -> 0x007f }
            return r0
        L_0x007f:
            java.lang.Long r0 = new java.lang.Long     // Catch:{ Exception -> 0x0085 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x0085 }
            return r0
        L_0x0085:
            java.lang.Double r0 = new java.lang.Double     // Catch:{ Exception -> 0x008b }
            r0.<init>(r4)     // Catch:{ Exception -> 0x008b }
            return r0
        L_0x008b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.JSONObject.stringToValue(java.lang.String):java.lang.Object");
    }

    static void testValidity(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.isInfinite() || d.isNaN()) {
                throw new JSONException("JSON does not allow non-finite numbers.");
            }
        } else if (obj instanceof Float) {
            Float f = (Float) obj;
            if (f.isInfinite() || f.isNaN()) {
                throw new JSONException("JSON does not allow non-finite numbers.");
            }
        }
    }

    static String valueToString(Object obj) {
        if (obj == null || obj.equals((Object) null)) {
            return "null";
        }
        if (!(obj instanceof JSONString)) {
            return obj instanceof Number ? numberToString((Number) obj) : ((obj instanceof Boolean) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) ? obj.toString() : obj instanceof Map ? new JSONObject((Map) obj).toString() : obj instanceof Collection ? new JSONArray((Collection) obj).toString() : obj.getClass().isArray() ? new JSONArray(obj).toString() : quote(obj.toString());
        }
        try {
            String jSONString = ((JSONString) obj).toJSONString();
            if (jSONString instanceof String) {
                return jSONString;
            }
            throw new JSONException("Bad value from toJSONString: " + jSONString);
        } catch (Exception e) {
            throw new JSONException((Throwable) e);
        }
    }

    static String valueToString(Object obj, int i, int i2) {
        if (obj == null || obj.equals((Object) null)) {
            return "null";
        }
        try {
            if (obj instanceof JSONString) {
                String jSONString = ((JSONString) obj).toJSONString();
                if (jSONString instanceof String) {
                    return jSONString;
                }
            }
        } catch (Exception unused) {
        }
        return obj instanceof Number ? numberToString((Number) obj) : obj instanceof Boolean ? obj.toString() : obj instanceof JSONObject ? ((JSONObject) obj).toString(i, i2) : obj instanceof JSONArray ? ((JSONArray) obj).toString(i, i2) : obj instanceof Map ? new JSONObject((Map) obj).toString(i, i2) : obj instanceof Collection ? new JSONArray((Collection) obj).toString(i, i2) : obj.getClass().isArray() ? new JSONArray(obj).toString(i, i2) : quote(obj.toString());
    }

    public JSONObject accumulate(String str, Object obj) {
        JSONArray jSONArray;
        testValidity(obj);
        Object opt = opt(str);
        if (opt == null) {
            if (obj instanceof JSONArray) {
                jSONArray = new JSONArray();
            }
            put(str, obj);
            return this;
        } else if (opt instanceof JSONArray) {
            ((JSONArray) opt).put(obj);
            return this;
        } else {
            jSONArray = new JSONArray().put(opt);
        }
        obj = jSONArray.put(obj);
        put(str, obj);
        return this;
    }

    public JSONObject append(String str, Object obj) {
        JSONArray jSONArray;
        testValidity(obj);
        Object opt = opt(str);
        if (opt == null) {
            jSONArray = new JSONArray();
        } else if (opt instanceof JSONArray) {
            jSONArray = (JSONArray) opt;
        } else {
            throw new JSONException("JSONObject[" + str + "] is not a JSONArray.");
        }
        put(str, (Object) jSONArray.put(obj));
        return this;
    }

    public Object get(String str) {
        Object opt = opt(str);
        if (opt != null) {
            return opt;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] not found.");
    }

    public boolean getBoolean(String str) {
        Object obj = get(str);
        if (obj.equals(Boolean.FALSE)) {
            return false;
        }
        boolean z = obj instanceof String;
        if (z && ((String) obj).equalsIgnoreCase("false")) {
            return false;
        }
        if (obj.equals(Boolean.TRUE)) {
            return true;
        }
        if (z && ((String) obj).equalsIgnoreCase("true")) {
            return true;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a Boolean.");
    }

    public double getDouble(String str) {
        Object obj = get(str);
        try {
            return obj instanceof Number ? ((Number) obj).doubleValue() : Double.valueOf((String) obj).doubleValue();
        } catch (Exception unused) {
            throw new JSONException("JSONObject[" + quote(str) + "] is not a number.");
        }
    }

    public int getInt(String str) {
        Object obj = get(str);
        return obj instanceof Number ? ((Number) obj).intValue() : (int) getDouble(str);
    }

    public JSONArray getJSONArray(String str) {
        Object obj = get(str);
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a JSONArray.");
    }

    public JSONObject getJSONObject(String str) {
        Object obj = get(str);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw new JSONException("JSONObject[" + quote(str) + "] is not a JSONObject.");
    }

    public long getLong(String str) {
        Object obj = get(str);
        return obj instanceof Number ? ((Number) obj).longValue() : (long) getDouble(str);
    }

    public String getString(String str) {
        return get(str).toString();
    }

    public boolean has(String str) {
        return this.map.containsKey(str);
    }

    public boolean isNull(String str) {
        return NULL.equals(opt(str));
    }

    public Iterator keys() {
        return this.map.keySet().iterator();
    }

    public int length() {
        return this.map.size();
    }

    public JSONArray names() {
        JSONArray jSONArray = new JSONArray();
        Iterator keys = keys();
        while (keys.hasNext()) {
            jSONArray.put(keys.next());
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray;
    }

    public Object opt(String str) {
        if (str == null) {
            return null;
        }
        return this.map.get(str);
    }

    public boolean optBoolean(String str) {
        return optBoolean(str, false);
    }

    public boolean optBoolean(String str, boolean z) {
        try {
            return getBoolean(str);
        } catch (Exception unused) {
            return z;
        }
    }

    public double optDouble(String str) {
        return optDouble(str, Double.NaN);
    }

    public double optDouble(String str, double d) {
        try {
            Object opt = opt(str);
            return opt instanceof Number ? ((Number) opt).doubleValue() : new Double((String) opt).doubleValue();
        } catch (Exception unused) {
            return d;
        }
    }

    public int optInt(String str) {
        return optInt(str, 0);
    }

    public int optInt(String str, int i) {
        try {
            return getInt(str);
        } catch (Exception unused) {
            return i;
        }
    }

    public JSONArray optJSONArray(String str) {
        Object opt = opt(str);
        if (opt instanceof JSONArray) {
            return (JSONArray) opt;
        }
        return null;
    }

    public JSONObject optJSONObject(String str) {
        Object opt = opt(str);
        if (opt instanceof JSONObject) {
            return (JSONObject) opt;
        }
        return null;
    }

    public long optLong(String str) {
        return optLong(str, 0);
    }

    public long optLong(String str, long j) {
        try {
            return getLong(str);
        } catch (Exception unused) {
            return j;
        }
    }

    public String optString(String str) {
        return optString(str, "");
    }

    public String optString(String str, String str2) {
        Object opt = opt(str);
        return opt != null ? opt.toString() : str2;
    }

    public JSONObject put(String str, double d) {
        put(str, (Object) new Double(d));
        return this;
    }

    public JSONObject put(String str, int i) {
        put(str, (Object) new Integer(i));
        return this;
    }

    public JSONObject put(String str, long j) {
        put(str, (Object) new Long(j));
        return this;
    }

    public JSONObject put(String str, Object obj) {
        if (str == null) {
            throw new JSONException("Null key.");
        } else if (obj != null) {
            testValidity(obj);
            this.map.put(str, obj);
            return this;
        } else {
            remove(str);
            return this;
        }
    }

    public JSONObject put(String str, Collection collection) {
        put(str, (Object) new JSONArray(collection));
        return this;
    }

    public JSONObject put(String str, Map map2) {
        put(str, (Object) new JSONObject(map2));
        return this;
    }

    public JSONObject put(String str, boolean z) {
        put(str, (Object) z ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    public JSONObject putOnce(String str, Object obj) {
        if (!(str == null || obj == null)) {
            if (opt(str) != null) {
                throw new JSONException("Duplicate key \"" + str + "\"");
            }
            put(str, obj);
        }
        return this;
    }

    public JSONObject putOpt(String str, Object obj) {
        if (!(str == null || obj == null)) {
            put(str, obj);
        }
        return this;
    }

    public Object remove(String str) {
        return this.map.remove(str);
    }

    public Iterator sortedKeys() {
        return new TreeSet(this.map.keySet()).iterator();
    }

    public JSONArray toJSONArray(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            jSONArray2.put(opt(jSONArray.getString(i)));
        }
        return jSONArray2;
    }

    public String toString() {
        try {
            Iterator keys = keys();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (keys.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = keys.next();
                stringBuffer.append(quote(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(valueToString(this.map.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString(int i) {
        return toString(i, 0);
    }

    /* access modifiers changed from: package-private */
    public String toString(int i, int i2) {
        int i3;
        int length = length();
        if (length == 0) {
            return "{}";
        }
        Iterator sortedKeys = sortedKeys();
        StringBuffer stringBuffer = new StringBuffer("{");
        int i4 = i2 + i;
        if (length == 1) {
            Object next = sortedKeys.next();
            stringBuffer.append(quote(next.toString()));
            stringBuffer.append(": ");
            stringBuffer.append(valueToString(this.map.get(next), i, i2));
        } else {
            while (true) {
                i3 = 0;
                if (!sortedKeys.hasNext()) {
                    break;
                }
                Object next2 = sortedKeys.next();
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(",\n");
                } else {
                    stringBuffer.append(10);
                }
                while (i3 < i4) {
                    stringBuffer.append(' ');
                    i3++;
                }
                stringBuffer.append(quote(next2.toString()));
                stringBuffer.append(": ");
                stringBuffer.append(valueToString(this.map.get(next2), i, i4));
            }
            if (stringBuffer.length() > 1) {
                stringBuffer.append(10);
                while (i3 < i2) {
                    stringBuffer.append(' ');
                    i3++;
                }
            }
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public Writer write(Writer writer) {
        boolean z = false;
        try {
            Iterator keys = keys();
            writer.write(123);
            while (keys.hasNext()) {
                if (z) {
                    writer.write(44);
                }
                Object next = keys.next();
                writer.write(quote(next.toString()));
                writer.write(58);
                Object obj = this.map.get(next);
                if (obj instanceof JSONObject) {
                    ((JSONObject) obj).write(writer);
                } else if (obj instanceof JSONArray) {
                    ((JSONArray) obj).write(writer);
                } else {
                    writer.write(valueToString(obj));
                }
                z = true;
            }
            writer.write(125);
            return writer;
        } catch (IOException e) {
            throw new JSONException((Throwable) e);
        }
    }
}
