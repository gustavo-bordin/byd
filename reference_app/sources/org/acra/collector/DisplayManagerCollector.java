package org.acra.collector;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.acra.ACRA;

final class DisplayManagerCollector {
    static final SparseArray<String> mDensities = new SparseArray<>();
    static final SparseArray<String> mFlagsNames = new SparseArray<>();

    DisplayManagerCollector() {
    }

    private static String activeFlags(SparseArray<String> sparseArray, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            int keyAt = sparseArray.keyAt(i2) & i;
            if (keyAt > 0) {
                if (sb.length() > 0) {
                    sb.append('+');
                }
                sb.append(sparseArray.get(keyAt));
            }
        }
        return sb.toString();
    }

    private static String collectCurrentSizeRange(Display display) {
        StringBuilder sb = new StringBuilder();
        try {
            Method method = display.getClass().getMethod("getCurrentSizeRange", new Class[]{Point.class, Point.class});
            Point point = new Point();
            Point point2 = new Point();
            method.invoke(display, new Object[]{point, point2});
            sb.append(display.getDisplayId());
            sb.append(".currentSizeRange.smallest=[");
            sb.append(point.x);
            sb.append(',');
            sb.append(point.y);
            sb.append(']');
            sb.append(10);
            sb.append(display.getDisplayId());
            sb.append(".currentSizeRange.largest=[");
            sb.append(point2.x);
            sb.append(',');
            sb.append(point2.y);
            sb.append(']');
            sb.append(10);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return sb.toString();
    }

    private static Object collectDisplayData(Display display) {
        display.getMetrics(new DisplayMetrics());
        return collectCurrentSizeRange(display) + collectFlags(display) + display.getDisplayId() + ".height=" + display.getHeight() + 10 + collectMetrics(display, "getMetrics") + collectName(display) + display.getDisplayId() + ".orientation=" + display.getOrientation() + 10 + display.getDisplayId() + ".pixelFormat=" + display.getPixelFormat() + 10 + collectMetrics(display, "getRealMetrics") + collectSize(display, "getRealSize") + collectRectSize(display) + display.getDisplayId() + ".refreshRate=" + display.getRefreshRate() + 10 + collectRotation(display) + collectSize(display, "getSize") + display.getDisplayId() + ".width=" + display.getWidth() + 10 + collectIsValid(display);
    }

    public static String collectDisplays(Context context) {
        StringBuilder sb = new StringBuilder();
        Display[] displayArr = null;
        if (Compatibility.getAPILevel() < 17) {
            displayArr = new Display[]{((WindowManager) context.getSystemService("window")).getDefaultDisplay()};
        } else {
            try {
                Object systemService = context.getSystemService((String) context.getClass().getField("DISPLAY_SERVICE").get((Object) null));
                displayArr = (Display[]) systemService.getClass().getMethod("getDisplays", new Class[0]).invoke(systemService, new Object[0]);
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
                ACRA.log.w(ACRA.LOG_TAG, "Error while collecting DisplayManager data: ", e);
            }
        }
        for (Display collectDisplayData : displayArr) {
            sb.append(collectDisplayData(collectDisplayData));
        }
        return sb.toString();
    }

    private static String collectFlags(Display display) {
        StringBuilder sb = new StringBuilder();
        try {
            int intValue = ((Integer) display.getClass().getMethod("getFlags", new Class[0]).invoke(display, new Object[0])).intValue();
            for (Field field : display.getClass().getFields()) {
                if (field.getName().startsWith("FLAG_")) {
                    mFlagsNames.put(field.getInt((Object) null), field.getName());
                }
            }
            sb.append(display.getDisplayId());
            sb.append(".flags=");
            sb.append(activeFlags(mFlagsNames, intValue));
            sb.append(10);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return sb.toString();
    }

    private static Object collectIsValid(Display display) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(display.getDisplayId());
            sb.append(".isValid=");
            sb.append((Boolean) display.getClass().getMethod("isValid", new Class[0]).invoke(display, new Object[0]));
            sb.append(10);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return sb.toString();
    }

    private static Object collectMetrics(Display display, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            DisplayMetrics displayMetrics = (DisplayMetrics) display.getClass().getMethod(str, new Class[0]).invoke(display, new Object[0]);
            for (Field field : DisplayMetrics.class.getFields()) {
                if (field.getType().equals(Integer.class) && field.getName().startsWith("DENSITY_") && !field.getName().equals("DENSITY_DEFAULT")) {
                    mDensities.put(field.getInt((Object) null), field.getName());
                }
            }
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append(".density=");
            sb.append(displayMetrics.density);
            sb.append(10);
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append(".densityDpi=");
            sb.append(displayMetrics.getClass().getField("densityDpi"));
            sb.append(10);
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append("scaledDensity=x");
            sb.append(displayMetrics.scaledDensity);
            sb.append(10);
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append(".widthPixels=");
            sb.append(displayMetrics.widthPixels);
            sb.append(10);
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append(".heightPixels=");
            sb.append(displayMetrics.heightPixels);
            sb.append(10);
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append(".xdpi=");
            sb.append(displayMetrics.xdpi);
            sb.append(10);
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append(".ydpi=");
            sb.append(displayMetrics.ydpi);
            sb.append(10);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return sb.toString();
    }

    private static String collectName(Display display) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(display.getDisplayId());
            sb.append(".name=");
            sb.append((String) display.getClass().getMethod("getName", new Class[0]).invoke(display, new Object[0]));
            sb.append(10);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return sb.toString();
    }

    private static Object collectRectSize(Display display) {
        StringBuilder sb = new StringBuilder();
        try {
            Method method = display.getClass().getMethod("getRectSize", new Class[]{Rect.class});
            Rect rect = new Rect();
            method.invoke(display, new Object[]{rect});
            sb.append(display.getDisplayId());
            sb.append(".rectSize=[");
            sb.append(rect.top);
            sb.append(',');
            sb.append(rect.left);
            sb.append(',');
            sb.append(rect.width());
            sb.append(',');
            sb.append(rect.height());
            sb.append(']');
            sb.append(10);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
        r0.append(10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0033, code lost:
        r0.append(r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Object collectRotation(android.view.Display r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r5.getClass()     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            java.lang.String r2 = "getRotation"
            r3 = 0
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            java.lang.reflect.Method r1 = r1.getMethod(r2, r4)     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            java.lang.Object r1 = r1.invoke(r5, r2)     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            int r1 = r1.intValue()     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            int r5 = r5.getDisplayId()     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            r0.append(r5)     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            java.lang.String r5 = ".rotation="
            r0.append(r5)     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            switch(r1) {
                case 0: goto L_0x003d;
                case 1: goto L_0x003a;
                case 2: goto L_0x0037;
                case 3: goto L_0x0031;
                default: goto L_0x002d;
            }     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
        L_0x002d:
            r0.append(r1)     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            goto L_0x0040
        L_0x0031:
            java.lang.String r5 = "ROTATION_270"
        L_0x0033:
            r0.append(r5)     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
            goto L_0x0040
        L_0x0037:
            java.lang.String r5 = "ROTATION_180"
            goto L_0x0033
        L_0x003a:
            java.lang.String r5 = "ROTATION_90"
            goto L_0x0033
        L_0x003d:
            java.lang.String r5 = "ROTATION_0"
            goto L_0x0033
        L_0x0040:
            r5 = 10
            r0.append(r5)     // Catch:{ IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException -> 0x0045 }
        L_0x0045:
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.acra.collector.DisplayManagerCollector.collectRotation(android.view.Display):java.lang.Object");
    }

    private static Object collectSize(Display display, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            Method method = display.getClass().getMethod(str, new Class[]{Point.class});
            Point point = new Point();
            method.invoke(display, new Object[]{point});
            sb.append(display.getDisplayId());
            sb.append('.');
            sb.append(str);
            sb.append("=[");
            sb.append(point.x);
            sb.append(',');
            sb.append(point.y);
            sb.append(']');
            sb.append(10);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
        }
        return sb.toString();
    }
}
