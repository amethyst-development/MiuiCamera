package com.android.camera;

import A.C0644w3;
import A.ThreadFactoryC0575i3;
import com.android.camera.log.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class CameraWorkExecutor extends ThreadPoolExecutor {
    public static final CameraWorkExecutor NORMAL_WORK_EXECUTOR;
    private static final int NORMAL_WORK_EXECUTOR_CORE_POOL_SIZE = 4;
    private static final int NORMAL_WORK_EXECUTOR_KEEP_ALIVE_TIME = 30;
    private static final int NORMAL_WORK_EXECUTOR_MAX_POOL_SIZE = 4;
    private static final String TAG = "CameraWorkExecutor";
    private static final BlockingQueue<Runnable> mWorkQueue = new LinkedBlockingQueue();
    private static final RejectedExecutionHandler sDefaultHandler = new ThreadPoolExecutor.AbortPolicy();

    static {
        CameraWorkExecutor cameraWorkExecutor = new CameraWorkExecutor();
        NORMAL_WORK_EXECUTOR = cameraWorkExecutor;
        cameraWorkExecutor.allowCoreThreadTimeOut(true);
    }

    private CameraWorkExecutor() {
        super(4, 4, 30L, TimeUnit.SECONDS, mWorkQueue, new ThreadFactoryC0575i3("Work", 5), sDefaultHandler);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        int size = mWorkQueue.size();
        if (size > 2) {
            Log.w(TAG, C0644w3.i("execute, work queue size: ", size), new Object[0]);
        }
        super.execute(runnable);
    }
}
