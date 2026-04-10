package com.xiaomi.camera.mivi.qcom;

import A.I;
import A.N2;
import A.O1;
import A.RunnableC0567h0;
import A.ThreadFactoryC0575i3;
import Bg.l;
import android.annotation.SuppressLint;
import android.os.Handler;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.qcom.bean.RequestData;
import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ICameraImageReceiver {
    public static final int RELEASE_DELAY_TIME = 15000;
    private final String TAG;
    protected Handler mCallbackHandler;
    protected RequestCallback mRequestCallback;
    protected final Executor mRequestExecutor;
    protected StateCallback mStateCallback;
    protected RequestData mPrepareRequestData = null;
    protected RequestData mConfigureRequestData = null;
    protected AtomicBoolean mIsSubmitting = new AtomicBoolean(false);
    protected final Object mLock = new Object();
    private final Object mPrepareLock = new Object();
    public Runnable mReleaseTask = new RunnableC0567h0(this, 26);

    public interface RequestCallback {
        void onFail(ResultImageData resultImageData, String str);

        void onSuccess(ResultImageData resultImageData, String str);
    }

    public interface StateCallback {
        void onIdle();
    }

    @SuppressLint({"ThreadUsage"})
    public ICameraImageReceiver(String str) {
        this.TAG = N2.g("ICameraImageReceiver-", str);
        if (MIVISDKConfig.getInstance().isMiuiCamera()) {
            this.mRequestExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0575i3(N2.g("CameraImageReceiver-", str), 5));
        } else {
            this.mRequestExecutor = Executors.newSingleThreadExecutor();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        l.u(MIVISDKConfig.getInstance().getCameraWorkScheduler(), new O1(this, 26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$request$1(RequestData requestData, String str) {
        Log.i(this.TAG, "request: " + requestData.getImageName(), new Object[0]);
        removeReleaseTask();
        doRequest(requestData, str);
        this.mIsSubmitting.set(false);
    }

    public abstract void doRequest(RequestData requestData, String str);

    public abstract String getMockCameraSizeInfo();

    public boolean isRequestDataMatch(RequestData requestData) {
        boolean zEquals;
        synchronized (this.mLock) {
            try {
                RequestData requestData2 = this.mPrepareRequestData;
                zEquals = requestData2 != null ? Objects.equals(requestData, requestData2) : Objects.equals(requestData, this.mConfigureRequestData);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zEquals;
    }

    public abstract boolean isWorking();

    public final void postReleaseTask() {
        LogK.d(this.TAG, "postReleaseTask: after(ms) 15000");
        this.mCallbackHandler.removeCallbacks(this.mReleaseTask);
        this.mCallbackHandler.postDelayed(this.mReleaseTask, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
    }

    public abstract boolean prepareSync(RequestData requestData);

    public abstract void releaseAll();

    public final void removeReleaseTask() {
        LogK.d(this.TAG, "removeReleaseTask posting release task");
        this.mCallbackHandler.removeCallbacks(this.mReleaseTask);
    }

    public void request(RequestData requestData, String str) {
        this.mIsSubmitting.set(true);
        synchronized (this.mPrepareLock) {
            this.mPrepareRequestData = requestData;
            this.mRequestExecutor.execute(new I(3, this, requestData, str));
        }
    }

    public void setRequestCallback(RequestCallback requestCallback) {
        this.mRequestCallback = requestCallback;
    }

    public void setStateCallback(StateCallback stateCallback) {
        this.mStateCallback = stateCallback;
    }
}
