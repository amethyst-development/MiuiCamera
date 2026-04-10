package com.android.camera.features.mode.equipstreet;

import A.C0561g;
import A.C0589l2;
import Ge.a;
import N5.k;
import V3.InterfaceC1065d0;
import V3.i1;
import V3.j1;
import a2.i;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import o3.o;
import o3.p;
import o3.x;

/* JADX INFO: loaded from: classes2.dex */
public class EquipStreetModule extends StreetModule {
    protected String TAG = "EquipStreetModule";

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$notifyUICreated$0(InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(8, 180)) {
            return;
        }
        o oVarD = C0589l2.d(8, 180, 1);
        oVarD.f27103c = new x();
        interfaceC1065d0.Bd(oVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onKeyDown$1(InterfaceC1065d0 interfaceC1065d0) {
        return Boolean.valueOf(interfaceC1065d0.Wb(13, 255) || !interfaceC1065d0.u0(7).isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onKeyDown$3(InterfaceC1065d0 interfaceC1065d0) {
        if (interfaceC1065d0.Wb(13, 255)) {
            j1.impl().ifPresent(new i(3));
        }
        if (interfaceC1065d0.u0(7).isEmpty()) {
            return;
        }
        interfaceC1065d0.U3(7, 0, 4);
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new k(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyUICreated(p pVar) {
        super.notifyUICreated(pVar);
        if (pVar == p.f27104a || pVar == p.b) {
            InterfaceC1065d0.impl().ifPresent(new Qc.c(14));
        }
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (i10 == 80) {
            boolean zBooleanValue = ((Boolean) InterfaceC1065d0.impl().map(new C0561g(13)).orElse(Boolean.FALSE)).booleanValue();
            if (keyEvent.getRepeatCount() == 0 && zBooleanValue) {
                InterfaceC1065d0.impl().ifPresent(new i1(6));
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean supportMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.xiaomi.camera.module.PhotoBase, V3.R0
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    @Override // com.android.camera.features.mode.street.StreetModule, com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }
}
