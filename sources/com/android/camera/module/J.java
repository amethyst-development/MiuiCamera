package com.android.camera.module;

import A.C0629t3;
import Ge.a;
import P5.C0996g;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;
import com.android.camera.jacoco.JacocoForceIgnore;
import s3.InterfaceC3306b;
import s3.InterfaceC3310f;
import s3.InterfaceC3312h;
import s3.InterfaceC3313i;
import s3.InterfaceC3314j;
import t3.C3364a;

/* JADX INFO: loaded from: classes2.dex */
public interface J {
    void abandonModuleCallback();

    void checkActivityOrientation();

    void exitAutoHibernation();

    int getActualCameraId();

    P.f getApertureManager();

    InterfaceC3306b getAppStateMgr();

    InterfaceC3314j getCameraManager();

    long getCaptureExposureTime();

    default long getCaptureStartTime() {
        return -1L;
    }

    @NonNull
    a.j getColorSpaceDescription();

    default long getDismissPureBlurDelayTime() {
        return 0L;
    }

    int getFocusMode();

    K getModuleCallback();

    @JacocoForceIgnore
    default c1.o getModuleDeviceParam() {
        return null;
    }

    int getModuleIndex();

    InterfaceC3310f getModuleState();

    C0629t3 getMutexModePicker();

    int getOperatingMode();

    InterfaceC3312h getSurfaceTextureMgr();

    InterfaceC3313i getUserEventMgr();

    L5.a getZoomManager();

    void init();

    boolean isCameraSwitchingDuringZoomingAllowed();

    boolean isCaptureIntent();

    boolean isDeviceAndModuleAlive();

    boolean isDoingAction();

    default boolean isDolbyVisionPreview() {
        return false;
    }

    default boolean isInCountDown() {
        return false;
    }

    boolean isModeEditing();

    boolean isPostProcessing();

    default boolean isPurePreview() {
        return false;
    }

    boolean isRecording();

    boolean isRepeatingRequestInProgress();

    boolean isSelectingCapturedResult();

    boolean isShot2GalleryOrEnableParallel();

    default boolean isTemporary() {
        return false;
    }

    boolean isWCGOn();

    boolean isWaitingDoubleTapResult();

    boolean isZoomEnabled();

    boolean isZoomSegmentEnabled();

    void keepScreenOn();

    void keepScreenOnAwhile();

    void listenPhoneState(boolean z4);

    void notifyFirstFrameArrived(int i10);

    void notifyUICreated(o3.p pVar);

    default void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    void onBroadcastReceived(Context context, Intent intent);

    void onCameraAbnormal(int i10, int i11);

    void onCameraError(int i10);

    void onCapabilityChanged(C0996g c0996g);

    default void onDrawBlackFrameChanged(boolean z4) {
    }

    void onHdrSceneChanged(boolean z4);

    void onLayoutModeChanged(k3.g gVar, k3.g gVar2);

    void onModuleReuse(K k10);

    void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7);

    void onOrientationChanged(int i10, int i11, int i12);

    void onOriginJpegReceived(byte[] bArr);

    void onProcessorJpegFinish();

    void onRemoteControlRequest(String str, Bundle bundle);

    void onRenderEngineDestroy();

    void onRenderRequested();

    void onSharedPreferenceChanged();

    void onWindowFocusChanged(boolean z4);

    @JacocoForceIgnore
    void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4);

    void playCameraSound(int i10);

    void quickEnterAutoHibernation();

    void release(boolean z4);

    void resetOrientation();

    void sendZoomQuickEvent(float f10, int i10);

    void setActualCameraId(int i10);

    void setCameraCookie(HandlerThreadC1434a.b bVar);

    void setDeparted();

    void setFrameAvailable(boolean z4);

    void setParameter(C3364a c3364a);

    boolean shouldReleaseLater();

    default boolean supportEvOverlap() {
        return false;
    }

    void thermalConstrained();

    void unRegisterModulePersistProtocol();

    void updateAutoHibernation();

    default void updateColorSpace(a.j jVar) {
    }

    void updatePreviewSurface();

    default void updateSATZooming(int i10) {
    }
}
