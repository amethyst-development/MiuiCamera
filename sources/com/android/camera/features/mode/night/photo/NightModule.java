package com.android.camera.features.mode.night.photo;

import A.C0655z;
import A.N2;
import A.O;
import A3.C0714o0;
import A3.U;
import B3.b;
import C3.C0778f;
import C3.X;
import De.d;
import F3.f;
import Ge.a;
import N5.t;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import V3.O0;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import androidx.annotation.NonNull;
import b0.N;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.GraphDescriptorBean;
import f0.d0;
import f0.t0;
import java.util.Locale;
import java.util.Optional;
import o5.C3090f;
import r9.C3231b;
import w7.C3593b;
import x3.C3618d;

/* JADX INFO: loaded from: classes2.dex */
public class NightModule extends Camera2Module {
    private static final String TAG = "NightModule";

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateEnablePreviewThumbnail$0(K k10) {
        k10.Eg(getEnabledPreviewThumbnail());
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(b bVar) {
        super.appendModuleExternalASD(bVar);
        if (C0998h.N3(this.mCameraManager.getCapabilities())) {
            bVar.a(new C0778f());
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (capabilities == null || (capabilities.S() & 15) != 1) {
            return;
        }
        bVar.a(new X());
    }

    @Override // com.android.camera.module.Camera2Module
    public long calculateTimeout() {
        return 24000L;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean checkDragCondition() {
        return 3 != this.mCameraManager.D() && super.checkDragCondition();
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
    public GraphDescriptorBean getGraphDescriptorBean() {
        int iA = C3231b.a(this.mCameraManager.getActualCameraId());
        if (Z.a.f().Q() || C0998h.a1(this.mCameraManager.getCapabilities()) || (getRawCallbackType() & 40) != 0) {
            return new GraphDescriptorBean(CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT, 1, true, iA);
        }
        if (iA == 0) {
            iA = 513;
        }
        return new GraphDescriptorBean(0, 1, true, iA);
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportRawDomainBasedSuperNight", type = 0)
    public int getRawCallbackType() {
        if (this.mCameraManager.x0() && !C0998h.Y0(this.mCameraManager.getCapabilities())) {
            return 0;
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.L6()) {
            return 0;
        }
        int iG = C3593b.g();
        if (16 != iG || C0998h.a1(this.mCameraManager.getCapabilities())) {
            return iG;
        }
        Log.d(TAG, "mivi raw super night is not enabled in night mode", new Object[0]);
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new t(this);
        }
        return this.mZoomManager;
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
        boolean z7 = !Z.a.i().f21932B && (t0Var == null || !t0Var.g());
        Log.d(TAG, O.b("isNeedDelaySound: isSuperNight=", z7), new Object[0]);
        return z7;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isParallelSessionEnable() {
        int rawCallbackType;
        if (C3593b.P() || !h.h0()) {
            return false;
        }
        if (!Z.a.f().R() && 8 != (rawCallbackType = getRawCallbackType()) && 16 != rawCallbackType) {
            if (!Z.a.f().Q()) {
                return false;
            }
            if (f.d0(this.mCameraManager.getActualCameraId()) && !C3593b.C0436b.f29857a.V()) {
                return false;
            }
            if (f.f0(this.mCameraManager.getActualCameraId()) && !C3593b.C0436b.f29857a.g1()) {
                return false;
            }
        }
        return true;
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

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.J3()) {
            return true;
        }
        if (Z.a.f().R()) {
            return false;
        }
        return super.isZslPreferred();
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean needASD() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.b3() && String.valueOf(h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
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

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) throws Throwable {
        super.onPictureTakenFinished(z4, j10, i10);
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.k2() && Y.a.f10219f.b) {
            this.mScreenHaloBrightnessCb.a();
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
            c3090fCf.b(d.f1963n);
            c3090fCf.b(d.f1954f0);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(d.f1963n);
            c3090fCf.g(d.f1954f0);
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        getModuleCallback().H4().d(O0.class);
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
    public void updateBeauty() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.v3()) {
            if (getModuleState().G() == null) {
                getModuleState().p(new C1497p());
            }
            h.X(getModuleState().G(), this.mCameraManager.getCapabilities(), this.mModuleIndex);
            if (!((N) Z.a.a().v(N.class)).g(this.mModuleIndex) && this.mAiSceneMgr.b == 25 && !((Boolean) Optional.ofNullable(getModuleState()).map(new U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue()) {
                if (((d0) Z.a.i().v(d0.class)).f21813m) {
                    getModuleState().G().f13720a = "i:1";
                }
                Locale locale = Locale.ENGLISH;
                Log.d(TAG, N2.g("Human scene mode detected, auto set beauty level from i:0 to ", getModuleState().G().f13720a), new Object[0]);
            }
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

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateEnablePreviewThumbnail(boolean z4) {
        if (C3593b.P()) {
            setEnabledPreviewThumbnail(false);
        } else {
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.h7() && !isPreviewThumbnailWhenFlash()) {
                setEnabledPreviewThumbnail(false);
            } else if (((t0) Z.a.i().v(t0.class)) != null && C0998h.a1(this.mCameraManager.getCapabilities())) {
                setEnabledPreviewThumbnail(true);
            } else if ((!Z.a.f().P() || c3593b.e.s1()) && !Z.a.i().f21932B) {
                setEnabledPreviewThumbnail(false);
            } else {
                setEnabledPreviewThumbnail(true);
            }
        }
        Optional.ofNullable(this.mCallback).ifPresent(new C0655z(this, 2));
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateMfnr(boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.g7()) {
            super.updateMfnr(z4);
            return;
        }
        if (this.mCameraManager.x0()) {
            super.updateMfnr(z4);
            return;
        }
        if (isUseSwMfnr()) {
            z4 = false;
        }
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null || abstractC0984aR.Q()) {
            return;
        }
        this.mCameraManager.N().O((!z4 || o.N()) ? -1 : c3593b.e.k0(), z4);
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateSuperResolution() {
    }
}
