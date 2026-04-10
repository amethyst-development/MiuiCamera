package com.android.camera.features.mode.aiwatermark;

import A.C0644w3;
import A.N;
import C3.C0782j;
import G.c;
import Ge.a;
import H.m;
import I.d;
import Ib.i;
import N5.C0952a;
import P5.C0996g;
import P5.C0998h;
import P5.C1012o;
import P5.G;
import P5.H;
import P5.a1;
import Q1.e;
import S3.g;
import V1.A;
import V3.InterfaceC1058a;
import V3.InterfaceC1060b;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.data.data.o;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.xiaomi.camera.basic.Global;
import f0.C2300b;
import java.util.LinkedHashMap;
import java.util.Optional;
import o5.C3090f;
import s3.C3305a;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class AIWaterModule extends Camera2Module {
    private static final String TAG = "AIWaterModule";
    protected m mWatermarkItem;
    private boolean mAIWatermarkEnable = false;
    private G.a mChain = null;
    private d mFullHanlder = null;
    private d mASDHanlder = null;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m f13038a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(m mVar) {
            this.f13038a = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2300b c2300b;
            Optional optionalD = g.a.f8386a.d(InterfaceC1060b.class);
            if (!(optionalD.isPresent() && ((InterfaceC1060b) optionalD.get()).N5()) && (c2300b = (C2300b) Z.a.i().v(C2300b.class)) != null && c2300b.g() && c2300b.e) {
                AIWaterModule.this.updateWatermarkUI(this.f13038a);
            }
        }
    }

    private void findBestWatermarkItem(int i10) {
        m aIWatermarkItem = getAIWatermarkItem(i10);
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new a(aIWatermarkItem));
        }
    }

    private m getAIWatermarkItem(int i10) {
        d dVar;
        if (this.mChain == null) {
            int iA = ec.d.a();
            G.a cVar = iA != 1 ? iA != 2 ? null : new c() : new G.b();
            this.mChain = cVar;
            if (cVar == null) {
                return null;
            }
        }
        if (i10 != 89) {
            if (this.mFullHanlder == null) {
                this.mFullHanlder = this.mChain.b(Global.getContext(), this.mAiSceneMgr.b);
            }
            dVar = this.mFullHanlder;
        } else {
            if (this.mASDHanlder == null) {
                this.mASDHanlder = this.mChain.a(Global.getContext());
            }
            dVar = this.mASDHanlder;
        }
        return dVar.b();
    }

    @JacocoIgnore(ignore = false, key = "supportAIWatermark", type = 0)
    private boolean needActiveASD() {
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        return c2300b.g() && c2300b.e && !this.mCameraManager.x0();
    }

    @JacocoIgnore(ignore = false, key = "supportAIWatermark", type = 0)
    private void updateAIWatermark() {
        boolean zNeedActiveASD = needActiveASD();
        if (this.mAIWatermarkEnable != zNeedActiveASD) {
            this.mAIWatermarkEnable = zNeedActiveASD;
            this.mCameraManager.N().k(this.mAIWatermarkEnable || getAiSceneEnabled());
            if (this.mAIWatermarkEnable) {
                G gN = this.mCameraManager.N();
                H h10 = gN.f6521a;
                if (h10.f6714n1 != 300) {
                    h10.f6714n1 = 300;
                    gN.c().ifPresent(new C1012o(gN, 2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWatermarkUI(m mVar) {
        InterfaceC1058a interfaceC1058aA = InterfaceC1058a.a();
        if (interfaceC1058aA == null || mVar == null) {
            return;
        }
        interfaceC1058aA.Xc(mVar);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        C0782j c0782j = new C0782j();
        c0782j.f1504i = 0L;
        bVar.a(c0782j);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 36) {
            updateAiScene();
            return true;
        }
        if (i10 == 73) {
            updateAIWatermark();
            return true;
        }
        if (i10 != 88 && i10 != 89) {
            return super.consumePreference(i10);
        }
        findBestWatermarkItem(i10);
        return true;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoForceIgnore
    public void consumeWatermarkCoordinate(long j10) {
        m mVar = this.mWatermarkItem;
        if (mVar != null) {
            mVar.f3235n.remove(Long.valueOf(j10));
            m mVar2 = this.mWatermarkItem;
            mVar2.f3236o.remove(Long.valueOf(j10));
        }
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
    public int getJpegRotation() {
        int iEi = ((C3305a) this.mAppStateMgr).f28147c;
        Optional<InterfaceC1058a> optionalImpl = InterfaceC1058a.impl();
        if (optionalImpl.isPresent()) {
            iEi = (720 - optionalImpl.get().ei()) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        }
        return Ag.c.u(this.mCameraManager.G0(), iEi, 90);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module
    public m getWatermarkItem() {
        return this.mWatermarkItem;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new C0952a(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isFrontMirror() {
        if (e.c().d()) {
            return true;
        }
        return this.mCameraManager.x0();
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
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean isMultipleRawHdrSupported() {
        int iC0;
        if (supportMTKHDRReprocess()) {
            return false;
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (capabilities != null) {
            iC0 = C0998h.c0(capabilities);
            Log.d(TAG, C0644w3.i("isMultipleRawHdrSupported: hdrType = ", iC0), new Object[0]);
        } else {
            iC0 = 0;
        }
        return 4 == iC0;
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

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        if (this.mCameraManager.x0()) {
            return false;
        }
        return super.isZoomEnabled();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return true;
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean needASD() {
        return true;
    }

    public void onASDChange(int i10) {
        InterfaceC1060b interfaceC1060bA;
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        boolean zG = c2300b.g();
        boolean z4 = c2300b.e;
        if (zG && z4 && (interfaceC1060bA = InterfaceC1060b.a()) != null) {
            interfaceC1060bA.onASDChange(i10);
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

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        q3.b.j().f(o.Y());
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
            c3090fCf.b(De.d.f1955g);
            c3090fCf.b(De.d.f1954f0);
            c3090fCf.b(De.d.e);
            De.d dVar = De.d.f1959j;
            c3090fCf.b(dVar);
            De.d dVar2 = De.d.f1960k;
            c3090fCf.b(dVar2);
            InterfaceC3314j interfaceC3314j = this.mCameraManager;
            int iG0 = interfaceC3314j != null ? interfaceC3314j.G0() : -1;
            if (iG0 == 1) {
                c3090fCf.i(dVar, false);
                c3090fCf.i(dVar2, false);
            }
            Log.d(TAG, C0644w3.i("onRenderEngineCreate camId:", iG0), new Object[0]);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.f1955g);
            c3090fCf.g(De.d.f1954f0);
            c3090fCf.g(De.d.e);
            c3090fCf.g(De.d.f1959j);
            c3090fCf.g(De.d.f1960k);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void onTiltShiftSwitched(boolean z4) {
        super.onTiltShiftSwitched(z4);
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            String componentValue = ((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160);
            boolean z7 = false;
            c3090fCf.i(De.d.f1959j, "circle".equals(componentValue) && z4);
            if (ComponentRunningTiltValue.TILT_PARALLEL.equals(componentValue) && z4) {
                z7 = true;
            }
            c3090fCf.i(De.d.f1960k, z7);
        }
    }

    public void prepareAIWatermark(long j10) {
        this.mWatermarkItem = null;
        if (((C2300b) Z.a.i().v(C2300b.class)).h(this.mModuleIndex)) {
            m mVarJ = ((C2300b) Z.a.i().v(C2300b.class)).j();
            this.mWatermarkItem = mVarJ;
            if (mVarJ != null) {
                Log.d(TAG, A.g(N.j(TAG, "prepareAIWatermark -> " + this.mWatermarkItem.f3232k.toString(), new Object[0], "prepareAIWatermark -> "), this.mWatermarkItem.f3230i), new Object[0]);
                m mVar = this.mWatermarkItem;
                mVar.a(j10, mVar.f3230i, this.mModuleIndex == 205);
                m mVar2 = this.mWatermarkItem;
                mVar2.f3236o.put(Long.valueOf(j10), mVar2.f3232k);
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public void prepareNormalCapture(@Nullable CaptureResult captureResult, @Nullable a1.a aVar) {
        super.prepareNormalCapture(captureResult, aVar);
        prepareAIWatermark(getImageModuleState().f28959y);
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean requireRaw(int i10) {
        return supportMTKHDRReprocess() || isMultipleRawHdrSupported();
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public boolean supportAnchorFrameAsThumbnail() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (((C3305a) getAppStateMgr()).f28151i || !M9.a.a() || !C0998h.t1(capabilities)) {
            return false;
        }
        if ((capabilities == null ? 0 : capabilities.i()) != 0) {
            return this.mCameraManager.x0() ? C0998h.A0(1, 100, capabilities) : C0998h.A0(0, 1, capabilities);
        }
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "supportHDRReprocess", type = 0)
    public boolean supportMTKHDRReprocess() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.q1();
        c3593b.H1();
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void trackModeCustomInfo(v9.g gVar) {
        i iVar = new i();
        iVar.f3746a = "M_capture_";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar.b = gVar2;
        iVar.a(gVar);
        iVar.a(new Q4.c(this.mIsShowLyingDirectHintStatus, this.mModuleStateMgr.t(), gVar.b, isHeicPreferred(), this.mLoadStreamSizeBase.f28981D, C0998h.S3(this.mCameraManager.getCapabilities()), gVar.f29234h, C0998h.U3(this.mCameraManager.getCapabilities()), getModuleState().l()));
        iVar.d();
        if (gVar.b) {
            G4.a.f("burst_shot", Integer.valueOf(gVar.f29230a), null, "icon");
        }
        trackBeautyInfo(gVar.f29230a, this.mCameraManager.x0(), gVar.f29233g, gVar.f29235i);
    }

    @Override // com.android.camera.module.Camera2Module
    public void updateAiScene() {
        super.updateAiScene();
        this.mCameraManager.N().k(this.mAIWatermarkEnable || getAiSceneEnabled());
        H h10 = this.mCameraManager.N().f6521a;
        boolean z4 = !getAiSceneEnabled();
        if (h10.f6685h1 != z4) {
            h10.f6685h1 = z4;
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.Camera2Module
    public Location updateLocation() {
        if (isTestImageCaptureWithoutLocation()) {
            return null;
        }
        Location locationC = q3.b.j().f27599a.c();
        if (o.Y()) {
            return locationC;
        }
        return null;
    }
}
