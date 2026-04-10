package com.android.camera2.compat;

import A.B2;
import A.C0594m2;
import A.C0644w3;
import A.N2;
import A.O;
import A.S;
import A.W;
import P5.C0996g;
import V1.A;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.StreamConfiguration;
import android.util.Range;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import d6.J;
import d6.K;
import d6.s;
import e6.i;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MiCameraCompatBaseImpl {
    protected static final String TAG = "MiCameraCompat";

    @JacocoIgnore(ignore = false, key = "isAIIEEnableSupported", type = 2)
    public void applyAIIEEnable(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21223E1, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isAsdEnabled", type = 2)
    public void applyASDEnable(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21459z2, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isASDSceneSupported", type = 2)
    public void applyASDScene(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21238H1, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyAbfFeatureEnable(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportAIPreviewEnabled", type = 2)
    public void applyAiAIIEPreviewEnable(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyAiAIIEPreviewEnable:", z4), new Object[0]);
        K.d(builder, s.f21233G1, Boolean.valueOf(z4));
    }

    public void applyAiASDEnable(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21218D1, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "supportAiBeauty", type = 2)
    public void applyAiBeautyEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21332b0, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "supportAiBeauty", type = 2)
    public void applyAiBeautyMode(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21337c0, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isAiMoonEffectEnableSupported", type = 2)
    public void applyAiMoonEffectEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21228F1, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isAiPortraitDeblurSupported", type = 2)
    public void applyAiPortraitDeblur(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyAiPortraitDeblur: ", z4), new Object[0]);
        K.d(builder, s.f21354f3, Boolean.valueOf(z4));
    }

    public void applyAiScenePeriod(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.I1, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyAiShutterExistMotion(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applyAmbilightAeMode(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyAmbilightAeTarget(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyAmbilightMode(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21291S2, Integer.valueOf(i10));
    }

    public void applyAnchorTimestamp(CaptureRequest.Builder builder, Long l8) {
        K.e(builder, s.f21376j2, l8);
    }

    @JacocoIgnore(ignore = false, key = "isAsdAlgorithmEnable", type = 2)
    public void applyAsdAlgorithmEnable(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.f21428s3, Integer.valueOf(i10));
    }

    public void applyAutoMoonStatus(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21252K1, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isBackSoftLightSupported", type = 2)
    public void applyBackSoftLight(CaptureRequest.Builder builder, byte b) {
        K.c(builder, s.l1, Byte.valueOf(b), false);
    }

    @JacocoIgnore(ignore = false, key = "isBackwardCaptureSupported", type = 2)
    public void applyBackwardCaptureHint(CaptureRequest.Builder builder, byte b) {
        K.c(builder, s.f21392m1, Byte.valueOf(b), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public void applyBeautyLens(CaptureRequest.Builder builder, byte b) {
        K.c(builder, s.f21236H, Byte.valueOf(b), false);
    }

    public void applyBeautyParameter(CaptureRequest.Builder builder, Map<String, J<CaptureRequest.Key<Integer>>> map, HashSet<String> hashSet, C1497p c1497p) {
        K.e(builder, s.f21347e0, c1497p.f13720a);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        for (Map.Entry<String, J<CaptureRequest.Key<Integer>>> entry : map.entrySet()) {
            J<CaptureRequest.Key<Integer>> value = entry.getValue();
            if (hashSet.contains(value.b())) {
                int iA = c1497p.a(entry.getKey());
                if (iA != -1000) {
                    K.d(builder, value, Integer.valueOf(iA));
                }
                LogC.v(TAG, "requestKey: " + value.b() + ",value: " + iA, new Object[0]);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBoKehFallBackEnable", type = 2)
    public void applyBokehFallBack(CaptureRequest.Builder builder, byte b) {
        K.e(builder, s.f21216D, Byte.valueOf(b));
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitMultiZoom", type = 2)
    public void applyBokehMode(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyBokehMode ", i10), new Object[0]);
        K.e(builder, s.f21226F, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportBokehRole", type = 2)
    public void applyBokehRole(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyBokehRole ", i10), new Object[0]);
        K.c(builder, s.f21221E, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBurstHint", type = 2)
    public void applyBurstHint(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21212C0, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyCShotFeatureCapture(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportCameraAi30", type = 2)
    public void applyCameraAi30Enable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21321Z, Byte.valueOf(z4 ? (byte) 1 : (byte) 0), false);
    }

    @JacocoForceIgnore
    public void applyCaptureInSensorZoomMode(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportCinematicFlareRequestTag", type = 2)
    public void applyCinematicFlareId(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21273P, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isCinematicPhotoSupported", type = 2)
    public void applyCinematicPhoto(CaptureRequest.Builder builder, byte b) {
        K.c(builder, s.f21318Y0, Byte.valueOf(b), false);
    }

    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public void applyCloseFocusEnable(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public void applyColorEnhanceEnable(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21204A2, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    @JacocoForceIgnore
    public void applyContrast(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public void applyCropRatio(CaptureRequest.Builder builder, float f10) {
        K.e(builder, s.f21210B3, Float.valueOf(f10));
    }

    @JacocoForceIgnore
    public void applyCustomAWB(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
    }

    public void applyCustomQualityEnable(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyCustomQualityEnable : ", z4), new Object[0]);
        K.e(builder, s.t1, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    public void applyCustomShadowLevel(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyCustomShadowLevel : ", i10), new Object[0]);
        K.e(builder, s.f21444w1, Integer.valueOf(i10));
    }

    public void applyCustomTemperature(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyCustomTemperature : ", i10), new Object[0]);
        K.e(builder, s.f21440v1, Integer.valueOf(i10));
    }

    public void applyCustomTextureLevel(CaptureRequest.Builder builder, boolean z4, int i10) {
        Log.d(TAG, C0644w3.i("applyCustomTextureLevel : ", i10), new Object[0]);
        K.c(builder, z4 ? s.f21458z1 : s.f21449x1, Integer.valueOf(i10), false);
    }

    public void applyCustomTuneLevel(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyCustomTuneLevel : ", i10), new Object[0]);
        K.e(builder, s.f21435u1, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public void applyCvLens(CaptureRequest.Builder builder, Byte b) {
        K.c(builder, s.f21241I, b, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLensModeSession", type = 2)
    public void applyCvLensSessionMode(CaptureRequest.Builder builder, Byte b) {
        K.c(builder, s.f21245J, b, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDepthExpand", type = 2)
    public void applyDepthExpandMode(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyDepthExpandMode: mode = ", i10), new Object[0]);
        K.e(builder, s.f21303V0, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportDepurple", type = 2)
    public void applyDepurpleEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21275P1, Byte.valueOf(z4 ? (byte) 1 : (byte) 0), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDeviceOrientation", type = 2)
    public void applyDeviceOrientation(CaptureRequest.Builder builder, int i10) {
        if (i10 < 0) {
            return;
        }
        K.c(builder, s.f21342d0, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyDoZipWithBss(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualBokeh", type = 2)
    public void applyDualBokehEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21231G, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportEdgeWideLDC", type = 2)
    public void applyEdgeWideLDC(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyEdgeWideLDC: ", z4), new Object[0]);
        K.c(builder, s.f21358g1, Byte.valueOf(z4 ? (byte) 1 : (byte) 0), false);
    }

    @JacocoForceIgnore
    public void applyExposureMeteringMode(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyExposureTime(CaptureRequest.Builder builder, long j10, boolean z4) {
        if (j10 <= 0) {
            K.b(builder, CaptureRequest.CONTROL_MODE, 1, false);
        } else {
            K.b(builder, CaptureRequest.CONTROL_MODE, 0, false);
            K.b(builder, CaptureRequest.SENSOR_EXPOSURE_TIME, Long.valueOf(j10), false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportBokehAdjust", type = 0)
    public void applyFNumber(CaptureRequest.Builder builder, String str) {
        Log.d(TAG, N2.g("applyFNumber ", str), new Object[0]);
        K.c(builder, s.f21250K, str, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFaceAEStrategy", type = 2)
    public void applyFaceAEStrategyFlag(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyFaceAEStrategyFlag  case = ", i10), new Object[0]);
        K.d(builder, s.f21306V3, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportFaceAgeAnalyze", type = 2)
    public void applyFaceAgeAnalyzeEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21327a0, Boolean.valueOf(z4), false);
    }

    @JacocoForceIgnore
    public void applyFaceDetection(CaptureRequest.Builder builder, boolean z4, boolean z7) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportFacePossEnable", type = 2)
    public void applyFacePoseEnable(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21460z3, Boolean.valueOf(z4));
    }

    @JacocoForceIgnore
    public void applyFaceRectangles(CaptureRequest.Builder builder, Rect[] rectArr) {
    }

    @JacocoForceIgnore
    public void applyFakeSatEnable(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportCustomFlashCurrent", type = 2)
    public void applyFlashCurrent(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyFlashCurrent: value = ", i10), new Object[0]);
        K.d(builder, s.f21224E2, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportFlashMode", type = 2)
    public void applyFlashMode(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyFlashMode: mode = ", i10), new Object[0]);
        K.d(builder, s.f21253K2, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportFoldState", type = 2)
    public void applyFoldState(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21450x3, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyForceDisableLLS(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyFrameDurationByVideoFps(CaptureRequest.Builder builder, Range<Integer> range) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrameRatio", type = 2)
    public void applyFrameRatio(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyFrameRatio: ", i10), new Object[0]);
        K.e(builder, s.f21349e3, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontMirror", type = 2)
    public void applyFrontMirror(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21207B0, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public void applyFrontSoftLightBrightnessParameter(CaptureRequest.Builder builder, Set<String> set, Integer num) {
        Log.d(TAG, W.e("applyFrontSoftLightBrightnessParameter: ", num), new Object[0]);
        J<CaptureRequest.Key<Integer>> j10 = s.f21239H2;
        if (set.contains(j10.b())) {
            K.c(builder, j10, num, false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void applyFrontSoftLightColorTempParameter(CaptureRequest.Builder builder, Set<String> set, Integer num) {
        Log.d(TAG, W.e("applyFrontSoftLightParameter: ", num), new Object[0]);
        J<CaptureRequest.Key<Integer>> j10 = s.f21234G2;
        if (set.contains(j10.b())) {
            K.c(builder, j10, num, false);
        }
        J<CaptureRequest.Key<Boolean>> j11 = s.f21229F2;
        if (set.contains(j11.b())) {
            K.c(builder, j11, Boolean.TRUE, false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjustSetting", type = 2)
    public void applyFrontSoftLightLightModeParameter(CaptureRequest.Builder builder, Set<String> set, Integer num) {
        Log.d(TAG, W.e("applyFrontSoftLightModeParameter: ", num), new Object[0]);
        J<CaptureRequest.Key<Integer>> j10 = s.f21243I2;
        if (set.contains(j10.b())) {
            K.c(builder, j10, num, false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportHdr", type = 2)
    public void applyHDR(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21390m, Boolean.valueOf(z4), false);
    }

    @JacocoForceIgnore
    public void applyHDR10Video(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHdr", type = 2)
    public void applyHDRCheckerEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21401o, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHdrCheckerStatus", type = 2)
    public void applyHDRCheckerStatus(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyHDRCheckerStatus: ", i10), new Object[0]);
        K.c(builder, s.f21407p, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHdrMode", type = 2)
    public void applyHDRMode(CaptureRequest.Builder builder, int i10) {
        LogK.v(TAG, "applyHDRMode:" + i10);
        K.d(builder, s.f21424s, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportHHT", type = 2)
    public void applyHHT(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21429t, Boolean.valueOf(z4), false);
    }

    public void applyHasWindowFocus(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyHasWindowFocus:", z4), new Object[0]);
        K.e(builder, s.f21295T1, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isSupportHdrBokeh", type = 2)
    public void applyHdrBokeh(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyHdrBokeh: enabled = ", z4), new Object[0]);
        K.c(builder, s.f21209B2, Boolean.valueOf(z4), false);
    }

    @JacocoForceIgnore
    public void applyHdrBracketMode(CaptureRequest.Builder builder, byte b) {
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyHdrParameter(CaptureRequest.Builder builder, Integer num, Integer num2) {
        K.d(builder, s.f21413q, num);
        K.d(builder, s.f21419r, num2);
    }

    @JacocoForceIgnore
    public void applyHighQualityPreferred(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applyHighQualityQuickShot(CaptureRequest.Builder builder, byte b) {
    }

    @JacocoForceIgnore
    public void applyHighQualityReprocess(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applyHistogramStats(CaptureRequest.Builder builder, byte b) {
    }

    @JacocoForceIgnore
    public void applyISO(CaptureRequest.Builder builder, int i10) {
        K.b(builder, CaptureRequest.SENSOR_SENSITIVITY, Integer.valueOf(i10), false);
    }

    public void applyIsHfrPreview(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21260M1, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    public void applyIsZoomSpeedDown(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21373j, Boolean.valueOf(z4));
    }

    public void applyIsZoomSpeedUp(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21367i, Boolean.valueOf(z4));
    }

    public void applyIsZooming(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyIsZooming:", z4), new Object[0]);
        K.e(builder, s.f21290S1, Boolean.valueOf(z4));
    }

    @JacocoForceIgnore
    public void applyIspFrameCount(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyIspFrameIndex(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyIspMetaType(CaptureRequest.Builder builder, byte b) {
    }

    @JacocoForceIgnore
    public void applyIspPackedRawEnable(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyIspPackedRawSupport(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyIspTuningHint(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyIspTuningIndex(CaptureRequest.Builder builder, long j10) {
    }

    @JacocoForceIgnore
    @Deprecated
    public void applyLLS(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyLimitMfnrNumFrames(CaptureRequest.Builder builder, byte b) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public void applyLiveShot(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyLiveShot: enable = ", i10), new Object[0]);
        K.e(builder, s.f21438v, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportLongExposureModeRequestTag", type = 2)
    public void applyLongExposureMode(CaptureRequest.Builder builder, byte b) {
        Log.v(TAG, "applyLongExposureMode: " + ((int) b));
        K.e(builder, s.m4, Byte.valueOf((byte) (b + 1)));
    }

    @JacocoIgnore(ignore = false, key = "isSupportLongExposureTypeRequestTag", type = 2)
    public void applyLongExposureType(CaptureRequest.Builder builder, byte b) {
        C0594m2.k(b, "applyLongExposureType: ", TAG);
        K.e(builder, s.f21389l4, Byte.valueOf(b));
    }

    public void applyMIVIRender(CaptureRequest.Builder builder, byte[] bArr) {
        K.e(builder, s.d, bArr);
    }

    public void applyMIVIRenderType(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21336c, Integer.valueOf(i10));
    }

    public void applyMIVIWatermark(CaptureRequest.Builder builder, byte[] bArr) {
        K.e(builder, s.b, bArr);
    }

    public void applyMIVIWatermarkType(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21326a, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 2)
    public void applyMacroMode(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21280Q1, Byte.valueOf(z4 ? (byte) 1 : (byte) 0), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMfnr", type = 2)
    public void applyMfnrEnable(CaptureRequest.Builder builder, boolean z4) {
        LogK.v(TAG, "applyMfnrEnable: " + z4);
        K.c(builder, s.f21451y, Boolean.valueOf(z4), false);
    }

    @JacocoForceIgnore
    public void applyMfnrFrameNum(CaptureRequest.Builder builder, int i10) {
    }

    public void applyMiFdBeautyData(CaptureRequest.Builder builder, byte[] bArr) {
        Log.d(TAG, "applyMiFdBeautyData: " + bArr, new Object[0]);
        K.e(builder, s.f21406o4, bArr);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyMiHDRSR(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21305V2, Boolean.valueOf(z4));
    }

    public void applyMiSmartScene(CaptureRequest.Builder builder, byte[] bArr) {
        Log.d(TAG, "applyMiSmartScene: " + Arrays.toString(bArr), new Object[0]);
        K.e(builder, s.f21412p4, bArr);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiviNightIconDisabled", type = 2)
    public void applyMiviNightIconDisabled(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21294T0, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiviNightMotionCapture", type = 2)
    public void applyMiviNightMotionMode(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyMiviNightMotionMode: mode = ", i10), new Object[0]);
        K.e(builder, s.f21299U0, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiviSuperNightMode", type = 2)
    public void applyMiviSuperNightMode(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21289S0, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportQuickShot", type = 2)
    public void applyMixQuickShot(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21411p3, Boolean.valueOf(z4));
        Log.v(TAG, "quickshot | applyMixQuickShot -> set isQuickSnapshot tag: " + z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureTip", type = 0)
    public void applyMotionCaptureEnableType(CaptureRequest.Builder builder, byte b) {
        if (b == -1) {
            return;
        }
        Log.d(TAG, C0644w3.i("applyMotionCaptureEnableType: ", b), new Object[0]);
        K.e(builder, s.f21370i2, Byte.valueOf(b));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionArea", type = 2)
    public void applyMotionDetectionArea(CaptureRequest.Builder builder, Rect rect) {
        Log.d(TAG, B2.f(rect, "applyMotionDetectionArea  end: rect = "), new Object[0]);
        K.d(builder, s.f21437u3, rect);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void applyMotionDetectionEnable(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21432t3, Integer.valueOf(z4 ? 1 : 0));
    }

    @JacocoForceIgnore
    public void applyMtkProcessRaw(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyMultiFrameCount(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyMultiFrameCount: ", i10), new Object[0]);
        K.d(builder, s.f21304V1, Integer.valueOf(i10));
    }

    @JacocoForceIgnore
    public void applyMultiFrameIndex(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyMultiFrameIndex: ", i10), new Object[0]);
        K.d(builder, s.f21300U1, Integer.valueOf(i10));
    }

    public void applyMultiFrameInputNum(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyMultiFrameInputNum ", i10), new Object[0]);
        K.c(builder, s.f21270O1, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyNoiseReduction(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applyNotificationTrigger(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applyOfflineFlushEnable(CaptureRequest.Builder builder, byte b) {
        K.e(builder, s.f21240H3, Byte.valueOf(b));
    }

    public void applyOnTripodModeStatus(CaptureRequest.Builder builder, i.a[] aVarArr) {
        K.d(builder, s.f21445w2, aVarArr);
    }

    @JacocoForceIgnore
    public void applyPanoramaP2SEnabled(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applyParallelExifDateTime(CaptureRequest.Builder builder, String str) {
        Log.d(TAG, N2.g("applyParallelExifDateTime: ", str), new Object[0]);
        K.e(builder, s.f21345d3, str);
    }

    @JacocoForceIgnore
    public void applyParallelImageName(CaptureRequest.Builder builder, String str) {
    }

    @JacocoForceIgnore
    public void applyParallelSnapshot(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applyPartialWBMode(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
    }

    @JacocoForceIgnore
    @Deprecated
    public void applyPortraitLighting(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21317Y, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitRepair", type = 2)
    public void applyPortraitRepair(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyPortraitRepair: ", z4), new Object[0]);
        K.d(builder, s.f21359g3, Boolean.valueOf(z4));
    }

    @JacocoForceIgnore
    public void applyPostProcessCropRegion(CaptureRequest.Builder builder, Rect rect) {
    }

    @JacocoForceIgnore
    public void applyPostRawSensitivityBoost(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyPostRawSensitivityBoost: ", i10), new Object[0]);
        K.b(builder, CaptureRequest.CONTROL_POST_RAW_SENSITIVITY_BOOST, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public void applyPresentationDisplay(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyPresentationDisplay ", z4), new Object[0]);
        K.e(builder, s.f21261M2, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureType", type = 2)
    public void applyPureViewEnabled(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyPureViewEnabled : ", z4), new Object[0]);
        K.d(builder, s.f21423r3, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyRawHDR(CaptureRequest.Builder builder, boolean z4) {
        K.d(builder, s.f21395n, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyRemosaicEnabled(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21334b2, Boolean.valueOf(z4));
    }

    @JacocoForceIgnore
    public void applyRemosaicHint(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyRemosaicMode(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21339c2, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportRotationMatrixTag", type = 2)
    public void applyRotationMatrix(CaptureRequest.Builder builder, float[] fArr) {
        Log.v(TAG, "applyRotationMatrix: " + Arrays.toString(fArr));
        K.e(builder, s.f21400n4, fArr);
    }

    @JacocoIgnore(ignore = false, key = "supportSATUltraWideLDCEnable", type = 2)
    public void applySATUltraWideLDC(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applySATUltraWideLDC: ", z4), new Object[0]);
        K.d(builder, s.f21369i1, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    @JacocoForceIgnore
    public void applySatFallback(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoForceIgnore
    public void applySatFallbackDisable(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoIgnore(ignore = false, key = "isSatFusionShotSupported", type = 2)
    public void applySatFusionEnabled(CaptureRequest.Builder builder, boolean z4) {
        K.e(builder, s.f21276P2, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    @JacocoIgnore(ignore = false, key = "isSatFusionShotSupported", type = 2)
    public void applySatFusionType(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21235G3, Integer.valueOf(i10));
    }

    public void applySatIsZooming(CaptureRequest.Builder builder, byte b) {
        Log.d(TAG, C0644w3.i("applySatIsZooming:", b), new Object[0]);
        K.e(builder, s.f21285R1, Byte.valueOf(b));
    }

    @JacocoForceIgnore
    public void applySaturation(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isScreenLightHintSupported", type = 2)
    public void applyScreenLightHint(CaptureRequest.Builder builder, byte b) {
        K.c(builder, s.f21375j1, Byte.valueOf(b), false);
    }

    @JacocoIgnore(ignore = false, key = "isScreenLightLevelSupported", type = 2)
    public void applyScreenLightLevel(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21381k1, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdsrForceOn", type = 2)
    public void applySdsrMode(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applySdsrMode: mode = ", i10), new Object[0]);
        K.e(builder, s.f21313X0, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdsrCapture", type = 2)
    public void applySdsrTriggerMode(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applySdsrTriggerMode: mode = ", i10), new Object[0]);
        K.e(builder, s.f21308W0, Integer.valueOf(i10));
    }

    @JacocoForceIgnore
    public void applySharpness(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportShutterTimestamp", type = 2)
    public void applyShutterTimestamp(CaptureRequest.Builder builder, long j10) {
        K.d(builder, s.f21377j3, Long.valueOf(j10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportQvgaLux", type = 2)
    public void applySingleBokehEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21206B, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public void applySkinColor(CaptureRequest.Builder builder, int i10, int i11) {
        K.c(builder, s.f21251K0, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applySmoothTransition(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applySnapshotReqInfo(CaptureRequest.Builder builder, byte[] bArr) {
        Log.d(TAG, "applySnapshotReqInfo: value = " + bArr, new Object[0]);
        K.d(builder, s.f21371i3, bArr);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSnapShotTorch", type = 2)
    public void applySnapshotTorch(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21202A0, Boolean.valueOf(z4), false);
    }

    @JacocoForceIgnore
    public void applySpecshotMode(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportSprdCaptureMode", type = 2)
    public void applySprdCaptureMode(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21217D0, Integer.valueOf(i10), false);
    }

    public void applyStreetShoot(CaptureRequest.Builder builder, boolean z4) {
        LogK.v(TAG, "applyStreetShoot: " + z4);
        K.e(builder, s.f21301U3, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSunriseTime", type = 0)
    public void applySunriseTimestamp(CaptureRequest.Builder builder, long j10) {
        Log.d(TAG, A.c(j10, "applySunriseTimestamp "), new Object[0]);
        K.e(builder, s.f21383k3, Long.valueOf(j10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSunsetTime", type = 2)
    public void applySunsetTimestamp(CaptureRequest.Builder builder, long j10) {
        Log.d(TAG, A.c(j10, "applySunsetTimestamp "), new Object[0]);
        K.e(builder, s.f21388l3, Long.valueOf(j10));
    }

    @JacocoIgnore(ignore = false, key = "isSuperMoonEnableSupported", type = 2)
    public void applySuperMoonEnable(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21247J1, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperNightBokeh", type = 2)
    public void applySuperNightBokeh(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applySuperNightBokeh: enabled = ", z4), new Object[0]);
        K.c(builder, s.f21441v3, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applySuperNightMfnr(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applySuperNightMfnr ", z4), new Object[0]);
        K.e(builder, s.f21284R0, Boolean.valueOf(z4));
    }

    @JacocoForceIgnore
    public void applySuperNightRawEnabled(CaptureRequest.Builder builder, boolean z4) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperNight", type = 2)
    public void applySuperNightScene(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21279Q0, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 2)
    public void applySuperResolution(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21433u, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applySuperResolutionHdsrEvArray(CaptureRequest.Builder builder, int[] iArr) {
        K.e(builder, s.f21447x, iArr);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSwMfnr", type = 2)
    public void applySwMfnrEnable(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applySwMfnrEnable: ", z4), new Object[0]);
        K.e(builder, s.f21201A, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public void applyTargetAperture(CaptureRequest.Builder builder, float f10) {
        Log.d(TAG, S.e(f10, "applyTargetAperture:"), new Object[0]);
        K.e(builder, s.f21282Q3, Float.valueOf(f10));
    }

    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public void applyTargetApertureLock(CaptureRequest.Builder builder, byte b) {
        K.e(builder, s.f21292S3, Byte.valueOf(b));
    }

    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public void applyTargetApertureMode(CaptureRequest.Builder builder, byte b) {
        Log.d(TAG, C0644w3.i("applyTargetApertureMode:", b), new Object[0]);
        K.e(builder, s.f21287R3, Byte.valueOf(b));
    }

    @JacocoIgnore(ignore = false, key = "isSupportExposureModeAdjust", type = 2)
    public void applyTargetExposureMode(CaptureRequest.Builder builder, byte b) {
        K.e(builder, s.f21297T3, Byte.valueOf(b));
    }

    @JacocoIgnore(ignore = false, key = "isSupportTargetZoom", type = 2)
    public void applyTargetZoom(CaptureRequest.Builder builder, float f10) {
        Log.d(TAG, S.e(f10, "applyTargetZoom:"), new Object[0]);
        K.c(builder, s.f21214C2, Float.valueOf(f10), false);
    }

    @JacocoForceIgnore
    public void applyTeleFallbackDisable(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyTeleFallback: ", z4), new Object[0]);
        K.e(builder, s.f21272O3, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isSupportThermalLevel", type = 2)
    public void applyThermalLevel(CaptureRequest.Builder builder, int i10) {
        K.d(builder, s.x2, Integer.valueOf(i10));
    }

    @JacocoIgnore(ignore = false, key = "isDefinedThirdPartSnapshot", type = 2)
    public void applyThirdPartSnapshot(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyThirdPartSnapshot: ", z4), new Object[0]);
        K.d(builder, s.f21277P3, Byte.valueOf(z4 ? (byte) 1 : (byte) 0));
    }

    @JacocoForceIgnore
    public void applyTimeLapseValue(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyTimeLapseValue: timeLapseValue = ", i10), new Object[0]);
        K.e(builder, s.f21442w, Integer.valueOf(i10));
    }

    public void applyTorchTimeBeforeShot(CaptureRequest.Builder builder, long j10) {
        Log.d(TAG, A.c(j10, "applyTorchTimeBeforeShot: "), new Object[0]);
        K.e(builder, s.f21256L2, Integer.valueOf((int) j10));
    }

    public void applyTrackFocusZoom(CaptureRequest.Builder builder, float f10) {
        K.e(builder, s.f21325Z3, Float.valueOf(f10));
    }

    @JacocoForceIgnore
    public void applyTuningMode(CaptureRequest.Builder builder, byte b) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraWideLDC", type = 2)
    public void applyUltraWideLDC(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyUltraWideLDC: ", z4), new Object[0]);
        K.c(builder, s.f21363h1, Byte.valueOf(z4 ? (byte) 1 : (byte) 0), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportUserZoom", type = 2)
    public void applyUserZoom(CaptureRequest.Builder builder, float f10) {
        K.c(builder, s.f21219D2, Float.valueOf(f10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehLevelBack", type = 2)
    public void applyVideoBokehBackLevel(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyVideoBokehBackLevel ", i10), new Object[0]);
        K.c(builder, s.L, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyVideoBokehColorRetentionBack(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoForceIgnore
    public void applyVideoBokehColorRetentionFront(CaptureRequest.Builder builder, int i10) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehLevelFront", type = 2)
    public void applyVideoBokehFrontLevel(CaptureRequest.Builder builder, float f10) {
        Log.d(TAG, S.e(f10, "applyVideoBokehFrontLevel "), new Object[0]);
        K.c(builder, s.f21258M, Float.valueOf(f10), false);
    }

    @JacocoIgnore(ignore = false, key = "supportVideoCloudFilter", type = 0)
    public void applyVideoCloudFilterState(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyVideoCloudFilterState ", z4), new Object[0]);
        K.c(builder, s.f21268O, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportColorRetentionBackRequestTag", type = 2)
    public void applyVideoFilterColorRetentionBack(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21278Q, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportColorRetentionFrontRequestTag", type = 2)
    public void applyVideoFilterColorRetentionFront(CaptureRequest.Builder builder, boolean z4) {
        K.c(builder, s.f21283R, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoFilterRequestTag", type = 2)
    public void applyVideoFilterId(CaptureRequest.Builder builder, int i10) {
        Log.d(TAG, C0644w3.i("applyVideoFilterId ", i10), new Object[0]);
        K.c(builder, s.f21263N, Integer.valueOf(i10), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoFilterIntensity", type = 2)
    public void applyVideoFilterIntensity(CaptureRequest.Builder builder, int i10) {
        K.c(builder, s.f21288S, Integer.valueOf(i10), false);
    }

    @JacocoForceIgnore
    public void applyVideoStreamState(CaptureRequest.Builder builder, boolean z4) {
    }

    public void applyZsl(CaptureRequest.Builder builder, boolean z4) {
        K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void applyZslHdrEnabled(CaptureRequest.Builder builder, boolean z4) {
        Log.d(TAG, O.b("applyZslHdrEnabled: enabled = ", z4), new Object[0]);
        K.d(builder, s.f21365h3, Integer.valueOf(z4 ? 1 : 0));
    }

    @JacocoForceIgnore
    public void copyAiSceneFromCaptureResultToRequest(CaptureResult captureResult, CaptureRequest.Builder builder) {
    }

    @JacocoForceIgnore
    public void copyFpcDataFromCaptureResultToRequest(CaptureResult captureResult, CaptureRequest.Builder builder) {
    }

    @JacocoForceIgnore
    public J<CameraCharacteristics.Key<StreamConfiguration[]>> getDefaultSteamConfigurationsTag() {
        return null;
    }

    @JacocoForceIgnore
    public void updateLiteGalleryStatus(CaptureRequest.Builder builder, int i10) {
        K.e(builder, s.f21418q4, Integer.valueOf(i10));
    }
}
