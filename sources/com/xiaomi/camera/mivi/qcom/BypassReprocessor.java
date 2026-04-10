package com.xiaomi.camera.mivi.qcom;

import A.N2;
import android.media.Image;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.pool.ImagePool;
import com.xiaomi.camera.mivi.qcom.IReProcessor;
import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;

/* JADX INFO: loaded from: classes5.dex */
public class BypassReprocessor extends IReProcessor {
    private static final String TAG = "BypassReProcessor";
    private IReProcessor.Callback mCallback;
    private final Object mCallbackLock = new Object();
    private ResultImageData mResultInputData;
    private ResultOutputData mResultOutputData;

    private void execute(String str) {
        if (this.mResultInputData.getParallelTaskData() != null || !MIVISDKConfig.getInstance().isMiuiCamera()) {
            int i10 = 0;
            for (Image image : this.mResultInputData.getImages()) {
                tryFinish(image, i10, str);
                i10++;
            }
            return;
        }
        for (Image image2 : this.mResultInputData.getImages()) {
            Log.w(TAG, "process: no ParallelTaskData found in MIVICaptureManager, timestamp = " + image2.getTimestamp(), new Object[0]);
            image2.close();
            ImagePool.getInstance().releaseImage(image2);
        }
        this.mCallback.onError("skip this capture data " + this.mResultInputData.getTimestamp());
    }

    private void notifyError(String str) {
        Log.e(TAG, N2.g("notifyError: ", str), new Object[0]);
        releaseData();
        IReProcessor.Callback callback = this.mCallback;
        if (callback != null) {
            callback.onError(str);
        }
    }

    private void releaseData() {
        this.mResultInputData.release();
        this.mResultInputData = null;
    }

    private void tryFinish(Image image, int i10, String str) {
        synchronized (this.mCallbackLock) {
            try {
                byte[] bArrH = r9.e.h(image);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("tryFinish: e | image: ts: ");
                sb2.append(image.getTimestamp());
                sb2.append(", index: ");
                sb2.append(i10);
                sb2.append(", image size: ");
                sb2.append(image.getWidth());
                sb2.append("x");
                sb2.append(image.getHeight());
                sb2.append(", dataLen: ");
                sb2.append(bArrH == null ? 0 : bArrH.length);
                Log.i(TAG, sb2.toString(), new Object[0]);
                this.mResultOutputData.addOutputData(bArrH, image.getFormat(), image.getWidth(), image.getHeight(), i10);
                image.close();
                ImagePool.getInstance().releaseImage(image);
                if (this.mResultOutputData.isDataReady()) {
                    releaseData();
                    this.mCallback.onSuccess(this.mResultOutputData, str);
                    Log.d(TAG, str + "tryFinish: x", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.camera.mivi.qcom.IReProcessor
    public void submit(@NonNull ResultImageData resultImageData, @NonNull IReProcessor.Callback callback, String str) {
        this.mResultInputData = resultImageData;
        this.mCallback = callback;
        this.mResultOutputData = new ResultOutputData(resultImageData);
        execute(str);
    }
}
