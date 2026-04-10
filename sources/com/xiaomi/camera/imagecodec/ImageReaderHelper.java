package com.xiaomi.camera.imagecodec;

import android.media.ImageReader;
import com.xiaomi.engine.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class ImageReaderHelper {
    private static String IMAGEREADER_NAME_WITHOUT_CACHE_PREFIX = "MiuiCamera-Snapshot";
    private static String IMAGEREADER_NAME_WITH_CACHE_PREFIX = "MiuiCamera-BQ";

    /* JADX INFO: renamed from: com.xiaomi.camera.imagecodec.ImageReaderHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType;

        static {
            int[] iArr = new int[ImageReaderType.values().length];
            $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType = iArr;
            try {
                iArr[ImageReaderType.ORIGINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType[ImageReaderType.EFFECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType[ImageReaderType.IMAGEPOOL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType[ImageReaderType.YUV.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType[ImageReaderType.RAW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType[ImageReaderType.VIDEOSNAP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType[ImageReaderType.JPEG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public enum ImageReaderType {
        ORIGINAL,
        EFFECT,
        IMAGEPOOL,
        YUV,
        RAW,
        DEPTH,
        VIDEOSNAP,
        JPEG
    }

    private static String getImageReaderName(ImageReaderType imageReaderType, boolean z4) {
        String str = z4 ? IMAGEREADER_NAME_WITHOUT_CACHE_PREFIX : IMAGEREADER_NAME_WITH_CACHE_PREFIX;
        switch (AnonymousClass1.$SwitchMap$com$xiaomi$camera$imagecodec$ImageReaderHelper$ImageReaderType[imageReaderType.ordinal()]) {
            case 1:
                return androidx.concurrent.futures.a.g(str, "-orignal");
            case 2:
                return androidx.concurrent.futures.a.g(str, "-effect");
            case 3:
                return androidx.concurrent.futures.a.g(str, "-imagepool");
            case 4:
                return androidx.concurrent.futures.a.g(str, "-yuv");
            case 5:
                return androidx.concurrent.futures.a.g(str, "-raw");
            case 6:
                return androidx.concurrent.futures.a.g(str, "-videosnap");
            case 7:
                return androidx.concurrent.futures.a.g(str, "-jpeg");
            default:
                return androidx.concurrent.futures.a.g(str, "-default");
        }
    }

    public static void setImageReaderNameDepends(ImageReader imageReader, ImageReaderType imageReaderType, boolean z4) {
        Method method;
        String imageReaderName = getImageReaderName(imageReaderType, z4);
        try {
            method = ImageReader.class.getMethod("setName", String.class);
        } catch (NoSuchMethodException e) {
            Log.w("ImageReaderHelper", "NoSuchMethodException: " + e.getMessage());
            method = null;
        }
        if (method == null) {
            return;
        }
        method.setAccessible(true);
        try {
            method.invoke(imageReader, imageReaderName);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }
}
