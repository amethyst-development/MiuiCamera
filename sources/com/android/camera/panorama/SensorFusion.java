package com.android.camera.panorama;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.panorama.MorphoSensorFusion;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class SensorFusion implements SensorEventListener {
    public static final int GYRO_CALIBRATED = 0;
    public static final int GYRO_UNCALIBRATED = 1;
    private static final String LOG_TAG = "SensorFusion";
    private static final int MAX_DATA_NUM = 512;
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
    public static final int SENSOR_TYPE_NUM = 4;
    public static final int SENSOR_TYPE_ROTATION_VECTOR = 3;
    public static final int STATE_CALC_OFFSET = 0;
    public static final int STATE_PROCESS = 1;
    public static final Object SensorSynchronizedObject = new Object();
    private ArrayList<ArrayList<MorphoSensorFusion.SensorData>> mAllValueList;
    private int mMode;
    private MorphoSensorFusion mMorphoSensorFusion;
    private final double[][] mSensorMatrix;
    private final boolean mStock;
    private int mGyroCalibratedMode = 0;
    private volatile int camera_rotation = 1;
    private final ArrayList<MorphoSensorFusion.SensorData> mPartOfGyroscopeList = new ArrayList<>();
    private final ArrayList<MorphoSensorFusion.SensorData> mPartOfAccelerometerList = new ArrayList<>();
    private final ArrayList<MorphoSensorFusion.SensorData> mPartOfMagneticFieldList = new ArrayList<>();
    private final ArrayList<MorphoSensorFusion.SensorData> mPartOfRotationVectorList = new ArrayList<>();
    private final ArrayList<MorphoSensorFusion.SensorData> mPartOfGyroscopeUncalibratedList = new ArrayList<>();

    public SensorFusion(boolean z4) {
        this.mStock = z4;
        if (z4) {
            this.mAllValueList = new ArrayList<>();
            for (int i10 = 0; i10 < 4; i10++) {
                this.mAllValueList.add(new ArrayList<>());
            }
        }
        this.mSensorMatrix = new double[4][];
        int i11 = 0;
        while (true) {
            double[][] dArr = this.mSensorMatrix;
            if (i11 >= dArr.length) {
                break;
            }
            dArr[i11] = createMatrix();
            i11++;
        }
        MorphoSensorFusion morphoSensorFusion = new MorphoSensorFusion();
        this.mMorphoSensorFusion = morphoSensorFusion;
        int iInitialize = morphoSensorFusion.initialize();
        if (iInitialize != 0) {
            Log.e(LOG_TAG, String.format(Locale.US, "MorphoSensorFusion.initialize error ret:0x%08X", Integer.valueOf(iInitialize)), new Object[0]);
        }
    }

    @JacocoForceIgnore
    private void calcRotationMatrix(double[] dArr, double d, double d10, double d11) {
        double[] dArrCreateMatrix = createMatrix();
        double[] dArrCreateMatrix2 = createMatrix();
        double[] dArrCreateMatrix3 = createMatrix();
        double[] dArrCreateMatrix4 = createMatrix();
        dArrCreateMatrix[4] = Math.cos(d10);
        dArrCreateMatrix[5] = -Math.sin(d10);
        dArrCreateMatrix[7] = Math.sin(d10);
        dArrCreateMatrix[8] = Math.cos(d10);
        dArrCreateMatrix2[0] = Math.cos(d);
        dArrCreateMatrix2[2] = Math.sin(d);
        dArrCreateMatrix2[6] = -Math.sin(d);
        dArrCreateMatrix2[8] = Math.cos(d);
        dArrCreateMatrix3[0] = Math.cos(d11);
        dArrCreateMatrix3[1] = -Math.sin(d11);
        dArrCreateMatrix3[3] = Math.sin(d11);
        dArrCreateMatrix3[4] = Math.cos(d11);
        multMatrix(dArrCreateMatrix4, dArrCreateMatrix, dArrCreateMatrix2);
        multMatrix(dArr, dArrCreateMatrix4, dArrCreateMatrix3);
    }

    private double[] createMatrix() {
        return new double[]{1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d};
    }

    private Object[] getSensorDataArray(ArrayList<MorphoSensorFusion.SensorData> arrayList) {
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            objArr[i10] = new MorphoSensorFusion.SensorData(arrayList.get(i10).mTimeStamp, arrayList.get(i10).mValues);
        }
        arrayList.clear();
        return objArr;
    }

    private boolean isUpdateSensorMatrix() {
        synchronized (SensorSynchronizedObject) {
            try {
                int i10 = this.mMode;
                boolean z4 = false;
                if (i10 == 0) {
                    if (!this.mPartOfGyroscopeList.isEmpty() && !this.mPartOfAccelerometerList.isEmpty() && !this.mPartOfMagneticFieldList.isEmpty()) {
                        z4 = true;
                    }
                    return z4;
                }
                if (i10 == 1) {
                    if (this.mGyroCalibratedMode == 0) {
                        return !this.mPartOfGyroscopeList.isEmpty();
                    }
                    return !this.mPartOfGyroscopeUncalibratedList.isEmpty();
                }
                if (i10 == 2) {
                    if (this.mGyroCalibratedMode == 0) {
                        if (!this.mPartOfGyroscopeList.isEmpty() && !this.mPartOfAccelerometerList.isEmpty()) {
                            z4 = true;
                        }
                        return z4;
                    }
                    if (!this.mPartOfGyroscopeUncalibratedList.isEmpty() && !this.mPartOfAccelerometerList.isEmpty()) {
                        z4 = true;
                    }
                    return z4;
                }
                if (i10 == 3) {
                    if (!this.mPartOfAccelerometerList.isEmpty() && !this.mPartOfMagneticFieldList.isEmpty()) {
                        z4 = true;
                    }
                    return z4;
                }
                if (i10 != 4) {
                    return false;
                }
                if (this.mGyroCalibratedMode == 0) {
                    if (!this.mPartOfGyroscopeList.isEmpty() && !this.mPartOfRotationVectorList.isEmpty()) {
                        z4 = true;
                    }
                    return z4;
                }
                if (!this.mPartOfGyroscopeUncalibratedList.isEmpty() && !this.mPartOfRotationVectorList.isEmpty()) {
                    z4 = true;
                }
                return z4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    private void multMatrix(double[] dArr, double[] dArr2, double[] dArr3) {
        double[] dArr4 = new double[9];
        for (int i10 = 0; i10 < 3; i10++) {
            for (int i11 = 0; i11 < 3; i11++) {
                double d = 0.0d;
                for (int i12 = 0; i12 < 3; i12++) {
                    d += dArr2[(i10 * 3) + i12] * dArr3[(i12 * 3) + i11];
                }
                dArr4[(i10 * 3) + i11] = d;
            }
        }
        System.arraycopy(dArr4, 0, dArr, 0, 9);
    }

    private int setInputSensorData(Object[] objArr, int i10) {
        if (objArr == null) {
            return -2147483647;
        }
        return this.mMorphoSensorFusion.setSensorData(objArr, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int updateSensorMatrix() {
        ArrayList<MorphoSensorFusion.SensorData> arrayList;
        ArrayList<MorphoSensorFusion.SensorData> arrayList2;
        ArrayList<MorphoSensorFusion.SensorData> arrayList3;
        ArrayList<MorphoSensorFusion.SensorData> arrayList4;
        ArrayList<MorphoSensorFusion.SensorData> arrayList5;
        int inputSensorData;
        synchronized (SensorSynchronizedObject) {
            arrayList = new ArrayList<>(this.mPartOfGyroscopeList);
            arrayList2 = new ArrayList<>(this.mPartOfGyroscopeUncalibratedList);
            arrayList3 = new ArrayList<>(this.mPartOfAccelerometerList);
            arrayList4 = new ArrayList<>(this.mPartOfMagneticFieldList);
            arrayList5 = new ArrayList<>(this.mPartOfRotationVectorList);
            this.mPartOfGyroscopeList.clear();
            this.mPartOfGyroscopeUncalibratedList.clear();
            this.mPartOfAccelerometerList.clear();
            this.mPartOfMagneticFieldList.clear();
            this.mPartOfRotationVectorList.clear();
        }
        if (this.mStock) {
            if (this.mGyroCalibratedMode == 0) {
                this.mAllValueList.get(0).addAll(arrayList);
            } else {
                this.mAllValueList.get(0).addAll(arrayList2);
            }
            this.mAllValueList.get(1).addAll(arrayList3);
            this.mAllValueList.get(2).addAll(arrayList4);
            this.mAllValueList.get(3).addAll(arrayList5);
        }
        if (this.mGyroCalibratedMode == 0) {
            if (arrayList.isEmpty()) {
                inputSensorData = 0;
            } else {
                inputSensorData = setInputSensorData(getSensorDataArray(arrayList), 0);
                if (inputSensorData != 0) {
                    Log.e(LOG_TAG, String.format(Locale.US, "SensorFusion.setSensorData(SENSOR_TYPE_GYROSCOPE) error ret:0x%08X", Integer.valueOf(inputSensorData)), new Object[0]);
                }
            }
        } else if (!arrayList2.isEmpty()) {
            inputSensorData = setInputSensorData(getSensorDataArray(arrayList2), 0);
            if (inputSensorData != 0) {
                Log.e(LOG_TAG, String.format(Locale.US, "SensorFusion.setSensorData(SENSOR_TYPE_GYROSCOPE) error ret:0x%08X", Integer.valueOf(inputSensorData)), new Object[0]);
            }
        }
        if (!arrayList3.isEmpty() && (inputSensorData = setInputSensorData(getSensorDataArray(arrayList3), 1)) != 0) {
            Log.e(LOG_TAG, String.format(Locale.US, "SensorFusion.setSensorData(SENSOR_TYPE_ACCELEROMETER) error ret:0x%08X", Integer.valueOf(inputSensorData)), new Object[0]);
        }
        if (!arrayList4.isEmpty() && (inputSensorData = setInputSensorData(getSensorDataArray(arrayList4), 2)) != 0) {
            Log.e(LOG_TAG, String.format(Locale.US, "SensorFusion.setSensorData(SENSOR_TYPE_MAGNETIC_FIELD) error ret:0x%08X", Integer.valueOf(inputSensorData)), new Object[0]);
        }
        if (!arrayList5.isEmpty() && (inputSensorData = setInputSensorData(getSensorDataArray(arrayList5), 3)) != 0) {
            Log.e(LOG_TAG, String.format(Locale.US, "SensorFusion.setSensorData(SENSOR_TYPE_ROTATION_VECTOR) error ret:0x%08X", Integer.valueOf(inputSensorData)), new Object[0]);
        }
        return this.mMorphoSensorFusion.outputRotationMatrix3x3(3, this.mSensorMatrix[3]) | inputSensorData | this.mMorphoSensorFusion.calc() | this.mMorphoSensorFusion.outputRotationMatrix3x3(1, this.mSensorMatrix[1]) | this.mMorphoSensorFusion.outputRotationMatrix3x3(0, this.mSensorMatrix[0]);
    }

    public void clearStockData() {
        synchronized (this) {
            try {
                if (this.mStock) {
                    for (int i10 = 0; i10 < this.mAllValueList.size(); i10++) {
                        this.mAllValueList.get(i10).clear();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int getSensorMatrix(double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        int iUpdateSensorMatrix;
        synchronized (this) {
            try {
                iUpdateSensorMatrix = isUpdateSensorMatrix() ? updateSensorMatrix() : 0;
                if (dArr != null) {
                    double[] dArr4 = this.mSensorMatrix[0];
                    System.arraycopy(dArr4, 0, dArr, 0, dArr4.length);
                }
                if (dArr2 != null) {
                    double[] dArr5 = this.mSensorMatrix[3];
                    System.arraycopy(dArr5, 0, dArr2, 0, dArr5.length);
                }
                if (dArr3 != null) {
                    double[] dArr6 = this.mSensorMatrix[1];
                    System.arraycopy(dArr6, 0, dArr3, 0, dArr6.length);
                }
                if (this.mStock && iArr != null && iArr.length == this.mAllValueList.size()) {
                    for (int i10 = 0; i10 < this.mAllValueList.size(); i10++) {
                        iArr[i10] = this.mAllValueList.get(i10).size() - 1;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iUpdateSensorMatrix;
    }

    public ArrayList<ArrayList<MorphoSensorFusion.SensorData>> getStockData() {
        ArrayList<ArrayList<MorphoSensorFusion.SensorData>> arrayList;
        if (!this.mStock) {
            return new ArrayList<>();
        }
        synchronized (this) {
            arrayList = this.mAllValueList;
        }
        return arrayList;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        synchronized (SensorSynchronizedObject) {
            try {
                MorphoSensorFusion.SensorData sensorData = new MorphoSensorFusion.SensorData(sensorEvent.timestamp, sensorEvent.values);
                int type = sensorEvent.sensor.getType();
                if (type == 1) {
                    this.mPartOfAccelerometerList.add(sensorData);
                } else if (type == 2) {
                    this.mPartOfMagneticFieldList.add(sensorData);
                } else if (type == 4) {
                    if (this.camera_rotation == 3) {
                        double[] dArr = sensorData.mValues;
                        dArr[0] = -dArr[0];
                        dArr[1] = -dArr[1];
                    }
                    this.mPartOfGyroscopeList.add(sensorData);
                } else if (type == 15) {
                    this.mPartOfRotationVectorList.add(sensorData);
                } else if (type == 16) {
                    if (this.camera_rotation == 3) {
                        double[] dArr2 = sensorData.mValues;
                        dArr2[0] = -dArr2[0];
                        dArr2[1] = -dArr2[1];
                    }
                    this.mPartOfGyroscopeUncalibratedList.add(sensorData);
                }
                if (this.mPartOfGyroscopeList.size() > 512) {
                    ArrayList<MorphoSensorFusion.SensorData> arrayList = this.mPartOfGyroscopeList;
                    arrayList.subList(0, arrayList.size() - 512).clear();
                }
                if (this.mPartOfGyroscopeUncalibratedList.size() > 512) {
                    ArrayList<MorphoSensorFusion.SensorData> arrayList2 = this.mPartOfGyroscopeUncalibratedList;
                    arrayList2.subList(0, arrayList2.size() - 512).clear();
                }
                if (this.mPartOfAccelerometerList.size() > 512) {
                    ArrayList<MorphoSensorFusion.SensorData> arrayList3 = this.mPartOfAccelerometerList;
                    arrayList3.subList(0, arrayList3.size() - 512).clear();
                }
                if (this.mPartOfMagneticFieldList.size() > 512) {
                    ArrayList<MorphoSensorFusion.SensorData> arrayList4 = this.mPartOfMagneticFieldList;
                    arrayList4.subList(0, arrayList4.size() - 512).clear();
                }
                if (this.mPartOfRotationVectorList.size() > 512) {
                    ArrayList<MorphoSensorFusion.SensorData> arrayList5 = this.mPartOfRotationVectorList;
                    arrayList5.subList(0, arrayList5.size() - 512).clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public void release() {
        synchronized (this) {
            try {
                int iFinish = this.mMorphoSensorFusion.finish();
                if (iFinish != 0) {
                    Log.e(LOG_TAG, String.format(Locale.US, "MorphoSensorFusion.finish error ret:0x%08X", Integer.valueOf(iFinish)), new Object[0]);
                }
                this.mMorphoSensorFusion = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public void resetOffsetValue() {
        synchronized (this) {
            this.mMorphoSensorFusion.setAppState(1);
            this.mMorphoSensorFusion.calc();
        }
    }

    public int setAppState(int i10) {
        int appState;
        synchronized (this) {
            appState = this.mMorphoSensorFusion.setAppState(i10);
        }
        return appState;
    }

    @JacocoForceIgnore
    public void setInitialOrientation(int i10) {
        double radians = Math.toRadians(i10);
        calcRotationMatrix(this.mSensorMatrix[0], 0.0d, 0.0d, radians);
        calcRotationMatrix(this.mSensorMatrix[3], 0.0d, 0.0d, radians);
        calcRotationMatrix(this.mSensorMatrix[1], 0.0d, 0.0d, radians);
    }

    public int setMode(int i10) {
        int mode;
        synchronized (this) {
            this.mMode = i10;
            mode = this.mMorphoSensorFusion.setMode(i10);
        }
        return mode;
    }

    @JacocoForceIgnore
    public int setOffset(MorphoSensorFusion.SensorData sensorData, int i10) {
        int offset;
        synchronized (this) {
            try {
                offset = this.mMode == 4 ? this.mMorphoSensorFusion.setOffset(sensorData, i10) : -2147483646;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return offset;
    }

    public int setOffsetMode(int i10) {
        int offsetMode;
        synchronized (this) {
            offsetMode = this.mMorphoSensorFusion.setOffsetMode(i10);
        }
        return offsetMode;
    }

    public int setRotation(int i10) {
        int rotation;
        this.camera_rotation = i10;
        synchronized (this) {
            rotation = this.mMorphoSensorFusion.setRotation(i10);
        }
        return rotation;
    }

    @JacocoForceIgnore
    public int setUncalibratedMode() {
        synchronized (this) {
            this.mGyroCalibratedMode = 1;
        }
        return 0;
    }
}
