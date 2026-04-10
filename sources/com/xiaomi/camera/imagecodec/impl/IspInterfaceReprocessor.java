package com.xiaomi.camera.imagecodec.impl;

import A.C0589l2;
import A.X;
import android.content.Context;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.PowerManager;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.xiaomi.camera.imagecodec.BaseReprocessor;
import com.xiaomi.camera.imagecodec.FeatureSetting;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.OutputConfiguration;
import com.xiaomi.camera.imagecodec.QueryFeatureSettingParameter;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.isp.ISPResult;
import com.xiaomi.camera.isp.IspBuffer;
import com.xiaomi.camera.isp.IspInterface;
import com.xiaomi.camera.isp.IspInterfaceIO;
import com.xiaomi.camera.isp.IspInterfaceInfo;
import com.xiaomi.camera.isp.IspRequest;
import com.xiaomi.camera.isp.IspStream;
import com.xiaomi.engine.Log;
import com.xiaomi.protocol.ICustomCaptureResult;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class IspInterfaceReprocessor extends BaseReprocessor {
    private static final int MAX_IMAGE_BUFFER_SIZE = 2;
    private static final int MAX_INPUT_STREAM_ID = 100;
    private static final int MSG_DESTROY_ENCODER = 2;
    private static final int MSG_EARLY_META = 102;
    private static final int MSG_NATIVE_SERVICE_DIED = 101;
    private static final int MSG_REPROCESS_IMAGE = 1;
    private IspInterface mActiveIspInterface;
    private Handler mCodecOperationHandler;
    private HandlerThread mCodecOperationThread;
    private ReprocessData mCurrentProcessingData;
    private boolean mInitialized;
    private int mMaxJpegSize;
    private int mNextStreamId;
    private Size mRawInputSize;
    private long mReprocessStartTime;
    private Handler mRequestDispatchHandler;
    private HandlerThread mRequestDispatchThread;
    private PowerManager.WakeLock mWakeLock;
    private final String TAG = "IspReprocessor@" + hashCode();
    private final Object mCodecLock = new Object();
    private final Object mDataLock = new Object();
    private LinkedList<ReprocessData> mTaskDataList = new LinkedList<>();
    private Size mYuvTuningBufferSize = new Size(1280, 720);
    private HashMap<IspInterfaceIO, IspInterfaceInfo> mIspInterfaceInfoList = new HashMap<>();
    private HashMap<ReprocessData, Raw2YuvStatus> mRaw2YuvStatusMap = new HashMap<>();

    public class PicImageListener implements ImageReader.OnImageAvailableListener {
        public IspInterfaceIO mIO;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private PicImageListener() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            Log.d(IspInterfaceReprocessor.this.TAG, "onImageAvailable: received reprocessed image " + imageAcquireNextImage);
            byte[] jpegData = IspInterfaceReprocessor.getJpegData(imageAcquireNextImage);
            imageAcquireNextImage.close();
            synchronized (IspInterfaceReprocessor.this.mDataLock) {
                try {
                    if (IspInterfaceReprocessor.this.mCurrentProcessingData != null) {
                        IspInterfaceReprocessor ispInterfaceReprocessor = IspInterfaceReprocessor.this;
                        ispInterfaceReprocessor.releaseReprocessData(ispInterfaceReprocessor.mCurrentProcessingData);
                        IspInterfaceReprocessor.this.mCurrentProcessingData.getResultListener().onJpegAvailable(jpegData, IspInterfaceReprocessor.this.mCurrentProcessingData.getImageTag());
                        Log.d(IspInterfaceReprocessor.this.TAG, String.format("jpeg return for %s. cost=%d", IspInterfaceReprocessor.this.mCurrentProcessingData.getImageTag(), Long.valueOf(System.currentTimeMillis() - IspInterfaceReprocessor.this.mReprocessStartTime)));
                        IspInterfaceReprocessor.this.mCurrentProcessingData = null;
                        this.mIO.isIdle = true;
                    } else {
                        Log.w(IspInterfaceReprocessor.this.TAG, "onImageAvailable: null task!");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            IspInterfaceReprocessor.this.sendReprocessRequest();
        }
    }

    public class Raw2YuvStatus {
        public boolean isTuningBufferReady;
        public boolean isYuvBufferReady;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Raw2YuvStatus() {
        }

        public boolean isDone() {
            return this.isYuvBufferReady && this.isTuningBufferReady;
        }
    }

    public class ReprocessHandler extends Handler {
        public ReprocessHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Log.d(IspInterfaceReprocessor.this.TAG, "recv MSG_REPROCESS_IMAGE");
                if (IspInterfaceReprocessor.this.checkConditionIsReady()) {
                    IspInterfaceReprocessor.this.reprocessImage();
                    return;
                }
                return;
            }
            if (i10 == 2) {
                Log.d(IspInterfaceReprocessor.this.TAG, "recv MSG_DESTROY_ENCODER");
                synchronized (IspInterfaceReprocessor.this.mCodecLock) {
                    IspInterfaceReprocessor.this.clearIspInterfaceList();
                    IspInterfaceReprocessor.this.mActiveIspInterface = null;
                }
                IspInterfaceReprocessor.this.releaseWakeLock();
                return;
            }
            if (i10 == 101) {
                IspInterfaceReprocessor.this.processNativeMessage(i10);
            } else if (i10 != 102) {
                super.handleMessage(message);
            } else {
                IspInterfaceReprocessor.this.onEarlyMetadataCallback((ISPResult) message.obj);
            }
        }
    }

    public class TuningImageListener implements ImageReader.OnImageAvailableListener {
        public IspInterfaceIO mIO;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private TuningImageListener() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            boolean z4;
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            synchronized (IspInterfaceReprocessor.this.mDataLock) {
                if (IspInterfaceReprocessor.this.mCurrentProcessingData == null) {
                    long timestamp = imageAcquireNextImage.getTimestamp();
                    String str = IspInterfaceReprocessor.this.TAG;
                    Locale locale = Locale.ENGLISH;
                    Log.e(str, "receive tuning image: " + timestamp + ", null processing data");
                    imageAcquireNextImage.close();
                    return;
                }
                long timeStamp = IspInterfaceReprocessor.this.mCurrentProcessingData.getTotalCaptureResult().getTimeStamp();
                imageAcquireNextImage.setTimestamp(timeStamp);
                ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(imageAcquireNextImage);
                ImagePool.getInstance().queueImage(imageAcquireNextImage);
                Image image = ImagePool.getInstance().getImage(imageQueueKey, timeStamp);
                Log.d(IspInterfaceReprocessor.this.TAG, "receive tuning image: " + image + " | " + timeStamp);
                ImagePool.getInstance().holdImage(image);
                synchronized (IspInterfaceReprocessor.this.mDataLock) {
                    try {
                        z4 = false;
                        if (IspInterfaceReprocessor.this.mCurrentProcessingData != null) {
                            IspInterfaceReprocessor.this.mCurrentProcessingData.getResultListener().onTuningImageAvailable(image, IspInterfaceReprocessor.this.mCurrentProcessingData.getImageTag(), true);
                            Log.d(IspInterfaceReprocessor.this.TAG, String.format("tuning image return for %s. cost=%d", IspInterfaceReprocessor.this.mCurrentProcessingData.getImageTag(), Long.valueOf(System.currentTimeMillis() - IspInterfaceReprocessor.this.mReprocessStartTime)));
                            Raw2YuvStatus raw2YuvStatus = (Raw2YuvStatus) IspInterfaceReprocessor.this.mRaw2YuvStatusMap.get(IspInterfaceReprocessor.this.mCurrentProcessingData);
                            raw2YuvStatus.isTuningBufferReady = true;
                            if (raw2YuvStatus.isDone()) {
                                this.mIO.isIdle = true;
                                IspInterfaceReprocessor ispInterfaceReprocessor = IspInterfaceReprocessor.this;
                                ispInterfaceReprocessor.releaseReprocessData(ispInterfaceReprocessor.mCurrentProcessingData);
                                IspInterfaceReprocessor.this.mRaw2YuvStatusMap.remove(IspInterfaceReprocessor.this.mCurrentProcessingData);
                                IspInterfaceReprocessor.this.mCurrentProcessingData = null;
                                z4 = true;
                            }
                        } else {
                            Log.e(IspInterfaceReprocessor.this.TAG, "receive tuning image: null processing data error");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z4) {
                    IspInterfaceReprocessor.this.sendReprocessRequest();
                }
            }
        }
    }

    public class YuvImageListener implements ImageReader.OnImageAvailableListener {
        public IspInterfaceIO mIO;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private YuvImageListener() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            boolean z4;
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            synchronized (IspInterfaceReprocessor.this.mDataLock) {
                if (IspInterfaceReprocessor.this.mCurrentProcessingData == null) {
                    Log.e(IspInterfaceReprocessor.this.TAG, String.format("receive yuv image: %d, null processing data", Long.valueOf(imageAcquireNextImage.getTimestamp())));
                    imageAcquireNextImage.close();
                    return;
                }
                long timeStamp = IspInterfaceReprocessor.this.mCurrentProcessingData.getTotalCaptureResult().getTimeStamp();
                imageAcquireNextImage.setTimestamp(timeStamp);
                ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(imageAcquireNextImage);
                ImagePool.getInstance().queueImage(imageAcquireNextImage);
                Image image = ImagePool.getInstance().getImage(imageQueueKey, timeStamp);
                Log.d(IspInterfaceReprocessor.this.TAG, "receive yuv image: " + image + " | " + timeStamp);
                ImagePool.getInstance().holdImage(image);
                synchronized (IspInterfaceReprocessor.this.mDataLock) {
                    try {
                        z4 = false;
                        if (IspInterfaceReprocessor.this.mCurrentProcessingData != null) {
                            IspInterfaceReprocessor.this.mCurrentProcessingData.getResultListener().onYuvAvailable(image, IspInterfaceReprocessor.this.mCurrentProcessingData.getImageTag(), true);
                            Log.d(IspInterfaceReprocessor.this.TAG, String.format("yuv return for %s. cost=%d", IspInterfaceReprocessor.this.mCurrentProcessingData.getImageTag(), Long.valueOf(System.currentTimeMillis() - IspInterfaceReprocessor.this.mReprocessStartTime)));
                            Raw2YuvStatus raw2YuvStatus = (Raw2YuvStatus) IspInterfaceReprocessor.this.mRaw2YuvStatusMap.get(IspInterfaceReprocessor.this.mCurrentProcessingData);
                            raw2YuvStatus.isYuvBufferReady = true;
                            if (raw2YuvStatus.isDone()) {
                                this.mIO.isIdle = true;
                                IspInterfaceReprocessor ispInterfaceReprocessor = IspInterfaceReprocessor.this;
                                ispInterfaceReprocessor.releaseReprocessData(ispInterfaceReprocessor.mCurrentProcessingData);
                                IspInterfaceReprocessor.this.mRaw2YuvStatusMap.remove(IspInterfaceReprocessor.this.mCurrentProcessingData);
                                IspInterfaceReprocessor.this.mCurrentProcessingData = null;
                                z4 = true;
                            }
                        } else {
                            Log.e(IspInterfaceReprocessor.this.TAG, "receive yuv image: null processing data error");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z4) {
                    IspInterfaceReprocessor.this.sendReprocessRequest();
                }
            }
        }
    }

    private void acquireWakeLock() {
        if (this.mWakeLock.isHeld()) {
            return;
        }
        Log.d(this.TAG, "acquireWakeLock");
        this.mWakeLock.acquire();
    }

    private int align(int i10, int i11) {
        return (~(i11 - 1)) & ((i10 + i11) - 1);
    }

    private void cacheIspInterface(IspInterfaceIO ispInterfaceIO, IspInterfaceInfo ispInterfaceInfo) {
        synchronized (this.mCodecLock) {
            try {
                if (!this.mIspInterfaceInfoList.containsKey(ispInterfaceIO)) {
                    this.mIspInterfaceInfoList.put(ispInterfaceIO, ispInterfaceInfo);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public boolean checkConditionIsReady() {
        Size size;
        synchronized (this.mDataLock) {
            try {
                if (this.mCurrentProcessingData != null) {
                    Log.d(this.TAG, "checkConditionIsReady: processor is busy!");
                    return false;
                }
                ReprocessData reprocessDataPeek = this.mTaskDataList.peek();
                if (reprocessDataPeek == null) {
                    Log.w(this.TAG, "checkConditionIsReady: ignore null request!");
                    return false;
                }
                OutputConfiguration outputConfiguration = new OutputConfiguration(reprocessDataPeek.getOutputWidth(), reprocessDataPeek.getOutputHeight(), reprocessDataPeek.getOutputFormat());
                Image image = reprocessDataPeek.getMainImage().get(0);
                boolean z4 = 32 == image.getFormat() || 37 == image.getFormat();
                int yuvInputWidth = z4 ? reprocessDataPeek.getYuvInputWidth() : image.getWidth();
                int yuvInputHeight = z4 ? reprocessDataPeek.getYuvInputHeight() : image.getHeight();
                Size size2 = new Size(yuvInputWidth, yuvInputHeight);
                Log.d(this.TAG, "yuvInputSize = " + size2);
                if (isMFNRSupported() || z4) {
                    int rawInputWidth = reprocessDataPeek.getRawInputWidth();
                    int rawInputHeight = reprocessDataPeek.getRawInputHeight();
                    if (rawInputWidth <= 0 || rawInputHeight <= 0) {
                        Size size3 = new Size(yuvInputWidth, yuvInputHeight);
                        Log.w(this.TAG, "override rawInputSize = " + size3);
                        size = size3;
                    } else {
                        size = new Size(rawInputWidth, rawInputHeight);
                        Log.d(this.TAG, "rawInputSize = " + size);
                    }
                    this.mRawInputSize = size;
                } else {
                    size = null;
                }
                IspInterfaceIO ispInterfaceIO = new IspInterfaceIO(size2, size, outputConfiguration, z4 ? image.getFormat() : 32);
                IspInterfaceInfo cachedIspInterfaceInfo = getCachedIspInterfaceInfo(ispInterfaceIO);
                if (cachedIspInterfaceInfo == null) {
                    ICustomCaptureResult totalCaptureResult = reprocessDataPeek.getTotalCaptureResult();
                    cachedIspInterfaceInfo = createIspInterfaceInfo(ispInterfaceIO, totalCaptureResult != null ? totalCaptureResult.getResults() : null);
                } else {
                    cachedIspInterfaceInfo.mInputOutput.isIdle = false;
                }
                synchronized (this.mCodecLock) {
                    this.mActiveIspInterface = cachedIspInterfaceInfo.getIspInterface();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIspInterfaceList() {
        synchronized (this.mCodecLock) {
            try {
                for (IspInterfaceInfo ispInterfaceInfo : this.mIspInterfaceInfoList.values()) {
                    if (ispInterfaceInfo != null) {
                        ispInterfaceInfo.release();
                    }
                }
                this.mIspInterfaceInfoList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @WorkerThread
    private IspInterfaceInfo createIspInterfaceInfo(@NonNull IspInterfaceIO ispInterfaceIO, @NonNull Parcelable parcelable) {
        ImageReader imageReaderInitImageReader;
        ImageReader imageReaderInitImageReader2;
        Size yuvInputSize = ispInterfaceIO.getYuvInputSize();
        Size rawInputSize = ispInterfaceIO.getRawInputSize();
        OutputConfiguration picOutputConfiguration = ispInterfaceIO.getPicOutputConfiguration();
        StringBuilder sb2 = new StringBuilder("createIspInterface>>");
        Locale locale = Locale.ENGLISH;
        sb2.append(X.g(yuvInputSize.getWidth(), yuvInputSize.getHeight(), "yuvInput[", "x", "]"));
        if (rawInputSize != null) {
            sb2.append(X.g(rawInputSize.getWidth(), rawInputSize.getHeight(), " rawInput[", "x", "]"));
        }
        int width = picOutputConfiguration.getWidth();
        int height = picOutputConfiguration.getHeight();
        int format = picOutputConfiguration.getFormat();
        StringBuilder sbB = C0589l2.b(width, height, " output[", "x", "@");
        sbB.append(format);
        sbB.append("]");
        sb2.append(sbB.toString());
        Log.d(this.TAG, sb2.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IspStream(getNextStreamId(), yuvInputSize.getWidth(), yuvInputSize.getHeight(), getRowStride(yuvInputSize.getWidth(), yuvInputSize.getHeight(), 35), 35));
        PicImageListener picImageListener = new PicImageListener();
        picImageListener.mIO = ispInterfaceIO;
        ImageReader imageReaderInitImageReader3 = initImageReader(picOutputConfiguration.getWidth(), picOutputConfiguration.getHeight(), picOutputConfiguration.getFormat(), picImageListener);
        if (rawInputSize != null) {
            int i10 = ispInterfaceIO.mRawFormat;
            int[] rowStride = getRowStride(rawInputSize.getWidth(), rawInputSize.getHeight(), i10);
            OutputConfiguration yuvOutputConfiguration = ispInterfaceIO.getYuvOutputConfiguration();
            arrayList.add(new IspStream(getNextStreamId(), rawInputSize.getWidth(), rawInputSize.getHeight(), rowStride, i10));
            YuvImageListener yuvImageListener = new YuvImageListener();
            yuvImageListener.mIO = ispInterfaceIO;
            imageReaderInitImageReader = initImageReader(yuvOutputConfiguration.getWidth(), yuvOutputConfiguration.getHeight(), 35, yuvImageListener);
        } else {
            imageReaderInitImageReader = null;
        }
        if (rawInputSize != null) {
            int width2 = this.mYuvTuningBufferSize.getWidth();
            int height2 = this.mYuvTuningBufferSize.getHeight();
            TuningImageListener tuningImageListener = new TuningImageListener();
            tuningImageListener.mIO = ispInterfaceIO;
            imageReaderInitImageReader2 = initImageReader(width2, height2, 842094169, tuningImageListener);
        } else {
            imageReaderInitImageReader2 = null;
        }
        IspInterfaceInfo ispInterfaceInfo = new IspInterfaceInfo(IspInterface.create(arrayList, imageReaderInitImageReader3.getSurface(), imageReaderInitImageReader == null ? null : imageReaderInitImageReader.getSurface(), imageReaderInitImageReader2 == null ? null : imageReaderInitImageReader2.getSurface(), this.mMaxJpegSize, parcelable, this.mRequestDispatchHandler), ispInterfaceIO, imageReaderInitImageReader3, imageReaderInitImageReader, imageReaderInitImageReader2);
        trimIspInterfaceListIfNeeded();
        cacheIspInterface(ispInterfaceIO, ispInterfaceInfo);
        Log.d(this.TAG, "createIspInterface<<");
        return ispInterfaceInfo;
    }

    private IspInterfaceInfo getCachedIspInterfaceInfo(IspInterfaceIO ispInterfaceIO) {
        synchronized (this.mCodecLock) {
            try {
                IspInterfaceInfo ispInterfaceInfo = this.mIspInterfaceInfoList.get(ispInterfaceIO);
                if (ispInterfaceInfo == null || !ispInterfaceInfo.isValid()) {
                    return null;
                }
                return ispInterfaceInfo;
            } catch (Throwable th2) {
                throw th2;
            }
        }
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

    private int getNextStreamId() {
        int i10 = this.mNextStreamId + 1;
        this.mNextStreamId = i10;
        return i10 % 100;
    }

    private int[] getRowStride(int i10, int i11, int i12) {
        return ImagePool.getInstance().getRowStride(new ImagePool.ImageFormat(i10, i11, i12));
    }

    private ImageReader initImageReader(int i10, int i11, int i12, ImageReader.OnImageAvailableListener onImageAvailableListener) {
        String str = this.TAG;
        StringBuilder sbB = C0589l2.b(i10, i11, "initImageReader>>", "x", "@");
        sbB.append(i12);
        Log.d(str, sbB.toString());
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i10, i11, i12, 2);
        imageReaderNewInstance.setOnImageAvailableListener(onImageAvailableListener, this.mCodecOperationHandler);
        Log.d(this.TAG, "initImageReader<<");
        return imageReaderNewInstance;
    }

    private void onServiceDied() {
        Log.e(this.TAG, "onServiceDied>>");
        synchronized (this.mDataLock) {
            try {
                ReprocessData reprocessData = this.mCurrentProcessingData;
                if (reprocessData != null) {
                    reprocessData.setKeepTuningImage(false);
                    releaseReprocessData(this.mCurrentProcessingData);
                    this.mCurrentProcessingData.getResultListener().onError("isp hidl service died", this.mCurrentProcessingData.getImageTag());
                    this.mCurrentProcessingData = null;
                }
                for (ReprocessData reprocessData2 : this.mTaskDataList) {
                    reprocessData2.setKeepTuningImage(false);
                    releaseReprocessData(reprocessData2);
                    reprocessData2.getResultListener().onError("isp hidl service died", reprocessData2.getImageTag());
                }
                this.mTaskDataList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.mCodecLock) {
            this.mActiveIspInterface = null;
        }
        clearIspInterfaceList();
        this.mRequestDispatchHandler.sendEmptyMessageDelayed(2, 30000L);
        Log.e(this.TAG, "onServiceDied<<");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processNativeMessage(int i10) {
        if (101 == i10) {
            onServiceDied();
            return;
        }
        Log.w(this.TAG, "unsupported native msg: " + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseReprocessData(ReprocessData reprocessData) {
        ArrayList<Image> tuningImage;
        ArrayList<Image> mainImage = reprocessData.getMainImage();
        if (mainImage != null) {
            for (Image image : mainImage) {
                image.close();
                ImagePool.getInstance().releaseImage(image);
            }
        }
        if (reprocessData.isKeepTuningImage() || (tuningImage = reprocessData.getTuningImage()) == null) {
            return;
        }
        for (Image image2 : tuningImage) {
            image2.close();
            ImagePool.getInstance().releaseImage(image2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseWakeLock() {
        if (this.mWakeLock.isHeld()) {
            Log.d(this.TAG, "releaseWakeLock");
            this.mWakeLock.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void reprocessImage() {
        long inputStreamId;
        Log.d(this.TAG, "reprocessImage>>");
        synchronized (this.mDataLock) {
            try {
                ReprocessData reprocessDataPoll = this.mTaskDataList.poll();
                if (reprocessDataPoll == null) {
                    Log.wtf(this.TAG, "processingData is null!");
                    return;
                }
                this.mCurrentProcessingData = reprocessDataPoll;
                Log.d(this.TAG, "reprocessImage: tag=" + reprocessDataPoll.getImageTag());
                ICustomCaptureResult totalCaptureResult = reprocessDataPoll.getTotalCaptureResult();
                if (totalCaptureResult == null) {
                    Log.wtf(this.TAG, "reprocessImage<<null metadata!");
                    return;
                }
                ArrayList<Image> mainImage = reprocessDataPoll.getMainImage();
                int size = mainImage.size();
                if (size == 0) {
                    Log.w(this.TAG, "reprocessImage<<null input buffer!");
                    return;
                }
                final Image image = mainImage.get(0);
                int format = image.getFormat();
                boolean z4 = 32 == format || 37 == format;
                if (z4) {
                    synchronized (this.mDataLock) {
                        this.mRaw2YuvStatusMap.put(reprocessDataPoll, new Raw2YuvStatus());
                    }
                    synchronized (this.mCodecLock) {
                        try {
                            IspInterface ispInterface = this.mActiveIspInterface;
                            if (ispInterface == null) {
                                Log.e(this.TAG, "reprocessImage: skip raw task " + image.getTimestamp());
                                return;
                            }
                            inputStreamId = ispInterface.getInputStreamId(this.mRawInputSize.getWidth(), this.mRawInputSize.getHeight(), image.getFormat());
                        } finally {
                        }
                    }
                } else {
                    synchronized (this.mCodecLock) {
                        try {
                            IspInterface ispInterface2 = this.mActiveIspInterface;
                            if (ispInterface2 == null) {
                                Log.e(this.TAG, "reprocessImage: skip task " + image.getTimestamp());
                                return;
                            }
                            inputStreamId = ispInterface2.getInputStreamId(image.getWidth(), image.getHeight(), image.getFormat());
                        } finally {
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(size);
                ArrayList<Image> tuningImage = reprocessDataPoll.getTuningImage();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(new IspBuffer(inputStreamId, mainImage.get(i10), tuningImage == null ? null : tuningImage.get(i10)));
                }
                int reprocessFunctionType = reprocessDataPoll.getReprocessFunctionType();
                final int outputFormat = ((32 == format || 37 == format) && (ReprocessData.REPROCESS_FUNCTION_RAW_MFNR == reprocessFunctionType || ReprocessData.REPROCESS_FUNCTION_RAW_SUPERNIGHT == reprocessFunctionType)) ? 35 : reprocessDataPoll.getOutputFormat();
                final IspRequest ispRequest = new IspRequest((int) totalCaptureResult.getFrameNumber(), reprocessDataPoll.isFrontMirror() ? 1 : 0, totalCaptureResult.getResults(), arrayList, reprocessDataPoll.getCropRegion(), reprocessFunctionType, reprocessDataPoll.getOrientation(), reprocessDataPoll.isRemosaic());
                Log.d(this.TAG, "reprocessImage: requestFrameNo=" + totalCaptureResult.getFrameNumber());
                this.mReprocessStartTime = System.currentTimeMillis();
                Handler handler = this.mCodecOperationHandler;
                if (handler != null) {
                    final boolean z7 = z4;
                    handler.post(new Runnable() { // from class: com.xiaomi.camera.imagecodec.impl.IspInterfaceReprocessor.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Log.d(IspInterfaceReprocessor.this.TAG, "reprocessImage: " + image + " | " + image.getTimestamp());
                            synchronized (IspInterfaceReprocessor.this.mCodecLock) {
                                try {
                                    if (IspInterfaceReprocessor.this.mActiveIspInterface == null) {
                                        Log.e(IspInterfaceReprocessor.this.TAG, "reprocessImage: skip " + image.getTimestamp());
                                        return;
                                    }
                                    boolean z10 = z7;
                                    if (!z10 && outputFormat == 256) {
                                        Log.d(IspInterfaceReprocessor.this.TAG, "encode_i420_2_jpeg");
                                        IspInterfaceReprocessor.this.mActiveIspInterface.yuvToJpeg(ispRequest);
                                    } else if (z10 && outputFormat == 256) {
                                        Log.d(IspInterfaceReprocessor.this.TAG, "raw2jpeg");
                                        IspInterfaceReprocessor.this.mActiveIspInterface.rawToJpeg(ispRequest);
                                    } else if (z10 && outputFormat != 256) {
                                        Log.d(IspInterfaceReprocessor.this.TAG, "raw2yuv");
                                        IspInterfaceReprocessor.this.mActiveIspInterface.rawToYuv(ispRequest);
                                    } else if (z10 || outputFormat != 1212500294) {
                                        Log.d(IspInterfaceReprocessor.this.TAG, "encode_i420_2_jpeg default");
                                        IspInterfaceReprocessor.this.mActiveIspInterface.yuvToJpeg(ispRequest);
                                    } else {
                                        Log.d(IspInterfaceReprocessor.this.TAG, "yuv2Heif");
                                        IspInterfaceReprocessor.this.mActiveIspInterface.yuvToHeif(ispRequest);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    });
                }
                Log.d(this.TAG, "reprocessImage<<");
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendReprocessRequest() {
        Log.i(this.TAG, "=============================================================");
        if (!this.mInitialized) {
            Log.w(this.TAG, "sendReprocessRequest: NOT initialized!");
            return;
        }
        synchronized (this.mDataLock) {
            try {
                if (this.mTaskDataList.isEmpty()) {
                    Log.d(this.TAG, "sendReprocessRequest: idle. Try to close device 30s later.");
                    this.mRequestDispatchHandler.sendEmptyMessageDelayed(2, 30000L);
                    return;
                }
                if (this.mRequestDispatchHandler.hasMessages(2)) {
                    this.mRequestDispatchHandler.removeMessages(2);
                }
                if (this.mRequestDispatchHandler.hasMessages(1)) {
                    Log.d(this.TAG, "sendReprocessRequest: BUSY");
                } else {
                    Log.d(this.TAG, "sendReprocessRequest: send MSG_REPROCESS_IMAGE");
                    this.mRequestDispatchHandler.sendEmptyMessageDelayed(1, 0L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void trimIspInterfaceListIfNeeded() {
        synchronized (this.mCodecLock) {
            try {
                int size = this.mIspInterfaceInfoList.size();
                if (size >= 3) {
                    Iterator<Map.Entry<IspInterfaceIO, IspInterfaceInfo>> it = this.mIspInterfaceInfoList.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<IspInterfaceIO, IspInterfaceInfo> next = it.next();
                        IspInterfaceIO key = next.getKey();
                        IspInterfaceInfo value = next.getValue();
                        if (key.isIdle && value.getIspInterface() != this.mActiveIspInterface) {
                            Log.i(this.TAG, "trim interface");
                            value.release();
                            it.remove();
                            size--;
                            if (size < 3) {
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    public void customize(HashMap map) {
        Boolean bool = (Boolean) map.get(101);
        if (bool != null) {
            this.mIsMFNRSupported = bool.booleanValue();
        }
        Integer num = (Integer) map.get(102);
        if (num != null && num.intValue() > 0) {
            this.mMaxJpegSize = num.intValue();
        }
        Size size = (Size) map.get(103);
        if (size != null) {
            this.mYuvTuningBufferSize = size;
        }
        Log.d(this.TAG, "customize: maxJpegSize=" + num + ", yuvTuningBufferSize=" + size + ", mfnrOn=" + this.mIsMFNRSupported);
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void deInit() {
        Log.d(this.TAG, "deInit>>");
        synchronized (this.mDataLock) {
            try {
                if (this.mInitialized) {
                    this.mInitialized = false;
                    this.mCurrentProcessingData = null;
                    clearIspInterfaceList();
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
                    Log.d(this.TAG, "deInit<<");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    public int getVersionCode() {
        return IspInterface.getVersionCode();
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void init(Context context) {
        Log.d(this.TAG, "init>>");
        synchronized (this.mDataLock) {
            try {
                if (!this.mInitialized) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, this.TAG);
                    this.mWakeLock = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    HandlerThread handlerThread = new HandlerThread("IspHandlerThread");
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
        Log.d(this.TAG, "init<<");
    }

    public void onEarlyMetadataCallback(ISPResult iSPResult) {
        synchronized (this.mDataLock) {
            try {
                ReprocessData reprocessData = this.mCurrentProcessingData;
                if (reprocessData != null) {
                    reprocessData.getResultListener().onEarlyMetaAvailable(iSPResult);
                    Log.d(this.TAG, String.format("early meta return for %s. cost=%d", this.mCurrentProcessingData.getImageTag(), Long.valueOf(System.currentTimeMillis() - this.mReprocessStartTime)));
                } else {
                    Log.e(this.TAG, "receive yuv image: null processing data error");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    public FeatureSetting queryFeatureSetting(@NonNull IspInterfaceIO ispInterfaceIO, @NonNull Parcelable parcelable, @NonNull QueryFeatureSettingParameter queryFeatureSettingParameter, boolean z4) {
        IspInterfaceInfo cachedIspInterfaceInfo = getCachedIspInterfaceInfo(ispInterfaceIO);
        if (cachedIspInterfaceInfo == null) {
            cachedIspInterfaceInfo = createIspInterfaceInfo(ispInterfaceIO, parcelable);
        } else {
            cachedIspInterfaceInfo.mInputOutput.isIdle = false;
        }
        if (z4) {
            return cachedIspInterfaceInfo.getIspInterface().queryFeatureSetting(queryFeatureSettingParameter);
        }
        return null;
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void setOutputPictureSpec(int i10, int i11, int i12) {
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void submit(ReprocessData reprocessData) {
        Log.d(this.TAG, "submit: " + reprocessData.getImageTag());
        if (!this.mInitialized) {
            throw new RuntimeException("NOT initialized. Call init() first!");
        }
        if (reprocessData.getResultListener() == null) {
            releaseReprocessData(reprocessData);
            Log.d(this.TAG, "submit: drop this request due to no callback was provided!");
            return;
        }
        ArrayList<Image> mainImage = reprocessData.getMainImage();
        int size = mainImage == null ? 0 : mainImage.size();
        if (size == 0) {
            Log.w(this.TAG, "submit: empty data list");
            return;
        }
        acquireWakeLock();
        if (!reprocessData.isImageFromPool()) {
            int i10 = size + 1;
            Image image = mainImage.get(0);
            ImagePool.getInstance();
            ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(image);
            while (ImagePool.getInstance().isImageQueueFull(imageQueueKey, i10)) {
                Log.w(this.TAG, "submit: wait main image pool>>");
                ImagePool.getInstance().waitIfImageQueueFull(imageQueueKey, i10, 0);
                Log.w(this.TAG, "submit: wait main image pool<<");
            }
            ArrayList<Image> arrayList = new ArrayList<>(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(queueImageToPool(mainImage.get(i11)));
            }
            reprocessData.setMainImage(arrayList);
            Iterator<Image> it = mainImage.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            reprocessData.getDataStatusCallback().onImageClosed(mainImage);
        }
        ArrayList<Image> tuningImage = reprocessData.getTuningImage();
        if (tuningImage != null && tuningImage.size() > 0 && !reprocessData.isTuningImageFromPool() && !reprocessData.isKeepTuningImage()) {
            int i12 = size + 1;
            Image image2 = tuningImage.get(0);
            ImagePool.getInstance();
            ImagePool.ImageFormat imageQueueKey2 = ImagePool.toImageQueueKey(image2);
            while (ImagePool.getInstance().isImageQueueFull(imageQueueKey2, i12)) {
                Log.w(this.TAG, "submit: wait tuning image pool>>");
                ImagePool.getInstance().waitIfImageQueueFull(imageQueueKey2, i12, 0);
                Log.w(this.TAG, "submit: wait tuning image pool<<");
            }
            ArrayList<Image> arrayList2 = new ArrayList<>(size);
            for (int i13 = 0; i13 < size; i13++) {
                arrayList2.add(queueImageToPool(tuningImage.get(i13)));
            }
            reprocessData.setTuningImage(arrayList2);
            Iterator<Image> it2 = tuningImage.iterator();
            while (it2.hasNext()) {
                it2.next().close();
            }
            reprocessData.getDataStatusCallback().onImageClosed(tuningImage);
        }
        synchronized (this.mDataLock) {
            this.mTaskDataList.add(reprocessData);
        }
        sendReprocessRequest();
    }
}
