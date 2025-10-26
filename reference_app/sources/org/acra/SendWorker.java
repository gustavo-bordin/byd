package org.acra;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.acra.collector.CrashReportData;
import org.acra.sender.ReportSender;
import org.acra.sender.ReportSenderException;

final class SendWorker extends Thread {
    private final boolean approvePendingReports;
    private final Context context;
    private final CrashReportFileNameParser fileNameParser = new CrashReportFileNameParser();
    private final List<ReportSender> reportSenders;
    private final boolean sendOnlySilentReports;

    public SendWorker(Context context2, List<ReportSender> list, boolean z, boolean z2) {
        this.context = context2;
        this.reportSenders = list;
        this.sendOnlySilentReports = z;
        this.approvePendingReports = z2;
    }

    private void approvePendingReports() {
        Log.d(ACRA.LOG_TAG, "Mark all pending reports as approved.");
        for (String str : new CrashReportFinder(this.context).getCrashReportFiles()) {
            if (!this.fileNameParser.isApproved(str)) {
                File file = new File(this.context.getFilesDir(), str);
                File file2 = new File(this.context.getFilesDir(), str.replace(ACRAConstants.REPORTFILE_EXTENSION, "-approved.stacktrace"));
                if (!file.renameTo(file2)) {
                    Log.e(ACRA.LOG_TAG, "Could not rename approved report from " + file + " to " + file2);
                }
            }
        }
    }

    private void checkAndSendReports(Context context2, boolean z) {
        String str;
        String str2;
        StringBuilder sb;
        String str3;
        Log.d(ACRA.LOG_TAG, "#checkAndSendReports - start");
        String[] crashReportFiles = new CrashReportFinder(context2).getCrashReportFiles();
        Arrays.sort(crashReportFiles);
        int length = crashReportFiles.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            str = crashReportFiles[i2];
            if (!z || this.fileNameParser.isSilent(str)) {
                if (i >= 5) {
                    break;
                }
                Log.i(ACRA.LOG_TAG, "Sending file " + str);
                try {
                    sendCrashReport(new CrashReportPersister(context2).load(str));
                    deleteFile(context2, str);
                } catch (RuntimeException e) {
                    e = e;
                    str3 = ACRA.LOG_TAG;
                    sb = new StringBuilder();
                    str2 = "Failed to send crash reports for ";
                } catch (IOException e2) {
                    e = e2;
                    str3 = ACRA.LOG_TAG;
                    sb = new StringBuilder();
                    str2 = "Failed to load crash report for ";
                } catch (ReportSenderException e3) {
                    Log.e(ACRA.LOG_TAG, "Failed to send crash report for " + str, e3);
                }
                i++;
            }
        }
        Log.d(ACRA.LOG_TAG, "#checkAndSendReports - finish");
        sb.append(str2);
        sb.append(str);
        Log.e(str3, sb.toString(), e);
        deleteFile(context2, str);
        Log.d(ACRA.LOG_TAG, "#checkAndSendReports - finish");
    }

    private void deleteFile(Context context2, String str) {
        if (!context2.deleteFile(str)) {
            String str2 = ACRA.LOG_TAG;
            Log.w(str2, "Could not delete error report : " + str);
        }
    }

    private void sendCrashReport(CrashReportData crashReportData) {
        if (!ACRA.isDebuggable() || ACRA.getConfig().sendReportsInDevMode()) {
            boolean z = false;
            for (ReportSender next : this.reportSenders) {
                try {
                    next.send(this.context, crashReportData);
                    z = true;
                } catch (ReportSenderException e) {
                    if (!z) {
                        throw e;
                    }
                    String str = ACRA.LOG_TAG;
                    Log.w(str, "ReportSender of class " + next.getClass().getName() + " failed but other senders completed their task. ACRA will not send this report again.");
                }
            }
        }
    }

    public void run() {
        if (this.approvePendingReports) {
            approvePendingReports();
        }
        checkAndSendReports(this.context, this.sendOnlySilentReports);
    }
}
