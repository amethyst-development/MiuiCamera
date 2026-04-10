package com.xiaomi.camera.imagecodec.impl;

import A.C0589l2;
import A.C0644w3;
import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.Image;
import android.media.ImageReader;
import android.media.ImageWriter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.util.Range;
import android.view.Surface;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.concurrent.futures.a;
import com.xiaomi.camera.imagecodec.BaseReprocessor;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ImageReaderHelper;
import com.xiaomi.camera.imagecodec.OutputConfiguration;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.imagecodec.Reprocessor;
import com.xiaomi.engine.Log;
import com.xiaomi.protocol.ICustomCaptureResult;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import org.apache.poi.openxml4j.opc.ContentTypes;

/* JADX INFO: loaded from: classes5.dex */
public class QcomRaw2YuvReprocessor extends BaseReprocessor {
    private static final int MAX_IMAGE_BUFFER_SIZE = 2;
    private static final String TAG = "QcomRaw2YuvReprocessor";
    private String mBackOfflineCameraId;
    private final Object mCameraLock;
    private CameraManager mCameraManager;
    private Handler mCameraOperationHandler;
    private HandlerThread mCameraOperationThread;
    private volatile boolean mCreatingReprocessSession;
    private ReprocessData mCurrentProcessingData;
    private int mCurrentSessionId;
    private final Object mDataLock;
    private String mFrontOfflineCameraId;
    private boolean mInitialized;
    private InputConfiguration mInputConfiguration;
    private boolean mNeedReopenCamera;
    private CameraDevice mOfflineCameraDevice;
    private CameraCaptureSession mOfflineCaptureSession;
    private Handler mReprocessHandler;
    private ImageWriter mReprocessImageWriter;
    private long mReprocessStartTime;
    private HandlerThread mReprocessThread;
    private Range<Integer> mSessionFpsRange;
    private LinkedList<ReprocessData> mTaskDataList;
    private PowerManager.WakeLock mWakeLock;
    private ImageReader mYuvImageReader;
    private OutputConfiguration mYuvOutputConfiguration;
    public static final Reprocessor.Singleton<QcomRaw2YuvReprocessor> INSTANCE = new Reprocessor.Singleton<QcomRaw2YuvReprocessor>() { // from class: com.xiaomi.camera.imagecodec.impl.QcomRaw2YuvReprocessor.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: create()Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.xiaomi.camera.imagecodec.Reprocessor.Singleton
        public QcomRaw2YuvReprocessor create() {
            return new QcomRaw2YuvReprocessor();
        }
    };
    private static String BACK_OFFLINE_CAMERA_ID_DEFAULT = "300";
    private static String FRONT_OFFLINE_CAMERA_ID_DEFAULT = "301";

    public class ReprocessHandler extends Handler {
        private static final int MSG_CLOSE_OFFLINE_CAMERA = 2;
        private static final int MSG_REPROCESS_IMG = 1;

        public ReprocessHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Log.d(QcomRaw2YuvReprocessor.TAG, "recv MSG_REPROCESS_IMG");
                if (QcomRaw2YuvReprocessor.this.checkConditionIsReady()) {
                    QcomRaw2YuvReprocessor.this.reprocessImage();
                    return;
                }
                return;
            }
            if (i10 != 2) {
                super.handleMessage(message);
                return;
            }
            Log.d(QcomRaw2YuvReprocessor.TAG, "recv MSG_CLOSE_OFFLINE_CAMERA");
            synchronized (QcomRaw2YuvReprocessor.this.mCameraLock) {
                try {
                    if (QcomRaw2YuvReprocessor.this.mOfflineCameraDevice != null) {
                        Log.i(QcomRaw2YuvReprocessor.TAG, "close current OfflineCamera: " + QcomRaw2YuvReprocessor.this.mOfflineCameraDevice);
                        QcomRaw2YuvReprocessor.this.mOfflineCameraDevice.close();
                        QcomRaw2YuvReprocessor.this.mOfflineCameraDevice = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            QcomRaw2YuvReprocessor.this.releaseWakeLock();
        }
    }

    public static /* synthetic */ int access$708(QcomRaw2YuvReprocessor qcomRaw2YuvReprocessor) {
        int i10 = qcomRaw2YuvReprocessor.mCurrentSessionId;
        qcomRaw2YuvReprocessor.mCurrentSessionId = i10 + 1;
        return i10;
    }

    private void acquireWakeLock() {
        if (this.mWakeLock.isHeld()) {
            return;
        }
        Log.d(TAG, "acquireWakeLock");
        this.mWakeLock.acquire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean checkConditionIsReady() {
        synchronized (this.mDataLock) {
            try {
                if (this.mCurrentProcessingData != null) {
                    Log.i(TAG, "checkConditionIsReady: processor is busy!");
                    return false;
                }
                ReprocessData reprocessDataPeek = this.mTaskDataList.peek();
                if (reprocessDataPeek != null) {
                    return !createCaptureSessionIfNeed(reprocessDataPeek);
                }
                Log.w(TAG, "checkConditionIsReady: ignore null request!");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @WorkerThread
    private boolean createCaptureSessionIfNeed(@NonNull ReprocessData reprocessData) {
        synchronized (this.mCameraLock) {
            try {
                if (this.mCreatingReprocessSession) {
                    Log.i(TAG, "creating reprocess session...");
                    return true;
                }
                int height = 0;
                boolean z4 = false;
                Image image = reprocessData.getMainImage().get(0);
                InputConfiguration inputConfiguration = new InputConfiguration(image.getWidth(), image.getHeight(), image.getFormat());
                OutputConfiguration outputConfiguration = new OutputConfiguration(reprocessData.getOutputWidth(), reprocessData.getOutputHeight(), reprocessData.getOutputFormat());
                String str = reprocessData.isFrontCamera() ? this.mFrontOfflineCameraId : this.mBackOfflineCameraId;
                CameraDevice cameraDevice = this.mOfflineCameraDevice;
                if (cameraDevice == null || !str.equals(cameraDevice.getId())) {
                    this.mCreatingReprocessSession = true;
                    CameraDevice cameraDevice2 = this.mOfflineCameraDevice;
                    if (cameraDevice2 == null) {
                        openOfflineCamera(str);
                    } else if (!str.equals(cameraDevice2.getId())) {
                        Log.d(TAG, "createCaptureSessionIfNeed: expected device changed. oldId=" + this.mOfflineCameraDevice.getId() + " newId=" + str);
                        this.mOfflineCameraDevice.close();
                        this.mOfflineCameraDevice = null;
                        this.mNeedReopenCamera = true;
                    }
                    return true;
                }
                int format = outputConfiguration.getFormat();
                OutputConfiguration outputConfiguration2 = this.mYuvOutputConfiguration;
                if (this.mOfflineCaptureSession == null) {
                    z4 = true;
                } else if (!inputConfiguration.equals(this.mInputConfiguration) || !outputConfiguration.equals(outputConfiguration2)) {
                    Locale locale = Locale.ENGLISH;
                    InputConfiguration inputConfiguration2 = this.mInputConfiguration;
                    int width = inputConfiguration2 == null ? 0 : inputConfiguration2.getWidth();
                    InputConfiguration inputConfiguration3 = this.mInputConfiguration;
                    int height2 = inputConfiguration3 == null ? 0 : inputConfiguration3.getHeight();
                    int width2 = inputConfiguration.getWidth();
                    int height3 = inputConfiguration.getHeight();
                    String str2 = format == 35 ? "yuv" : format == 256 ? ContentTypes.EXTENSION_JPG_2 : "heic";
                    int width3 = outputConfiguration2 == null ? 0 : outputConfiguration2.getWidth();
                    if (outputConfiguration2 != null) {
                        height = outputConfiguration2.getHeight();
                    }
                    Log.i(TAG, "recreate session. in: " + width + "x" + height2 + "->" + width2 + "x" + height3 + " " + str2 + " out: " + width3 + "x" + height + "->" + outputConfiguration.getWidth() + "x" + outputConfiguration.getHeight());
                    z4 = true;
                }
                if (z4) {
                    this.mCreatingReprocessSession = true;
                    this.mInputConfiguration = inputConfiguration;
                    OutputConfiguration outputConfiguration3 = new OutputConfiguration(outputConfiguration.getWidth(), outputConfiguration.getHeight(), 35);
                    this.mYuvOutputConfiguration = outputConfiguration3;
                    createReprocessSession(this.mInputConfiguration, outputConfiguration3, reprocessData);
                }
                return z4;
            } finally {
            }
        }
    }

    @RequiresApi(api = 28)
    public static void createCaptureSessionWithSessionConfiguration(CameraDevice cameraDevice, InputConfiguration inputConfiguration, List<android.hardware.camera2.params.OutputConfiguration> list, CaptureRequest captureRequest, CameraCaptureSession.StateCallback stateCallback, final Handler handler) throws CameraAccessException {
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, list, handler == null ? null : new Executor() { // from class: com.xiaomi.camera.imagecodec.impl.QcomRaw2YuvReprocessor.4
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, stateCallback);
        if (inputConfiguration != null) {
            sessionConfiguration.setInputConfiguration(inputConfiguration);
        }
        sessionConfiguration.setSessionParameters(captureRequest);
        cameraDevice.createCaptureSession(sessionConfiguration);
    }

    @WorkerThread
    private void createReprocessSession(@NonNull InputConfiguration inputConfiguration, @NonNull OutputConfiguration outputConfiguration, @NonNull ReprocessData reprocessData) {
        CaptureRequest captureRequestBuild;
        Locale locale = Locale.ENGLISH;
        int width = inputConfiguration.getWidth();
        int height = inputConfiguration.getHeight();
        int format = inputConfiguration.getFormat();
        int width2 = outputConfiguration.getWidth();
        int height2 = outputConfiguration.getHeight();
        int format2 = outputConfiguration.getFormat();
        StringBuilder sbB = C0589l2.b(width, height, "createReprocessSession>>input[", "x", "@");
        a.h(sbB, format, "] output[", width2, "x");
        Log.i(TAG, C0644w3.k(sbB, height2, "@", format2, "]"));
        initYuvImageReader(outputConfiguration.getWidth(), outputConfiguration.getHeight());
        try {
            List listAsList = Arrays.asList(this.mYuvImageReader.getSurface());
            InputConfiguration inputConfiguration2 = new InputConfiguration(inputConfiguration.getWidth(), inputConfiguration.getHeight(), inputConfiguration.getFormat());
            CameraCaptureSession.StateCallback stateCallback = new CameraCaptureSession.StateCallback() { // from class: com.xiaomi.camera.imagecodec.impl.QcomRaw2YuvReprocessor.5
                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
                    Log.w(QcomRaw2YuvReprocessor.TAG, "onConfigureFailed");
                    synchronized (QcomRaw2YuvReprocessor.this.mCameraLock) {
                        QcomRaw2YuvReprocessor.this.mCreatingReprocessSession = false;
                        QcomRaw2YuvReprocessor.this.mOfflineCaptureSession = null;
                        QcomRaw2YuvReprocessor.this.mReprocessImageWriter = null;
                    }
                }

                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
                    Log.i(QcomRaw2YuvReprocessor.TAG, "onConfigured>>");
                    synchronized (QcomRaw2YuvReprocessor.this.mCameraLock) {
                        try {
                            if (QcomRaw2YuvReprocessor.this.mOfflineCameraDevice == null) {
                                Log.e(QcomRaw2YuvReprocessor.TAG, "onConfigured: null camera device");
                                QcomRaw2YuvReprocessor.this.mCreatingReprocessSession = false;
                                return;
                            }
                            QcomRaw2YuvReprocessor.this.mOfflineCaptureSession = cameraCaptureSession;
                            QcomRaw2YuvReprocessor.access$708(QcomRaw2YuvReprocessor.this);
                            int sessionId = QcomRaw2YuvReprocessor.getSessionId(cameraCaptureSession);
                            Locale locale2 = Locale.ENGLISH;
                            Log.i(QcomRaw2YuvReprocessor.TAG, "sessionId: " + QcomRaw2YuvReprocessor.this.mCurrentSessionId + " " + sessionId);
                            if (sessionId != -1 && QcomRaw2YuvReprocessor.this.mCurrentSessionId != sessionId) {
                                Log.w(QcomRaw2YuvReprocessor.TAG, "sessionId: " + QcomRaw2YuvReprocessor.this.mCurrentSessionId + "->" + sessionId);
                                QcomRaw2YuvReprocessor.this.mCurrentSessionId = sessionId;
                            }
                            if (QcomRaw2YuvReprocessor.this.mReprocessImageWriter != null) {
                                QcomRaw2YuvReprocessor.this.mReprocessImageWriter.close();
                            }
                            QcomRaw2YuvReprocessor.this.mReprocessImageWriter = ImagePool.makeImageWriter(cameraCaptureSession.getInputSurface(), 2, true);
                            QcomRaw2YuvReprocessor.this.mCreatingReprocessSession = false;
                            QcomRaw2YuvReprocessor.this.sendReprocessRequest();
                            Log.i(QcomRaw2YuvReprocessor.TAG, "onConfigured<<");
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            };
            ArrayList arrayList = new ArrayList(listAsList.size());
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                arrayList.add(new android.hardware.camera2.params.OutputConfiguration((Surface) it.next()));
            }
            TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(reprocessData.getTotalCaptureResult(), 0);
            if (totalCaptureResult == null) {
                Log.d(TAG, "create CaptureRequest from template");
                captureRequestBuild = this.mOfflineCameraDevice.createCaptureRequest(2).build();
            } else {
                Log.d(TAG, "create CaptureRequest from captureResult");
                captureRequestBuild = this.mOfflineCameraDevice.createReprocessCaptureRequest(totalCaptureResult).build();
            }
            CaptureRequest captureRequest = captureRequestBuild;
            Range range = (Range) captureRequest.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
            if (range != null) {
                this.mSessionFpsRange = Range.create((Integer) range.getLower(), (Integer) range.getUpper());
            }
            createCaptureSessionWithSessionConfiguration(this.mOfflineCameraDevice, inputConfiguration2, arrayList, captureRequest, stateCallback, this.mCameraOperationHandler);
        } catch (CameraAccessException e) {
            Log.w(TAG, "createReprocessSession:" + e.getMessage());
        }
        Log.i(TAG, "createReprocessSession<<");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getSessionId(CameraCaptureSession cameraCaptureSession) {
        if (cameraCaptureSession == null) {
            return -1;
        }
        try {
            Field declaredField = Class.forName("android.hardware.camera2.impl.CameraCaptureSessionImpl").getDeclaredField("mId");
            declaredField.setAccessible(true);
            return declaredField.getInt(cameraCaptureSession);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            Log.w(TAG, "getSessionId: failed!", e);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOfflineException(int i10, CameraDevice cameraDevice) {
        boolean z4;
        synchronized (this.mCameraLock) {
            try {
                z4 = cameraDevice == this.mOfflineCameraDevice;
                cameraDevice.close();
                this.mCreatingReprocessSession = false;
                if (z4) {
                    Log.e(TAG, "handleOfflineException: " + this.mOfflineCameraDevice);
                    this.mOfflineCameraDevice = null;
                }
            } finally {
            }
        }
        synchronized (this.mDataLock) {
            try {
                ReprocessData reprocessData = this.mCurrentProcessingData;
                if (reprocessData != null && z4) {
                    ICustomCaptureResult totalCaptureResult = reprocessData.getTotalCaptureResult();
                    this.mCurrentProcessingData.getResultListener().onError(i10 + "_", this.mCurrentProcessingData.getImageTag());
                    StringBuilder sb2 = new StringBuilder("handleOfflineException: clear task with timestamp = ");
                    sb2.append(totalCaptureResult != null ? totalCaptureResult.getTimeStamp() : 0L);
                    Log.e(TAG, sb2.toString());
                    this.mCurrentProcessingData = null;
                    sendReprocessRequest();
                }
            } finally {
            }
        }
    }

    @WorkerThread
    private void initYuvImageReader(int i10, int i11) {
        Log.i(TAG, "initYuvImageReader>>" + i10 + "x" + i11);
        ImageReader imageReader = this.mYuvImageReader;
        if (imageReader != null && (imageReader.getWidth() != i10 || this.mYuvImageReader.getHeight() != i11)) {
            Log.i(TAG, "closing obsolete yuv reader: " + this.mYuvImageReader);
            this.mYuvImageReader.close();
            this.mYuvImageReader = null;
        }
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i10, i11, 35, 2);
        this.mYuvImageReader = imageReaderNewInstance;
        ImageReaderHelper.setImageReaderNameDepends(imageReaderNewInstance, ImageReaderHelper.ImageReaderType.YUV, false);
        this.mYuvImageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.xiaomi.camera.imagecodec.impl.QcomRaw2YuvReprocessor.6
            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader2) {
                long timeStamp;
                synchronized (QcomRaw2YuvReprocessor.this.mDataLock) {
                    timeStamp = QcomRaw2YuvReprocessor.this.mCurrentProcessingData.getTotalCaptureResult().getTimeStamp();
                }
                Image imageAcquireNextImage = imageReader2.acquireNextImage();
                imageAcquireNextImage.setTimestamp(timeStamp);
                ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(imageAcquireNextImage);
                ImagePool.getInstance().queueImage(imageAcquireNextImage);
                Image image = ImagePool.getInstance().getImage(imageQueueKey, timeStamp);
                Log.i(QcomRaw2YuvReprocessor.TAG, "receive yuv image: " + image + " | " + timeStamp);
                ImagePool.getInstance().holdImage(image);
                synchronized (QcomRaw2YuvReprocessor.this.mDataLock) {
                    QcomRaw2YuvReprocessor.this.mCurrentProcessingData.getResultListener().onYuvAvailable(image, QcomRaw2YuvReprocessor.this.mCurrentProcessingData.getImageTag(), true);
                    Locale locale = Locale.ENGLISH;
                    Log.i(QcomRaw2YuvReprocessor.TAG, "yuv return for " + QcomRaw2YuvReprocessor.this.mCurrentProcessingData.getImageTag() + ". cost=" + (System.currentTimeMillis() - QcomRaw2YuvReprocessor.this.mReprocessStartTime));
                    QcomRaw2YuvReprocessor.this.mCurrentProcessingData = null;
                }
                QcomRaw2YuvReprocessor.this.sendReprocessRequest();
            }
        }, this.mCameraOperationHandler);
        Log.i(TAG, "initYuvImageReader<<");
    }

    @SuppressLint({"MissingPermission"})
    @WorkerThread
    private void openOfflineCamera(String str) {
        Log.i(TAG, "openOfflineCamera: " + str);
        try {
            this.mCameraManager.openCamera(str, new CameraDevice.StateCallback() { // from class: com.xiaomi.camera.imagecodec.impl.QcomRaw2YuvReprocessor.3
                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onClosed(@NonNull CameraDevice cameraDevice) {
                    synchronized (QcomRaw2YuvReprocessor.this.mCameraLock) {
                        try {
                            Log.i(QcomRaw2YuvReprocessor.TAG, "onClosed>>id=" + cameraDevice.getId());
                            QcomRaw2YuvReprocessor.this.mCreatingReprocessSession = false;
                            if (cameraDevice == QcomRaw2YuvReprocessor.this.mOfflineCameraDevice) {
                                Log.d(QcomRaw2YuvReprocessor.TAG, "onClosed: " + QcomRaw2YuvReprocessor.this.mOfflineCameraDevice);
                                QcomRaw2YuvReprocessor.this.mOfflineCameraDevice = null;
                            }
                            if (QcomRaw2YuvReprocessor.this.mNeedReopenCamera) {
                                QcomRaw2YuvReprocessor.this.sendReprocessRequest();
                                QcomRaw2YuvReprocessor.this.mNeedReopenCamera = false;
                            }
                            Log.i(QcomRaw2YuvReprocessor.TAG, "onClosed<<");
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onDisconnected(@NonNull CameraDevice cameraDevice) {
                    Log.e(QcomRaw2YuvReprocessor.TAG, "onDisconnected>>id=" + cameraDevice.getId());
                    QcomRaw2YuvReprocessor.this.handleOfflineException(2, cameraDevice);
                    Log.e(QcomRaw2YuvReprocessor.TAG, "onDisconnected<<");
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onError(@NonNull CameraDevice cameraDevice, int i10) {
                    Log.e(QcomRaw2YuvReprocessor.TAG, "onError>>id=" + cameraDevice.getId() + " error=" + i10);
                    QcomRaw2YuvReprocessor.this.handleOfflineException(3, cameraDevice);
                    Log.e(QcomRaw2YuvReprocessor.TAG, "onError<<");
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onOpened(@NonNull CameraDevice cameraDevice) {
                    synchronized (QcomRaw2YuvReprocessor.this.mCameraLock) {
                        Log.i(QcomRaw2YuvReprocessor.TAG, "onOpened>>id=" + cameraDevice.getId());
                        QcomRaw2YuvReprocessor.this.mOfflineCameraDevice = cameraDevice;
                        Log.i(QcomRaw2YuvReprocessor.TAG, "onOpened: " + QcomRaw2YuvReprocessor.this.mOfflineCameraDevice);
                        QcomRaw2YuvReprocessor.this.mCurrentSessionId = -1;
                        QcomRaw2YuvReprocessor.this.mOfflineCaptureSession = null;
                        QcomRaw2YuvReprocessor.this.mCreatingReprocessSession = false;
                        QcomRaw2YuvReprocessor.this.sendReprocessRequest();
                        Log.i(QcomRaw2YuvReprocessor.TAG, "onOpened<<");
                    }
                }
            }, this.mCameraOperationHandler);
        } catch (CameraAccessException e) {
            Log.e(TAG, "openOfflineCamera: open camera failed! No permission Exception.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseWakeLock() {
        if (this.mWakeLock.isHeld()) {
            Log.d(TAG, "releaseWakeLock");
            this.mWakeLock.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void reprocessImage() {
        Log.d(TAG, "reprocessImage>>");
        synchronized (this.mDataLock) {
            try {
                ReprocessData reprocessDataPoll = this.mTaskDataList.poll();
                this.mCurrentProcessingData = reprocessDataPoll;
                if (reprocessDataPoll == null) {
                    Log.wtf(TAG, "mCurrentProcessingData is null!");
                    return;
                }
                TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(reprocessDataPoll.getTotalCaptureResult(), this.mCurrentSessionId, true);
                if (totalCaptureResult == null) {
                    Log.wtf(TAG, "reprocessImage<<null metadata!");
                    return;
                }
                Log.i(TAG, "reprocessImage: tag=" + this.mCurrentProcessingData.getImageTag());
                Image image = this.mCurrentProcessingData.getMainImage().get(0);
                this.mReprocessStartTime = System.currentTimeMillis();
                synchronized (this.mCameraLock) {
                    try {
                        CaptureRequest.Builder builderCreateReprocessCaptureRequest = this.mOfflineCameraDevice.createReprocessCaptureRequest(totalCaptureResult);
                        Range<Integer> range = this.mSessionFpsRange;
                        if (range != null) {
                            builderCreateReprocessCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
                        }
                        builderCreateReprocessCaptureRequest.addTarget(this.mYuvImageReader.getSurface());
                        Log.i(TAG, "reprocessImage: " + image + " | " + image.getTimestamp());
                        this.mReprocessImageWriter.queueInputImage(image);
                        ImagePool.getInstance().releaseImage(image);
                        this.mOfflineCaptureSession.capture(builderCreateReprocessCaptureRequest.build(), new CameraCaptureSession.CaptureCallback() { // from class: com.xiaomi.camera.imagecodec.impl.QcomRaw2YuvReprocessor.2
                            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                            public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
                                Log.e(QcomRaw2YuvReprocessor.TAG, "onCaptureBufferLost: frameNo=" + j10 + " target=" + surface);
                            }

                            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                            public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult2) {
                                Log.i(QcomRaw2YuvReprocessor.TAG, "onCaptureCompleted: frameNo=" + totalCaptureResult2.getFrameNumber() + " taskSize=" + QcomRaw2YuvReprocessor.this.mTaskDataList.size());
                            }

                            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                            public void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
                                Log.e(QcomRaw2YuvReprocessor.TAG, "onCaptureFailed: frameNo=" + captureFailure.getFrameNumber() + " reason=" + captureFailure.getReason() + " imageCaptured=" + captureFailure.wasImageCaptured());
                                synchronized (QcomRaw2YuvReprocessor.this.mDataLock) {
                                    try {
                                        if (QcomRaw2YuvReprocessor.this.mCurrentProcessingData != null) {
                                            QcomRaw2YuvReprocessor.this.mCurrentProcessingData.getResultListener().onError("1_" + captureFailure.getReason(), QcomRaw2YuvReprocessor.this.mCurrentProcessingData.getImageTag());
                                            QcomRaw2YuvReprocessor.this.mCurrentProcessingData = null;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                QcomRaw2YuvReprocessor.this.sendReprocessRequest();
                            }
                        }, this.mCameraOperationHandler);
                    } catch (CameraAccessException e) {
                        Log.w(TAG, "reprocessImage:" + e.getMessage());
                    } finally {
                    }
                }
                Log.d(TAG, "reprocessImage<<");
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void sendReprocessRequest() {
        Log.i(TAG, "=============================================================");
        if (!this.mInitialized) {
            Log.w(TAG, "sendReprocessRequest: NOT initialized!");
            return;
        }
        synchronized (this.mCameraLock) {
            try {
                if (this.mCreatingReprocessSession) {
                    Log.i(TAG, "sendReprocessRequest: creating session...");
                    return;
                }
                synchronized (this.mDataLock) {
                    try {
                        if (this.mTaskDataList.isEmpty()) {
                            Log.d(TAG, "sendReprocessRequest: idle. Try to close device 30s later.");
                            this.mReprocessHandler.sendEmptyMessageDelayed(2, 30000L);
                            return;
                        }
                        if (this.mReprocessHandler.hasMessages(2)) {
                            this.mReprocessHandler.removeMessages(2);
                        }
                        if (this.mReprocessHandler.hasMessages(1)) {
                            Log.i(TAG, "sendReprocessRequest: busy");
                        } else {
                            Log.i(TAG, "sendReprocessRequest: send MSG_REPROCESS_IMG");
                            this.mReprocessHandler.sendEmptyMessageDelayed(1, 0L);
                        }
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    @AnyThread
    public void deInit() {
        Log.i(TAG, "deInit>>");
        synchronized (this.mDataLock) {
            try {
                if (this.mInitialized) {
                    this.mInitialized = false;
                    this.mCameraManager = null;
                    this.mCurrentProcessingData = null;
                    synchronized (this.mCameraLock) {
                        try {
                            CameraCaptureSession cameraCaptureSession = this.mOfflineCaptureSession;
                            if (cameraCaptureSession != null) {
                                cameraCaptureSession.close();
                                this.mOfflineCaptureSession = null;
                                this.mYuvImageReader = null;
                                this.mReprocessImageWriter = null;
                            }
                            CameraDevice cameraDevice = this.mOfflineCameraDevice;
                            if (cameraDevice != null) {
                                cameraDevice.close();
                                this.mOfflineCameraDevice = null;
                            }
                        } finally {
                        }
                    }
                    HandlerThread handlerThread = this.mCameraOperationThread;
                    if (handlerThread != null) {
                        handlerThread.quitSafely();
                        try {
                            this.mCameraOperationThread.join();
                            this.mCameraOperationThread = null;
                            this.mCameraOperationHandler = null;
                        } catch (InterruptedException e) {
                            Log.w(TAG, "deInit:" + e.getMessage());
                        }
                    }
                    HandlerThread handlerThread2 = this.mReprocessThread;
                    if (handlerThread2 != null) {
                        handlerThread2.quitSafely();
                        try {
                            this.mReprocessThread.join();
                            this.mReprocessThread = null;
                            this.mReprocessHandler = null;
                        } catch (InterruptedException e2) {
                            Log.w(TAG, "deInit:" + e2.getMessage());
                        }
                    }
                    Log.i(TAG, "deInit<<");
                }
            } finally {
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    @AnyThread
    public void init(Context context) {
        Log.i(TAG, "init>>");
        synchronized (this.mDataLock) {
            try {
                if (!this.mInitialized) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, TAG);
                    this.mWakeLock = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    this.mCameraManager = (CameraManager) context.getSystemService("camera");
                    HandlerThread handlerThread = new HandlerThread("CameraOperationThread");
                    this.mCameraOperationThread = handlerThread;
                    handlerThread.start();
                    this.mCameraOperationHandler = new Handler(this.mCameraOperationThread.getLooper());
                    HandlerThread handlerThread2 = new HandlerThread("Raw2YuvThread");
                    this.mReprocessThread = handlerThread2;
                    handlerThread2.start();
                    this.mReprocessHandler = new ReprocessHandler(this.mReprocessThread.getLooper());
                    this.mInitialized = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.i(TAG, "init<<");
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    @AnyThread
    public void setOfflineCameraIds(@NonNull String str, @NonNull String str2) {
        Locale locale = Locale.ENGLISH;
        Log.i(TAG, "setOfflineCameraIds: backId=" + str + " frontId=" + str2);
        this.mBackOfflineCameraId = str;
        this.mFrontOfflineCameraId = str2;
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void setOutputPictureSpec(int i10, int i11, int i12) {
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    @AnyThread
    public void submit(ReprocessData reprocessData) {
        Log.i(TAG, "submit: " + reprocessData.getImageTag() + ", raw = " + reprocessData.getMainImage() + ", fmt = " + reprocessData.getOutputFormat());
        if (reprocessData.getResultListener() == null) {
            Log.w(TAG, "submit: drop this request due to no callback was provided!");
            return;
        }
        if (!this.mInitialized) {
            throw new RuntimeException("NOT initialized. Call init() first!");
        }
        acquireWakeLock();
        if (!reprocessData.isImageFromPool()) {
            Image image = reprocessData.getMainImage().get(0);
            ImagePool.getInstance();
            ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(image);
            if (ImagePool.getInstance().isImageQueueFull(imageQueueKey, 2)) {
                Log.w(TAG, "submit: wait image pool>>");
                ImagePool.getInstance().waitIfImageQueueFull(imageQueueKey, 2, 0);
                Log.w(TAG, "submit: wait image pool<<");
            }
            long timestamp = image.getTimestamp();
            ImagePool.ImageFormat imageQueueKey2 = ImagePool.toImageQueueKey(image);
            ImagePool.getInstance().queueImage(image);
            Image image2 = ImagePool.getInstance().getImage(imageQueueKey2, timestamp);
            Log.i(TAG, "submit: image: " + image2 + " | " + timestamp);
            reprocessData.setMainImage(image2);
            ImagePool.getInstance().holdImage(image2);
            ReprocessData.DataStatusCallback dataStatusCallback = reprocessData.getDataStatusCallback();
            if (dataStatusCallback != null) {
                Log.d(TAG, "close original image");
                dataStatusCallback.onImageClosed(reprocessData.getMainImage());
            }
        }
        synchronized (this.mDataLock) {
            this.mTaskDataList.add(reprocessData);
        }
        sendReprocessRequest();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private QcomRaw2YuvReprocessor() {
        this.mBackOfflineCameraId = BACK_OFFLINE_CAMERA_ID_DEFAULT;
        this.mFrontOfflineCameraId = FRONT_OFFLINE_CAMERA_ID_DEFAULT;
        this.mCurrentSessionId = -1;
        this.mCameraLock = new Object();
        this.mTaskDataList = new LinkedList<>();
        this.mDataLock = new Object();
        this.mYuvOutputConfiguration = new OutputConfiguration(0, 0, 35);
    }
}
