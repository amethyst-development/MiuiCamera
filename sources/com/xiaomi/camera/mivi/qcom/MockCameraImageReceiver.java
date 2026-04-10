package com.xiaomi.camera.mivi.qcom;

import A.C0589l2;
import A.H1;
import A.N;
import A.N2;
import A.O;
import A.Q;
import A.RunnableC0650y;
import A.W;
import A.X;
import V1.A;
import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.qcom.ICameraImageReceiver;
import com.xiaomi.camera.mivi.qcom.bean.CallbackDataMetadataKey;
import com.xiaomi.camera.mivi.qcom.bean.ImageData;
import com.xiaomi.camera.mivi.qcom.bean.RequestData;
import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import d6.I;
import d6.K;
import d6.s;
import j6.C2797b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.StringJoiner;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.C2862b;
import o0.C3074b;

/* JADX INFO: loaded from: classes5.dex */
public class MockCameraImageReceiver extends ICameraImageReceiver {
    private static final int MAX_PREPARE_RETRY_COUNT = 3;
    private final String TAG;
    private CameraDevice mCameraDevice;
    private CameraManager mCameraManager;
    private CameraCaptureSession.StateCallback mCaptureSessionStateCallback;
    private final HashMap<Long, List<ImageInfo>> mImageListMap;
    private List<ImageReader> mImageReaderList;
    private AtomicBoolean mIsPreparing;
    private int mMaxAcquireImageSize;
    private String mMockCameraID;
    private Semaphore mProcessSemaphore;
    private final HashMap<Long, ResultImageData> mResultImageDataHashMap;
    private Object mResultLock;
    private CameraCaptureSession mSession;
    private final HashMap<Long, Long> mShotTimestampMap;
    private volatile int mState;

    public class ImageInfo {
        private final Image mImage;
        private int mIndex;

        public ImageInfo(Image image, int i10) {
            this.mImage = image;
            this.mIndex = i10;
        }

        public Image getImage() {
            return this.mImage;
        }

        public int getIndex() {
            return this.mIndex;
        }
    }

    public MockCameraImageReceiver(Context context, @NonNull String str, int i10) {
        super(str);
        this.mMockCameraID = null;
        this.mImageReaderList = new ArrayList();
        this.mMaxAcquireImageSize = 30;
        this.mResultLock = new Object();
        this.mResultImageDataHashMap = new HashMap<>();
        this.mShotTimestampMap = new HashMap<>();
        this.mImageListMap = new HashMap<>();
        this.mIsPreparing = new AtomicBoolean(false);
        this.mState = 0;
        this.mProcessSemaphore = new Semaphore(1);
        this.mCaptureSessionStateCallback = new CameraCaptureSession.StateCallback() { // from class: com.xiaomi.camera.mivi.qcom.MockCameraImageReceiver.2
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            @JacocoForceIgnore
            public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
                Log.e(MockCameraImageReceiver.this.TAG, "onConfigureFailed", new Object[0]);
                MockCameraImageReceiver.this.fallbackState(2);
                synchronized (MockCameraImageReceiver.this.mLock) {
                    MockCameraImageReceiver.this.mLock.notifyAll();
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
                Log.i(MockCameraImageReceiver.this.TAG, "onConfigured", new Object[0]);
                MockCameraImageReceiver.this.setState(4);
                MockCameraImageReceiver.this.mSession = cameraCaptureSession;
                synchronized (MockCameraImageReceiver.this.mLock) {
                    MockCameraImageReceiver.this.mLock.notifyAll();
                }
            }
        };
        this.TAG = N2.g("MockCameraImageReceiver-", str);
        this.mCameraManager = (CameraManager) context.getSystemService("camera");
        this.mMockCameraID = str;
        this.mMaxAcquireImageSize = i10;
        HandlerThread handlerThread = new HandlerThread("MockCameraImageReceiver-" + this.mMockCameraID);
        handlerThread.start();
        this.mCallbackHandler = new Handler(handlerThread.getLooper());
    }

    private void checkFinishState() {
        synchronized (this.mLock) {
            try {
                if (this.mState == 5 && isEmptyResultImageData()) {
                    Log.d(this.TAG, "tryFinish: all pending request is finished", new Object[0]);
                    setState(6);
                }
                if (isEmptyResultImageData()) {
                    postReleaseTask();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ICameraImageReceiver.StateCallback stateCallback = this.mStateCallback;
        if (stateCallback != null) {
            stateCallback.onIdle();
        }
    }

    private void clearConfigureData() {
        synchronized (this.mLock) {
            Log.d(this.TAG, "clearConfigureData: ", new Object[0]);
            this.mPrepareRequestData = null;
            this.mConfigureRequestData = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        synchronized (this.mLock) {
            Log.d(this.TAG, "clearData: ", new Object[0]);
            this.mShotTimestampMap.clear();
            this.mImageListMap.clear();
            clearResultImageData();
        }
    }

    private void clearResultImageData() {
        Log.d(this.TAG, "E: clearResultImageData", new Object[0]);
        synchronized (this.mResultLock) {
            try {
                if (this.mResultImageDataHashMap.size() > 0) {
                    Log.d(this.TAG, "clear ParallelTaskHashMap", new Object[0]);
                    this.mResultImageDataHashMap.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d(this.TAG, "X: clearResultImageData", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeCamera() {
        setState(0);
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.mCameraDevice = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fallbackState(int i10) {
        if (i10 <= this.mState) {
            setState(i10);
            return;
        }
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        Log.d(str, X.g(i10, this.mState, "fallbackState: can not fallback state ", " which large then current state ", "."), new Object[0]);
    }

    private ResultImageData getResultImageData(long j10) {
        ResultImageData resultImageData;
        synchronized (this.mResultLock) {
            try {
                resultImageData = this.mResultImageDataHashMap.get(Long.valueOf(j10));
                if (resultImageData != null) {
                    Log.d(this.TAG, LogPrefixUtil.getPrefix(resultImageData.getPictureName()) + String.format(Locale.ENGLISH, "getResultImageData: shootingTs: %d, resultImageData: %s, mResultImageDataHashMap.size: %d", Long.valueOf(j10), resultImageData, Integer.valueOf(this.mResultImageDataHashMap.size())), new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return resultImageData;
    }

    private boolean isEmptyResultImageData() {
        boolean zIsEmpty;
        synchronized (this.mResultLock) {
            zIsEmpty = this.mResultImageDataHashMap.isEmpty();
        }
        return zIsEmpty;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public void join(long j10, long j11) {
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        StringBuilder sbC = C0589l2.c(j10, "join: notify shutterTs: ", ", shootingTs: ");
        sbC.append(j11);
        Log.i(str, sbC.toString(), new Object[0]);
        synchronized (this.mLock) {
            try {
                if (this.mImageListMap.containsKey(Long.valueOf(j10))) {
                    List<ImageInfo> list = this.mImageListMap.get(Long.valueOf(j10));
                    ResultImageData resultImageData = getResultImageData(j11);
                    if (resultImageData != null) {
                        for (ImageInfo imageInfo : list) {
                            resultImageData.addImage(imageInfo.getImage(), imageInfo.getIndex());
                        }
                    } else {
                        Log.w(this.TAG, "getResultImageData return null", new Object[0]);
                    }
                    list.clear();
                    tryFinish(j11);
                }
                this.mShotTimestampMap.put(Long.valueOf(j10), Long.valueOf(j11));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createCaptureSession$0(int i10, ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 14, null));
        Locale locale = Locale.ENGLISH;
        sb2.append("onImageAvailable: " + imageAcquireNextImage.getFormat() + ", shutterTs: " + imageAcquireNextImage.getTimestamp());
        Log.i(str, sb2.toString(), new Object[0]);
        if (this.mImageReaderList.contains(imageReader)) {
            join(imageAcquireNextImage, i10);
        } else {
            Log.w(this.TAG, "ignore image for releaseSession", new Object[0]);
            imageAcquireNextImage.close();
        }
    }

    private void logInfo(String str) {
        if (MIVISDKConfig.getInstance().isMiuiCamera() && C2797b.f22994j) {
            Log.d(this.TAG, str, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void notifyError(long j10, String str) {
        ResultImageData resultImageData = getResultImageData(j10);
        if (resultImageData != null) {
            String str2 = this.TAG;
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            Locale locale = Locale.ENGLISH;
            sbG.append("notifyError: current state is " + MockCameraState.toString(this.mState) + ", pictureName: " + resultImageData.getPictureName());
            Log.e(str2, sbG.toString(), new Object[0]);
            ICameraImageReceiver.RequestCallback requestCallback = this.mRequestCallback;
            if (requestCallback != null) {
                requestCallback.onFail(resultImageData, str);
            }
        } else {
            String str3 = this.TAG;
            Locale locale2 = Locale.ENGLISH;
            Log.e(str3, Q.e("notifyError: current state is ", MockCameraState.toString(this.mState), ", and ResultImageData is null"), new Object[0]);
        }
        removeResultImageData(j10, str);
        checkFinishState();
    }

    private void notifyPreError(RequestData requestData, String str) {
        ResultImageData resultImageData = new ResultImageData(requestData);
        ICameraImageReceiver.RequestCallback requestCallback = this.mRequestCallback;
        if (requestCallback != null) {
            requestCallback.onFail(resultImageData, str);
        }
    }

    private boolean putResultImageData(long j10, ResultImageData resultImageData, String str) {
        synchronized (this.mResultLock) {
            try {
                if (!this.mResultImageDataHashMap.containsKey(Long.valueOf(j10))) {
                    Log.d(this.TAG, str + String.format(Locale.ENGLISH, "putResultImageData: shootingTs: %d, resultImageData: %s", Long.valueOf(j10), resultImageData), new Object[0]);
                    this.mResultImageDataHashMap.put(Long.valueOf(j10), resultImageData);
                    return true;
                }
                String str2 = this.TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                Locale locale = Locale.ENGLISH;
                sb2.append("putResultImageData : data for " + j10 + " already existed !!!");
                Log.e(str2, sb2.toString(), new Object[0]);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void releaseSession() {
        boolean zIsEmptyResultImageData = isEmptyResultImageData();
        Log.d(this.TAG, O.b("releaseSession: isEmptyResultData: ", zIsEmptyResultImageData), new Object[0]);
        if (zIsEmptyResultImageData) {
            synchronized (this.mLock) {
                try {
                    Iterator<ImageReader> it = this.mImageReaderList.iterator();
                    while (it.hasNext()) {
                        it.next().close();
                    }
                    this.mImageReaderList.clear();
                } finally {
                }
            }
        }
        if (this.mSession != null) {
            try {
                if (MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
                    this.mSession.replaceSessionClose();
                } else {
                    this.mSession.close();
                }
            } catch (IllegalStateException e) {
                Log.e(this.TAG, "releaseSession: " + e.getMessage(), new Object[0]);
            }
            this.mSession = null;
        }
        fallbackState(2);
    }

    private ResultImageData removeResultImageData(long j10, String str) {
        ResultImageData resultImageDataRemove;
        synchronized (this.mResultLock) {
            resultImageDataRemove = this.mResultImageDataHashMap.remove(Long.valueOf(j10));
            String str2 = this.TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            Locale locale = Locale.ENGLISH;
            sb2.append("removeResultImageData: shootingTs: " + j10 + ", mResultImageDataHashMap size(after removed): " + this.mResultImageDataHashMap.size());
            Log.d(str2, sb2.toString(), new Object[0]);
        }
        return resultImageDataRemove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i10) {
        Log.d(this.TAG, N.g("setState: ", MockCameraState.toString(i10), ", caller: ", DumpTrace.getCallers(3)), new Object[0]);
        this.mState = i10;
    }

    @SuppressLint({"ThreadUsage"})
    private void startPrepareTask(Runnable runnable) {
        new Thread(runnable, "MockCameraPrepareThread-" + this.mMockCameraID).start();
    }

    private void swapConfigureData(RequestData requestData) {
        synchronized (this.mLock) {
            this.mConfigureRequestData = requestData;
            this.mPrepareRequestData = null;
        }
    }

    private void tryFinish(long j10) {
        ResultImageData resultImageData = getResultImageData(j10);
        if (resultImageData == null || resultImageData.isDataReady()) {
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 15, resultImageData.getPictureName()));
            Locale locale = Locale.ENGLISH;
            sb2.append("tryFinish:  receive all image and result, shootingTs: " + j10);
            Log.i(str, sb2.toString(), new Object[0]);
            String prefix = LogPrefixUtil.getPrefix(resultImageData.getPictureName());
            ICameraImageReceiver.RequestCallback requestCallback = this.mRequestCallback;
            if (requestCallback != null) {
                requestCallback.onSuccess(resultImageData, prefix);
            }
            removeResultImageData(j10, prefix);
            checkFinishState();
        }
    }

    @JacocoForceIgnore
    private void waitPrepareResultAsync() {
        synchronized (this.mLock) {
            try {
                Log.d(this.TAG, "waitPrepareResultAsync: start wait for MockCamera setup", new Object[0]);
                int i10 = 0;
                while (this.mState < 4 && i10 <= 3) {
                    try {
                        this.mLock.wait();
                        if (i10 == 3) {
                            Log.d(this.TAG, "waitPrepareResultAsync: END", new Object[0]);
                            break;
                        }
                        if (this.mState < 4) {
                            Log.d(this.TAG, "waitPrepareResultAsync: wait 400ms to retry", new Object[0]);
                            this.mLock.wait(400L);
                        }
                        i10++;
                        String str = this.TAG;
                        Locale locale = Locale.ENGLISH;
                        Log.d(str, "waitPrepareResultAsync: retry prepare, retryCount: " + i10 + ", mState: " + MockCameraState.toString(this.mState), new Object[0]);
                        if (this.mState == 0) {
                            setState(1);
                            Log.d(this.TAG, "waitPrepareResultAsync: retry open", new Object[0]);
                            startPrepareTask(new H1(this, 18));
                        } else if (this.mState == 2) {
                            setState(3);
                            Log.d(this.TAG, "waitPrepareResultAsync: retry config", new Object[0]);
                            startPrepareTask(new RunnableC0650y(this, 27));
                        }
                    } catch (InterruptedException e) {
                        Log.w(this.TAG, "waitPrepareResultAsync: fail: " + e.getLocalizedMessage(), new Object[0]);
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void createCaptureSession() {
        try {
            this.mImageReaderList.clear();
            ArrayList arrayList = new ArrayList();
            final int i10 = 0;
            for (ImageData imageData : this.mConfigureRequestData.getImages()) {
                String str = this.TAG;
                Locale locale = Locale.ENGLISH;
                Log.d(str, "createCaptureSession: imageFormat: " + imageData.format + ", width: " + imageData.width + ", height: " + imageData.height + ", mMaxAcquireImageSize: " + this.mMaxAcquireImageSize, new Object[0]);
                ImageReader imageReaderNewInstance = ImageReader.newInstance(imageData.width, imageData.height, imageData.format, this.mMaxAcquireImageSize);
                imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.xiaomi.camera.mivi.qcom.d
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) {
                        this.f18488a.lambda$createCaptureSession$0(i10, imageReader);
                    }
                }, this.mCallbackHandler);
                i10++;
                arrayList.add(imageReaderNewInstance.getSurface());
                this.mImageReaderList.add(imageReaderNewInstance);
            }
            this.mCameraDevice.createCaptureSession(arrayList, this.mCaptureSessionStateCallback, this.mCallbackHandler);
        } catch (Exception e) {
            Log.e(this.TAG, String.format("createCaptureSession: config data: %s, fail: %s", this.mConfigureRequestData, e.getLocalizedMessage()), new Object[0]);
            setState(2);
            synchronized (this.mLock) {
                this.mLock.notifyAll();
            }
        }
    }

    @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver
    public void doRequest(final RequestData requestData, final String str) {
        StringBuilder sb2;
        StringBuilder sb3;
        try {
            try {
                logInfo("doRequest: acquire E " + hashCode());
                this.mProcessSemaphore.acquire();
                logInfo("doRequest: acquire X " + hashCode());
            } catch (InterruptedException e) {
                Log.w(this.TAG, "doRequest: " + e, new Object[0]);
                logInfo(C0589l2.a(this, new StringBuilder("doRequest: release E ")));
                this.mProcessSemaphore.release();
                sb2 = new StringBuilder("doRequest: release X ");
            }
            if (prepareSync(requestData)) {
                Log.i(this.TAG, str + "doRequest: start: " + requestData, new Object[0]);
                if (!putResultImageData(requestData.getTimestampUs(), new ResultImageData(requestData), str)) {
                    Log.w(this.TAG, str + "doRequest: repeating data: " + requestData, new Object[0]);
                    logInfo(C0589l2.a(this, new StringBuilder("doRequest: release E ")));
                    this.mProcessSemaphore.release();
                    sb3 = new StringBuilder("doRequest: release X ");
                } else {
                    if (this.mState >= 4) {
                        setState(5);
                        LogC.v(this.TAG, "doRequest: mImageReaderList size: " + this.mImageReaderList.size(), new Object[0]);
                        try {
                            CaptureRequest.Builder builderCreateCaptureRequest = this.mCameraDevice.createCaptureRequest(2);
                            Iterator<ImageReader> it = this.mImageReaderList.iterator();
                            while (it.hasNext()) {
                                builderCreateCaptureRequest.addTarget(it.next().getSurface());
                            }
                            Log.d(this.TAG, str + String.format(Locale.ENGLISH, "doRequest: data: %s, shootingTs: %d, frameNumber: %d, session id: %d", requestData, Long.valueOf(requestData.getTimestampUs()), Integer.valueOf(requestData.getFrameNumber()), Integer.valueOf(requestData.getSessionId())), new Object[0]);
                            K.e(builderCreateCaptureRequest, s.f21215C3, Integer.valueOf(requestData.getSessionId()));
                            K.e(builderCreateCaptureRequest, s.f21220D3, Integer.valueOf(requestData.getFrameNumber()));
                            K.e(builderCreateCaptureRequest, s.f21377j3, Long.valueOf(requestData.getTimestampUs()));
                            K.e(builderCreateCaptureRequest, s.f21394m3, Long.valueOf(requestData.getTimestampUs()));
                            if (requestData.isHeifCapture()) {
                                K.b(builderCreateCaptureRequest, CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(requestData.getOrientation()), false);
                            }
                            K.b(builderCreateCaptureRequest, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
                            K.b(builderCreateCaptureRequest, CaptureRequest.CONTROL_CAPTURE_INTENT, 2, false);
                            String metadataValueOf = requestData.getMetadataValueOf(CallbackDataMetadataKey.JPEG_QUALITY);
                            if (!TextUtils.isEmpty(metadataValueOf)) {
                                try {
                                    Integer numValueOf = Integer.valueOf(metadataValueOf);
                                    int iIntValue = numValueOf.intValue();
                                    String str2 = this.TAG;
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(str);
                                    sb4.append("doRequest: jpeg_quality: " + numValueOf);
                                    Log.d(str2, sb4.toString(), new Object[0]);
                                    K.b(builderCreateCaptureRequest, CaptureRequest.JPEG_QUALITY, Byte.valueOf((byte) iIntValue), false);
                                } catch (NumberFormatException e2) {
                                    Log.w(this.TAG, str + "doRequest: jpeg_quality:" + e2, new Object[0]);
                                }
                            }
                            final String imageName = requestData.getImageName();
                            if (!TextUtils.isEmpty(imageName)) {
                                String str3 = this.TAG;
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(str);
                                Locale locale = Locale.ENGLISH;
                                sb5.append("doRequest: jpeg_name: " + imageName);
                                Log.d(str3, sb5.toString(), new Object[0]);
                                K.e(builderCreateCaptureRequest, s.f21340c3, imageName);
                            }
                            int iCapture = this.mSession.capture(builderCreateCaptureRequest.build(), new CameraCaptureSession.CaptureCallback() { // from class: com.xiaomi.camera.mivi.qcom.MockCameraImageReceiver.3
                                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                                public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
                                    super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                                    Long l8 = (Long) K.i(captureRequest, s.f21394m3, 57005);
                                    if (l8 == null) {
                                        l8 = (Long) K.i(captureRequest, s.f21377j3, 57005);
                                    }
                                    Log.i(MockCameraImageReceiver.this.TAG, LogPrefixUtil.getPrefix("CAPTURE", 13, imageName) + "onCaptureCompleted: shootingTs: " + l8, new Object[0]);
                                    MockCameraImageReceiver.this.join(totalCaptureResult, l8.longValue());
                                }

                                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                                @JacocoForceIgnore
                                public void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
                                    super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                                    String str4 = MockCameraImageReceiver.this.TAG;
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(str);
                                    Locale locale2 = Locale.ENGLISH;
                                    sb6.append("onCaptureFailed: reason: " + captureFailure.getReason() + ", frameNumber: " + captureFailure.getFrameNumber());
                                    Log.e(str4, sb6.toString(), new Object[0]);
                                    MockCameraImageReceiver.this.fallbackState(4);
                                    MockCameraImageReceiver.this.notifyError(requestData.getTimestampUs(), str);
                                }

                                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                                @JacocoForceIgnore
                                public void onCaptureProgressed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureResult captureResult) {
                                    super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                                    Log.d(MockCameraImageReceiver.this.TAG, W.h(new StringBuilder(), str, "onCaptureProgressed: "), new Object[0]);
                                }

                                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                                public void onCaptureStarted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, long j10, long j11) {
                                    super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
                                    Long l8 = (Long) K.i(captureRequest, s.f21394m3, 57005);
                                    if (l8 == null) {
                                        l8 = (Long) K.i(captureRequest, s.f21377j3, 57005);
                                    }
                                    String str4 = MockCameraImageReceiver.this.TAG;
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append(LogPrefixUtil.getPrefix("CAPTURE", 12, imageName));
                                    Locale locale2 = Locale.ENGLISH;
                                    sb6.append("onCaptureStarted: shootingTs: " + l8 + ", shutterTs: " + j10 + ",frameNumber:" + j11);
                                    Log.i(str4, sb6.toString(), new Object[0]);
                                    MockCameraImageReceiver.this.join(j10, l8.longValue());
                                }
                            }, this.mCallbackHandler);
                            if (MIVISDKConfig.getInstance().isMiuiCamera()) {
                                C2862b.b().getClass();
                                C3074b.H(2, imageName);
                            }
                            Log.i(this.TAG, LogPrefixUtil.getPrefix("CAPTURE", 11, imageName) + "requestId:" + iCapture, new Object[0]);
                        } catch (Exception e4) {
                            Log.e(this.TAG, str + String.format("doRequest: data: %s, request fail: %s", requestData, e4.getLocalizedMessage()), new Object[0]);
                            notifyError(requestData.getTimestampUs(), str);
                        }
                        logInfo(C0589l2.a(this, new StringBuilder("doRequest: release E ")));
                        this.mProcessSemaphore.release();
                        sb2 = new StringBuilder("doRequest: release X ");
                        logInfo(C0589l2.a(this, sb2));
                        return;
                    }
                    Log.e(this.TAG, str + String.format("doRequest: fail: %s, request with the wrong state: %s", requestData, MockCameraState.toString(this.mState)), new Object[0]);
                    notifyError(requestData.getTimestampUs(), str);
                    logInfo(C0589l2.a(this, new StringBuilder("doRequest: release E ")));
                    this.mProcessSemaphore.release();
                    sb3 = new StringBuilder("doRequest: release X ");
                }
            } else {
                Log.e(this.TAG, str + "doRequest: prepare fail: " + requestData, new Object[0]);
                notifyPreError(requestData, str);
                logInfo(C0589l2.a(this, new StringBuilder("doRequest: release E ")));
                this.mProcessSemaphore.release();
                sb3 = new StringBuilder("doRequest: release X ");
            }
            logInfo(C0589l2.a(this, sb3));
        } catch (Throwable th2) {
            logInfo(C0589l2.a(this, new StringBuilder("doRequest: release E ")));
            this.mProcessSemaphore.release();
            logInfo(C0589l2.a(this, new StringBuilder("doRequest: release X ")));
            throw th2;
        }
    }

    @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver
    public String getMockCameraSizeInfo() {
        Locale locale = Locale.ENGLISH;
        return "{\"mMockCameraID\": " + this.mMockCameraID + ", \"mResultImageDataHashMapSize\": " + this.mResultImageDataHashMap.size() + "}";
    }

    @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver
    public boolean isWorking() {
        if (this.mIsSubmitting.get()) {
            Log.d(this.TAG, "isWorking: submitting", new Object[0]);
            return true;
        }
        if (this.mIsPreparing.get()) {
            Log.d(this.TAG, "isWorking: preparing", new Object[0]);
            return true;
        }
        if (this.mState <= 0 || this.mState >= 6 || isEmptyResultImageData()) {
            return false;
        }
        Log.d(this.TAG, "isWorking: mState: " + MockCameraState.toString(this.mState) + ";isEmptyResultImageData:" + isEmptyResultImageData(), new Object[0]);
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public void openCamera() {
        try {
            this.mCameraManager.openCamera(this.mMockCameraID, new CameraDevice.StateCallback() { // from class: com.xiaomi.camera.mivi.qcom.MockCameraImageReceiver.1
                @JacocoForceIgnore
                private void handlerDeviceError() {
                    synchronized (MockCameraImageReceiver.this.mLock) {
                        try {
                            if (MockCameraImageReceiver.this.mCameraDevice != null) {
                                MockCameraImageReceiver.this.closeCamera();
                            }
                            if (!MockCameraImageReceiver.this.mIsPreparing.get()) {
                                MockCameraImageReceiver.this.clearData();
                            }
                            MockCameraImageReceiver.this.setState(0);
                            MockCameraImageReceiver.this.mLock.notifyAll();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onDisconnected(@NonNull CameraDevice cameraDevice) {
                    Log.e(MockCameraImageReceiver.this.TAG, "mockCamera onDisconnected for some exception:" + cameraDevice.getId(), new Object[0]);
                    handlerDeviceError();
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                @JacocoForceIgnore
                public void onError(@NonNull CameraDevice cameraDevice, int i10) {
                    Log.e(MockCameraImageReceiver.this.TAG, "mockCamera onError for some exception:" + cameraDevice.getId() + " error:" + i10, new Object[0]);
                    handlerDeviceError();
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onOpened(@NonNull CameraDevice cameraDevice) {
                    MockCameraImageReceiver.this.setState(2);
                    MockCameraImageReceiver.this.mCameraDevice = cameraDevice;
                    Log.i(MockCameraImageReceiver.this.TAG, "onOpened: " + cameraDevice.getId(), new Object[0]);
                    MockCameraImageReceiver.this.createCaptureSession();
                }
            }, this.mCallbackHandler);
        } catch (CameraAccessException e) {
            Log.e(this.TAG, "mockCamera can't open for exception : " + e.getMessage(), new Object[0]);
            setState(0);
            synchronized (this.mLock) {
                this.mLock.notifyAll();
            }
        }
    }

    @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver
    public boolean prepareSync(RequestData requestData) {
        String prefix = LogPrefixUtil.getPrefix(requestData.getImageName());
        Log.d(this.TAG, androidx.concurrent.futures.a.g(prefix, "prepareSync: E"), new Object[0]);
        String str = this.TAG;
        StringBuilder sbG = androidx.constraintlayout.core.a.g(prefix);
        Locale locale = Locale.ENGLISH;
        sbG.append("prepareSync: mState: " + MockCameraState.toString(this.mState) + ", isPreparing: " + this.mIsPreparing.get());
        Log.d(str, sbG.toString(), new Object[0]);
        if (this.mIsPreparing.get()) {
            waitPrepareResultAsync();
        } else {
            this.mIsPreparing.set(true);
            if (this.mState == 0) {
                Log.d(this.TAG, androidx.concurrent.futures.a.g(prefix, "prepareSync: openCamera"), new Object[0]);
                swapConfigureData(requestData);
                setState(1);
                startPrepareTask(new H1(this, 18));
            } else if (this.mState == 2) {
                Log.d(this.TAG, androidx.concurrent.futures.a.g(prefix, "prepareSync: config"), new Object[0]);
                swapConfigureData(requestData);
                setState(3);
                startPrepareTask(new RunnableC0650y(this, 27));
            } else if (this.mState >= 4 && !requestData.equals(this.mConfigureRequestData)) {
                Log.d(this.TAG, androidx.concurrent.futures.a.g(prefix, "prepareSync: reConfig"), new Object[0]);
                swapConfigureData(requestData);
                releaseSession();
                setState(3);
                startPrepareTask(new RunnableC0650y(this, 27));
            }
            waitPrepareResultAsync();
        }
        boolean z4 = this.mState >= 4;
        if (!z4) {
            this.mConfigureRequestData = null;
        }
        this.mIsPreparing.set(false);
        Log.d(this.TAG, prefix + "prepareSync: X: result: " + z4, new Object[0]);
        return z4;
    }

    @Override // com.xiaomi.camera.mivi.qcom.ICameraImageReceiver
    public void releaseAll() {
        StringBuilder sb2;
        Log.d(this.TAG, "releaseAll: E", new Object[0]);
        try {
            try {
                logInfo("releaseAll: acquire E " + hashCode());
                this.mProcessSemaphore.acquire();
                logInfo("releaseAll: acquire X " + hashCode());
            } catch (InterruptedException e) {
                Log.w(this.TAG, "releaseAll: ", e);
                logInfo(C0589l2.a(this, new StringBuilder("releaseAll: release E ")));
                this.mProcessSemaphore.release();
                sb2 = new StringBuilder("releaseAll: release X ");
            }
            if (6 == this.mState && !this.mIsPreparing.get()) {
                releaseSession();
                closeCamera();
                clearConfigureData();
                clearData();
                logInfo(C0589l2.a(this, new StringBuilder("releaseAll: release E ")));
                this.mProcessSemaphore.release();
                sb2 = new StringBuilder("releaseAll: release X ");
                logInfo(C0589l2.a(this, sb2));
                Log.d(this.TAG, "releaseAll: X", new Object[0]);
                return;
            }
            String str = this.TAG;
            Locale locale = Locale.ENGLISH;
            Log.w(str, "releaseAll: skip because of isPreparing: " + this.mIsPreparing.get() + ", mState: " + MockCameraState.toString(this.mState), new Object[0]);
        } finally {
            logInfo(C0589l2.a(this, new StringBuilder("releaseAll: release E ")));
            this.mProcessSemaphore.release();
            logInfo(C0589l2.a(this, new StringBuilder("releaseAll: release X ")));
        }
    }

    public String toString() {
        StringJoiner stringJoinerAdd = new StringJoiner(", ", "MockCameraImageReceiver[", "]").add("mMockCameraID='" + this.mMockCameraID + "'");
        StringBuilder sb2 = new StringBuilder("mState=");
        sb2.append(MockCameraState.toString(this.mState));
        return stringJoinerAdd.add(sb2.toString()).add("mConfigureRequestData=" + this.mConfigureRequestData).add("mPrepareRequestData=" + this.mPrepareRequestData).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void join(TotalCaptureResult totalCaptureResult, long j10) {
        String str = (String) K.j(totalCaptureResult, I.f20773Z1, 47806);
        String prefix = LogPrefixUtil.getPrefix(str);
        String str2 = this.TAG;
        StringBuilder sbG = androidx.constraintlayout.core.a.g(prefix);
        Locale locale = Locale.ENGLISH;
        sbG.append("join: captureResult shootingTs: " + j10 + ", pictureName: " + str);
        Log.i(str2, sbG.toString(), new Object[0]);
        ResultImageData resultImageData = getResultImageData(j10);
        if (resultImageData != null) {
            resultImageData.setCaptureResult(totalCaptureResult);
            String str3 = (String) K.j(totalCaptureResult, I.f20777a2, 47806);
            if (!TextUtils.isEmpty(str3)) {
                LogK.i(this.TAG, prefix + "join: add MIVI2 exif " + str3);
                resultImageData.setType(1);
                resultImageData.setMetadata(str3);
            }
            tryFinish(j10);
            return;
        }
        Log.e(this.TAG, androidx.concurrent.futures.a.g(prefix, "join: resultData is null "), new Object[0]);
    }

    private void join(Image image, int i10) {
        long jLongValue;
        long timestamp = image.getTimestamp();
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        Log.i(str, A.c(image.getTimestamp(), "join: image shutterTs: "), new Object[0]);
        Image imageQueueImageToPool = ImagePoolAdapter.queueImageToPool(image, i10, 0, true);
        image.close();
        synchronized (this.mLock) {
            try {
                if (this.mShotTimestampMap.containsKey(Long.valueOf(timestamp))) {
                    jLongValue = this.mShotTimestampMap.get(Long.valueOf(timestamp)).longValue();
                    ResultImageData resultImageData = getResultImageData(jLongValue);
                    if (resultImageData != null) {
                        resultImageData.addImage(imageQueueImageToPool, i10);
                        if (resultImageData.isDataReady()) {
                            this.mShotTimestampMap.remove(Long.valueOf(timestamp));
                        }
                    } else {
                        Log.w(this.TAG, "getResultImageData return null", new Object[0]);
                    }
                } else {
                    ImageInfo imageInfo = new ImageInfo(imageQueueImageToPool, i10);
                    if (this.mImageListMap.containsKey(Long.valueOf(timestamp))) {
                        this.mImageListMap.get(Long.valueOf(timestamp)).add(imageInfo);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(imageInfo);
                        this.mImageListMap.put(Long.valueOf(timestamp), arrayList);
                    }
                    jLongValue = 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (jLongValue != 0) {
            tryFinish(jLongValue);
        }
    }
}
