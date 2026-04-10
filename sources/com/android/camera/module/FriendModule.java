package com.android.camera.module;

import A.C0576j;
import A.C0600n3;
import A.C0644w3;
import A.b4;
import A3.C0705l0;
import Ge.a;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1088p;
import V3.O0;
import V3.R0;
import V3.f1;
import android.app.Activity;
import android.content.Intent;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCaptureSession;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.friend.FriendModeParam;
import com.android.camera2.compat.theme.custom.mm.friend.utils.FriendModeUtils;
import com.xiaomi.camera.basic.Global;
import f0.l0;
import java.util.LinkedHashMap;
import l4.x;
import s3.C3305a;
import v3.C3458b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FriendModule extends BaseModule implements f1, InterfaceC1088p {
    private static final String FILE_SUFFIX = "_friend";
    private static final String TAG = "FriendModule";
    private x.a mSaveRequestBuilder;
    public C3458b mAiSceneMgr = new C3458b(this);
    private final S3.h mRemoteFileSaveListener = new C0600n3(this);
    private final ob.m socketController = new ob.m(this);
    protected SensorStateManager.p mSensorStateListener = new a();

    public class a implements SensorStateManager.p {
        public a() {
        }

        @Override // com.android.camera.SensorStateManager.p
        @JacocoForceIgnore
        public final void a(double d) {
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            FriendModule friendModule = FriendModule.this;
            return friendModule.mModuleStateMgr.w() && friendModule.mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.p
        @JacocoForceIgnore
        public final void d(float f10, boolean z4) {
            FriendModule friendModule = FriendModule.this;
            FragmentActivity activity = friendModule.getActivity();
            if (friendModule.mCallback == null || activity == null || activity.isFinishing()) {
                return;
            }
            if (z4) {
                f10 = ((C3305a) friendModule.mAppStateMgr).f28147c;
            }
            ((C3305a) friendModule.mAppStateMgr).d = f10;
            if (friendModule.mCameraManager.D() != 3 || friendModule.mModuleStateMgr.g()) {
                EffectController.q().K(friendModule.getShootRotation(((C3305a) friendModule.mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (FriendModule.this.mModuleStateMgr.isPaused() || !com.android.camera.data.data.o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0(byte[] bArr, String str, boolean z4) {
        FragmentActivity activity = getActivity();
        if (this.mCallback == null || activity == null || activity.isFinishing()) {
            return;
        }
        System.currentTimeMillis();
        l4.j jVarL2 = this.mCallback.L2();
        if (jVarL2 != null) {
            x.a aVar = new x.a();
            this.mSaveRequestBuilder = aVar;
            aVar.f23510c = bArr;
            aVar.d = true;
            aVar.f23515j = z4;
            aVar.f23488r = androidx.concurrent.futures.a.g(str, FILE_SUFFIX);
            x.a aVar2 = this.mSaveRequestBuilder;
            aVar2.f23489s = true;
            aVar2.f23490t = -1;
            jVarL2.c(new l4.x(aVar2));
            Log.d(TAG, "remote file save success " + str, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onActive$2(Activity activity) {
        setFrameAvailable(true);
        if (this.mCallback != null && !activity.isFinishing()) {
            this.mCallback.n();
        }
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.E8();
        }
        keepScreenOn();
        FriendModeParam friendModeParam = new FriendModeParam(FriendModeUtils.getHostParams());
        String timer = friendModeParam.getTimer();
        Log.d(TAG, "onGLAndCameraReady: FriendDisplay init params", new Object[0]);
        if (TextUtils.equals(timer, ExifInterface.GPS_MEASUREMENT_3D)) {
            return;
        }
        String componentValue = ((l0) Z.a.i().v(l0.class)).getComponentValue(226);
        friendModeParam.setTimer(componentValue);
        FriendModeUtils.setHostInitParam(friendModeParam.objectToString());
        V3.B.impl().ifPresent(new C0705l0(componentValue, 4));
        if (this.mCallback == null || activity.isFinishing()) {
            return;
        }
        com.android.camera.ui.f0.a(activity).b(0, 80, Global.getContext().getResources().getQuantityString(R.plurals.ep2, Integer.valueOf(componentValue).intValue(), Integer.valueOf(componentValue)), 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onShutterButtonFocus$5(S3.d dVar) {
        dVar.prepareCapture(this.mRemoteFileSaveListener);
    }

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

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void abandonModuleCallback() {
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
    public void closeCamera() {
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 2) {
            updateFilter();
            return true;
        }
        if (i10 == 24) {
            getZoomManager().v2();
            return true;
        }
        if (i10 == 55) {
            updateModuleRelated();
            return true;
        }
        if (i10 == 104) {
            getApertureManager().s();
            return true;
        }
        if (i10 == 114) {
            getExposureModeManager().m();
            return true;
        }
        if (i10 != 139) {
            return super.consumePreference(i10);
        }
        updateOpMode();
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean externalMode() {
        return true;
    }

    @Override // V3.f1
    public /* bridge */ /* synthetic */ boolean getAutoHDRTargetState() {
        return false;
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

    @Override // V3.f1
    public /* bridge */ /* synthetic */ boolean getNormalHDRTargetState() {
        return true;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new V1.v(21));
            return true;
        }
        if (i10 != 17) {
            return super.handleMessage(i10, message);
        }
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(3);
        getWindowOpt().ifPresent(new Qc.c(25));
        this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
        return true;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    @JacocoForceIgnore
    public boolean isBlockSnap() {
        if (this.mTimerBurst.isShooting() || Z.a.i().f21957x) {
            return true;
        }
        return super.isBlockSnap();
    }

    @Override // V3.R0, com.android.camera.module.J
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

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isSelectingCapturedResult() {
        return false;
    }

    @Override // com.android.camera.module.J
    public boolean isTemporary() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionPause() {
        if (this.mTimerBurst.isShooting() || Z.a.i().f21957x) {
            this.mTimerBurst.Qb();
        }
        if (isInCountDown()) {
            tryRemoveCountDownMessage();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        FragmentActivity activity = getActivity();
        if (this.mCallback == null || activity == null || activity.isFinishing()) {
            return;
        }
        this.mCallback.zh().n(this.mSensorStateListener);
        this.socketController.a();
        this.socketController.d();
        this.mHandler.post(new Be.i(3, this, activity));
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (!this.mTimerBurst.isShooting() && !Z.a.i().f21957x) {
            return ((Boolean) S3.d.impl().map(new C0576j(11)).orElse(Boolean.FALSE)).booleanValue() || super.onBackPressed();
        }
        this.mTimerBurst.Qb();
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // V3.f1
    public /* bridge */ /* synthetic */ void onExtraMenuVisibilityChange(boolean z4) {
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
        resetScreenOn();
        this.socketController.c();
        this.socketController.b();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        super.onNewUriArrived(uri, z4, str, z7);
        S3.d.impl().ifPresent(new a2.i(11));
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
    public void onReviewCancelClicked() {
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        Log.d(TAG, "onShutterButtonClick:", new Object[0]);
        S3.d.impl().ifPresent(new Wc.a(17));
        return true;
    }

    @Override // V3.InterfaceC1088p
    public void onShutterButtonFocus(boolean z4, int i10) {
        S3.d.impl().ifPresent(new E3.b(this, 14));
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

    @Override // V3.InterfaceC1088p
    public void onThumbnailClicked(View view) {
        if (isDoingAction()) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (this.mCallback == null || activity == null || activity.isFinishing()) {
            return;
        }
        if (this.mCallback.rf() != null && this.mCallback.E9() != null && this.mCallback.E9().size() != 0) {
            gotoGallery(true);
            return;
        }
        b4.c(Global.getContext(), R.string.fmz, false);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_multi_link_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Nb.a("tips_no_picture", "remote_control", null));
        iVar.d();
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
        gVar.a(f1.class, this);
        this.mTimerBurst.registerProtocol();
        getModuleCallback().H4().d(V3.B.class, O0.class);
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
    }

    public boolean startNormalCapture(int i10) {
        Log.d(TAG, C0644w3.i("startNormalCapture: TriggerMode = ", i10), new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (Wb.f.c("persist.friend.shot.real.capture", true)) {
            InterfaceC1064d.impl().ifPresent(new Uc.b(18));
        }
        playCameraSound(0);
        S3.d.impl().ifPresent(new com.android.camera.features.mode.capture.j(14));
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void startTimerCapture(int i10) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused()) {
            Log.w(TAG, "startNormalCapture : Activity already paused, ignore!", new Object[0]);
        } else {
            startNormalCapture(i10);
        }
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // V3.R0
    public boolean supportMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // V3.R0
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
        gVar.b(f1.class, this);
        this.mTimerBurst.unRegisterProtocol();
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
