package V3;

import S3.g;
import android.graphics.SurfaceTexture;
import android.view.View;
import androidx.annotation.StringRes;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface c1 extends InterfaceC1085n0, S3.a {
    @Deprecated
    static c1 a() {
        return (c1) g.a.f8386a.c(c1.class);
    }

    static Optional<c1> impl() {
        return g.a.f8386a.d(c1.class);
    }

    void alert960FpsDirectOverheatHint(int i10);

    void alertAiAudioBGHint(int i10, @StringRes int i11);

    void alertAiAudioMutexToastIfNeed(@StringRes int i10);

    void alertAiAudioSingleBGHint(int i10, @StringRes int i11);

    void alertAiAudioSingleDescTip(String str, int i10, @StringRes int i11);

    void alertAiDetectTipHint(int i10, @StringRes int i11, long j10);

    void alertAiDetectTipHint(int i10, String str, long j10);

    void alertAiEnhancedVideoHint(int i10, @StringRes int i11);

    void alertAmbientLightTip(boolean z4);

    void alertAudioZoomIndicator(boolean z4);

    void alertAutoHibernationDescTip(String str, int i10, @StringRes int i11, long j10);

    void alertCastVideoHint(int i10, @StringRes int i11);

    void alertDualVideoHint(int i10, @StringRes int i11);

    void alertESPFeatureTip(boolean z4);

    void alertFaceDetect(boolean z4, @StringRes int i10);

    void alertFastmotionIndicator(int i10, String str, String str2, String str3, boolean z4);

    void alertFlash(int i10, String str, boolean z4);

    void alertFlashFrontAdjustLayoutClear();

    boolean alertFlashFrontAdjustLayoutIsShow();

    void alertFlashFrontAdjustSwitchLayout(boolean z4, boolean z7);

    void alertFocusViewDescTip(String str, int i10, @StringRes int i11, long j10);

    void alertFriendDisplayDeviceNameTip(String str, int i10, String str2, boolean z4);

    void alertHDR(int i10, boolean z4, boolean z7);

    void alertLiveShotHint(int i10, @StringRes int i11);

    void alertMacroModeHint(int i10, @StringRes int i11);

    void alertMotionDetectionTip(int i10, int i11);

    void alertMusicClose(boolean z4);

    void alertPanoramaApertureTipHint(int i10, String str, long j10);

    void alertParameterDescriptionTip(int i10);

    void alertParameterResetTip(boolean z4, int i10, @StringRes int i11);

    void alertPortraitNearRangeTip(int i10);

    void alertProColourHint(int i10, @StringRes int i11);

    void alertQVGASubtitleHint(int i10, @StringRes int i11);

    void alertRecommendDescTip(String str, int i10, @StringRes int i11);

    void alertRecommendDescTip(String str, int i10, @StringRes int i11, long j10);

    void alertRecommendDescTip(String str, int i10, String str2);

    void alertRecommendDescTip(String str, int i10, String str2, long j10);

    void alertRecommendModeSwitchTipHint(int i10, String str, long j10);

    void alertRecommendTipHint(int i10, @StringRes int i11, long j10);

    void alertRecommendTipHint(int i10, String str, long j10);

    void alertSlideSwitchLayout(boolean z4, int i10);

    boolean alertSlowMotionDisableRecordTip(int i10);

    void alertSmartCompositionTip(int i10, @StringRes int i11);

    void alertSubtitleHint(int i10, @StringRes int i11);

    void alertSuperNightSeTip(int i10);

    void alertSwitchTip(String str, int i10, @StringRes int i11);

    void alertSwitchTip(String str, int i10, int i11, String str2, long j10);

    void alertSwitchTip(String str, int i10, String str2);

    void alertTimerBurstHint(int i10, @StringRes int i11);

    void alertTopBarOperationTip(String str, int i10, @StringRes int i11);

    void alertTopBarOperationTip(String str, int i10, CharSequence charSequence);

    void alertTopHint(int i10, @StringRes int i11);

    void alertTopHint(int i10, @StringRes int i11, long j10);

    void alertTopMasterMusicHint(int i10, boolean z4);

    void alertTopTip(boolean z4, @StringRes int i10, int i11);

    void alertUltraPixelTip(int i10);

    void alertUltraRawLongExpCaptureTip(int i10);

    void alertUpdateValue(int i10, @StringRes int i11, String str);

    void alertVideoLowBatteryHint(int i10);

    void alertVideoOverheatHint(int i10);

    void alertVideoUltraClear(int i10, @StringRes int i11);

    void alertVideoUltraClear(int i10, String str);

    void checkLutTopAlert(int i10);

    void clearTopAlertView();

    void clearVideoUltraClear();

    void clearZoomAlertStatus();

    void clearZoomAlertStatusWithoutAnim();

    int getComputeMode();

    SurfaceTexture getMishotTopSurface();

    InterfaceC1067e0 getVideoTag();

    String getVideoTagContent();

    void handleProVideoRecordingSimple(boolean z4);

    void hideAlert();

    void hideRecommendDescTip(String str);

    void hideSwitchTip();

    void initLandscapeTopTipLayout(View view, int i10, int i11);

    boolean isCurrentRecommendTipText(@StringRes int i10);

    boolean isHDRShowing();

    boolean isShow();

    boolean isShowBacklightSelector();

    boolean isTopAlertShowing();

    boolean isZoomTipShowing();

    void reConfigTipOfMusicHint(boolean z4);

    void reInitAlert(boolean z4);

    void refreshHistogramStatsView();

    void setAlertAnim(boolean z4);

    void setCalculateTime(int i10);

    void setMishotLeftTipsVisibility(boolean z4);

    void setMishotTopRightVisibility(boolean z4);

    void setRecordingTimeState(int i10);

    void setRecordingTimeState(int i10, boolean z4);

    void setShow(boolean z4);

    void setVolumeValue(float[] fArr);

    void updateAudioMapUI();

    void updateEndGravityTip(boolean z4);

    void updateFastmotionProRecordingTime(String str, String str2);

    void updateHistogramStatsData(int[] iArr);

    void updateHistogramUI();

    void updateProVideoRecordingSimpleView(boolean z4);

    void updateRecordingTime(String str);

    void updateRecordingTimeStyle(boolean z4);

    void updateTopAlertLayout();
}
