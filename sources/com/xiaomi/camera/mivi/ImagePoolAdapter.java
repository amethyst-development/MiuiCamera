package com.xiaomi.camera.mivi;

import android.media.Image;
import android.util.Size;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.mivi.pool.ImagePool;
import r9.e;

/* JADX INFO: loaded from: classes5.dex */
public class ImagePoolAdapter {
    private static final int DEFAULT_IMAGE_INDEX = 0;

    public static int getAllAcquiredImageCount() {
        return MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg() ? ImagePool.getInstance().getAllAcquiredImageCount() : com.xiaomi.camera.imagecodec.ImagePool.getInstance().getAllAcquiredImageCount();
    }

    public static void init(int i10, int i11, int i12, int i13, int i14) {
        if (MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
            ImagePool.getInstance().init(i10, i11, i14);
            ImagePool.getHalPoolInstance().init(i12, i13, i14);
        } else {
            com.xiaomi.camera.imagecodec.ImagePool.getInstance().init(i10, i11, i14);
            com.xiaomi.camera.imagecodec.ImagePool.getHalPoolInstance().init(i12, i13, i14);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean isHalPoolImageQueueFull(Size size, int i10, int i11) {
        return MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg() ? ImagePool.getHalPoolInstance().isImageQueueFull(new ImagePool.ImageFormat(size.getWidth(), size.getHeight(), i10, 0), i11) : com.xiaomi.camera.imagecodec.ImagePool.getHalPoolInstance().isImageQueueFull(new ImagePool.ImageFormat(size.getWidth(), size.getHeight(), i10), i11);
    }

    public static Image queueImageToHalPool(Image image, int i10, boolean z4) {
        return MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg() ? e.l(com.xiaomi.camera.mivi.pool.ImagePool.getHalPoolInstance(), image, 0, i10, z4) : e.k(com.xiaomi.camera.imagecodec.ImagePool.getHalPoolInstance(), image, i10, z4);
    }

    public static Image queueImageToPool(Image image, int i10, int i11, boolean z4) {
        return MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg() ? e.l(com.xiaomi.camera.mivi.pool.ImagePool.getInstance(), image, i10, i11, z4) : e.k(com.xiaomi.camera.imagecodec.ImagePool.getInstance(), image, i11, z4);
    }

    public static void releaseHalPoolImage(Image image) {
        if (MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
            com.xiaomi.camera.mivi.pool.ImagePool.getHalPoolInstance().releaseImage(image);
        } else {
            com.xiaomi.camera.imagecodec.ImagePool.getHalPoolInstance().releaseImage(image);
        }
    }

    public static void releaseImage(Image image) {
        if (MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
            com.xiaomi.camera.mivi.pool.ImagePool.getInstance().releaseImage(image);
        } else {
            com.xiaomi.camera.imagecodec.ImagePool.getInstance().releaseImage(image);
        }
    }

    public static void trimPoolBuffer() {
        if (MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
            com.xiaomi.camera.mivi.pool.ImagePool.getInstance().trimPoolBuffer();
            com.xiaomi.camera.mivi.pool.ImagePool.getHalPoolInstance().trimPoolBuffer();
        } else {
            com.xiaomi.camera.imagecodec.ImagePool.getInstance().trimPoolBuffer();
            com.xiaomi.camera.imagecodec.ImagePool.getHalPoolInstance().trimPoolBuffer();
        }
    }

    public static boolean isHalPoolImageQueueFull(int i10) {
        if (MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg()) {
            return com.xiaomi.camera.mivi.pool.ImagePool.getHalPoolInstance().isImageQueueFull(i10);
        }
        return com.xiaomi.camera.imagecodec.ImagePool.getHalPoolInstance().isImageQueueFull(i10);
    }
}
