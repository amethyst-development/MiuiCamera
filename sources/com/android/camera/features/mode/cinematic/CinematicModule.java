package com.android.camera.features.mode.cinematic;

import A.RunnableC0616r0;
import A.RunnableC0621s0;
import A3.C0681f0;
import Bg.l;
import C3.C0797z;
import Ge.a;
import Ib.i;
import N5.C0956e;
import P5.AbstractC0984a;
import S3.g;
import V3.B;
import V3.InterfaceC1087o0;
import V3.InterfaceC1103x;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.AudioSystem;
import android.media.CamcorderProfile;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.U;
import c2.k;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.K;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.google.android.exoplayer2.util.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.schedulers.Schedulers;
import j3.C2791b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;
import o5.C3090f;
import s3.C3305a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CinematicModule extends VideoModule implements InterfaceC1103x {
    public static final double REAL_CINEMATIC_RATIO = 2.4d;
    private static final String TAG = "CinematicModule";
    String mAlgoStatus;
    String mFocusType;
    private boolean mNeedCinematicLockTip = true;
    private boolean mNeedCinematicUnlockTip = true;
    private boolean mHasDoubleTaped = false;

    private VideoBase.e getTagListener(VideoBase.e eVar) {
        return new k(this, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTagListener$7(VideoBase.e eVar, List list) {
        if (eVar != null) {
            list.add(new C2791b.a("com.xiaomi.cinematic", null, C2791b.b(this.mUserRecordSetting.f15722z)));
            eVar.a(list);
        }
    }

    private /* synthetic */ void lambda$onDoubleTap$3(Rect rect, AbstractC0984a abstractC0984a) {
        abstractC0984a.U0(this.mModuleIndex, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDoubleTap$4(Rect rect, AbstractC0984a abstractC0984a) {
        abstractC0984a.V0(rect, this.mModuleIndex, (byte) 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSingleTapUp$6(Rect rect, boolean z4, AbstractC0984a abstractC0984a) {
        abstractC0984a.V0(rect, this.mModuleIndex, (byte) (z4 ? 3 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$8() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$9() {
        AudioSystem.setParameters("video_rotation=" + ((C3305a) this.mAppStateMgr).f28147c);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        v.B();
        bVar.a(new C0797z());
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void applyTags(@NonNull VideoBase.e eVar) {
        super.applyTags(getTagListener(eVar));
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // V3.InterfaceC1103x
    public void enableResetTouchAf(boolean z4) {
        if (!z4 || this.mOnlyAfLocked) {
            return;
        }
        this.mCameraManager.I0().v0(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getVideoModuleColorSpace();
    }

    @Override // com.android.camera.module.VideoModule
    @NonNull
    public String getEvKey() {
        return "pref_qc_camera_cinematic_exposure_value_key";
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new C0956e(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isIgnoreSingleTap() {
        v.B();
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

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean isReceiveDoubleTap() {
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase
    public void lockAEAF() {
        this.mCameraManager.I0().h0(true);
        this.mOnlyAfLocked = true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public boolean needDrawFace() {
        return false;
    }

    @Override // V3.InterfaceC1103x
    public boolean needLockTip() {
        return this.mNeedCinematicLockTip;
    }

    @Override // V3.InterfaceC1103x
    public boolean needUnlockTip() {
        return this.mNeedCinematicUnlockTip && this.mHasDoubleTaped;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        if (isDeparted()) {
            Log.w(TAG, "MODE_CINEMATIC isDeparted");
            return;
        }
        v.B();
        v.y();
        final float fFloatValue = Float.valueOf(v.i0()).floatValue();
        B.impl().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.cinematic.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((B) obj).Cc(fFloatValue);
            }
        });
        this.mNeedCinematicLockTip = true;
        this.mNeedCinematicUnlockTip = true;
        this.mHasDoubleTaped = false;
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.b(De.d.e);
        }
        Z.a.i().m("pref_cinematic_intell_dolly_in_anime", false);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onDoubleTap(MotionEvent motionEvent) {
        Log.d(TAG, "onDoubleTap");
        if (this.mModuleStateMgr.isPaused() || !isSessionReady() || hasCameraException() || this.mRecordRuntimeInfo.f15800g || !isInTapableRect((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        if (!this.mHasDoubleTaped) {
            this.mHasDoubleTaped = true;
        }
        this.mDoubleTapedTime = System.currentTimeMillis();
        this.mCameraManager.I0().v0(true);
        Rect rectCalculateTouchArea = calculateTouchArea(new Point((int) motionEvent.getX(), (int) motionEvent.getY()));
        Log.d(TAG, "onDoubleTap rect " + rectCalculateTouchArea);
        v.B();
        this.mCameraManager.L0().ifPresent(new C0681f0(3, this, rectCalculateTouchArea));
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.e);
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, final boolean z4) {
        if (this.mModuleStateMgr.isPaused() || !isSessionReady() || hasCameraException() || this.mRecordRuntimeInfo.f15800g) {
            return;
        }
        if (!this.mCameraManager.i0()) {
            com.android.camera.log.Log.w(TAG, "onSingleTapUp: frame not available", new Object[0]);
            return;
        }
        if (handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        v.B();
        unlockAEAF();
        InterfaceC1087o0.impl().ifPresent(new Y1.d(5));
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        if (o.A(this.mModuleIndex)) {
            int i12 = point.x;
            int i13 = point.y;
            setTrackRect(new Rect(i12 - 10, i13 - 10, i12 + 10, i13 + 10), 3);
        }
        this.mCameraManager.I0().onSingleTapUp(point.x, point.y, z4);
        final Rect rectCalculateTouchArea = calculateTouchArea(new Point(i10, i11));
        Log.d(TAG, "onSingle rect " + rectCalculateTouchArea);
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.A();
        this.mCameraManager.L0().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.cinematic.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f13096a.lambda$onSingleTapUp$6(rectCalculateTouchArea, z4, (AbstractC0984a) obj);
            }
        });
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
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
        super.registerProtocol();
        g.a.f8386a.a(InterfaceC1103x.class, this);
    }

    @Override // V3.InterfaceC1103x
    public void setAlgoStatus(String str) {
        this.mAlgoStatus = str;
    }

    @Override // V3.InterfaceC1103x
    public void setFocusType(String str) {
        this.mFocusType = str;
    }

    @Override // V3.InterfaceC1103x
    public void setNeedLockTip(boolean z4) {
        this.mNeedCinematicLockTip = z4;
    }

    @Override // V3.InterfaceC1103x
    public void setNeedUnlockTip(boolean z4) {
        this.mNeedCinematicUnlockTip = z4;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void setOrientationParameter() {
        if (isDeparted()) {
            return;
        }
        if (this.mCameraManager.r() != null && ((C3305a) this.mAppStateMgr).f28147c != -1) {
            if (this.mPreviewing) {
                updatePreferenceInWorkThread(35);
            } else {
                l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0616r0(this, 16));
            }
            l.u(Schedulers.io(), new RunnableC0621s0(this, 16));
        }
        this.mAiAudio.f15741l = ((C3305a) this.mAppStateMgr).f28147c;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void startVideoRecording() {
        super.startVideoRecording();
        InterfaceC1087o0.impl().ifPresent(new Uc.b(7));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public boolean stopVideoRecording(boolean z4) {
        if (!super.stopVideoRecording(z4)) {
            return false;
        }
        this.mNeedCinematicLockTip = true;
        this.mNeedCinematicUnlockTip = true;
        this.mHasDoubleTaped = false;
        InterfaceC1087o0.impl().ifPresent(new Qc.c(13));
        i iVar = new i();
        iVar.f3746a = "M_movie_";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new X4.a(this.mFocusType, this.mAlgoStatus, this.mModuleIndex));
        iVar.d();
        Z.a.i().m("pref_cinematic_intell_dolly_is_double_click", false);
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        return false;
    }

    public boolean supportRealCinematicRatio() {
        return ((U) Z.a.a().v(U.class)).getComponentValue(this.mModuleIndex).equals("2.39x1_new");
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        g.a.f8386a.b(InterfaceC1103x.class, this);
    }

    @Override // com.android.camera.module.VideoBase
    public void unlockAEAF() {
        super.unlockAEAF();
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().h0(false);
        }
        this.mOnlyAfLocked = false;
    }

    @Override // com.android.camera.module.VideoModule
    public void updatePictureAndPreviewSize() {
        CamcorderProfile camcorderProfile = this.mUserRecordSetting.f15706j;
        double d = ((double) camcorderProfile.videoFrameWidth) / ((double) camcorderProfile.videoFrameHeight);
        if (supportRealCinematicRatio()) {
            CamcorderProfile camcorderProfile2 = this.mUserRecordSetting.f15706j;
            camcorderProfile2.videoFrameHeight = (int) (((double) camcorderProfile2.videoFrameWidth) / 2.4d);
            d = 2.4d;
        }
        updateVideoSize(d);
        updatePictureSize(d, this.mUserRecordSetting.f15701c);
        updatePreviewSize(d, this.mUserRecordSetting.f15701c);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
