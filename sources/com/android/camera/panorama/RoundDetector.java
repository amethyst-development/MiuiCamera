package com.android.camera.panorama;

import A.B2;
import android.annotation.SuppressLint;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Range;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class RoundDetector implements SensorEventListener {
    protected static final float DETECT_DIRECTION_MARGIN_DEGREE = 20.0f;
    private static final int MATRIX_SIZE = 16;
    public static final Object SynchronizedObject = new Object();
    public static final String TAG = "RoundDetector";
    protected boolean isLandscape;
    protected int mCurrentDegreeLandscape;
    protected int mCurrentDegreePortrait;
    protected boolean mIsEndOk;
    private int mStartDegree;
    private LoopRange mEndDegreeRange = emptyRange();
    protected int mDirection = 1;
    private final float[] mInR = new float[16];
    private final float[] mOutR = new float[16];
    private final float[] mI = new float[16];
    private float[] mMagneticValues = new float[0];
    private float[] mAccelerometerValues = new float[0];

    public static class LoopRange {
        protected Range<Integer> mRange;
        protected boolean[] mRangePassed = new boolean[2];
        protected Range<Integer> mRangeSecond;

        public LoopRange(int i10, int i11, int i12) {
            if (i10 <= i11) {
                this.mRange = new Range<>(Integer.valueOf(i10), Integer.valueOf(i11));
                this.mRangeSecond = new Range<>(-1, -1);
                boolean[] zArr = this.mRangePassed;
                zArr[0] = false;
                zArr[1] = true;
                return;
            }
            this.mRange = new Range<>(0, Integer.valueOf(Math.max(5, i11)));
            this.mRangeSecond = new Range<>(Integer.valueOf(Math.min(i10, i12 - 5)), Integer.valueOf(i12));
            boolean[] zArr2 = this.mRangePassed;
            zArr2[0] = false;
            zArr2[1] = false;
        }

        public boolean contains(int i10) {
            boolean[] zArr = this.mRangePassed;
            if (!zArr[0]) {
                zArr[0] = this.mRange.contains(Integer.valueOf(i10));
            }
            boolean[] zArr2 = this.mRangePassed;
            if (!zArr2[1]) {
                zArr2[1] = this.mRangeSecond.contains(Integer.valueOf(i10));
            }
            if (this.mRangeSecond.contains(Integer.valueOf(i10))) {
                boolean[] zArr3 = this.mRangePassed;
                if (zArr3[0]) {
                    zArr3[0] = false;
                }
            }
            boolean[] zArr4 = this.mRangePassed;
            return zArr4[0] && zArr4[1];
        }

        @NonNull
        public String toString() {
            return ((Integer) this.mRangeSecond.getUpper()).intValue() < 0 ? this.mRange.toString() : B2.g(this.mRangeSecond.toString(), ", ", this.mRange.toString());
        }
    }

    public static class LoopRangeLeft extends LoopRange {
        public LoopRangeLeft(int i10, int i11, int i12) {
            super(i10, i11, i12);
            if (i10 <= i11) {
                return;
            }
            this.mRange = new Range<>(Integer.valueOf(Math.min(i10, i12 - 5)), Integer.valueOf(i12));
            this.mRangeSecond = new Range<>(0, Integer.valueOf(Math.max(5, i11)));
        }

        @Override // com.android.camera.panorama.RoundDetector.LoopRange
        @NonNull
        public String toString() {
            return ((Integer) this.mRangeSecond.getUpper()).intValue() < 0 ? this.mRange.toString() : B2.g(this.mRange.toString(), ", ", this.mRangeSecond.toString());
        }
    }

    private static int correctionCircleDegree(int i10) {
        return i10 < 0 ? i10 + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : 360 < i10 ? i10 - CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : i10;
    }

    private LoopRange emptyRange() {
        return new LoopRange(-1, -1, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
    }

    public static int radianToDegree(float f10) {
        return (int) Math.floor(Math.toDegrees(f10));
    }

    public int currentDegree() {
        int i10;
        synchronized (SynchronizedObject) {
            try {
                i10 = this.isLandscape ? this.mCurrentDegreeLandscape : this.mCurrentDegreePortrait;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    public int currentDegree0Base() {
        int iCurrentDegree;
        synchronized (SynchronizedObject) {
            iCurrentDegree = currentDegree();
            if (this.mDirection != 0) {
                iCurrentDegree = 360 - iCurrentDegree;
            }
        }
        return iCurrentDegree;
    }

    public boolean detect() {
        synchronized (SynchronizedObject) {
            try {
                if (!this.mIsEndOk) {
                    return false;
                }
                if (this.mDirection == 0) {
                    return this.mStartDegree >= currentDegree();
                }
                return this.mStartDegree <= currentDegree();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            this.mAccelerometerValues = (float[]) sensorEvent.values.clone();
        } else if (type != 2) {
            return;
        } else {
            this.mMagneticValues = (float[]) sensorEvent.values.clone();
        }
        float[] fArr = this.mMagneticValues;
        if (fArr.length > 0) {
            float[] fArr2 = this.mAccelerometerValues;
            if (fArr2.length <= 0) {
                return;
            }
            SensorManager.getRotationMatrix(this.mInR, this.mI, fArr2, fArr);
            float[] fArr3 = new float[3];
            SensorManager.remapCoordinateSystem(this.mInR, 3, 129, this.mOutR);
            SensorManager.getOrientation(this.mOutR, fArr3);
            int iRadianToDegree = radianToDegree(fArr3[0]);
            if (iRadianToDegree < 0) {
                iRadianToDegree += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            SensorManager.remapCoordinateSystem(this.mInR, 1, 3, this.mOutR);
            SensorManager.getOrientation(this.mOutR, fArr3);
            int iRadianToDegree2 = radianToDegree(fArr3[0]);
            if (iRadianToDegree2 < 0) {
                iRadianToDegree2 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            synchronized (SynchronizedObject) {
                this.mCurrentDegreeLandscape = iRadianToDegree;
                this.mCurrentDegreePortrait = iRadianToDegree2;
                this.mIsEndOk = this.mEndDegreeRange.contains(currentDegree());
            }
        }
    }

    public void setStartPosition(int i10, int i11, float f10, float f11, boolean z4) {
        int i12;
        boolean z7 = i10 == 0 || i10 == 180;
        this.isLandscape = z7;
        int i13 = z7 ? (int) f10 : (int) f11;
        synchronized (SynchronizedObject) {
            try {
                int iCurrentDegree = z4 ? currentDegree() : i11 == 0 ? correctionCircleDegree((i13 - 20) + currentDegree()) : correctionCircleDegree(currentDegree() - (i13 - 20));
                if (i11 == 0) {
                    i12 = iCurrentDegree + i13;
                } else {
                    if (i11 != 1) {
                        this.mIsEndOk = false;
                        this.mEndDegreeRange = emptyRange();
                        Log.e(TAG, "Unsupported Direction.", new Object[0]);
                        return;
                    }
                    i12 = iCurrentDegree - ((i13 * 3) / 2);
                }
                int i14 = (i13 / 2) + i12;
                int iCorrectionCircleDegree = correctionCircleDegree(i12);
                int iCorrectionCircleDegree2 = correctionCircleDegree(i14);
                if (i11 == 0) {
                    if (iCorrectionCircleDegree < iCurrentDegree) {
                        iCorrectionCircleDegree = 360;
                    }
                    this.mEndDegreeRange = new LoopRangeLeft(iCorrectionCircleDegree, iCorrectionCircleDegree2, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
                } else {
                    if (iCurrentDegree < iCorrectionCircleDegree2) {
                        iCorrectionCircleDegree2 = 0;
                    }
                    this.mEndDegreeRange = new LoopRange(iCorrectionCircleDegree, iCorrectionCircleDegree2, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
                }
                this.mDirection = i11;
                this.mStartDegree = iCurrentDegree;
                this.mIsEndOk = false;
                Log.d(TAG, String.format(Locale.US, "%s, start:%d(>>%d)", this.mEndDegreeRange, Integer.valueOf(currentDegree()), Integer.valueOf(this.mStartDegree)), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void stop() {
    }
}
