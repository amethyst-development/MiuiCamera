package com.xiaomi.media.imagecodec;

import A.C0542c0;
import A.C0589l2;
import android.media.Image;
import android.view.Surface;
import com.xiaomi.engine.Log;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class ImageCodec {
    private static final String TAG = "ImageCodec";
    private final Object mContextLock = new Object();
    private ImageSpec mInputSpec;
    private long mNativeContext;
    private ImageSpec mOutputSpec;

    public static final class ImageSpec {
        public final int format;
        public final int height;
        public final int width;

        public String toString() {
            Locale locale = Locale.US;
            int i10 = this.width;
            int i11 = this.height;
            return C0542c0.k(C0589l2.b(i10, i11, "ImageSpec(", ", ", ", "), ")", this.format);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private ImageSpec(int i10, int i11, int i12) {
            this.width = i10;
            this.height = i11;
            this.format = i12;
        }
    }

    static {
        System.loadLibrary("camera_imagecodec_jni.xiaomi");
        nativeClassInit();
    }

    private ImageCodec(ImageSpec imageSpec) {
        String str = TAG;
        Log.d(str, "ctor(): E " + hashCode());
        this.mInputSpec = imageSpec;
        Log.d(str, "ctor(): X " + hashCode());
    }

    public static ImageCodec create(int i10, int i11, int i12) {
        if (i10 < 1 || i11 < 1) {
            throw new IllegalArgumentException("The image dimensions must be positive");
        }
        if (i12 == 35 || i12 == 17) {
            return new ImageCodec(new ImageSpec(i10, i11, i12));
        }
        throw new IllegalArgumentException("The image format must be YUV_420_888 or NV21");
    }

    private Object getImageOwner(Image image) {
        try {
            Method declaredMethod = Image.class.getDeclaredMethod("getOwner", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(image, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.w(TAG, "Failed to get the owner of the given image", e);
            return Boolean.FALSE;
        }
    }

    public static int getVersionCode() {
        return nativeGetVersionCode();
    }

    private boolean isImageValid(Image image) {
        try {
            Field declaredField = Image.class.getDeclaredField("mIsImageValid");
            declaredField.setAccessible(true);
            return declaredField.getBoolean(image);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            Log.w(TAG, "Failed to check if the given image is valid ot not", e);
            return false;
        }
    }

    private static native void nativeClassInit();

    private native long nativeCreate(Object obj, int i10, int i11, int i12, Surface surface);

    private native void nativeDestroy(long j10);

    private native void nativeDrainInputImage(long j10, Image image);

    private native void nativeGetOutputSpec(long j10, ImageSpec imageSpec);

    private static native int nativeGetVersionCode();

    private native void nativeSetCodecQuality(long j10, int i10);

    private native void nativeSetFlipFlag(long j10, int i10);

    private static void postEventFromNative(Object obj) {
        String str = TAG;
        Log.d(str, "postEventFromNative(): E");
        if (((ImageCodec) ((WeakReference) obj).get()) == null) {
            return;
        }
        Log.d(str, "postEventFromNative(): X");
    }

    public void drainInputImage(Image image) {
        if (image == null) {
            throw new IllegalArgumentException("The input image must not be null");
        }
        if (image.getWidth() != this.mInputSpec.width || image.getHeight() != this.mInputSpec.height) {
            throw new IllegalArgumentException("Invalid input image dimensions: " + image.getWidth() + "x" + image.getHeight());
        }
        if (image.getFormat() != this.mInputSpec.format) {
            throw new IllegalArgumentException("Invalid input image format: " + image.getFormat());
        }
        if (!image.getClass().getName().equals("android.media.ImageReader$SurfaceImage")) {
            throw new IllegalArgumentException("Only images from ImageReader can be fed to ImageCodec, other image source is not supported yet!");
        }
        if (!isImageValid(image)) {
            throw new IllegalStateException("Image is already closed");
        }
        synchronized (this.mContextLock) {
            try {
                try {
                    long j10 = this.mNativeContext;
                    if (j10 != 0) {
                        nativeDrainInputImage(j10, image);
                    }
                } finally {
                    image.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ImageSpec getInputSpec() {
        return this.mInputSpec;
    }

    public ImageSpec getOutputSpec() {
        synchronized (this.mContextLock) {
            try {
                if (this.mOutputSpec == null) {
                    if (this.mNativeContext == 0) {
                        throw new IllegalArgumentException("ImageCodec is not initialized");
                    }
                    int i10 = 0;
                    ImageSpec imageSpec = new ImageSpec(i10, i10, i10);
                    this.mOutputSpec = imageSpec;
                    nativeGetOutputSpec(this.mNativeContext, imageSpec);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.mOutputSpec;
    }

    public void release() {
        String str = TAG;
        Log.d(str, "release(): E " + hashCode());
        synchronized (this.mContextLock) {
            nativeDestroy(this.mNativeContext);
            this.mNativeContext = 0L;
        }
        Log.d(str, "release(): X " + hashCode());
    }

    public void setFlip(boolean z4) {
        synchronized (this.mContextLock) {
            try {
                long j10 = this.mNativeContext;
                if (j10 == 0) {
                    throw new IllegalArgumentException("ImageCodec is not initialized");
                }
                nativeSetFlipFlag(j10, z4 ? 1 : 0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setOutputSurface(Surface surface) {
        if (surface == null) {
            throw new IllegalArgumentException("The given output surface must not be null");
        }
        WeakReference weakReference = new WeakReference(this);
        ImageSpec imageSpec = this.mInputSpec;
        this.mNativeContext = nativeCreate(weakReference, imageSpec.width, imageSpec.height, imageSpec.format, surface);
    }

    public void setQuality(int i10) {
        if (i10 < 0 || i10 > 100) {
            throw new IllegalArgumentException("quality must be 0..100");
        }
        synchronized (this.mContextLock) {
            try {
                long j10 = this.mNativeContext;
                if (j10 == 0) {
                    throw new IllegalArgumentException("ImageCodec is not initialized");
                }
                nativeSetCodecQuality(j10, i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
