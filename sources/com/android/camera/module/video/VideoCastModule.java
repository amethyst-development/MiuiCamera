package com.android.camera.module.video;

import A.C0644w3;
import A.RunnableC0556f;
import S3.g;
import V3.InterfaceC1087o0;
import V3.O0;
import V3.k1;
import V3.l1;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.AutoLockManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.K;
import com.android.camera.module.VideoModule;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class VideoCastModule extends VideoModule implements k1 {
    private void onStopTimer() {
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogK.i(str, "stopVideoRecording>> " + this.mRecordRuntimeInfo.f15799f);
        this.mRecordRuntimeInfo.f15799f = false;
        this.mOverheatTipAlreadyShown = false;
        this.mRecordRuntimeInfo.f15797a = false;
        l1 l1VarA = l1.a();
        if (l1VarA != null) {
            l1VarA.Ra(this.mRecordRuntimeInfo.f15799f);
            l1VarA.T7(this.mRecordRuntimeInfo.f15797a);
        }
        InterfaceC1087o0.impl().ifPresent(new Vc.a(17));
        getZoomManager().x2(false);
        getZoomManager().i1();
        enableCameraControls(false);
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onFinish();
        }
        doVideoInfoTrack();
        onMediaRecorderReleased(true);
        startPreviewAfterRecord();
        AutoLockManager.a().b();
        exitSavePowerMode();
    }

    private void pauseVideoCastRecording() {
        l1 l1VarA = l1.a();
        O0 o0A = O0.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mRecordRuntimeInfo.f15799f) {
            u uVar = this.mRecordRuntimeInfo;
            if (jCurrentTimeMillis - uVar.e < 500) {
                return;
            }
            uVar.e = jCurrentTimeMillis;
            if (uVar.a()) {
                u uVar2 = this.mRecordRuntimeInfo;
                long jUptimeMillis = SystemClock.uptimeMillis();
                u uVar3 = this.mRecordRuntimeInfo;
                uVar2.b = jUptimeMillis - uVar3.f15798c;
                l1VarA.A1(uVar3.b);
                this.mRecordRuntimeInfo.f15797a = true;
                this.mHandler.removeMessages(42);
                updateRecordingTime();
            }
            G4.a.a("attr_life_state", "click", "video_pause_recording");
            o0A.onPause();
            l1VarA.T7(this.mRecordRuntimeInfo.f15797a);
            Log.d(this.TAG, "switched to pause state", new Object[0]);
        }
    }

    private void resumeVideoCastRecording() {
        l1 l1VarA = l1.a();
        O0 o0A = O0.a();
        this.mRecordRuntimeInfo.f15797a = l1VarA.li();
        Log.d(this.TAG, "onPauseButtonClick: isRecordingPaused=" + this.mRecordRuntimeInfo.f15797a + " isRecording=" + this.mRecordRuntimeInfo.f15799f, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mRecordRuntimeInfo.f15799f = true;
        l1VarA.Ra(this.mRecordRuntimeInfo.f15799f);
        if (this.mRecordRuntimeInfo.f15799f) {
            u uVar = this.mRecordRuntimeInfo;
            if (jCurrentTimeMillis - uVar.e < 500) {
                return;
            }
            uVar.e = jCurrentTimeMillis;
            try {
                uVar.b = l1VarA.z8();
                u uVar2 = this.mRecordRuntimeInfo;
                long jUptimeMillis = SystemClock.uptimeMillis();
                u uVar3 = this.mRecordRuntimeInfo;
                uVar2.f15798c = jUptimeMillis - uVar3.b;
                uVar3.b = 0L;
                uVar3.f15797a = false;
                this.mHandler.removeMessages(42);
                this.mRecordRuntimeInfo.d = "";
                updateRecordingTime();
                o0A.onResume();
            } catch (IllegalStateException e) {
                Log.e(this.TAG, "failed to resume media recorder", e);
                this.mRecorderController.j();
                o0A.Ye();
            }
            Log.d(this.TAG, "switched to resume state", new Object[0]);
        }
    }

    private void setVideoCastState(int i10) {
        Log.d(this.TAG, C0644w3.i("setVideoCastState current state: ", i10), new Object[0]);
        if (i10 == 1) {
            startVideoCastRecording();
            return;
        }
        if (i10 == 2) {
            pauseVideoCastRecording();
        } else if (i10 == 3) {
            resumeVideoCastRecording();
        } else {
            if (i10 != 4) {
                return;
            }
            stopVideoCastRecording();
        }
    }

    private void startVideoCastRecording() {
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.le(this);
            o0A.onStart();
        }
        onStartRecorderSucceed();
        Log.d(this.TAG, "switched to start state", new Object[0]);
    }

    private void stopVideoCastRecording() {
        onStopTimer();
        Log.d(this.TAG, "switched to idle state", new Object[0]);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean checkRecordTimeValid(boolean z4) {
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.mHandler.post(new RunnableC0556f(this, 20));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused()) {
            return true;
        }
        if (!this.mRecordRuntimeInfo.f15799f) {
            return super.onBackPressed();
        }
        FragmentActivity activity = getActivity();
        K moduleCallback = getModuleCallback();
        if (activity != null && !activity.isFinishing() && moduleCallback != null) {
            moduleCallback.mf("VideoCastExitDialogFragment");
        }
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRemoteControlRequest(String str, Bundle bundle) {
        if ("com.xiaomi.camera.rcs.onVideoCastStateChanged".equals(str)) {
            this.mHandler.post(new Fc.h(4, this, bundle));
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
        K k10 = this.mCallback;
        if (k10 == null) {
            super.onReviewCancelClicked();
        } else {
            k10.mf("VideoCastExitDialogFragment");
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public void onStartRecorderSucceed() {
        l1 l1VarA = l1.a();
        if (l1VarA != null) {
            l1VarA.Ra(true);
        }
        this.mRecordRuntimeInfo.f15799f = true;
        super.onStartRecorderSucceed();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        g.a.f8386a.a(k1.class, this);
        super.registerProtocol();
        if (l1.a() == null) {
            getModuleCallback().H4().f(l1.class);
        }
    }

    public void setVideoCastLayoutType(int i10) {
        Log.d(this.TAG, C0644w3.i("setVideoCastLayoutType: ", i10), new Object[0]);
    }

    public void setVideoCastRecordingState(int i10) {
        Log.d(this.TAG, C0644w3.i("setVideoCastRecordingState: ", i10), new Object[0]);
        setVideoCastState(i10);
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$onRemoteControlRequest$0(Landroid/os/Bundle;)V */
    /* JADX INFO: renamed from: setVideoCastStateImpl, reason: merged with bridge method [inline-methods] */
    public void lambda$onRemoteControlRequest$0(Bundle bundle) {
        String str = nb.h.f26751a;
        int i10 = bundle.getInt("com.xiaomi.camera.rcs.recordingState", 0);
        if (i10 != -1) {
            setVideoCastRecordingState(i10);
        }
        int i11 = bundle.getInt("com.xiaomi.camera.rcs.layoutType", -1);
        if (i11 != -1) {
            setVideoCastLayoutType(i11);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public void trySaveVidoeFile(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        g.a.f8386a.b(k1.class, this);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
