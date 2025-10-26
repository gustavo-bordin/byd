package org.acra.collector;

import android.os.Process;
import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import org.acra.ACRA;
import org.acra.util.BoundedLinkedList;

class LogCatCollector {
    private static final int DEFAULT_TAIL_COUNT = 100;

    LogCatCollector() {
    }

    public static String collectLogCat(String str) {
        String str2;
        int myPid = Process.myPid();
        BufferedReader bufferedReader = null;
        if (!ACRA.getConfig().logcatFilterByPid() || myPid <= 0) {
            str2 = null;
        } else {
            str2 = Integer.toString(myPid) + "):";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("logcat");
        if (str != null) {
            arrayList.add("-b");
            arrayList.add(str);
        }
        ArrayList arrayList2 = new ArrayList(Arrays.asList(ACRA.getConfig().logcatArguments()));
        int indexOf = arrayList2.indexOf("-t");
        int i = -1;
        if (indexOf > -1 && indexOf < arrayList2.size()) {
            int i2 = indexOf + 1;
            int parseInt = Integer.parseInt((String) arrayList2.get(i2));
            if (Compatibility.getAPILevel() < 8) {
                arrayList2.remove(i2);
                arrayList2.remove(indexOf);
                arrayList2.add("-d");
            }
            i = parseInt;
        }
        if (i <= 0) {
            i = 100;
        }
        BoundedLinkedList boundedLinkedList = new BoundedLinkedList(i);
        arrayList.addAll(arrayList2);
        try {
            final Process exec = Runtime.getRuntime().exec((String[]) arrayList.toArray(new String[arrayList.size()]));
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getInputStream()), 8192);
            try {
                Log.d(ACRA.LOG_TAG, "Retrieving logcat output...");
                new Thread(new Runnable() {
                    public void run() {
                        try {
                            do {
                            } while (exec.getErrorStream().read(new byte[8192]) >= 0);
                        } catch (IOException unused) {
                        }
                    }
                }).start();
                while (true) {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (str2 != null) {
                        if (!readLine.contains(str2)) {
                        }
                    }
                    boundedLinkedList.add(readLine + "\n");
                }
                CollectorUtil.safeClose(bufferedReader2);
            } catch (IOException e) {
                e = e;
                bufferedReader = bufferedReader2;
                try {
                    Log.e(ACRA.LOG_TAG, "LogCatCollector.collectLogCat could not retrieve data.", e);
                    CollectorUtil.safeClose(bufferedReader);
                    return boundedLinkedList.toString();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    CollectorUtil.safeClose(bufferedReader2);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                CollectorUtil.safeClose(bufferedReader2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            Log.e(ACRA.LOG_TAG, "LogCatCollector.collectLogCat could not retrieve data.", e);
            CollectorUtil.safeClose(bufferedReader);
            return boundedLinkedList.toString();
        }
        return boundedLinkedList.toString();
    }
}
