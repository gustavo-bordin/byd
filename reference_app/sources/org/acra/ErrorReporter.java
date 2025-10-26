package org.acra;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Process;
import android.text.format.Time;
import android.util.Log;
import java.io.File;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.acra.collector.Compatibility;
import org.acra.collector.ConfigurationCollector;
import org.acra.collector.CrashReportData;
import org.acra.collector.CrashReportDataFactory;
import org.acra.jraf.android.util.activitylifecyclecallbackscompat.ActivityLifecycleCallbacksCompat;
import org.acra.jraf.android.util.activitylifecyclecallbackscompat.ApplicationHelper;
import org.acra.log.ACRALog;
import org.acra.sender.EmailIntentSender;
import org.acra.sender.HttpSender;
import org.acra.sender.ReportSender;
import org.acra.util.PackageManagerWrapper;
import org.acra.util.ToastSender;

public class ErrorReporter implements Thread.UncaughtExceptionHandler {
    private static final ExceptionHandlerInitializer NULL_EXCEPTION_HANDLER_INITIALIZER = new ExceptionHandlerInitializer() {
        public void initializeExceptionHandler(ErrorReporter errorReporter) {
        }
    };
    private static int mNotificationCounter = 0;
    /* access modifiers changed from: private */
    public static boolean toastWaitEnded = true;
    private final CrashReportDataFactory crashReportDataFactory;
    private boolean enabled = false;
    private volatile ExceptionHandlerInitializer exceptionHandlerInitializer = NULL_EXCEPTION_HANDLER_INITIALIZER;
    private final CrashReportFileNameParser fileNameParser = new CrashReportFileNameParser();
    /* access modifiers changed from: private */
    public WeakReference<Activity> lastActivityCreated = new WeakReference<>((Object) null);
    /* access modifiers changed from: private */
    public final Application mContext;
    private final Thread.UncaughtExceptionHandler mDfltExceptionHandler;
    private final List<ReportSender> mReportSenders = new ArrayList();
    private final SharedPreferences prefs;

    public final class ReportBuilder {
        /* access modifiers changed from: private */
        public Map<String, String> mCustomData;
        /* access modifiers changed from: private */
        public boolean mEndsApplication = false;
        /* access modifiers changed from: private */
        public Throwable mException;
        /* access modifiers changed from: private */
        public boolean mForceSilent = false;
        /* access modifiers changed from: private */
        public String mMessage;
        /* access modifiers changed from: private */
        public Thread mUncaughtExceptionThread;

        public ReportBuilder() {
        }

        private void initCustomData() {
            if (this.mCustomData == null) {
                this.mCustomData = new HashMap();
            }
        }

        /* access modifiers changed from: private */
        public ReportBuilder uncaughtExceptionThread(Thread thread) {
            this.mUncaughtExceptionThread = thread;
            return this;
        }

        public ReportBuilder customData(String str, String str2) {
            initCustomData();
            this.mCustomData.put(str, str2);
            return this;
        }

        public ReportBuilder customData(Map<String, String> map) {
            initCustomData();
            this.mCustomData.putAll(map);
            return this;
        }

        public ReportBuilder endsApplication() {
            this.mEndsApplication = true;
            return this;
        }

        public ReportBuilder exception(Throwable th) {
            this.mException = th;
            return this;
        }

        public ReportBuilder forceSilent() {
            this.mForceSilent = true;
            return this;
        }

        public ReportBuilder message(String str) {
            this.mMessage = str;
            return this;
        }

        public void send() {
            if (this.mMessage == null && this.mException == null) {
                this.mMessage = "Report requested by developer";
            }
            ErrorReporter.this.report(this);
        }
    }

    private static class TimeHelper {
        /* access modifiers changed from: private */
        public Long initialTimeMillis;

        private TimeHelper() {
        }

        public long getElapsedTime() {
            if (this.initialTimeMillis == null) {
                return 0;
            }
            return System.currentTimeMillis() - this.initialTimeMillis.longValue();
        }

        public void setInitialTimeMillis(long j) {
            this.initialTimeMillis = Long.valueOf(j);
        }
    }

    ErrorReporter(Application application, SharedPreferences sharedPreferences, boolean z) {
        this.mContext = application;
        this.prefs = sharedPreferences;
        this.enabled = z;
        String collectConfiguration = ConfigurationCollector.collectConfiguration(this.mContext);
        Time time = new Time();
        time.setToNow();
        if (Compatibility.getAPILevel() >= 14) {
            ApplicationHelper.registerActivityLifecycleCallbacks(application, new ActivityLifecycleCallbacksCompat() {
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    if (!(activity instanceof BaseCrashReportDialog)) {
                        WeakReference unused = ErrorReporter.this.lastActivityCreated = new WeakReference(activity);
                    }
                }

                public void onActivityDestroyed(Activity activity) {
                }

                public void onActivityPaused(Activity activity) {
                }

                public void onActivityResumed(Activity activity) {
                }

                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                public void onActivityStarted(Activity activity) {
                }

                public void onActivityStopped(Activity activity) {
                }
            });
        }
        this.crashReportDataFactory = new CrashReportDataFactory(this.mContext, sharedPreferences, time, collectConfiguration);
        this.mDfltExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    private boolean containsOnlySilentOrApprovedReports(String[] strArr) {
        for (String isApproved : strArr) {
            if (!this.fileNameParser.isApproved(isApproved)) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public Intent createCrashReportDialogIntent(String str, ReportBuilder reportBuilder) {
        String str2 = ACRA.LOG_TAG;
        Log.d(str2, "Creating DialogIntent for " + str + " exception=" + reportBuilder.mException);
        Intent intent = new Intent(this.mContext, ACRA.getConfig().reportDialogClass());
        intent.putExtra(ACRAConstants.EXTRA_REPORT_FILE_NAME, str);
        intent.putExtra(ACRAConstants.EXTRA_REPORT_EXCEPTION, reportBuilder.mException);
        return intent;
    }

    private void createNotification(String str, ReportBuilder reportBuilder) {
        ACRAConfiguration config = ACRA.getConfig();
        Notification notification = new Notification(config.resNotifIcon(), this.mContext.getText(config.resNotifTickerText()), System.currentTimeMillis());
        CharSequence text = this.mContext.getText(config.resNotifTitle());
        CharSequence text2 = this.mContext.getText(config.resNotifText());
        Log.d(ACRA.LOG_TAG, "Creating Notification for " + str);
        Intent createCrashReportDialogIntent = createCrashReportDialogIntent(str, reportBuilder);
        Application application = this.mContext;
        int i = mNotificationCounter;
        mNotificationCounter = i + 1;
        notification.setLatestEventInfo(this.mContext, text, text2, PendingIntent.getActivity(application, i, createCrashReportDialogIntent, 134217728));
        notification.flags |= 16;
        Intent createCrashReportDialogIntent2 = createCrashReportDialogIntent(str, reportBuilder);
        createCrashReportDialogIntent2.putExtra("FORCE_CANCEL", true);
        notification.deleteIntent = PendingIntent.getActivity(this.mContext, -1, createCrashReportDialogIntent2, 0);
        ((NotificationManager) this.mContext.getSystemService("notification")).notify(666, notification);
    }

    private void deletePendingReports(boolean z, boolean z2, int i) {
        String[] crashReportFiles = new CrashReportFinder(this.mContext).getCrashReportFiles();
        Arrays.sort(crashReportFiles);
        for (int i2 = 0; i2 < crashReportFiles.length - i; i2++) {
            String str = crashReportFiles[i2];
            boolean isApproved = this.fileNameParser.isApproved(str);
            if ((isApproved && z) || (!isApproved && z2)) {
                File file = new File(this.mContext.getFilesDir(), str);
                ACRALog aCRALog = ACRA.log;
                String str2 = ACRA.LOG_TAG;
                aCRALog.d(str2, "Deleting file " + str);
                if (!file.delete()) {
                    String str3 = ACRA.LOG_TAG;
                    Log.e(str3, "Could not delete report : " + file);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void endApplication(Thread thread, Throwable th) {
        boolean z = true;
        boolean z2 = ACRA.getConfig().mode() == ReportingInteractionMode.SILENT || (ACRA.getConfig().mode() == ReportingInteractionMode.TOAST && ACRA.getConfig().forceCloseDialogAfterToast());
        if (thread == null) {
            z = false;
        }
        if (!z || !z2 || this.mDfltExceptionHandler == null) {
            Log.e(ACRA.LOG_TAG, this.mContext.getPackageName() + " fatal error : " + th.getMessage(), th);
            Activity activity = (Activity) this.lastActivityCreated.get();
            if (activity != null) {
                Log.i(ACRA.LOG_TAG, "Finishing the last Activity prior to killing the Process");
                activity.finish();
                Log.i(ACRA.LOG_TAG, "Finished " + activity.getClass());
                this.lastActivityCreated.clear();
            }
            Process.killProcess(Process.myPid());
            System.exit(10);
            return;
        }
        Log.d(ACRA.LOG_TAG, "Handing Exception on to default ExceptionHandler");
        this.mDfltExceptionHandler.uncaughtException(thread, th);
    }

    @Deprecated
    public static ErrorReporter getInstance() {
        return ACRA.getErrorReporter();
    }

    private String getReportFileName(CrashReportData crashReportData) {
        Time time = new Time();
        time.setToNow();
        long millis = time.toMillis(false);
        String property = crashReportData.getProperty(ReportField.IS_SILENT);
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(millis);
        sb.append(property != null ? ACRAConstants.SILENT_SUFFIX : "");
        sb.append(ACRAConstants.REPORTFILE_EXTENSION);
        return sb.toString();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void report(org.acra.ErrorReporter.ReportBuilder r15) {
        /*
            r14 = this;
            boolean r0 = r14.enabled
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            org.acra.ExceptionHandlerInitializer r0 = r14.exceptionHandlerInitializer     // Catch:{ Exception -> 0x000b }
            r0.initializeExceptionHandler(r14)     // Catch:{ Exception -> 0x000b }
            goto L_0x0028
        L_0x000b:
            java.lang.String r0 = org.acra.ACRA.LOG_TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to initlize "
            r1.append(r2)
            org.acra.ExceptionHandlerInitializer r2 = r14.exceptionHandlerInitializer
            r1.append(r2)
            java.lang.String r2 = " from #handleException"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r0, r1)
        L_0x0028:
            boolean r0 = r15.mForceSilent
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x003a
            org.acra.ACRAConfiguration r0 = org.acra.ACRA.getConfig()
            org.acra.ReportingInteractionMode r0 = r0.mode()
        L_0x0038:
            r3 = r2
            goto L_0x0049
        L_0x003a:
            org.acra.ReportingInteractionMode r0 = org.acra.ReportingInteractionMode.SILENT
            org.acra.ACRAConfiguration r3 = org.acra.ACRA.getConfig()
            org.acra.ReportingInteractionMode r3 = r3.mode()
            org.acra.ReportingInteractionMode r4 = org.acra.ReportingInteractionMode.SILENT
            if (r3 == r4) goto L_0x0038
            r3 = r1
        L_0x0049:
            org.acra.ReportingInteractionMode r4 = org.acra.ReportingInteractionMode.TOAST
            if (r0 == r4) goto L_0x0062
            org.acra.ACRAConfiguration r4 = org.acra.ACRA.getConfig()
            int r4 = r4.resToastText()
            if (r4 == 0) goto L_0x0060
            org.acra.ReportingInteractionMode r4 = org.acra.ReportingInteractionMode.NOTIFICATION
            if (r0 == r4) goto L_0x0062
            org.acra.ReportingInteractionMode r4 = org.acra.ReportingInteractionMode.DIALOG
            if (r0 != r4) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r4 = r2
            goto L_0x0063
        L_0x0062:
            r4 = r1
        L_0x0063:
            org.acra.ErrorReporter$TimeHelper r5 = new org.acra.ErrorReporter$TimeHelper
            r6 = 0
            r5.<init>()
            if (r4 == 0) goto L_0x0073
            org.acra.ErrorReporter$3 r7 = new org.acra.ErrorReporter$3
            r7.<init>(r5)
            r7.start()
        L_0x0073:
            org.acra.collector.CrashReportDataFactory r8 = r14.crashReportDataFactory
            java.lang.String r9 = r15.mMessage
            java.lang.Throwable r10 = r15.mException
            java.util.Map r11 = r15.mCustomData
            boolean r12 = r15.mForceSilent
            java.lang.Thread r13 = r15.mUncaughtExceptionThread
            org.acra.collector.CrashReportData r7 = r8.createCrashData(r9, r10, r11, r12, r13)
            java.lang.String r12 = r14.getReportFileName(r7)
            r14.saveCrashReportFile(r12, r7)
            boolean r7 = r15.mEndsApplication
            if (r7 == 0) goto L_0x00af
            org.acra.ACRAConfiguration r7 = org.acra.ACRA.getConfig()
            boolean r7 = r7.sendReportsAtShutdown()
            if (r7 != 0) goto L_0x00af
            java.lang.Thread r7 = r15.mUncaughtExceptionThread
            java.lang.Throwable r8 = r15.mException
            r14.endApplication(r7, r8)
        L_0x00af:
            org.acra.ReportingInteractionMode r7 = org.acra.ReportingInteractionMode.SILENT
            if (r0 == r7) goto L_0x00d1
            org.acra.ReportingInteractionMode r7 = org.acra.ReportingInteractionMode.TOAST
            if (r0 == r7) goto L_0x00d1
            android.content.SharedPreferences r7 = r14.prefs
            java.lang.String r8 = "acra.alwaysaccept"
            boolean r7 = r7.getBoolean(r8, r2)
            if (r7 == 0) goto L_0x00c2
            goto L_0x00d1
        L_0x00c2:
            org.acra.ReportingInteractionMode r3 = org.acra.ReportingInteractionMode.NOTIFICATION
            if (r0 != r3) goto L_0x00e7
            java.lang.String r3 = org.acra.ACRA.LOG_TAG
            java.lang.String r7 = "Creating Notification."
            android.util.Log.d(r3, r7)
            r14.createNotification(r12, r15)
            goto L_0x00e7
        L_0x00d1:
            java.lang.String r6 = org.acra.ACRA.LOG_TAG
            java.lang.String r7 = "About to start ReportSenderWorker from #handleException"
            android.util.Log.d(r6, r7)
            org.acra.SendWorker r6 = r14.startSendingReports(r3, r1)
            org.acra.ReportingInteractionMode r3 = org.acra.ReportingInteractionMode.SILENT
            if (r0 != r3) goto L_0x00e7
            boolean r3 = r15.mEndsApplication
            if (r3 != 0) goto L_0x00e7
            return
        L_0x00e7:
            r10 = r6
            if (r4 == 0) goto L_0x00f4
            toastWaitEnded = r2
            org.acra.ErrorReporter$4 r3 = new org.acra.ErrorReporter$4
            r3.<init>(r5)
            r3.start()
        L_0x00f4:
            org.acra.ReportingInteractionMode r3 = org.acra.ReportingInteractionMode.DIALOG
            if (r0 != r3) goto L_0x0104
            android.content.SharedPreferences r0 = r14.prefs
            java.lang.String r3 = "acra.alwaysaccept"
            boolean r0 = r0.getBoolean(r3, r2)
            if (r0 != 0) goto L_0x0104
            r11 = r1
            goto L_0x0105
        L_0x0104:
            r11 = r2
        L_0x0105:
            org.acra.ErrorReporter$5 r0 = new org.acra.ErrorReporter$5
            r8 = r0
            r9 = r14
            r13 = r15
            r8.<init>(r10, r11, r12, r13)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.acra.ErrorReporter.report(org.acra.ErrorReporter$ReportBuilder):void");
    }

    private void saveCrashReportFile(String str, CrashReportData crashReportData) {
        try {
            String str2 = ACRA.LOG_TAG;
            Log.d(str2, "Writing crash report file " + str + ".");
            new CrashReportPersister(this.mContext).store(crashReportData, str);
        } catch (Exception e) {
            Log.e(ACRA.LOG_TAG, "An error occurred while writing the report file...", e);
        }
    }

    @Deprecated
    public void addCustomData(String str, String str2) {
        this.crashReportDataFactory.putCustomData(str, str2);
    }

    public void addReportSender(ReportSender reportSender) {
        this.mReportSenders.add(reportSender);
    }

    public void checkReportsOnApplicationStart() {
        if (ACRA.getConfig().deleteOldUnsentReportsOnApplicationStart()) {
            long j = (long) this.prefs.getInt(ACRA.PREF_LAST_VERSION_NR, 0);
            PackageInfo packageInfo = new PackageManagerWrapper(this.mContext).getPackageInfo();
            if (packageInfo != null) {
                if (((long) packageInfo.versionCode) > j) {
                    deletePendingReports();
                }
                SharedPreferences.Editor edit = this.prefs.edit();
                edit.putInt(ACRA.PREF_LAST_VERSION_NR, packageInfo.versionCode);
                edit.commit();
            }
        }
        ReportingInteractionMode mode = ACRA.getConfig().mode();
        if ((mode == ReportingInteractionMode.NOTIFICATION || mode == ReportingInteractionMode.DIALOG) && ACRA.getConfig().deleteUnapprovedReportsOnApplicationStart()) {
            deletePendingNonApprovedReports(true);
        }
        String[] crashReportFiles = new CrashReportFinder(this.mContext).getCrashReportFiles();
        if (crashReportFiles != null && crashReportFiles.length > 0) {
            boolean containsOnlySilentOrApprovedReports = containsOnlySilentOrApprovedReports(crashReportFiles);
            if (!(mode == ReportingInteractionMode.SILENT || mode == ReportingInteractionMode.TOAST)) {
                if (!containsOnlySilentOrApprovedReports) {
                    return;
                }
                if (!(mode == ReportingInteractionMode.NOTIFICATION || mode == ReportingInteractionMode.DIALOG)) {
                    return;
                }
            }
            if (mode == ReportingInteractionMode.TOAST && !containsOnlySilentOrApprovedReports) {
                ToastSender.sendToast(this.mContext, ACRA.getConfig().resToastText(), 1);
            }
            Log.v(ACRA.LOG_TAG, "About to start ReportSenderWorker from #checkReportOnApplicationStart");
            startSendingReports(false, false);
        }
    }

    public void clearCustomData() {
        this.crashReportDataFactory.clearCustomData();
    }

    /* access modifiers changed from: package-private */
    public void deletePendingNonApprovedReports(boolean z) {
        deletePendingReports(false, true, z ? 1 : 0);
    }

    /* access modifiers changed from: package-private */
    public void deletePendingReports() {
        deletePendingReports(true, true, 0);
    }

    public String getCustomData(String str) {
        return this.crashReportDataFactory.getCustomData(str);
    }

    public void handleException(Throwable th) {
        reportBuilder().exception(th).send();
    }

    public void handleException(Throwable th, boolean z) {
        ReportBuilder exception = reportBuilder().exception(th);
        if (z) {
            exception.endsApplication();
        }
        exception.send();
    }

    public void handleSilentException(Throwable th) {
        String str;
        String str2;
        if (this.enabled) {
            reportBuilder().exception(th).forceSilent().send();
            str = ACRA.LOG_TAG;
            str2 = "ACRA sent Silent report.";
        } else {
            str = ACRA.LOG_TAG;
            str2 = "ACRA is disabled. Silent report not sent.";
        }
        Log.d(str, str2);
    }

    public String putCustomData(String str, String str2) {
        return this.crashReportDataFactory.putCustomData(str, str2);
    }

    public void removeAllReportSenders() {
        this.mReportSenders.clear();
    }

    public String removeCustomData(String str) {
        return this.crashReportDataFactory.removeCustomData(str);
    }

    public void removeReportSender(ReportSender reportSender) {
        this.mReportSenders.remove(reportSender);
    }

    public void removeReportSenders(Class<?> cls) {
        if (ReportSender.class.isAssignableFrom(cls)) {
            for (ReportSender next : this.mReportSenders) {
                if (cls.isInstance(next)) {
                    this.mReportSenders.remove(next);
                }
            }
        }
    }

    public ReportBuilder reportBuilder() {
        return new ReportBuilder();
    }

    public void setDefaultReportSenders() {
        ACRAConfiguration config = ACRA.getConfig();
        Application application = ACRA.getApplication();
        removeAllReportSenders();
        if (!"".equals(config.mailTo())) {
            String str = ACRA.LOG_TAG;
            Log.w(str, application.getPackageName() + " reports will be sent by email (if accepted by user).");
            setReportSender(new EmailIntentSender(application));
        } else if (!new PackageManagerWrapper(application).hasPermission("android.permission.INTERNET")) {
            String str2 = ACRA.LOG_TAG;
            Log.e(str2, application.getPackageName() + " should be granted permission " + "android.permission.INTERNET" + " if you want your crash reports to be sent. If you don't want to add this permission to your application you can also enable sending reports by email. If this is your will then provide your email address in @ReportsCrashes(mailTo=\"your.account@domain.com\"");
        } else if (config.formUri() != null && !"".equals(config.formUri())) {
            setReportSender(new HttpSender(ACRA.getConfig().httpMethod(), ACRA.getConfig().reportType(), (Map<ReportField, String>) null));
        }
    }

    public void setEnabled(boolean z) {
        String str = ACRA.LOG_TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("ACRA is ");
        sb.append(z ? "enabled" : "disabled");
        sb.append(" for ");
        sb.append(this.mContext.getPackageName());
        Log.i(str, sb.toString());
        this.enabled = z;
    }

    public void setExceptionHandlerInitializer(ExceptionHandlerInitializer exceptionHandlerInitializer2) {
        if (exceptionHandlerInitializer2 == null) {
            exceptionHandlerInitializer2 = NULL_EXCEPTION_HANDLER_INITIALIZER;
        }
        this.exceptionHandlerInitializer = exceptionHandlerInitializer2;
    }

    public void setReportSender(ReportSender reportSender) {
        removeAllReportSenders();
        addReportSender(reportSender);
    }

    /* access modifiers changed from: package-private */
    public SendWorker startSendingReports(boolean z, boolean z2) {
        SendWorker sendWorker = new SendWorker(this.mContext, this.mReportSenders, z, z2);
        sendWorker.start();
        return sendWorker;
    }

    public void uncaughtException(Thread thread, Throwable th) {
        try {
            if (this.enabled) {
                String str = ACRA.LOG_TAG;
                Log.e(str, "ACRA caught a " + th.getClass().getSimpleName() + " for " + this.mContext.getPackageName(), th);
                Log.d(ACRA.LOG_TAG, "Building report");
                reportBuilder().uncaughtExceptionThread(thread).exception(th).endsApplication().send();
            } else if (this.mDfltExceptionHandler != null) {
                String str2 = ACRA.LOG_TAG;
                Log.e(str2, "ACRA is disabled for " + this.mContext.getPackageName() + " - forwarding uncaught Exception on to default ExceptionHandler");
                this.mDfltExceptionHandler.uncaughtException(thread, th);
            } else {
                String str3 = ACRA.LOG_TAG;
                Log.e(str3, "ACRA is disabled for " + this.mContext.getPackageName() + " - no default ExceptionHandler");
                String str4 = ACRA.LOG_TAG;
                Log.e(str4, "ACRA caught a " + th.getClass().getSimpleName() + " for " + this.mContext.getPackageName(), th);
            }
        } catch (Throwable unused) {
            if (this.mDfltExceptionHandler != null) {
                this.mDfltExceptionHandler.uncaughtException(thread, th);
            }
        }
    }
}
