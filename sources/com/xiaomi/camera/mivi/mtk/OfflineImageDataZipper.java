package com.xiaomi.camera.mivi.mtk;

import A.C0589l2;
import A.M;
import A.S;
import A.W;
import I2.C;
import L3.l;
import P9.o;
import P9.p;
import V1.A;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.isp.ISPResult;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import r9.C3230a;

/* JADX INFO: loaded from: classes5.dex */
public class OfflineImageDataZipper {
    private static final int MAX_WAITING_BUFFER_AND_META_TIME_MS = 30000;
    private static final int MSG_CHECK_TIMEOUT_TASK = 4;
    private static final String TAG = "OfflineImageDataZipper";
    private LongSparseArray<OfflineImageData> mCaptureDataArray;
    private Handler mHandler;
    private IOfflineProcessor mIProcessor;
    private final ReprocessData.OnDataAvailableListener mJpegEncoderListener;
    private final HashMap<Long, o> mParallelTaskHashMap;
    private final ReprocessData.DataStatusCallback mRawDataStatusCallback;
    private final Object mTaskLock;
    private final List<Long> mTimeoutTask;
    private HandlerThread mWorkThread;

    @JacocoForceIgnore
    public static class InstanceHolder {
        public static OfflineImageDataZipper INSTANCE = new OfflineImageDataZipper(0);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ OfflineImageDataZipper(int i10) {
        this();
    }

    @JacocoForceIgnore
    private void assertCondition(boolean z4, @NonNull String str) {
        if (!z4) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTimeoutTask() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d(TAG, "checkTimeoutTask: size = " + this.mParallelTaskHashMap.size(), new Object[0]);
        synchronized (this.mTaskLock) {
            try {
                for (o oVar : this.mParallelTaskHashMap.values()) {
                    long j10 = jCurrentTimeMillis - oVar.f7764f;
                    Log.d(TAG, "checkTimeoutTask: timestamp = " + oVar.f7764f + ", cost " + j10, new Object[0]);
                    if (j10 > 30000) {
                        handTimeoutTask(oVar.e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void closePoolImage(Image image, String str) {
        if (image != null) {
            image.close();
            Log.d(TAG, "closePoolImage:" + str, new Object[0]);
            ImagePool.getHalPoolInstance().releaseImage(image);
        }
    }

    private void doJpeg(o oVar, Image image, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(image.getTimestamp());
        String strG = M.g(sb2, File.separator, i10);
        ReprocessData reprocessDataGenerateReprocessData = generateReprocessData(oVar, image, strG, ReprocessData.REPROCESS_FUNCTION_NONE, false);
        try {
            LogK.d(TAG, "doJpeg: " + strG);
            MizoneReprocessorUtil.getReprocessor().submit(reprocessDataGenerateReprocessData);
        } catch (Exception e) {
            this.mJpegEncoderListener.onError(e.getMessage(), strG);
        }
    }

    private ReprocessData generateReprocessData(o oVar, Image image, String str, int i10, boolean z4) {
        p pVar = oVar.f7788r;
        TotalCaptureResult totalCaptureResult = oVar.f7768h;
        boolean z7 = oVar.f7773j0;
        Log.d(TAG, "generateReprocessData = " + totalCaptureResult + " image|tag = " + image + "|" + str + " reprocessFunction = " + i10 + " isRemosaic = " + (z7 ? 1 : 0), new Object[0]);
        ReprocessData reprocessData = new ReprocessData(image, str, z7 ? 1 : 0, C3230a.a(totalCaptureResult, str), pVar.f7810G, pVar.f7812I.getWidth(), pVar.f7812I.getHeight(), pVar.f7813J, this.mJpegEncoderListener);
        reprocessData.setReprocessFunctionType(i10);
        reprocessData.setJpegQuality(pVar.f7819Q);
        reprocessData.setImageFromPool(z4);
        Log.d(TAG, "isRequireTuningData: " + oVar.f7741J, new Object[0]);
        if (oVar.f7741J) {
            Log.d(TAG, "isRequireTuningData: tuning image = " + oVar.f7742K, new Object[0]);
            reprocessData.setTuningImage(oVar.f7742K);
            reprocessData.setKeepTuningImage(true);
            reprocessData.setTuningImageFromPool(true);
        }
        if (1212500294 == reprocessData.getOutputFormat()) {
            if (pVar.f7804A) {
                reprocessData.setRotateOrientationToZero(true);
            }
            if (pVar.f7828Z) {
                reprocessData.setOrientation(pVar.f7862w);
            }
        }
        reprocessData.setSiqeType(pVar.f7830a0);
        reprocessData.setYuvInputSize(pVar.f7844j.getWidth(), pVar.f7844j.getHeight());
        reprocessData.setRawInputSize(oVar.f7748R, oVar.f7749S);
        reprocessData.setDataStatusCallback(this.mRawDataStatusCallback);
        reprocessData.setImageName(oVar.f7753W);
        return reprocessData;
    }

    public static OfflineImageDataZipper getInstance() {
        return InstanceHolder.INSTANCE;
    }

    private void handTimeoutTask(long j10) {
        this.mTimeoutTask.add(Long.valueOf(j10));
        OfflineImageData offlineImageData = this.mCaptureDataArray.get(j10);
        if (offlineImageData == null || offlineImageData.isDataReady(offlineImageData.isPortrait())) {
            return;
        }
        StringBuilder sbC = C0589l2.c(j10, "release timeout task: ", " imageName =");
        sbC.append(offlineImageData.getImageName());
        LogK.d(TAG, sbC.toString());
        releaseCaptureData(j10);
        MIVICaptureManager.notifyCaptureFailed(offlineImageData.getImageName(), (int) offlineImageData.getFrameNumber(), MIVICaptureManager.SMALL_REASON_CAPTURE_FAILED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDataBeanIfReady(OfflineImageData offlineImageData, boolean z4) {
        byte[] bArrH;
        if (offlineImageData.isDataReady(z4)) {
            Locale locale = Locale.ENGLISH;
            LogK.d(TAG, "handleDataBeanIfReady: dataBean with timestamp " + offlineImageData.getTimestamp() + " is ready");
            sendCheckTimeoutTaskMessage();
            l.g().c("shot_device_capture");
            o parallelTaskData = getParallelTaskData(offlineImageData.getTimestamp());
            if (parallelTaskData == null) {
                return;
            }
            if (parallelTaskData.f7738G) {
                releaseCaptureData(offlineImageData.getTimestamp());
                removeParallelTaskData(offlineImageData.getTimestamp());
                return;
            }
            MIVICaptureManager.notifyDataReady(parallelTaskData.f7759b0, parallelTaskData.f7753W, parallelTaskData.e);
            this.mIProcessor.process(offlineImageData);
            this.mCaptureDataArray.remove(offlineImageData.getTimestamp());
            if (offlineImageData.getDepthImage() != null && (bArrH = r9.e.h(offlineImageData.getDepthImage())) != null) {
                parallelTaskData.a(2, bArrH);
                offlineImageData.getDepthImage().close();
                ImagePool.getHalPoolInstance().releaseImage(offlineImageData.getDepthImage());
            }
            if (offlineImageData.getRawImage() != null) {
                byte[] bArrH2 = r9.e.h(offlineImageData.getRawImage());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(offlineImageData.getRawImage().getTimestamp());
                handleRawImageData(bArrH2, M.g(sb2, File.separator, 3));
                ImagePool.getHalPoolInstance().releaseImage(offlineImageData.getRawImage());
                offlineImageData.getRawImage().close();
            }
            if (offlineImageData.getTuningImage() != null) {
                parallelTaskData.f7742K = offlineImageData.getTuningImage();
            }
            SparseArray<Image> reProcessImages = offlineImageData.getReProcessImages();
            for (int i10 = 0; i10 < reProcessImages.size(); i10++) {
                int iKeyAt = reProcessImages.keyAt(i10);
                if (parallelTaskData.f7788r.f7829a && iKeyAt == 0) {
                    postCvWaterMark(reProcessImages.valueAt(i10), parallelTaskData, iKeyAt);
                } else if (iKeyAt == 0 || iKeyAt == 4) {
                    doJpeg(parallelTaskData, reProcessImages.valueAt(i10), reProcessImages.keyAt(i10));
                }
            }
        }
    }

    private void handleRawImageData(byte[] bArr, String str) {
        String[] strArrSplit = str.split(File.separator);
        long j10 = Long.parseLong(strArrSplit[0]);
        int i10 = Integer.parseInt(strArrSplit[1]);
        LogK.d(TAG, "handleRawImageData: " + j10 + " | " + i10);
        o parallelTaskData = getParallelTaskData(j10);
        if (parallelTaskData != null) {
            parallelTaskData.a(i10, bArr);
            LogK.d(TAG, "handleRawImageData: save raw image start. dataLen=" + bArr.length);
            MIVICaptureManager.notifyFinish(parallelTaskData, "RAW");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTimeoutTask(long j10) {
        return this.mTimeoutTask.contains(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getParallelTaskSize$0(AtomicInteger atomicInteger, Long l8, o oVar) {
        atomicInteger.addAndGet(oVar.c());
    }

    private void postCvWaterMark(Image image, o oVar, int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrG = r9.e.g(image, r9.e.j());
        closePoolImage(image, androidx.concurrent.futures.a.e(i10, ""));
        Log.d(TAG, W.a(jCurrentTimeMillis, "ms", new StringBuilder("onImageProcessed: processCvWatermark getYuvData cost=")), new Object[0]);
        oVar.f7734C = false;
        LogK.d(TAG, "postCvWaterMark: dataLength=" + bArrG.length + ", timestamp =" + oVar.e);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(oVar.e);
        this.mJpegEncoderListener.onJpegAvailable(bArrG, M.g(sb2, File.separator, i10));
    }

    public void addOfflineImageData(long j10, String str, long j11) {
        if (this.mCaptureDataArray.get(j10) == null) {
            this.mCaptureDataArray.append(j10, new OfflineImageData(j10, str, j11));
        }
    }

    public o getParallelTaskData(long j10) {
        o oVar;
        synchronized (this.mTaskLock) {
            oVar = this.mParallelTaskHashMap.get(Long.valueOf(j10));
        }
        if (oVar == null) {
            Log.e(TAG, S.g(3, C0589l2.c(j10, "getParallelTaskData : timestamp ", " is null.caller:")), new Object[0]);
        }
        LogK.d(TAG, "getParallelTaskData : timestamp = " + j10 + " ,parallelTaskData = " + oVar);
        return oVar;
    }

    public String getParallelTaskSize() {
        String str;
        AtomicInteger atomicInteger = new AtomicInteger();
        synchronized (this.mTaskLock) {
            this.mParallelTaskHashMap.forEach(new C(atomicInteger, 1));
            Locale locale = Locale.ENGLISH;
            str = "{\"mParallelTaskHashMap\": " + this.mParallelTaskHashMap.size() + ", \"byteSize\": " + atomicInteger.get() + "}";
        }
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public synchronized void join(final TotalCaptureResult totalCaptureResult, final long j10, final String str, final long j11, final boolean z4) {
        try {
            assertCondition(this.mWorkThread.isAlive() && this.mHandler != null, "Thread already died!");
            this.mHandler.post(new Runnable() { // from class: com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper.2
                @Override // java.lang.Runnable
                public void run() {
                    OfflineImageData offlineImageData = (OfflineImageData) OfflineImageDataZipper.this.mCaptureDataArray.get(j10);
                    if (offlineImageData == null) {
                        offlineImageData = new OfflineImageData(totalCaptureResult, j10);
                        OfflineImageDataZipper.this.mCaptureDataArray.append(j10, offlineImageData);
                    } else {
                        offlineImageData.setResult(totalCaptureResult);
                        offlineImageData.setTimestamp(j10);
                    }
                    offlineImageData.setPortrait(z4);
                    offlineImageData.setImageName(str);
                    offlineImageData.setFrameNumber(j11);
                    o parallelTaskData = OfflineImageDataZipper.this.getParallelTaskData(j10);
                    if (parallelTaskData != null) {
                        parallelTaskData.f7768h = totalCaptureResult;
                        LogK.d(OfflineImageDataZipper.TAG, "setResult: timestamp = " + j10 + " imageName=" + str);
                        OfflineImageDataZipper.this.handleDataBeanIfReady(offlineImageData, z4);
                    }
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void putParallelTaskData(long j10, o oVar) {
        synchronized (this.mTaskLock) {
            try {
                if (this.mParallelTaskHashMap.containsKey(Long.valueOf(j10))) {
                    Log.e(TAG, "putParallelTaskData : data for " + j10 + " already existed !!!", new Object[0]);
                }
                this.mParallelTaskHashMap.put(Long.valueOf(j10), oVar);
                LogK.d(TAG, "putParallelTaskData : timestamp = " + j10 + " ,parallelTaskData.timeStamp = " + oVar.e + " ,size = " + this.mParallelTaskHashMap.size());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void releaseCaptureData(long j10) {
        OfflineImageData offlineImageData = this.mCaptureDataArray.get(j10);
        if (offlineImageData != null) {
            closePoolImage(offlineImageData.getMainImage(), "main");
            closePoolImage(offlineImageData.getTuningImage(), "tuning");
            closePoolImage(offlineImageData.getDepthImage(), "depth");
            closePoolImage(offlineImageData.getSubImage(), "bokeh");
            closePoolImage(offlineImageData.getRawImage(), "raw");
            this.mCaptureDataArray.remove(offlineImageData.getTimestamp());
        }
    }

    public void removeParallelTaskData(long j10) {
        synchronized (this.mTaskLock) {
            this.mParallelTaskHashMap.remove(Long.valueOf(j10));
        }
        StringBuilder sbC = C0589l2.c(j10, "removeParallelTaskData : timestamp =", " size =");
        sbC.append(this.mParallelTaskHashMap.size());
        LogK.d(TAG, sbC.toString());
    }

    public void sendCheckTimeoutTaskMessage() {
        Handler handler;
        if (!this.mWorkThread.isAlive() || (handler = this.mHandler) == null) {
            return;
        }
        handler.removeMessages(4);
        this.mHandler.sendEmptyMessageDelayed(4, 30000L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private OfflineImageDataZipper() {
        this.mTaskLock = new Object();
        this.mParallelTaskHashMap = new HashMap<>();
        this.mTimeoutTask = new ArrayList();
        this.mCaptureDataArray = new LongSparseArray<>(4);
        this.mJpegEncoderListener = new ReprocessData.OnDataAvailableListener() { // from class: com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper.4
            @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
            public void onEarlyMetaAvailable(ISPResult iSPResult) {
            }

            @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
            public void onError(String str, String str2) {
            }

            @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
            public void onJpegAvailable(byte[] bArr, String str) {
                String[] strArrSplit = str.split(File.separator);
                long j10 = Long.parseLong(strArrSplit[0]);
                int i10 = Integer.parseInt(strArrSplit[1]);
                LogK.d(OfflineImageDataZipper.TAG, "onJpegAvailable: " + j10 + " | " + i10);
                o parallelTaskData = OfflineImageDataZipper.this.getParallelTaskData(j10);
                if (parallelTaskData == null) {
                    Log.w(OfflineImageDataZipper.TAG, A.c(j10, "onJpegAvailable: null task data. timestamp="), new Object[0]);
                    return;
                }
                Log.d(OfflineImageDataZipper.TAG, "onJpegAvailable: shotType= " + parallelTaskData.f7760c, new Object[0]);
                parallelTaskData.a(i10, bArr);
                if (!parallelTaskData.g("JPEG")) {
                    Log.d(OfflineImageDataZipper.TAG, "onJpegAvailable: jpeg data isn't ready, save action has been ignored.", new Object[0]);
                    return;
                }
                synchronized (OfflineImageDataZipper.this.mTaskLock) {
                    try {
                        if (OfflineImageDataZipper.this.mParallelTaskHashMap.containsKey(Long.valueOf(j10))) {
                            OfflineImageDataZipper.this.closePoolImage(parallelTaskData.f7742K, "tuning");
                            LogK.d(OfflineImageDataZipper.TAG, "onJpegAvailable: save image start. dataLen=" + bArr.length);
                            MIVICaptureManager.notifyFinish(parallelTaskData, "JPEG");
                        } else {
                            Log.d(OfflineImageDataZipper.TAG, "onJpegAvailable: check again, save request is already launched.", new Object[0]);
                        }
                    } finally {
                    }
                }
            }

            @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
            public void onJpegImageAvailable(Image image, String str, boolean z4) {
            }

            @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
            public void onTuningImageAvailable(Image image, String str, boolean z4) {
            }

            @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
            public void onYuvAvailable(Image image, String str, boolean z4) {
            }
        };
        this.mRawDataStatusCallback = new ReprocessData.DataStatusCallback() { // from class: com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper.5
            @Override // com.xiaomi.camera.imagecodec.ReprocessData.DataStatusCallback
            public void onImageClosed(List<Image> list) {
                for (Image image : list) {
                    if (image != null) {
                        Log.d(OfflineImageDataZipper.TAG, "onOriginalImageClosed: " + image, new Object[0]);
                        image.close();
                        ImagePool.getHalPoolInstance().releaseImage(image);
                    }
                }
            }
        };
        HandlerThread handlerThread = new HandlerThread("OfflineImageDataZipperThread");
        this.mWorkThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mWorkThread.getLooper()) { // from class: com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 4) {
                    OfflineImageDataZipper.this.checkTimeoutTask();
                    return;
                }
                Log.d(OfflineImageDataZipper.TAG, "unexpected msg: " + message.what, new Object[0]);
            }
        };
        this.mIProcessor = new OfflineImageProcessor();
    }

    public void join(final Image image, final int i10, final String str, final long j10, final boolean z4) {
        assertCondition(this.mWorkThread.isAlive() && this.mHandler != null, "Thread already died!");
        this.mHandler.post(new Runnable() { // from class: com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper.3
            @Override // java.lang.Runnable
            public void run() {
                long timestamp = image.getTimestamp();
                if (OfflineImageDataZipper.this.isTimeoutTask(timestamp)) {
                    OfflineImageDataZipper.this.closePoolImage(image, i10 + "");
                    Log.w(OfflineImageDataZipper.TAG, "join: close image for timeout!", new Object[0]);
                    return;
                }
                OfflineImageData offlineImageData = (OfflineImageData) OfflineImageDataZipper.this.mCaptureDataArray.get(timestamp);
                if (offlineImageData == null) {
                    offlineImageData = new OfflineImageData(image, i10, timestamp);
                    OfflineImageDataZipper.this.mCaptureDataArray.append(timestamp, offlineImageData);
                } else {
                    offlineImageData.setImage(image, i10);
                    offlineImageData.setTimestamp(timestamp);
                }
                offlineImageData.setPortrait(z4);
                offlineImageData.setImageName(str);
                offlineImageData.setFrameNumber(j10);
                LogK.d(OfflineImageDataZipper.TAG, "setImage: timestamp = " + timestamp + " resultType =" + i10 + " imageName=" + str);
                OfflineImageDataZipper.this.handleDataBeanIfReady(offlineImageData, z4);
            }
        });
    }
}
