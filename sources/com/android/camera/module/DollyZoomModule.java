package com.android.camera.module;

import A.B2;
import A.C0561g;
import A.C0597n0;
import A.C0624s3;
import A.C0627t1;
import A.C0644w3;
import A.D1;
import A.RunnableC0549d2;
import A.RunnableC0571i;
import A.RunnableC0615q3;
import A.RunnableC0650y;
import A.S2;
import A.U3;
import A3.C0739x;
import A3.R0;
import Ge.a;
import P5.AbstractC0984a;
import P5.C0996g;
import S3.g;
import V3.InterfaceC1072h;
import V3.InterfaceC1088p;
import V3.O0;
import V3.c1;
import V3.e1;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.dollyzoomprocess.MediaEffectCamera;
import f6.C2341f;
import f6.InterfaceC2342g;
import j3.C2791b;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Optional;
import l4.E;
import o5.C3090f;
import o5.InterfaceC3094j;
import p4.C3134a;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import s3.C3305a;
import s3.InterfaceC3306b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class DollyZoomModule extends BaseModule implements AbstractC0984a.j, S2, InterfaceC3094j, InterfaceC1088p, V3.E {
    private static final long DURATION_VIDEO_CANCEL_MS = 300;
    public static final int DURATION_VIDEO_RECORDING_MS = 15000;
    private static final int FIXED_AF_DISTANCE = 70;
    private static final long START_OFFSET_MS = 450;
    private static final long START_RECORDING_OFFSET = 250;
    public static final float ZOOM_SCALE_FORCE_SAVE = 2.0f;
    public static final float ZOOM_SCALE_STOP_RECORD = 4.0f;
    protected Size mAlgorithmPreviewSize;
    private ContentValues mContentValues;
    private CountDownTimer mCountDownTimer;
    private boolean mIsFinished;
    private long mOnResumeTime;
    private boolean mPendingStart;
    private long mRecordingStartTime;
    private long mRecordingTime;
    private Rect mRenderRect;
    private C3134a mVideoFile;
    private String mVideoFileName;
    private String mVideoFilePath;
    private final String TAG = "DollyZoomModule@" + hashCode();
    private boolean mIsRecording = false;
    private boolean mIsVideoSaved = false;
    private boolean mIsVideoSaveCancel = false;
    private boolean mIsFinishProcessing = false;
    private boolean mInitRender = false;
    private boolean mFramePushed = false;
    private int mLastDollyZoomState = -1;
    private int mLastRecordingState = -1;
    private int mLastBoxState = 0;
    private MediaEffectCamera mDollyZoomCamera = null;
    private final Object mLock = new Object();

    public class a extends CountDownTimer {
        public a() {
            super(15450L, 1000L);
        }

        @Override // android.os.CountDownTimer
        @JacocoForceIgnore
        public final void onFinish() {
            DollyZoomModule.this.onShutterButtonClick(10);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            DollyZoomModule.this.updateRecordingTime(j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelVideoCountDown() {
        if (this.mCountDownTimer != null) {
            Log.d(this.TAG, "cancelVideoCountDown", new Object[0]);
            this.mCountDownTimer.cancel();
            this.mCountDownTimer = null;
            hiddenTopRecordingTime();
        }
    }

    private void checkLastVideoValid() {
        V3.F fA = V3.F.a();
        if (fA == null) {
            Log.d(this.TAG, " checkLastVideoValid dollyZoomProcess is null ", new Object[0]);
            return;
        }
        C3134a c3134aLd = fA.ld();
        long statSize = 0;
        if (c3134aLd != null) {
            ParcelFileDescriptor parcelFileDescriptorE = c3134aLd.e();
            if (parcelFileDescriptorE != null) {
                statSize = parcelFileDescriptorE.getStatSize();
                try {
                    parcelFileDescriptorE.close();
                } catch (IOException e) {
                    Log.d(this.TAG, e.toString(), new Object[0]);
                }
            }
            Log.d(this.TAG, V1.A.c(statSize, "checkLastVideoValid lastTempVideo size = "), new Object[0]);
        }
        boolean z4 = statSize > 10;
        Log.d(this.TAG, A.O.b(" checkLastVideoValid lastTempVideo Valid ", z4), new Object[0]);
        this.mHandler.post(new Be.c(z4, fA));
    }

    @JacocoForceIgnore
    private void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 != null && k10.isActivityPaused()) {
            this.mCallback.a1();
            this.mCallback.sf(this, true);
        }
    }

    private ContentValues getContentValue() {
        ContentValues contentValues = new ContentValues();
        String str = new SimpleDateFormat(Global.getContext().getString(R.string.gvc), Locale.ENGLISH).format(new Date(System.currentTimeMillis()));
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        int i10 = com.android.camera.module.video.D.b;
        sbG.append(FUMediaConstants.VIDEO_FORMAT_MP4);
        String string = sbG.toString();
        this.mVideoFileName = string;
        this.mVideoFilePath = l4.C.c(string);
        contentValues.put("title", str);
        contentValues.put("_display_name", this.mVideoFileName);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("_data", this.mVideoFilePath);
        contentValues.put("resolution", this.mCameraManager.L().getWidth() + "x" + this.mCameraManager.L().getHeight());
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        contentValues.put("is_pending", (Integer) 1);
        return contentValues;
    }

    private void hiddenTopRecordingTime() {
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.setRecordingTimeState(2);
        }
    }

    private void initDollyZoomMode() {
        V3.F fA = V3.F.a();
        if (fA == null) {
            Log.w(this.TAG, "initDollyZoomMode failed, dollyZoomProcess is null", new Object[0]);
            return;
        }
        boolean zX = com.android.camera.data.data.v.x(this.mModuleIndex);
        final int i10 = com.android.camera.data.data.h.S() == 5 ? 1 : 0;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        c3593b.e.getClass();
        int orientation = this.mCallback.getOrientation();
        if (orientation < 0) {
            Log.w(this.TAG, "initDollyZoomMode orientation not ready yet", new Object[0]);
            orientation = 0;
        }
        final int i11 = (orientation + 90) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        try {
            if (!fA.jd() || fA.ld() == null) {
                C3134a c3134a = new C3134a(Global.getContext());
                this.mVideoFile = c3134a;
                c3134a.g(null, false);
                ContentValues contentValue = getContentValue();
                this.mContentValues = contentValue;
                C3134a c3134a2 = this.mVideoFile;
                c3134a2.d = contentValue;
                c3134a2.h();
            } else {
                C3134a c3134aLd = fA.ld();
                this.mVideoFile = c3134aLd;
                this.mContentValues = c3134aLd.d;
            }
            this.mVideoFilePath = this.mVideoFile.d();
            Log.d(this.TAG, " initDollyZoomMode " + this.mVideoFilePath, new Object[0]);
            final C3134a c3134a3 = this.mVideoFile;
            C3090f c3090fCf = this.mCallback.Cf();
            final int i12 = zX ? 1 : 0;
            c3090fCf.t(new Runnable() { // from class: com.android.camera.module.B
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15563a.lambda$initDollyZoomMode$3(0, 0, i12, i10, c3134a3, i11);
                }
            });
        } catch (Exception unused) {
            Log.e(this.TAG, "initDollyZoomMode set path failed", new Object[0]);
        }
        Log.d(this.TAG, B2.e(zX ? 1 : 0, i11, "initDollyZoomMode filmSizeState:", " rotation:"), new Object[0]);
        this.mPendingStart = true;
        this.mCallback.Cf().F(this);
        this.mCallback.Cf().D(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$checkLastVideoValid$4(boolean z4, V3.F f10) {
        if (!z4) {
            f10.b0(true);
        } else {
            f10.X5();
            f10.Wf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initDollyZoomMode$3(int i10, int i11, int i12, int i13, C3134a c3134a, int i14) {
        synchronized (this.mLock) {
            try {
                MediaEffectCamera mediaEffectCamera = new MediaEffectCamera();
                this.mDollyZoomCamera = mediaEffectCamera;
                mediaEffectCamera.a(this.mAlgorithmPreviewSize.getWidth(), this.mAlgorithmPreviewSize.getHeight(), i10, i11);
                this.mDollyZoomCamera.n(i12);
                this.mDollyZoomCamera.m(i13);
                if (c3134a.c() != null) {
                    this.mDollyZoomCamera.p(c3134a.c());
                } else {
                    Log.d(this.TAG, "initDollyZoomMode fd is null", new Object[0]);
                }
                this.mDollyZoomCamera.o(i14);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$14() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDollyZoomState$0(V3.F f10) {
        if (this.mIsRecording) {
            return;
        }
        f10.I(R.string.fgj, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void lambda$onDollyZoomState$1(int i10, float f10, int i11, int i12) {
        boolean z4;
        boolean z7;
        boolean z10;
        V3.F fA = V3.F.a();
        if (fA == null || !fA.isAdded()) {
            return;
        }
        int i13 = this.mLastDollyZoomState;
        if (i13 != 0) {
            if (i13 == 4 || i13 == 5 || i13 == 6 || i13 == 7) {
                if (f10 > 2.0f) {
                    cancelVideoCountDown();
                    z10 = true;
                    z4 = false;
                    z7 = false;
                } else {
                    if (this.mIsRecording) {
                        C1439d.f().r();
                        cancelVideoCountDown();
                        fA.b0(true);
                    }
                    resetAndUnlock3A();
                    this.mIsVideoSaved = true;
                    this.mIsFinishProcessing = true;
                    if (i11 != -1) {
                        this.mHandler.postDelayed(new RunnableC0615q3(8, this, fA), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                        z4 = true;
                        z7 = true;
                        z10 = false;
                    }
                }
            } else if (i13 == 3 || i13 == 2) {
                if (i13 == 3 && f10 > 4.0f) {
                    cancelVideoCountDown();
                }
                z4 = this.mLastDollyZoomState != 3;
                if (this.mLastBoxState != i12) {
                    if (i12 == 1) {
                        fA.I(R.string.fgo, false);
                        z4 = false;
                    } else {
                        fA.I(R.string.fgk, false);
                    }
                    this.mLastBoxState = i12;
                    Log.d(this.TAG, "onDollyZoomState mLastBoxState:" + this.mLastBoxState, new Object[0]);
                }
                z10 = true;
                z7 = false;
            }
            if (z10 && this.mLastRecordingState != i10) {
                Log.d(this.TAG, A.O.c(new StringBuilder("onDollyZoomState mLastRecordingState:"), this.mLastRecordingState, i10, " GetEncoderState:"), new Object[0]);
                if (this.mLastRecordingState != 0) {
                    if (i10 == 1 || i10 == 2) {
                        if (this.mIsVideoSaveCancel || i10 == 2) {
                            fA.b0(true);
                            this.mIsFinishProcessing = true;
                        } else {
                            cancelVideoCountDown();
                            fA.N(false);
                            z4 = false;
                        }
                        Log.w(this.TAG, "onDollyZoomState mIsVideoSaveCancel:" + this.mIsVideoSaveCancel, new Object[0]);
                    }
                    resetAndUnlock3A();
                    this.mIsVideoSaved = true;
                } else if (i10 == 2) {
                    onRecordFailed(f10, fA);
                    z4 = false;
                }
            }
            this.mLastRecordingState = i10;
            if (i11 == -1 && z4) {
                Log.d(this.TAG, C0644w3.i("onDollyZoomState updateCaptureMessage messageId:", i11), new Object[0]);
                fA.I(i11, z7);
                return;
            }
        }
        if (i10 == 2) {
            this.mIsVideoSaved = true;
            this.mIsFinishProcessing = true;
            Log.w(this.TAG, "onDollyZoomState record video failed", new Object[0]);
        }
        z4 = true;
        z10 = false;
        z7 = false;
        if (z10) {
            Log.d(this.TAG, A.O.c(new StringBuilder("onDollyZoomState mLastRecordingState:"), this.mLastRecordingState, i10, " GetEncoderState:"), new Object[0]);
            if (this.mLastRecordingState != 0) {
            }
        }
        this.mLastRecordingState = i10;
        if (i11 == -1) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInactive$7(V3.F f10) {
        f10.ad(this.mVideoFile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInactive$8(MediaEffectCamera mediaEffectCamera) {
        synchronized (this.mLock) {
            Log.d(this.TAG, "onDestroy DestructRender & DestructMediaEffectCamera start", new Object[0]);
            mediaEffectCamera.d();
            mediaEffectCamera.c();
            this.mInitRender = false;
            Log.d(this.TAG, "onDestroy DestructRender & DestructMediaEffectCamera end", new Object[0]);
            this.mDollyZoomCamera = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onNewUriArrived$6(Uri uri) {
        g.a.f8386a.d(V3.F.class).ifPresent(new C0739x(uri, 11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRecordFailed$2(V3.F f10) {
        if (this.mIsRecording) {
            return;
        }
        f10.I(R.string.fgj, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOrientation$11(int i10, int i11) {
        synchronized (this.mLock) {
            try {
                MediaEffectCamera mediaEffectCamera = this.mDollyZoomCamera;
                if (mediaEffectCamera != null) {
                    mediaEffectCamera.o(i10);
                    Log.d(this.TAG, "DollyZoomCamera SetRotation orientation:" + i11 + " rotation:" + i10, new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$12() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startVideoRecording$9(e1 e1Var) {
        e1Var.hideTopBar(true, new int[0]);
    }

    private void onDollyZoomState() {
        MediaEffectCamera mediaEffectCamera = this.mDollyZoomCamera;
        if (mediaEffectCamera == null) {
            Log.w(this.TAG, "mDollyZoomCamera is null, onDollyZoomState fail", new Object[0]);
            return;
        }
        int iH = mediaEffectCamera.h();
        final float fG = (float) mediaEffectCamera.g();
        final int iF = mediaEffectCamera.f();
        final int iE = mediaEffectCamera.e();
        int i10 = this.mLastDollyZoomState;
        int i11 = -1;
        if (i10 != iH) {
            switch (iH) {
                case -2:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_FAILED zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    break;
                case -1:
                default:
                    Log.w(this.TAG, B2.e(iH, iF, "onDollyZoomState unknown state:", " recordingState:"), new Object[0]);
                    break;
                case 0:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_WAITING zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.fgj;
                    break;
                case 1:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_INITIALIZED zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.fgj;
                    break;
                case 2:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_RUNNING zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.fgk;
                    break;
                case 3:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_NORMAL_END zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.fgj;
                    break;
                case 4:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_BAD_ALGO_RESULT zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.fgl;
                    break;
                case 5:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_MOVE_OUT_FRAME zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.fgm;
                    break;
                case 6:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_MOVE_OUT_ZOOM zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.fgj;
                    break;
                case 7:
                    Log.d(this.TAG, "onDollyZoomState RUN_STATE_EARLY_STOP_BY_ALGO zoomScale:" + fG + " recordingState:" + iF, new Object[0]);
                    i11 = R.string.faj;
                    break;
            }
            this.mLastDollyZoomState = iH;
        } else {
            if (this.mLastRecordingState == iF && (i10 != 2 || this.mLastBoxState == iE)) {
                return;
            }
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder("onDollyZoomState mLastDollyZoomState");
            sb2.append(this.mLastDollyZoomState);
            sb2.append(" mLastRecordingState:");
            androidx.concurrent.futures.a.h(sb2, this.mLastRecordingState, " recordingState:", iF, " mLastBoxState：");
            Log.d(str, A.O.c(sb2, this.mLastBoxState, iE, " boxState:"), new Object[0]);
        }
        final int i12 = i11;
        this.mHandler.post(new Runnable() { // from class: com.android.camera.module.D
            @Override // java.lang.Runnable
            public final void run() {
                this.f15579a.lambda$onDollyZoomState$1(iF, fG, i12, iE);
            }
        });
    }

    @JacocoForceIgnore
    private void onRecordFailed(float f10, V3.F f11) {
        f11.b0(false);
        f11.I(R.string.fgn, true);
        this.mHandler.postDelayed(new RunnableC0549d2(6, this, f11), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        resetAndUnlock3A();
        this.mIsVideoSaved = true;
        this.mIsFinishProcessing = true;
    }

    private void onVideoSaveFinish() {
        V3.F fA = V3.F.a();
        if (fA != null) {
            fA.n0(this.mContentValues);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2791b.a("com.xiaomi.mode_dollyzoom", null, C2791b.b(30)));
        Location locationC = q3.b.j().f27599a.c();
        if (locationC == null) {
            locationC = q3.b.j().f27599a.e();
        }
        int iB = r9.d.b();
        E.a aVar = new E.a();
        aVar.f23509a = this.mVideoFile.f27439a;
        aVar.f23474r = null;
        aVar.f23476t = this.mContentValues;
        aVar.f23477u = true;
        aVar.f23478v = false;
        aVar.f23517l = locationC;
        aVar.f23479w = iB;
        aVar.f23475s = null;
        aVar.f23480x = arrayList;
        this.mCallback.L2().e(aVar.a(), false);
    }

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f9993m);
    }

    private void resetAndUnlock3A() {
        Log.d(this.TAG, "resetAndUnlock3A", new Object[0]);
        this.mIsRecording = false;
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(false);
        }
        if (this.mCameraManager.O()) {
            this.mCameraManager.N().i(false);
        }
        updateFocusMode();
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().q0();
        }
        keepScreenOnAwhile();
    }

    private void resumePreviewIfNeeded() {
        Log.d(this.TAG, "resumePreviewIfNeeded", new Object[0]);
        this.mIsFinished = false;
        resumePreview();
    }

    private void saveVideo() {
        onVideoSaveFinish();
        Log.d(this.TAG, "prepare save video", new Object[0]);
    }

    private void setOrientation(final int i10, int i11) {
        if (i10 == -1) {
            return;
        }
        if (((C3305a) this.mAppStateMgr).f28147c != i10) {
            final int i12 = (i10 + 90) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            this.mCallback.Cf().t(new Runnable() { // from class: com.android.camera.module.C
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15568a.lambda$setOrientation$11(i12, i10);
                }
            });
        }
        ((C3305a) this.mAppStateMgr).f28147c = i10;
        checkActivityOrientation();
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        if (c3305a.b != i11) {
            c3305a.b = i11;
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
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new U3(this, 12));
        }
    }

    private void startCountDown() {
        Log.d(this.TAG, "startCountDown", new Object[0]);
        cancelVideoCountDown();
        this.mCountDownTimer = new a();
        this.mRecordingStartTime = System.currentTimeMillis();
        this.mCountDownTimer.start();
    }

    private void startPreviewSession() {
        if (this.mCameraManager.r() == null) {
            Log.e(this.TAG, "startPreview: camera has been closed", new Object[0]);
            return;
        }
        this.mCameraManager.N().R(this.mCameraManager.L());
        this.mCameraManager.r().v0(this.mAlgorithmPreviewSize);
        this.mCameraManager.N().f0();
        this.mModuleStateMgr.n(this.mCallback.h0());
        this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), 1, null, this.mOperatingMode, false, this);
        this.mFramePushed = false;
    }

    private void startVideoRecording() {
        Log.d(this.TAG, "startVideoRecording start", new Object[0]);
        c1 c1VarA = c1.a();
        V3.F fA = V3.F.a();
        if (c1VarA == null || fA == null) {
            Log.w(this.TAG, "startVideoRecording fail, topAlert=" + c1VarA + " dollyZoomProcess=" + fA, new Object[0]);
            return;
        }
        keepScreenOn();
        C1439d.f().r();
        c1VarA.updateRecordingTime(Ti.b.e(0L));
        c1VarA.setRecordingTimeState(1);
        e1.impl().ifPresent(new Qc.c(24));
        fA.d();
        fA.b();
        synchronized (this.mLock) {
            try {
                MediaEffectCamera mediaEffectCamera = this.mDollyZoomCamera;
                if (mediaEffectCamera != null) {
                    mediaEffectCamera.q();
                    startCountDown();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mLastBoxState = 0;
        this.mIsVideoSaveCancel = false;
        this.mIsVideoSaved = false;
        this.mIsFinishProcessing = false;
        Log.d(this.TAG, "startVideoRecording end", new Object[0]);
    }

    private void stopVideoRecording() {
        Log.d(this.TAG, "stopVideoRecording start", new Object[0]);
        cancelVideoCountDown();
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(71)) {
            this.mHandler.removeMessages(71);
            Log.d(this.TAG, "skip stopVideoRecording & remove startVideoRecording", new Object[0]);
            return;
        }
        V3.F fA = V3.F.a();
        if (fA != null) {
            fA.c();
        }
        keepScreenOnAwhile();
        synchronized (this.mLock) {
            try {
                MediaEffectCamera mediaEffectCamera = this.mDollyZoomCamera;
                if (mediaEffectCamera != null) {
                    mediaEffectCamera.r();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        playCameraSound(3);
        this.mIsVideoSaveCancel = System.currentTimeMillis() - this.mRecordingStartTime < 300;
        Log.d(this.TAG, "stopVideoRecording start, mIsVideoSaveCancel:" + this.mIsVideoSaveCancel, new Object[0]);
    }

    private void updateDeviceOrientation() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    private void updateFocusMode() {
        this.mCameraManager.a0(this.mCameraManager.I0().a0(getFocusMode()));
    }

    private void updateFpsRange() {
        this.mCameraManager.N().J(new Range<>(30, 30));
    }

    private void updateLiveRelated() {
        this.mCameraManager.r().b1(this, null);
    }

    private void updatePictureAndPreviewSize() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        capabilities.c0(capabilities.b, SurfaceTexture.class);
        this.mCameraManager.p0(new Size(1920, 1080));
        Log.d(this.TAG, "updatePictureAndPreviewSize previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        this.mAlgorithmPreviewSize = new Size(3840, 2160);
        this.mCameraManager.Y(null);
        Log.d(this.TAG, "updatePictureAndPreviewSize mAlgorithmPreviewSize " + this.mAlgorithmPreviewSize, new Object[0]);
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecordingTime(long j10) {
        long j11 = j10 + 500;
        String strE = Ti.b.e(j11);
        this.mRecordingTime = j11;
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.updateRecordingTime(strE);
        }
    }

    private void updateVideoStabilization() {
        if (isDeviceAndModuleAlive() && this.mCameraManager.r() != null) {
            this.mCameraManager.N().C(false);
            this.mCameraManager.N().B(true);
            Log.d(this.TAG, "updateVideoStabilization EIS enable: true", new Object[0]);
        }
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean blockPreviewForPrepare() {
        return false;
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

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean checkShutterCondition() {
        Handler handler = this.mHandler;
        if (handler == null || handler.hasMessages(71)) {
            Log.w(this.TAG, "checkShutterCondition: MSG_WAIT_SHUTTER_SOUND_FINISH", new Object[0]);
            return false;
        }
        if (!this.mCameraManager.i0()) {
            Log.w(this.TAG, "checkShutterCondition: isFrameAvailable = false", new Object[0]);
            return false;
        }
        if (this.mDollyZoomCamera == null || !this.mInitRender) {
            Log.w(this.TAG, "checkShutterCondition: mInitRender:" + this.mInitRender + " mDollyZoomCamera:" + this.mDollyZoomCamera, new Object[0]);
            return false;
        }
        boolean z4 = this.mIsRecording;
        if (!z4 && !this.mIsVideoSaved) {
            Log.w(this.TAG, "checkShutterCondition: The video has not been saved", new Object[0]);
            return false;
        }
        if (z4 && System.currentTimeMillis() - this.mRecordingStartTime < 300) {
            Log.w(this.TAG, "checkShutterCondition: Stop recording too quickly", new Object[0]);
            return false;
        }
        if (isIgnoreTouchEvent()) {
            Log.w(this.TAG, "checkShutterCondition: ignoreTouchEvent=" + isIgnoreTouchEvent(), new Object[0]);
            return false;
        }
        if (l4.C.q()) {
            Log.w(this.TAG, "checkShutterCondition: low storage", new Object[0]);
            return false;
        }
        V3.F fA = V3.F.a();
        if (fA == null || !fA.canSnap()) {
            Log.w(this.TAG, "checkShutterCondition: can't snap", new Object[0]);
            return false;
        }
        InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
        if (interfaceC1072hA == null) {
            return true;
        }
        interfaceC1072hA.Ua();
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void closeCamera() {
        Log.d(this.TAG, "closeCamera E", new Object[0]);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Cf().D(null);
            this.mCallback.Cf().requestRender();
        }
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().D0(null);
            this.mCameraManager.r().b = null;
            this.mCameraManager.r().l1(true);
            this.mCameraManager.R0(null);
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().l0(false);
            this.mCameraManager.I0().destroy();
        }
        Log.d(this.TAG, "closeCamera X", new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        switch (i10) {
            case 1:
                updatePictureAndPreviewSize();
                return true;
            case 3:
                getCameraManager().F(false);
                return true;
            case 9:
                updateAntiBanding(com.android.camera.data.data.o.b());
                return true;
            case 14:
                updateFocusMode();
                return true;
            case 19:
                updateFpsRange();
                return true;
            case 25:
                focusCenter();
                return true;
            case 29:
                this.mCameraManager.V0();
                return true;
            case 31:
                updateVideoStabilization();
                return true;
            case 35:
                updateDeviceOrientation();
                return true;
            case 54:
                updateLiveRelated();
                return true;
            case 55:
                updateModuleRelated();
                return true;
            case 66:
                updateThermalLevel();
                return true;
            case 95:
                initializeMetaDataCallback(this);
                return true;
            case 139:
                updateOpMode();
                return true;
            case 51966:
                updateSessionParams();
                return true;
            default:
                return super.consumePreference(i10);
        }
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexSrgbDpyP3ColorSpaceDescription();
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

    @Override // A.S2
    public int getProcessorType() {
        return 2;
    }

    @Override // V3.E
    public String getSavePath() {
        Log.d(this.TAG, "getSavePath = " + this.mVideoFilePath, new Object[0]);
        return this.mVideoFile.f();
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new C1528o(4));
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
            return true;
        }
        if (i10 == 17) {
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(3);
            getWindowOpt().ifPresent(new Uc.b(17));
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
        if (i10 != 71) {
            return super.handleMessage(i10, message);
        }
        startVideoRecording();
        return true;
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return this.mCameraManager.D() == 3;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean isGamutMappingSupported(@NonNull Ge.a aVar, @NonNull Ge.a aVar2) {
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

    public /* bridge */ /* synthetic */ boolean isNeedAuxDisplay() {
        return false;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean isNeedCopyPreviewFromExternal() {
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

    @Override // A.S2
    public boolean isProcessorReady() {
        return this.mCameraManager.i0();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return this.mIsRecording;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isSelectingCapturedResult() {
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
    @JacocoForceIgnore
    public boolean judgeTapableRectByUiStyle() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needFaceDetection() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Bg.l.u(CameraSchedulers.sASDScheduler, new RunnableC0650y(this, 18));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        super.onActionStop();
        Log.d(this.TAG, "onHostStopAndNotifyActionStop " + this.mIsFinished, new Object[0]);
        if (this.mIsRecording) {
            this.mIsRecording = false;
            stopVideoRecording();
        }
        resumePreviewIfNeeded();
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        onCameraOpened();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        this.mCallback.zh().m(true);
        keepScreenOnAwhile();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (!this.mIsRecording) {
            V3.F fA = V3.F.a();
            if (fA == null) {
                return super.onBackPressed();
            }
            fA.onBackPressed();
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (jCurrentTimeMillis - ((C3305a) interfaceC3306b).f28146a > com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            ((C3305a) interfaceC3306b).f28146a = jCurrentTimeMillis;
            LogU.i(this.TAG, "onBackPressed, press again to stop recording");
            c1.impl().ifPresent(new P.a(22));
        } else {
            stopVideoRecording();
        }
        return true;
    }

    public void onCameraOpened() {
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9990j);
        startPreviewSession();
        checkLastVideoValid();
        initDollyZoomMode();
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @JacocoForceIgnore
    public void onCancelClicked() {
        resetAndUnlock3A();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean onDrawFrame(InterfaceC2342g interfaceC2342g, float[] fArr, Rect rect, C2341f c2341f, Size size) {
        return false;
    }

    @Override // V3.E
    public void onExitClicked() {
        Log.d(this.TAG, "onExitClicked", new Object[0]);
        cancelVideoCountDown();
        this.mVideoFile.a();
    }

    @Override // F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // V3.E
    public void onFragmentResume() {
        Log.d(this.TAG, "onFragmentResume, cameraState = " + this.mCameraManager.D(), new Object[0]);
        if (this.mPendingStart) {
            this.mPendingStart = false;
        }
        if (this.mCameraManager.D() == 0 && this.mCameraManager.r().Z()) {
            resumePreview();
        }
    }

    @Override // V3.E
    public void onGuideClicked() {
        Log.d(this.TAG, "onGuideClicked", new Object[0]);
        this.mPendingStart = true;
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        Log.d(this.TAG, "onInactive", new Object[0]);
        super.onInactive();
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
        g.a.f8386a.d(V3.F.class).ifPresent(new E3.b(this, 13));
        Handler handler2 = this.mHandler;
        if (handler2 != null) {
            handler2.post(new RunnableC0571i(this, 18));
        }
        this.mCallback.zh().m(false);
        if (this.mDollyZoomCamera != null) {
            Log.d(this.TAG, "onDestroy mDollyZoomCamera will be destructed", new Object[0]);
            this.mCallback.Cf().t(new R0(7, this, this.mDollyZoomCamera));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        V3.F fA;
        if (!this.mCameraManager.i0() || (fA = V3.F.a()) == null || !fA.canSnap()) {
            return false;
        }
        if (i10 == 24 || i10 == 25) {
            if (handleVolumeKeyEvent(i10 == 24 || i10 == 88, true, keyEvent, keyEvent.getDevice() != null ? keyEvent.getDevice().isExternal() : false)) {
                return true;
            }
        } else {
            if (i10 == 27 || i10 == 66) {
                if (keyEvent.getRepeatCount() == 0) {
                    performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
                }
                return true;
            }
            if (i10 == 87 || i10 == 88) {
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 == 4 && InterfaceC1072h.a().s1()) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @WorkerThread
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        Handler handler;
        Log.d(this.TAG, "onNewUriArrived isAlive:" + this.mModuleStateMgr.w() + " mHandler:" + this.mHandler, new Object[0]);
        super.onNewUriArrived(uri, z4, str, z7);
        if (!this.mModuleStateMgr.w() || (handler = this.mHandler) == null) {
            return;
        }
        handler.post(new D1(uri, 20));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
    }

    @Override // P5.AbstractC0984a.j
    public boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        try {
            if (this.mDollyZoomCamera == null) {
                Log.w(this.TAG, "mDollyZoomCamera is null, PushExtraYAndUVFrame fail", new Object[0]);
                return true;
            }
            synchronized (this.mLock) {
                try {
                    if (this.mInitRender) {
                        this.mDollyZoomCamera.j(image);
                        onDollyZoomState();
                        this.mFramePushed = true;
                    }
                } finally {
                }
            }
            this.mCallback.Cf().requestRender();
        } catch (IllegalStateException e) {
            Log.w(this.TAG, "addPreviewFrame fail, " + e.getMessage(), new Object[0]);
        }
        return true;
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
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

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        V3.B.impl().ifPresent(new a2.d(13));
    }

    @Override // V3.E
    public void onSaveClicked() {
        saveVideo();
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        if (!checkShutterCondition()) {
            return false;
        }
        this.mModuleStateMgr.q(i10);
        if (this.mIsRecording) {
            LogU.i(this.TAG, "onShutterButtonClick stopVideoRecording");
            this.mIsVideoSaved = false;
            stopVideoRecording();
        } else {
            Handler handler = this.mHandler;
            if (handler == null || handler.hasMessages(71) || !C0624s3.c()) {
                LogU.i(this.TAG, "onShutterButtonClick startVideoRecording");
                startVideoRecording();
            } else {
                playCameraSound(2);
                this.mHandler.sendEmptyMessageDelayed(71, START_RECORDING_OFFSET);
            }
        }
        if (this.mCameraManager.r() != null) {
            if (this.mCameraManager.n()) {
                this.mCameraManager.N().d(!this.mIsRecording);
            }
            if (this.mCameraManager.O()) {
                this.mCameraManager.N().i(!this.mIsRecording);
            }
            boolean zBooleanValue = ((Boolean) Optional.ofNullable(this.mCameraManager).map(new C0627t1(0)).map(new C0561g(14)).orElse(Boolean.FALSE)).booleanValue();
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder("onShutterButtonClick mIsRecording:");
            sb2.append(this.mIsRecording);
            sb2.append(" isCAF:");
            sb2.append(!zBooleanValue);
            Log.d(str, sb2.toString(), new Object[0]);
            if (!this.mIsRecording && !zBooleanValue) {
                this.mCameraManager.N().I(1);
            }
            this.mCameraManager.r().q0();
        }
        this.mIsRecording = !this.mIsRecording;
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

    @Override // V3.E
    public void onStopClicked() {
        C1439d.f().r();
        Log.d(this.TAG, "onStopClicked", new Object[0]);
    }

    @Override // o5.InterfaceC3094j
    public void onSurfaceChanged(int i10, int i11) {
        Rect rectB = C3294f.B(getDisplayRotation(), C3290b.p(1), C3294f.j());
        Rect rect = new Rect();
        this.mRenderRect = rect;
        rect.right = rectB.width();
        this.mRenderRect.bottom = rectB.height();
        Rect rect2 = this.mRenderRect;
        rect2.left = rectB.left;
        rect2.top = i11 - rect2.bottom;
        this.mInitRender = false;
        Log.d(this.TAG, "onSurfaceChanged", new Object[0]);
    }

    @JacocoForceIgnore
    public void onSurfaceCreated() {
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ void onSurfaceViewPause() {
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ void onSurfaceViewResume() {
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
        return !isBlockSnap() && this.mModuleStateMgr.w();
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
        Log.d(this.TAG, "pausePreview", new Object[0]);
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().j0();
        }
        this.mIsFinished = true;
        this.mCameraManager.j(0);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.D() == 0 || keyEvent.getRepeatCount() != 0) {
            return;
        }
        if (!z4) {
            onShutterButtonFocus(false, 0);
            return;
        }
        trackKeyShutterEvent(keyEvent, false, i10);
        onShutterButtonFocus(true, 1);
        onShutterButtonClick(i10);
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ void prepareGL() {
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(V3.R0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(V3.E.class, this);
        getModuleCallback().H4().d(V3.B.class, O0.class);
    }

    @Override // A.S2
    public void releaseRender() {
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        Log.d(this.TAG, "resumePreview", new Object[0]);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            abstractC0984aR.q0();
            this.mCameraManager.j(1);
        }
    }

    @Override // V3.E
    public void setFinishProcessingState(boolean z4) {
        this.mIsFinishProcessing = z4;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4) {
            resumePreviewIfNeeded();
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return this.mIsRecording || this.mIsFinished;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ int skipFrameDrawnNum() {
        return 0;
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

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void unRegisterModulePersistProtocol() {
        super.unRegisterModulePersistProtocol();
        Log.d(this.TAG, "unRegisterModulePersistProtocol", new Object[0]);
        getModuleCallbackOpt().map(new C0597n0(15)).ifPresent(new C1527n(3));
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(V3.R0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(V3.E.class, this);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // A.S2
    public boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        MediaEffectCamera mediaEffectCamera = this.mDollyZoomCamera;
        if (mediaEffectCamera == null || this.mRenderRect == null) {
            Log.w(this.TAG, "mDollyZoomCamera or mRenderRect is null: mDollyZoomCamera=" + this.mDollyZoomCamera + ", mRenderRect=" + this.mRenderRect, new Object[0]);
            return false;
        }
        if (this.mInitRender) {
            if (this.mFramePushed) {
                mediaEffectCamera.l();
                return true;
            }
            Log.w(this.TAG, "onDrawFrame failed! preview frame not pushed", new Object[0]);
            return false;
        }
        Log.d(this.TAG, "onDrawFrame InitRender start", new Object[0]);
        this.mDollyZoomCamera.b();
        MediaEffectCamera mediaEffectCamera2 = this.mDollyZoomCamera;
        Rect rect2 = this.mRenderRect;
        mediaEffectCamera2.i(rect2.left, rect2.top, rect2.right, rect2.bottom, C3299k.f());
        this.mInitRender = true;
        Log.d(this.TAG, "onDrawFrame InitRender end mInitRender = " + this.mInitRender, new Object[0]);
        return false;
    }
}
