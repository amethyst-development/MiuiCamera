package com.android.camera.ambilight;

import A3.C0727t;
import V3.E0;
import android.os.Build;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public class AmbilightEngine {
    private static final String TAG = "AmbilightEngine";

    public @interface AmbilightEngineMode {
        public static final int SCENE_MODE_CROWD_MOVING = 4;
        public static final int SCENE_MODE_LIGHT_TRACK = 2;
        public static final int SCENE_MODE_MAGIC_STAR = 5;
        public static final int SCENE_MODE_SILKY_WATER = 1;
        public static final int SCENE_MODE_STAR_TRACK = 3;
        public static final int SCENE_MODE_TRAFFIC_LIGHT = 0;
    }

    public @interface AmbilightFlipMode {
        public static final int FLIP_HORIZONTAL = 1;
        public static final int FLIP_VERTICAL = 2;
    }

    static {
        try {
            String str = C3594c.f29863i ? "_mtk" : "_qcom";
            Log.d(TAG, "static initializer: platform=".concat(str), new Object[0]);
            System.loadLibrary("c++_shared");
            System.loadLibrary("c++");
            if (Build.VERSION.SDK_INT < 31) {
                System.loadLibrary("ion");
            } else {
                System.loadLibrary("dmabufheap");
            }
            System.loadLibrary("camera_ambilight_utils".concat(str));
            System.loadLibrary("camera_ambilight_ambt".concat(str));
            System.loadLibrary("camera_mialgo_ambilight");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "can't loadLibrary, " + e.getMessage(), new Object[0]);
            E0.impl().ifPresent(new C0727t(15));
        }
    }

    public static int getEngineModeByScene(int i10) {
        if (i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 == 2) {
            return 1;
        }
        if (i10 != 3) {
            i11 = 5;
            if (i10 != 4) {
                return i10 != 5 ? 4 : 3;
            }
        }
        return i11;
    }

    public final native void destroy();

    public final native int frameProc();

    public final native int getEngineStatus();

    public final native int getPreviewHeight();

    public final native int getPreviewWidth();

    public final native void init(int i10, int i11, int i12, int i13);

    public final native void initData(int i10);

    public final native int postProc();

    public final native void prepare(ByteBuffer byteBuffer, int i10);

    public final native int prepareData(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3);

    public final native void setFlipMode(@AmbilightFlipMode int i10);

    public final native void setZoomRoi(int i10, int i11, int i12, int i13);

    public final native void updatePreview(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, AmbilightRoi ambilightRoi);
}
