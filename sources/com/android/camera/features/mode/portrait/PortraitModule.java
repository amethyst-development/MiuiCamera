package com.android.camera.features.mode.portrait;

import A.B;
import A.C;
import A.C0;
import A.C0635v;
import A.G;
import A.H;
import A.V0;
import A3.C0714o0;
import A3.C0726s1;
import A3.H0;
import Bg.l;
import C3.C0775c;
import C3.C0778f;
import C3.U;
import C3.b0;
import C3.g0;
import Ge.a;
import N5.w;
import P0.d;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.O;
import P5.a1;
import V3.InterfaceC1064d;
import Wb.f;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.net.Uri;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.data.data.h;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.GraphDescriptorBean;
import d6.C2215h;
import d6.J;
import defpackage.C0491;
import f0.q0;
import f0.t0;
import j6.C2801f;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;
import o5.C3090f;
import r9.C3231b;
import s0.C3290b;
import s3.C3305a;
import s4.i;
import v3.C3452D;
import v3.C3461e;
import v9.C3497a;
import v9.g;
import w7.C3593b;
import x3.C3618d;

/* JADX INFO: loaded from: classes2.dex */
public class PortraitModule extends Camera2Module {
    private static final String TAG = "PortraitModule";

    public class a extends C3461e {
        public a(PortraitModule portraitModule) {
            super(portraitModule);
        }

        @Override // V3.InterfaceC1088p
        public final void onShutterButtonFocus(boolean z4, int i10) {
            ((Camera2Module) PortraitModule.this).mIsCaptureDownScene = false;
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.a6()) {
                if (2 == i10 || 5 == i10) {
                    boolean z10 = ((BaseModule) PortraitModule.this).mTimerBurst.Ug(140) > 0;
                    if (PortraitModule.this.getImageModuleState().f28960z == 0 && !PortraitModule.this.isBlockSnap()) {
                        if (((Camera2Module) PortraitModule.this).mNightManager.f29081m || v.S()) {
                            Log.d(PortraitModule.TAG, "could trigger supernight se", new Object[0]);
                        } else if (!PortraitModule.this.checkMoreFrameCaptureLockAFAE() && !i.s(PortraitModule.this.getModuleIndex()) && !z10 && SessionDescription.SUPPORTED_SDP_VERSION.equals(((Camera2Module) PortraitModule.this).mLastFlashMode) && !((C3305a) PortraitModule.this.getAppStateMgr()).f28151i) {
                            ((Camera2Module) PortraitModule.this).mIsCaptureDownScene = true;
                            Log.i(PortraitModule.TAG, "onShutterButtonFocus: " + i10, new Object[0]);
                            PortraitModule.this.getImageModuleState().f28960z = System.currentTimeMillis();
                            PortraitModule portraitModule = PortraitModule.this;
                            portraitModule.mCaptureButtonStatus = new C3497a(portraitModule.getImageModuleState().f28960z);
                            if (onShutterButtonClick(140)) {
                                Log.i(PortraitModule.TAG, "onShutterButtonFocus capture", new Object[0]);
                                return;
                            } else {
                                Log.i(PortraitModule.TAG, "onShutterButtonFocus not capture: reset", new Object[0]);
                                PortraitModule.this.getImageModuleState().f28960z = 0L;
                                PortraitModule.this.mCaptureButtonStatus = null;
                            }
                        }
                    }
                    Log.i(PortraitModule.TAG, "onShutterButtonFocus not capture", new Object[0]);
                    if (PortraitModule.this.getImageModuleState().f28960z > 0) {
                        Log.e(PortraitModule.TAG, "not receive up or cancel yet, twice down", new Object[0]);
                        PortraitModule portraitModule2 = PortraitModule.this;
                        portraitModule2.mCaptureButtonStatus.d(portraitModule2.getImageModuleState().f28960z);
                        if (PortraitModule.this.mCaptureButtonStatus.b() == 1) {
                            PortraitModule.this.getImageModuleState().f28960z = 0L;
                            PortraitModule portraitModule3 = PortraitModule.this;
                            portraitModule3.mCaptureButtonStatus = null;
                            ((BaseModule) portraitModule3).mCameraManager.r().x0(null);
                        }
                    }
                }
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isMiviBokehSuperNightSupported", type = 2)
    public class b extends C3452D {
        public b(PortraitModule portraitModule) {
            super(portraitModule);
        }

        @Override // v3.C3452D, fb.c
        public final boolean d() {
            PortraitModule portraitModule = PortraitModule.this;
            if (!C0998h.X0(((BaseModule) portraitModule).mCameraManager.getCapabilities())) {
                return false;
            }
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.S2() && ((portraitModule.getModuleState().G() != null && portraitModule.getModuleState().G().f()) || portraitModule.getModuleState().B() != d.f6479w)) {
                return false;
            }
            portraitModule.getModuleState().getClass();
            return e();
        }
    }

    @JacocoIgnore(ignore = false, key = "restrictPortraitCaptureSpeed", type = 0)
    private boolean isImageQueueFull() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.P5()) {
            return ImagePoolAdapter.isHalPoolImageQueueFull(f.e("reserve_imagepool_buffer", 13));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPictureTakenFinished$5() {
        InterfaceC1064d.impl().ifPresent(new C(16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPictureTakenFinished$7() {
        InterfaceC1064d.impl().ifPresent(new H(18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prepareNormalCapture$2() {
        InterfaceC1064d.impl().ifPresent(new B(19));
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new g0());
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.W0() != 0) {
            bVar.a(new U());
        }
        if (C0998h.N3(this.mCameraManager.getCapabilities())) {
            bVar.a(new C0778f());
        }
        if ((this.mCameraManager.x0() || C3290b.Y()) && C0998h.o1(this.mCameraManager.getCapabilities())) {
            bVar.a(new C0775c());
        }
        if (C0998h.w2(this.mCameraManager.getCapabilities())) {
            bVar.a(new b0());
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 19) {
            updateFpsRange();
            return true;
        }
        if (i10 == 98) {
            updateBokehFallBackEnable();
            return true;
        }
        if (i10 == 102) {
            updatePortraitRepairEnable();
            return true;
        }
        if (i10 != 151) {
            return super.consumePreference(i10);
        }
        updateLiteGalleryStatus();
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    public C3461e genCameraAction() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.F6() ? new a(this) : super.genCameraAction();
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getAiSceneEnabled() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.b3() && String.valueOf(h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            return true;
        }
        return super.getAiSceneEnabled();
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public long getFixTimeBackCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (this.mMutexModePicker.a()) {
            if ((capabilities.M() & 1030792151040L) != 0) {
                return ((capabilities.M() & 1030792151040L) >> 36) * ((long) capabilities.L());
            }
            return 0L;
        }
        if (capabilities.l1 == null) {
            capabilities.l1 = Long.valueOf((capabilities.M() & 15) != 0 ? (capabilities.M() & 15) * ((long) capabilities.L()) : 0L);
        }
        return capabilities.l1.longValue();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public long getFixTimeFrontCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if ((capabilities.M() & 240) != 0) {
            return ((capabilities.M() & 240) >> 4) * ((long) capabilities.L());
        }
        return 0L;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public GraphDescriptorBean getGraphDescriptorBean() {
        int actualCameraId;
        return new GraphDescriptorBean(32770, ((this.mCameraManager.l0() && !C3593b.C0436b.f29857a.e.N1()) || (actualCameraId = this.mCameraManager.getActualCameraId()) == F3.f.T().F() || actualCameraId == F3.f.T().l() || isBokehUltraWideBackCamera()) ? 2 : 1, true, C3231b.a(this.mCameraManager.getActualCameraId()));
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getMixedQuickShotSupportOfBackCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        return (capabilities == null || (capabilities.U() & 268435456) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getMixedQuickShotSupportOfFrontCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        return (capabilities == null || (capabilities.U() & 134217728) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module
    public int getRawCallbackType() {
        if (!this.mCameraManager.x0()) {
            return 0;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, fb.InterfaceC2586a
    @JacocoIgnore(ignore = false, key = "isMiviBokehSuperNightSupported", type = 2)
    public C3452D getSuperNightCbImpl() {
        if (this.mSuperNightCbImageImpl == null) {
            this.mSuperNightCbImageImpl = new b(this);
        }
        return this.mSuperNightCbImageImpl;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getTagSupportModeBackCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        return this.mMutexModePicker.a() ? (capabilities == null || (capabilities.U() & 512) == 0) ? false : true : (capabilities == null || (capabilities.U() & 256) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getTagSupportModeFrontCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        return (capabilities == null || (capabilities.U() & 4096) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new w(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, V3.R0
    public boolean isBlockSnap() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zP5 = c3593b.e.P5();
        C0491 c0491 = c3593b.e;
        if (zP5 && ImagePoolAdapter.getAllAcquiredImageCount() >= c0491.A5()) {
            Log.i(TAG, "isBlockSnap: portrait capture, need capture slowdown", new Object[0]);
            return true;
        }
        if (!this.mCameraManager.x0()) {
            c0491.getClass();
        }
        return super.isBlockSnap();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        if (v.Y() || C0998h.A1(this.mCameraManager.getCapabilities()) || h.Q0(getModuleIndex())) {
            return false;
        }
        if (C0998h.v2(this.mCameraManager.getCapabilities()) || C0998h.w1(this.mCameraManager.getCapabilities())) {
            return true;
        }
        return super.isCameraSwitchingDuringZoomingAllowed();
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isCaptureWillCostHugeMemory() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zL1 = c3593b.l1();
        C0491 c0491 = c3593b.e;
        if (zL1 || c0491.j0() == C2801f.b) {
            c0491.getClass();
            boolean zBooleanValue = ((Boolean) Optional.ofNullable(getModuleState()).map(new A3.U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue();
            boolean zL12 = c3593b.l1();
            if (!this.mCameraManager.x0()) {
                if (zL12) {
                    c0491.getClass();
                    if (zBooleanValue) {
                        Log.d(TAG, "isCaptureWillCostHugeMemory: true >>> portrait_studio_light_ai_beauty_watermark_0 ", new Object[0]);
                        return true;
                    }
                } else {
                    getModuleState().getClass();
                }
            }
        }
        return isHugeMemCaptureScene();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isFrontCUPLens", type = 0)
    public boolean isCupCaptureEnabled() {
        if (!this.mCameraManager.x0()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isNeedDelaySound() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.G6()) {
            return false;
        }
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        StringBuilder sb2 = new StringBuilder("isNeedDelaySound: nightData=");
        sb2.append(t0Var == null ? "null" : t0Var.f21962c);
        Log.d(TAG, sb2.toString(), new Object[0]);
        return (t0Var == null || t0Var.f21962c == null || t0Var.g()) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isQuickShotMultiFrameToZsl() {
        boolean z4 = C3593b.f29847h;
        return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "BACK_BOKEH_INTERVAL") ? needMixQuickShot() : super.isQuickShotMultiFrameToZsl();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isQuickShotSupport() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if ((abstractC0984aR != null && abstractC0984aR.s().f6734r1) || this.mMutexModePicker.a()) {
            return false;
        }
        if (this.mCameraManager.x0()) {
            boolean z4 = C3593b.f29847h;
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "FRONT_BOKEH");
        }
        boolean z7 = C3593b.f29847h;
        return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.y1(), Locale.ENGLISH, ":", "BACK_BOKEH");
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isSuperResolutionHDR() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isSupportSunriseSunset() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return C0998h.A1((C0996g) Optional.ofNullable(this.mCameraManager).map(new H0(4)).orElse(null)) || v.Y() || h.R0(this.mModuleIndex);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportEnableHighQualityQuickShotByTag", type = 2)
    public boolean judgeHighQualityQuickShotSupportByFeature() {
        if (this.mCameraManager.x0()) {
            boolean z4 = C3593b.f29847h;
            return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.s1(), Locale.ENGLISH, ":", "FRONT_BOKEH");
        }
        boolean z7 = C3593b.f29847h;
        return androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.s1(), Locale.ENGLISH, ":", "BACK_BOKEH");
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean needASD() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isMfAutoMfnrSupported", type = 0)
    public boolean needMixQuickShot() {
        return this.mCameraAction.s();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.socketController.a();
        this.socketController.d();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        this.socketController.c();
        this.socketController.b();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(final Uri uri, final boolean z4, final String str, final boolean z7) {
        super.onNewUriArrived(uri, z4, str, z7);
        V3.U.impl().ifPresent(new Consumer() { // from class: H1.j
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((V3.U) obj).callRemoteOnCaptureResult(uri, z4, str, z7);
            }
        });
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) throws Throwable {
        super.onPictureTakenFinished(z4, j10, i10);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null || !abstractC0984aR.s().f6593K0.a()) {
            return;
        }
        C3497a captureButtonStatus = getCaptureButtonStatus();
        if (captureButtonStatus != null) {
            captureButtonStatus.a(new C0(2), null, CameraSchedulers.sMainThreadScheduler);
        } else {
            l.u(CameraSchedulers.sMainThreadScheduler, new H1.i(0));
        }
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
            c3090fCf.b(De.d.f1955g);
            c3090fCf.b(De.d.f1957h);
            c3090fCf.b(De.d.f1958i);
            c3090fCf.b(De.d.f1954f0);
            c3090fCf.b(De.d.e);
            c3090fCf.b(De.d.f1963n);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.f1955g);
            c3090fCf.g(De.d.f1957h);
            c3090fCf.g(De.d.f1958i);
            c3090fCf.g(De.d.f1954f0);
            c3090fCf.g(De.d.e);
            c3090fCf.g(De.d.f1963n);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        this.socketController.e();
    }

    @Override // com.android.camera.module.Camera2Module
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        super.prepareNormalCapture(captureResult, aVar);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null || !abstractC0984aR.s().f6593K0.a()) {
            return;
        }
        C3497a captureButtonStatus = getCaptureButtonStatus();
        if (captureButtonStatus != null) {
            captureButtonStatus.a(new V0(1), null, CameraSchedulers.sMainThreadScheduler);
        } else {
            InterfaceC1064d.impl().ifPresent(new G(21));
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean supportAnchorFrameAsThumbnail() {
        return !((C3305a) getAppStateMgr()).f28151i && M9.a.a() && C0998h.t1(this.mCameraManager.getCapabilities());
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean supportEdgeWideLDC() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.p1();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public boolean supportMTKMFNRAlgo() {
        C0996g capabilities;
        if (Z.a.f().K() && (capabilities = this.mCameraManager.getCapabilities()) != null) {
            if (capabilities.f7290g4 == null) {
                J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20993X2;
                if (capabilities.B0(j10.b())) {
                    capabilities.f7290g4 = (Boolean) Optional.ofNullable((Integer) d6.K.g(capabilities.d, j10, 47806)).map(new C0635v(5)).orElse(Boolean.FALSE);
                } else {
                    capabilities.f7290g4 = Boolean.FALSE;
                }
            }
            if (capabilities.f7290g4.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackModeCustomInfo(g gVar) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_portrait_";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar.b = gVar2;
        iVar.b(new Q4.a());
        iVar.a(gVar);
        iVar.d();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.f0()) {
            trackBeautyInfo(gVar.f29230a, this.mCameraManager.x0(), gVar.f29233g, gVar.f29235i);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateBeauty() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.f0()) {
            if (getModuleState().G() == null) {
                getModuleState().p(new C1497p());
            }
            h.X(getModuleState().G(), this.mCameraManager.getCapabilities(), this.mModuleIndex);
            Log.d(TAG, "updateBeauty(): " + getModuleState().G(), new Object[0]);
            this.mCameraManager.N().q(getModuleState().G());
            this.mIsBeautyBodySlimOn = getModuleState().G().b();
            updateFaceAgeAnalyze();
            C3618d c3618d = this.mFaceAnim;
            if (c3618d != null) {
                c3618d.n(getModuleState().G());
            }
        }
    }

    public void updateBokehFallBackEnable() {
        boolean zX0 = this.mCameraManager.x0();
        if (!C0998h.r3(this.mCameraManager.getCapabilities()) || zX0) {
            return;
        }
        int i10 = O.d(zX0, h.o0()) ? Z.a.i().f21955v : (!this.mCameraManager.N().f6521a.c() || Z.a.a().g("pref_ultra_wide_bokeh_enabled", false) || ((q0) Z.a.i().v(q0.class)).k()) ? 0 : 1;
        P5.G gN = this.mCameraManager.N();
        gN.c().ifPresent(new C0726s1(gN, i10, 2));
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateCinematicPhoto() {
        boolean zX = v.x(this.mModuleIndex);
        this.mCameraManager.N().f6521a.f6753v1 = zX;
        if (zX) {
            EffectController effectControllerQ = EffectController.q();
            effectControllerQ.f12942k = true;
            effectControllerQ.E(9);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @JacocoIgnore(ignore = false, key = "isBokehFpsRangeDefined", type = 2)
    public void updateFpsRange() {
        Range<Integer> range;
        int[] iArr;
        if (this.mModuleStateMgr.isDeparted()) {
            Log.d(TAG, "module is departed.", new Object[0]);
            return;
        }
        if (C0998h.w1(this.mCameraManager.getCapabilities())) {
            range = ((f0.b0) Z.a.i().v(f0.b0.class)).f21786a.f29877j;
        } else {
            if (!getCameraManager().x0() && !Z.a.i().g("pref_camera_portrait_mode_key", false)) {
                return;
            }
            C0996g capabilities = this.mCameraManager.getCapabilities();
            if (capabilities == null) {
                range = null;
            } else {
                if (capabilities.f7331l6 == null) {
                    J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20896D1;
                    if (capabilities.B0(j10.b()) && (iArr = (int[]) d6.K.g(capabilities.d, j10, 47806)) != null && iArr.length == 2) {
                        capabilities.f7331l6 = new Range<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                    }
                }
                range = capabilities.f7331l6;
            }
        }
        if (range == null) {
            Log.d(TAG, "updateFpsRange FPS Range NULL!", new Object[0]);
            return;
        }
        Log.d(TAG, "updateFpsRange FPS Range " + range.toString(), new Object[0]);
        getCameraManager().N().J(range);
    }

    @JacocoIgnore(ignore = false, key = "isSupportQvgaLux", type = 2)
    public void updatePortraitSingleBokeh(boolean z4) {
        this.mCameraManager.N().X(z4);
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateSuperResolution() {
    }
}
