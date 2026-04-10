package com.xiaomi.camera.mivi.pool;

import A.S;
import android.media.ImageReader;
import androidx.concurrent.futures.a;
import com.android.camera.log.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class ImageReaderHelper {
    private static String IMAGEREADER_NAME_WITHOUT_CACHE_PREFIX = "MiuiCamera-Snapshot";
    private static String IMAGEREADER_NAME_WITH_CACHE_PREFIX = "MiuiCamera-BQ";
    private static final String TAG = "ImageReaderHelper";

    /* JADX INFO: renamed from: com.xiaomi.camera.mivi.pool.ImageReaderHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType;

        static {
            int[] iArr = new int[ImageReaderType.values().length];
            $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType = iArr;
            try {
                iArr[ImageReaderType.ORIGINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType[ImageReaderType.EFFECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType[ImageReaderType.IMAGEPOOL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType[ImageReaderType.YUV.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType[ImageReaderType.RAW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType[ImageReaderType.VIDEOSNAP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType[ImageReaderType.JPEG.ordinal()] = 7;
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
        switch (AnonymousClass1.$SwitchMap$com$xiaomi$camera$mivi$pool$ImageReaderHelper$ImageReaderType[imageReaderType.ordinal()]) {
            case 1:
                return a.g(str, "-orignal");
            case 2:
                return a.g(str, "-effect");
            case 3:
                return a.g(str, "-imagepool");
            case 4:
                return a.g(str, "-yuv");
            case 5:
                return a.g(str, "-raw");
            case 6:
                return a.g(str, "-videosnap");
            case 7:
                return a.g(str, "-jpeg");
            default:
                return a.g(str, "-default");
        }
    }

    public static void setImageReaderNameDepends(ImageReader imageReader, ImageReaderType imageReaderType, boolean z4) {
        Method method;
        String imageReaderName = getImageReaderName(imageReaderType, z4);
        try {
            method = ImageReader.class.getMethod("setName", String.class);
        } catch (NoSuchMethodException e) {
            Log.w(TAG, "NoSuchMethodException: " + e.getMessage(), new Object[0]);
            method = null;
        }
        if (method == null) {
            return;
        }
        method.setAccessible(true);
        try {
            method.invoke(imageReader, imageReaderName);
        } catch (Exception e2) {
            Log.d(TAG, S.h(e2, new StringBuilder("setImageReaderNameDepends:fail: ")), new Object[0]);
        }
    }
}
