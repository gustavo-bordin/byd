package br.com.rory.electro.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import com.rory.electro.p000native.NativeLoader;

public class RestarterJobService extends JobService {
    static {
        NativeLoader.classesInit0(19);
    }

    private native void a(JobParameters jobParameters);

    public static native void a(Context context);

    public native boolean onStartJob(JobParameters jobParameters);

    public native boolean onStopJob(JobParameters jobParameters);
}
