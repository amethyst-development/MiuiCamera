package com.android.camera.module;

import A.C0644w3;
import A3.C0671c2;
import Ge.a;
import P5.C0996g;
import S3.g;
import V3.InterfaceC1072h;
import V3.InterfaceC1088p;
import V3.R0;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import f0.u0;
import f0.v0;
import java.util.List;
import s0.C3294f;
import s3.InterfaceC3314j;
import v3.C3470n;

/* JADX INFO: loaded from: classes2.dex */
public class FakerModule extends BaseModule implements InterfaceC1088p {
    private static final String TAG = "FakerModule";

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f9995o);
    }

    private void updateFilter() {
        int iK = com.android.camera.data.data.h.K();
        Log.v(TAG, "updateFilter: 0x" + Integer.toHexString(iK));
        EffectController.q().L(iK);
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().q0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updatePictureAndPreviewSize() {
        int iB;
        float fI;
        int i10 = this.mModuleIndex;
        if (i10 != 254) {
            v0 v0VarB = v0.b(i10);
            v0VarB.e = C0671c2.l(this.mModuleIndex, -1);
            v0VarB.d = C0671c2.o(this.mModuleIndex);
            C0671c2.q(this.mModuleIndex);
            iB = v0VarB.e;
        } else {
            iB = ((u0) Z.a.i().v(u0.class)).b();
            Log.d(TAG, C0644w3.i("getLastUiStyle = ", iB), new Object[0]);
        }
        if (iB == 1) {
            fI = com.android.camera.data.data.h.I(16, 9, this.mCameraManager.getCapabilities());
        } else if (iB == 3) {
            fI = com.android.camera.data.data.h.I(C3294f.f28100f, C3294f.f28101g, this.mCameraManager.getCapabilities());
        } else if (iB != 5) {
            fI = com.android.camera.data.data.h.I(4, 3, this.mCameraManager.getCapabilities());
        }
        float f10 = fI;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List listC0 = capabilities.c0(capabilities.b, SurfaceTexture.class);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.p0(C3470n.d(this.mModuleIndex, interfaceC3314j.G0(), listC0, f10, null, false));
        if (this.mCameraManager.L() != null) {
            updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        }
        Log.d(TAG, "previewSize: " + this.mCameraManager.L(), new Object[0]);
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void closeCamera() {
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 2) {
            updateFilter();
        } else if (i10 == 24) {
            getZoomManager().v2();
        } else if (i10 == 55) {
            updateModuleRelated();
        } else if (i10 == 104) {
            getApertureManager().s();
        } else if (i10 == 114) {
            getExposureModeManager().m();
        } else if (i10 == 51966) {
            updateSessionParams();
        } else if (i10 == 138) {
            updateESPDisplay();
        } else {
            if (i10 != 139) {
                return super.consumePreference(i10);
            }
            updateOpMode();
        }
        return true;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return a.j.f3102c;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new Wc.a(16));
            return true;
        }
        if (i10 != 17) {
            return super.handleMessage(i10, message);
        }
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(3);
        getWindowOpt().ifPresent(new V1.x(20));
        this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
        return true;
    }

    @Override // V3.R0, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isDoingAction() {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        onCameraOpened();
        keepScreenOnAwhile();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    public void onCameraOpened() {
        updatePreferenceTrampoline(X.j.f9994n);
        startPreview();
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public boolean onCameraPickerClicked(View view) {
        return true;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        abandonModuleCallback();
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 27 || i10 == 66) {
                return true;
            }
        } else if (InterfaceC1072h.a().s1()) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onPreviewLayoutChanged(Rect rect, int i10) {
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.v9(i10, rect);
        }
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession) {
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        if (cameraCaptureSession == null || !this.mModuleStateMgr.w()) {
            return;
        }
        previewWhenSessionSuccess();
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewDoneClicked() {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public boolean onShutterButtonClick(int i10) {
        return false;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterButtonLongClick() {
        return false;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonLongClickCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        super.onSingleTapUp(i10, i11, z4);
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onThumbnailClicked(View view) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void openSettingActivity() {
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        Log.d(TAG, "registerProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        getModuleCallback().H4().d(V3.B.class);
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void resumePreview() {
    }

    public void startPreview() {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.N().R(this.mCameraManager.L());
            this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), 0, null, this.mOperatingMode, false, this);
        }
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // V3.R0
    @JacocoForceIgnore
    public boolean supportMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // V3.R0
    @JacocoForceIgnore
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        Log.d(TAG, "unRegisterProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        this.mCallback.H4().c();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
