package com.android.camera.statistic;

import Be.f;
import Bg.l;
import V1.A;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import j6.C2797b;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SettingUploadJobService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15886a = 0;

    public static void a(Context context) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null) {
            Log.w("CameraSettingJob", "scheduleJob(): JobScheduler not supported", new Object[0]);
            return;
        }
        jobScheduler.cancel(17495010);
        ComponentName componentName = new ComponentName(context, (Class<?>) SettingUploadJobService.class);
        long j10 = C2797b.f22982Z;
        long j11 = j10 > 0 ? j10 * 1000 : DateUtil.DAY_MILLISECONDS;
        Log.d("CameraSettingJob", A.c(j11, "scheduleSettingUploadJob: minimumLatency = "), new Object[0]);
        if (jobScheduler.schedule(new JobInfo.Builder(17495010, componentName).setRequiredNetworkType(2).setMinimumLatency(j11).setPersisted(true).build()) <= 0) {
            Log.w("CameraSettingJob", "scheduleJob failed: job id is 17495010", new Object[0]);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        Log.d("CameraSettingJob", "Analysis job is scheduled", new Object[0]);
        l.u(CameraSchedulers.sCameraWorkScheduler, new f(12, this, jobParameters));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
