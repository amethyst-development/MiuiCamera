package com.xiaomi.milive.mode;

import A.C0581k;
import A.C0586l;
import A.C0624s3;
import A.C0644w3;
import A.E1;
import A.F;
import A.H0;
import A.K0;
import A.N;
import A.N3;
import A.O;
import A.P1;
import A.RunnableC0556f;
import A.RunnableC0567h0;
import A.S;
import A.W;
import A.r;
import A3.C0665b0;
import A3.C0713o;
import A3.C0714o0;
import A3.H;
import A3.U;
import Bg.l;
import Ge.a;
import Jg.i;
import L9.f;
import N5.s;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1008m;
import P5.W0;
import Qc.w;
import Rc.g;
import Rc.j;
import S3.g;
import V1.x;
import V3.B;
import V3.F0;
import V3.I;
import V3.InterfaceC1065d0;
import V3.InterfaceC1071g0;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.O0;
import V3.R0;
import V3.c1;
import V3.i1;
import V3.x1;
import X3.e;
import Xb.t;
import a4.d;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.AudioManager;
import android.media.Image;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleRegistry;
import c5.C1426a;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.data.data.h;
import com.android.camera.data.data.m;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.p;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.C1540c;
import com.android.camera.module.G;
import com.android.camera.module.K;
import com.android.camera.module.h0;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera.module.video.D;
import com.android.camera.module.video.u;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.data.VideoSegmentBean;
import com.xiaomi.recordmediaprocess.SystemUtil;
import d0.C2190c;
import f0.Q;
import f0.d0;
import j6.C2797b;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import o5.C3090f;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import s3.InterfaceC3314j;
import v3.C3470n;
import v9.C3497a;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class MiLiveMasterModule extends BaseModule implements G, AbstractC0984a.f, InterfaceC1088p, InterfaceC1071g0, LifecycleOwner, AbstractC0984a.i {
    private static final long CAPTURE_THRESHOLD = 500;
    private static final int MAS_APP_ON_HIBERNATE = 257;
    private static final int MSG_WAIT_SHUTTER_SOUND_FINISH = 256;
    private static final long START_RECORDING_OFFSET = 300;
    private static final long START_RECORDING_OFFSET_MUSIC_BACKGROUND = 500;
    private static HashSet<Integer> mHeldLibObjSet = new HashSet<>();
    private boolean isPauseFromRelease;
    private boolean m3ALocked;
    private String mBaseFileName;
    private Rc.a mLiveConfigChanges;
    private int mOldOriginVolumeStream;
    private long mOnResumeTime;
    private long mTouchFocusStartingTime;
    private Size mVideoSize;
    private final String TAG = "MiLiveMasterModule@" + hashCode();
    private LifecycleRegistry mLifecycleRegistry = new LifecycleRegistry(this);
    private int mQuality = 6;
    private final u mRecordRuntimeInfo = new u();
    private long mCaptureTime = 0;
    private g.a mRecorderListener = new a();
    protected SensorStateManager.p mSensorStateListener = new b();
    private LiveMasterProcessing mLiveMasterProcessing = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);

    public class a implements g.a {
        public a() {
        }
    }

    public class b implements SensorStateManager.p {
        public b() {
        }

        @Override // com.android.camera.SensorStateManager.p
        @JacocoForceIgnore
        public final void a(double d) {
            if (((Boolean) InterfaceC1087o0.impl().map(new C0581k(19)).orElse(Boolean.FALSE)).booleanValue()) {
                return;
            }
            MiLiveMasterModule miLiveMasterModule = MiLiveMasterModule.this;
            if (((BaseModule) miLiveMasterModule).mModuleStateMgr.isPaused() || !i.t(System.currentTimeMillis(), miLiveMasterModule.mTouchFocusStartingTime, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || miLiveMasterModule.is3ALocked() || ((BaseModule) miLiveMasterModule).mCameraManager.I0() == null || !((BaseModule) miLiveMasterModule).mCameraManager.I0().L0()) {
                return;
            }
            MiLiveMasterModule.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            MiLiveMasterModule miLiveMasterModule = MiLiveMasterModule.this;
            return ((BaseModule) miLiveMasterModule).mModuleStateMgr.w() && ((BaseModule) miLiveMasterModule).mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            MiLiveMasterModule miLiveMasterModule = MiLiveMasterModule.this;
            if (z4) {
                f10 = ((C3305a) ((BaseModule) miLiveMasterModule).mAppStateMgr).f28147c;
            }
            ((C3305a) ((BaseModule) miLiveMasterModule).mAppStateMgr).d = f10;
            if (((BaseModule) miLiveMasterModule).mCameraManager.D() != 3 || ((BaseModule) miLiveMasterModule).mModuleStateMgr.g()) {
                EffectController.q().K(miLiveMasterModule.getShootRotation(((C3305a) ((BaseModule) miLiveMasterModule).mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (((BaseModule) MiLiveMasterModule.this).mModuleStateMgr.isPaused() || !o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }

        @Override // com.android.camera.SensorStateManager.p
        @JacocoForceIgnore
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Log.d(MiLiveMasterModule.this.TAG, "onSensorChanged: ", new Object[0]);
        }
    }

    private String createName(long j10, int i10) {
        if (i10 <= 0) {
            this.mBaseFileName = new SimpleDateFormat(Global.getContext().getString(R.string.gvc), Locale.ENGLISH).format(new Date(j10));
        }
        return this.mBaseFileName;
    }

    private boolean doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 == null || !k10.isActivityPaused()) {
            return false;
        }
        this.mCallback.a1();
        this.mCallback.sf(this, true);
        return true;
    }

    private void initLiveConfig() {
        S3.g gVar = g.a.f8386a;
        Rc.a aVar = (Rc.a) gVar.c(Rc.a.class);
        this.mLiveConfigChanges = aVar;
        if (aVar == null) {
            getModuleCallback().H4().f(Rc.a.class);
            Rc.a aVar2 = (Rc.a) gVar.c(Rc.a.class);
            this.mLiveConfigChanges = aVar2;
            aVar2.W();
        }
        this.mLiveConfigChanges.q7();
        this.mLiveConfigChanges.m(this.mRecorderListener);
        Rc.a aVar3 = this.mLiveConfigChanges;
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        aVar3.onOrientationChanged(c3305a.f28147c, c3305a.b, 0);
    }

    private boolean isBeautyPanelShow() {
        return ((Boolean) InterfaceC1065d0.impl().map(new H(23)).orElse(Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    @JacocoIgnore(ignore = false, key = "isSupportedMovieSolid", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isEisOn() {
        if (this.mCameraManager.x0()) {
            if (C0998h.E0(this.mQuality, 30, this.mCameraManager.getCapabilities())) {
                if (h.C0() && C0998h.M0(this.mCameraManager.getCapabilities())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isBeautyPanelShow$6(InterfaceC1065d0 interfaceC1065d0) {
        return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 4018));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$8() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNewUriArrived$13(String str, Uri uri, j jVar) {
        ContentValues contentValuesI = jVar.i();
        if (contentValuesI == null) {
            return;
        }
        String asString = contentValuesI.getAsString("title");
        String asString2 = contentValuesI.getAsString("_data");
        Log.d(this.TAG, N.g("newUri: ", str, " | ", asString), new Object[0]);
        if (asString.equals(str)) {
            jVar.g(uri, asString2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNewUriArrived$14(String str, Uri uri) {
        j.impl().ifPresent(new f(2, this, str, uri));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareWorkSpaceRecording$0(O0 o02) {
        o02.le(this);
        o02.onStart();
        o02.onPause();
        boolean zV = com.android.camera.data.data.j.V();
        if (!zV || !h.T0(getModuleIndex())) {
            d.impl().ifPresent(new F(29));
        }
        if (zV && h.T0(getModuleIndex())) {
            d.impl().ifPresent(new Zc.c(28));
        }
        x1.impl().ifPresent(new r(16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetToIdle$15(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetToIdle$16(B b4) {
        this.mLiveMasterProcessing.setEspDisplay(false);
        b4.i7(181);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeVideoRecording$5(e eVar) {
        if (isBeautyPanelShow()) {
            eVar.A6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$10() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$startPreview$1(InterfaceC1065d0 interfaceC1065d0) {
        return Boolean.valueOf(interfaceC1065d0.Wb(7, 215));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPreview$2() {
        getZoomManager().x2(true);
        getZoomManager().d1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$4(FragmentActivity fragmentActivity) {
        this.mOldOriginVolumeStream = fragmentActivity.getVolumeControlStream();
        fragmentActivity.setVolumeControlStream(3);
    }

    public static synchronized void loadLibs(Context context, int i10) {
        try {
            if (mHeldLibObjSet.isEmpty()) {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.D0() || c3593b.B0()) {
                    System.loadLibrary("miffmpeg");
                    System.loadLibrary("MiVideoSDK");
                } else {
                    System.loadLibrary("ffmpeg");
                    System.loadLibrary("c++_shared");
                    System.loadLibrary("record_video");
                    SystemUtil.Init(context, 50011);
                }
            }
            mHeldLibObjSet.add(Integer.valueOf(i10));
            Log.d("MiLiveModule", "loadLibs held lib objects : " + mHeldLibObjSet.size(), new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void pauseVideoRecording(boolean z4) {
        if (!this.mModuleStateMgr.w() || this.mLiveConfigChanges == null) {
            return;
        }
        Log.d(this.TAG, O.b("pauseVideoRecording formRelease ", z4), new Object[0]);
        if (!this.mLiveConfigChanges.v() && !z4) {
            Log.d(this.TAG, "too fast to pause recording.", new Object[0]);
            return;
        }
        T4.a.b("mi_live_pause_recording");
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onPause();
        } else {
            Log.d(this.TAG, "recordState pause fail~", new Object[0]);
        }
        this.mLiveConfigChanges.j();
        this.isPauseFromRelease = z4;
    }

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f9993m);
        updatePreferenceTrampoline(71);
    }

    private void resetExternalProcessor() {
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Cf().D(null);
            this.mCallback.Cf().requestRender();
            this.mCallback.H4().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetToIdle() {
        Log.d(this.TAG, "resetToIdle", new Object[0]);
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.reset();
        }
        j.impl().ifPresent(new p(23));
        ((C2190c) Z.a.g().v(C2190c.class)).b(null, this.mCallback.hashCode());
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onFinish();
        }
        getActivityOpt().ifPresent(new P1(this, 23));
        resetZoomPreview();
        LiveMasterProcessing liveMasterProcessing = this.mLiveMasterProcessing;
        if (liveMasterProcessing != null) {
            liveMasterProcessing.setCurrentWorkspaceItem(null);
        }
        if (doLaterReleaseIfNeed()) {
            Log.d(this.TAG, "onReviewDoneClicked -- ", new Object[0]);
            return;
        }
        if (this.mLiveMasterProcessing.isEspDisplayOn() && !com.android.camera.data.data.j.I()) {
            B.impl().ifPresent(new H0(this, 25));
        }
        if (this.mCameraManager.r() != null) {
            if (this.mCameraManager.r().Z()) {
                resumePreview();
            } else {
                startPreview();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetZoomPreview() {
        getZoomManager().x2(isRecordingPaused() || isRecording());
        getZoomManager().i1();
    }

    private void resumeVideoRecording() {
        if (!this.mModuleStateMgr.w() || this.mLiveConfigChanges == null) {
            return;
        }
        e.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.g(this, 3));
        T4.a.c("mi_live_resume_recording", this.mLiveMasterProcessing.isInWorkSpaceRecording() ? "draft_page" : "pause_page");
        getZoomManager().x2(true);
        getZoomManager().d1();
        this.mLiveConfigChanges.n();
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onResume();
        } else {
            Log.d(this.TAG, "recordState resume fail~", new Object[0]);
        }
    }

    private void setOrientation(int i10, int i11) {
        if (i10 == -1) {
            return;
        }
        ((C3305a) this.mAppStateMgr).f28147c = i10;
        checkActivityOrientation();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (((C3305a) interfaceC3306b).b != i11) {
            ((C3305a) interfaceC3306b).b = i11;
            setOrientationParameter();
        }
    }

    private void setOrientationParameter() {
        if (isDeparted() || this.mCameraManager.r() == null || ((C3305a) this.mAppStateMgr).f28147c == -1) {
            return;
        }
        if (this.mCameraManager.i0() && this.mCameraManager.D() == 1) {
            updatePreferenceInWorkThread(35);
        } else {
            l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0556f(this, 27));
        }
    }

    private void showReview() {
        ContentValues contentValuesGenContentValues = genContentValues(2, 0, false);
        contentValuesGenContentValues.put("is_pending", (Integer) 1);
        j.impl().ifPresent(new K0(contentValuesGenContentValues, 27));
    }

    @MainThread
    private void startVideoRecording() {
        LogK.i(this.TAG, "MiLive startVideoRecording");
        this.mCameraManager.a1(true);
        trackGeneralInfo(false, getModuleState().G(), false, 0, Boolean.valueOf(this.m3ALocked));
        keepScreenOn();
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar == null) {
            return;
        }
        aVar.B();
        O0 o0A = O0.a();
        o0A.le(this);
        this.mRecordRuntimeInfo.f15799f = true;
        this.mLiveConfigChanges.e();
        T4.a.b("mi_live_start_recording");
        getActivityOpt().ifPresent(new C0713o(this, 25));
        C1439d.f().r();
        lockScreenOrientation(true);
        o0A.onStart();
        getZoomManager().x2(true);
        getZoomManager().d1();
        listenPhoneState(true);
    }

    public static synchronized void unloadLibs(int i10) {
        mHeldLibObjSet.remove(Integer.valueOf(i10));
        Log.d("MiLiveModule", "unloadLibs held lib objects : " + mHeldLibObjSet.size(), new Object[0]);
        if (mHeldLibObjSet.isEmpty()) {
            SystemUtil.UnInit();
        }
    }

    private void updateBeauty() {
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (!com.android.camera.data.data.j.F(this.mModuleIndex, false) && !d0Var.f21817p) {
            ((b0.N) Z.a.a().v(b0.N.class)).h(this.mModuleIndex, true);
        }
        if (getModuleState().G() == null) {
            getModuleState().p(new C1497p());
        }
        h.X(getModuleState().G(), this.mCameraManager.getCapabilities(), this.mModuleIndex);
        Log.d(this.TAG, "updateBeauty(): " + getModuleState().G(), new Object[0]);
        this.mCameraManager.N().q(getModuleState().G());
        updateFaceAgeAnalyze();
    }

    private void updateDeviceOrientation() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    private void updateFilter() {
        int iK = h.K();
        Log.v(this.TAG, "updateFilter: 0x" + Integer.toHexString(iK));
        EffectController.q().L(iK);
    }

    private void updateFocusMode() {
        this.mCameraManager.a0(this.mCameraManager.I0().a0(getFocusMode()));
    }

    private void updateFpsRange() {
        this.mCameraManager.N().J(new Range<>(30, 30));
    }

    @JacocoIgnore(ignore = false, key = "needShowKaleidoscope", type = 0)
    private void updateKaleidoscope() {
        EffectController.q().P(((Q) Z.a.i().v(Q.class)).g());
    }

    private void updatePictureAndPreviewSize() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List listC0 = capabilities.c0(capabilities.b, SurfaceTexture.class);
        this.mLiveConfigChanges.getClass();
        int iG = h.G(this.mCameraManager.r().f6950a, this.mModuleIndex);
        this.mQuality = iG;
        if (iG == 6) {
            this.mVideoSize = new Size(1920, 1080);
        } else {
            this.mVideoSize = new Size(1280, 720);
        }
        this.mCameraManager.p0(C3470n.e(listC0, 1.7777777f, this.mVideoSize.getWidth(), this.mVideoSize.getHeight()));
        Log.d(this.TAG, "previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.Y(interfaceC3314j.L());
        this.mCameraManager.r().v0(this.mCameraManager.L());
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjust", type = 2)
    private void updateVideoBokeh() {
        float fP = v.p();
        if (this.mCameraManager.x0()) {
            Log.i(this.TAG, S.e(fP, "frontVideoBokeh: "), new Object[0]);
            this.mCameraManager.N().c0(fP);
        } else {
            int i10 = (int) fP;
            Log.i(this.TAG, C0644w3.i("backVideoBokeh: ", i10), new Object[0]);
            this.mCameraManager.N().b0(i10);
        }
    }

    private void updateVideoStabilization() {
        if (isDeviceAndModuleAlive()) {
            if (!isEisOn()) {
                Log.d(this.TAG, "videoStabilization: OIS", new Object[0]);
                this.mCameraManager.N().B(false);
                this.mCameraManager.N().C(true);
                this.mCallback.Cf().m(1.0f, 1.0f);
                return;
            }
            Log.d(this.TAG, "videoStabilization: EIS", new Object[0]);
            this.mCameraManager.N().C(false);
            this.mCameraManager.N().B(true);
            if (C0998h.M0(this.mCameraManager.getCapabilities())) {
                return;
            }
            this.mCallback.Cf().m(0.8f, 0.8f);
        }
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void checkDisplayOrientation() {
        if (isCreated()) {
            super.checkDisplayOrientation();
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().f0(this.mCameraManager.l());
            }
        }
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
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().D0(null);
            this.mCameraManager.r().b = null;
            this.mCameraManager.r().J0(null);
            this.mCameraManager.r().l1(true);
            this.mCameraManager.R0(null);
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().l0(false);
            this.mCameraManager.I0().destroy();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 2) {
            updateFilter();
        } else if (i10 == 3) {
            getCameraManager().F(false);
        } else if (i10 == 19) {
            updateFpsRange();
        } else if (i10 != 20) {
            if (i10 == 24) {
                getZoomManager().v2();
            } else if (i10 == 25) {
                focusCenter();
            } else if (i10 != 34) {
                if (i10 == 35) {
                    updateDeviceOrientation();
                } else if (i10 != 47 && i10 != 48 && i10 != 54) {
                    if (i10 != 55) {
                        switch (i10) {
                            case 9:
                                updateAntiBanding(o.b());
                                break;
                            case 10:
                                updateFlashPreference();
                                break;
                            case 11:
                            case 42:
                            case 50:
                            case 79:
                            case 87:
                                break;
                            case 12:
                                setEvValue();
                                break;
                            case 13:
                                this.mCameraManager.p();
                                updateBeauty();
                                break;
                            case 14:
                                updateFocusMode();
                                break;
                            case 71:
                                updateKaleidoscope();
                                break;
                            case 95:
                                initializeMetaDataCallback(this);
                                break;
                            case 104:
                                getApertureManager().s();
                                break;
                            case 114:
                                getExposureModeManager().m();
                                break;
                            case 51966:
                                updateSessionParams();
                                break;
                            default:
                                switch (i10) {
                                    case 29:
                                        this.mCameraManager.V0();
                                        break;
                                    case 30:
                                        break;
                                    case 31:
                                        updateVideoStabilization();
                                        break;
                                    default:
                                        switch (i10) {
                                            case 66:
                                                updateThermalLevel();
                                                break;
                                            case 67:
                                                updateVideoBokeh();
                                                break;
                                            case 68:
                                                break;
                                            case 69:
                                                this.mCameraManager.c1(i10);
                                                break;
                                            default:
                                                switch (i10) {
                                                    case 137:
                                                        updateSoftLightRing();
                                                        break;
                                                    case 138:
                                                        updateESPDisplay();
                                                        break;
                                                    case 139:
                                                        updateOpMode();
                                                        break;
                                                    default:
                                                        return super.consumePreference(i10);
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        updateModuleRelated();
                    }
                }
            }
        }
        return true;
    }

    @Override // com.android.camera.module.G
    public void doReverse() {
        if (this.mLiveConfigChanges == null || isRecording()) {
            return;
        }
        LogU.i(this.TAG, "doReverse");
        this.mLiveConfigChanges.x();
        Rc.f.impl().ifPresent(new a2.i(24));
        if (this.mLiveConfigChanges.Kg() == 0) {
            InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
            if (interfaceC1072hA != null) {
                interfaceC1072hA.s1();
            }
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.onFinish();
                resetZoomPreview();
            }
            stopVideoRecording(false, false);
            resetZoomPreview();
            onReviewCancelClicked();
            Rc.f.impl().ifPresent(new x(27));
        }
    }

    public ContentValues genContentValues(int i10, int i11, boolean z4) {
        String string;
        String strCreateName = createName(System.currentTimeMillis(), i11);
        if (i11 > 0) {
            Locale locale = Locale.ENGLISH;
            strCreateName = androidx.concurrent.futures.a.g(strCreateName, C0644w3.i("_", i11));
        }
        StringBuilder sbG = androidx.constraintlayout.core.a.g(strCreateName);
        sbG.append(D.a(i10));
        String string2 = sbG.toString();
        String strB = D.b(i10);
        if (z4) {
            StringBuilder sb2 = new StringBuilder();
            String str = l4.C.f23455i;
            sb2.append(str);
            sb2.append('/');
            sb2.append(string2);
            string = sb2.toString();
            t.k(new File(W.h(androidx.constraintlayout.core.a.g(str), File.separator, ".nomedia")));
        } else {
            string = l4.C.f23452f + '/' + string2;
        }
        Log.v(this.TAG, "genContentValues: path=" + string);
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", strCreateName);
        contentValues.put("_display_name", string2);
        contentValues.put("mime_type", strB);
        contentValues.put("_data", string);
        contentValues.put("resolution", this.mVideoSize.getWidth() + "x" + this.mVideoSize.getHeight());
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        contentValues.put("save_cover", Boolean.TRUE);
        contentValues.put("relative_path", "DCIM/Camera/");
        contentValues.put("is_pending", (Integer) 1);
        return contentValues;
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

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, F3.r.b
    public int getFocusMode() {
        return 3;
    }

    @Override // com.android.camera.module.BaseModule, androidx.view.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // com.android.camera.module.J
    public c1.o getModuleDeviceParam() {
        int i10 = this.mModuleIndex;
        int iG0 = this.mCameraManager.G0();
        int actualCameraId = this.mCameraManager.getActualCameraId();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean zIsEisOn = isEisOn();
        c1.p pVar = new c1.p();
        pVar.f11627c = actualCameraId;
        pVar.b = iG0;
        pVar.f11626a = i10;
        pVar.d = capabilities;
        pVar.e = zIsEisOn;
        pVar.f11631i = false;
        pVar.f11632j = false;
        pVar.f11629g = false;
        pVar.f11628f = false;
        pVar.f11630h = false;
        pVar.f11633k = false;
        return pVar;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new s(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.j(25));
            return true;
        }
        if (i10 == 4) {
            checkActivityOrientation();
            if (SystemClock.uptimeMillis() - this.mOnResumeTime >= 5000) {
                return true;
            }
            this.mHandler.sendEmptyMessageDelayed(4, 100L);
            return true;
        }
        if (i10 == 9) {
            getActivityOpt().ifPresent(new Y1.d(27));
            return true;
        }
        if (i10 == 17) {
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(3);
            getWindowOpt().ifPresent(new C1615j(6));
            this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
            return true;
        }
        if (i10 == 31) {
            setOrientationParameter();
            return true;
        }
        if (i10 == 51) {
            onCameraOpenedFail();
            return true;
        }
        if (i10 == 256) {
            startVideoRecording();
            return true;
        }
        if (i10 != 257) {
            return super.handleMessage(i10, message);
        }
        j.impl().ifPresent(new M(4));
        return true;
    }

    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
    }

    @JacocoForceIgnore
    public boolean is3ALocked() {
        return this.m3ALocked;
    }

    public boolean isAEAFLockSupported() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return (!C3593b.u() || (i10 = this.mModuleIndex) != 190 || h.A0(i10) || this.mRecordRuntimeInfo.f15799f || this.mCameraManager.x0() || isRecording() || isRecordingPaused()) ? false : true;
    }

    public boolean isCanExitModule() {
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar == null) {
            return false;
        }
        int iS = aVar.s();
        return iS == 0 || iS == 1;
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return isRecording();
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
    public boolean isMiLiveRecording() {
        Handler handler = this.mHandler;
        if (handler == null || !handler.hasMessages(256)) {
            return this.mRecordRuntimeInfo.f15799f;
        }
        return true;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isNeedMute() {
        return isRecording();
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // V3.R0
    public boolean isPrepareRecording() {
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(256)) {
            return true;
        }
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar == null) {
            return false;
        }
        int iS = aVar.s();
        Log.d(this.TAG, C0644w3.i("isPrepareRecording(): state = ", iS), new Object[0]);
        return iS == 4;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(256)) {
            return true;
        }
        Rc.a aVar = this.mLiveConfigChanges;
        return aVar != null && aVar.s() == 2;
    }

    @Override // V3.R0
    public boolean isRecordingPaused() {
        Rc.a aVar = this.mLiveConfigChanges;
        return aVar != null && aVar.s() == 3;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isSaving() {
        return ((Boolean) j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isSelectingCapturedResult() {
        return ((Boolean) j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isShowAeAfLockIndicator() {
        return this.m3ALocked;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isShowCaptureButton() {
        return isSupportTapShoot();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isSupportTapShoot() {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        Handler handler;
        return this.mCameraManager.D() != 3 && !this.mCameraManager.x0() && this.mCameraManager.i0() && ((handler = this.mHandler) == null || !handler.hasMessages(256));
    }

    public void lockAEAF() {
        Log.d(this.TAG, "lockAEAF", new Object[0]);
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(true);
        }
        this.mCameraManager.I0().l0(true);
        this.m3ALocked = true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Log.d(this.TAG, "notifyAfterFirstFrameArrived.m3ALocked: " + this.m3ALocked, new Object[0]);
        if (this.m3ALocked) {
            unlockAEAF();
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().B0();
            }
        }
        l.u(CameraSchedulers.sASDScheduler, new E1(this, 28));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onActionStop() {
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(256)) {
            this.mHandler.removeMessages(256);
            Log.d(this.TAG, "skip stopVideoRecording & remove startVideoRecording", new Object[0]);
        }
        if (isRecording()) {
            pauseVideoRecording(true);
        }
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.mCallback.zh().n(this.mSensorStateListener);
        onCameraOpened();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        this.mCallback.zh().m(true);
        keepScreenOnAwhile();
        this.mHandler.sendEmptyMessage(9);
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onAllHalFrameReceived() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (!this.mCameraManager.i0()) {
            return isSelectingCapturedResult();
        }
        if (this.mLiveConfigChanges == null) {
            return false;
        }
        if (!isRecording() && !isRecordingPaused()) {
            if (!isCanExitModule()) {
                return super.onBackPressed();
            }
            resetToIdle();
            return super.onBackPressed();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (jCurrentTimeMillis - ((C3305a) interfaceC3306b).f28146a > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            ((C3305a) interfaceC3306b).f28146a = jCurrentTimeMillis;
            LogU.i(this.TAG, "onBackPressed, press again to stop recording");
            c1.impl().ifPresent(new C1528o(11));
        } else {
            stopVideoRecording(true, true);
        }
        return true;
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraAbnormal(int i10, int i11) {
        if (isRecording()) {
            stopVideoRecording(false, false);
        }
        super.onCameraAbnormal(i10, i11);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraError(int i10) {
        if (Xb.G.c() && isRecording()) {
            stopVideoRecording(false, false);
        }
        super.onCameraError(i10);
    }

    public void onCameraOpened() {
        initLiveConfig();
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9990j);
        startPreview();
        updatePreferenceTrampoline(68);
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        Global.getContext();
        N3.d(getModuleIndex());
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onCaptureCompleted(boolean z4) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onCaptureProgress(W0 w02, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public void onCaptureShutter(W0 w02) {
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.T();
        }
        this.mCameraManager.j(1);
        this.mCallback.Cf().e = null;
        T4.a.a("mi_live_click_kaleidoscope_capture");
    }

    @Override // P5.AbstractC0984a.i
    public P9.o onCaptureStart(P9.o oVar, P5.N n5) {
        return oVar;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onFlashReady() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public void onFlatSelfieOnFolded() {
        if (isRecording() || isRecordingPaused()) {
            stopVideoRecording(false, false);
            resetToIdle();
        }
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.ac(StartControl.create(getModuleIndex()).setViewConfigType(2).setResetType(2).setNeedBlurAnimation(true));
        }
    }

    @Override // F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // P5.AbstractC0984a.f
    public void onFocusStateChanged(FocusTask focusTask) {
        if (!isCreated() || isDeparted()) {
            return;
        }
        int i10 = focusTask.f15663a;
        if (i10 == 1) {
            Log.v(this.TAG, String.format(Locale.ENGLISH, "FocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
            if (!this.mCameraManager.I0().G0() && this.mCameraManager.D() != 3) {
                this.mCameraManager.j(1);
            }
            this.mCameraManager.I0().p0(focusTask);
            this.mCallback.zh().h();
            if (focusTask.d && this.m3ALocked) {
                this.mCameraManager.L0().ifPresent(new com.android.camera.features.mode.capture.j(24));
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (focusTask.d) {
                Log.v(this.TAG, String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
            }
            if (focusTask.f15666g) {
                return;
            }
        } else if (i10 != 3) {
            return;
        }
        String str = focusTask.d() ? "onAutoFocusMoving start" : null;
        if (C2797b.b && str != null) {
            Log.v(this.TAG, str);
        }
        if ((this.mCameraManager.D() != 3 || focusTask.f15663a == 3) && !this.m3ALocked) {
            this.mCameraManager.I0().p0(focusTask);
        }
    }

    public void onHibernate() {
        Handler handler = this.mHandler;
        if (handler == null || handler.hasMessages(257)) {
            return;
        }
        this.mHandler.sendEmptyMessage(257);
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        Log.d(this.TAG, "onInactive", new Object[0]);
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().M0();
        }
        this.mCallback.zh().h();
        resetScreenOn();
        closeCamera();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        C1540c.a();
        this.mCallback.zh().m(false);
    }

    @Override // V3.InterfaceC1071g0
    @JacocoIgnore(ignore = false, key = "needShowKaleidoscope", type = 0)
    public void onKaleidoscopeChanged(String str) {
        updatePreferenceTrampoline(71);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        boolean zBooleanValue = ((Boolean) j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue();
        boolean z4 = false;
        if (i10 == 24 || i10 == 25) {
            if (keyEvent.getDevice() == null || !keyEvent.getDevice().isExternal()) {
                this.mModuleStateMgr.N(Global.getApplication().getString(R.string.gcc));
                return false;
            }
            if (zBooleanValue) {
                j.impl().ifPresent(new i1(27));
            } else {
                performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
            }
            return true;
        }
        if (i10 == 27 || i10 == 66) {
            if (keyEvent.getRepeatCount() == 0) {
                if (zBooleanValue) {
                    j.impl().ifPresent(new i1(27));
                } else {
                    performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
                }
                return true;
            }
        } else if ((i10 == 193 || i10 == 87 || i10 == 88) && !zBooleanValue) {
            boolean z7 = i10 == 88;
            if (keyEvent.getDevice() != null && keyEvent.getDevice().isExternal()) {
                z4 = true;
            }
            if (handleVolumeKeyEvent(z7, true, keyEvent, z4)) {
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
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
    public void onLongPress(float f10, float f11) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        if (isInTapableRect(i10, i11)) {
            onSingleTapUp(i10, i11, true);
            if (isAEAFLockSupported() && h.d0()) {
                lockAEAF();
            }
        }
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        Handler handler;
        super.onNewUriArrived(uri, z4, str, z7);
        if (!this.mModuleStateMgr.w() || (handler = this.mHandler) == null) {
            return;
        }
        handler.post(new h0(this, str, uri, 1));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.onOrientationChanged(i10, i11, i12);
        }
        if (!this.mModuleStateMgr.g() || this.mCallback.zh().d) {
            setOrientation(i10, i11);
        }
    }

    @Override // com.android.camera.module.G
    @JacocoForceIgnore
    public void onPauseButtonClick() {
        Log.d(this.TAG, "onPauseButtonClick: ", new Object[0]);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
        Log.w(this.TAG, "onPreviewSessionClosed: ", new Object[0]);
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession) {
        if (isTextureExpired() && this.mCallback.na()) {
            Log.d(this.TAG, "sessionFailed due to surfaceTexture expired, retry", new Object[0]);
        } else {
            this.mHandler.sendEmptyMessage(51);
        }
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        if (cameraCaptureSession == null || !this.mModuleStateMgr.w()) {
            return;
        }
        this.mHandler.sendEmptyMessage(9);
        previewWhenSessionSuccess();
    }

    @Override // com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            c3090fCf.b(De.d.f1961l);
            c3090fCf.b(De.d.e);
            c3090fCf.b(De.d.f1954f0);
            c3090fCf.f27130n = true;
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.f1961l);
            c3090fCf.g(De.d.e);
            c3090fCf.g(De.d.f1954f0);
            c3090fCf.f27130n = false;
        }
    }

    @Override // V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        Log.d(this.TAG, "onReviewCancelClicked", new Object[0]);
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.S();
        }
        resetToIdle();
        lockScreenOrientation(false);
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        Log.d(this.TAG, "onReviewDoneClicked", new Object[0]);
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.S();
        }
        resetToIdle();
        lockScreenOrientation(false);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onShineChanged(int i10) {
        if (i10 == 196) {
            updatePreferenceInWorkThread(68, 69);
        } else if (i10 == 239) {
            updatePreferenceInWorkThread(13);
        } else if (i10 != 246) {
            Log.e(this.TAG, "unknown configItem changed", new Object[0]);
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    @SuppressLint({"DefaultLocale"})
    public boolean onShutterButtonClick(int i10) {
        int iS;
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused() || isIgnoreTouchEvent()) {
            Log.w(this.TAG, "onShutterButtonClick : Activity already paused, ignore!", new Object[0]);
            return false;
        }
        if (this.mCameraManager.D() == 0) {
            Log.d(this.TAG, "skip shutter caz preview paused.", new Object[0]);
            return false;
        }
        if (!this.mLiveConfigChanges.i1()) {
            Log.w(this.TAG, "skip shutter: recorder not ready", new Object[0]);
            return false;
        }
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            iS = aVar.s();
            String str = this.TAG;
            StringBuilder sbG = Mf.f.g(iS, "onShutterButtonClick ", " ");
            sbG.append(this.mLiveConfigChanges.hashCode());
            LogU.i(str, sbG.toString());
        } else {
            iS = 0;
        }
        LogK.i(this.TAG, String.format("onShutterButtonClick mode=%d, state=%d", Integer.valueOf(i10), Integer.valueOf(iS)));
        if (iS != 1) {
            if (iS == 2) {
                Rc.a aVar2 = this.mLiveConfigChanges;
                if (aVar2 == null || !aVar2.v()) {
                    Log.d(this.TAG, "too fast to pause recording.", new Object[0]);
                    return false;
                }
                pauseVideoRecording(false);
            } else if (iS == 3) {
                LogU.i(this.TAG, "onShutterButtonClick resumeVideoRecording");
                resumeVideoRecording();
            }
        } else {
            if (!checkCallingState()) {
                Log.d(this.TAG, "ignore in calling state", new Object[0]);
                return false;
            }
            long jC = m.c(this.mModuleIndex);
            if (jC < 300) {
                jC = 300;
            }
            Log.d(this.TAG, "mModuleIndex : " + this.mModuleIndex + "  ;timeDelayRecord : " + jC, new Object[0]);
            boolean zIsMusicActive = ((AudioManager) Global.getContext().getSystemService("audio")).isMusicActive();
            C1540c.b();
            if (zIsMusicActive) {
                if (jC < 500) {
                    jC = 500;
                }
                Log.d(this.TAG, "onShutterButtonClick, isMusicBackground: " + zIsMusicActive + ", timeDelayRecord: " + jC, new Object[0]);
            }
            if (this.mHandler == null || !(C0624s3.c() || zIsMusicActive)) {
                this.mModuleStateMgr.q(i10);
                LogU.i(this.TAG, "onShutterButtonClick startVideoRecording");
                startVideoRecording();
            } else {
                if (this.mHandler.hasMessages(256)) {
                    Log.d(this.TAG, "MSG_WAIT_SHUTTER_SOUND_FINISH has in the message queue", new Object[0]);
                    return false;
                }
                playCameraSound(2);
                this.mHandler.sendEmptyMessageDelayed(256, jC);
            }
        }
        getActivityOpt().ifPresent(new x(16));
        return true;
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
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || !this.mCameraManager.r().Z() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0) {
            return;
        }
        if (!this.mCameraManager.i0()) {
            Log.w(this.TAG, "onSingleTapUp: frame not available", new Object[0]);
            return;
        }
        if (handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        InterfaceC1087o0.impl().ifPresent(new M(3));
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        unlockAEAF();
        handlePreviewTouchEvent(z4, point);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onSurfaceTextureReleased() {
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.G();
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3312h
    public void onSurfaceTextureUpdated(Q0.b bVar) {
        Rc.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.onSurfaceTextureUpdated(bVar);
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onThermalConstrained() {
        super.onThermalConstrained();
        onReviewCancelClicked();
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onThumbnailClicked(View view) {
        if (isDoingAction()) {
            return;
        }
        gotoGallery(false);
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    @JacocoForceIgnore
    public boolean onWaitingFocusFinished() {
        if (isBlockSnap()) {
            return false;
        }
        return this.mModuleStateMgr.w();
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
        if (this.mCameraManager.N().f6521a.f6684h0 == 2) {
            this.mCameraManager.r().j();
        } else {
            this.mCameraManager.r().j0();
        }
        this.mCameraManager.j(0);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (keyEvent.getRepeatCount() == 0 && z4) {
            if (isIgnoreTouchEvent()) {
                Log.w(this.TAG, "ignore volume key", new Object[0]);
            } else {
                trackKeyShutterEvent(keyEvent, false, i10);
                onShutterButtonClick(i10);
            }
        }
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    public void prepareWorkSpaceRecording() {
        O0.impl().ifPresent(new com.xiaomi.microfilm.vlog.mode.a(this, 1));
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        Log.d(this.TAG, "registerProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(I.class, this);
        gVar.a(InterfaceC1071g0.class, this);
        getModuleCallback().H4().d(B.class, InterfaceC1098u0.class, F0.class, O0.class);
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        previewWhenSessionSuccess();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4 && C0624s3.c()) {
            C0624s3.a().d(2, 3);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording();
    }

    public void startPreview() {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.r().D0(this);
            this.mCameraManager.r().J0(this);
            this.mCameraManager.r().O0(this.mCameraManager.o0());
            this.mCameraManager.N().R(this.mCameraManager.L());
            this.mModuleStateMgr.n(this.mCallback.h0());
            Log.d(this.TAG, "LiveModule, startPreview", new Object[0]);
            checkDisplayOrientation();
            this.mLiveConfigChanges.B8(this.mVideoSize.getWidth(), this.mVideoSize.getHeight(), this.mCameraManager.G0());
            Optional<U> map = j.impl().map(new C0665b0(1));
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) InterfaceC1065d0.impl().map(new C0586l(22)).orElse(bool)).booleanValue();
            if ((this.mLiveConfigChanges.Kg() > 0 || this.mLiveMasterProcessing.isInWorkSpaceRecording()) && ((!zBooleanValue) & (!zBooleanValue2))) {
                this.mRecordRuntimeInfo.f15799f = true;
                this.mHandler.post(new RunnableC0567h0(this, 28));
            }
            SurfaceTexture surfaceTextureE3 = this.mLiveConfigChanges.e3();
            Log.d(this.TAG, "InputSurfaceTexture " + surfaceTextureE3, new Object[0]);
            this.mCameraManager.r().d1(surfaceTextureE3 == null ? this.mCallback.getSurfaceTexture().a() : new Surface(surfaceTextureE3), 1, null, this.mOperatingMode, false, this);
        }
    }

    public void stopVideoRecording(boolean z4, boolean z7) {
        LogK.i(this.TAG, "MiLive stopVideoRecording");
        if (this.isPauseFromRelease) {
            Log.w(this.TAG, "isPauseFromRelease, ignore!", new Object[0]);
            return;
        }
        this.mCameraManager.a1(false);
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(256)) {
            this.mHandler.removeMessages(256);
            Log.d(this.TAG, "skip stopVideoRecording & remove startVideoRecording", new Object[0]);
            return;
        }
        if (!this.mModuleStateMgr.w() || this.mLiveConfigChanges == null) {
            return;
        }
        Log.d(this.TAG, A.M.f("stopVideoRecording checkRecordingTime ", ", showReview = ", z4, z7), new Object[0]);
        keepScreenOnAwhile();
        O0 o0A = O0.a();
        if (!this.mLiveConfigChanges.v() && z4) {
            Log.d(this.TAG, "too fast to stop recording.", new Object[0]);
            return;
        }
        if (z7) {
            if (o0A != null) {
                o0A.y1();
                showReview();
            } else {
                Log.d(this.TAG, "record state post preview fail~", new Object[0]);
            }
        }
        C1439d.f().r();
        this.mRecordRuntimeInfo.f15799f = false;
        this.mLiveConfigChanges.x0(z7);
        listenPhoneState(false);
        playCameraSound(3);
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
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public int supportScreenOrientation(int i10) {
        VideoSegmentBean videoSegment = this.mLiveMasterProcessing.getCurrentWorkspaceItem().getVideoSegment();
        return (videoSegment == null || videoSegment.getClipList().size() <= 0) ? super.supportScreenOrientation(i10) : C3294f.l(videoSegment.getOrientation(), super.supportScreenOrientation(i10));
    }

    public void takePreviewSnapShoot() {
        if (this.mCameraManager.D() == 3 || System.currentTimeMillis() - this.mCaptureTime < 500) {
            return;
        }
        this.mCallback.B().g(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        this.mCameraManager.j(3);
        this.mCameraManager.N().W(-8);
        com.android.camera.module.N n5 = new com.android.camera.module.N(this, this.mCameraManager.r(), this.mCallback.L2());
        this.mCameraManager.r().p1(this);
        this.mCallback.Cf().e = n5;
        this.mCaptureTime = System.currentTimeMillis();
    }

    public void trackLiveVideoParams(String str, String str2) {
        String str3;
        boolean z4;
        String str4;
        String str5;
        boolean zIsLoop;
        long j10;
        EffectItem currentEffect = this.mLiveMasterProcessing.getCurrentEffect();
        long totalDuration = this.mLiveMasterProcessing.getCurrentWorkspaceItem().getTotalDuration();
        MusicItem musicItemA = w.a();
        MusicItem musicItem = w.f8083c;
        if (musicItem != null && musicItem.equals(musicItemA)) {
            musicItemA = musicItem;
        }
        int i10 = Integer.parseInt(com.android.camera.data.data.s.b());
        boolean zI = com.android.camera.data.data.j.I();
        Rc.a aVar = this.mLiveConfigChanges;
        int iKg = aVar != null ? aVar.Kg() : 0;
        if (currentEffect != null) {
            String str6 = Oc.a.f6195p.get(currentEffect.f15870id);
            if (str6 == null) {
                str6 = "";
            }
            str3 = str6;
        } else {
            str3 = "";
        }
        if (musicItemA != null) {
            long duration = musicItemA.getDuration();
            boolean z7 = w.d;
            String str7 = Oc.a.f6196q.get(Integer.valueOf(w.b));
            String str8 = str7 != null ? str7 : "";
            String name = musicItemA.getName();
            zIsLoop = musicItemA.isLoop();
            str5 = str8;
            j10 = duration;
            z4 = z7;
            str4 = name;
        } else {
            z4 = true;
            str4 = "";
            str5 = str4;
            zIsLoop = false;
            j10 = 0;
        }
        if (getModuleState().G() == null) {
            updateBeauty();
        }
        int iU = v.W() ? h.U() : h.K();
        String strC = C1426a.c(iU);
        String strD = C1426a.d(h.w(iU, true));
        C1497p c1497pG = getModuleState().G();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_mi_live_video_segment";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new V4.a(this.mQuality, this.mCameraManager.x0(), iKg, str4, totalDuration, strC, strD, i10, c1497pG.e()));
        iVar.a(new V4.c(str3, zIsLoop, c1497pG, this.mCameraManager.x0(), zI, j10, z4, str5, str2, str));
        iVar.d();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void unRegisterModulePersistProtocol() {
        super.unRegisterModulePersistProtocol();
        Log.d(this.TAG, "unRegisterModulePersistProtocol", new Object[0]);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.H4().a();
        }
        resetExternalProcessor();
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        Log.d(this.TAG, "unRegisterProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(I.class, this);
        gVar.b(InterfaceC1071g0.class, this);
        this.mCallback.H4().c();
        resetExternalProcessor();
    }

    public void unlockAEAF() {
        Log.d(this.TAG, "unlockAEAF", new Object[0]);
        this.m3ALocked = false;
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(false);
        }
        this.mCameraManager.I0().l0(false);
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @JacocoIgnore(ignore = false, key = "isSupportFaceAgeAnalyze", type = 2)
    public void updateFaceAgeAnalyze() {
        boolean zBooleanValue = ((Boolean) Optional.ofNullable(getModuleState()).map(new U(7)).map(new C0714o0(15)).orElse(Boolean.FALSE)).booleanValue();
        P5.G gN = this.mCameraManager.N();
        P5.H h10 = gN.f6521a;
        if (h10.f6676f1 != zBooleanValue) {
            h10.f6676f1 = zBooleanValue;
            gN.c().ifPresent(new C1008m(gN, 1));
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void updateFlashPreference() {
        setFlashMode(((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(this.mModuleIndex));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void updatePreviewSurface() {
        super.updatePreviewSurface();
        this.isPauseFromRelease = false;
        if (this.mCameraManager.L() != null) {
            updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        }
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    public void updateSoftLightRing() {
        EffectController.q().T(Y.a.f10219f.f10223a, this.mCallback.Cf());
    }
}
