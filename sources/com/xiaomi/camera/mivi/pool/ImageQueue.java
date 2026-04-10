package com.xiaomi.camera.mivi.pool;

import A.C0589l2;
import android.annotation.SuppressLint;
import android.media.Image;
import android.media.ImageReader;
import android.media.ImageWriter;
import android.os.Handler;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.mivi.pool.ImagePool;
import com.xiaomi.camera.mivi.pool.ImageReaderHelper;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class ImageQueue {
    private String TAG;
    private final ImageReader.OnImageAvailableListener mImageAvailableListener;
    private final Object mImageLock = new Object();
    private final LongSparseArray<Image> mImageLongSparseArray = new LongSparseArray<>();
    private ImageReader mImageReader;
    private ImageWriter mImageWriter;
    private int mMaxAcquireImageCount;

    @SuppressLint({"WrongConstant"})
    public ImageQueue(@NonNull ImagePool.ImageFormat imageFormat, @NonNull Handler handler, @NonNull Handler handler2, int i10, int i11) {
        ImageReader.OnImageAvailableListener onImageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: com.xiaomi.camera.mivi.pool.ImageQueue.1
            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader) {
                synchronized (ImageQueue.this.mImageLock) {
                    try {
                        Image imageAcquireNextImage = imageReader.acquireNextImage();
                        if (imageAcquireNextImage != null) {
                            long timestamp = imageAcquireNextImage.getTimestamp();
                            Log.d(ImageQueue.this.TAG, "onImageAvailable: " + imageAcquireNextImage + " | " + timestamp, new Object[0]);
                            ImageQueue.this.mImageLongSparseArray.append(timestamp, imageAcquireNextImage);
                        } else {
                            Log.w(ImageQueue.this.TAG, "onImageAvailable: no image acquired", new Object[0]);
                        }
                        ImageQueue.this.mImageLock.notifyAll();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        this.mImageAvailableListener = onImageAvailableListener;
        Locale locale = Locale.ENGLISH;
        int width = imageFormat.getWidth();
        int height = imageFormat.getHeight();
        int format = imageFormat.getFormat();
        StringBuilder sbB = C0589l2.b(width, height, "BQ_", "x", "_");
        sbB.append(format);
        this.TAG = sbB.toString();
        this.mMaxAcquireImageCount = i10;
        ImageReader imageReaderNewInstance = ImageReader.newInstance(imageFormat.getWidth(), imageFormat.getHeight(), imageFormat.getFormat(), i10);
        this.mImageReader = imageReaderNewInstance;
        ImageReaderHelper.setImageReaderNameDepends(imageReaderNewInstance, ImageReaderHelper.ImageReaderType.IMAGEPOOL, true);
        this.mImageReader.setOnImageAvailableListener(onImageAvailableListener, handler);
        ImageWriter imageWriterMakeImageWriter = ImagePool.makeImageWriter(this.mImageReader.getSurface(), i11, true);
        this.mImageWriter = imageWriterMakeImageWriter;
        imageWriterMakeImageWriter.setOnImageReleasedListener(null, handler2);
    }

    public void close() {
        Log.d(this.TAG, "close: E", new Object[0]);
        try {
            synchronized (this.mImageLock) {
                for (int i10 = 0; i10 < this.mImageLongSparseArray.size(); i10++) {
                    try {
                        this.mImageLongSparseArray.valueAt(i10).close();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.mImageReader.close();
            this.mImageWriter.close();
        } catch (Exception e) {
            Log.e(this.TAG, "close ImageQueue error", e);
        }
        Log.d(this.TAG, "close: X", new Object[0]);
    }

    public Image dequeueImage() {
        Image imageDequeueInputImage;
        synchronized (this.mImageLock) {
            imageDequeueInputImage = this.mImageWriter.dequeueInputImage();
            imageDequeueInputImage.setTimestamp(System.currentTimeMillis());
            Log.d(this.TAG, "dequeueImage: " + imageDequeueInputImage + " | " + imageDequeueInputImage.getTimestamp(), new Object[0]);
        }
        return imageDequeueInputImage;
    }

    public void discardFreeBuffers() {
        Log.d(this.TAG, "discardFreeBuffers", new Object[0]);
        this.mImageReader.discardFreeBuffers();
    }

    public Image getImage(long j10) {
        Image image;
        synchronized (this.mImageLock) {
            try {
                image = this.mImageLongSparseArray.get(j10);
                if (image != null) {
                    this.mImageLongSparseArray.remove(j10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return image;
    }

    public int getMaxAcquireImageCount() {
        return this.mMaxAcquireImageCount;
    }

    public void queueImage(Image image) {
        synchronized (this.mImageLock) {
            long timestamp = image.getTimestamp();
            if (this.mImageLongSparseArray.get(timestamp) != null) {
                throw new RuntimeException("Image has existed: " + timestamp);
            }
            Log.d(this.TAG, "queueImage: start. image: " + image + " | " + timestamp, new Object[0]);
            this.mImageWriter.queueInputImage(image);
            try {
                this.mImageLock.wait(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
            } catch (InterruptedException e) {
                Log.d(this.TAG, "queueImage:fail: " + e.getMessage(), new Object[0]);
                Thread.currentThread().interrupt();
            }
            Log.d(this.TAG, "queueImage: end", new Object[0]);
        }
    }
}
