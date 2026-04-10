package com.xiaomi.camera.mivi.qcom;

import A.M;
import A.S;
import A.W;
import A3.H2;
import P9.o;
import android.media.Image;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor;
import com.xiaomi.camera.isp.ISPResult;
import com.xiaomi.camera.mivi.qcom.IReProcessor;
import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Locale;
import r9.C3230a;

/* JADX INFO: loaded from: classes5.dex */
public class CvReProcessor extends IReProcessor {
    private static final String TAG = "CvReProcessor";
    private IReProcessor.Callback mCallback;
    private Object mCallbackLock = new Object();
    private ReprocessCallback mReprocessCallback = new ReprocessCallback(this);
    private volatile ResultImageData mResultInputData;
    private ResultOutputData mResultOutputData;

    public static class ReprocessCallback implements ReprocessData.OnDataAvailableListener {
        private WeakReference<CvReProcessor> mCvReProcessor;

        public ReprocessCallback(CvReProcessor cvReProcessor) {
            this.mCvReProcessor = new WeakReference<>(cvReProcessor);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onEarlyMetaAvailable(ISPResult iSPResult) {
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onError(String str, String str2) {
            if (this.mCvReProcessor.get() != null) {
                this.mCvReProcessor.get().notifyError(str);
            } else {
                Log.w(CvReProcessor.TAG, "onError: but host VtReProcessorProxy is recycle", new Object[0]);
            }
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onJpegAvailable(byte[] bArr, String str) {
            Log.d(CvReProcessor.TAG, "onJpegAvailable", new Object[0]);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        public void onJpegImageAvailable(Image image, String str, boolean z4) {
            Log.d(CvReProcessor.TAG, "onJpegImageAvailable", new Object[0]);
            String[] strArrSplit = str.split(File.separator);
            long j10 = Long.parseLong(strArrSplit[0]);
            int i10 = Integer.parseInt(strArrSplit[1]);
            Locale locale = Locale.ENGLISH;
            Log.d(CvReProcessor.TAG, "onJpegImageAvailable: timestamp = " + j10 + ", index = " + i10, new Object[0]);
            if (this.mCvReProcessor.get() != null) {
                this.mCvReProcessor.get().tryFinish(image, i10, "");
            } else {
                Log.w(CvReProcessor.TAG, "onJpegImageAvailable: but host CvReProcessor is recycle", new Object[0]);
            }
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onTuningImageAvailable(Image image, String str, boolean z4) {
            Log.d(CvReProcessor.TAG, "onTuningImageAvailable: ", new Object[0]);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public void onYuvAvailable(Image image, String str, boolean z4) {
            Log.d(CvReProcessor.TAG, "onYuvAvailable: ", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void notifyError(String str) {
        synchronized (this.mCallbackLock) {
            try {
                Log.e(TAG, "notifyError: " + str, new Object[0]);
                releaseData();
                IReProcessor.Callback callback = this.mCallback;
                if (callback != null) {
                    callback.onError(str);
                    this.mCallback = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void releaseData() {
        if (this.mResultInputData != null) {
            Log.d(TAG, S.g(4, new StringBuilder("releaseData: ")), new Object[0]);
            this.mResultInputData.release();
            this.mResultInputData = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryFinish(Image image, int i10, String str) {
        synchronized (this.mCallbackLock) {
            try {
                Log.d(TAG, str + "tryFinish: e | image: ts: " + image.getTimestamp() + ", index: " + i10 + ", image size: " + image.getWidth() + "x" + image.getHeight(), new Object[0]);
                this.mResultOutputData.addOutputData(r9.e.h(image), image.getFormat(), image.getWidth(), image.getHeight(), i10);
                image.close();
                ImagePool.getInstance().releaseImage(image);
                if (this.mResultOutputData.isDataReady()) {
                    releaseData();
                    IReProcessor.Callback callback = this.mCallback;
                    if (callback != null) {
                        callback.onSuccess(this.mResultOutputData, str);
                        this.mCallback = null;
                    }
                    Log.d(TAG, str + "tryFinish: x", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.camera.mivi.qcom.IReProcessor
    public void submit(ResultImageData resultImageData, IReProcessor.Callback callback, String str) {
        this.mResultInputData = resultImageData;
        this.mResultOutputData = new ResultOutputData(resultImageData);
        this.mCallback = callback;
        for (int i10 = 0; i10 < resultImageData.getImages().length; i10++) {
            Image image = resultImageData.getImages()[i10];
            int format = image.getFormat();
            if (format != 35 && format != 17) {
                StringBuilder sbI = H2.i(str, "submit format is not yuv, is ");
                sbI.append(image.getFormat());
                Log.d(TAG, sbI.toString(), new Object[0]);
                tryFinish(image, i10, str);
            } else if (i10 == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArrG = r9.e.g(image, r9.e.j());
                Log.d(TAG, W.a(jCurrentTimeMillis, "ms", H2.i(str, "processCvWatermark getYuvData cost=")), new Object[0]);
                this.mResultOutputData.addOutputData(bArrG, image.getFormat(), image.getWidth(), image.getHeight(), i10);
                image.close();
                ImagePool.getInstance().releaseImage(image);
            } else if (i10 == 1) {
                o parallelTaskData = resultImageData.getParallelTaskData();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(resultImageData.getTimestamp());
                String strG = M.g(sb2, File.separator, i10);
                ReprocessData reprocessData = new ReprocessData(image, strG, 0, C3230a.a(resultImageData.getCaptureResult(), strG), resultImageData.getFacing(), resultImageData.getOutputSize().getWidth(), resultImageData.getOutputSize().getHeight(), 256, this.mReprocessCallback);
                reprocessData.setJpegQuality(parallelTaskData.f7788r.f7819Q);
                reprocessData.setImageFromPool(true);
                Log.d(TAG, str + "process: submit " + image, new Object[0]);
                VirtualCameraReprocessor.sInstance.get().submit(reprocessData);
            }
        }
        synchronized (this.mCallbackLock) {
            try {
                if (this.mResultOutputData.isDataReady()) {
                    releaseData();
                    IReProcessor.Callback callback2 = this.mCallback;
                    if (callback2 != null) {
                        callback2.onSuccess(this.mResultOutputData, str);
                        this.mCallback = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
