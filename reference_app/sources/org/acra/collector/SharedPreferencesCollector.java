package org.acra.collector;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Map;
import java.util.TreeMap;
import org.acra.ACRA;

final class SharedPreferencesCollector {
    SharedPreferencesCollector() {
    }

    public static String collect(Context context) {
        StringBuilder sb = new StringBuilder();
        TreeMap treeMap = new TreeMap();
        treeMap.put("default", PreferenceManager.getDefaultSharedPreferences(context));
        String[] additionalSharedPreferences = ACRA.getConfig().additionalSharedPreferences();
        if (additionalSharedPreferences != null) {
            for (String str : additionalSharedPreferences) {
                treeMap.put(str, context.getSharedPreferences(str, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String str2 = (String) entry.getKey();
            Map<String, ?> all = ((SharedPreferences) entry.getValue()).getAll();
            if (all.isEmpty()) {
                sb.append(str2);
                sb.append('=');
                sb.append("empty\n");
            } else {
                for (String next : all.keySet()) {
                    if (filteredKey(next)) {
                        ACRA.log.d(ACRA.LOG_TAG, "Filtered out sharedPreference=" + str2 + "  key=" + next + " due to filtering rule");
                    } else {
                        Object obj = all.get(next);
                        sb.append(str2);
                        sb.append('.');
                        sb.append(next);
                        sb.append('=');
                        sb.append(obj == null ? "null" : obj.toString());
                        sb.append("\n");
                    }
                }
                sb.append(10);
            }
        }
        return sb.toString();
    }

    private static boolean filteredKey(String str) {
        for (String matches : ACRA.getConfig().excludeMatchingSharedPreferencesKeys()) {
            if (str.matches(matches)) {
                return true;
            }
        }
        return false;
    }
}
