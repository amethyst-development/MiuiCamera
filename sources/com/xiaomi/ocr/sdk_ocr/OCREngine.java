package com.xiaomi.ocr.sdk_ocr;

import A.C0594m2;
import A.N;
import android.graphics.Bitmap;
import android.media.Image;
import com.android.camera.log.Log;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class OCREngine {
    private static final OCREngine INSTANCE = new OCREngine();
    private static final String TAG = "OCREngine";
    private static boolean sIsLoadSuccess;
    private final Object mNativeLock = new Object();
    private final AtomicBoolean mRegionEnable = new AtomicBoolean(false);
    private final AtomicBoolean mRegionBusy = new AtomicBoolean(false);
    private final AtomicLong mRegionNextTimestamp = new AtomicLong(-1);
    private long mNativeObj = 0;
    private String mVersion = "";
    private String mCacheDir = "";
    private String mLibDir = "";

    static {
        sIsLoadSuccess = false;
        try {
            System.loadLibrary("miocr_wrapper");
            sIsLoadSuccess = true;
        } catch (Throwable th2) {
            Log.e(TAG, th2.toString(), new Object[0]);
        }
    }

    private OCREngine() {
    }

    public static OCREngine getInstance() {
        return INSTANCE;
    }

    private native String nativeGetVersion();

    private native long nativeInit(String str, String str2);

    private native OCRData.OCRResult nativeOCRBitmap(long j10, Bitmap bitmap);

    private native OCRData.Location[] nativeOCRLineDetectBitmap(long j10, Bitmap bitmap);

    private native int nativeOCRPageOrient(long j10, Bitmap bitmap);

    private native OCRData.OCRResult nativeOCRRecognizeBitmap(long j10, Bitmap bitmap, OCRData.Location[] locationArr, boolean z4);

    private native OCRData.RegionDetectResult nativeOCRRegionDetect(long j10, OCRData.FocusPoint focusPoint);

    private native void nativeOCRRegionDetectInit(long j10);

    private native void nativeOCRRegionDetectSetInput(Image image, int i10);

    private native OCRData.RegionData nativeOCRRegionImage(long j10);

    private native void nativeRelease(long j10);

    public OCRData.OCRResult doOCR(Bitmap bitmap) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        synchronized (this.mNativeLock) {
            try {
                if (this.mNativeObj == 0) {
                    this.mNativeObj = nativeInit(this.mCacheDir, this.mLibDir);
                }
                long j10 = this.mNativeObj;
                if (j10 == 0) {
                    Log.e(TAG, "doOCR: OCR init failed!", new Object[0]);
                    return null;
                }
                return nativeOCRBitmap(j10, bitmap);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public OCRData.Location[] doOCRDetect(Bitmap bitmap) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        synchronized (this.mNativeLock) {
            try {
                if (this.mNativeObj == 0) {
                    this.mNativeObj = nativeInit(this.mCacheDir, this.mLibDir);
                }
                long j10 = this.mNativeObj;
                if (j10 == 0) {
                    Log.e(TAG, "doOCRDetect: OCR init failed!", new Object[0]);
                    return null;
                }
                return nativeOCRLineDetectBitmap(j10, bitmap);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int doOCRPageOrient(Bitmap bitmap) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        synchronized (this.mNativeLock) {
            try {
                if (this.mNativeObj == 0) {
                    this.mNativeObj = nativeInit(this.mCacheDir, this.mLibDir);
                }
                long j10 = this.mNativeObj;
                if (j10 != 0) {
                    return nativeOCRPageOrient(j10, bitmap);
                }
                Log.e(TAG, "doOCRPageOrient: OCR init failed!", new Object[0]);
                return OCRData.RotateFlags.ROTATE_0.ordinal();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public OCRData.OCRResult doOCRRecognize(Bitmap bitmap, OCRData.Location[] locationArr) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        synchronized (this.mNativeLock) {
            try {
                if (this.mNativeObj == 0) {
                    this.mNativeObj = nativeInit(this.mCacheDir, this.mLibDir);
                }
                long j10 = this.mNativeObj;
                if (j10 == 0) {
                    Log.e(TAG, "doOCRRecognize: OCR init failed!", new Object[0]);
                    return null;
                }
                return nativeOCRRecognizeBitmap(j10, bitmap, locationArr, true);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public OCRData.Location doOCRRegionDetect(OCRData.FocusPoint focusPoint) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        if (!this.mRegionEnable.get()) {
            return null;
        }
        this.mRegionBusy.set(true);
        synchronized (this.mNativeLock) {
            try {
                if (this.mNativeObj == 0) {
                    this.mNativeObj = nativeInit(this.mCacheDir, this.mLibDir);
                }
                long j10 = this.mNativeObj;
                if (j10 == 0) {
                    Log.e(TAG, "doOCRRegionDetect: OCR init failed!", new Object[0]);
                    return null;
                }
                OCRData.RegionDetectResult regionDetectResultNativeOCRRegionDetect = nativeOCRRegionDetect(j10, focusPoint);
                this.mRegionNextTimestamp.set(regionDetectResultNativeOCRRegionDetect.nextTimestamp);
                this.mRegionBusy.set(false);
                return regionDetectResultNativeOCRRegionDetect.regionLoc;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public OCRData.OCRResult doOCRRegionRecognize(Bitmap bitmap, OCRData.Location[] locationArr) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        synchronized (this.mNativeLock) {
            try {
                if (this.mNativeObj == 0) {
                    this.mNativeObj = nativeInit(this.mCacheDir, this.mLibDir);
                }
                long j10 = this.mNativeObj;
                if (j10 == 0) {
                    Log.e(TAG, "doOCRRegionRecognize: OCR init failed!", new Object[0]);
                    return null;
                }
                return nativeOCRRecognizeBitmap(j10, bitmap, locationArr, false);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public OCRData.RegionData getOCRRegionImage() throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        synchronized (this.mNativeLock) {
            try {
                long j10 = this.mNativeObj;
                if (j10 == 0) {
                    Log.e(TAG, "getOCRRegionImage: OCR init failed!", new Object[0]);
                    return null;
                }
                return nativeOCRRegionImage(j10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean init(String str, String str2) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.mNativeLock) {
            try {
                boolean z4 = true;
                if (this.mNativeObj != 0) {
                    return true;
                }
                this.mCacheDir = str;
                this.mLibDir = str2;
                long jNativeInit = nativeInit(str, str2);
                this.mNativeObj = jNativeInit;
                if (jNativeInit == 0) {
                    z4 = false;
                }
                if (z4) {
                    this.mVersion = version();
                }
                Log.d(TAG, C0594m2.d(jCurrentTimeMillis, N.i("init: cachePath:", str, ", init time:")), new Object[0]);
                return z4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isOCRRegionDetectNeedFrame(long j10) {
        return this.mRegionEnable.get() && !this.mRegionBusy.get() && j10 >= this.mRegionNextTimestamp.get();
    }

    public boolean isOCRRegionDetectStart() {
        return this.mRegionEnable.get();
    }

    public void release() throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.mNativeLock) {
            try {
                long j10 = this.mNativeObj;
                if (j10 != 0) {
                    nativeRelease(j10);
                    this.mNativeObj = 0L;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d(TAG, C0594m2.d(jCurrentTimeMillis, new StringBuilder("release: cost time ")), new Object[0]);
    }

    public void setOCRRegionDetectImage(Image image, OCRData.RotateFlags rotateFlags) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        nativeOCRRegionDetectSetInput(image, rotateFlags.ordinal());
    }

    public void startOCRRegionDetect(boolean z4) throws IllegalStateException {
        if (!sIsLoadSuccess) {
            throw new IllegalStateException("ocr so load failed");
        }
        if (z4) {
            synchronized (this.mNativeLock) {
                try {
                    if (this.mNativeObj == 0) {
                        this.mNativeObj = nativeInit(this.mCacheDir, this.mLibDir);
                    }
                    long j10 = this.mNativeObj;
                    if (j10 == 0) {
                        Log.e(TAG, "startOCRRegionDetect: OCR init failed!", new Object[0]);
                        return;
                    }
                    nativeOCRRegionDetectInit(j10);
                } finally {
                }
            }
        }
        this.mRegionEnable.set(true);
        this.mRegionNextTimestamp.set(-1L);
    }

    public void stopOCRRegionDetect() {
        this.mRegionEnable.set(false);
        this.mRegionNextTimestamp.set(-1L);
    }

    public String version() throws IllegalStateException {
        if (sIsLoadSuccess) {
            return nativeGetVersion();
        }
        throw new IllegalStateException("ocr so load failed");
    }
}
