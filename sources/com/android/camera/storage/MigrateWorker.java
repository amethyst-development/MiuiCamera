package com.android.camera.storage;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.android.camera.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import l4.p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/android/camera/storage/MigrateWorker;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "storage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MigrateWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MigrateWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        l.f(context, "context");
        l.f(workerParams, "workerParams");
    }

    @Override // androidx.work.Worker
    public final ListenableWorker.Result doWork() {
        ListenableWorker.Result resultRetry;
        try {
            if (p.a(this)) {
                Log.d("PhotoDeferredWriter", "migrateToCameraDirectory success", new Object[0]);
                resultRetry = ListenableWorker.Result.success();
            } else {
                Log.w("PhotoDeferredWriter", "migrateToCameraDirectory failed", new Object[0]);
                resultRetry = ListenableWorker.Result.retry();
            }
            l.c(resultRetry);
            return resultRetry;
        } catch (Exception e) {
            Log.w("PhotoDeferredWriter", "migrateToCameraDirectory failed", e);
            ListenableWorker.Result resultRetry2 = ListenableWorker.Result.retry();
            l.c(resultRetry2);
            return resultRetry2;
        }
    }
}
