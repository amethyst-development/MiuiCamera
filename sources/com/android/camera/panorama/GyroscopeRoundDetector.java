package com.android.camera.panorama;

import Ag.a;
import android.hardware.SensorEvent;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class GyroscopeRoundDetector extends RoundDetector {
    private static final float NS2S = 1.0E-9f;
    private float mLastTimestamp;
    private float mRadianLandscape;
    private float mRadianPortrait;
    private float mTargetDegree = 360.0f;
    private boolean mUseSensor;

    @Override // com.android.camera.panorama.RoundDetector
    @JacocoForceIgnore
    public boolean detect() {
        synchronized (RoundDetector.SynchronizedObject) {
            try {
                if (!this.mIsEndOk) {
                    return false;
                }
                if (this.mDirection == 0) {
                    return this.mTargetDegree <= ((float) currentDegree());
                }
                return ((double) currentDegree()) <= 360.0d - ((double) this.mTargetDegree);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.panorama.RoundDetector, android.hardware.SensorEventListener
    @JacocoForceIgnore
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 4 || sensorEvent.sensor.getType() == 16) {
            synchronized (RoundDetector.SynchronizedObject) {
                try {
                    if (this.mUseSensor) {
                        boolean z4 = false;
                        if (!a.u(this.mLastTimestamp)) {
                            float f10 = (sensorEvent.timestamp - this.mLastTimestamp) * NS2S;
                            float[] fArr = sensorEvent.values;
                            float f11 = fArr[0];
                            float f12 = fArr[1];
                            this.mRadianLandscape = (f11 * f10) + this.mRadianLandscape;
                            this.mRadianPortrait = (f12 * f10) + this.mRadianPortrait;
                        }
                        this.mLastTimestamp = sensorEvent.timestamp;
                        int iRadianToDegree = RoundDetector.radianToDegree(this.mRadianLandscape);
                        int iRadianToDegree2 = RoundDetector.radianToDegree(this.mRadianPortrait);
                        if (iRadianToDegree <= 0 && this.mDirection == 1) {
                            iRadianToDegree += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                        }
                        if (iRadianToDegree2 <= 0 && this.mDirection == 1) {
                            iRadianToDegree2 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                        }
                        boolean z7 = this.isLandscape;
                        int i10 = z7 ? iRadianToDegree : iRadianToDegree2;
                        int i11 = z7 ? this.mCurrentDegreeLandscape : this.mCurrentDegreePortrait;
                        if (this.mDirection == 0 ? i11 == 0 || (i11 <= i10 && Math.abs(i10 - i11) < 180) : i11 == 0 || (i11 >= i10 && Math.abs(i10 - i11) < 180)) {
                            this.mCurrentDegreeLandscape = iRadianToDegree;
                            this.mCurrentDegreePortrait = iRadianToDegree2;
                        }
                        if (!this.mIsEndOk) {
                            if (180 <= currentDegree() && currentDegree() <= 190) {
                                z4 = true;
                            }
                            this.mIsEndOk = z4;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.android.camera.panorama.RoundDetector
    public void setStartPosition(int i10, int i11, float f10, float f11, boolean z4) {
        this.isLandscape = i10 == 0 || i10 == 180;
        synchronized (RoundDetector.SynchronizedObject) {
            try {
                this.mLastTimestamp = 0.0f;
                this.mRadianLandscape = 0.0f;
                this.mRadianPortrait = 0.0f;
                this.mCurrentDegreeLandscape = 0;
                this.mCurrentDegreePortrait = 0;
                this.mDirection = i11;
                this.mIsEndOk = false;
                this.mUseSensor = true;
                if (!z4) {
                    if (!this.isLandscape) {
                        f10 = f11;
                    }
                    this.mTargetDegree = (360.0f - f10) + 20.0f;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.panorama.RoundDetector
    public void stop() {
        synchronized (RoundDetector.SynchronizedObject) {
            this.mUseSensor = false;
        }
    }
}
