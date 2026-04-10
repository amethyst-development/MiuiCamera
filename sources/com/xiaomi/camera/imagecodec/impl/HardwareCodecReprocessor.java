package com.xiaomi.camera.imagecodec.impl;

import A.C0589l2;
import android.content.Context;
import android.hardware.camera2.params.InputConfiguration;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.xiaomi.camera.imagecodec.BaseReprocessor;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.OutputConfiguration;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.imagecodec.Reprocessor;
import com.xiaomi.engine.Log;
import com.xiaomi.media.imagecodec.ImageCodec;
import java.nio.ByteBuffer;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public class HardwareCodecReprocessor extends BaseReprocessor {
    private static final int MAX_IMAGE_BUFFER_SIZE = 2;
    private static final String TAG = "HardwareCodecReprocessor";
    public static final Reprocessor.Singleton<HardwareCodecReprocessor> sInstance = new Reprocessor.Singleton<HardwareCodecReprocessor>() { // from class: com.xiaomi.camera.imagecodec.impl.HardwareCodecReprocessor.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: create()Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.xiaomi.camera.imagecodec.Reprocessor.Singleton
        public HardwareCodecReprocessor create() {
            return new HardwareCodecReprocessor();
        }
    };
    private final Object mCodecLock;
    private Handler mCodecOperationHandler;
    private HandlerThread mCodecOperationThread;
    private ReprocessData mCurrentProcessingData;
    private final Object mDataLock;
    private ImageCodec mHardwareImageEncoder;
    private boolean mInitialized;
    private ImageReader mJpegImageReader;
    private OutputConfiguration mJpegOutputConfiguration;
    private long mReprocessStartTime;
    private Handler mRequestDispatchHandler;
    private HandlerThread mRequestDispatchThread;
    private LinkedList<ReprocessData> mTaskDataList;
    private PowerManager.WakeLock mWakeLock;

    public class ReprocessHandler extends Handler {
        private static final int MSG_DESTROY_ENCODER = 2;
        private static final int MSG_REPROCESS_IMAGE = 1;

        public ReprocessHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Log.d(HardwareCodecReprocessor.TAG, "recv MSG_REPROCESS_IMAGE");
                if (HardwareCodecReprocessor.this.checkConditionIsReady()) {
                    HardwareCodecReprocessor.this.reprocessImage();
                    return;
                }
                return;
            }
            if (i10 != 2) {
                super.handleMessage(message);
                return;
            }
            Log.d(HardwareCodecReprocessor.TAG, "recv MSG_DESTROY_ENCODER");
            synchronized (HardwareCodecReprocessor.this.mCodecLock) {
                try {
                    if (HardwareCodecReprocessor.this.mHardwareImageEncoder != null) {
                        Log.d(HardwareCodecReprocessor.TAG, "release current codec: " + HardwareCodecReprocessor.this.mHardwareImageEncoder);
                        HardwareCodecReprocessor.this.mHardwareImageEncoder.release();
                        HardwareCodecReprocessor.this.mHardwareImageEncoder = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            HardwareCodecReprocessor.this.releaseWakeLock();
        }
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
                    Log.d(TAG, "checkConditionIsReady: processor is busy!");
                    return false;
                }
                ReprocessData reprocessDataPeek = this.mTaskDataList.peek();
                if (reprocessDataPeek != null) {
                    return createImageCodecIfNeed(reprocessDataPeek);
                }
                Log.w(TAG, "checkConditionIsReady: ignore null request!");
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @WorkerThread
    private boolean createImageCodecIfNeed(@NonNull ReprocessData reprocessData) {
        Image image = reprocessData.getMainImage().get(0);
        InputConfiguration inputConfiguration = new InputConfiguration(image.getWidth(), image.getHeight(), image.getFormat());
        OutputConfiguration outputConfiguration = new OutputConfiguration(reprocessData.getOutputWidth(), reprocessData.getOutputHeight(), reprocessData.getOutputFormat());
        String str = TAG;
        Log.d(str, " YUV  INPUT: " + inputConfiguration);
        Log.d(str, " YUV OUTPUT: " + outputConfiguration);
        synchronized (this.mCodecLock) {
            try {
                if (256 == outputConfiguration.getFormat()) {
                    initImageReaderAndImageCodec(inputConfiguration, outputConfiguration);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] getJpegData(Image image) {
        Image.Plane[] planes = image.getPlanes();
        if (planes.length <= 0) {
            return null;
        }
        ByteBuffer buffer = planes[0].getBuffer();
        byte[] bArr = new byte[buffer.remaining()];
        buffer.get(bArr);
        return bArr;
    }

    @WorkerThread
    private void initImageReaderAndImageCodec(InputConfiguration inputConfiguration, OutputConfiguration outputConfiguration) {
        String str = TAG;
        Log.d(str, "initImageReaderAndImageCodec: E");
        ImageReader imageReader = this.mJpegImageReader;
        if (imageReader != null && (imageReader.getWidth() != outputConfiguration.getWidth() || this.mJpegImageReader.getHeight() != outputConfiguration.getHeight())) {
            if (this.mHardwareImageEncoder != null) {
                Log.d(str, "initImageReader: closing obsolete image codec");
                this.mHardwareImageEncoder.release();
                this.mHardwareImageEncoder = null;
            }
            Log.d(str, "initImageReader: closing obsolete reprocess reader");
            this.mJpegImageReader.close();
            this.mJpegImageReader = null;
        }
        if (this.mJpegImageReader == null) {
            Log.d(str, "initImageReader: create new one");
            ImageReader imageReaderNewInstance = ImageReader.newInstance(outputConfiguration.getWidth(), outputConfiguration.getHeight(), 256, 2);
            this.mJpegImageReader = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.xiaomi.camera.imagecodec.impl.HardwareCodecReprocessor.3
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader2) {
                    Image imageAcquireNextImage = imageReader2.acquireNextImage();
                    byte[] jpegData = HardwareCodecReprocessor.getJpegData(imageAcquireNextImage);
                    String str2 = HardwareCodecReprocessor.TAG;
                    StringBuilder sb2 = new StringBuilder("onImageAvailable: received reprocessed image: ");
                    sb2.append(imageAcquireNextImage);
                    sb2.append(", size: ");
                    sb2.append(jpegData == null ? 0 : jpegData.length);
                    Log.d(str2, sb2.toString());
                    imageAcquireNextImage.close();
                    synchronized (HardwareCodecReprocessor.this.mDataLock) {
                        HardwareCodecReprocessor.this.mCurrentProcessingData.getResultListener().onJpegAvailable(jpegData, HardwareCodecReprocessor.this.mCurrentProcessingData.getImageTag());
                        Log.d(HardwareCodecReprocessor.TAG, String.format("jpeg return for %s. cost=%d", HardwareCodecReprocessor.this.mCurrentProcessingData.getImageTag(), Long.valueOf(System.currentTimeMillis() - HardwareCodecReprocessor.this.mReprocessStartTime)));
                        HardwareCodecReprocessor.this.mCurrentProcessingData = null;
                    }
                    HardwareCodecReprocessor.this.sendReprocessRequest();
                }
            }, this.mCodecOperationHandler);
        } else {
            Log.d(str, "initImageReader: reuse old one");
        }
        ImageCodec imageCodec = this.mHardwareImageEncoder;
        if (imageCodec != null && (imageCodec.getInputSpec().width != inputConfiguration.getWidth() || this.mHardwareImageEncoder.getInputSpec().height != inputConfiguration.getHeight())) {
            Log.d(str, "initImageCodec: closing obsolete image codec");
            this.mHardwareImageEncoder.release();
            this.mHardwareImageEncoder = null;
        }
        if (this.mHardwareImageEncoder == null) {
            Log.d(str, "initImageCodec: create new one");
            ImageCodec imageCodecCreate = ImageCodec.create(inputConfiguration.getWidth(), inputConfiguration.getHeight(), 35);
            this.mHardwareImageEncoder = imageCodecCreate;
            imageCodecCreate.setOutputSurface(this.mJpegImageReader.getSurface());
        } else {
            Log.d(str, "initImageCodec: reuse old one");
        }
        Log.d(str, "initImageReaderAndImageCodec: X");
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
        Log.d(str, "reprocessImage: E");
        synchronized (this.mDataLock) {
            try {
                ReprocessData reprocessDataPoll = this.mTaskDataList.poll();
                this.mCurrentProcessingData = reprocessDataPoll;
                if (reprocessDataPoll == null) {
                    Log.wtf(str, "mCurrentProcessingData is null!");
                    return;
                }
                if (reprocessDataPoll.getTotalCaptureResult() == null) {
                    Log.wtf(str, "reprocessImage: null metadata!");
                    return;
                }
                Log.d(str, "reprocessImage: tag=" + this.mCurrentProcessingData.getImageTag());
                final byte jpegQuality = (byte) this.mCurrentProcessingData.getJpegQuality();
                final int outputFormat = this.mCurrentProcessingData.getOutputFormat();
                final Image image = this.mCurrentProcessingData.getMainImage().get(0);
                this.mReprocessStartTime = System.currentTimeMillis();
                Handler handler = this.mCodecOperationHandler;
                if (handler != null) {
                    final boolean z4 = false;
                    handler.post(new Runnable() { // from class: com.xiaomi.camera.imagecodec.impl.HardwareCodecReprocessor.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Log.d(HardwareCodecReprocessor.TAG, "reprocessImage: " + image + " | " + image.getTimestamp());
                            if (256 == outputFormat) {
                                synchronized (HardwareCodecReprocessor.this.mCodecLock) {
                                    HardwareCodecReprocessor.this.mHardwareImageEncoder.setFlip(z4);
                                    HardwareCodecReprocessor.this.mHardwareImageEncoder.setQuality(jpegQuality);
                                    HardwareCodecReprocessor.this.mHardwareImageEncoder.drainInputImage(image);
                                    ImagePool.getInstance().releaseImage(image);
                                }
                            } else {
                                synchronized (HardwareCodecReprocessor.this.mDataLock) {
                                    HardwareCodecReprocessor.this.mCurrentProcessingData.getResultListener().onYuvAvailable(image, HardwareCodecReprocessor.this.mCurrentProcessingData.getImageTag(), HardwareCodecReprocessor.this.mCurrentProcessingData.isImageFromPool());
                                    HardwareCodecReprocessor.this.mCurrentProcessingData = null;
                                }
                            }
                            HardwareCodecReprocessor.this.sendReprocessRequest();
                        }
                    });
                }
                Log.d(str, "reprocessImage: X");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendReprocessRequest() {
        String str = TAG;
        Log.i(str, "=============================================================");
        if (!this.mInitialized) {
            Log.w(str, "sendReprocessRequest: NOT initialized!");
            return;
        }
        synchronized (this.mDataLock) {
            try {
                if (this.mTaskDataList.isEmpty()) {
                    Log.d(str, "sendReprocessRequest: idle. Try to close device 30s later.");
                    this.mRequestDispatchHandler.sendEmptyMessageDelayed(2, 30000L);
                    return;
                }
                if (this.mRequestDispatchHandler.hasMessages(2)) {
                    this.mRequestDispatchHandler.removeMessages(2);
                }
                if (this.mRequestDispatchHandler.hasMessages(1)) {
                    Log.d(str, "sendReprocessRequest: BUSY");
                } else {
                    Log.d(str, "sendReprocessRequest: send MSG_REPROCESS_IMAGE");
                    this.mRequestDispatchHandler.sendEmptyMessageDelayed(1, 0L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void deInit() {
        Log.d(TAG, "deInit: E");
        synchronized (this.mDataLock) {
            try {
                if (this.mInitialized) {
                    this.mInitialized = false;
                    this.mCurrentProcessingData = null;
                    synchronized (this.mCodecLock) {
                        try {
                            this.mJpegImageReader = null;
                            ImageCodec imageCodec = this.mHardwareImageEncoder;
                            if (imageCodec != null) {
                                imageCodec.release();
                                this.mHardwareImageEncoder = null;
                            }
                        } finally {
                        }
                    }
                    HandlerThread handlerThread = this.mCodecOperationThread;
                    if (handlerThread != null) {
                        handlerThread.quitSafely();
                        try {
                            this.mCodecOperationThread.join();
                            this.mCodecOperationThread = null;
                            this.mCodecOperationHandler = null;
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    HandlerThread handlerThread2 = this.mRequestDispatchThread;
                    if (handlerThread2 != null) {
                        handlerThread2.quitSafely();
                        try {
                            this.mRequestDispatchThread.join();
                            this.mRequestDispatchThread = null;
                            this.mRequestDispatchHandler = null;
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    }
                    Log.d(TAG, "deInit: X");
                }
            } finally {
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    public int getVersionCode() {
        return ImageCodec.getVersionCode();
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void init(Context context) {
        String str = TAG;
        Log.d(str, "init: E");
        synchronized (this.mDataLock) {
            try {
                if (!this.mInitialized) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, str);
                    this.mWakeLock = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    HandlerThread handlerThread = new HandlerThread("ImageCodecThread");
                    this.mCodecOperationThread = handlerThread;
                    handlerThread.start();
                    this.mCodecOperationHandler = new Handler(this.mCodecOperationThread.getLooper());
                    HandlerThread handlerThread2 = new HandlerThread("RequestDispatcher");
                    this.mRequestDispatchThread = handlerThread2;
                    handlerThread2.start();
                    this.mRequestDispatchHandler = new ReprocessHandler(this.mRequestDispatchThread.getLooper());
                    this.mInitialized = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d(str, "init: X");
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void setOutputPictureSpec(int i10, int i11, int i12) {
        if (i12 != 256) {
            throw new IllegalArgumentException("Only supports JPEG encoding");
        }
        if (this.mJpegOutputConfiguration == null) {
            String str = TAG;
            StringBuilder sbB = C0589l2.b(i10, i11, "setOutputPictureSpec: ", "x", "@");
            sbB.append(Integer.toHexString(i12));
            Log.d(str, sbB.toString());
            this.mJpegOutputConfiguration = new OutputConfiguration(i10, i11, i12);
        }
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void submit(ReprocessData reprocessData) {
        String str = TAG;
        Log.d(str, "submit: " + reprocessData.getImageTag());
        if (reprocessData.getResultListener() == null) {
            Log.d(str, "submit: drop this request due to no callback was provided!");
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
            Log.d(str, "submit: image: " + image2 + " | " + timestamp);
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
    private HardwareCodecReprocessor() {
        this.mCodecLock = new Object();
        this.mDataLock = new Object();
        this.mTaskDataList = new LinkedList<>();
    }
}
