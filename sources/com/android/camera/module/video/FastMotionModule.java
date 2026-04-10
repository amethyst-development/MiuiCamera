package com.android.camera.module.video;

import A.C0535a3;
import A.N2;
import A3.C0705l0;
import A3.P0;
import C3.C0784l;
import C3.J;
import C3.d0;
import C3.e0;
import C3.f0;
import Ge.a;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1070g;
import V3.L0;
import V3.c1;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.os.SystemClock;
import android.util.Range;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.C1311m0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.K;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.android.camera.module.loader.base.StartControl;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d6.C2215h;
import defpackage.C0474;
import defpackage.C0491;
import f0.C2297J;
import j3.C2791b;
import java.util.List;
import java.util.function.Consumer;
import s3.C3305a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FastMotionModule extends VideoModule {
    private boolean mFastMotionRecheckRestartModule;
    private float mFocusDistance;
    private R3.a mManuallyAutoETManager;
    private R3.b mManuallyAutoFocusManager;
    private R3.c mManuallyAutoISOManager;
    private R3.d mManuallyAutoWbManager;

    private R3.a getManuallyAutoETManager() {
        if (this.mManuallyAutoETManager == null) {
            this.mManuallyAutoETManager = new R3.i(this);
        }
        return this.mManuallyAutoETManager;
    }

    private R3.b getManuallyAutoFocusManager() {
        if (this.mManuallyAutoFocusManager == null) {
            this.mManuallyAutoFocusManager = new R3.j(this);
        }
        return this.mManuallyAutoFocusManager;
    }

    private R3.c getManuallyAutoISOManager() {
        if (this.mManuallyAutoISOManager == null) {
            this.mManuallyAutoISOManager = new R3.m(this);
        }
        return this.mManuallyAutoISOManager;
    }

    private R3.d getManuallyAutoWbManager() {
        if (this.mManuallyAutoWbManager == null) {
            this.mManuallyAutoWbManager = new R3.q(this);
        }
        return this.mManuallyAutoWbManager;
    }

    private VideoBase.e getTagsListener(VideoBase.e eVar) {
        return new k(0, this, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTagsListener$5(VideoBase.e eVar, List list) {
        if (eVar != null) {
            list.add(new C2791b.a("com.xiaomi.fast_moment", null, C2791b.b(this.mUserRecordSetting.f15722z)));
            eVar.a(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateRecordingTimeUI$1(long j10, String str, L0 l02) {
        l02.tg(Ti.b.e(j10), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateRecordingTimeUI$2(long j10, String str, B b, InterfaceC1070g interfaceC1070g) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.r0()) {
            interfaceC1070g.E5(Ti.b.e(j10), str);
            return;
        }
        interfaceC1070g.E5(Ti.b.e(j10), Ti.b.e(D.k(j10, this.mUserRecordSetting.d(), b.f15707k)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateRecordingTimeUI$3(final long j10, final String str, final B b, c1 c1Var) {
        c1Var.updateFastmotionProRecordingTime(Ti.b.e(j10), str);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            L0.impl().ifPresent(new Consumer() { // from class: com.android.camera.module.video.m
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    FastMotionModule.lambda$updateRecordingTimeUI$1(j10, str, (L0) obj);
                }
            });
        }
        if (((C3305a) this.mAppStateMgr).e) {
            InterfaceC1070g.impl().ifPresent(new Consumer() { // from class: com.android.camera.module.video.n
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    long j11 = j10;
                    String str2 = str;
                    this.f15780a.lambda$updateRecordingTimeUI$2(j11, str2, b, (InterfaceC1070g) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateTimeLapseSpeed$4(String str, AbstractC0984a abstractC0984a) {
        abstractC0984a.S0(Integer.parseInt(str));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(@NonNull B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        if (C0998h.P1(this.mCameraManager.getCapabilities())) {
            bVar.a(new J());
        }
        if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0) {
            bVar.a(new C0784l(getApertureManager()));
        }
        bVar.a(new d0(getManuallyAutoWbManager()));
        bVar.a(new e0(getManuallyAutoETManager()));
        bVar.a(new f0(getManuallyAutoISOManager()));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void applyTags(@NonNull VideoBase.e eVar) {
        super.applyTags(getTagsListener(eVar));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 != 103) {
            return super.consumePreference(i10);
        }
        updateTimeLapseSpeed();
        return true;
    }

    @Override // com.android.camera.module.VideoBase
    @JacocoForceIgnore
    public void doLaterReleaseIfNeed() {
        super.doLaterReleaseIfNeed();
        if (this.mFastMotionRecheckRestartModule) {
            if (this.mCallback.isActivityPaused() && this.mCallback.sc()) {
                return;
            }
            this.mFastMotionRecheckRestartModule = false;
            this.mCallback.ac(StartControl.create(this.mModuleIndex).setViewConfigType(3).setNeedBlurAnimation(true));
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexSrgbDpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.VideoModule
    @NonNull
    public String getEvKey() {
        return "pref_qc_camera_fastmotion_pro_exposure_value_key";
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J, F3.r.b
    public int getFocusMode() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.r0() ? C0535a3.q(com.android.camera.data.data.j.k()) : super.getFocusMode();
    }

    @Override // com.android.camera.module.VideoModule
    @NonNull
    public String getIsoKey() {
        return "pref_qc_fastmotion_pro_camera_iso_key";
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoModule
    @NonNull
    public String getWhiteBalanceKey() {
        return "pref_camera_fastmotion_pro_whitebalance_key_new";
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    @NonNull
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.l(this);
        }
        return this.mZoomManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initializePreferences() {
        boolean z4;
        super.initializePreferences();
        if (Z.a.f().O() && Z.a.f().I()) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.r0()) {
                z4 = true;
            }
        } else {
            z4 = false;
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (!(c0491 instanceof C0474) && ((c3593b.q0() || c3593b.r0()) && Z.a.i().f21933C)) {
            updatePreferenceTrampoline(2);
        }
        if (z4) {
            updatePreferenceTrampoline(X.j.f9985c);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isEnableScreenShot(boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isIgnoreSingleTap() {
        return isRecording();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public boolean isSupportResetTouchAFWhileRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAfGridResults", type = 2)
    public boolean needShowAfGridView(boolean z4) {
        if (isRecording()) {
            return false;
        }
        return super.needShowAfGridView(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        getManuallyAutoWbManager().m();
        getManuallyAutoFocusManager().m();
        getManuallyAutoETManager().m();
        getManuallyAutoISOManager().m();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.VideoModule
    public void restartPreviewSession() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        startPreviewAfterRecord();
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportFastMotionDriftCompensation", type = 2)
    public void setFocusDistance(@Nullable Float f10) {
        if (f10 != null) {
            this.mFocusDistance = f10.floatValue();
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void startCameraSession(boolean z4) {
        startRecordSession();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void startVideoRecording() {
        if (C0998h.P1(this.mCameraManager.getCapabilities())) {
            setVideoFocusMode(0, true);
            Log.v(this.TAG, "setFocusDistance = " + this.mFocusDistance);
            this.mCameraManager.N().H(this.mFocusDistance);
        } else {
            setVideoFocusMode(1, true);
        }
        resumePreview();
        super.startVideoRecording();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.h1();
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernationFirstRecordingTime() {
        u uVar = this.mRecordRuntimeInfo;
        uVar.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis() - uVar.f15798c;
        if (uVar.f15797a) {
            jUptimeMillis = uVar.b;
        }
        InterfaceC1070g.impl().ifPresent(new P0(Ti.b.e(jUptimeMillis), Ti.b.e(D.k(jUptimeMillis, this.mUserRecordSetting.d(), r5.f15707k))));
    }

    @Override // com.android.camera.module.VideoModule
    public void updateExposureTime() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zR0 = c3593b.r0();
        String strL = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zR0) {
            strL = Z.a.a().l("pref_qc_camera_fastmotion_pro_exposuretime_key", SessionDescription.SUPPORTED_SDP_VERSION);
        } else if (c3593b.e.A1()) {
            strL = Z.a.a().l("pref_qc_camera_cinemaster_pro_exposuretime_key", SessionDescription.SUPPORTED_SDP_VERSION);
        }
        this.mCameraManager.r().B0(Long.parseLong(strL));
        if (C3594c.f29863i && c3593b.r0()) {
            updateFpsRange();
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateFpsRange() {
        if (isDeviceAndModuleAlive()) {
            C0996g capabilities = this.mCameraManager.getCapabilities();
            if (capabilities.f7279f0 == null) {
                capabilities.f7279f0 = new Range<>(-1, -1);
                d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21099r1;
                if (capabilities.B0(j10.b())) {
                    int[] iArr = (int[]) d6.K.g(capabilities.d, j10, d6.K.f20871a);
                    if (iArr != null && iArr.length == 2) {
                        capabilities.f7279f0 = new Range<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                    }
                }
            }
            Range<Integer> range = capabilities.f7279f0;
            if (((Integer) range.getUpper()).intValue() == -1) {
                this.mCameraManager.P();
                return;
            }
            Log.d(this.TAG, "updateFpsRange bestRange = " + range, new Object[0]);
            this.mCameraManager.N().J(range);
            this.mCameraManager.N().d0(range);
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateRecordingTimeUI(final B b, final long j10, final String str) {
        c1.impl().ifPresent(new Consumer() { // from class: com.android.camera.module.video.l
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                long j11 = j10;
                String str2 = str;
                this.f15777a.lambda$updateRecordingTimeUI$3(j11, str2, b, (c1) obj);
            }
        });
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    public void updateTimeLapseSpeed() {
        String strL = Z.a.i().l("pref_new_video_time_lapse_frame_interval_key", ((C2297J) Z.a.i().v(C2297J.class)).getDefaultValue(160));
        Log.d(this.TAG, N2.g("updateTimeLapseSpeed fastMotionSpeedStr =  ", strL), new Object[0]);
        this.mCameraManager.L0().ifPresent(new C0705l0(strL, 5));
    }
}
