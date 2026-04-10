package com.android.camera.features.mode.street;

import A.C0535a3;
import A.C0589l2;
import A.C0611q;
import A.C0624s3;
import A.C0644w3;
import A.E0;
import A.H2;
import A.K;
import A.N2;
import A.O;
import A.P0;
import A.RunnableC0567h0;
import A.S3;
import A.U3;
import A3.C0741x1;
import A3.F;
import A3.H;
import C3.C0784l;
import C3.U;
import C3.y0;
import Ge.a;
import L3.l;
import N5.A;
import P5.AbstractC0984a;
import P5.B;
import P5.C0998h;
import P5.C1006l;
import P5.G;
import P5.N;
import V1.x;
import V3.InterfaceC1072h;
import V3.InterfaceC1094s0;
import V3.O0;
import V3.W0;
import V3.a1;
import V3.i1;
import Wb.f;
import X.j;
import Xb.C1116f;
import android.content.Intent;
import android.graphics.Point;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import b0.C1289b0;
import b0.C1311m0;
import b0.C1324t0;
import b0.C1334y0;
import b0.H0;
import b0.J0;
import b0.N0;
import b0.Q;
import b0.S;
import b0.V;
import ca.d;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2308j;
import f0.C2311m;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.function.Consumer;
import l4.C;
import o5.C3090f;
import s3.C3305a;
import s4.i;
import t3.C3364a;
import v3.C3461e;
import v9.C3497a;
import v9.g;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class StreetModule extends Camera2Module {
    private int mAdditionDelay;
    private long mFirstFrameTimeMillis;
    private boolean mIsRawOn;
    private boolean mIsUltraRawOn;
    private String mLunchSource;
    protected String TAG = "StreetModule";
    private boolean mDisableNextShutterSound = false;
    Runnable mDelayCaptureRunnable = new S3(this, 22);
    protected Runnable mCaptureRunnable = new RunnableC0567h0(this, 19);

    public class a extends C3461e {
        public a(StreetModule streetModule) {
            super(streetModule);
        }

        @Override // V3.InterfaceC1088p
        public final boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
            C2311m c2311m = (C2311m) Z.a.i().v(C2311m.class);
            StreetModule streetModule = StreetModule.this;
            if (c2311m.isSwitchOn(streetModule.getModuleIndex())) {
                return false;
            }
            if (!Z.a.i().f21937G) {
                return true;
            }
            Log.d(streetModule.TAG, "batteryEmergencyDisableBurstCapture ", new Object[0]);
            return false;
        }

        @Override // V3.InterfaceC1088p
        @JacocoForceIgnore
        public final void onShutterButtonFocus(boolean z4, int i10) {
            ((Camera2Module) StreetModule.this).mIsCaptureDownScene = false;
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a6()) {
                if (2 == i10 || 5 == i10) {
                    boolean z10 = ((BaseModule) StreetModule.this).mTimerBurst.Ug(140) > 0;
                    if (StreetModule.this.getImageModuleState().f28960z == 0 && !StreetModule.this.isBlockSnap()) {
                        StreetModule streetModule = StreetModule.this;
                        if (((Camera2Module) streetModule).mNightManager.f29081m || v.S()) {
                            Log.d(streetModule.TAG, "could trigger supernight se", new Object[0]);
                        } else if ((!((BaseModule) StreetModule.this).mMutexModePicker.a() || !((Camera2Module) StreetModule.this).mAiSceneMgr.f28944c) && !StreetModule.this.checkMoreFrameCaptureLockAFAE()) {
                            StreetModule streetModule2 = StreetModule.this;
                            if (!streetModule2.mMultiCap.d && !i.s(streetModule2.getModuleIndex()) && !z10 && SessionDescription.SUPPORTED_SDP_VERSION.equals(((Camera2Module) StreetModule.this).mLastFlashMode) && !((C3305a) StreetModule.this.getAppStateMgr()).f28151i) {
                                ((Camera2Module) StreetModule.this).mIsCaptureDownScene = true;
                                Log.i(StreetModule.this.TAG, C0644w3.i("onShutterButtonFocus: ", i10), new Object[0]);
                                StreetModule.this.getImageModuleState().f28960z = System.currentTimeMillis();
                                StreetModule streetModule3 = StreetModule.this;
                                streetModule3.mCaptureButtonStatus = new C3497a(streetModule3.getImageModuleState().f28960z);
                                if (onShutterButtonClick(140)) {
                                    Log.i(StreetModule.this.TAG, "onShutterButtonFocus capture", new Object[0]);
                                    return;
                                } else {
                                    Log.i(StreetModule.this.TAG, "onShutterButtonFocus not capture: reset", new Object[0]);
                                    StreetModule.this.getImageModuleState().f28960z = 0L;
                                    StreetModule.this.mCaptureButtonStatus = null;
                                }
                            }
                        }
                    }
                    Log.i(StreetModule.this.TAG, "onShutterButtonFocus not capture", new Object[0]);
                    if (StreetModule.this.getImageModuleState().f28960z > 0) {
                        Log.e(StreetModule.this.TAG, "not receive up or cancel yet, twice down", new Object[0]);
                        StreetModule streetModule4 = StreetModule.this;
                        streetModule4.mCaptureButtonStatus.d(streetModule4.getImageModuleState().f28960z);
                        if (StreetModule.this.mCaptureButtonStatus.b() == 1) {
                            StreetModule.this.getImageModuleState().f28960z = 0L;
                            StreetModule streetModule5 = StreetModule.this;
                            streetModule5.mCaptureButtonStatus = null;
                            ((BaseModule) streetModule5).mCameraManager.r().x0(null);
                        }
                    }
                }
            }
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        @JacocoForceIgnore
        public final void onShutterButtonLongClickCancel(boolean z4) {
            m();
            Optional<a1> optionalImpl = a1.impl();
            boolean zIsPresent = optionalImpl.isPresent();
            StreetModule streetModule = StreetModule.this;
            if (!zIsPresent) {
                Log.e(streetModule.TAG, "TimeBurstProtocol is null.", new Object[0]);
                return;
            }
            if (optionalImpl.get().isShooting()) {
                Log.w(streetModule.TAG, "ignore longClickCancel isInTimerBurstShotting", new Object[0]);
                return;
            }
            streetModule.mIsShutterLongClickRecording = false;
            if ((((BaseModule) streetModule).mHandler == null || !((BaseModule) streetModule).mHandler.hasMessages(2)) && !streetModule.mInStartingFocusRecording) {
                streetModule.mMultiCap.c();
                if (((BaseModule) streetModule).mCameraManager.r() != null) {
                    ((BaseModule) streetModule).mCameraManager.N().f6521a.f6648Y1 = true;
                }
                if (z4) {
                    onShutterButtonClick(10);
                    return;
                }
                return;
            }
            streetModule.mInStartingFocusRecording = false;
            ((BaseModule) streetModule).mCameraManager.I0().x0();
            if (((BaseModule) streetModule).mHandler != null) {
                ((BaseModule) streetModule).mHandler.removeMessages(2);
            }
            O0.impl().ifPresent(new P0(29));
            Log.v(streetModule.TAG, "onShutterButtonLongClickCancel, remove start recording task");
            streetModule.enableCameraControls(true);
            if (((BaseModule) streetModule).mCameraManager.x0()) {
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.z3()) {
                    return;
                }
            }
            streetModule.getZoomManager().x2(false);
        }

        @Override // V3.InterfaceC1088p
        @JacocoForceIgnore
        public final boolean onShutterDragging() {
            this.d = false;
            ((BaseModule) StreetModule.this).mCameraManager.X0(false);
            if (StreetModule.this.getImageModuleState().f28960z > 0) {
                Log.d(StreetModule.this.TAG, "onShutterDragging notifyCancel", new Object[0]);
                StreetModule streetModule = StreetModule.this;
                streetModule.mCaptureButtonStatus.c(streetModule.getImageModuleState().f28960z);
                if (StreetModule.this.mCaptureButtonStatus.b() == 1) {
                    Log.d(StreetModule.this.TAG, "onShutterDragging: reset button status", new Object[0]);
                    StreetModule.this.getImageModuleState().f28960z = 0L;
                    StreetModule streetModule2 = StreetModule.this;
                    streetModule2.mCaptureButtonStatus = null;
                    ((BaseModule) streetModule2).mCameraManager.r().x0(null);
                    this.d = true;
                } else {
                    Log.d(StreetModule.this.TAG, "onShutterDragging: button status focusing", new Object[0]);
                }
                if (StreetModule.this.isIgnoreTouchEvent()) {
                    StreetModule.this.enableCameraControls(true);
                }
            } else {
                Log.d(StreetModule.this.TAG, "onShutterDragging: not down capture", new Object[0]);
                if (StreetModule.this.isDoingAction()) {
                    Log.d(StreetModule.this.TAG, "onShutterDragging: doing action", new Object[0]);
                    return false;
                }
            }
            if (((BaseModule) StreetModule.this).mCameraManager.k() != 0 && StreetModule.this.shouldCheckSatFallbackState()) {
                Log.d(StreetModule.this.TAG, "onShutterDragging: sat fallback", new Object[0]);
                return false;
            }
            LogU.i(StreetModule.this.TAG, "onShutterDragging");
            StreetModule.this.mMultiCap.f29058c = true;
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.le(StreetModule.this);
            }
            l.g().m("algo_prepare_capture");
            ((BaseModule) StreetModule.this).mCameraManager.I0().j0();
            return true;
        }
    }

    private float getCropRatio(boolean z4) {
        if (!z4) {
            return 0.0f;
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b();
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (!this.mModuleStateMgr.isPaused()) {
            volumeDoubleClickAndCapture();
        }
        this.mAdditionDelay = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        Log.d(this.TAG, "capture runnable, addition delay: " + this.mAdditionDelay + ", isPaused: " + this.mModuleStateMgr.isPaused(), new Object[0]);
        if (this.mModuleStateMgr.isPaused()) {
            return;
        }
        int i10 = this.mAdditionDelay;
        if (i10 > 0) {
            Bg.l.v(CameraSchedulers.sCameraWorkScheduler, this.mDelayCaptureRunnable, i10);
        } else {
            volumeDoubleClickAndCapture();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCaptureStart$5() {
        Log.d(this.TAG, "play shutter sound", new Object[0]);
        playCameraSound(0);
        animateCapture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCaptureStart$6() {
        this.mCameraManager.N().f6521a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onSATMasterIdChanged$7(C1289b0 c1289b0, W0 w02) {
        String componentValue = c1289b0.getComponentValue(225);
        w02.u4(componentValue);
        w02.Jf(componentValue, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetLaunchSource$4(FragmentActivity fragmentActivity) {
        Log.d(this.TAG, "removeExtra", new Object[0]);
        fragmentActivity.getIntent().removeExtra("com.android.systemui.camera_launch_source");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$streetShootConfig$3(FragmentActivity fragmentActivity) {
        Intent intent = fragmentActivity.getIntent();
        intent.putExtra("android.intent.extra.CAMERA_MODE", "STREET");
        if (C1116f.n(intent)) {
            C1116f.w(intent, true);
        }
    }

    @JacocoForceIgnore
    private void updatePortraitCompare() {
        String strG;
        int i10 = EffectController.q().f12939h;
        C1324t0 c1324t0 = (C1324t0) Z.a.a().v(C1324t0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            c1324t0.getClass();
            strG = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            strG = c1324t0.g(this.mModuleIndex, i10);
        }
        if (Z.a.i().f21936F) {
            EffectController.q().U(Integer.parseInt(strG));
        } else {
            this.mCameraManager.N().v(Integer.parseInt(strG));
        }
    }

    private void updatePortraitNoiseOrDark() {
        String strG;
        int i10 = Integer.parseInt(((Q) Z.a.a().v(Q.class)).getComponentValue(this.mModuleIndex));
        H0 h02 = (H0) Z.a.a().v(H0.class);
        C1334y0 c1334y0 = (C1334y0) Z.a.a().v(C1334y0.class);
        S s9 = (S) Z.a.a().v(S.class);
        boolean z4 = this.mIsUltraRawOn;
        String strG2 = SessionDescription.SUPPORTED_SDP_VERSION;
        if (z4 || this.mIsRawOn) {
            h02.getClass();
            strG = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            strG = h02.g(this.mModuleIndex, i10);
        }
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            c1334y0.getClass();
        } else {
            strG2 = c1334y0.g(this.mModuleIndex, i10);
        }
        EffectController.q().R(Integer.valueOf(s9.g(this.mModuleIndex, i10)).intValue(), Integer.valueOf(strG2).intValue(), Integer.valueOf(strG).intValue(), i10);
    }

    private void updatePortraitStyleFilter() {
        String strG;
        int i10 = Integer.parseInt(((Q) Z.a.a().v(Q.class)).getComponentValue(this.mModuleIndex));
        Log.d(this.TAG, C0644w3.i("updatePortraitStyleFilter: ", i10), new Object[0]);
        H0 h02 = (H0) Z.a.a().v(H0.class);
        C1334y0 c1334y0 = (C1334y0) Z.a.a().v(C1334y0.class);
        S s9 = (S) Z.a.a().v(S.class);
        boolean z4 = this.mIsUltraRawOn;
        String strG2 = SessionDescription.SUPPORTED_SDP_VERSION;
        if (z4 || this.mIsRawOn) {
            h02.getClass();
            strG = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            strG = h02.g(this.mModuleIndex, i10);
        }
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            c1334y0.getClass();
        } else {
            strG2 = c1334y0.g(this.mModuleIndex, i10);
        }
        String strG3 = s9.g(this.mModuleIndex, i10);
        EffectController.q().S(this.mCallback.Cf());
        EffectController.q().R(Integer.parseInt(strG3), Integer.parseInt(strG2), Integer.parseInt(strG), i10);
    }

    private void updatePortraitTemperature() {
        String strG;
        int i10 = EffectController.q().f12939h;
        N0 n02 = (N0) Z.a.a().v(N0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            n02.getClass();
            strG = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            strG = n02.g(this.mModuleIndex, i10);
        }
        this.mCameraManager.N().w(Integer.parseInt(strG));
    }

    private void updatePortraitTexture() {
        String strG;
        int i10 = EffectController.q().f12939h;
        J0 j02 = (J0) Z.a.a().v(J0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            j02.getClass();
            strG = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            strG = j02.g(this.mModuleIndex, i10);
        }
        this.mCameraManager.N().x(Integer.parseInt(strG));
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new y0());
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.W0() != 0) {
            bVar.a(new U());
        }
        if (((C1311m0) Z.a.a().v(C1311m0.class)).f21857d0 && c3593b.e.A() == 2) {
            bVar.a(new C0784l(getApertureManager()));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean canMoveWhenProcessing() {
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, com.android.camera.module.BaseModule, F3.r.b
    public void cancelFocus(boolean z4) {
        if (((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(this.mModuleIndex).equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
            super.cancelFocus(z4);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public void checkIntentAndCapture() {
        Log.d(this.TAG, "checkIntentAndCapture lunchSource: " + this.mLunchSource, new Object[0]);
        resetLaunchSource();
        if ("launch_camera_and_take_photo".equals(this.mLunchSource)) {
            long jE = f.e("camera.street.delay.time", getDelayedTime());
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = this.mFirstFrameTimeMillis;
            if (j10 != 0 && j10 < jCurrentTimeMillis) {
                long j11 = jCurrentTimeMillis - j10;
                jE = j11 < jE ? jE - j11 : 0L;
            }
            String str = this.TAG;
            StringBuilder sbC = C0589l2.c(jE, "checkIntentAndCapture, actual delay time: ", ", and current time(");
            sbC.append(jCurrentTimeMillis);
            sbC.append(") - first frame time(");
            sbC.append(this.mFirstFrameTimeMillis);
            sbC.append(") = ");
            Log.d(str, A.Q.d(jCurrentTimeMillis, this.mFirstFrameTimeMillis, sbC), new Object[0]);
            Bg.l.v(CameraSchedulers.sCameraWorkScheduler, this.mCaptureRunnable, jE);
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean checkShutterCondition() {
        if (isBlockSnap() || isIgnoreTouchEvent()) {
            Log.w(this.TAG, "checkShutterCondition: blockSnap=" + isBlockSnap() + " ignoreTouchEvent=" + isIgnoreTouchEvent(), new Object[0]);
            return false;
        }
        if (isActivityPaused()) {
            Log.d(this.TAG, "checkShutterCondition: activity is paused", new Object[0]);
            return false;
        }
        if (C.q()) {
            Log.w(this.TAG, "checkShutterCondition: low storage", new Object[0]);
            return false;
        }
        if (!com.xiaomi.camera.cta.requester.c.c()) {
            Log.d(this.TAG, "checkShutterCondition: is show first use hint", new Object[0]);
            return false;
        }
        if (isIn3OrMoreSatMode()) {
            Optional<U> map = a4.b.impl().map(new C0611q(14));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) a4.b.impl().map(new H(11)).orElse(bool)).booleanValue()) {
                Log.w(this.TAG, "checkShutterCondition: 3SAT zooming", new Object[0]);
                return false;
            }
        }
        if (this.mLunchSource != null) {
            return true;
        }
        InterfaceC1072h.impl().ifPresent(new i1(7));
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 141) {
            updateCarPanningEnable();
            return true;
        }
        if (i10 == 145) {
            updatePortraitStyleFilter();
            return true;
        }
        switch (i10) {
            case 122:
                updatePortraitCompare();
                return true;
            case 123:
                updatePortraitTemperature();
                return true;
            case 124:
                updatePortraitTexture();
                return true;
            case 125:
            case 126:
                updatePortraitNoiseOrDark();
                return true;
            case 127:
                updateViewFinder();
                return true;
            default:
                return super.consumePreference(i10);
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public void doWhenPreviewSessionSuccess() {
        super.doWhenPreviewSessionSuccess();
        updatePreferenceInWorkThread(j.d);
    }

    @Override // com.android.camera.module.Camera2Module
    public C3461e genCameraAction() {
        return new a(this);
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    public int getCurrentFocusMode() {
        return this.mCameraManager.N().f6521a.f6694j0;
    }

    public int getDelayedTime() {
        return 300;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, F3.r.b
    public int getFocusMode() {
        return C0535a3.q(com.android.camera.data.data.j.k());
    }

    public String getLunchResource() {
        return this.mLunchSource;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new A(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void handlePreviewTouchEvent(boolean z4, Point point) {
        boolean zEquals = ((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(this.mModuleIndex).equals(SessionDescription.SUPPORTED_SDP_VERSION);
        if (zEquals && !v.v(this.mModuleIndex)) {
            this.mCameraManager.I0().onSingleTapUp(point.x, point.y, z4);
        }
        if (isShowCaptureButton() && isSupportTapShoot() && checkShutterCondition()) {
            this.mCameraManager.I0().E0(zEquals ? 4 : 6);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public void handleZslSoundAndAnim(P5.a1 a1Var) {
        if (this.mDisableNextShutterSound) {
            this.mDisableNextShutterSound = false;
        } else {
            super.handleZslSoundAndAnim(a1Var);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isHeicPreferred() {
        return !((C3305a) getAppStateMgr()).f28151i && (this.mParalManager.e || C3593b.P()) && h.w0() && C3593b.C0436b.f29857a.e.b() && C0998h.T0(this.mCameraManager.getCapabilities());
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    @JacocoForceIgnore
    public boolean isPendingMultiCapture() {
        return this.mMultiCap.f29058c;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        if (C0998h.L2(F3.f.T().P())) {
            return false;
        }
        return super.isZoomEnabled();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean needDrawFace() {
        return super.needDrawFace() && ((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(this.mModuleIndex).equals(SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onActive() {
        V v2 = (V) Z.a.a().v(V.class);
        C1289b0 c1289b0 = (C1289b0) Z.a.a().v(C1289b0.class);
        this.mIsUltraRawOn = v2.l(this.mModuleIndex);
        this.mIsRawOn = v2.k(this.mModuleIndex);
        super.onActive();
        G gN = this.mCameraManager.N();
        gN.c().ifPresent(new K(gN, c1289b0.h() && o.b0(225), 1));
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public void onActivityResult(com.android.camera.module.K k10, int i10, int i11, Intent intent) {
        if (i10 != 35896 || intent == null) {
            return;
        }
        Uri data = intent.getData();
        Log.d(this.TAG, N2.d(data, "onActivityResult: uri"), new Object[0]);
        if (data != null) {
            InterfaceC1094s0.impl().ifPresent(new C0741x1(data, 16));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public P9.o onCaptureStart(P9.o oVar, N n5) {
        C3497a c3497a;
        if (TextUtils.equals(this.mLunchSource, "launch_camera_and_take_photo")) {
            this.mLunchSource = null;
        } else {
            P5.W0 w02 = n5.f6805a;
            if (w02 != null && (c3497a = w02.e) != null && !w02.f6857f) {
                c3497a.a(new U3(this, 11), new F(this, 16), d.d);
            } else if (w02 == null || !w02.f6857f) {
                Log.d(this.TAG, "play shutter sound", new Object[0]);
                playCameraSound(0);
                animateCapture();
            }
        }
        return super.onCaptureStart(oVar, n5);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onInactive() {
        this.mLunchSource = null;
        super.onInactive();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            c3090fCf.b(De.d.e);
            c3090fCf.b(De.d.f1970u);
            c3090fCf.b(De.d.f1972x);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        com.android.camera.module.K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.e);
            c3090fCf.g(De.d.f1970u);
            c3090fCf.g(De.d.f1972x);
        }
    }

    @Override // com.android.camera.module.BaseModule, C3.i0.a
    public void onSATMasterIdChanged(int i10) {
        int iA;
        super.onSATMasterIdChanged(i10);
        C1289b0 c1289b0 = (C1289b0) Z.a.a().v(C1289b0.class);
        ((C2308j) Z.a.i().v(C2308j.class)).m(i10);
        c1289b0.getClass();
        int i11 = 1;
        if (i10 != 1) {
            i11 = 3;
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    iA = F3.f.T().x();
                    i11 = 2;
                } else {
                    iA = F3.f.T().s();
                }
            } else {
                iA = F3.f.T().j();
            }
        } else {
            iA = F3.f.T().A();
        }
        if (c1289b0.f11255a != i11) {
            c1289b0.f11255a = i11;
        }
        if (c1289b0.b != iA) {
            c1289b0.b = iA;
            String str = c1289b0.TAG;
            StringBuilder sbG = Mf.f.g(iA, "mCameraId is ", ",mMasterCameraId is ");
            sbG.append(c1289b0.f11255a);
            Log.d(str, sbG.toString(), new Object[0]);
            c1289b0.f11256c = null;
            c1289b0.d = null;
            c1289b0.i();
            W0.impl().ifPresent(new E0(c1289b0, 7));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, F3.r.b
    @JacocoForceIgnore
    public boolean onWaitingFocusFinished() {
        enableCameraControls(true);
        com.android.camera.module.K k10 = this.mCallback;
        if (k10 == null || k10.sc()) {
            Log.w(this.TAG, "onWaitingFocusFinished : Activity already stopped, ignore!", new Object[0]);
            return false;
        }
        if (isBlockSnap() || !this.mModuleStateMgr.w()) {
            return false;
        }
        if (this.mCameraManager.k() != 0 && shouldCheckSatFallbackState() && !isDownCapturing()) {
            this.mCameraManager.X0(true);
            Log.w(this.TAG, "capture check: sat fallback", new Object[0]);
            return false;
        }
        this.mCameraManager.X0(false);
        if (startNormalCapture(this.mModuleStateMgr.t())) {
            return true;
        }
        Log.i(this.TAG, "startNormalCapture failed", new Object[0]);
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    @JacocoForceIgnore
    public void playCameraSound(int i10) {
        com.android.camera.module.K k10 = this.mCallback;
        if (k10 == null || k10.sc() || this.mModuleStateMgr.isPaused()) {
            Log.d(this.TAG, "playCameraSound: return", new Object[0]);
            return;
        }
        if ((i10 == 0 && this.mDisableNextShutterSound) || isNeedMute() || !C0624s3.c()) {
            return;
        }
        Log.d(this.TAG, C0644w3.i("playCameraSound: play ", i10), new Object[0]);
        C0624s3.a().j(i10);
    }

    public void recordFirstFrameActualMillis() {
        if (this.mFirstFrameTimeMillis == 0) {
            this.mFirstFrameTimeMillis = System.currentTimeMillis();
        }
    }

    public void resetLaunchSource() {
        Z.a.f().f21575t = null;
        getActivityOpt().ifPresent(new H2(this, 10));
    }

    public void setAdditionDelay(int i10) {
        if (i10 > this.mAdditionDelay) {
            this.mAdditionDelay = i10;
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setParameter(C3364a c3364a) {
        super.setParameter(c3364a);
        boolean z4 = Z.a.f().i("pref_camera_global_guide_shown_key", -1) == -1;
        this.mLunchSource = z4 ? null : Z.a.f().f21575t;
        Log.d(this.TAG, "onModuleCreated lunchSource: " + this.mLunchSource + " isFirstShow: " + z4, new Object[0]);
        Z.a.f().f21575t = null;
        streetShootConfig();
    }

    public void streetShootConfig() {
        if ("launch_camera_and_take_photo".equals(this.mLunchSource)) {
            getActivityOpt().ifPresent(new V1.v(10));
            com.android.camera.data.data.j.q0(getModuleIndex(), SessionDescription.SUPPORTED_SDP_VERSION);
            updateStreetShootEnable(true);
            enableCameraControls(false);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean supportMultiCaptureByRunningCondition() {
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean supportMultiCaptureByStableCondition() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackModeCustomInfo(g gVar) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_street_";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar.b = gVar2;
        iVar.b(new Q4.a());
        iVar.a(gVar);
        iVar.d();
    }

    @JacocoIgnore(ignore = false, key = "isSupportCarPanningCapture", type = 2)
    public void updateCarPanningEnable() {
        if (((C2311m) Z.a.i().v(C2311m.class)).f21899a) {
            boolean zIsSwitchOn = ((C2311m) Z.a.i().v(C2311m.class)).isSwitchOn(this.mModuleIndex);
            Log.d(this.TAG, O.b("updateCarPanningEnable  = ", zIsSwitchOn), new Object[0]);
            G gN = this.mCameraManager.N();
            gN.getClass();
            Log.d("CameraConfigManager", "setCarPanning " + zIsSwitchOn, new Object[0]);
            P5.H h10 = gN.f6521a;
            h10.getClass();
            Log.d("CameraConfigs", "carPanning: " + zIsSwitchOn, new Object[0]);
            h10.f6736r3 = zIsSwitchOn ? (byte) 1 : (byte) 0;
            gN.c().ifPresent(new C1006l(gN, 0));
            if (zIsSwitchOn) {
                this.mCameraManager.r().s0(true);
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    @Override // com.android.camera.module.Camera2Module
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateMfnr(boolean z4) {
        boolean z7;
        AbstractC0984a abstractC0984aR;
        if (z4) {
            boolean z10 = C3593b.f29847h;
            z7 = C3593b.C0436b.f29857a.e.g7();
        }
        if (this.mCameraManager.r() == null || (abstractC0984aR = this.mCameraManager.r()) == null || abstractC0984aR.Q()) {
            return;
        }
        int iK0 = (!z7 || o.N()) ? -1 : C3593b.C0436b.f29857a.e.k0();
        Log.d(this.TAG, O.b("setMfnr to ", z7), new Object[0]);
        this.mCameraManager.N().O(iK0, z7);
    }

    public void updateStreetShootEnable(boolean z4) {
        this.mCameraManager.N().f6521a.f6568E0 = z4;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public void updateViewFinder() {
        if (C0998h.Q2()) {
            boolean zV = com.android.camera.data.data.j.v();
            final G gN = this.mCameraManager.N();
            final float cropRatio = getCropRatio(zV);
            gN.c().ifPresent(new Consumer() { // from class: P5.C
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                    G g2 = gN;
                    if (abstractC0984a.B() == null) {
                        return;
                    }
                    H h10 = g2.f6521a;
                    float f10 = h10.f6651Z1;
                    float f11 = cropRatio;
                    if (f11 != f10) {
                        h10.f6651Z1 = f11;
                        K.G(abstractC0984a.B(), g2.f6521a);
                    }
                }
            });
        }
    }

    public void volumeDoubleClickAndCapture() {
        Log.d(this.TAG, "volumeClickAndCapture, lunchSource: " + this.mLunchSource, new Object[0]);
        if ("launch_camera_and_take_photo".equals(this.mLunchSource)) {
            this.mLunchSource = null;
            W0.impl().ifPresent(new x(8));
            enableCameraControls(true);
            if (checkShutterCondition()) {
                updateMfnr(false);
                updateStreetShootEnable(true);
                this.mCameraAction.onShutterButtonClick(20);
                updateMfnr(true);
                G gN = this.mCameraManager.N();
                gN.f6521a.f6568E0 = false;
                gN.c().ifPresent(new B(gN, 0));
                this.mCameraManager.r().q0();
            }
        }
    }
}
