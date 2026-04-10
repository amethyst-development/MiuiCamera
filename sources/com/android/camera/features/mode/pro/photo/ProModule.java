package com.android.camera.features.mode.pro.photo;

import A.A;
import A.B;
import A.C;
import A.C0535a3;
import A.F;
import A.H2;
import A.N2;
import A.O;
import A.P;
import A.RunnableC0567h0;
import A.RunnableC0621s0;
import A.Z;
import A3.C0737w0;
import A3.H0;
import A3.U;
import Bg.l;
import C3.C0784l;
import C3.C0795x;
import C3.M;
import C3.d0;
import C3.f0;
import F3.f;
import Fe.k;
import Ge.a;
import Ib.g;
import Ib.i;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1006l;
import P5.G;
import P5.H;
import P5.N;
import P5.a1;
import P9.o;
import R3.b;
import R3.c;
import R3.d;
import R3.m;
import V3.InterfaceC1094s0;
import V3.O0;
import V3.c1;
import W0.C1110b;
import W0.x;
import W0.y;
import X.j;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.net.Uri;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import b0.A0;
import b0.C1293d0;
import b0.C1311m0;
import b0.C1317p0;
import b0.C1320r0;
import b0.C1330w0;
import b0.E0;
import b0.K0;
import b0.L0;
import b0.P0;
import b0.R0;
import b0.T0;
import b0.V;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.android.camera.module.L;
import com.android.camera.module.video.h;
import com.android.camera.ui.e0;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.GraphDescriptorBean;
import d6.I;
import d6.J;
import e0.q;
import f0.t0;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import o5.C3090f;
import r9.C3231b;
import s3.C3305a;
import v3.C3452D;
import v3.C3456H;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class ProModule extends Camera2Module {
    private static final String TAG = "ProModule";
    private final h mComputeRenderController = new h();
    private boolean mIsRawOn;
    private boolean mIsUltraRawOn;
    private R3.a mManuallyAutoETManager;
    private b mManuallyAutoFocusManager;
    private c mManuallyAutoISOManager;
    private d mManuallyAutoWbManager;
    public C3456H mPixelManager;
    private E1.d mPreviewPixelsData;
    private boolean mSupportDisableOisInTripodMode;
    private boolean mTripodDetected;

    public class a extends C3452D {
        public a(ProModule proModule) {
            super(proModule);
        }

        @Override // v3.C3452D, fb.c
        public final boolean d() {
            if (ProModule.this.mIsUltraRawOn) {
                return e();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$calculateTimeout$1(A0 a02) {
        q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handledUltraPixelResult$9() {
        this.mPixelManager.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$isZslPreferred$2(A0 a02) {
        q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPictureTakenFinished$8() {
        c1.impl().ifPresent(new C(18));
        keepScreenOnAwhile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareNormalCapture$6() {
        c1.impl().ifPresent(new A(25));
        keepScreenOn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$updateMfnr$3(A0 a02) {
        q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$updateSuperResolution$0(A0 a02) {
        q qVarF = Z.a.f();
        return a02.getComponentValue(qVarF.B(qVarF.f21573r));
    }

    private void trackManualInfo(long j10) {
        boolean zK = L.k();
        String strL = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zK) {
            strL = Z.a.a().l("pref_qc_camera_manual_exposure_value_key", SessionDescription.SUPPORTED_SDP_VERSION);
        }
        i iVar = new i();
        iVar.f3746a = "M_manual_";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new W4.c(this.mModuleIndex, getActualCameraId(), strL, false));
        iVar.a(new W4.a(j10, this.mModuleIndex));
        iVar.d();
    }

    private void updateStyleTemperature() {
        String componentValue;
        C1317p0 c1317p0 = (C1317p0) Z.a.a().v(C1317p0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            c1317p0.getClass();
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            componentValue = c1317p0.getComponentValue(this.mModuleIndex);
        }
        this.mCameraManager.N().w(Integer.parseInt(componentValue));
    }

    private void updateStyleTexture() {
        String componentValue;
        P0 p02 = (P0) Z.a.a().v(P0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            p02.getClass();
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            componentValue = p02.getComponentValue(this.mModuleIndex);
        }
        this.mCameraManager.N().x(Integer.parseInt(componentValue));
    }

    private void updateStyleTone() {
        String componentValue;
        R0 r02 = (R0) Z.a.a().v(R0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            r02.getClass();
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            componentValue = r02.getComponentValue(this.mModuleIndex);
        }
        if (Z.a.i().f21936F) {
            EffectController.q().U(Integer.parseInt(componentValue));
        } else {
            this.mCameraManager.N().v(Integer.parseInt(componentValue));
        }
    }

    private void updateStyleTune() {
        String componentValue;
        C1320r0 c1320r0 = (C1320r0) Z.a.a().v(C1320r0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            c1320r0.getClass();
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            componentValue = c1320r0.getComponentValue(this.mModuleIndex);
        }
        G gN = this.mCameraManager.N();
        int i10 = Integer.parseInt(componentValue);
        gN.getClass();
        Log.v("CameraConfigManager", "setCustomTuneLevel: " + i10);
        H h10 = gN.f6521a;
        if (h10.f6747u0 != i10) {
            h10.f6747u0 = i10;
            gN.c().ifPresent(new C1006l(gN, 3));
        }
    }

    private void updateStyleVibrance() {
        String componentValue;
        int i10;
        T0 t02 = (T0) Z.a.a().v(T0.class);
        if (this.mIsUltraRawOn || this.mIsRawOn) {
            t02.getClass();
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            componentValue = t02.getComponentValue(this.mModuleIndex);
        }
        if (!Z.a.i().f21935E) {
            this.mCameraManager.N().v(Integer.parseInt(componentValue));
            return;
        }
        EffectController effectControllerQ = EffectController.q();
        int i11 = Integer.parseInt(componentValue);
        effectControllerQ.getClass();
        int iB = P0.d.f6465W;
        if (i11 < 0) {
            y yVar = y.d;
            iB = P0.d.b(16, 100);
            i10 = i11 * (-2);
        } else if (i11 > 0) {
            y yVar2 = y.d;
            iB = P0.d.b(16, 101);
            i10 = i11 * 2;
        } else {
            i10 = 0;
        }
        synchronized (effectControllerQ.f12934F) {
            try {
                effectControllerQ.f12938g = iB;
                WeakReference<e0> weakReference = effectControllerQ.f12932D;
                e0 e0Var = weakReference != null ? weakReference.get() : null;
                if (e0Var != null) {
                    effectControllerQ.f12950s = i10;
                    int i12 = 65535 & iB;
                    if (i12 <= -1 || i12 >= y.values().length) {
                        e0Var.i(De.d.f1971w, false);
                    } else {
                        C1110b c1110bB = x.b(y.values()[i12], effectControllerQ.f12944m, effectControllerQ.f12945n, effectControllerQ.f12950s);
                        if (c1110bB != null) {
                            De.d dVar = De.d.f1971w;
                            e0Var.d(dVar, c1110bB.f9473j, Integer.valueOf(c1110bB.f9472i), Integer.valueOf(c1110bB.f9474k), c1110bB.f9475l);
                            e0Var.i(dVar, true);
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.t1()) {
            bVar.a(new M());
        }
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        if (c1311m0.f21860f0) {
            bVar.a(new C0784l(getApertureManager()));
        }
        if (c1311m0.f21857d0) {
            bVar.a(new C0784l(getApertureManager()));
        }
        bVar.a(new d0(getManuallyAutoWbManager()));
        bVar.a(new C3.e0(getManuallyAutoETManager()));
        bVar.a(new f0(getManuallyAutoISOManager()));
        bVar.a(new C0795x());
    }

    @Override // com.android.camera.module.Camera2Module
    public long calculateTimeout() {
        boolean zK = L.k();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zK) {
            str = (String) Z.a.a().t(A0.class).map(new C0737w0(4)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        long jH = Long.parseLong(str) / 1000000;
        if (this.mIsUltraRawOn) {
            jH *= (long) ((V) Z.a.a().v(V.class)).h();
        }
        return jH + BaseModule.CAPTURE_DURATION_THRESHOLD;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean canMoveWhenProcessing() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 121) {
            updateStyleVibrance();
            return true;
        }
        switch (i10) {
            case 105:
                updateStyleTone();
                return true;
            case 106:
                updateStyleTune();
                return true;
            case 107:
                updateStyleTemperature();
                return true;
            case 108:
                updateStyleTexture();
                return true;
            default:
                return super.consumePreference(i10);
        }
    }

    public void destroyComputeRender() {
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            this.mComputeRenderController.a(c3090fCf);
        }
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public void doWhenPreviewSessionSuccess() {
        super.doWhenPreviewSessionSuccess();
        updatePreferenceInWorkThread(j.f9985c);
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public boolean enablePreviewAsThumbnail() {
        if (this.mModuleStateMgr.w() && !com.android.camera.data.data.j.X()) {
            return this.mParalManager.e;
        }
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getAiSceneEnabled() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.b3() && String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            return true;
        }
        return super.getAiSceneEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getCaptureExposureTime() {
        long jH;
        V v2 = (V) Z.a.a().v(V.class);
        boolean zL = v2.l(this.mModuleIndex);
        A0 a02 = (A0) Z.a.a().v(A0.class);
        long j10 = (a02.e ? a02.f11172f : Long.parseLong(a02.getComponentValue(this.mModuleIndex))) / 1000000;
        if (!zL) {
            if (j10 < 250) {
                jH = 5;
            }
            return Math.max(j10, ((t0) Z.a.i().v(t0.class)) == null ? r6.b() : 0L);
        }
        jH = v2.h();
        j10 *= jH;
        return Math.max(j10, ((t0) Z.a.i().v(t0.class)) == null ? r6.b() : 0L);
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
    public long getFixTimeBackCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if ((capabilities.M() & 67553994410557440L) != 0) {
            return ((capabilities.M() & 67553994410557440L) >> 52) * ((long) capabilities.L());
        }
        return 0L;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, F3.r.b
    public int getFocusMode() {
        return C0535a3.q(com.android.camera.data.data.j.k());
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public GraphDescriptorBean getGraphDescriptorBean() {
        return new GraphDescriptorBean(CameraOperationMode.SESSION_OPERATION_MODE_MANUAL, 1, true, C3231b.a(this.mCameraManager.getActualCameraId()));
    }

    @Override // com.android.camera.module.Camera2Module
    public int getJpegRotation() {
        int jpegRotation = super.getJpegRotation();
        if (!this.mCameraManager.N().f6521a.f6549A1) {
            return jpegRotation;
        }
        this.mTimerBurst.Sg(((C3305a) this.mAppStateMgr).f28147c, true);
        return this.mTimerBurst.lg(jpegRotation);
    }

    public R3.a getManuallyAutoETManager() {
        if (this.mManuallyAutoETManager == null) {
            this.mManuallyAutoETManager = new R3.i(this);
        }
        return this.mManuallyAutoETManager;
    }

    public b getManuallyAutoFocusManager() {
        if (this.mManuallyAutoFocusManager == null) {
            this.mManuallyAutoFocusManager = new R3.j(this);
        }
        return this.mManuallyAutoFocusManager;
    }

    public c getManuallyAutoISOManager() {
        if (this.mManuallyAutoISOManager == null) {
            this.mManuallyAutoISOManager = new m(this);
        }
        return this.mManuallyAutoISOManager;
    }

    public d getManuallyAutoWbManager() {
        if (this.mManuallyAutoWbManager == null) {
            this.mManuallyAutoWbManager = new R3.q(this);
        }
        return this.mManuallyAutoWbManager;
    }

    @Override // com.android.camera.module.Camera2Module
    public int getRawCallbackType() {
        return ((V) Z.a.a().v(V.class)).k(167) ? C0998h.D2(this.mCameraManager.getCapabilities()) ? 0 : 1 : com.android.camera.data.data.m.d() ? 16 : 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, fb.InterfaceC2586a
    public C3452D getSuperNightCbImpl() {
        if (this.mSuperNightCbImageImpl == null) {
            this.mSuperNightCbImageImpl = new a(this);
        }
        return this.mSuperNightCbImageImpl;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public boolean getTagSupportModeBackCamera() {
        C0996g capabilities;
        return (com.android.camera.data.data.j.y() || !isZslPreferred() || (capabilities = this.mCameraManager.getCapabilities()) == null || (capabilities.U() & 16384) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.y(this);
        }
        return this.mZoomManager;
    }

    @JacocoForceIgnore
    public void handledUltraPixelResult() {
        if (this.mCameraManager.D() == 3) {
            Log.d(TAG, "waitingUltraPixelResult", new Object[0]);
            this.mPixelManager.d = true;
            return;
        }
        setNeedWaitSaveFinish(false);
        this.mHandler.removeMessages(61);
        K k10 = this.mCallback;
        if (k10 == null || !k10.isActivityPaused()) {
            this.mPixelManager.d = false;
            if (Xb.G.c()) {
                this.mPixelManager.a();
            } else {
                l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0621s0(this, 6));
            }
            E1.d dVar = this.mPreviewPixelsData;
            if (dVar != null) {
                super.onPreviewPixelsRead(dVar.f2103a, dVar.b, dVar.f2104c, dVar.d, dVar.e);
                this.mPreviewPixelsData = null;
            }
        }
    }

    public void initComputeRender() {
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            this.mComputeRenderController.b(c3090fCf, this.mModuleIndex);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, V3.R0
    public boolean isBlockSnap() {
        if (com.android.camera.data.data.j.X()) {
            int reprocessDataSize = getReprocessDataSize();
            boolean z4 = C3593b.f29847h;
            if (reprocessDataSize >= C3593b.C0436b.f29857a.e.J5()) {
                Log.i(TAG, "isBlockSnap: yuv2jpeg slow, need capture slowdown", new Object[0]);
                return true;
            }
        }
        return super.isBlockSnap();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        return true;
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
        boolean zM = ((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex);
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        boolean z7 = (t0Var == null || t0Var.f21962c == null || t0Var.g()) ? false : true;
        StringBuilder sbH = P.h("isNeedDelaySound: isLongExpose=", ", nightData=", zM);
        sbH.append(t0Var == null ? "null" : t0Var.f21962c);
        Log.d(TAG, sbH.toString(), new Object[0]);
        return zM || z7;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isNeedThumbnail(boolean z4, boolean z7) {
        if (this.mIsUltraRawOn && ((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex)) {
            return false;
        }
        return super.isNeedThumbnail(z4, z7);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isParallelSessionEnable() {
        if (C3593b.P() || com.android.camera.data.data.j.Z() || !com.android.camera.data.data.h.h0()) {
            return false;
        }
        boolean zIsSwitchOn = ((V) Z.a.a().v(V.class)).isSwitchOn(getModuleIndex());
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!androidx.concurrent.futures.a.j(c3593b.e.Q5(), Locale.ENGLISH, ":", "PRO") || (zIsSwitchOn && !C0998h.K0(this.mCameraManager.getCapabilities()))) {
            return false;
        }
        if (!f.d0(this.mCameraManager.getActualCameraId()) || c3593b.V()) {
            return !f.f0(this.mCameraManager.getActualCameraId()) || c3593b.g1();
        }
        return false;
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

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isSupportTapShoot() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    public boolean isTripodDetectedOrUnsupported() {
        return this.mTripodDetected || !this.mSupportDisableOisInTripodMode;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        if (!this.mTimerBurst.isShooting()) {
            return super.isZoomEnabled();
        }
        Log.w(TAG, "ignore zoom is In TimerBurst Shooting", new Object[0]);
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        C0996g capabilities;
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.y0() && ((capabilities = this.mCameraManager.getCapabilities()) == null || (capabilities.U() & 16384) == 0 || com.android.camera.data.data.j.y())) {
            return false;
        }
        boolean zK = L.k();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zK) {
            str = (String) Z.a.a().t(A0.class).map(new H0(5)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        boolean z7 = Long.parseLong(str) <= 125000000;
        Log.d(TAG, "isZslPreferred: " + z7 + ", exposureTime: " + str, new Object[0]);
        return z7;
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean needASD() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.b3() && String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionPause() throws Throwable {
        super.onActionPause();
        if (((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex)) {
            this.mCameraManager.L0().ifPresent(new B(22));
        }
        C3456H c3456h = this.mPixelManager;
        if (c3456h == null || c3456h.c()) {
            return;
        }
        this.mPixelManager.b();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onActive() {
        V v2 = (V) Z.a.a().v(V.class);
        this.mIsUltraRawOn = v2.l(this.mModuleIndex);
        this.mIsRawOn = v2.k(this.mModuleIndex);
        super.onActive();
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.f11273f && com.android.camera.data.data.j.X()) {
            Log.d(TAG, "isSupportUltraPixelCaptureDuration: true", new Object[0]);
            this.mPixelManager = new C3456H(this, c1293d0.f11281n);
        }
        getManuallyAutoWbManager().m();
        getManuallyAutoFocusManager().m();
        getManuallyAutoETManager().m();
        getManuallyAutoISOManager().m();
        this.mSupportDisableOisInTripodMode = C0998h.a(this.mCameraManager.getCapabilities());
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public void onActivityResult(K k10, int i10, int i11, Intent intent) {
        if (i10 != 35896 || intent == null) {
            return;
        }
        Uri data = intent.getData();
        Log.d(TAG, N2.d(data, "onActivityResult: uri"), new Object[0]);
        if (data != null) {
            InterfaceC1094s0.impl().ifPresent(new H2(data, 1));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public o onCaptureStart(o oVar, N n5) {
        oVar.f7767g0 = ((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex);
        return super.onCaptureStart(oVar, n5);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onDoubleTap(MotionEvent motionEvent) {
        if (((E0) Z.a.a().v(E0.class)).a()) {
            return super.onDoubleTap(motionEvent);
        }
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        if (uri == null || !((V) Z.a.a().v(V.class)).isSwitchOn(this.mModuleIndex)) {
            return;
        }
        setNeedWaitSaveFinish(false);
        this.mHandler.removeMessages(61);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) throws Throwable {
        super.onPictureTakenFinished(z4, j10, i10);
        boolean zM = ((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex);
        C3456H c3456h = this.mPixelManager;
        if (c3456h != null && c3456h.d) {
            handledUltraPixelResult();
        } else if (zM && this.mIsUltraRawOn) {
            l.u(CameraSchedulers.sMainThreadScheduler, new Z(this, 5));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3312h
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void onPreviewPixelsRead(byte[] bArr, int i10, int i11, De.c cVar, boolean z4) {
        C3456H c3456h = this.mPixelManager;
        if (c3456h == null || (c3456h.c() && !this.mPixelManager.d)) {
            super.onPreviewPixelsRead(bArr, i10, i11, cVar, z4);
        } else {
            this.mPreviewPixelsData = new E1.d(bArr, i10, i11, cVar, z4);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            c3090fCf.b(De.d.f1955g);
            c3090fCf.b(De.d.e);
            c3090fCf.b(De.d.f1963n);
            c3090fCf.b(De.d.f1970u);
            c3090fCf.b(De.d.f1971w);
            this.mComputeRenderController.b(c3090fCf, this.mModuleIndex);
            float[] fArrS = com.android.camera.data.data.h.s(getModuleIndex(), this.mCameraManager.getCapabilities());
            int length = fArrS.length;
            De.d dVar = De.d.f1944Y;
            if (length != 0) {
                c3090fCf.k(dVar, new k(fArrS[0], fArrS[1]));
            } else {
                c3090fCf.k(dVar, null);
            }
            c3090fCf.k(De.d.f1945Z, null);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.f1955g);
            c3090fCf.g(De.d.e);
            c3090fCf.g(De.d.f1963n);
            c3090fCf.g(De.d.f1970u);
            c3090fCf.g(De.d.f1971w);
            this.mComputeRenderController.a(c3090fCf);
            c3090fCf.u(De.d.f1944Y);
            c3090fCf.u(De.d.f1945Z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    @Override // com.android.camera.module.Camera2Module
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        byte[] bArr;
        boolean zM = ((A0) Z.a.a().v(A0.class)).m(this.mModuleIndex);
        if (zM) {
            if (this.mIsUltraRawOn) {
                C0996g capabilities = this.mCameraManager.getCapabilities();
                boolean z4 = P5.L.f6802a;
                if (capabilities != null) {
                    J<CaptureResult.Key<byte[]>> j10 = I.v2;
                    int i10 = (!capabilities.B0(j10.b()) || (bArr = (byte[]) d6.K.j(captureResult, j10, 47806)) == null || bArr.length < 2) ? 0 : ((bArr[1] & 255) << 8) | (bArr[0] & 255);
                    V v2 = (V) Z.a.a().v(V.class);
                    if (i10 < 1) {
                        v2.e = 0;
                    } else {
                        v2.e = i10;
                    }
                }
            }
            O0.impl().ifPresent(new F(22));
        }
        super.prepareNormalCapture(captureResult, aVar);
        if (this.mPixelManager == null || zM) {
            if (zM && this.mIsUltraRawOn) {
                l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0567h0(this, 5));
                return;
            }
            return;
        }
        blockSnapClickUntilSaveFinish(false);
        this.mPixelManager.d();
        e6.y yVar = this.mPixelManager.e;
        if (yVar == null || yVar.b <= 0) {
            return;
        }
        Log.i(TAG, "need playCameraSound for capture audio", new Object[0]);
        playCameraSound(9);
        animateCapture();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean supportAnchorFrameAsThumbnail() {
        if (com.android.camera.data.data.m.d()) {
            return false;
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (((V) Z.a.a().v(V.class)).isSwitchOn(getModuleIndex()) || ((C3305a) getAppStateMgr()).f28151i || !M9.a.a() || !C0998h.t1(capabilities)) {
            return false;
        }
        if ((capabilities == null ? 0 : capabilities.i()) == 0 || this.mCameraManager.x0()) {
            return false;
        }
        return C0998h.A0(0, 201, capabilities);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public boolean supportMTKMFNRAlgo() {
        if (!C0998h.L3(this.mCameraManager.getCapabilities()) || com.android.camera.data.data.j.X()) {
            return C0998h.B3(this.mCameraManager.getCapabilities()) && com.android.camera.data.data.j.X();
        }
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackModeCustomInfo(v9.g gVar) {
        trackManualInfo(gVar.f29235i);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public void updateContrast() {
        int i10;
        if (Z.a.i().f21934D) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.N3()) {
            i10 = Integer.parseInt(((C1330w0) Z.a.a().v(C1330w0.class)).getComponentValue(160));
        } else {
            i10 = Integer.parseInt(C3594c.f29864j ? "5" : "-1");
        }
        this.mCameraManager.N().t(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0008  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // com.android.camera.module.Camera2Module
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateMfnr(boolean z4) {
        boolean zEquals;
        boolean z7;
        boolean zK;
        boolean zEquals2;
        boolean z10;
        AbstractC0984a abstractC0984aR;
        if (!isUseSwMfnr() && z4) {
            boolean z11 = C3593b.f29847h;
            String strL = C3593b.C0436b.f29857a.e.l();
            if (strL == null) {
                zEquals = false;
                z7 = !zEquals && (this.mCameraManager.u() || f.d0(this.mCameraManager.r().f6950a) || f.f0(this.mCameraManager.r().f6950a));
                boolean zShouldDoQCFA = shouldDoQCFA(this.mCameraManager.r().A());
                zK = L.k();
                String str = SessionDescription.SUPPORTED_SDP_VERSION;
                if (zK) {
                    str = (String) Z.a.a().t(A0.class).map(new U(2)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
                }
                if (getRawCallbackType() != 0 || !zShouldDoQCFA) {
                    if (z7) {
                        z10 = Long.parseLong(str) < 250000000;
                    } else {
                        String strL2 = C3593b.C0436b.f29857a.e.l();
                        if (strL2 == null) {
                            zEquals2 = false;
                            if (!zEquals2) {
                            }
                        } else {
                            Locale locale = Locale.ENGLISH;
                            if (strL2.toLowerCase(locale).contains("mfnr")) {
                                String[] strArrSplit = strL2.toLowerCase(locale).split(";");
                                if (strArrSplit.length > 0) {
                                    for (String str2 : strArrSplit) {
                                        String[] strArrSplit2 = str2.toLowerCase(Locale.ENGLISH).split(":");
                                        if (strArrSplit2[0].equals("mfnr")) {
                                            zEquals2 = strArrSplit2[1].equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                                            break;
                                        }
                                    }
                                    zEquals2 = false;
                                    if (!zEquals2) {
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Locale locale2 = Locale.ENGLISH;
                if (strL.toLowerCase(locale2).contains("notelemfnr")) {
                    String[] strArrSplit3 = strL.toLowerCase(locale2).split(";");
                    if (strArrSplit3.length > 0) {
                        for (String str3 : strArrSplit3) {
                            String[] strArrSplit4 = str3.toLowerCase(Locale.ENGLISH).split(":");
                            if (strArrSplit4[0].equals("notelemfnr")) {
                                zEquals = strArrSplit4[1].equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                                break;
                            }
                        }
                        zEquals = false;
                        if (zEquals) {
                            boolean zShouldDoQCFA2 = shouldDoQCFA(this.mCameraManager.r().A());
                            zK = L.k();
                            String str4 = SessionDescription.SUPPORTED_SDP_VERSION;
                            if (zK) {
                            }
                            if (getRawCallbackType() != 0) {
                                if (z7) {
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.mCameraManager.r() == null || (abstractC0984aR = this.mCameraManager.r()) == null || abstractC0984aR.Q()) {
            return;
        }
        int iK0 = (!z10 || com.android.camera.data.data.o.N()) ? -1 : C3593b.C0436b.f29857a.e.k0();
        Log.d(TAG, O.b("setMfnr to ", z10), new Object[0]);
        this.mCameraManager.N().O(iK0, z10);
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateRawCapture() {
        V v2 = (V) Z.a.a().v(V.class);
        if (v2.isSwitchOn(this.mModuleIndex)) {
            setNeedWaitSaveFinish(!C3593b.P());
            long jH = (int) (Long.parseLong(((A0) Z.a.a().v(A0.class)).getComponentValue(this.mModuleIndex)) / 1000000);
            if (v2.l(this.mModuleIndex)) {
                jH *= (long) v2.h();
            }
            this.mHandler.sendEmptyMessageDelayed(61, Math.max(jH, WorkRequest.MIN_BACKOFF_MILLIS));
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public void updateSaturation() {
        if (Z.a.i().f21934D) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        this.mCameraManager.N().T(C3593b.C0436b.f29857a.e.N3() ? Integer.parseInt(((K0) Z.a.a().v(K0.class)).getComponentValue(160)) : Integer.parseInt(Global.getContext().getString(R.string.gb1)));
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public void updateSharpness() {
        if (Z.a.i().f21934D) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        this.mCameraManager.N().U(C3593b.C0436b.f29857a.e.N3() ? Integer.parseInt(((L0) Z.a.a().v(L0.class)).getComponentValue(160)) : C0998h.V(this.mCameraManager.getCapabilities()));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateSuperResolution() {
        boolean zEquals;
        if (checkSuperResolutionValid()) {
            return;
        }
        if (com.android.camera.data.data.j.X() && ((C1293d0) Z.a.a().v(C1293d0.class)).x()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.e4()) {
                Log.d(TAG, "UltraPixel: digital zoom, disable SR", new Object[0]);
                return;
            } else if (c3593b.e.d4()) {
                Log.d(TAG, "UltraPixel: optical zoom, disable SR", new Object[0]);
                return;
            }
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        boolean zK = L.k();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zK) {
            str = (String) Z.a.a().t(A0.class).map(new A3.V(3)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        if (abstractC0984aR != null && getRawCallbackType() == 0) {
            boolean z7 = C3593b.f29847h;
            String strL = C3593b.C0436b.f29857a.e.l();
            if (strL == null) {
                zEquals = false;
                if (zEquals) {
                    C3593b.C0436b.f29857a.U0();
                    if (f.Z(abstractC0984aR.f6950a) && Long.parseLong(str) < 250000000) {
                        this.mCameraManager.N().Y(true);
                        return;
                    }
                }
            } else {
                Locale locale = Locale.ENGLISH;
                if (strL.toLowerCase(locale).contains("telesr")) {
                    String[] strArrSplit = strL.toLowerCase(locale).split(";");
                    if (strArrSplit.length > 0) {
                        for (String str2 : strArrSplit) {
                            String[] strArrSplit2 = str2.toLowerCase(Locale.ENGLISH).split(":");
                            if (strArrSplit2[0].equals("telesr")) {
                                zEquals = strArrSplit2[1].equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                                break;
                            }
                        }
                        zEquals = false;
                        if (zEquals) {
                        }
                    }
                }
            }
        }
        this.mCameraManager.N().Y(false);
    }

    @JacocoIgnore(ignore = false, key = "disableOisForLongExpCaptureInTripodMode", type = 2)
    public void updateTripodState(boolean z4) {
        Log.d(TAG, O.b("updateTripodState : ", z4), new Object[0]);
        this.mTripodDetected = z4;
        A0 a02 = (A0) Z.a.a().v(A0.class);
        Objects.requireNonNull(a02);
        int i10 = this.mModuleIndex;
        if (i10 == 167 && Long.parseLong(a02.getComponentValue(i10)) >= 1000000000) {
            getCameraManager().r0();
        }
    }
}
