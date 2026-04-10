package com.android.camera.panorama;

import A.C0644w3;
import A.N;
import V3.E0;
import a2.i;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.panorama.MorphoSensorFusion;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class MorphoPanoramaGP3 {
    public static final int END_MODE_CANCEL = 2;
    public static final int END_MODE_MAKE_360 = 0;
    public static final int END_MODE_NOT_MAKE_360 = 1;
    public static final int END_STATUS_CANCEL = 2;
    public static final int END_STATUS_MAKE_360 = 0;
    public static final int END_STATUS_NOT_MAKE_360 = 1;
    public static final int FAST_SPEED_THRESHOLD = 4500;
    public static final int MODE_PANORAMA = 0;
    public static final int MODE_SCANNER = 1;
    private static final int RECT_BOTTOM_OFFSET = 3;
    private static final int RECT_INFO_SIZE = 4;
    private static final int RECT_LEFT_OFFSET = 0;
    private static final int RECT_RIGHT_OFFSET = 2;
    private static final int RECT_TOP_OFFSET = 1;
    public static final String TAG = "MorphoPanoramaGP3";
    private long mAttachCount;
    private long mNative = 0;
    private long mNativeOutputInfo = 0;

    public static class GalleryInfoData {
        public int crop_height;
        public int crop_left;
        public int crop_top;
        public int crop_width;
        public int whole_height;
        public int whole_width;

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("GalleryInfoData{whole_width=");
            sb2.append(this.whole_width);
            sb2.append(", whole_height=");
            sb2.append(this.whole_height);
            sb2.append(", crop_left=");
            sb2.append(this.crop_left);
            sb2.append(", crop_top=");
            sb2.append(this.crop_top);
            sb2.append(", crop_width=");
            sb2.append(this.crop_width);
            sb2.append(", crop_height=");
            return N.h(sb2, this.crop_height, '}');
        }
    }

    public static class InitParam {
        public double aovx;
        public double aovy;
        public int direction;
        public double goal_angle;
        public String input_format;
        public int input_height;
        public int input_width;
        public String output_format;
        public int output_rotation;

        @NonNull
        public String toString() {
            return "InitParam{, direction=" + this.direction + ", input_width=" + this.input_width + ", input_height=" + this.input_height + ", aovx=" + this.aovx + ", aovy=" + this.aovy + ", output_rotation=" + this.output_rotation + ", goal_angle=" + this.goal_angle + '}';
        }
    }

    static {
        try {
            System.loadLibrary("morpho_panorama_gp3");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "can't loadLibrary, " + e.getMessage(), new Object[0]);
            E0.impl().ifPresent(new i(16));
        }
    }

    public static int checkPanoDirectionStatus(int i10) {
        if (i10 == 5 || i10 == 6 || i10 == 3 || i10 == 4) {
            return 1;
        }
        return (i10 == -1 || i10 == 0 || i10 == 2 || i10 == 1) ? 0 : -1;
    }

    private native long createNativeObject();

    private native long createNativeOutputInfoObject();

    private native void deleteNativeObject(long j10);

    private native void deleteNativeOutputInfoObject(long j10);

    public static String getVersion() {
        return nativeGetVersion();
    }

    private native int nativeAttachYuv(long j10, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12, int i13, int i14, int i15, String str, double[] dArr, int[] iArr);

    private native int nativeCreateOutputImage(long j10, int i10, int i11, int i12, int i13);

    private native int nativeEnd(long j10, int i10, double d);

    private native int nativeFinish(long j10);

    private native int nativeGetClippingRect(long j10, int[] iArr);

    private native int nativeGetDirection(long j10, int[] iArr);

    private native int nativeGetOutputSize(long j10, int[] iArr);

    private native int nativeGetReverseParam(long j10, double[] dArr);

    private static native String nativeGetVersion();

    private native int nativeInitialize(long j10, InitParam initParam, long j11, double d);

    private native int nativeSavePanorama360(long j10, int i10, int i11, String str, int i12, int i13, String str2, String str3, boolean z4, GalleryInfoData galleryInfoData, boolean z7);

    private native int nativeSetAovGain(long j10, double d);

    private native int nativeSetDistortionCorrectionParam(long j10, double d, double d10, double d11, double d12);

    private native int nativeSetDrawThreshold(long j10, double d);

    private native int nativeSetGyroscopeData(long j10, MorphoSensorFusion.SensorData[] sensorDataArr);

    private native int nativeSetImageFormat(long j10, String str);

    private native int nativeSetMotionDetectionMode(long j10, int i10);

    private native int nativeSetNoiseReductionParam(long j10, int i10);

    private native int nativeSetPreviewImage(long j10, int i10, int i11);

    private native int nativeSetProjectionMode(long j10, int i10);

    private native int nativeSetReverseParam(long j10, double d, double d10);

    private native int nativeSetRotationRatio(long j10, double d);

    private native int nativeSetSensorUseMode(long j10, int i10);

    private native int nativeSetShrinkRatio(long j10, double d);

    private native int nativeSetUnsharpStrength(long j10, int i10);

    private native int nativeSetUseDeform(long j10, int i10);

    private native int nativeSetUsePackBuffer(long j10, int i10);

    private native int nativeSetZrotationCoeff(long j10, double d);

    private native int nativeStart(long j10, int i10, int i11);

    private native int nativeUpdatePreviewImage(long j10, Bitmap bitmap);

    public int attach(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12, int i13, int i14, int i15, double[] dArr, int[] iArr) {
        if (this.mNative == 0) {
            return -2147483646;
        }
        long jNanoTime = System.nanoTime();
        int iNativeAttachYuv = nativeAttachYuv(this.mNative, byteBuffer, byteBuffer2, byteBuffer3, i10, i11, i12, i13, i14, i15, null, dArr, iArr);
        Log.v(TAG, String.format(Locale.US, "Performance.JNI %1$,3d nsec", Long.valueOf(System.nanoTime() - jNanoTime)));
        this.mAttachCount++;
        return iNativeAttachYuv;
    }

    public int createNativeOutputInfo() {
        long jCreateNativeOutputInfoObject = createNativeOutputInfoObject();
        this.mNativeOutputInfo = jCreateNativeOutputInfoObject;
        return jCreateNativeOutputInfoObject != 0 ? 0 : -2147483646;
    }

    public int createOutputImage(Rect rect) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeCreateOutputImage(j10, rect.left, rect.top, rect.right, rect.bottom);
        }
        return -2147483646;
    }

    public void deleteNativeOutputInfo() {
        deleteNativeOutputInfoObject(this.mNativeOutputInfo);
        this.mNativeOutputInfo = 0L;
    }

    public int end(int i10, double d) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeEnd(j10, i10, d);
        }
        return 0;
    }

    public int finish(boolean z4) {
        long j10 = this.mNative;
        if (j10 == 0) {
            return -2147483646;
        }
        int iNativeFinish = nativeFinish(j10);
        if (!z4) {
            return iNativeFinish;
        }
        deleteNativeObject(this.mNative);
        this.mNative = 0L;
        return iNativeFinish;
    }

    public long getAttachCount() {
        return this.mAttachCount;
    }

    public int getClippingRect(Rect rect) {
        int iNativeGetClippingRect;
        int[] iArr = new int[4];
        long j10 = this.mNative;
        if (j10 != 0) {
            iNativeGetClippingRect = nativeGetClippingRect(j10, iArr);
            if (iNativeGetClippingRect == 0) {
                rect.set(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
        } else {
            iNativeGetClippingRect = -2147483646;
        }
        if (iNativeGetClippingRect != 0) {
            rect.set(0, 0, 0, 0);
        }
        return iNativeGetClippingRect;
    }

    @JacocoForceIgnore
    public int getDirection() {
        int iNativeGetDirection;
        int[] iArr = {-1};
        long j10 = this.mNative;
        if (j10 != 0 && (iNativeGetDirection = nativeGetDirection(j10, iArr)) != 0) {
            Log.e(TAG, C0644w3.i("MorphoPanoramaGP3.getDirection error. ret=", iNativeGetDirection), new Object[0]);
        }
        return iArr[0];
    }

    public int getOutputImageSize(int[] iArr) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeGetOutputSize(j10, iArr);
        }
        return -2147483646;
    }

    @JacocoForceIgnore
    public int getReverseParam(double[] dArr) {
        if (dArr.length < 2) {
            Log.e(TAG, "getReverseParam: params length must greater than 1", new Object[0]);
            return -2147483647;
        }
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeGetReverseParam(j10, dArr);
        }
        return -2147483646;
    }

    public int initialize(InitParam initParam, double d) {
        if (this.mNativeOutputInfo == 0) {
            return -2147483646;
        }
        long jCreateNativeObject = createNativeObject();
        this.mNative = jCreateNativeObject;
        if (jCreateNativeObject != 0) {
            return nativeInitialize(jCreateNativeObject, initParam, this.mNativeOutputInfo, d);
        }
        return -2147483644;
    }

    public int savePanorama360(int i10, int i11, int i12, int i13, String str, String str2, boolean z4, GalleryInfoData galleryInfoData, boolean z7) {
        long j10 = this.mNative;
        if (j10 == 0) {
            return -2147483646;
        }
        if (i12 >= 0) {
            return nativeSavePanorama360(j10, i10, i11, null, i12, i13, str, str2, z4, galleryInfoData, z7);
        }
        return -2147483632;
    }

    public int setAovGain(double d) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetAovGain(j10, d);
        }
        return -2147483646;
    }

    public int setDistortionCorrectionParam(double d, double d10, double d11, double d12) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetDistortionCorrectionParam(j10, d, d10, d11, d12);
        }
        return -2147483646;
    }

    public int setDrawThreshold(double d) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetDrawThreshold(j10, d);
        }
        return -2147483646;
    }

    public int setGyroscopeData(MorphoSensorFusion.SensorData[] sensorDataArr) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetGyroscopeData(j10, sensorDataArr);
        }
        return -2147483646;
    }

    public int setInputImageFormat(String str) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetImageFormat(j10, str);
        }
        return -2147483646;
    }

    public int setMotionDetectionMode(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetMotionDetectionMode(j10, i10);
        }
        return -2147483646;
    }

    public int setNoiseReductionParam(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetNoiseReductionParam(j10, i10);
        }
        return -2147483646;
    }

    public int setPreviewImage(int i10, int i11) {
        long j10 = this.mNative;
        if (j10 == 0) {
            return -2147483646;
        }
        return nativeSetPreviewImage(j10, i10, i11);
    }

    public int setProjectionMode(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetProjectionMode(j10, i10);
        }
        return -2147483646;
    }

    public int setReverseParam(double d, double d10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetReverseParam(j10, d, d10);
        }
        return -2147483646;
    }

    public int setRotationRatio(double d) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetRotationRatio(j10, d);
        }
        return -2147483646;
    }

    public int setSensorUseMode(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetSensorUseMode(j10, i10);
        }
        return -2147483646;
    }

    public int setShrinkRatio(double d) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetShrinkRatio(j10, d);
        }
        return -2147483646;
    }

    public int setUnsharpStrength(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetUnsharpStrength(j10, i10);
        }
        return -2147483646;
    }

    public int setUseDeform(boolean z4) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetUseDeform(j10, z4 ? 1 : 0);
        }
        return -2147483646;
    }

    public int setUsePackBuffer(boolean z4) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetUsePackBuffer(j10, z4 ? 1 : 0);
        }
        return -2147483646;
    }

    public int setZrotationCoeff(double d) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return nativeSetZrotationCoeff(j10, d);
        }
        return -2147483646;
    }

    public int start(int i10, int i11) {
        long j10 = this.mNative;
        if (j10 == 0) {
            return -2147483646;
        }
        int iNativeStart = nativeStart(j10, i10, i11);
        this.mAttachCount = 0L;
        return iNativeStart;
    }

    public int updatePreviewImage(Bitmap bitmap) {
        long j10 = this.mNative;
        if (j10 == 0) {
            return -2147483646;
        }
        return nativeUpdatePreviewImage(j10, bitmap);
    }
}
