package com.android.camera2.compat.theme.custom.mm.top;

import A3.C0690h1;
import L0.C0928u;
import P5.C0998h;
import S3.g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.android.camera.BatteryDetector;
import com.android.camera.R;
import com.android.camera.ThermalDetector;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import j4.C2792a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Consumer;
import s0.C3290b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class TopAlertImp implements V3.c1 {
    private boolean mCaptureNumberAutoHibernationOffset = false;
    private final Resources mResources;
    private Optional<FragmentTopAlert> mTopAlertOpt;

    public TopAlertImp(Context context, @NonNull FragmentTopAlert fragmentTopAlert) {
        this.mTopAlertOpt = Optional.of(fragmentTopAlert);
        this.mResources = context.getApplicationContext().getResources();
    }

    private void alertTopMusicHint(int i10, String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertMusicTip(i10, str);
        }
    }

    public static TopAlertImp create(Context context, @NonNull FragmentTopAlert fragmentTopAlert) {
        return new TopAlertImp(context, fragmentTopAlert);
    }

    private void executeFunction(Consumer<FragmentTopAlert> consumer) {
        this.mTopAlertOpt.filter(new C0928u(3)).ifPresent(consumer);
    }

    private Resources getResources() {
        return this.mResources;
    }

    private FragmentTopAlert getTopAlert() {
        return this.mTopAlertOpt.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$alertAiDetectTipHint$4(int i10, int i11, long j10, FragmentTopAlert fragmentTopAlert) {
        alertAiDetectTipHint(i10, i11 <= 0 ? null : getResources().getString(i11), j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideAlert$5(FragmentTopAlert fragmentTopAlert) {
        if (this.mCaptureNumberAutoHibernationOffset) {
            return;
        }
        fragmentTopAlert.clear(true, false);
        fragmentTopAlert.setShow(false);
    }

    private void reInitAlertAction(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return;
        }
        topAlert.setShow(true);
        reConfigTipOfMusicHint(z4);
        alertUpdateValue(0, 0, null);
        setAlertAnim(z4);
        updateLyingDirectHint(false, true);
        V3.B bA = V3.B.a();
        if (bA != null) {
            V3.e1.impl().ifPresent(new C0690h1(bA, 17));
            bA.jg();
            bA.di();
            bA.C7();
            bA.f2();
            bA.Kf();
            bA.a6();
            bA.Ah(true);
            bA.qc();
            bA.J0();
            bA.Fd(new boolean[0]);
            bA.p8();
            bA.x9();
            bA.q3();
            bA.s4(((f0.d0) Z.a.i().v(f0.d0.class)).G());
            bA.vh();
            bA.Da();
            bA.gb();
            bA.t5();
            bA.id();
            bA.N7();
            bA.O0();
            bA.w8();
        }
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void alert960FpsDirectOverheatHint(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        b0.Y y10 = (b0.Y) Z.a.a().v(b0.Y.class);
        String componentValue = y10.getComponentValue(172);
        ArrayList<String> arrayList = com.android.camera.module.video.y.f15822a;
        boolean z4 = "slow_motion_960_direct".equals(componentValue) || "slow_motion_480_direct".equals(y10.getComponentValue(172));
        if (topAlert == null || !z4) {
            return;
        }
        topAlert.alertRecommendTipHint(i10, getResources().getString(R.string.fyy, 3), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudio(int i10, @StringRes int i11) {
        if (C2792a.g()) {
            i10 = 8;
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertAiAudio(i10, i11, false);
        }
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioBGHint(int i10, int i11) {
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioMutexToastIfNeed(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertAiAudioMutexToastIfNeed(i10);
        }
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioSingleBGHint(int i10, int i11) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioSingleDescTip(String str, int i10, int i11) {
        alertAiAudioSingleDescTip(str, i10, i11, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    @SuppressLint({"ResourceType"})
    public void alertAiDetectTipHint(final int i10, final int i11, final long j10) {
        executeFunction(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.top.m
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i12 = i10;
                int i13 = i11;
                this.f17436a.lambda$alertAiDetectTipHint$4(i12, i13, j10, (FragmentTopAlert) obj);
            }
        });
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public void alertAiEnhancedVideoHint(int i10, int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertAiEnhancedVideoHint(i10, i11);
    }

    @Override // V3.c1
    public void alertAmbientLightTip(boolean z4) {
        alertRecommendDescTip("ambient_lighting_need_flash_on_tip_desc", z4 ? 0 : 8, R.string.f0c);
    }

    @Override // V3.c1
    public void alertAudioZoomIndicator(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertAudioZoomIndicator(z4);
        }
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void alertAutoHibernationDescTip(String str, int i10, int i11, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertRecommendDescTip(str, i10, i11, j10);
        }
        this.mCaptureNumberAutoHibernationOffset = i10 == 0;
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void alertCastVideoHint(int i10, int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertCastVideoHint(i10, i11);
        }
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportDualVideo", type = 0)
    public void alertDualVideoHint(int i10, int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertDualVideoHint(i10, i11, true);
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public void alertESPFeatureTip(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertESPFeatureTip(z4);
        }
    }

    @Override // V3.c1
    public void alertFaceDetect(boolean z4, int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertFaceDetect(z4, i10);
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public void alertFastmotionIndicator(int i10, String str, String str2, String str3, boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertFastmotionIndicator(i10, str, str2, str3, z4);
        }
    }

    @Override // V3.c1
    public void alertFlash(int i10, String str, boolean z4) {
    }

    @Override // V3.c1
    @JacocoForceIgnore
    public void alertFlashFrontAdjustLayoutClear() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertFlashFrontAdjustLayoutClear();
    }

    @Override // V3.c1
    public boolean alertFlashFrontAdjustLayoutIsShow() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return false;
        }
        return topAlert.alertFlashFrontAdjustLayoutIsShow();
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public void alertFlashFrontAdjustSwitchLayout(boolean z4, boolean z7) {
        if (C0998h.T1()) {
            if (z4) {
                V3.B.impl().ifPresent(new a2.d(18));
                return;
            } else {
                g.a.f8386a.d(X3.f.class).ifPresent(new com.android.camera.features.mode.capture.f(16));
                return;
            }
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertSoftlightCapsuleSwitchView(z4, z7);
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public void alertFocusViewDescTip(String str, int i10, int i11, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertFocusViewDescTip(str, i10, i11, j10);
    }

    @Override // V3.c1
    public void alertFriendDisplayDeviceNameTip(String str, int i10, String str2, boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertFriendDisplayDeviceNameTip(str, i10, str2, z4);
    }

    @Override // V3.c1
    public void alertHDR(int i10, boolean z4, boolean z7) {
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public void alertLiveShotHint(int i10, int i11) {
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public void alertMacroModeHint(int i10, int i11) {
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void alertMotionDetectionTip(int i10, int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertMotionDetectionHint(i10, getResources().getString(R.string.fyv));
        }
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public void alertMusicClose(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertMusicClose(z4);
        }
    }

    @Override // V3.c1
    @JacocoForceIgnore
    public void alertPanoramaApertureTipHint(int i10, String str, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertRecommendTipHintDown(i10, str, j10);
    }

    @Override // V3.c1
    public void alertParameterDescriptionTip(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertParameterDescriptionTip(i10, true);
        }
    }

    @Override // V3.c1
    public void alertParameterResetTip(boolean z4, int i10, @StringRes int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertParameterResetTip(z4, i10, i11, getResources().getDimensionPixelSize(R.dimen.dbt) + C3290b.p(0).top, false);
        }
    }

    @Override // V3.c1
    public void alertPortraitNearRangeTip(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return;
        }
        topAlert.alertRecommendTipHintIfAccessible(i10, R.string.g53, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public void alertProColourHint(int i10, int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertProColourHint(i10, i11);
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportQVGA", type = 0)
    public void alertQVGASubtitleHint(int i10, int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertQvgaHint(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    public void alertRecommendDescTip(String str, int i10, int i11) {
        alertRecommendDescTip(str, i10, i11, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // V3.c1
    public void alertRecommendModeSwitchTipHint(int i10, String str, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertRecommendModeSwitchTipHint(i10, str, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    public void alertRecommendTipHint(int i10, String str, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertRecommendTipHint(i10, str, j10);
    }

    @Override // V3.c1
    public void alertSlideSwitchLayout(boolean z4, int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertSlideSwitchLayout(z4, i10);
    }

    @Override // V3.c1
    public boolean alertSlowMotionDisableRecordTip(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        boolean z4 = false;
        boolean z7 = ThermalDetector.a() || ThermalDetector.b.f12739a.b >= 4;
        if (topAlert != null && z7) {
            topAlert.alertRecommendTipHint(i10, getResources().getString(R.string.fyz), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            z4 = true;
        }
        if (topAlert != null) {
            boolean z10 = BatteryDetector.f12065j;
            if (BatteryDetector.a.f12072a.a(20)) {
                topAlert.alertRecommendTipHint(i10, getResources().getString(R.string.fyx), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                return true;
            }
        }
        return z4;
    }

    @Override // V3.c1
    public void alertSmartCompositionTip(final int i10, final int i11) {
        executeFunction(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.top.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((FragmentTopAlert) obj).alertSmartCompositionTip(i10, i11);
            }
        });
    }

    @Override // V3.c1
    public void alertSubtitleHint(int i10, int i11) {
    }

    @Override // V3.c1
    public void alertSuperNightSeTip(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return;
        }
        f0.t0 t0Var = (f0.t0) Z.a.i().v(f0.t0.class);
        if (i10 == 0 && t0Var != null && t0Var.f21965h == 2 && C2797b.d("zh")) {
            topAlert.alertRecommendTipHintIfAccessible(i10, R.string.gow, -1L);
        } else {
            topAlert.alertRecommendTipHintIfAccessible(i10, C3594c.f29859c ? R.string.g2o : R.string.gox, -1L);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    public void alertSwitchTip(String str, int i10, int i11, String str2, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertSwitchTip(str, i10, i11, str2, j10);
    }

    @Override // V3.c1
    public void alertTimerBurstHint(int i10, int i11) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    public void alertTopBarOperationTip(String str, int i10, @StringRes int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertTopBarOperationalTip(str, i10, i11, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    public void alertTopHint(int i10, @StringRes int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertTopHint(i10, i11);
    }

    @Override // V3.c1
    public void alertTopMasterMusicHint(int i10, boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertMasterMusicTip(i10, z4);
        }
    }

    @Override // V3.c1
    @JacocoForceIgnore
    public void alertTopTip(boolean z4, int i10, int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertTopTip(z4, i10, i11);
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportUltraPixelCaptureDuration", type = 2)
    public void alertUltraPixelTip(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return;
        }
        if (i10 == 0) {
            topAlert.alertRecommendTipHint(i10, R.string.gtj, -1L);
        } else {
            topAlert.alertRecommendTipHint(i10, R.string.gtj, -1L);
        }
    }

    @Override // V3.c1
    public void alertUltraRawLongExpCaptureTip(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null) {
            return;
        }
        topAlert.alertRecommendTipHint(i10, R.string.gto, -1L);
    }

    @Override // V3.c1
    public void alertUpdateValue(int i10, @StringRes int i11, String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertUpdateValue(i10, i11, str);
    }

    @Override // V3.c1
    public void alertVideoLowBatteryHint(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertRecommendTipHint(i10, getResources().getString(R.string.gvg), 5000L);
        }
    }

    @Override // V3.c1
    @JacocoForceIgnore
    public void alertVideoOverheatHint(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertRecommendTipHint(i10, getResources().getString(R.string.gvh), 5000L);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    public void alertVideoUltraClear(int i10, @StringRes int i11) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertVideoUltraClear(i10, i11, false);
        }
    }

    @JacocoForceIgnore
    public boolean canProvide() {
        return false;
    }

    @Override // V3.c1
    public void checkLutTopAlert(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.checkLutTopAlert(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public void clearFastmotionValue() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.clearFastmotionTip();
    }

    @Override // V3.c1
    public void clearTopAlertView() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.clear(true, false);
        }
    }

    @Override // V3.c1
    public void clearVideoUltraClear() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.clearVideoUltraClear();
        }
    }

    @Override // V3.c1
    public void clearZoomAlertStatus() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.clearZoomAlertStatus();
        }
    }

    @Override // V3.c1
    public void clearZoomAlertStatusWithoutAnim() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.clearZoomAlertStatusWithoutAnim();
        }
    }

    @JacocoForceIgnore
    public void directHideLyingDirectHint() {
    }

    @Override // V3.c1
    public int getComputeMode() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            return topAlert.getComputeMode();
        }
        return 0;
    }

    @Override // V3.c1
    public SurfaceTexture getMishotTopSurface() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            return topAlert.getOutputSurface();
        }
        return null;
    }

    @Override // V3.c1
    public String getVideoTagContent() {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null ? topAlert.getVideoTagContent() : "";
    }

    @Override // V3.c1
    public void handleProVideoRecordingSimple(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.handleProVideoRecordingSimple(z4);
        }
    }

    @Override // V3.c1
    public void hideAlert() {
        executeFunction(new A.T0(this, 14));
    }

    @Override // V3.c1
    public void hideRecommendDescTip(String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.hideRecommendDescTip(str);
    }

    @Override // V3.c1
    public void hideSwitchTip() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.hideSwitchTip();
    }

    @Override // V3.c1
    public void initLandscapeTopTipLayout(final View view, final int i10, final int i11) {
        executeFunction(new Consumer() { // from class: com.android.camera2.compat.theme.custom.mm.top.o
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((FragmentTopAlert) obj).initLandscapeTopTipLayout(view, i10, i11);
            }
        });
    }

    public boolean isContainAlertRecommendTip(int... iArr) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            return topAlert.isContainAlertRecommendTip(iArr);
        }
        return false;
    }

    @Override // V3.c1
    @JacocoForceIgnore
    public boolean isCurrentRecommendTipText(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        return topAlert != null && isTopAlertShowing() && topAlert.isCurrentRecommendTipText(i10);
    }

    @Override // V3.c1
    public boolean isHDRShowing() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            return topAlert.isHDRShowing();
        }
        return false;
    }

    @Override // V3.c1
    public boolean isShow() {
        if (getTopAlert() != null) {
            return getTopAlert().isShow();
        }
        return false;
    }

    @Override // V3.c1
    public boolean isShowBacklightSelector() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            return topAlert.isShowBacklightSelector();
        }
        return false;
    }

    @Override // V3.c1
    public boolean isTopAlertShowing() {
        return getTopAlert() != null && getTopAlert().isShow();
    }

    @Override // V3.c1
    public boolean isZoomTipShowing() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            return topAlert.isZoomTipShowing();
        }
        return false;
    }

    @Override // V3.c1
    public void reConfigTipOfMusicHint(boolean z4) {
        if (com.android.camera.module.L.f15593a != 183) {
            alertTopMusicHint(8, null);
            return;
        }
        String[] strArrA = com.android.camera.data.data.s.a();
        if (strArrA[1].isEmpty()) {
            return;
        }
        alertTopMusicHint(0, strArrA[1]);
    }

    @Override // V3.c1
    public void reInitAlert(boolean z4) {
        if (Xb.G.c()) {
            reInitAlertAction(z4);
        }
    }

    @Override // V3.c1
    public void refreshHistogramStatsView() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.refreshHistogramStatsView();
    }

    @Override // S3.a
    public void registerProtocol() {
        S3.g gVar = g.a.f8386a;
        V3.c1 c1Var = (V3.c1) gVar.c(V3.c1.class);
        if (c1Var != null) {
            gVar.b(V3.c1.class, c1Var);
        }
        gVar.a(V3.c1.class, this);
    }

    public void resetSlideSwitchIndex() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.resetSlideSwitchIndex();
    }

    @Override // V3.c1
    public void setAlertAnim(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.setAlertAnim(z4);
    }

    @Override // V3.c1
    public void setCalculateTime(int i10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert instanceof FragmentMiShotTopAlert) {
            ((FragmentMiShotTopAlert) topAlert).updateCalculateTime(i10);
        }
    }

    @Override // V3.c1
    public void setMishotLeftTipsVisibility(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !(topAlert instanceof FragmentMiShotTopAlert)) {
            return;
        }
        ((FragmentMiShotTopAlert) topAlert).showMishotLeftTips(z4);
    }

    @Override // V3.c1
    public void setMishotTopRightVisibility(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !(topAlert instanceof FragmentMiShotTopAlert)) {
            return;
        }
        ((FragmentMiShotTopAlert) topAlert).showRightPart(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.c1
    public void setRecordingTimeState(int i10) {
        setRecordingTimeState(i10, false);
    }

    @Override // V3.c1
    public void setShow(boolean z4) {
        if (getTopAlert() != null) {
            getTopAlert().setShow(z4);
        }
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public void setVolumeValue(float[] fArr) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.setAudioMapMoveVolumeValue(fArr);
        }
    }

    @JacocoForceIgnore
    public void showOrHideCineExtraConfigItem(int i10, boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert instanceof FragmentMiShotTopAlert) {
            ((FragmentMiShotTopAlert) topAlert).showOrHideCineExtraConfigItem(i10, z4);
        }
    }

    @Override // S3.a
    public void unRegisterProtocol() {
        g.a.f8386a.b(V3.c1.class, this);
    }

    @Override // V3.c1
    public void updateAudioMapUI() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.updateAudioMapUI();
    }

    @Override // V3.c1
    public void updateEndGravityTip(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.initEndGravityTipLayout(z4);
        }
    }

    @Override // V3.c1
    public void updateFastmotionProRecordingTime(String str, String str2) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateFastmotionProRecordingTime(str, str2);
        }
    }

    @Override // V3.c1
    public void updateHistogramStatsData(int[] iArr) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.updateHistogramStatsData(iArr);
    }

    @Override // V3.c1
    public void updateHistogramUI() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.updateHistogramUI();
    }

    @Override // V3.InterfaceC1085n0
    @JacocoIgnore(ignore = false, key = "supportLyingDirectHint", type = 0)
    public void updateLyingDirectHint(boolean z4, boolean z7) {
        V3.e1 e1VarA = V3.e1.a();
        if (e1VarA == null) {
            return;
        }
        if (!z7) {
            e1VarA.setIsShowTopLyingDirectHint(z4);
        }
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.updateLyingDirectHint(e1VarA.isShowTopLyingDirectHint());
    }

    @Override // V3.c1
    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public void updateProVideoRecordingSimpleView(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateProVideoRecordingSimpleView(z4);
        }
    }

    @Override // V3.c1
    public void updateRecordingTime(String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateRecordingTime(str);
        }
    }

    @Override // V3.c1
    public void updateRecordingTimeStyle(boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.updateRecordingTimeStyle(z4);
        }
    }

    @Override // V3.c1
    public void updateTopAlertLayout() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null && isTopAlertShowing() && topAlert.isAdded()) {
            topAlert.updateTopAlertLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public void alertAiAudioSingleDescTip(String str, int i10, int i11, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertAiAudioSingleDescTip(str, i10, i11, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // V3.c1
    public void alertAiDetectTipHint(int i10, String str, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertRecommendTipHint(i10, str, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // V3.c1
    public void alertRecommendDescTip(String str, int i10, int i11, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertRecommendDescTip(str, i10, i11, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getVideoTag()LV3/e0; */
    @Override // V3.c1
    public com.android.camera.ui.B0 getVideoTag() {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            return topAlert.getVideoTag();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // V3.c1
    public void setRecordingTimeState(int i10, boolean z4) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.setRecordingTimeState(i10, z4);
        } else {
            FragmentTopAlert.setPendingRecordingState(i10);
        }
    }

    @Override // V3.c1
    public void alertVideoUltraClear(int i10, String str) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert != null) {
            topAlert.alertVideoUltraClear(i10, str, false);
        }
    }

    @Override // V3.c1
    public void alertRecommendTipHint(int i10, int i11, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertRecommendTipHint(i10, i11, j10);
    }

    @Override // V3.c1
    public void alertSwitchTip(String str, int i10, String str2) {
        alertSwitchTip(str, i10, 1, str2, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // V3.c1
    public void alertTopBarOperationTip(String str, int i10, CharSequence charSequence) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertTopBarOperationalTip(str, i10, charSequence, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // V3.c1
    public void alertTopHint(int i10, int i11, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertTopHint(i10, i11, j10);
    }

    @Override // V3.c1
    public void alertRecommendDescTip(String str, int i10, String str2) {
        alertRecommendDescTip(str, i10, str2, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // V3.c1
    public void alertSwitchTip(String str, int i10, int i11) {
        alertSwitchTip(str, i10, getResources().getString(i11));
    }

    @Override // V3.c1
    public void alertRecommendDescTip(String str, int i10, String str2, long j10) {
        FragmentTopAlert topAlert = getTopAlert();
        if (topAlert == null || !isTopAlertShowing()) {
            return;
        }
        topAlert.alertRecommendDescTip(str, i10, str2, j10);
    }
}
