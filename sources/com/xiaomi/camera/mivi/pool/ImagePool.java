package com.xiaomi.camera.mivi.pool;

import A.B2;
import A.C0589l2;
import A.X;
import android.media.Image;
import android.media.ImageWriter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ImagePool {
    private static final int MAX_IMAGE_POOL_SIZE_DEFAULT = 60;
    private static final int MIVI_MATRIX_API_VERSION = 2212130;
    public static final String STATIC_TAG = "ImagePool";
    private static final int TRIM_POOL_IMAGES_COUNT = 10;
    private String TAG;
    private final Map<ImageFormat, Integer> mAcquiredImageCountMap;
    private int mAllAcquiredImageCount;
    private final Map<Image, ImageFormat> mHoldImages;
    private final Object mImageQueueLock;
    private final Map<ImageFormat, ImageQueue> mImageQueueMap;
    private final Handler mImageReaderHandler;
    private final HandlerThread mImageReaderHandlerThread;
    private final Handler mImageWriterHandler;
    private final HandlerThread mImageWriterHandlerThread;
    private final Map<ImageFormat, Integer> mPooledImageCountMap;
    private final Object mQueueSizeLock;
    private final Map<ImageFormat, int[]> mRowStrides;
    private boolean sInited;
    private int sMaxAcquireImageCount;
    private int sMaxDequeueImageCount;
    private int sMaxSize;

    public static class HalImagePoolHolder {
        static ImagePool sInstance = new ImagePool("HalImagePool", 0);
    }

    public static class ImageFormat {
        private int mFormat;
        private int mHeight;
        private int mIndex;
        private int mWidth;

        public ImageFormat(int i10, int i11, int i12, int i13) {
            this.mWidth = i10;
            this.mHeight = i11;
            this.mFormat = i12;
            this.mIndex = i13;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof ImageFormat)) {
                return super.equals(obj);
            }
            ImageFormat imageFormat = (ImageFormat) obj;
            return this.mWidth == imageFormat.getWidth() && this.mHeight == imageFormat.getHeight() && this.mFormat == imageFormat.getFormat() && this.mIndex == imageFormat.getIndex();
        }

        public int getFormat() {
            return this.mFormat;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getIndex() {
            return this.mIndex;
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int hashCode() {
            int i10 = this.mWidth;
            int i11 = (i10 >>> 8) | (i10 << 8);
            int i12 = this.mHeight;
            return this.mIndex ^ ((i11 ^ this.mFormat) ^ ((i12 >>> 16) | (i12 << 16)));
        }
    }

    public static class ImagePoolHolder {
        static ImagePool sInstance = new ImagePool("AlgoImagePool", 0);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 java.lang.String) A[MD:(java.lang.String):void (m)] (LINE:1) call: com.xiaomi.camera.mivi.pool.ImagePool.<init>(java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ImagePool(String str, int i10) {
        this(str);
    }

    private int changeAcquiredImageCountLocked(ImageFormat imageFormat, int i10) {
        Integer num = this.mAcquiredImageCountMap.get(imageFormat);
        if (num == null) {
            num = numValueOf;
        }
        int iIntValue = num.intValue() + i10;
        numValueOf = iIntValue >= 0 ? Integer.valueOf(iIntValue) : 0;
        this.mAcquiredImageCountMap.put(imageFormat, numValueOf);
        return numValueOf.intValue();
    }

    private int changePooledImageCountLocked(ImageFormat imageFormat, int i10) {
        Integer num = this.mPooledImageCountMap.get(imageFormat);
        if (num == null) {
            num = numValueOf;
        }
        int iIntValue = num.intValue() + i10;
        numValueOf = iIntValue >= 0 ? Integer.valueOf(iIntValue) : 0;
        this.mPooledImageCountMap.put(imageFormat, numValueOf);
        return numValueOf.intValue();
    }

    private ImageQueue createImageQueue(ImageFormat imageFormat, boolean z4) {
        ImageQueue imageQueue = new ImageQueue(imageFormat, this.mImageReaderHandler, this.mImageWriterHandler, this.sMaxAcquireImageCount, this.sMaxDequeueImageCount);
        if (z4) {
            synchronized (this.mImageQueueLock) {
                try {
                    this.mImageQueueMap.put(imageFormat, imageQueue);
                    if (this.mImageQueueMap.size() > 10) {
                        String str = this.TAG;
                        Locale locale = Locale.ENGLISH;
                        Log.w(str, "Too much(" + this.mImageQueueMap.size() + ") ImageQueue are created", new Object[0]);
                    }
                } finally {
                }
            }
        }
        return imageQueue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private int getAcquiredImageCountLocked(ImageFormat imageFormat) {
        Integer num;
        if (imageFormat == null || (num = this.mAcquiredImageCountMap.get(imageFormat)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static ImagePool getHalPoolInstance() {
        return HalImagePoolHolder.sInstance;
    }

    private ImageQueue getImageQueue(ImageFormat imageFormat) {
        ImageQueue imageQueue;
        synchronized (this.mImageQueueLock) {
            imageQueue = this.mImageQueueMap.get(imageFormat);
        }
        return imageQueue;
    }

    public static ImagePool getInstance() {
        return ImagePoolHolder.sInstance;
    }

    public static int getMiviMatrixVersion() {
        return MIVI_MATRIX_API_VERSION;
    }

    public static ImageWriter makeImageWriter(Surface surface, int i10, boolean z4) {
        if (Build.VERSION.SDK_INT <= 29) {
            return ImageWriter.newInstance(surface, i10);
        }
        try {
            Method declaredMethod = ImageWriter.class.getDeclaredMethod("newInstance", Surface.class, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return (ImageWriter) declaredMethod.invoke(null, surface, Integer.valueOf(i10), Boolean.valueOf(z4));
        } catch (Exception unused) {
            Log.d("ImagePool", "could not find our method, try android method", new Object[0]);
            return ImageWriter.newInstance(surface, i10);
        }
    }

    private boolean needTrimPoolBuffer() {
        int iMin = Math.min(this.sMaxAcquireImageCount, 10);
        synchronized (this.mQueueSizeLock) {
            try {
                if (this.mAllAcquiredImageCount > this.sMaxSize) {
                    return true;
                }
                for (Map.Entry<ImageFormat, Integer> entry : this.mPooledImageCountMap.entrySet()) {
                    if (entry.getValue() != null && entry.getValue().intValue() >= iMin) {
                        return true;
                    }
                }
                for (Map.Entry<ImageFormat, Integer> entry2 : this.mAcquiredImageCountMap.entrySet()) {
                    if (entry2.getValue() != null && entry2.getValue().intValue() >= iMin) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ImageFormat toImageQueueKey(Image image, int i10) {
        if (image != null) {
            return new ImageFormat(image.getWidth(), image.getHeight(), image.getFormat(), i10);
        }
        return null;
    }

    public void clear() {
        Log.d(this.TAG, "clear: E", new Object[0]);
        try {
            synchronized (this.mImageQueueLock) {
                try {
                    Iterator<ImageQueue> it = this.mImageQueueMap.values().iterator();
                    while (it.hasNext()) {
                        it.next().close();
                    }
                    this.mImageQueueMap.clear();
                } finally {
                }
            }
            synchronized (this.mQueueSizeLock) {
                this.mAcquiredImageCountMap.clear();
                this.mPooledImageCountMap.clear();
                this.mAllAcquiredImageCount = 0;
            }
        } catch (Exception e) {
            Log.e(this.TAG, "clear ImagePool cause error: ", e);
        }
        Log.d(this.TAG, "clear: X", new Object[0]);
    }

    public int getAllAcquiredImageCount() {
        int i10;
        synchronized (this.mQueueSizeLock) {
            i10 = this.mAllAcquiredImageCount;
        }
        return i10;
    }

    public Image getAnEmptyImage(@NonNull ImageFormat imageFormat) {
        ImageQueue imageQueue;
        synchronized (this.mImageQueueLock) {
            try {
                imageQueue = getImageQueue(imageFormat);
                if (imageQueue == null) {
                    imageQueue = createImageQueue(imageFormat, true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Image imageDequeueImage = imageQueue.dequeueImage();
        imageDequeueImage.setTimestamp(System.currentTimeMillis());
        Log.d(this.TAG, "getAnEmptyImage: " + imageDequeueImage + " | " + imageDequeueImage.getTimestamp(), new Object[0]);
        return imageDequeueImage;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public Image getImage(long j10) {
        Log.w(this.TAG, "use getImage(ImageFormat, long) instead of this deprecated API", new Object[0]);
        synchronized (this.mImageQueueLock) {
            try {
                Iterator<ImageQueue> it = this.mImageQueueMap.values().iterator();
                while (it.hasNext()) {
                    Image image = it.next().getImage(j10);
                    if (image != null) {
                        return image;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int[] getRowStride(ImageFormat imageFormat) {
        int[] iArr = this.mRowStrides.get(imageFormat);
        if (iArr != null && iArr.length > 0) {
            return iArr;
        }
        ImageQueue imageQueueCreateImageQueue = createImageQueue(imageFormat, false);
        Image imageDequeueImage = imageQueueCreateImageQueue.dequeueImage();
        Image.Plane[] planes = imageDequeueImage.getPlanes();
        int[] iArr2 = new int[planes.length];
        for (int i10 = 0; i10 < planes.length; i10++) {
            iArr2[i10] = planes[i10].getRowStride();
        }
        this.mRowStrides.put(imageFormat, iArr2);
        imageDequeueImage.close();
        imageQueueCreateImageQueue.close();
        return iArr2;
    }

    public void holdImage(Image image, ImageFormat imageFormat) {
        synchronized (this.mQueueSizeLock) {
            if (image != null) {
                try {
                    this.mHoldImages.put(image, imageFormat);
                    int iChangeAcquiredImageCountLocked = changeAcquiredImageCountLocked(imageFormat, 1);
                    this.mAllAcquiredImageCount++;
                    Log.d(this.TAG, "holdImage: image: " + image + " | " + image.getTimestamp() + " qSize: " + iChangeAcquiredImageCountLocked + " | totalSize: " + this.mAllAcquiredImageCount, new Object[0]);
                    this.mQueueSizeLock.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void init(int i10, int i11) {
        init(i10, i11, 60);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isImageQueueFull(ImageFormat imageFormat, int i10) {
        boolean z4;
        ImageQueue imageQueue = getImageQueue(imageFormat);
        synchronized (this.mQueueSizeLock) {
            try {
                z4 = getAcquiredImageCountLocked(imageFormat) >= Math.max(0, (imageQueue != null ? imageQueue.getMaxAcquireImageCount() : this.sMaxAcquireImageCount) - i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z4;
    }

    public boolean isImageQueueTotalFull() {
        boolean z4;
        synchronized (this.mQueueSizeLock) {
            Log.d(this.TAG, "isImageQueueTotalFull: totalSize: " + this.mAllAcquiredImageCount, new Object[0]);
            z4 = this.mAllAcquiredImageCount >= this.sMaxSize;
        }
        return z4;
    }

    public void queueImage(Image image, ImageFormat imageFormat) {
        ImageQueue imageQueue = getImageQueue(imageFormat);
        if (imageQueue == null) {
            imageQueue = createImageQueue(imageFormat, true);
        }
        imageQueue.queueImage(image);
        synchronized (this.mQueueSizeLock) {
            changePooledImageCountLocked(imageFormat, 1);
        }
    }

    public void releaseImage(Image image) {
        synchronized (this.mQueueSizeLock) {
            if (image != null) {
                try {
                    ImageFormat imageFormat = this.mHoldImages.get(image);
                    if (imageFormat != null) {
                        this.mHoldImages.remove(image);
                        int iChangeAcquiredImageCountLocked = changeAcquiredImageCountLocked(imageFormat, -1);
                        this.mAllAcquiredImageCount--;
                        Log.d(this.TAG, "releaseImage: image: " + image + " qSize: " + iChangeAcquiredImageCountLocked + " | totalSize: " + this.mAllAcquiredImageCount, new Object[0]);
                        this.mQueueSizeLock.notifyAll();
                    } else {
                        Log.w(this.TAG, "releaseImage: not hold image " + image, new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void trimPoolBuffer() {
        Log.d(this.TAG, "trimPoolBuffer: E", new Object[0]);
        synchronized (this.mImageQueueLock) {
            try {
                Iterator<ImageQueue> it = this.mImageQueueMap.values().iterator();
                while (it.hasNext()) {
                    it.next().discardFreeBuffers();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.mQueueSizeLock) {
            this.mPooledImageCountMap.clear();
        }
        Log.d(this.TAG, "trimPoolBuffer: X", new Object[0]);
    }

    public void trimPoolBufferIfNeeded() {
        if (needTrimPoolBuffer()) {
            trimPoolBuffer();
        }
    }

    public void waitIfImageQueueFull(ImageFormat imageFormat, int i10, int i11) {
        int iMax = Math.max(0, this.sMaxAcquireImageCount - i10);
        synchronized (this.mQueueSizeLock) {
            while (getAcquiredImageCountLocked(imageFormat) >= iMax) {
                try {
                    if (i11 > 0) {
                        try {
                            this.mQueueSizeLock.wait(i11);
                        } catch (InterruptedException e) {
                            Log.e(this.TAG, e.getMessage(), e);
                            Thread.currentThread().interrupt();
                        }
                    } else {
                        this.mQueueSizeLock.wait();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ImagePool(String str) {
        this.sInited = false;
        this.sMaxAcquireImageCount = 30;
        this.sMaxDequeueImageCount = 4;
        this.sMaxSize = 60;
        HandlerThread handlerThread = new HandlerThread("ImageWriterHandlerThread");
        this.mImageWriterHandlerThread = handlerThread;
        HandlerThread handlerThread2 = new HandlerThread("ImageReaderHandlerThread");
        this.mImageReaderHandlerThread = handlerThread2;
        this.mImageQueueMap = new HashMap();
        this.mHoldImages = new HashMap();
        this.mAcquiredImageCountMap = new HashMap();
        this.mPooledImageCountMap = new HashMap();
        this.mQueueSizeLock = new Object();
        this.mImageQueueLock = new Object();
        this.mRowStrides = new HashMap();
        this.TAG = str;
        handlerThread2.start();
        this.mImageReaderHandler = new Handler(handlerThread2.getLooper());
        handlerThread.start();
        this.mImageWriterHandler = new Handler(handlerThread.getLooper());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void init(int i10, int i11, int i12) {
        if (this.sInited) {
            return;
        }
        if (i10 <= 0 || i11 <= 0) {
            String str = this.TAG;
            StringBuilder sbB = C0589l2.b(i10, i11, "invalid parameter: maxAcquireCount=", " maxDequeueCount=", " size=");
            sbB.append(i12);
            Log.e(str, sbB.toString(), new Object[0]);
            return;
        }
        if (i10 + i11 >= 64) {
            String str2 = this.TAG;
            Locale locale = Locale.ENGLISH;
            Log.e(str2, X.g(i10, i10, "maxAcquireCount(", ") + maxDequeueCount(", ") should not be larger than 64"), new Object[0]);
        } else {
            this.sInited = true;
            this.sMaxAcquireImageCount = i10;
            this.sMaxDequeueImageCount = i11;
            this.sMaxSize = i12;
            Log.d(this.TAG, B2.e(i10, i11, "init: maxAcquireCount=", " maxDequeueCount="), new Object[0]);
        }
    }

    public int getAcquiredImageCountLocked() {
        int iIntValue;
        synchronized (this.mQueueSizeLock) {
            try {
                iIntValue = 0;
                for (Integer num : this.mAcquiredImageCountMap.values()) {
                    if (num.intValue() > iIntValue) {
                        iIntValue = num.intValue();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iIntValue;
    }

    public Image getImage(@NonNull ImageFormat imageFormat, long j10) {
        ImageQueue imageQueue = getImageQueue(imageFormat);
        if (imageQueue == null) {
            String str = this.TAG;
            Locale locale = Locale.ENGLISH;
            int width = imageFormat.getWidth();
            int height = imageFormat.getHeight();
            int format = imageFormat.getFormat();
            StringBuilder sbB = C0589l2.b(width, height, "getImage: no image queue with size ", "x", " and format ");
            sbB.append(format);
            Log.e(str, sbB.toString(), new Object[0]);
            return null;
        }
        return imageQueue.getImage(j10);
    }

    public boolean isImageQueueFull(int i10) {
        boolean z4;
        synchronized (this.mQueueSizeLock) {
            z4 = getAcquiredImageCountLocked() >= Math.max(0, this.sMaxAcquireImageCount - i10);
        }
        return z4;
    }
}
