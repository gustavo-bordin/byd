package org.acra.collector;

import android.content.Context;
import android.os.Build;
import java.lang.reflect.Field;

public final class Compatibility {
    public static int getAPILevel() {
        try {
            return Build.VERSION.class.getField("SDK_INT").getInt((Object) null);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException | SecurityException unused) {
            return Integer.parseInt(Build.VERSION.SDK);
        }
    }

    public static String getDropBoxServiceName() {
        Field field = Context.class.getField("DROPBOX_SERVICE");
        if (field != null) {
            return (String) field.get((Object) null);
        }
        return null;
    }
}
