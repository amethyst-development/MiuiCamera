package com.xiaomi.camera.imagecodec.impl;

import A.C0589l2;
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
import com.xiaomi.camera.imagecodec.CaptureRequestVendorTags;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ImageReaderHelper;
import com.xiaomi.camera.imagecodec.OutputConfiguration;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.imagecodec.Reprocessor;
import com.xiaomi.engine.Log;
import com.xiaomi.protocol.ICustomCaptureResult;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import org.apache.poi.openxml4j.opc.ContentTypes;

/* JADX INFO: loaded from: classes5.dex */
public class VirtualCameraReprocessor extends BaseReprocessor {
    private static String BACK_VT_CAMERA_ID_DEFAULT = "100";
    private static String FRONT_VT_CAMERA_ID_DEFAULT = "101";
    private static final int MAX_IMAGE_BUFFER_SIZE = 2;
    private static final String TAG = "VirtualCameraReprocessor";
    public static final Reprocessor.Singleton<VirtualCameraReprocessor> sInstance = new Reprocessor.Singleton<VirtualCameraReprocessor>() { // from class: com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: create()Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.xiaomi.camera.imagecodec.Reprocessor.Singleton
        public VirtualCameraReprocessor create() {
            return new VirtualCameraReprocessor();
        }
    };
    private String mBackVtCameraId;
    private final Object mCameraLock;
    private CameraManager mCameraManager;
    private Handler mCameraOperationHandler;
    private HandlerThread mCameraOperationThread;
    private volatile boolean mCreatingReprocessSession;
    private ReprocessData mCurrentProcessingData;
    private int mCurrentSessionId;
    private final Object mDataLock;
    private String mFrontVtCameraId;
    private boolean mInitialized;
    private InputConfiguration mInputConfiguration;
    private boolean mNeedReopenCamera;
    private ImageReader mPicImageReader;
    private OutputConfiguration mPicOutputConfiguration;
    private Handler mReprocessHandler;
    private ImageWriter mReprocessImageWriter;
    private long mReprocessStartTime;
    private HandlerThread mReprocessThread;
    private Range<Integer> mSessionFpsRange;
    private LinkedList<ReprocessData> mTaskDataList;
    private CameraDevice mVTCameraDevice;
    private CameraCaptureSession mVTCaptureSession;
    private PowerManager.WakeLock mWakeLock;
    private ImageReader mYuvImageReader;
    private OutputConfiguration mYuvOutputConfiguration;

    public class ReprocessHandler extends Handler {
        private static final int MSG_CLOSE_VT_CAMERA = 2;
        private static final int MSG_REPROCESS_IMG = 1;

        public ReprocessHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Log.d(VirtualCameraReprocessor.TAG, "recv MSG_REPROCESS_IMG");
                if (VirtualCameraReprocessor.this.checkConditionIsReady()) {
                    VirtualCameraReprocessor.this.reprocessImage();
                    return;
                }
                return;
            }
            if (i10 != 2) {
                super.handleMessage(message);
                return;
            }
            Log.d(VirtualCameraReprocessor.TAG, "recv MSG_CLOSE_VT_CAMERA");
            synchronized (VirtualCameraReprocessor.this.mCameraLock) {
                try {
                    if (VirtualCameraReprocessor.this.mVTCameraDevice != null) {
                        Log.i(VirtualCameraReprocessor.TAG, "close current VtCamera: " + VirtualCameraReprocessor.this.mVTCameraDevice);
                        VirtualCameraReprocessor.this.mVTCameraDevice.close();
                        VirtualCameraReprocessor.this.mVTCameraDevice = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            VirtualCameraReprocessor.this.releaseWakeLock();
        }
    }

    public static /* synthetic */ int access$808(VirtualCameraReprocessor virtualCameraReprocessor) {
        int i10 = virtualCameraReprocessor.mCurrentSessionId;
        virtualCameraReprocessor.mCurrentSessionId = i10 + 1;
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
                String str = reprocessData.isFrontCamera() ? this.mFrontVtCameraId : this.mBackVtCameraId;
                CameraDevice cameraDevice = this.mVTCameraDevice;
                if (cameraDevice != null && str.equals(cameraDevice.getId())) {
                    int format = outputConfiguration.getFormat();
                    OutputConfiguration outputConfiguration2 = format != 35 ? this.mPicOutputConfiguration : this.mYuvOutputConfiguration;
                    if (this.mVTCaptureSession == null) {
                        z4 = true;
                    } else if (!inputConfiguration.equals(this.mInputConfiguration) || !outputConfiguration.equals(outputConfiguration2)) {
                        String str2 = TAG;
                        InputConfiguration inputConfiguration2 = this.mInputConfiguration;
                        Integer numValueOf = Integer.valueOf(inputConfiguration2 == null ? 0 : inputConfiguration2.getWidth());
                        InputConfiguration inputConfiguration3 = this.mInputConfiguration;
                        Integer numValueOf2 = Integer.valueOf(inputConfiguration3 == null ? 0 : inputConfiguration3.getHeight());
                        Integer numValueOf3 = Integer.valueOf(inputConfiguration.getWidth());
                        Integer numValueOf4 = Integer.valueOf(inputConfiguration.getHeight());
                        String str3 = format == 35 ? "yuv" : format == 256 ? ContentTypes.EXTENSION_JPG_2 : "heic";
                        Integer numValueOf5 = Integer.valueOf(outputConfiguration2 == null ? 0 : outputConfiguration2.getWidth());
                        if (outputConfiguration2 != null) {
                            height = outputConfiguration2.getHeight();
                        }
                        Log.i(str2, String.format("recreate session. in: %dx%d->%dx%d %s out: %dx%d->%dx%d", numValueOf, numValueOf2, numValueOf3, numValueOf4, str3, numValueOf5, Integer.valueOf(height), Integer.valueOf(outputConfiguration.getWidth()), Integer.valueOf(outputConfiguration.getHeight())));
                        z4 = true;
                    }
                    if (z4) {
                        this.mCreatingReprocessSession = true;
                        this.mInputConfiguration = inputConfiguration;
                        if (format != 35) {
                            this.mPicOutputConfiguration = outputConfiguration;
                            this.mYuvOutputConfiguration = new OutputConfiguration(outputConfiguration.getWidth(), outputConfiguration.getHeight(), 35);
                        } else {
                            this.mYuvOutputConfiguration = outputConfiguration;
                            this.mPicOutputConfiguration = new OutputConfiguration(outputConfiguration.getWidth(), outputConfiguration.getHeight(), 256);
                        }
                        createReprocessSession(this.mInputConfiguration, this.mYuvOutputConfiguration, this.mPicOutputConfiguration, reprocessData);
                    }
                    return z4;
                }
                this.mCreatingReprocessSession = true;
                CameraDevice cameraDevice2 = this.mVTCameraDevice;
                if (cameraDevice2 == null) {
                    openVTCamera(str);
                } else if (!str.equals(cameraDevice2.getId())) {
                    Log.d(TAG, "createCaptureSessionIfNeed: expected device changed. oldId=" + this.mVTCameraDevice.getId() + " newId=" + str);
                    this.mVTCameraDevice.close();
                    this.mVTCameraDevice = null;
                    this.mNeedReopenCamera = true;
                }
                return true;
            } finally {
            }
        }
    }

    @RequiresApi(api = 28)
    public static void createCaptureSessionWithSessionConfiguration(CameraDevice cameraDevice, InputConfiguration inputConfiguration, List<android.hardware.camera2.params.OutputConfiguration> list, CaptureRequest captureRequest, CameraCaptureSession.StateCallback stateCallback, final Handler handler) throws CameraAccessException {
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, list, handler == null ? null : new Executor() { // from class: com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor.4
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
    private void createReprocessSession(@NonNull InputConfiguration inputConfiguration, @NonNull OutputConfiguration outputConfiguration, @NonNull OutputConfiguration outputConfiguration2, @NonNull ReprocessData reprocessData) {
        CaptureRequest captureRequestBuild;
        String str = TAG;
        Locale locale = Locale.ENGLISH;
        int width = inputConfiguration.getWidth();
        int height = inputConfiguration.getHeight();
        int width2 = outputConfiguration2.getWidth();
        int height2 = outputConfiguration2.getHeight();
        int format = outputConfiguration2.getFormat();
        StringBuilder sbB = C0589l2.b(width, height, "createReprocessSession>>input[", "x", "] output[");
        a.h(sbB, width2, "x", height2, "@");
        sbB.append(format);
        sbB.append("]");
        Log.i(str, sbB.toString());
        initYuvImageReader(outputConfiguration.getWidth(), outputConfiguration.getHeight());
        initPicImageReader(outputConfiguration2.getWidth(), outputConfiguration2.getHeight(), outputConfiguration2.getFormat());
        try {
            List listAsList = (outputConfiguration.getWidth() <= 0 || this.mYuvImageReader == null) ? Arrays.asList(this.mPicImageReader.getSurface()) : Arrays.asList(this.mPicImageReader.getSurface(), this.mYuvImageReader.getSurface());
            InputConfiguration inputConfiguration2 = new InputConfiguration(inputConfiguration.getWidth(), inputConfiguration.getHeight(), inputConfiguration.getFormat());
            CameraCaptureSession.StateCallback stateCallback = new CameraCaptureSession.StateCallback() { // from class: com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor.5
                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
                    Log.w(VirtualCameraReprocessor.TAG, "onConfigureFailed");
                    synchronized (VirtualCameraReprocessor.this.mCameraLock) {
                        VirtualCameraReprocessor.this.mCreatingReprocessSession = false;
                        VirtualCameraReprocessor.this.mVTCaptureSession = null;
                        VirtualCameraReprocessor.this.mReprocessImageWriter = null;
                    }
                }

                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
                    Log.i(VirtualCameraReprocessor.TAG, "onConfigured>>");
                    synchronized (VirtualCameraReprocessor.this.mCameraLock) {
                        try {
                            if (VirtualCameraReprocessor.this.mVTCameraDevice == null) {
                                Log.e(VirtualCameraReprocessor.TAG, "onConfigured: null camera device");
                                VirtualCameraReprocessor.this.mCreatingReprocessSession = false;
                                return;
                            }
                            VirtualCameraReprocessor.this.mVTCaptureSession = cameraCaptureSession;
                            VirtualCameraReprocessor.access$808(VirtualCameraReprocessor.this);
                            int sessionId = VirtualCameraReprocessor.getSessionId(cameraCaptureSession);
                            Log.i(VirtualCameraReprocessor.TAG, String.format("sessionId: %d %d", Integer.valueOf(VirtualCameraReprocessor.this.mCurrentSessionId), Integer.valueOf(sessionId)));
                            if (sessionId != -1 && VirtualCameraReprocessor.this.mCurrentSessionId != sessionId) {
                                Log.w(VirtualCameraReprocessor.TAG, String.format("sessionId: %d->%d", Integer.valueOf(VirtualCameraReprocessor.this.mCurrentSessionId), Integer.valueOf(sessionId)));
                                VirtualCameraReprocessor.this.mCurrentSessionId = sessionId;
                            }
                            if (VirtualCameraReprocessor.this.mReprocessImageWriter != null) {
                                VirtualCameraReprocessor.this.mReprocessImageWriter.close();
                            }
                            Surface inputSurface = cameraCaptureSession.getInputSurface();
                            VirtualCameraReprocessor.this.mReprocessImageWriter = ImagePool.makeImageWriter(inputSurface, 2, true);
                            VirtualCameraReprocessor.this.mCreatingReprocessSession = false;
                            VirtualCameraReprocessor.this.sendReprocessRequest();
                            Log.i(VirtualCameraReprocessor.TAG, "onConfigured<<");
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
                captureRequestBuild = this.mVTCameraDevice.createCaptureRequest(2).build();
            } else {
                Log.d(TAG, "create CaptureRequest from captureResult");
                captureRequestBuild = this.mVTCameraDevice.createReprocessCaptureRequest(totalCaptureResult).build();
            }
            CaptureRequest captureRequest = captureRequestBuild;
            Range range = (Range) captureRequest.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
            if (range != null) {
                this.mSessionFpsRange = Range.create((Integer) range.getLower(), (Integer) range.getUpper());
            }
            createCaptureSessionWithSessionConfiguration(this.mVTCameraDevice, inputConfiguration2, arrayList, captureRequest, stateCallback, this.mCameraOperationHandler);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "createReprocessSession<<");
    }

    private static byte[] getJpegData(Image image) {
        Image.Plane[] planes = image.getPlanes();
        if (planes.length <= 0) {
            return null;
        }
        ByteBuffer buffer = planes[0].getBuffer();
        byte[] bArr = new byte[buffer.remaining()];
        buffer.get(bArr);
        return bArr;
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
    public void handleVTException(int i10, CameraDevice cameraDevice) {
        boolean z4;
        synchronized (this.mCameraLock) {
            try {
                z4 = cameraDevice == this.mVTCameraDevice;
                cameraDevice.close();
                this.mCreatingReprocessSession = false;
                if (z4) {
                    Log.e(TAG, "handleVTException: " + this.mVTCameraDevice);
                    this.mVTCameraDevice = null;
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
                    String str = TAG;
                    StringBuilder sb2 = new StringBuilder("handleVTException: clear task with timestamp = ");
                    sb2.append(totalCaptureResult != null ? totalCaptureResult.getTimeStamp() : 0L);
                    Log.e(str, sb2.toString());
                    this.mCurrentProcessingData = null;
                    sendReprocessRequest();
                }
            } finally {
            }
        }
    }

    @WorkerThread
    private void initPicImageReader(int i10, int i11, int i12) {
        String str = TAG;
        StringBuilder sbB = C0589l2.b(i10, i11, "initPicImageReader>>", "x", "@");
        sbB.append(i12);
        Log.i(str, sbB.toString());
        ImageReader imageReader = this.mPicImageReader;
        if (imageReader != null && (imageReader.getWidth() != i10 || this.mPicImageReader.getHeight() != i11 || this.mPicImageReader.getImageFormat() != i12)) {
            Log.i(str, "closing obsolete reprocess reader: " + this.mPicImageReader);
            this.mPicImageReader.close();
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i10, i11, i12, 2);
        this.mPicImageReader = imageReaderNewInstance;
        ImageReaderHelper.setImageReaderNameDepends(imageReaderNewInstance, ImageReaderHelper.ImageReaderType.JPEG, false);
        this.mPicImageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor.6
            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader2) {
                Image imageAcquireNextImage = imageReader2.acquireNextImage();
                Log.i(VirtualCameraReprocessor.TAG, "onImageAvailable: received reprocessed image " + imageAcquireNextImage);
                synchronized (VirtualCameraReprocessor.this.mDataLock) {
                    try {
                        if (VirtualCameraReprocessor.this.mCurrentProcessingData != null) {
                            VirtualCameraReprocessor.this.mCurrentProcessingData.getResultListener().onJpegImageAvailable(imageAcquireNextImage, VirtualCameraReprocessor.this.mCurrentProcessingData.getImageTag(), false);
                            Log.i(VirtualCameraReprocessor.TAG, String.format("%s return for %s. cost=%d", imageReader2.getImageFormat() == 256 ? ContentTypes.EXTENSION_JPG_2 : "heic", VirtualCameraReprocessor.this.mCurrentProcessingData.getImageTag(), Long.valueOf(System.currentTimeMillis() - VirtualCameraReprocessor.this.mReprocessStartTime)));
                            VirtualCameraReprocessor.this.mCurrentProcessingData = null;
                        } else {
                            Log.w(VirtualCameraReprocessor.TAG, "onImageAvailable: null task!");
                        }
                        imageAcquireNextImage.close();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                VirtualCameraReprocessor.this.sendReprocessRequest();
            }
        }, this.mCameraOperationHandler);
        Log.i(str, "initPicImageReader<<");
    }

    @WorkerThread
    private void initYuvImageReader(int i10, int i11) {
        String str = TAG;
        Log.i(str, "initYuvImageReader>>" + i10 + "x" + i11);
        ImageReader imageReader = this.mYuvImageReader;
        if (imageReader != null && (imageReader.getWidth() != i10 || this.mYuvImageReader.getHeight() != i11)) {
            Log.i(str, "closing obsolete yuv reader: " + this.mYuvImageReader);
            this.mYuvImageReader.close();
            this.mYuvImageReader = null;
        }
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i10, i11, 35, 2);
        this.mYuvImageReader = imageReaderNewInstance;
        ImageReaderHelper.setImageReaderNameDepends(imageReaderNewInstance, ImageReaderHelper.ImageReaderType.YUV, false);
        this.mYuvImageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor.7
            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader2) {
                long timeStamp;
                synchronized (VirtualCameraReprocessor.this.mDataLock) {
                    timeStamp = VirtualCameraReprocessor.this.mCurrentProcessingData.getTotalCaptureResult().getTimeStamp();
                }
                Image imageAcquireNextImage = imageReader2.acquireNextImage();
                imageAcquireNextImage.setTimestamp(timeStamp);
                ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(imageAcquireNextImage);
                ImagePool.getInstance().queueImage(imageAcquireNextImage);
                Image image = ImagePool.getInstance().getImage(imageQueueKey, timeStamp);
                Log.i(VirtualCameraReprocessor.TAG, "receive yuv image: " + image + " | " + timeStamp);
                ImagePool.getInstance().holdImage(image);
                synchronized (VirtualCameraReprocessor.this.mDataLock) {
                    VirtualCameraReprocessor.this.mCurrentProcessingData.getResultListener().onYuvAvailable(image, VirtualCameraReprocessor.this.mCurrentProcessingData.getImageTag(), true);
                    Log.i(VirtualCameraReprocessor.TAG, String.format("yuv return for %s. cost=%d", VirtualCameraReprocessor.this.mCurrentProcessingData.getImageTag(), Long.valueOf(System.currentTimeMillis() - VirtualCameraReprocessor.this.mReprocessStartTime)));
                    VirtualCameraReprocessor.this.mCurrentProcessingData = null;
                }
                VirtualCameraReprocessor.this.sendReprocessRequest();
            }
        }, this.mCameraOperationHandler);
        Log.i(str, "initYuvImageReader<<");
    }

    @SuppressLint({"MissingPermission"})
    @WorkerThread
    private void openVTCamera(String str) {
        Log.i(TAG, "openVTCamera: " + str);
        try {
            this.mCameraManager.openCamera(str, new CameraDevice.StateCallback() { // from class: com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor.3
                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onClosed(@NonNull CameraDevice cameraDevice) {
                    synchronized (VirtualCameraReprocessor.this.mCameraLock) {
                        try {
                            Log.i(VirtualCameraReprocessor.TAG, "onClosed>>id=" + cameraDevice.getId());
                            VirtualCameraReprocessor.this.mCreatingReprocessSession = false;
                            if (cameraDevice == VirtualCameraReprocessor.this.mVTCameraDevice) {
                                Log.d(VirtualCameraReprocessor.TAG, "onClosed: " + VirtualCameraReprocessor.this.mVTCameraDevice);
                                VirtualCameraReprocessor.this.mVTCameraDevice = null;
                            }
                            if (VirtualCameraReprocessor.this.mNeedReopenCamera) {
                                VirtualCameraReprocessor.this.sendReprocessRequest();
                                VirtualCameraReprocessor.this.mNeedReopenCamera = false;
                            }
                            Log.i(VirtualCameraReprocessor.TAG, "onClosed<<");
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onDisconnected(@NonNull CameraDevice cameraDevice) {
                    Log.e(VirtualCameraReprocessor.TAG, "onDisconnected>>id=" + cameraDevice.getId());
                    VirtualCameraReprocessor.this.handleVTException(2, cameraDevice);
                    Log.e(VirtualCameraReprocessor.TAG, "onDisconnected<<");
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onError(@NonNull CameraDevice cameraDevice, int i10) {
                    Log.e(VirtualCameraReprocessor.TAG, "onError>>id=" + cameraDevice.getId() + " error=" + i10);
                    VirtualCameraReprocessor.this.handleVTException(3, cameraDevice);
                    Log.e(VirtualCameraReprocessor.TAG, "onError<<");
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onOpened(@NonNull CameraDevice cameraDevice) {
                    synchronized (VirtualCameraReprocessor.this.mCameraLock) {
                        Log.i(VirtualCameraReprocessor.TAG, "onOpened>>id=" + cameraDevice.getId());
                        VirtualCameraReprocessor.this.mVTCameraDevice = cameraDevice;
                        Log.i(VirtualCameraReprocessor.TAG, "onOpened: " + VirtualCameraReprocessor.this.mVTCameraDevice);
                        VirtualCameraReprocessor.this.mCurrentSessionId = -1;
                        VirtualCameraReprocessor.this.mVTCaptureSession = null;
                        VirtualCameraReprocessor.this.mCreatingReprocessSession = false;
                        VirtualCameraReprocessor.this.sendReprocessRequest();
                        Log.i(VirtualCameraReprocessor.TAG, "onOpened<<");
                    }
                }
            }, this.mCameraOperationHandler);
        } catch (CameraAccessException e) {
            Log.e(TAG, "openVTCamera: open camera failed! No permission Exception.", e);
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
        String str = TAG;
        Log.d(str, "reprocessImage>>");
        synchronized (this.mDataLock) {
            try {
                ReprocessData reprocessDataPoll = this.mTaskDataList.poll();
                this.mCurrentProcessingData = reprocessDataPoll;
                if (reprocessDataPoll == null) {
                    Log.wtf(str, "mCurrentProcessingData is null!");
                    return;
                }
                TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(reprocessDataPoll.getTotalCaptureResult(), this.mCurrentSessionId, true);
                if (totalCaptureResult == null) {
                    Log.wtf(str, "reprocessImage<<null metadata!");
                    return;
                }
                Log.i(str, "reprocessImage: tag=" + this.mCurrentProcessingData.getImageTag());
                byte jpegQuality = (byte) this.mCurrentProcessingData.getJpegQuality();
                int outputFormat = this.mCurrentProcessingData.getOutputFormat();
                boolean zIsRotateOrientationToZero = this.mCurrentProcessingData.isRotateOrientationToZero();
                Image image = this.mCurrentProcessingData.getMainImage().get(0);
                String imageName = this.mCurrentProcessingData.getImageName();
                byte siqeType = this.mCurrentProcessingData.getSiqeType();
                this.mReprocessStartTime = System.currentTimeMillis();
                synchronized (this.mCameraLock) {
                    try {
                        CaptureRequest.Builder builderCreateReprocessCaptureRequest = this.mVTCameraDevice.createReprocessCaptureRequest(totalCaptureResult);
                        Range<Integer> range = this.mSessionFpsRange;
                        if (range != null) {
                            builderCreateReprocessCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
                        }
                        if (35 != outputFormat) {
                            builderCreateReprocessCaptureRequest.addTarget(this.mPicImageReader.getSurface());
                            builderCreateReprocessCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(jpegQuality));
                            if (zIsRotateOrientationToZero) {
                                Integer num = (Integer) totalCaptureResult.get(CaptureResult.JPEG_ORIENTATION);
                                if (1212500294 == outputFormat && num != null && num.intValue() != 0) {
                                    try {
                                        builderCreateReprocessCaptureRequest.set(CaptureRequestVendorTags.XIAOMI_JPEG_ORIENTATION.getKey(), num);
                                        Log.i(str, "reprocessImage: jpegOrientation=" + num);
                                    } catch (Exception e) {
                                        Log.e(TAG, "reprocessImage: failed to set XIAOMI_JPEG_ORIENTATION. " + e.getMessage());
                                    }
                                    builderCreateReprocessCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, 0);
                                }
                            }
                            if (imageName != null) {
                                builderCreateReprocessCaptureRequest.set(CaptureRequestVendorTags.XIAOMI_IMAGE_NAME.getKey(), imageName);
                            }
                            Log.d(TAG, "reprocessImage: XIAOMI_SIQE_TYPE = " + ((int) siqeType));
                            CaptureRequestVendorTags.setValueSafely(builderCreateReprocessCaptureRequest, CaptureRequestVendorTags.XIAOMI_SIQE_TYPE, Byte.valueOf(siqeType));
                        } else {
                            builderCreateReprocessCaptureRequest.addTarget(this.mYuvImageReader.getSurface());
                        }
                        Log.i(TAG, "reprocessImage: " + image + " | " + image.getTimestamp());
                        this.mReprocessImageWriter.queueInputImage(image);
                        ImagePool.getInstance().releaseImage(image);
                        this.mVTCaptureSession.capture(builderCreateReprocessCaptureRequest.build(), new CameraCaptureSession.CaptureCallback() { // from class: com.xiaomi.camera.imagecodec.impl.VirtualCameraReprocessor.2
                            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                            public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
                                Log.e(VirtualCameraReprocessor.TAG, "onCaptureBufferLost: frameNo=" + j10 + " target=" + surface);
                            }

                            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                            public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult2) {
                                Log.i(VirtualCameraReprocessor.TAG, "onCaptureCompleted: frameNo=" + totalCaptureResult2.getFrameNumber() + " taskSize=" + VirtualCameraReprocessor.this.mTaskDataList.size());
                            }

                            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                            public void onCaptureFailed(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull CaptureFailure captureFailure) {
                                Log.e(VirtualCameraReprocessor.TAG, "onCaptureFailed: frameNo=" + captureFailure.getFrameNumber() + " reason=" + captureFailure.getReason() + " imageCaptured=" + captureFailure.wasImageCaptured());
                                synchronized (VirtualCameraReprocessor.this.mDataLock) {
                                    try {
                                        if (VirtualCameraReprocessor.this.mCurrentProcessingData != null) {
                                            VirtualCameraReprocessor.this.mCurrentProcessingData.getResultListener().onError("1_" + captureFailure.getReason(), VirtualCameraReprocessor.this.mCurrentProcessingData.getImageTag());
                                            VirtualCameraReprocessor.this.mCurrentProcessingData = null;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                VirtualCameraReprocessor.this.sendReprocessRequest();
                            }
                        }, this.mCameraOperationHandler);
                    } catch (CameraAccessException e2) {
                        e2.printStackTrace();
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
        String str = TAG;
        Log.i(str, "=============================================================");
        if (!this.mInitialized) {
            Log.w(str, "sendReprocessRequest: NOT initialized!");
            return;
        }
        synchronized (this.mCameraLock) {
            try {
                if (this.mCreatingReprocessSession) {
                    Log.i(str, "sendReprocessRequest: creating session...");
                    return;
                }
                synchronized (this.mDataLock) {
                    try {
                        if (this.mTaskDataList.isEmpty()) {
                            Log.d(str, "sendReprocessRequest: idle. Try to close device 30s later.");
                            this.mReprocessHandler.sendEmptyMessageDelayed(2, 30000L);
                            return;
                        }
                        if (this.mReprocessHandler.hasMessages(2)) {
                            this.mReprocessHandler.removeMessages(2);
                        }
                        if (this.mReprocessHandler.hasMessages(1)) {
                            Log.i(str, "sendReprocessRequest: busy");
                        } else {
                            Log.i(str, "sendReprocessRequest: send MSG_REPROCESS_IMG");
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
                            CameraCaptureSession cameraCaptureSession = this.mVTCaptureSession;
                            if (cameraCaptureSession != null) {
                                cameraCaptureSession.close();
                                this.mVTCaptureSession = null;
                                this.mPicImageReader = null;
                                this.mYuvImageReader = null;
                                this.mReprocessImageWriter = null;
                            }
                            CameraDevice cameraDevice = this.mVTCameraDevice;
                            if (cameraDevice != null) {
                                cameraDevice.close();
                                this.mVTCameraDevice = null;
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
                            e.printStackTrace();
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
                            e2.printStackTrace();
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
        String str = TAG;
        Log.i(str, "init>>");
        synchronized (this.mDataLock) {
            try {
                if (!this.mInitialized) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, str);
                    this.mWakeLock = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    this.mCameraManager = (CameraManager) context.getSystemService("camera");
                    HandlerThread handlerThread = new HandlerThread("CameraOperationThread");
                    this.mCameraOperationThread = handlerThread;
                    handlerThread.start();
                    this.mCameraOperationHandler = new Handler(this.mCameraOperationThread.getLooper());
                    HandlerThread handlerThread2 = new HandlerThread("JpegEncoderThread");
                    this.mReprocessThread = handlerThread2;
                    handlerThread2.start();
                    this.mReprocessHandler = new ReprocessHandler(this.mReprocessThread.getLooper());
                    this.mInitialized = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.i(str, "init<<");
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void setOutputPictureSpec(int i10, int i11, int i12) {
        if (this.mPicOutputConfiguration == null) {
            String str = TAG;
            StringBuilder sbB = C0589l2.b(i10, i11, "setOutputPictureSpec: ", "x", "@");
            sbB.append(Integer.toHexString(i12));
            Log.i(str, sbB.toString());
            this.mPicOutputConfiguration = new OutputConfiguration(i10, i11, i12);
        }
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    @AnyThread
    public void setVirtualCameraIds(@NonNull String str, @NonNull String str2) {
        Log.i(TAG, "setVTCameraIds: backId=" + str + " frontId=" + str2);
        this.mBackVtCameraId = str;
        this.mFrontVtCameraId = str2;
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    @AnyThread
    public void submit(ReprocessData reprocessData) {
        String str = TAG;
        Log.i(str, "submit: " + reprocessData.getImageTag() + ", yuv = " + reprocessData.getMainImage() + ", fmt = " + reprocessData.getOutputFormat());
        if (reprocessData.getResultListener() == null) {
            Log.w(str, "submit: drop this request due to no callback was provided!");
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
                Log.w(str, "submit: wait image pool>>");
                ImagePool.getInstance().waitIfImageQueueFull(imageQueueKey, 2, 0);
                Log.w(str, "submit: wait image pool<<");
            }
            long timestamp = image.getTimestamp();
            ImagePool.ImageFormat imageQueueKey2 = ImagePool.toImageQueueKey(image);
            ImagePool.getInstance().queueImage(image);
            Image image2 = ImagePool.getInstance().getImage(imageQueueKey2, timestamp);
            Log.i(str, "submit: image: " + image2 + " | " + timestamp);
            reprocessData.setMainImage(image2);
            ImagePool.getInstance().holdImage(image2);
            ReprocessData.DataStatusCallback dataStatusCallback = reprocessData.getDataStatusCallback();
            if (dataStatusCallback != null) {
                Log.d(str, "close original image");
                dataStatusCallback.onImageClosed(reprocessData.getMainImage());
            }
        }
        synchronized (this.mDataLock) {
            this.mTaskDataList.add(reprocessData);
        }
        sendReprocessRequest();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private VirtualCameraReprocessor() {
        this.mBackVtCameraId = BACK_VT_CAMERA_ID_DEFAULT;
        this.mFrontVtCameraId = FRONT_VT_CAMERA_ID_DEFAULT;
        this.mCurrentSessionId = -1;
        this.mCameraLock = new Object();
        this.mTaskDataList = new LinkedList<>();
        this.mDataLock = new Object();
        this.mYuvOutputConfiguration = new OutputConfiguration(0, 0, 35);
    }
}
