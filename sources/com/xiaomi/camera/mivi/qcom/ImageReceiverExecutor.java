package com.xiaomi.camera.mivi.qcom;

import A.D1;
import A.N2;
import A.X3;
import A3.F;
import A3.H2;
import L3.l;
import P9.o;
import P9.p;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.Image;
import android.os.Process;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.qcom.ICameraImageReceiver;
import com.xiaomi.camera.mivi.qcom.IReProcessor;
import com.xiaomi.camera.mivi.qcom.bean.RequestData;
import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import java.util.LinkedList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import l0.C2862b;
import l4.C;
import o0.C3074b;
import v9.f;

/* JADX INFO: loaded from: classes5.dex */
public class ImageReceiverExecutor {
    public static final int MAX_REPROCESS_CACHE_COUNT = 60;
    private static final int MIVI_PORTRAIT_BUFFER_COUNT = 3;
    private static final String TAG = "ImageReceiverExecutor";
    private Context mContext;
    private IProcessor mIProcessor;
    private Boolean mIsMiShowExist;
    private ICameraImageReceiver.RequestCallback mMockCameraListener;
    private Condition mQueueCondition;
    private ReentrantLock mQueueLock;
    private Thread mReceiveThread;
    private IReProcessor.Callback mReprocessCallback;
    private Thread mReprocessThread;
    private volatile boolean mStop;
    protected LinkedList<RequestData> mRequestDataList = new LinkedList<>();
    protected LinkedList<RequestData> mLowPriorityRequestDataList = new LinkedList<>();
    protected ArrayBlockingQueue<ResultImageData> mResultImageDataQueue = new ArrayBlockingQueue<>(60);
    private Semaphore mReprocessSemaphore = new Semaphore(1);
    private IReProcessor mReprocessProxy = null;

    public ImageReceiverExecutor(Context context) {
        this.mStop = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mQueueLock = reentrantLock;
        this.mQueueCondition = reentrantLock.newCondition();
        this.mMockCameraListener = new ICameraImageReceiver.RequestCallback() { // from class: com.xiaomi.camera.mivi.qcom.ImageReceiverExecutor.1
            @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver.RequestCallback
            public void onFail(ResultImageData resultImageData, String str) {
                Log.e(ImageReceiverExecutor.TAG, str + "onFail: " + resultImageData, new Object[0]);
                if (resultImageData.getPictureName() != null) {
                    MIVICaptureManager.releaseData(resultImageData.getPictureName(), resultImageData.getFrameNumber());
                } else {
                    Log.w(ImageReceiverExecutor.TAG, androidx.concurrent.futures.a.g(str, "onFail: pictureName is not received from mock camera"), new Object[0]);
                }
            }

            @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver.RequestCallback
            public void onSuccess(ResultImageData resultImageData, String str) {
                Log.d(ImageReceiverExecutor.TAG, str + "onSuccess: data: " + resultImageData, new Object[0]);
                try {
                    ImageReceiverExecutor.this.mResultImageDataQueue.put(resultImageData);
                } catch (InterruptedException e) {
                    StringBuilder sbI = H2.i(str, "onSuccess: ");
                    sbI.append(e.getMessage());
                    Log.w(ImageReceiverExecutor.TAG, sbI.toString(), new Object[0]);
                }
            }
        };
        this.mReprocessCallback = new IReProcessor.Callback() { // from class: com.xiaomi.camera.mivi.qcom.ImageReceiverExecutor.2
            @Override // com.xiaomi.camera.mivi.qcom.IReProcessor.Callback
            public void onError(String str) {
                Log.d(ImageReceiverExecutor.TAG, N2.g("onReprocessError: ", str), new Object[0]);
                ImageReceiverExecutor.this.mReprocessSemaphore.release();
            }

            @Override // com.xiaomi.camera.mivi.qcom.IReProcessor.Callback
            public void onSuccess(ResultOutputData resultOutputData, String str) {
                o parallelTaskData = resultOutputData.getParallelTaskData();
                if (parallelTaskData != null) {
                    l.g().c("algo_reprocess_" + parallelTaskData.e);
                }
                Log.d(ImageReceiverExecutor.TAG, "onReprocessSuccess: " + resultOutputData, new Object[0]);
                MIVICaptureManager.notifyFinish(resultOutputData, str);
                ImageReceiverExecutor.this.mReprocessSemaphore.release();
            }
        };
        this.mContext = context.getApplicationContext();
        this.mStop = false;
        if (MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
            return;
        }
        this.mIProcessor = new ImageProcessor();
    }

    private boolean checkMiShowAppExist() {
        ApplicationInfo applicationInfo;
        if (this.mIsMiShowExist == null) {
            try {
                applicationInfo = this.mContext.getPackageManager().getApplicationInfo("com.xiaomi.mihomemanager", 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.d(TAG, "check mi show app exist, e: " + e, new Object[0]);
                applicationInfo = null;
            }
            this.mIsMiShowExist = Boolean.valueOf(applicationInfo != null);
            Log.d(TAG, "check mi show app exist, " + this.mIsMiShowExist + ", appInfo: " + applicationInfo, new Object[0]);
        }
        return this.mIsMiShowExist.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "!supportMIVI3OutputJpeg", type = 0)
    private static void dumpImage(ResultImageData resultImageData, o oVar, String str) {
        if (r9.e.f27880c && r9.e.i() && resultImageData.getImages() != null) {
            r9.e.d(resultImageData.getImages()[0], oVar.f7753W.replace(FUMediaConstants.IMAGE_FORMAT_JPG, ""), str);
        }
    }

    private o getParallelTaskData(ResultImageData resultImageData, boolean z4, String str) {
        o parallelTaskData = MIVICaptureManager.getParallelTaskData(resultImageData.getPictureName(), resultImageData.getFrameNumber(), z4);
        if (!MIVISDKConfig.getInstance().isSupportInfinityQuickSnapshot()) {
            return parallelTaskData;
        }
        Log.d(TAG, str + "startReprocessLoop: parallel task data: " + parallelTaskData + ", isPresentProcessData: " + z4, new Object[0]);
        if (parallelTaskData != null) {
            return parallelTaskData;
        }
        o parallelTaskDataFromSmallJpeg = ParallelTaskDataConverter.instance().readParallelTaskDataFromSmallJpeg(this.mContext, resultImageData.getPictureName());
        Log.e(TAG, str + "startReprocessLoop: read parallel task data: " + parallelTaskDataFromSmallJpeg, new Object[0]);
        if (parallelTaskDataFromSmallJpeg != null || z4 || resultImageData.getPictureName().contains("BURST") || checkMiShowAppExist()) {
            if (parallelTaskDataFromSmallJpeg == null) {
                return parallelTaskDataFromSmallJpeg;
            }
            parallelTaskDataFromSmallJpeg.f7779m0 = true;
            return parallelTaskDataFromSmallJpeg;
        }
        o oVar = new o(Integer.valueOf(resultImageData.getCaptureResult().getCameraId()).intValue(), resultImageData.getImages().length == 3 ? 18 : 16, C.c(resultImageData.getPictureName()), resultImageData.getTimestamp());
        oVar.f7768h = resultImageData.getCaptureResult();
        oVar.f7753W = resultImageData.getPictureName();
        oVar.f7759b0 = resultImageData.getFrameNumber();
        p pVar = new p();
        pVar.f7815M = new f();
        pVar.f7812I = resultImageData.getOutputSize();
        oVar.f7788r = pVar;
        oVar.f7779m0 = true;
        Log.d(TAG, str + "startReprocessLoop: create new parallel task data: " + oVar, new Object[0]);
        return oVar;
    }

    private void initReprocessProxy(o oVar, boolean z4, String str) {
        if (!z4) {
            Log.d(TAG, androidx.concurrent.futures.a.g(str, "bypass reprocess for watermark down"), new Object[0]);
            IReProcessor iReProcessor = this.mReprocessProxy;
            if (iReProcessor == null || !(iReProcessor instanceof BypassReprocessor)) {
                this.mReprocessProxy = new BypassReprocessor();
                return;
            }
            return;
        }
        if (oVar == null || !oVar.f7788r.f7829a) {
            IReProcessor iReProcessor2 = this.mReprocessProxy;
            if (iReProcessor2 == null || !(iReProcessor2 instanceof VtReProcessorProxy)) {
                this.mReprocessProxy = new VtReProcessorProxy();
            }
            Log.d(TAG, androidx.concurrent.futures.a.g(str, "reprocess with VtReProcessorProxy"), new Object[0]);
        } else {
            IReProcessor iReProcessor3 = this.mReprocessProxy;
            if (iReProcessor3 == null || !(iReProcessor3 instanceof CvReProcessor)) {
                this.mReprocessProxy = new CvReProcessor();
            }
            Log.d(TAG, androidx.concurrent.futures.a.g(str, "reprocess with CvReProcessor"), new Object[0]);
        }
        if (oVar != null) {
            l.g().m("algo_reprocess_" + oVar.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2() {
        this.mStop = true;
        this.mReceiveThread.interrupt();
        this.mReprocessThread.interrupt();
        ImageReceiverFactory.getInstance().release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startReprocessLoop$1() {
        while (true) {
            try {
                if (this.mStop) {
                    Log.d(TAG, "stopReprocessLoop", new Object[0]);
                    return;
                }
                ResultImageData resultImageDataTake = this.mResultImageDataQueue.take();
                String prefix = LogPrefixUtil.getPrefix(resultImageDataTake.getPictureName());
                Log.d(TAG, prefix + "startReprocessLoop: mResultImageDataQueue size > " + this.mResultImageDataQueue.size() + ", data: " + resultImageDataTake, new Object[0]);
                if (MIVISDKConfig.getInstance().isMiuiCamera()) {
                    C3074b c3074bB = C2862b.b();
                    String pictureName = resultImageDataTake.getPictureName();
                    c3074bB.getClass();
                    C3074b.H(1, pictureName);
                }
                o parallelTaskData = getParallelTaskData(resultImageDataTake, !MIVISDKConfig.getInstance().isSupportInfinityQuickSnapshot() || resultImageDataTake.getClientId() == Process.myPid(), prefix);
                if (MIVISDKConfig.getInstance().isMiuiCamera() && (parallelTaskData == null || parallelTaskData.f7738G)) {
                    Log.e(TAG, prefix + "startReprocessLoop: parallelTaskData is null or abandon, parellel: " + parallelTaskData + ", start release data: " + resultImageDataTake, new Object[0]);
                    Image[] images = resultImageDataTake.getImages();
                    int length = images.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        Image image = images[i10];
                        image.close();
                        ImagePoolAdapter.releaseImage(image);
                    }
                    MIVICaptureManager.releaseData(resultImageDataTake.getPictureName(), resultImageDataTake.getFrameNumber());
                } else {
                    parallelTaskData.f7797v0 = resultImageDataTake.getImageCount();
                    resultImageDataTake.setParallelTaskData(parallelTaskData);
                    this.mReprocessSemaphore.acquire();
                    if (!MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
                        if (r9.e.d) {
                            dumpImage(resultImageDataTake, parallelTaskData, "algo_done");
                        }
                        this.mIProcessor.process(resultImageDataTake);
                        if (r9.e.e) {
                            dumpImage(resultImageDataTake, parallelTaskData, "filter_done");
                        }
                    }
                    initReprocessProxy(parallelTaskData, true ^ MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg(), prefix);
                    this.mReprocessProxy.submit(resultImageDataTake, this.mReprocessCallback, prefix);
                }
            } catch (InterruptedException e) {
                Log.w(TAG, "startReprocessLoop: " + e.getMessage(), new Object[0]);
                if (this.mStop) {
                    Log.d(TAG, "stopReprocessLoop", new Object[0]);
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$start$0()V */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loop, reason: merged with bridge method [inline-methods] */
    public void lambda$start$0() {
        RequestData requestDataTakeFromList;
        String prefix;
        Log.d(TAG, "loop: start", new Object[0]);
        while (!this.mStop) {
            try {
                requestDataTakeFromList = takeFromList();
            } catch (InterruptedException e) {
                e = e;
                requestDataTakeFromList = null;
            }
            try {
                prefix = LogPrefixUtil.getPrefix(requestDataTakeFromList.getImageName());
            } catch (InterruptedException e2) {
                e = e2;
                Log.w(TAG, "loop: " + e.getMessage(), new Object[0]);
                if (this.mStop) {
                    Log.d(TAG, "stopReceiveLoop: ", new Object[0]);
                    return;
                }
                prefix = "";
            }
            if (requestDataTakeFromList == null) {
                Log.w(TAG, "loop: requestData is null", new Object[0]);
                return;
            }
            Log.d(TAG, prefix + "loop: start submitRequest data: " + requestDataTakeFromList, new Object[0]);
            ImageReceiverFactory.getInstance().submitRequest(requestDataTakeFromList, prefix);
            Log.d(TAG, prefix + "loop: end submitRequest data: " + requestDataTakeFromList, new Object[0]);
        }
        Log.d(TAG, "stopReceiveLoop: ", new Object[0]);
    }

    @SuppressLint({"ThreadUsage"})
    private void startReprocessLoop() {
        Thread thread = new Thread(new X3(this, 18), "MockCameraReprocessThread");
        this.mReprocessThread = thread;
        thread.start();
    }

    private RequestData takeFromList() throws InterruptedException {
        this.mQueueLock.lock();
        RequestData requestDataPoll = null;
        while (true) {
            try {
                if (!this.mRequestDataList.isEmpty()) {
                    requestDataPoll = this.mRequestDataList.poll();
                    Log.d(TAG, LogPrefixUtil.getPrefix(requestDataPoll.getImageName()) + "loop: takeFromList, the size is > " + this.mRequestDataList.size() + ", requestData: " + requestDataPoll, new Object[0]);
                }
                if (requestDataPoll == null && !this.mLowPriorityRequestDataList.isEmpty()) {
                    requestDataPoll = this.mLowPriorityRequestDataList.poll();
                    Log.d(TAG, LogPrefixUtil.getPrefix(requestDataPoll.getImageName()) + "loop: takeFromList, low priority, the size is > " + this.mLowPriorityRequestDataList.size() + ", requestData: " + requestDataPoll, new Object[0]);
                }
                if (requestDataPoll != null) {
                    this.mQueueLock.unlock();
                    return requestDataPoll;
                }
                LogC.v(TAG, "loop: takeFromList, enter wait >>>>>>>>>> ", new Object[0]);
                this.mQueueCondition.await();
                LogC.v(TAG, "loop: takeFromList, left wait <<<<<<<<<< ", new Object[0]);
            } catch (Throwable th2) {
                this.mQueueLock.unlock();
                throw th2;
            }
        }
    }

    public boolean init() {
        return ImageReceiverFactory.getInstance().init(this.mContext, 60, this.mMockCameraListener);
    }

    @JacocoForceIgnore
    public void release() {
        Log.d(TAG, "release: ", new Object[0]);
        Bg.l.u(MIVISDKConfig.getInstance().getCameraWorkScheduler(), new D1(this, 28));
    }

    @SuppressLint({"ThreadUsage"})
    public void start() {
        Thread thread = new Thread(new F(this, 24), "MockCameraReceiveThread");
        this.mReceiveThread = thread;
        thread.start();
        startReprocessLoop();
    }

    public void submitToList(RequestData requestData, String str) {
        this.mQueueLock.lock();
        try {
            if (Process.myPid() == requestData.getClientId()) {
                this.mRequestDataList.add(requestData);
                Log.d(TAG, str + "submitToList: size > " + this.mRequestDataList.size() + ", requestData: " + requestData, new Object[0]);
            } else {
                this.mLowPriorityRequestDataList.add(requestData);
                Log.d(TAG, str + "submitToList: low priority size > " + this.mLowPriorityRequestDataList.size() + ", requestData: " + requestData, new Object[0]);
            }
            LogC.v(TAG, "submitToList: signal", new Object[0]);
            this.mQueueCondition.signal();
            this.mQueueLock.unlock();
        } catch (Throwable th2) {
            this.mQueueLock.unlock();
            throw th2;
        }
    }
}
