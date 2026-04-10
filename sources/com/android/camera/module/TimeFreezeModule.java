package com.android.camera.module;

import A.C0649x3;
import A.E1;
import A.K0;
import A.U3;
import A3.C0739x;
import Ge.a;
import P5.C0996g;
import P5.W0;
import V3.O0;
import V3.e1;
import Xb.C1113c;
import android.content.Intent;
import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.os.CountDownTimer;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.fragment.clone.DoubleSlideSeekBar;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.fenshen.FenShenCam;
import com.xiaomi.onetrack.util.ab;
import f6.C2341f;
import f6.InterfaceC2342g;
import v9.C3497a;

/* JADX INFO: loaded from: classes2.dex */
public class TimeFreezeModule extends CloneModule {
    public static final int DURATION_VIDEO_RECORDING = 15000;
    private static final int MAX_VIDEO_SUBJECT_COUNT = 1;
    public static final int STATE_FREEZE = 4;
    public static final int STATE_FREEZE_END = 8;
    public static final int STATE_PREPARE = 1;
    public static final int STATE_PREVIEW = 16;
    public static final int STATE_PREVIEW_PAUSING = 32;
    public static final int STATE_RECORDING = 14;
    public static final int STATE_START = 2;
    private static final String TAG = "TimeFreezeModule";
    private boolean mInSaving;
    private boolean mStartDetecting;
    private float maxFreezeRatio;
    private float minFreezeRatio;
    private int mState = 1;
    private float mOriginMinRatio = -1.0f;
    private float mOriginMaxRatio = -1.0f;
    private final DoubleSlideSeekBar.a mSlideChangeListener = new a();

    public class a implements DoubleSlideSeekBar.a {
        public a() {
        }
    }

    public class b extends CountDownTimer {
        public b(long j10) {
            super(j10, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            TimeFreezeModule timeFreezeModule = TimeFreezeModule.this;
            timeFreezeModule.stopVideoRecording(false);
            timeFreezeModule.stopCaptureToPreviewResult();
            timeFreezeModule.changeState(16);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            TimeFreezeModule.this.updateRecordingTime(j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeState(int i10) {
        this.mState = i10;
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            a10.u7(this.mState);
        }
    }

    private boolean isInRecording() {
        return (this.mState & (-15)) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFragmentResume$5() {
        onCloneMessage(this.mLastMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onReviewDoneClicked$4(e1 e1Var) {
        e1Var.showTopBar(true, new int[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onShutterButtonClick$0(e1 e1Var) {
        e1Var.hideTopBar(true, new int[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTimeFreezeClicked$3(V3.A a10) {
        if (a10.getStatus() == W1.k.f9775a) {
            switchTimeFreeze();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setFrameAvailable$2() {
        FenShenCam.setFilmFormat(Z.a.g().f20607j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFenShenCam$1(V3.A a10) {
        if (a10.getStatus() != W1.k.e) {
            FenShenCam.cancelVideo();
            FenShenCam.start();
            this.mStartDetecting = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pausePlayEffect() {
        FenShenCam.pausePlayEffect();
        changeState(32);
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            a10.Q8();
        }
    }

    private void resetEdit() {
        if (FenShenCam.sIsEdit) {
            FenShenCam.pausePlayEffect();
            pausePlayEffect();
            FenShenCam.editMultiCopy();
            float f10 = this.mOriginMinRatio;
            this.minFreezeRatio = f10;
            float f11 = this.mOriginMaxRatio;
            this.maxFreezeRatio = f11;
            FenShenCam.onMoveDoubleSeekBar(f10, f11);
            V3.A a10 = V3.A.a();
            a10.kb(this.minFreezeRatio, this.maxFreezeRatio);
            a10.H8(-1.0f);
            FenShenCam.saveDraft();
        }
    }

    private void resumePlayEffect() {
        FenShenCam.resumePlayEffect();
        changeState(16);
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            a10.e6();
        }
    }

    private void startFenShenCam() {
        this.mDetectedPerson = false;
        V3.A.impl().ifPresent(new K0(this, 17));
    }

    private void switchTimeFreeze() {
        int i10 = this.mState;
        if (i10 == 4) {
            changeState(8);
            FenShenCam.stopTimeFreeze();
        } else if (i10 == 2) {
            changeState(4);
            FenShenCam.startTimeFreeze();
        }
    }

    private void updateEditPos() {
        int i10 = FenShenCam.mTimeFreezeStartPos;
        if (i10 > 0) {
            this.minFreezeRatio = (i10 * 1.0f) / FenShenCam.mTimeFreezeTotalFrames;
            this.maxFreezeRatio = (FenShenCam.mTimeFreezeStopPos * 1.0f) / FenShenCam.mTimeFreezeTotalFrames;
        }
        if (this.mOriginMinRatio == -1.0f && this.mOriginMaxRatio == -1.0f) {
            this.mOriginMinRatio = this.minFreezeRatio;
            this.mOriginMaxRatio = this.maxFreezeRatio;
            V3.A a10 = V3.A.a();
            a10.kb(this.minFreezeRatio, this.maxFreezeRatio);
            a10.H8(-1.0f);
            a10.m3(this.mSlideChangeListener);
        }
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ boolean blockPreviewForPrepare() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule
    public void cancelPhotoOrVideo() {
        FenShenCam.cancelVideo();
        this.mCaptureState.set(16);
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    public boolean dispatchConfigChange(int i10) {
        if (i10 != 251) {
            return false;
        }
        Z.a.g().f20607j = !Z.a.g().f20607j;
        V3.A a10 = V3.A.a();
        if (a10 == null) {
            return false;
        }
        a10.V6();
        return false;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexSrgbDpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.CloneModule
    public int getDurationVideoRecording() {
        return 15000;
    }

    @Override // com.android.camera.module.CloneModule
    @JacocoForceIgnore
    public int getMaxVideoSubjectCount() {
        return 1;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ int getProcessorType() {
        return 0;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.CloneModule
    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
    }

    @Override // com.android.camera.module.CloneModule
    public void initCloneMode(FenShenCam.Mode mode) {
        if (mode == FenShenCam.Mode.TIMEFREEZE) {
            this.mPendingStart = false;
        }
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ boolean isGamutMappingSupported(@NonNull Ge.a aVar, @NonNull Ge.a aVar2) {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule
    public /* bridge */ /* synthetic */ boolean isNeedAuxDisplay() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ boolean isNeedCopyPreviewFromExternal() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule
    public boolean isVideoMode() {
        return this.mMode == FenShenCam.Mode.TIMEFREEZE;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public void onAdjustClicked() {
        if (this.mMode == FenShenCam.Mode.TIMEFREEZE) {
            Log.d(TAG, "onAdjustClicked", new Object[0]);
            pausePlayEffect();
            FenShenCam.editMultiCopy();
            FenShenCam.generateThumbnails(6);
            FenShenCam.saveDraft();
        }
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onAllHalFrameReceived() {
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onCaptureCompleted(boolean z4) {
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onCaptureProgress(W0 w02, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public /* bridge */ /* synthetic */ void onCaptureShutter(W0 w02) {
    }

    @Override // com.android.camera.module.CloneModule
    public boolean onCloneMessage(FenShenCam.Mode mode, FenShenCam.Message message, V3.A a10, int i10) {
        if (a10.getStatus() == W1.k.e) {
            return false;
        }
        if (message == FenShenCam.Message.EDIT_POS) {
            updateEditPos();
            return false;
        }
        if (message == FenShenCam.Message.PLAY_ONE_TIME) {
            if (FenShenCam.sIsEdit) {
                pausePlayEffect();
                a10.H8(-1.0f);
            }
            return false;
        }
        if (message == FenShenCam.Message.PLAY_CURRENT_POS) {
            if (FenShenCam.sIsEdit && this.mState == 16) {
                float f10 = FenShenCam.mCurrentPlayPos;
                a10.H8(f10);
                Log.i(TAG, "currentPos: " + f10, new Object[0]);
            }
            return false;
        }
        if (message == FenShenCam.Message.ALIGN_TOO_LARGE_OR_FAILED) {
            Log.d(TAG, "too much movement, stop capture", new Object[0]);
            if (isInRecording()) {
                a10.I(R.string.fao, false);
                onShutterButtonClick(10, true);
            } else if (this.mState == 4) {
                a10.d2();
            }
            return false;
        }
        if (message == FenShenCam.Message.PREVIEW_NO_PERSON || message == FenShenCam.Message.NO_PERSON) {
            if (!isInRecording()) {
                a10.a3(false);
            }
        } else if (message == FenShenCam.Message.START || message == FenShenCam.Message.PREVIEW_PERSON) {
            a10.a3(true);
            a10.Na();
            this.mDetectedPerson = true;
            return false;
        }
        Log.d(TAG, "updateCaptureMessage " + message.toString(), new Object[0]);
        if (isInRecording() && message == FenShenCam.Message.NO_PERSON) {
            return true;
        }
        int i11 = this.mState;
        if (i11 == 2 && message == FenShenCam.Message.ALIGN_OK) {
            i10 = R.string.gpi;
        }
        if (i11 == 4) {
            i10 = R.string.gph;
        }
        if (i11 == 8) {
            a10.Na();
            return false;
        }
        if (i11 == 16) {
            return true;
        }
        a10.I(i10, false);
        return true;
    }

    @Override // com.android.camera.module.CloneModule
    public void onCreate(FenShenCam.Mode mode) {
        this.mStartDetecting = false;
        changeState(1);
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ boolean onDrawFrame(InterfaceC2342g interfaceC2342g, float[] fArr, Rect rect, C2341f c2341f, Size size) {
        return false;
    }

    @Override // com.android.camera.module.CloneModule
    @JacocoForceIgnore
    public void onError() {
        Log.e(TAG, "onError", new Object[0]);
        this.mHandler.post(new U3(this, 13));
        if (this.mState == 16) {
            this.mHandler.post(new A3.F(this, 20));
        }
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onFlashReady() {
    }

    @Override // com.android.camera.module.CloneModule, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.CloneModule, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public void onFragmentResume() {
        super.onFragmentResume();
        if (this.mStartDetecting && !this.mPendingStart) {
            startFenShenCam();
        }
        changeState(1);
        if (this.mLastMessage != null) {
            Log.d(TAG, "TimeFreeze onFragmentResume, last message: " + this.mLastMessage, new Object[0]);
            this.mCallback.Cf().t(new E1(this, 19));
        }
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public void onGiveUpEditClicked() {
        if (this.mMode == FenShenCam.Mode.TIMEFREEZE) {
            Log.d(TAG, "onGiveUpEditClicked", new Object[0]);
            resetEdit();
        }
    }

    @Override // com.android.camera.module.CloneModule
    public void onHostStopAndNotifyActionStop(FenShenCam.Mode mode) {
        if (isInRecording()) {
            stopVideoRecording(true);
        }
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.BaseModule
    public void onInactive() {
        if (this.mState == 4) {
            switchTimeFreeze();
        }
        super.onInactive();
        FenShenCam.cancelVideo();
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTakenFinished(boolean z4, long j10, int i10) {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public void onPlayClicked() {
        Log.d(TAG, "onPlayClicked", new Object[0]);
        if (this.mState == 32) {
            resumePlayEffect();
        }
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public void onResetEditClicked() {
        if (this.mMode == FenShenCam.Mode.TIMEFREEZE) {
            Log.d(TAG, "onResetEditClicked", new Object[0]);
            resetEdit();
        }
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        W1.c.f9761a = null;
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            a10.y();
        }
        e1.impl().ifPresent(new com.android.camera.features.mode.capture.i(11));
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.c1(null, false);
        }
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public void onSaveEditClicked() {
        if (this.mMode == FenShenCam.Mode.TIMEFREEZE) {
            Log.d(TAG, "onConfirmClicked", new Object[0]);
            this.mOriginMinRatio = this.minFreezeRatio;
            this.mOriginMaxRatio = this.maxFreezeRatio;
            FenShenCam.saveEdit();
        }
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.CloneModule
    public void onShutterButtonClick(FenShenCam.Mode mode) {
        V3.A a10;
        if (this.mCaptureState.get() == 2) {
            Log.w(TAG, "ignore onShutterButtonClick", new Object[0]);
            return;
        }
        this.mCaptureState.compareAndSet(16, 1);
        if (this.mInSaving) {
            return;
        }
        O0 o0A = O0.a();
        if (!this.mModuleStateMgr.w() || o0A == null || (a10 = V3.A.a()) == null) {
            return;
        }
        int i10 = this.mState;
        if (i10 == 1) {
            e1.impl().ifPresent(new com.android.camera.fragment.s(8, (byte) 0));
            delayTriggerShooting();
            return;
        }
        if (i10 == 2) {
            a10.u7(i10);
            onTimeFreezeClicked();
            return;
        }
        if (i10 == 4) {
            onTimeFreezeClicked();
            return;
        }
        if (i10 != 8) {
            return;
        }
        a10.u7(i10);
        if (this.mFrameCount < 15) {
            Log.d(TAG, "ignore onShutterButtonClick cause frameCount < 15", new Object[0]);
            return;
        }
        stopVideoRecording(false);
        stopCaptureToPreviewResult();
        changeState(16);
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterButtonLongClick() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonLongClickCancel(boolean z4) {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
    }

    @Override // com.android.camera.module.CloneModule, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ void onSurfaceViewPause() {
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ void onSurfaceViewResume() {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public void onTimeFreezeClicked() {
        Log.d(TAG, "onTimeFreezeClicked", new Object[0]);
        V3.A.impl().ifPresent(new C0739x(this, 13));
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1105y
    public boolean onTouchDown(float f10, float f11) {
        if (this.mState == 1) {
            Log.d(TAG, "onTouchDown  (" + f10 + ab.b + f11 + ")", new Object[0]);
            FenShenCam.sendTouchEvent(FenShenCam.TEventType.CLICK_DOWN, 0.0f, f10, f11, 0.0f, 0.0f);
        } else if (!isInRecording()) {
            if (this.mState == 32) {
                resumePlayEffect();
            } else {
                pausePlayEffect();
            }
        }
        return false;
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.CloneModule
    public void onVideoSaveFinish() {
        this.mInSaving = false;
        String filePath = this.mVideoFilePath;
        kotlin.jvm.internal.l.f(filePath, "filePath");
        if (C1113c.g(new Bg.n(filePath, 2)) != 0) {
            super.onVideoSaveFinish();
        }
    }

    @Override // com.android.camera.module.CloneModule, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ void prepareGL() {
    }

    @Override // com.android.camera.module.CloneModule
    public void resumePreviewIfNeeded() {
        Log.d(TAG, "resumePreviewIfNeeded", new Object[0]);
        this.mIsFinished = false;
        resumePreview();
        cancelPhotoOrVideo();
    }

    @Override // com.android.camera.module.CloneModule
    public void saveVideo() {
        this.mInSaving = true;
        super.saveVideo();
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4) {
            this.mHandler.postDelayed(new A3.G(2), 400L);
            startFenShenCam();
            V3.A.a();
        }
    }

    @Override // com.android.camera.module.CloneModule
    public void setVideoCodec() {
        FenShenCam.setVideoCodec(com.android.camera.data.data.h.S() == 5 ? MimeTypes.VIDEO_H265 : MimeTypes.VIDEO_H264);
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isInRecording() || this.mIsFinished;
    }

    @Override // com.android.camera.module.CloneModule, A.S2
    public /* bridge */ /* synthetic */ int skipFrameDrawnNum() {
        return 0;
    }

    @Override // com.android.camera.module.CloneModule
    public void startCountDown() {
        b bVar = new b(((long) getDurationVideoRecording()) + 450);
        this.mCountDownTimer = bVar;
        bVar.start();
    }

    @Override // com.android.camera.module.CloneModule
    public void startPreviewSession() {
        V3.A a10 = V3.A.a();
        if (a10 == null || a10.getStatus() != W1.k.e) {
            if (this.mCameraManager.r() == null) {
                Log.e(TAG, "startPreview: camera has been closed", new Object[0]);
                return;
            }
            this.mCameraManager.r().D0(this);
            this.mCameraManager.N().R(this.mCameraManager.L());
            this.mCameraManager.r().v0(this.mAlgorithmPreviewSize);
            this.mCameraManager.r().O0(this.mCameraManager.o0());
            this.mCameraManager.r().N0(1);
            this.mCameraManager.r().M0(35);
            this.mModuleStateMgr.n(this.mCallback.h0());
            this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), 1, null, this.mOperatingMode, false, this);
        }
    }

    @Override // com.android.camera.module.CloneModule
    public void startVideoRecording(FenShenCam.Mode mode, V3.A a10) {
        super.startVideoRecording(mode, a10);
        changeState(2);
    }

    @Override // com.android.camera.module.CloneModule
    public void stopCaptureToPreviewResult(FenShenCam.Mode mode) {
        playCameraSound(3);
    }

    @Override // com.android.camera.module.CloneModule
    public void stopVideoRecording(boolean z4, FenShenCam.Mode mode, V3.A a10) {
        super.stopVideoRecording(z4, mode, a10);
        C1439d.f().r();
        if (a10 != null) {
            a10.Na();
        }
        if (z4) {
            return;
        }
        changeState(16);
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.CloneModule
    public void updatePictureAndPreviewSize() {
        this.mCameraManager.p0(new Size(1920, 1080));
        Log.d(TAG, "updatePictureAndPreviewSize previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        this.mAlgorithmPreviewSize = new Size(1280, 960);
        this.mCameraManager.Y(null);
        C0996g capabilities = this.mCameraManager.getCapabilities();
        C0649x3.g(capabilities.b0(35, capabilities.b), 0, 1228800, this.mModuleIndex, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
        this.mCameraManager.Y(C0649x3.c(this.mModuleIndex, C0649x3.f426a));
        Log.d(TAG, "updatePictureAndPreviewSize sizeLimit 1228800, mPictureSize " + this.mCameraManager.o0() + ", mAlgorithmPreviewSize " + this.mAlgorithmPreviewSize, new Object[0]);
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    @Override // com.android.camera.module.CloneModule, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // com.android.camera.module.CloneModule, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
