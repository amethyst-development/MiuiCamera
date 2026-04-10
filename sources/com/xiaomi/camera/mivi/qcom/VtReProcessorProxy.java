package com.xiaomi.camera.mivi.qcom;

import A.M;
import A.N2;
import A.S;
import A3.H2;
import P9.o;
import android.media.Image;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor;
import com.xiaomi.camera.isp.ISPResult;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.qcom.IReProcessor;
import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import d6.I;
import d6.K;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Locale;
import r9.C3230a;

/* JADX INFO: loaded from: classes5.dex */
public class VtReProcessorProxy extends IReProcessor {
    private static final String TAG = "VtReProcessorProxy";
    private IReProcessor.Callback mCallback;
    private Object mCallbackLock = new Object();
    private ReprocessCallback mReprocessCallback = new ReprocessCallback(this);
    private ResultImageData mResultInputData;
    private ResultOutputData mResultOutputData;

    public static class ReprocessCallback implements ReprocessData.OnDataAvailableListener {
        private WeakReference<VtReProcessorProxy> mVtReProcessorProxyRef;

        public ReprocessCallback(VtReProcessorProxy vtReProcessorProxy) {
            this.mVtReProcessorProxyRef = new WeakReference<>(vtReProcessorProxy);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onEarlyMetaAvailable(ISPResult iSPResult) {
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onError(String str, String str2) {
            if (this.mVtReProcessorProxyRef.get() != null) {
                this.mVtReProcessorProxyRef.get().notifyError(str);
            } else {
                Log.w(VtReProcessorProxy.TAG, "onError: but host VtReProcessorProxy is recycle", new Object[0]);
            }
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onJpegAvailable(byte[] bArr, String str) {
            Log.d(VtReProcessorProxy.TAG, N2.g("onJpegAvailable: ", str), new Object[0]);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        public void onJpegImageAvailable(Image image, String str, boolean z4) {
            Log.d(VtReProcessorProxy.TAG, N2.g("onJpegImageAvailable: ", str), new Object[0]);
            String[] strArrSplit = str.split(File.separator);
            long j10 = Long.parseLong(strArrSplit[0]);
            int i10 = Integer.parseInt(strArrSplit[1]);
            Locale locale = Locale.ENGLISH;
            LogK.i(VtReProcessorProxy.TAG, "onJpegImageAvailable: timestamp = " + j10 + ", index = " + i10);
            if (this.mVtReProcessorProxyRef.get() != null) {
                this.mVtReProcessorProxyRef.get().tryFinish(image, i10, "");
            } else {
                Log.w(VtReProcessorProxy.TAG, "onJpegImageAvailable: but host VtReProcessorProxy is recycle", new Object[0]);
            }
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onTuningImageAvailable(Image image, String str, boolean z4) {
            Log.d(VtReProcessorProxy.TAG, N2.g("onTuningImageAvailable: ", str), new Object[0]);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onYuvAvailable(Image image, String str, boolean z4) {
            Log.d(VtReProcessorProxy.TAG, N2.g("onYuvAvailable: ", str), new Object[0]);
        }
    }

    private void execute(String str) {
        ReprocessData reprocessData;
        String str2;
        o parallelTaskData = this.mResultInputData.getParallelTaskData();
        int i10 = 0;
        for (Image image : this.mResultInputData.getImages()) {
            if (parallelTaskData == null && MIVISDKConfig.getInstance().isMiuiCamera()) {
                Log.w(TAG, "process: no ParallelTaskData found in MIVICaptureManager, timestamp = " + image.getTimestamp(), new Object[0]);
                image.close();
                ImagePoolAdapter.releaseImage(image);
                this.mCallback.onError("skip this capture data");
                return;
            }
            if (image.getFormat() == 35 || image.getFormat() == 17) {
                Boolean bool = (Boolean) K.j(this.mResultInputData.getCaptureResult(), I.f20767X1, 47806);
                Log.d(TAG, str + "process: isHeic > " + bool + "|facing > " + this.mResultInputData.getFacing() + ", image size: " + image.getWidth() + "x" + image.getHeight(), new Object[0]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.mResultInputData.getTimestamp());
                String strG = M.g(sb2, File.separator, i10);
                ReprocessData reprocessData2 = new ReprocessData(image, strG, 0, C3230a.a(this.mResultInputData.getCaptureResult(), strG), this.mResultInputData.getFacing(), this.mResultInputData.getOutputSize().getWidth(), this.mResultInputData.getOutputSize().getHeight(), (bool == null || !bool.booleanValue()) ? 256 : 1212500294, this.mReprocessCallback);
                if (bool == null || !bool.booleanValue()) {
                    reprocessData = reprocessData2;
                    str2 = TAG;
                } else {
                    if (parallelTaskData == null || !parallelTaskData.f7788r.f7804A) {
                        reprocessData = reprocessData2;
                        str2 = TAG;
                    } else {
                        str2 = TAG;
                        Log.d(str2, androidx.concurrent.futures.a.g(str, "process[2]: setRotateOrientationToZero true"), new Object[0]);
                        reprocessData = reprocessData2;
                        reprocessData.setRotateOrientationToZero(true);
                    }
                    if (parallelTaskData != null && parallelTaskData.f7788r.f7828Z) {
                        StringBuilder sbI = H2.i(str, "process[3]: setOrientation ");
                        sbI.append(parallelTaskData.f7788r.f7862w);
                        Log.d(str2, sbI.toString(), new Object[0]);
                        reprocessData.setOrientation(parallelTaskData.f7788r.f7862w);
                    }
                }
                reprocessData.setJpegQuality(parallelTaskData != null ? parallelTaskData.f7788r.f7819Q : 100);
                reprocessData.setImageFromPool(true);
                Log.d(str2, str + "process:[4] " + reprocessData, new Object[0]);
                Log.d(str2, str + "process: submit " + image, new Object[0]);
                VirtualCameraReprocessor.sInstance.get().submit(reprocessData);
            } else {
                Log.d(TAG, androidx.concurrent.futures.a.g(str, "work: bypass with HAL format"), new Object[0]);
                tryFinish(image, i10, str);
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyError(String str) {
        Log.e(TAG, N2.g("notifyError: ", str), new Object[0]);
        releaseData();
        IReProcessor.Callback callback = this.mCallback;
        if (callback != null) {
            callback.onError(str);
        }
    }

    private void releaseData() {
        Log.d(TAG, S.g(4, new StringBuilder("releaseData: ")), new Object[0]);
        this.mResultInputData.release();
        this.mResultInputData = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryFinish(Image image, int i10, String str) {
        synchronized (this.mCallbackLock) {
            try {
                Log.d(TAG, str + "tryFinish: e | image: ts: " + image.getTimestamp() + ", index: " + i10 + ", image size: " + image.getWidth() + "x" + image.getHeight(), new Object[0]);
                this.mResultOutputData.addOutputData(r9.e.h(image), image.getFormat(), image.getWidth(), image.getHeight(), i10);
                image.close();
                ImagePoolAdapter.releaseImage(image);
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
