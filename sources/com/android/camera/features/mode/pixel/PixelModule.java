package com.android.camera.features.mode.pixel;

import A.O1;
import Bg.l;
import De.c;
import E1.d;
import F3.f;
import Ge.a;
import N5.u;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.a1;
import Xb.G;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.C1293d0;
import b0.V;
import com.android.camera.data.data.h;
import com.android.camera.data.data.m;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.GraphDescriptorBean;
import defpackage.C0491;
import e6.y;
import java.util.Locale;
import o5.C3090f;
import r9.C3231b;
import s3.C3305a;
import v3.C3456H;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class PixelModule extends Camera2Module {
    private static final String TAG = "PixelModule";
    public C3456H mPixelManager;
    private d mPreviewPixelsData;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handledUltraPixelResult$0() {
        this.mPixelManager.a();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public boolean enablePreviewAsThumbnail() {
        if (!this.mModuleStateMgr.w()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.P6();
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
        return new GraphDescriptorBean(CameraOperationMode.SESSION_OPERATION_MODE_NORMAL_ULTRA_PIXEL_PHOTOGRAPHY, 1, true, C3231b.a(this.mCameraManager.getActualCameraId()));
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean getMixedQuickShotSupportOfBackCamera() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        return (capabilities == null || (capabilities.U() & 536870912) == 0) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module
    public int getRawCallbackType() {
        return m.d() ? 16 : 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new u(this);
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
            if (G.c()) {
                this.mPixelManager.a();
            } else {
                l.u(CameraSchedulers.sMainThreadScheduler, new O1(this, 3));
            }
            d dVar = this.mPreviewPixelsData;
            if (dVar != null) {
                super.onPreviewPixelsRead(dVar.f2103a, dVar.b, dVar.f2104c, dVar.d, dVar.e);
                this.mPreviewPixelsData = null;
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, V3.R0
    public boolean isBlockSnap() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (h.K() != P0.d.f6479w && abstractC0984aR != null) {
            int iW = abstractC0984aR.w();
            boolean z4 = C3593b.f29847h;
            if (iW >= C3593b.C0436b.f29857a.e.z5()) {
                Log.i(TAG, "isBlockSnap: 50m filter capture, need capture slowdown", new Object[0]);
                return true;
            }
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zP5 = c3593b.e.P5();
        C0491 c0491 = c3593b.e;
        if (zP5 && ImagePoolAdapter.getAllAcquiredImageCount() >= c0491.A5()) {
            Log.d(TAG, "isBlockSnap: HD capture, need capture slowdown", new Object[0]);
            return true;
        }
        if (getReprocessDataSize() < c0491.J5()) {
            return super.isBlockSnap();
        }
        Log.d(TAG, "isBlockSnap: yuv2jpeg slow, need capture slowdown", new Object[0]);
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportPixelHeicImage", type = 0)
    public boolean isHeicPreferred() {
        return (this.mParalManager.e || C3593b.P()) && h.w0() && C3593b.C0436b.f29857a.J0() && C0998h.T0(this.mCameraManager.getCapabilities());
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isParallelSessionEnable() {
        if (C3593b.P() || !h.h0()) {
            return false;
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (androidx.concurrent.futures.a.j(c3593b.e.Q5(), Locale.ENGLISH, ":", "NO_PIXEL")) {
            return false;
        }
        if (this.mCameraManager.r() == null || !f.d0(this.mCameraManager.r().f6950a) || c3593b.V()) {
            return this.mCameraManager.r() == null || !f.f0(this.mCameraManager.r().f6950a) || c3593b.g1();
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

    @Override // com.android.camera.module.BaseModule
    public boolean isSupportSunriseSunset() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        if (isZoomSegmentEnabled()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.e4()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomSegmentEnabled() {
        return (!getImageCameraMgr().g0() || isInCountDown() || ((V) Z.a.a().v(V.class)).isSwitchOn(this.mModuleIndex)) ? false : true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        boolean z4 = C3594c.f29863i;
        if (!z4) {
            return true;
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        return z4 && c3593b.e.T3();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isMfAutoMfnrSupported", type = 0)
    public boolean needMixQuickShot() {
        return this.mCameraAction.s();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionPause() throws Throwable {
        super.onActionPause();
        C3456H c3456h = this.mPixelManager;
        if (c3456h == null || c3456h.c()) {
            return;
        }
        this.mPixelManager.b();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        if (c1293d0.f11273f) {
            Log.d(TAG, "isSupportUltraPixelCaptureDuration: true", new Object[0]);
            this.mPixelManager = new C3456H(this, c1293d0.f11281n);
        }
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
        C3456H c3456h = this.mPixelManager;
        if (c3456h == null || !c3456h.d) {
            return;
        }
        handledUltraPixelResult();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3312h
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void onPreviewPixelsRead(byte[] bArr, int i10, int i11, c cVar, boolean z4) {
        C3456H c3456h = this.mPixelManager;
        if (c3456h == null || (c3456h.c() && !this.mPixelManager.d)) {
            super.onPreviewPixelsRead(bArr, i10, i11, cVar, z4);
        } else {
            this.mPreviewPixelsData = new d(bArr, i10, i11, cVar, z4);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportEffectInPixel", type = 0)
    public void onProcessorJpegFinish() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.g3() || c3593b.e.P5()) {
            return;
        }
        resetStatusToIdle();
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            c3090fCf.b(De.d.f1955g);
            c3090fCf.b(De.d.e);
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
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        super.prepareNormalCapture(captureResult, aVar);
        if (this.mPixelManager != null) {
            blockSnapClickUntilSaveFinish(false);
            this.mPixelManager.d();
            y yVar = this.mPixelManager.e;
            if (yVar == null || yVar.b <= 0) {
                return;
            }
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.o1()) {
                return;
            }
            Log.i(TAG, "need playCameraSound for capture audio", new Object[0]);
            playCameraSound(9);
            animateCapture();
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean supportAnchorFrameAsThumbnail() {
        if (m.d()) {
            return false;
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (((C3305a) getAppStateMgr()).f28151i || !M9.a.a() || !C0998h.t1(capabilities)) {
            return false;
        }
        if ((capabilities == null ? 0 : capabilities.i()) != 0) {
            return C0998h.A0(0, 3, capabilities) || C0998h.A0(0, 4, capabilities);
        }
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.p1();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public boolean supportMTKMFNRAlgo() {
        return C0998h.B3(this.mCameraManager.getCapabilities());
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }
}
