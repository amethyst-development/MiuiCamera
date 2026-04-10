package com.android.camera.panorama;

import V1.x;
import V3.E0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class MorphoSensorFusion {
    public static final int MAXIMUM_DATA_SIZE = 512;
    public static final int MODE_USE_ACCELEROMETER_AND_MAGNETIC_FIELD = 3;
    public static final int MODE_USE_ALL_SENSORS = 0;
    public static final int MODE_USE_GYROSCOPE = 1;
    public static final int MODE_USE_GYROSCOPE_AND_ROTATION_VECTOR = 4;
    public static final int MODE_USE_GYROSCOPE_WITH_ACCELEROMETER = 2;
    public static final int OFFSET_MODE_DYNAMIC = 1;
    public static final int OFFSET_MODE_STATIC = 0;
    public static final int ROTATE_0 = 0;
    public static final int ROTATE_180 = 2;
    public static final int ROTATE_270 = 3;
    public static final int ROTATE_90 = 1;
    public static final int SENSOR_TYPE_ACCELEROMETER = 1;
    public static final int SENSOR_TYPE_GYROSCOPE = 0;
    public static final int SENSOR_TYPE_MAGNETIC_FIELD = 2;
    public static final int SENSOR_TYPE_ROTATION_VECTOR = 3;
    public static final int STATE_CALC_OFFSET = 0;
    public static final int STATE_PROCESS = 1;
    public static final String TAG = "MorphoSensorFusion";
    private long mNative = createNativeObject();

    static {
        try {
            System.loadLibrary("morpho_sensor_fusion");
        } catch (UnsatisfiedLinkError e) {
            Log.w(TAG, "can't loadLibrary morpho_sensor_fusion", e);
            E0.impl().ifPresent(new x(24));
        }
    }

    private native int calc(long j10);

    private native long createNativeObject();

    private native void deleteNativeObject(long j10);

    private native int finish(long j10);

    @JacocoForceIgnore
    public static String getVersion() {
        return nativeGetVersion();
    }

    private native int initialize(long j10);

    private static native String nativeGetVersion();

    private native int outputRotationAngle(long j10, double[] dArr);

    private native int outputRotationMatrix3x3(long j10, int i10, double[] dArr);

    private native int setAppState(long j10, int i10);

    private native int setMode(long j10, int i10);

    private native int setOffset(long j10, SensorData sensorData, int i10);

    private native int setOffsetMode(long j10, int i10);

    private native int setRotation(long j10, int i10);

    private native int setSensorData(long j10, Object[] objArr, int i10);

    private native int setSensorReliability(long j10, int i10, int i11);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int calc() {
        long j10 = this.mNative;
        if (j10 != 0) {
            return calc(j10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public int finish() {
        long j10 = this.mNative;
        if (j10 == 0) {
            return -2147483646;
        }
        int iFinish = finish(j10);
        deleteNativeObject(this.mNative);
        this.mNative = 0L;
        return iFinish;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int initialize() {
        long j10 = this.mNative;
        if (j10 != 0) {
            return initialize(j10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public int outputRotationAngle(double[] dArr) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return outputRotationAngle(j10, dArr);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int outputRotationMatrix3x3(int i10, double[] dArr) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return outputRotationMatrix3x3(j10, i10, dArr);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int setAppState(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return setAppState(j10, i10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int setMode(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return setMode(j10, i10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public int setOffset(SensorData sensorData, int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return setOffset(j10, sensorData, i10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int setOffsetMode(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return setOffsetMode(j10, i10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int setRotation(int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return setRotation(j10, i10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int setSensorData(Object[] objArr, int i10) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return setSensorData(j10, objArr, i10);
        }
        return -2147483646;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public int setSensorReliability(int i10, int i11) {
        long j10 = this.mNative;
        if (j10 != 0) {
            return setSensorReliability(j10, i10, i11);
        }
        return -2147483646;
    }

    public static class SensorData {
        public final long mTimeStamp;
        public final double[] mValues;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public SensorData(long j10, float[] fArr) {
            this.mTimeStamp = j10;
            this.mValues = new double[fArr.length];
            for (int i10 = 0; i10 < fArr.length; i10++) {
                this.mValues[i10] = fArr[i10];
            }
        }

        public SensorData(long j10, double[] dArr) {
            this.mTimeStamp = j10;
            this.mValues = (double[]) dArr.clone();
        }
    }
}
