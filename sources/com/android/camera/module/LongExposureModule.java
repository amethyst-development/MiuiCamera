package com.android.camera.module;

import A.C0534a2;
import A.C0551e;
import A.C0644w3;
import A.H2;
import A.RunnableC0621s0;
import A.T0;
import A3.C0713o;
import A3.C0739x;
import A3.C0740x0;
import C3.C0796y;
import Ge.a;
import P5.AbstractC0984a;
import P5.C0998h;
import P5.C1006l;
import P5.C1031y;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1066e;
import V3.InterfaceC1068f;
import V3.InterfaceC1070g;
import V3.InterfaceC1086o;
import V3.L0;
import V3.O0;
import V3.a1;
import V3.c1;
import V3.e1;
import V3.i1;
import V3.j1;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.loader.base.StartControl;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import e6.s;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.Optional;
import s3.C3305a;
import v3.C3461e;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class LongExposureModule extends Camera2Module implements InterfaceC1066e {
    public static final int COUNT_DOWN_INTERVAL = 1000;
    public static final Byte LONG_EXPOSURE_PREVIEW = (byte) 0;
    public static final Byte LONG_EXPOSURE_SHOOTING = (byte) 1;
    public static final Byte LONG_EXPOSURE_STOP = (byte) 2;
    public static final int LONG_EXPOSURE_VERSION = 2;
    public static final int NEXT_UPDATE_DELAY = 500;
    public static final String TAG = "LongExposureModule";
    private long mCaptureStartTime;
    private CountDownTimer mCountDownTimer;
    private int mExposureMode;
    private volatile boolean mIsSaving;
    private volatile boolean mIsShooting;
    private long mRecordingStartTime;
    private e6.s mStarryExpTimes;
    private boolean mTripodAsdEnable;
    private boolean mTripodEnable;
    private String mRecordingTime = "";
    private boolean mIsButtonEnable = true;
    private final int CAPTURE_TIMEOUT = 60000;

    public class a extends CountDownTimer {
        public a(long j10) {
            super(j10, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            InterfaceC1086o.impl().ifPresent(new C0796y(this, g.a.f8386a.d(InterfaceC1068f.class).isPresent(), Z.a.f().g("pref_camera_tripod_key", true), 1));
            LongExposureModule.this.stopMagicStarShootingConfig();
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            L0 l0A;
            String strE = Ti.b.e(550 + j10);
            LongExposureModule longExposureModule = LongExposureModule.this;
            longExposureModule.mRecordingTime = strE;
            c1.impl().ifPresent(new T0(this, 11));
            if (((C3305a) longExposureModule.mAppStateMgr).e) {
                InterfaceC1070g.impl().ifPresent(new H2(this, 14));
            }
            if (j10 < 0 && !longExposureModule.mIsButtonEnable) {
                longExposureModule.mIsButtonEnable = true;
                O0.impl().ifPresent(new P.a(23));
            }
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.f4() || (l0A = L0.a()) == null) {
                return;
            }
            l0A.tg(longExposureModule.mRecordingTime, null);
        }
    }

    public class b extends C3461e {
        public b(LongExposureModule longExposureModule) {
            super(longExposureModule);
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final boolean onShutterButtonClick(int i10) {
            Log.d(LongExposureModule.TAG, "onShutterButtonClick ", new Object[0]);
            LongExposureModule longExposureModule = LongExposureModule.this;
            if (longExposureModule.isBlockSnap() || !longExposureModule.mIsButtonEnable) {
                return false;
            }
            if (l4.C.q()) {
                Log.w(LongExposureModule.TAG, "onShutterButtonClick return, isLowStorageAtLastPoint", new Object[0]);
                return false;
            }
            if (com.android.camera.data.data.j.U(longExposureModule.mExposureMode)) {
                if (longExposureModule.mIsShooting && longExposureModule.mIsButtonEnable) {
                    longExposureModule.stopMagicStarShootingConfig();
                    return true;
                }
                Optional<a1> optionalImpl = a1.impl();
                if (!optionalImpl.isPresent() || optionalImpl.get().Z9(i10)) {
                    return false;
                }
                longExposureModule.startMagicStarShooting(i10);
                return super.onShutterButtonClick(i10);
            }
            if (longExposureModule.mIsShooting) {
                longExposureModule.mCameraManager.r().k1();
                longExposureModule.stopLongExposureShootingConfig();
                boolean zStartNormalCapture = longExposureModule.startNormalCapture(i10);
                longExposureModule.saveLongExposureConfig();
                if (!zStartNormalCapture) {
                    longExposureModule.onSaveFinish();
                }
                return zStartNormalCapture;
            }
            Optional<a1> optionalImpl2 = a1.impl();
            if (!optionalImpl2.isPresent() || optionalImpl2.get().Z9(i10)) {
                return false;
            }
            longExposureModule.mStarryExpTimes = null;
            longExposureModule.startLongExposureShooting(i10);
            return true;
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final boolean onShutterButtonLongClick() {
            return onShutterButtonClick(10);
        }
    }

    private void applyMagicStartShootingConfig(int i10) {
        e6.s sVar;
        this.mIsShooting = true;
        this.mIsButtonEnable = false;
        this.mModuleStateMgr.q(i10);
        CaptureResult captureResultA = this.mCameraManager.r().A();
        byte[] bArr = C0998h.D0(this.mCameraManager.getCapabilities()) ? (byte[]) d6.K.j(captureResultA, d6.I.t1, 47806) : (byte[]) d6.K.j(captureResultA, d6.I.f20842s1, 47806);
        int i11 = 7;
        if (bArr == null || bArr.length == 0) {
            sVar = new e6.s();
            sVar.f21644a = 7;
        } else {
            sVar = new e6.s();
            sVar.f21644a = 7;
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
            int i12 = byteBufferOrder.getInt();
            if (i12 > 0) {
                sVar.b = new s.a[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    s.a[] aVarArr = sVar.b;
                    s.a aVar = new s.a();
                    aVarArr[i13] = aVar;
                    aVar.f21645a = byteBufferOrder.getInt();
                    sVar.b[i13].b = byteBufferOrder.getInt();
                    Log.d("StarryExpTimes", "type: " + sVar.b[i13].f21645a + " expTime: " + sVar.b[i13].b, new Object[0]);
                }
            }
        }
        this.mStarryExpTimes = sVar;
        if (this.mTripodEnable && !isMutexTripod()) {
            i11 = 6;
        }
        sVar.f21644a = i11;
        this.mCameraManager.N().d(((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(this.mModuleIndex).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
        this.mCameraManager.r().q0();
    }

    private void applyStartShootingConfig(int i10) {
        this.mRecordingStartTime = SystemClock.uptimeMillis();
        this.mIsShooting = true;
        this.mIsButtonEnable = false;
        this.mModuleStateMgr.q(i10);
        this.mCameraManager.N().b(LONG_EXPOSURE_SHOOTING);
        P5.G gN = this.mCameraManager.N();
        gN.getClass();
        gN.f6521a.f6653a = q3.b.j().f27599a.c();
        gN.c().ifPresent(new C1006l(gN, 5));
        P5.G gN2 = this.mCameraManager.N();
        gN2.f6521a.f6754v3 = this.mRotationMatrix;
        gN2.c().ifPresent(new C1031y(gN2, 5));
        this.mCameraManager.r().q0();
    }

    @StringRes
    private int getTipHint(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            return R.string.f0z;
        }
        if (i10 == 0) {
            return (this.mTripodAsdEnable && Z.a.f().g("pref_camera_tripod_key", true)) ? R.string.f12 : R.string.f13;
        }
        if (i10 == 1) {
            return this.mIsSaving ? R.string.f14 : R.string.f11;
        }
        if (i10 != 4) {
            return 0;
        }
        return R.string.f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSaveFinish$4() {
        stopRecordingUIConfig();
        updateTips(this.mExposureMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startTimeRecording$5(c1 c1Var) {
        c1Var.setShow(true);
        c1Var.updateRecordingTimeStyle(false);
        c1Var.alertAiDetectTipHint(0, R.string.gox, -1L);
        c1Var.setRecordingTimeState(1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopRecordingUIConfig$2(O0 o02) {
        o02.onResume();
        o02.onFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAutoHibernationFirstRecordingTime$10(InterfaceC1070g interfaceC1070g) {
        interfaceC1070g.of(this.mRecordingTime, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRecordingTime$6(c1 c1Var) {
        c1Var.updateRecordingTime(this.mRecordingTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRecordingTime$7(InterfaceC1070g interfaceC1070g) {
        interfaceC1070g.E5(this.mRecordingTime, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTips$8(e1 e1Var, c1 c1Var) {
        if (e1Var == null || e1Var.getTipsState("speech_shutter_desc")) {
            return;
        }
        int i10 = this.mExposureMode;
        if (i10 == 0 || i10 == 1 || i10 == 4) {
            if (this.mIsShooting) {
                return;
            }
            c1Var.alertAiDetectTipHint(0, getTipHint(this.mExposureMode), -1L);
        } else if (c1Var.isCurrentRecommendTipText(R.string.f11) || c1Var.isCurrentRecommendTipText(R.string.f13) || c1Var.isCurrentRecommendTipText(R.string.f10) || c1Var.isCurrentRecommendTipText(R.string.f0z) || !this.mIsShooting) {
            c1Var.alertAiDetectTipHint(8, 0, -1L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSaveFinish() {
        Log.d(TAG, "onSaveFinish", new Object[0]);
        this.mIsSaving = false;
        this.mIsButtonEnable = true;
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0621s0(this, 18));
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().q0();
        }
    }

    private void startTimeRecording() {
        Log.d(TAG, "startTimeRecording", new Object[0]);
        e6.s sVar = this.mStarryExpTimes;
        if (sVar == null || sVar.a() != 0) {
            c1.impl().ifPresent(new a2.i(12));
        }
    }

    private void stopRecordingUIConfig() {
        Log.d(TAG, A.S.g(3, new StringBuilder("stopRecordingUIConfig: ")), new Object[0]);
        O0.impl().ifPresent(new Qc.c(26));
        c1.impl().ifPresent(new V1.v(22));
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Cf().y(De.a.f1929a);
        }
    }

    private void stopShootingConfig() {
        this.mIsShooting = false;
        this.mIsButtonEnable = true;
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        AutoLockManager.a().b();
        if (((C3305a) this.mAppStateMgr).e) {
            exitAutoHibernation();
        }
        InterfaceC1070g.impl().ifPresent(new C0534a2(0));
        playCameraSound(0);
        C1439d.f().r();
    }

    private void updateCountDownTimer() {
        if (this.mIsShooting) {
            CountDownTimer countDownTimer = this.mCountDownTimer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            long jA = this.mStarryExpTimes.a();
            Log.d(TAG, V1.A.c(jA, "getDuration: "), new Object[0]);
            this.mIsButtonEnable = false;
            a aVar = new a(jA);
            this.mCountDownTimer = aVar;
            aVar.start();
        }
    }

    private void updateRecordingTime() {
        if (this.mIsShooting) {
            this.mRecordingTime = Ti.b.e(SystemClock.uptimeMillis() - this.mRecordingStartTime);
            c1.impl().ifPresent(new C0740x0(this, 14));
            if (((C3305a) this.mAppStateMgr).e) {
                InterfaceC1070g.impl().ifPresent(new C0713o(this, 15));
            }
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(42, 500L);
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new C3.S());
    }

    @Override // com.android.camera.module.Camera2Module
    public long calculateTimeout() {
        return 60000L;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean canStartCount() {
        return !this.mIsShooting;
    }

    @Override // V3.InterfaceC1066e
    public boolean cancelCapture() {
        return false;
    }

    public void configFlash(int i10) {
        b0.D d = (b0.D) Z.a.a().v(b0.D.class);
        if (com.android.camera.data.data.j.U(i10)) {
            return;
        }
        d.setComponentValue(this.mModuleIndex, SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void exitAutoHibernation() {
        super.exitAutoHibernation();
        if (this.mIsShooting) {
            c1.impl().ifPresent(new Zc.c(9));
        }
    }

    @Override // com.android.camera.module.Camera2Module
    public C3461e genCameraAction() {
        return new b(this);
    }

    @Override // V3.InterfaceC1066e
    public boolean getAutoFinish() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public long getCaptureExposureTime() {
        if (this.mStarryExpTimes != null) {
            return r2.a();
        }
        return 0L;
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

    @Override // V3.InterfaceC1066e
    public int getDuration() {
        return 0;
    }

    public int getExposureMode() {
        return this.mExposureMode;
    }

    public boolean getIsButtonEnable() {
        return this.mIsButtonEnable;
    }

    @Override // V3.InterfaceC1066e
    public boolean getPressAnimationEnabled() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // V3.InterfaceC1066e
    public boolean getTripodAsdEnable() {
        return this.mTripodAsdEnable && com.android.camera.data.data.j.U(this.mExposureMode);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 != 42) {
            return super.handleMessage(i10, message);
        }
        updateRecordingTime();
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return this.mModuleStateMgr.isPaused() || this.mModuleStateMgr.M() || this.mCameraManager.D() == 0 || isInCountDown() || this.mIsShooting;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isLongExpCaptureInCaptureMode() {
        return isNeedDelaySound();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    public boolean isMutexTripod() {
        return !Z.a.f().g("pref_camera_tripod_key", true) || ((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(191).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }

    @Override // com.android.camera.module.Camera2Module
    public boolean isNeedDelaySound() {
        e6.s sVar = this.mStarryExpTimes;
        return sVar != null && sVar.a() > 0;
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

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return this.mIsShooting;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isSaving() {
        return this.mIsSaving;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return false;
    }

    public boolean needConfigStream(int i10, int i11) {
        return (com.android.camera.data.data.j.U(i10) && !com.android.camera.data.data.j.U(i11)) || (com.android.camera.data.data.j.U(i11) && !com.android.camera.data.data.j.U(i10));
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public boolean needFaceDetection() {
        return false;
    }

    @Override // com.xiaomi.camera.module.PhotoBase
    public boolean needPlayShutterSoundAndLoading() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionPause() throws Throwable {
        super.onActionPause();
        if (this.mIsShooting) {
            stopRecordingUIConfig();
        }
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (this.mIsShooting && com.android.camera.data.data.j.U(this.mExposureMode)) {
            this.mCameraManager.L0().ifPresent(new i1(18));
        }
        this.mIsButtonEnable = true;
        this.mIsShooting = false;
        this.mIsSaving = false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() throws Throwable {
        if (shouldReleaseLater()) {
            stopRecordingUIConfig();
            genCameraAction().onShutterButtonClick(10);
        }
        super.onActionStop();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.mExposureMode = ((b0.H) Z.a.a().v(b0.H.class)).i(191);
        this.mCameraManager.N().a(Byte.valueOf((byte) this.mExposureMode));
        this.mCallback.zh().m(true);
        configFlash(this.mExposureMode);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (!this.mIsButtonEnable) {
            return true;
        }
        if (isRecording()) {
            genCameraAction().onShutterButtonClick(10);
        }
        return super.onBackPressed();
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
        this.mCallback.zh().m(false);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) throws Throwable {
        super.onPictureTakenFinished(z4, j10, i10);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mCaptureStartTime;
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_ambilight";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        int i11 = this.mExposureMode;
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        iVar.a(new C4.a(i11, jCurrentTimeMillis, c3305a.e, c3305a.f28149g, getTripodAsdEnable()));
        iVar.d();
        this.mCameraManager.N().d(false);
        if (com.android.camera.data.data.j.U(this.mExposureMode)) {
            return;
        }
        onSaveFinish();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // V3.InterfaceC1066e
    public void onSceneModeSelect(int i10, int i11) {
        Log.d(TAG, C0644w3.i("onSceneModeSelect: ", i11), new Object[0]);
        if (needConfigStream(i10, i11)) {
            this.mCallback.ac(StartControl.create(191).setViewConfigType(2).setResetType(2).setNeedBlurAnimation(true));
        } else {
            this.mCameraManager.N().a(Byte.valueOf((byte) i11));
            this.mExposureMode = i11;
            AbstractC0984a abstractC0984aR = this.mCameraManager.r();
            if (abstractC0984aR != null && abstractC0984aR.q() != null) {
                abstractC0984aR.q0();
            }
        }
        configFlash(i11);
    }

    @Override // V3.InterfaceC1066e
    public void onShutterAnimationEnd() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (this.mIsShooting) {
            return;
        }
        super.onSingleTapUp(i10, i11, z4);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        if (this.mIsShooting) {
            keepAutoHibernation();
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onWindowFocusChanged(boolean z4) {
        Log.d(TAG, A.O.b("onWindowFocusChanged: ", z4), new Object[0]);
        if (z4 && this.mIsShooting) {
            keepAutoHibernation();
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (keyEvent.getRepeatCount() == 0 && z4 && this.mIsButtonEnable) {
            c1.impl().ifPresent(new Y1.d(12));
            if (str.equals(Global.getContext().getString(R.string.gcb)) && !this.mIsShooting) {
                this.mTimerBurst.xd(2, 160);
            } else {
                trackKeyShutterEvent(keyEvent, false, i10);
                genCameraAction().onShutterButtonClick(i10);
            }
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        g.a.f8386a.a(InterfaceC1066e.class, this);
    }

    public void saveLongExposureConfig() {
        Log.d(TAG, "onSaveStart", new Object[0]);
        this.mCameraManager.N().b(LONG_EXPOSURE_PREVIEW);
        this.mIsSaving = true;
        this.mIsButtonEnable = false;
        if (getExposureMode() == 1) {
            updateTips(this.mExposureMode);
        }
        InterfaceC1064d.impl().ifPresent(new Uc.b(19));
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "isSupportFaceAEStrategy", type = 2)
    public void setFaceAEStrategy() {
    }

    public void setIsButtonEnable(boolean z4) {
        this.mIsButtonEnable = z4;
    }

    @Override // com.android.camera.module.Camera2Module
    public void setupCameraDeviceForPreview(AbstractC0984a abstractC0984a) {
        super.setupCameraDeviceForPreview(abstractC0984a);
        int i10 = 256;
        if (com.android.camera.data.data.j.U(((b0.H) Z.a.a().v(b0.H.class)).i(this.mModuleIndex)) && !C0998h.a2(this.mCameraManager.getCapabilities())) {
            i10 = 35;
        }
        abstractC0984a.M0(i10);
        Log.d(TAG, "startPreview: set longexposure PictureFormat to " + i10, new Object[0]);
    }

    @Override // V3.InterfaceC1066e
    public boolean shouldDisableStopButton() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return this.mIsShooting && !com.android.camera.data.data.j.U(this.mExposureMode) && this.mIsButtonEnable;
    }

    public void startButtonAnimation() {
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.le(this);
            o0A.onStart();
        }
        e6.s sVar = this.mStarryExpTimes;
        int iA = sVar == null ? 0 : sVar.a();
        if (iA > 0) {
            animateCapture(iA);
        }
    }

    public void startLongExposureShooting(int i10) {
        Log.d(TAG, "startLongExposureShooting", new Object[0]);
        this.mCaptureStartTime = System.currentTimeMillis();
        applyStartShootingConfig(i10);
        startButtonAnimation();
        startTimeRecording();
        updateRecordingTime();
        keepScreenOn();
        keepAutoHibernation();
        AutoLockManager.a().c();
        j1.A9();
    }

    public void startMagicStarShooting(int i10) {
        Log.d(TAG, "startMagicStarShooting", new Object[0]);
        this.mCaptureStartTime = System.currentTimeMillis();
        applyMagicStartShootingConfig(i10);
        if (isNeedDelaySound()) {
            startButtonAnimation();
        }
        startTimeRecording();
        updateCountDownTimer();
        keepScreenOn();
        keepAutoHibernation();
        AutoLockManager.a().c();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void startTimerCapture(int i10) {
        if (com.android.camera.data.data.j.U(this.mExposureMode)) {
            startMagicStarShooting(10);
            super.startTimerCapture(i10);
        } else {
            this.mStarryExpTimes = null;
            startLongExposureShooting(10);
        }
    }

    public void stopLongExposureShootingConfig() {
        Log.d(TAG, "stopLongExposureShooting", new Object[0]);
        stopShootingConfig();
        this.mCameraManager.N().b(LONG_EXPOSURE_STOP);
    }

    public void stopMagicStarShootingConfig() {
        stopShootingConfig();
        stopRecordingUIConfig();
        updateTips(this.mExposureMode);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        g.a.f8386a.b(InterfaceC1066e.class, this);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernation() {
        boolean z4 = C3593b.f29847h;
        ((C3305a) this.mAppStateMgr).e = C3593b.C0436b.f29857a.e.u1() ? com.android.camera.data.data.h.g0(this.mModuleIndex) : com.android.camera.data.data.h.f0(this.mModuleIndex);
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernationFirstRecordingTime() {
        InterfaceC1070g.impl().ifPresent(new C0739x(this, 12));
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void updateFlashPreference() {
        super.updateFlashPreference();
        if (com.android.camera.data.data.j.U(this.mExposureMode)) {
            updatePreferenceInWorkThread(59);
        }
    }

    @Override // com.android.camera.module.Camera2Module
    @JacocoIgnore(ignore = false, key = "enableLongExposureMode", type = 0)
    public void updateOnTripMode() {
        super.updateOnTripMode();
        this.mTripodEnable = !isMutexTripod() && this.mTripodAsdEnable;
        Log.d(TAG, "tripodEnabled: " + this.mTripodEnable + ", shooting: " + this.mIsShooting, new Object[0]);
        if (com.android.camera.data.data.j.U(this.mExposureMode)) {
            this.mCameraManager.N().a(Byte.valueOf((byte) (this.mTripodEnable ? 5 : 0)));
        }
    }

    @Override // V3.InterfaceC1066e
    public void updateTips(int i10) {
        c1.impl().ifPresent(new C0551e(1, this, e1.a()));
    }

    public void updateTripodAsdEnable(boolean z4) {
        this.mTripodAsdEnable = z4;
        updatePreferenceInWorkThread(59);
    }
}
