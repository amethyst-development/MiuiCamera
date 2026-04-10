package com.android.camera.module;

import A.B2;
import A.C0550d3;
import A.C0591m;
import A.C0597n0;
import A.C0624s3;
import A.C0644w3;
import A.C0649x3;
import A.D1;
import A.K0;
import A.RunnableC0571i;
import A.RunnableC0650y;
import A.S2;
import A.S3;
import A.X3;
import Ge.a;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.W0;
import S3.g;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1105y;
import V3.O0;
import V3.R0;
import V3.c1;
import V3.e1;
import V3.i1;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.view.ViewCompat;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.loader.camera2.FocusTask;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.fenshen.CloneUtil;
import com.xiaomi.fenshen.FenShenCam;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import f6.C2341f;
import f6.InterfaceC2342g;
import j3.C2791b;
import j6.C2797b;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import l4.E;
import l4.h;
import o5.InterfaceC3094j;
import p4.C3134a;
import rc.RunnableC3235a;
import s0.C3290b;
import s0.C3294f;
import s3.C3305a;
import v9.C3497a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class CloneModule extends BaseModule implements AbstractC0984a.f, AbstractC0984a.j, S2, InterfaceC3094j, InterfaceC1088p, InterfaceC1105y, AbstractC0984a.i {
    public static final int DURATION_COPY_RECORDING = 10000;
    public static final int DURATION_VIDEO_RECORDING = 10000;
    protected static final int MAX_PHOTO_SUBJECT_COUNT = 4;
    private static final int MAX_VIDEO_SUBJECT_COUNT = 2;
    protected static final int MIN_FRAME_COUNT_TO_STOP = 15;
    protected static final int MIN_SUBJECT_COUNT = 2;
    protected static final long START_OFFSET_MS = 450;
    protected static final long START_RECORDING_OFFSET = 300;
    protected static final int STATE_CAPTURING = 1;
    protected static final int STATE_COMPOSE = 2;
    protected static final int STATE_PREVIEW = 0;
    private static final String TAG = "CloneModule";
    protected Size mAlgorithmPreviewSize;
    private FenShenCam.Listener mCloneListener;
    protected CountDownTimer mCountDownTimer;
    protected boolean mIsFinished;
    private byte[] mJpgBytes;
    protected FenShenCam.Message mLastMessage;
    protected FenShenCam.Mode mMode;
    protected long mOnResumeTime;
    protected boolean mPendingStart;
    private boolean mReceivedState;
    protected SensorStateManager.p mSensorStateListener;
    private int mSurfaceHeight;
    private int mSurfaceWidth;
    private long mTouchFocusStartingTime;
    private C3134a mVideoFile;
    private ParcelFileDescriptor mVideoFileDescriptor;
    protected String mVideoFileName;
    protected String mVideoFilePath;
    protected boolean mIsDuringShooting = false;
    private boolean mIsSegmentRecording = false;
    private int mLastSubjectCount = 0;
    private int mSubjectCount = 0;
    private boolean mScrolled = false;
    protected int mFrameCount = 0;
    protected boolean mInRecording = false;
    protected boolean mDetectedPerson = false;
    protected AtomicInteger mCaptureState = new AtomicInteger(0);

    public class a extends CountDownTimer {
        public a(long j10) {
            super(j10, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            CloneModule.this.onShutterButtonClick(10);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            CloneModule.this.updateRecordingTime(j10);
        }
    }

    public class b extends SensorStateManager.o {
        public b() {
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void a(double d) {
            if (InterfaceC1087o0.impl().get().If(true)) {
                return;
            }
            CloneModule cloneModule = CloneModule.this;
            if (cloneModule.mModuleStateMgr.isPaused() || !Jg.i.t(System.currentTimeMillis(), cloneModule.mTouchFocusStartingTime, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || cloneModule.mIsDuringShooting || cloneModule.mCameraManager.I0() == null || !cloneModule.mCameraManager.I0().L0() || cloneModule.isRecording()) {
                return;
            }
            cloneModule.mCameraManager.I0().r0();
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            CloneModule cloneModule = CloneModule.this;
            return cloneModule.mModuleStateMgr.w() && cloneModule.mCameraManager.D() != 0;
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15577a;

        static {
            int[] iArr = new int[FenShenCam.Message.values().length];
            f15577a = iArr;
            try {
                iArr[FenShenCam.Message.PREVIEW_PERSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15577a[FenShenCam.Message.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15577a[FenShenCam.Message.PREVIEW_NO_PERSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15577a[FenShenCam.Message.ALIGN_OK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15577a[FenShenCam.Message.ALIGN_WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15577a[FenShenCam.Message.ALIGN_TOO_LARGE_OR_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15577a[FenShenCam.Message.NO_PERSON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15577a[FenShenCam.Message.SAVE_VIDEO_SUCCESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15577a[FenShenCam.Message.PAUSED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15577a[FenShenCam.Message.ERROR_INIT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15577a[FenShenCam.Message.ERROR_RUNTIME.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15577a[FenShenCam.Message.EDIT_POS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f15577a[FenShenCam.Message.PLAY_CURRENT_POS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f15577a[FenShenCam.Message.PLAY_ONE_TIME.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public static class d implements FenShenCam.Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<CloneModule> f15578a;

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void onMessage(FenShenCam.Message message) {
            CloneModule cloneModule = this.f15578a.get();
            Log.d(CloneModule.TAG, "StateListener.onMessage, msg: " + message + ", module: " + cloneModule, new Object[0]);
            if (cloneModule != null) {
                cloneModule.onCloneMessage(message);
            }
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void onPhotoResult(byte[] bArr) {
            CloneModule cloneModule = this.f15578a.get();
            Log.d(CloneModule.TAG, "onPhotoResult length = " + bArr.length + ", module = " + cloneModule, new Object[0]);
            if (cloneModule != null) {
                cloneModule.setPhotoResultState(true);
                cloneModule.onPhotoResult(bArr);
            }
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void onStartPreview() {
            CloneModule cloneModule = this.f15578a.get();
            Log.d(CloneModule.TAG, "onStartPreview " + cloneModule, new Object[0]);
            if (cloneModule == null || !cloneModule.mModuleStateMgr.w()) {
                return;
            }
            cloneModule.resumePreview();
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void onStopPreview() {
            CloneModule cloneModule = this.f15578a.get();
            Log.d(CloneModule.TAG, "onStopPreview " + cloneModule, new Object[0]);
            if (cloneModule != null) {
                cloneModule.pausePreview();
            }
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void onStopRecord() {
            Log.d(CloneModule.TAG, "onStopRecord", new Object[0]);
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void onSubjectCount(int i10) {
            CloneModule cloneModule = this.f15578a.get();
            if (cloneModule != null) {
                cloneModule.onSubjectCountChange(i10);
            }
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void onThumbnailResult(byte[] bArr, int i10, int i11, int i12) {
            V3.A a10 = V3.A.a();
            if (a10 != null) {
                a10.onThumbnailResult(bArr, i10, i11, i12);
            }
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        @WorkerThread
        public final void onVideoSaved(int i10) {
            LogK.i(CloneModule.TAG, "saveVideo timeUsedMs " + i10);
            CloneModule cloneModule = this.f15578a.get();
            if (cloneModule != null) {
                cloneModule.onVideoSaveFinish();
                cloneModule.closeVideoFileDescriptor();
            }
        }

        @Override // com.xiaomi.fenshen.FenShenCam.Listener
        public final void requestRender() {
            CloneModule cloneModule = this.f15578a.get();
            if (cloneModule != null) {
                cloneModule.mCallback.Cf().requestRender();
            }
        }
    }

    public CloneModule() {
        d dVar = new d();
        dVar.f15578a = new WeakReference<>(this);
        this.mCloneListener = dVar;
        this.mReceivedState = false;
        this.mSensorStateListener = new b();
    }

    private void cancelVideoCountDown() {
        if (this.mCountDownTimer != null) {
            Log.d(TAG, "cancelVideoCountDown", new Object[0]);
            this.mCountDownTimer.cancel();
            this.mCountDownTimer = null;
            hiddenTopRecordingTime();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeVideoFileDescriptor() {
        ParcelFileDescriptor parcelFileDescriptor = this.mVideoFileDescriptor;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e) {
                Log.e(TAG, "closeVideoFileDescriptor(): failed", e);
            }
            this.mVideoFileDescriptor = null;
        }
    }

    private void hiddenTopRecordingTime() {
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.setRecordingTimeState(2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void initCloneMode() {
        FenShenCam.init(this.mAlgorithmPreviewSize.getWidth(), this.mAlgorithmPreviewSize.getHeight(), Global.getContext().getFilesDir().getAbsolutePath(), Global.getContext().getApplicationInfo().nativeLibraryDir);
        FenShenCam.setListener(this.mCloneListener);
        FenShenCam.setMode(this.mMode);
        this.mPendingStart = true;
        initCloneMode(this.mMode);
        this.mCallback.Cf().F(this);
    }

    private boolean isConsumeOnScrollEvent() {
        V3.A a10 = V3.A.a();
        return this.mMode == FenShenCam.Mode.MCOPY && (a10 == null ? null : a10.getStatus()) == W1.k.f9776c;
    }

    private boolean isConsumeTouchEvent() {
        V3.A a10 = V3.A.a();
        W1.k status = a10 == null ? null : a10.getStatus();
        return this.mMode == FenShenCam.Mode.MCOPY && (status == W1.k.d || status == W1.k.f9776c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$14() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCloneMessage$0(V3.A a10) {
        if (a10.isAdded()) {
            a10.L7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCloneMessage$1() {
        V3.A.impl().ifPresent(new com.android.camera.features.mode.capture.j(13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCloneMessage$3(FenShenCam.Message message, int i10) {
        this.mDetectedPerson = message == FenShenCam.Message.START || message == FenShenCam.Message.PREVIEW_PERSON;
        V3.A a10 = V3.A.a();
        if (a10 == null || !a10.isAdded()) {
            Log.w(TAG, "updateCaptureMessage return cloneProcess is null, " + message.toString(), new Object[0]);
            return;
        }
        FenShenCam.Message message2 = FenShenCam.Message.ALIGN_TOO_LARGE_OR_FAILED;
        if (message == message2 && this.mMode == FenShenCam.Mode.MCOPY && this.mIsDuringShooting) {
            Log.d(TAG, "too much movement, stop capture", new Object[0]);
            a10.I(R.string.fao, false);
            onShutterButtonClick(10, true);
            return;
        }
        if (message == message2 && FenShenCam.getCurrentSubjectCount() >= 2) {
            Log.d(TAG, "too much movement, stop capture", new Object[0]);
            a10.I(R.string.fao, false);
            a10.N(true);
            C1439d.f().r();
            return;
        }
        if (onCloneMessage(this.mMode, message, a10, i10)) {
            if (message == message2 || (message == FenShenCam.Message.NO_PERSON && FenShenCam.getCurrentSubjectCount() == 0)) {
                Log.d(TAG, "onCloneMessage " + message.toString(), new Object[0]);
                resetAndUnlock3A();
                C1439d.f().r();
                cancelVideoCountDown();
                a10.a3(false);
                a10.H7(this.mMode.name(), true);
                this.mHandler.postDelayed(new H1.i(3), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFragmentResume$11() {
        onCloneMessage(FenShenCam.Message.START);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInactive$10() {
        FenShenCam.release();
        closeVideoFileDescriptor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNewUriArrived$9(Uri uri) {
        this.mJpgBytes = null;
        V3.A.impl().ifPresent(new C0591m(uri, 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPhotoResult$7(final V3.A a10) {
        this.mHandler.post(new Runnable() { // from class: com.android.camera.module.z
            @Override // java.lang.Runnable
            public final void run() {
                a10.p4(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$13() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showStopAndCancel$4() {
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            a10.showStopAndCancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopCaptureToPreviewResult$5() {
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            stopCaptureToPreviewResult(this.mMode);
            this.mReceivedState = false;
            a10.N(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPhotoResult(byte[] bArr) {
        this.mJpgBytes = bArr;
        V3.A.impl().ifPresent(new K0(this, 14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSubjectCountChange(int i10) {
        if (this.mLastSubjectCount == i10) {
            return;
        }
        Log.d(TAG, C0644w3.i("onSubjectCountChange ", i10), new Object[0]);
        enableCameraControls(true);
        this.mLastSubjectCount = i10;
        FenShenCam.Mode mode = this.mMode;
        if (mode == FenShenCam.Mode.PHOTO) {
            if (i10 == 2) {
                showStopAndCancel();
                return;
            } else {
                if (i10 == 4) {
                    stopCaptureToPreviewResult();
                    return;
                }
                return;
            }
        }
        if (mode == FenShenCam.Mode.VIDEO) {
            if (i10 == getMaxVideoSubjectCount()) {
                stopCaptureToPreviewResult();
            }
        } else {
            if (mode != FenShenCam.Mode.MCOPY || i10 < 0) {
                return;
            }
            stopCaptureToPreviewResult();
        }
    }

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f9996p);
    }

    private void resetAndUnlock3A() {
        Log.d(TAG, "resetAndUnlock3A", new Object[0]);
        this.mIsDuringShooting = false;
        this.mIsSegmentRecording = false;
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(false);
        }
        if (this.mCameraManager.O()) {
            this.mCameraManager.N().i(false);
        }
        this.mCameraManager.N().I(4);
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().q0();
        }
    }

    private void savePhoto(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (options.outWidth == 0 || options.outHeight == 0) {
            Log.w(TAG, "savePhoto error, can't decode bounds", new Object[0]);
            return;
        }
        String strA = C0550d3.a(System.currentTimeMillis());
        LogK.i(TAG, "savePhoto title " + strA + ", length " + bArr.length);
        h.a aVar = new h.a();
        aVar.f23510c = bArr;
        aVar.d = true;
        aVar.f23488r = strA;
        aVar.f23519n = System.currentTimeMillis();
        aVar.f23509a = null;
        aVar.f23517l = null;
        aVar.f23512g = options.outWidth;
        aVar.f23513h = options.outHeight;
        aVar.f23514i = 0;
        aVar.f23489s = true;
        aVar.f23520o = null;
        aVar.f23518m = null;
        aVar.f23490t = -1;
        v9.f fVar = new v9.f();
        fVar.f29228y = this.mModuleIndex;
        aVar.f23518m = fVar;
        this.mCallback.L2().c(new l4.h(aVar));
    }

    private void setOrientation(int i10, int i11) {
        if (i10 == -1) {
            return;
        }
        ((C3305a) this.mAppStateMgr).f28147c = i10;
        checkActivityOrientation();
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        if (c3305a.b != i11) {
            c3305a.b = i11;
            setOrientationParameter();
            V3.A a10 = V3.A.a();
            if (a10 != null) {
                a10.Dc();
            }
            Log.d(TAG, B2.e(i10, i11, "orientation=", ", orientationCompensation="), new Object[0]);
        }
    }

    private void setOrientationParameter() {
        if (isDeparted() || this.mCameraManager.r() == null || ((C3305a) this.mAppStateMgr).f28147c == -1) {
            return;
        }
        if (this.mCameraManager.i0() && this.mCameraManager.D() == 1) {
            updatePreferenceInWorkThread(35);
        } else {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new X3(this, 15));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPhotoResultState(boolean z4) {
        this.mReceivedState = z4;
    }

    private void showStopAndCancel() {
        this.mHandler.post(new Rc.b(1));
    }

    private void statCaptureHint(FenShenCam.Message message) {
        if (message != this.mLastMessage) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_clone";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new F4.a(this.mMode, message));
            iVar.d();
        }
    }

    private void updateDeviceOrientation() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    private void updateFocusMode() {
        this.mCameraManager.a0(this.mCameraManager.I0().a0(getFocusMode()));
    }

    private void updateLiveRelated() {
        this.mCameraManager.r().b1(this, null);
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

    public void cancelPhotoOrVideo() {
        if (this.mMode == FenShenCam.Mode.PHOTO) {
            FenShenCam.cancelPhoto();
        } else {
            FenShenCam.cancelVideo();
        }
        this.mCaptureState.set(0);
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
    public boolean checkShutterCondition() {
        if (isIgnoreTouchEvent()) {
            Log.w(TAG, "checkShutterCondition: ignoreTouchEvent=" + isIgnoreTouchEvent(), new Object[0]);
            return false;
        }
        if (l4.C.q()) {
            Log.w(TAG, "checkShutterCondition: low storage", new Object[0]);
            return false;
        }
        V3.A a10 = V3.A.a();
        if (a10 == null || !a10.canSnap()) {
            Log.w(TAG, "checkShutterCondition: can't snap", new Object[0]);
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
        Log.d(TAG, "closeCamera E", new Object[0]);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Cf().D(null);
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
        Log.d(TAG, "closeCamera X", new Object[0]);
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
            case 25:
                focusCenter();
                return true;
            case 29:
                this.mCameraManager.V0();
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

    public void delayTriggerShooting() {
        Handler handler = this.mHandler;
        if (handler == null || handler.hasMessages(71)) {
            return;
        }
        if (!C0624s3.c()) {
            startVideoRecording();
        } else {
            playCameraSound(2);
            this.mHandler.sendEmptyMessageDelayed(71, 300L);
        }
    }

    public void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 == null || !k10.isActivityPaused()) {
            return;
        }
        this.mCallback.a1();
        this.mCallback.sf(this, true);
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

    public int getDurationVideoRecording() {
        FenShenCam.Mode mode = FenShenCam.Mode.PHOTO;
        return 10000;
    }

    public int getMaxVideoSubjectCount() {
        return 2;
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ int getProcessorType() {
        return 0;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new Vc.a(15));
        } else if (i10 == 4) {
            checkActivityOrientation();
            if (SystemClock.uptimeMillis() - this.mOnResumeTime < 5000) {
                this.mHandler.sendEmptyMessageDelayed(4, 100L);
            }
        } else if (i10 == 9) {
            initCloneMode();
        } else if (i10 == 17) {
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(3);
            getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.f(9));
            this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
        } else if (i10 == 31) {
            setOrientationParameter();
        } else if (i10 == 51) {
            onCameraOpenedFail();
        } else if (i10 == 71) {
            startVideoRecording();
        } else {
            if (i10 != 72) {
                return super.handleMessage(i10, message);
            }
            if (this.mInRecording) {
                this.mFrameCount++;
            }
        }
        return true;
    }

    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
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
        if (C3594c.f29863i) {
            return true;
        }
        return this.mCameraManager.i0();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        Handler handler = this.mHandler;
        if (handler == null || !handler.hasMessages(71)) {
            return this.mIsDuringShooting;
        }
        return true;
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

    public boolean isVideoMode() {
        FenShenCam.Mode mode = this.mMode;
        return mode == FenShenCam.Mode.VIDEO || mode == FenShenCam.Mode.MCOPY;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean judgeTapableRectByUiStyle() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Bg.l.u(CameraSchedulers.sASDScheduler, new D1(this, 19));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        super.onActionStop();
        Log.d(TAG, "onHostStopAndNotifyActionStop " + this.mIsFinished, new Object[0]);
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(71)) {
            this.mHandler.removeMessages(71);
            Log.d(TAG, "remove delay message of 'startVideoRecording'", new Object[0]);
        }
        onHostStopAndNotifyActionStop(this.mMode);
        resumePreviewIfNeeded();
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        CloneUtil.initResources(Global.getContext());
        this.mCallback.zh().n(this.mSensorStateListener);
        this.mMode = W1.c.f9761a;
        onCameraOpened();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        this.mCallback.zh().m(true);
        keepScreenOnAwhile();
        onCreate(this.mMode);
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // V3.InterfaceC1105y
    public void onAdjustClicked() {
        if (this.mMode == FenShenCam.Mode.MCOPY) {
            Log.d(TAG, "onAdjustClicked", new Object[0]);
            FenShenCam.editMultiCopy();
        }
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onAllHalFrameReceived() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        V3.A a10 = V3.A.a();
        if (a10 == null) {
            return super.onBackPressed();
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_clone";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("value_clone_click_back", "attr_operate_state");
        iVar.d();
        a10.x3();
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onBroadcastReceived(Context context, Intent intent) {
        if (intent == null || !this.mModuleStateMgr.w()) {
            return;
        }
        if ("com.android.camera.action.SPEECH_SHUTTER".equals(intent.getAction())) {
            Log.d(TAG, "on Receive speech shutter broadcast action intent", new Object[0]);
            if (this.mMode != FenShenCam.Mode.PHOTO) {
                Log.w(TAG, "on Speech shutter: not PHOTO mode", new Object[0]);
                return;
            }
            onShutterButtonClick(110);
        }
        super.onBroadcastReceived(context, intent);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    public void onCameraOpened() {
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9990j);
        startPreviewSession();
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        this.mCallback.Cf().D(this);
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // V3.InterfaceC1105y
    public void onCancelClicked() {
        cancelPhotoOrVideo();
        resetAndUnlock3A();
        FenShenCam.start();
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onCaptureCompleted(boolean z4) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onCaptureProgress(W0 w02, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public /* bridge */ /* synthetic */ void onCaptureShutter(W0 w02) {
    }

    @Override // P5.AbstractC0984a.i
    public P9.o onCaptureStart(P9.o oVar, P5.N n5) {
        return oVar;
    }

    @Override // V3.InterfaceC1105y
    public void onCloneGuideClicked() {
        Log.d(TAG, "onCloneGuideClicked", new Object[0]);
        this.mPendingStart = true;
        cancelPhotoOrVideo();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void onCloneMessage(final FenShenCam.Message message) {
        int i10 = c.f15577a[message.ordinal()];
        final int i11 = R.string.faj;
        switch (i10) {
            case 1:
            case 2:
                i11 = R.string.fai;
                break;
            case 3:
                statCaptureHint(message);
                break;
            case 4:
                i11 = R.string.fa0;
                break;
            case 5:
                statCaptureHint(message);
                i11 = R.string.fam;
                break;
            case 6:
                statCaptureHint(message);
                i11 = R.string.fak;
                break;
            case 7:
                enableCameraControls(true);
                statCaptureHint(message);
                break;
            case 8:
                onVideoSaveFinish();
                i11 = -1;
                break;
            case 9:
                Log.d(TAG, "onCloneMessage PAUSED", new Object[0]);
                FenShenCam.Mode mode = this.mMode;
                if (mode == FenShenCam.Mode.VIDEO || mode == FenShenCam.Mode.MCOPY) {
                    this.mHandler.post(new RunnableC1564x());
                }
                i11 = -1;
                break;
            case 10:
            case 11:
                onError();
                i11 = -1;
                break;
            case 12:
            case 13:
            case 14:
                onCloneMessage(this.mMode, message, V3.A.a(), -1);
                i11 = -1;
                break;
            default:
                i11 = -1;
                break;
        }
        this.mLastMessage = message;
        if (i11 != -1) {
            this.mHandler.post(new Runnable() { // from class: com.android.camera.module.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15826a.lambda$onCloneMessage$3(message, i11);
                }
            });
        }
    }

    public void onCreate(FenShenCam.Mode mode) {
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // A.S2
    public /* bridge */ /* synthetic */ boolean onDrawFrame(InterfaceC2342g interfaceC2342g, float[] fArr, Rect rect, C2341f c2341f, Size size) {
        return false;
    }

    @JacocoForceIgnore
    public void onError() {
    }

    @Override // V3.InterfaceC1105y
    public void onExitClicked() {
        Log.d(TAG, "onExitClicked", new Object[0]);
        if (isVideoMode()) {
            cancelVideoCountDown();
        }
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onFlashReady() {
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
            Log.v(TAG, String.format(Locale.ENGLISH, "FocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
            if (!this.mCameraManager.I0().G0() && this.mCameraManager.D() != 3) {
                this.mCameraManager.j(1);
            }
            this.mCameraManager.I0().p0(focusTask);
            this.mCallback.zh().h();
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
        } else if (focusTask.d) {
            Log.v(TAG, String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
        }
        String str = focusTask.d() ? "onAutoFocusMoving start" : null;
        if (C2797b.b && str != null) {
            Log.v(TAG, str);
        }
        if (this.mCameraManager.D() != 3 || focusTask.f15663a == 3) {
            this.mCameraManager.I0().p0(focusTask);
        }
    }

    @Override // V3.InterfaceC1105y
    public void onFragmentResume() {
        V3.A a10;
        Log.d(TAG, "onFragmentResume, cameraState = " + this.mCameraManager.D() + ", mMode = " + this.mMode + ", capture state = " + this.mCaptureState.get(), new Object[0]);
        if (this.mPendingStart) {
            this.mPendingStart = false;
            cancelPhotoOrVideo();
            FenShenCam.start();
        }
        if (this.mMode == FenShenCam.Mode.PHOTO && this.mCaptureState.get() == 2 && !this.mReceivedState && (a10 = V3.A.a()) != null && a10.isAdded()) {
            a10.Q3();
        }
        if (this.mCameraManager.D() == 0 && this.mCameraManager.r().Z()) {
            resumePreview();
            this.mCaptureState.set(0);
        }
        if (this.mMode == FenShenCam.Mode.MCOPY) {
            this.mCallback.Cf().t(new RunnableC0650y(this, 17));
        }
    }

    @Override // V3.InterfaceC1105y
    public void onGiveUpClicked() {
        Log.d(TAG, "onGiveUpClicked", new Object[0]);
        cancelPhotoOrVideo();
        resetAndUnlock3A();
        FenShenCam.start();
    }

    @Override // V3.InterfaceC1105y
    public void onGiveUpEditClicked() {
        if (this.mMode == FenShenCam.Mode.MCOPY) {
            Log.d(TAG, "onGiveUpEditClicked", new Object[0]);
            FenShenCam.cancelEdit();
        }
    }

    public void onHostStopAndNotifyActionStop(FenShenCam.Mode mode) {
        if (this.mIsSegmentRecording) {
            this.mIsSegmentRecording = false;
            stopVideoRecording(true);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        Log.d(TAG, "onInactive", new Object[0]);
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
        this.mCallback.zh().m(false);
        V3.A.impl().ifPresent(new i1(17));
        Log.d(TAG, A.O.b("release done ", this.mCallback.Cf().f27132p.l(new RunnableC3235a(new RunnableC0571i(this, 17)), 1200L)), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        V3.A a10 = V3.A.a();
        if (a10 != null && a10.getStatus() == W1.k.d) {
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

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @WorkerThread
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        Handler handler;
        super.onNewUriArrived(uri, z4, str, z7);
        if (!this.mModuleStateMgr.w() || (handler = this.mHandler) == null) {
            return;
        }
        handler.post(new Fc.h(3, this, uri));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTakenFinished(boolean z4, long j10, int i10) {
    }

    @Override // P5.AbstractC0984a.i
    public boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        V3.A a10 = V3.A.a();
        if (a10 != null && a10.getStatus() != W1.k.f9775a) {
            Log.w(TAG, "onPictureTakenImageConsumed not capturing", new Object[0]);
            return true;
        }
        FenShenCam.addPhoto(image);
        trackGeneralInfo(false, null, false, 0, Boolean.FALSE);
        return true;
    }

    @Override // V3.InterfaceC1105y
    public void onPlayClicked() {
        if (this.mMode == FenShenCam.Mode.MCOPY) {
            Log.d(TAG, "onPlayClicked", new Object[0]);
            FenShenCam.playPreview();
        }
    }

    @Override // P5.AbstractC0984a.j
    public boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        if (this.mCaptureState.get() == 2) {
            Log.d(TAG, "onPreviewFrame drop image", new Object[0]);
            K k10 = this.mCallback;
            if (k10 != null) {
                k10.Cf().requestRender();
            } else {
                Log.w(TAG, "onPreviewFrame can't requestRender", new Object[0]);
            }
            return true;
        }
        try {
            if (this.mInRecording) {
                this.mHandler.obtainMessage(72).sendToTarget();
            }
            LogC.v(TAG, "addPreviewFrame E", new Object[0]);
            FenShenCam.addPreviewFrame(image);
            LogC.v(TAG, "addPreviewFrame X", new Object[0]);
        } catch (IllegalStateException e) {
            Log.w(TAG, "addPreviewFrame fail, " + e.getMessage(), new Object[0]);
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
            Log.d(TAG, "sessionFailed due to surfaceTexture expired, retry", new Object[0]);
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

    @Override // V3.InterfaceC1105y
    public void onResetEditClicked() {
        if (this.mMode == FenShenCam.Mode.MCOPY) {
            Log.d(TAG, "onResetEditClicked", new Object[0]);
            FenShenCam.resetEdit();
        }
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
        V3.B bA = V3.B.a();
        if (bA == null) {
            Log.w(TAG, "onReviewDoneClicked return, configChanges is null", new Object[0]);
        } else {
            bA.Gb("PHOTO", false);
        }
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.p(6));
    }

    @Override // V3.InterfaceC1105y
    public void onSaveClicked() {
        if (this.mMode != FenShenCam.Mode.PHOTO) {
            saveVideo();
            return;
        }
        byte[] bArr = this.mJpgBytes;
        if (bArr != null) {
            savePhoto(bArr);
        }
    }

    @Override // V3.InterfaceC1105y
    public void onSaveEditClicked() {
        if (this.mMode == FenShenCam.Mode.MCOPY) {
            Log.d(TAG, "onConfirmClicked", new Object[0]);
            FenShenCam.saveEdit();
        }
    }

    @Override // V3.InterfaceC1105y
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        LogC.v(TAG, "onScroll  (" + motionEvent.getX() + ab.b + motionEvent.getY() + ")  drag (" + motionEvent2.getX() + ab.b + motionEvent2.getY() + ")", new Object[0]);
        if (!isConsumeOnScrollEvent()) {
            return false;
        }
        FenShenCam.sendTouchEvent(FenShenCam.TEventType.DRAG, 0.0f, motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY());
        this.mScrolled = true;
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        onShutterButtonClick(i10, false);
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
        if (this.mModuleStateMgr.isPaused() || this.mIsDuringShooting || this.mCameraManager.r() == null || !this.mCameraManager.r().Z() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0) {
            Log.w(TAG, "onSingleTapUp: ignore, mIsDuringShooting " + this.mIsDuringShooting + ", getCameraState = " + this.mCameraManager.D(), new Object[0]);
            return;
        }
        if (!this.mCameraManager.i0()) {
            Log.w(TAG, "onSingleTapUp: frame not available", new Object[0]);
            return;
        }
        if (handleBackStackFromTapDown(i10, i11)) {
            Log.w(TAG, "onSingleTapUp: ignore, handleBackStackFromTapDown", new Object[0]);
            return;
        }
        InterfaceC1087o0.impl().get().w9(true);
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        handlePreviewTouchEvent(z4, point);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @Override // V3.InterfaceC1105y
    public void onStopClicked() {
        Log.d(TAG, "onStopClicked", new Object[0]);
        this.mSubjectCount = this.mLastSubjectCount;
        if (this.mMode == FenShenCam.Mode.PHOTO) {
            FenShenCam.finishPhoto();
        }
    }

    @Override // o5.InterfaceC3094j
    public void onSurfaceChanged(int i10, int i11) {
        Rect rectP = C3290b.p(1);
        this.mSurfaceWidth = i10;
        this.mSurfaceHeight = i11;
        GLES20.glViewport(0, 0, i10, i11);
        Rect rectB = C3294f.B(getDisplayRotation(), rectP, C3294f.j());
        FenShenCam.renderInit(this.mSurfaceWidth, this.mSurfaceHeight, 0, 0, rectB.width(), rectB.height());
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

    @Override // V3.InterfaceC1105y
    public boolean onTapUp(float f10, float f11) {
        Log.d(TAG, "onTapUp  (" + f10 + ab.b + f11 + ")", new Object[0]);
        if (!isConsumeTouchEvent()) {
            return false;
        }
        FenShenCam.sendTouchEvent(FenShenCam.TEventType.CLICK_UP, 0.0f, f10, f11, 0.0f, 0.0f);
        return true;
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

    @Override // V3.InterfaceC1105y
    @JacocoForceIgnore
    public void onTimeFreezeClicked() {
    }

    @Override // V3.InterfaceC1105y
    public boolean onTouchDown(float f10, float f11) {
        Log.d(TAG, "onTouchDown  (" + f10 + ab.b + f11 + ")", new Object[0]);
        if (!isConsumeTouchEvent()) {
            return false;
        }
        FenShenCam.sendTouchEvent(FenShenCam.TEventType.CLICK_DOWN, 0.0f, f10, f11, 0.0f, 0.0f);
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // V3.InterfaceC1105y
    public boolean onTouchUp(float f10, float f11) {
        Log.d(TAG, "onTouchUp  (" + f10 + ab.b + f11 + ")", new Object[0]);
        if (!isConsumeTouchEvent()) {
            this.mScrolled = false;
            return false;
        }
        FenShenCam.sendTouchEvent(FenShenCam.TEventType.GENERIC_UP, 0.0f, f10, f11, 0.0f, 0.0f);
        if (!this.mScrolled) {
            return true;
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_clone";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("value_drag_subject_click", "attr_operate_state");
        iVar.d();
        this.mScrolled = false;
        return true;
    }

    public void onVideoSaveFinish() {
        LogK.i(TAG, "onSaveFinish " + this.mVideoFilePath);
        if (this.mVideoFilePath == null) {
            return;
        }
        String name = new File(this.mVideoFilePath).getName();
        int i10 = com.android.camera.module.video.D.b;
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", name);
        contentValues.put("_display_name", name);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("_data", this.mVideoFilePath);
        contentValues.put("resolution", this.mAlgorithmPreviewSize.getWidth() + "x" + this.mAlgorithmPreviewSize.getHeight());
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            a10.n0(contentValues);
        }
        ArrayList arrayList = new ArrayList();
        int i11 = this.mModuleIndex;
        if (i11 == 185 && this.mMode == FenShenCam.Mode.VIDEO) {
            arrayList.add(new C2791b.a("com.xiaomi.mode_clone_video", null, C2791b.b(30)));
        } else if (i11 == 185 && this.mMode == FenShenCam.Mode.MCOPY) {
            arrayList.add(new C2791b.a("com.xiaomi.mode_clone_mcopy", null, C2791b.b(30)));
        } else if (i11 == 213) {
            arrayList.add(new C2791b.a("com.xiaomi.film_timefreeze", null, C2791b.b(30)));
        }
        Location locationC2 = q3.b.j().f27599a.c();
        if (locationC2 == null) {
            locationC2 = q3.b.j().f27599a.e();
        }
        int iB = r9.d.b();
        E.a aVar = new E.a();
        aVar.f23509a = this.mVideoFile.f27439a;
        aVar.f23474r = this.mVideoFilePath;
        aVar.f23476t = contentValues;
        aVar.f23477u = true;
        aVar.f23478v = false;
        aVar.f23517l = locationC2;
        aVar.f23479w = iB;
        aVar.f23475s = null;
        aVar.f23480x = arrayList;
        this.mCallback.L2().e(aVar.a(), true);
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
    public void pausePreview() {
        Log.d(TAG, "pausePreview", new Object[0]);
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
        gVar.a(R0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(InterfaceC1105y.class, this);
        getModuleCallback().H4().d(V3.B.class, O0.class);
    }

    @Override // A.S2
    public void releaseRender() {
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        Log.d(TAG, "resumePreview", new Object[0]);
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().q0();
            this.mCameraManager.j(1);
        }
    }

    public void resumePreviewIfNeeded() {
        Log.d(TAG, "resumePreviewIfNeeded", new Object[0]);
        this.mIsFinished = false;
        resumePreview();
        cancelPhotoOrVideo();
        FenShenCam.start();
    }

    public void saveVideo() {
        String str = new SimpleDateFormat(Global.getContext().getString(R.string.gvc), Locale.ENGLISH).format(new Date(System.currentTimeMillis()));
        int i10 = com.android.camera.module.video.D.b;
        String strG = androidx.concurrent.futures.a.g(str, FUMediaConstants.VIDEO_FORMAT_MP4);
        this.mVideoFileName = strG;
        this.mVideoFilePath = l4.C.c(strG);
        C3134a c3134a = new C3134a(Global.getContext());
        this.mVideoFile = c3134a;
        c3134a.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", this.mVideoFileName);
        contentValues.put("_display_name", this.mVideoFileName);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        this.mVideoFile.d = contentValues;
        LogK.i(TAG, "saveVideo start, path = " + this.mVideoFilePath);
        setVideoCodec();
        try {
            closeVideoFileDescriptor();
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = Global.getContext().getContentResolver().openFileDescriptor(this.mVideoFile.h(), "rw", null);
            this.mVideoFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
            FenShenCam.saveVideoFd(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        } catch (IOException e) {
            Log.d(TAG, A.X.h(e, new StringBuilder("e:")), new Object[0]);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4) {
            resumePreviewIfNeeded();
        }
    }

    public void setVideoCodec() {
        if (this.mMode == FenShenCam.Mode.MCOPY) {
            FenShenCam.setVideoCodec(com.android.camera.data.data.h.S() == 5 ? MimeTypes.VIDEO_H265 : MimeTypes.VIDEO_H264);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return this.mIsSegmentRecording || this.mIsFinished;
    }

    @Override // A.S2
    public /* bridge */ /* synthetic */ int skipFrameDrawnNum() {
        return 0;
    }

    public void startCountDown() {
        a aVar = new a(((long) getDurationVideoRecording()) + START_OFFSET_MS);
        this.mCountDownTimer = aVar;
        aVar.start();
    }

    @JacocoForceIgnore
    public void startPreview() {
        if (isDeviceAndModuleAlive()) {
            checkDisplayOrientation();
            if (this.mCameraManager.n()) {
                this.mCameraManager.N().d(false);
            }
            if (this.mCameraManager.O()) {
                this.mCameraManager.N().i(false);
            }
            this.mCameraManager.N().I(4);
            this.mCameraManager.r().q0();
            this.mCameraManager.j(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startPreviewSession() {
        C0996g capabilities;
        boolean z4 = false;
        if (this.mCameraManager.r() == null) {
            Log.e(TAG, "startPreview: camera has been closed", new Object[0]);
            return;
        }
        this.mCameraManager.r().D0(this);
        this.mCameraManager.N().R(this.mCameraManager.L());
        this.mCameraManager.r().v0(this.mAlgorithmPreviewSize);
        if (this.mMode == FenShenCam.Mode.PHOTO || (capabilities = this.mCameraManager.getCapabilities()) == null) {
            this.mCameraManager.r().O0(this.mCameraManager.o0());
            this.mCameraManager.r().N0(3);
            this.mCameraManager.r().M0(35);
        } else {
            if (capabilities.f7130J3 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21144z2;
                if (capabilities.B0(j10.b())) {
                    Boolean bool = (Boolean) d6.K.g(capabilities.d, j10, 47806);
                    if (bool != null && bool.booleanValue()) {
                        z4 = true;
                    }
                    capabilities.f7130J3 = Boolean.valueOf(z4);
                } else {
                    capabilities.f7130J3 = Boolean.FALSE;
                }
            }
            if (capabilities.f7130J3.booleanValue()) {
                this.mCameraManager.r().O0(null);
            }
        }
        this.mCameraManager.N().f0();
        this.mCameraManager.r().K0(((this.mMode.ordinal() << 24) & ViewCompat.MEASURED_STATE_MASK) | 185, this.mCameraManager.G0());
        this.mModuleStateMgr.n(this.mCallback.h0());
        this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), 1, null, this.mOperatingMode, false, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void startVideoRecording() {
        Log.d(TAG, "startVideoRecording", new Object[0]);
        V3.A a10 = V3.A.a();
        if (a10 == null) {
            Log.w(TAG, "startVideoRecording failed", new Object[0]);
            return;
        }
        this.mCameraManager.a1(true);
        c1.a().setRecordingTimeState(1);
        a10.d();
        a10.b();
        startCountDown();
        startVideoRecording(this.mMode, a10);
        trackGeneralInfo(false, null, false, 0, Boolean.FALSE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void stopCaptureToPreviewResult() {
        if (!this.mCaptureState.compareAndSet(1, 2)) {
            Log.w(TAG, "ignore stopCaptureToPreviewResult", new Object[0]);
        } else {
            Log.d(TAG, "stopCaptureToPreviewResult", new Object[0]);
            this.mHandler.post(new S3(this, 23));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void stopVideoRecording(boolean z4) {
        C1439d.f().r();
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(71)) {
            this.mHandler.removeMessages(71);
            Log.d(TAG, "skip stopVideoRecording & remove startVideoRecording", new Object[0]);
            return;
        }
        Log.d(TAG, A.O.b("stopVideoRecording giveUp ", z4), new Object[0]);
        this.mCameraManager.a1(false);
        cancelVideoCountDown();
        V3.A a10 = V3.A.a();
        if (a10 != null) {
            a10.c();
        }
        stopVideoRecording(z4, this.mMode, a10);
        this.mFrameCount = 0;
        this.mInRecording = false;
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
        Log.d(TAG, "unRegisterModulePersistProtocol", new Object[0]);
        getModuleCallbackOpt().map(new C0597n0(15)).ifPresent(new C1527n(3));
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(InterfaceC1105y.class, this);
        getModuleCallback().H4().c();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    public void updatePictureAndPreviewSize() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        capabilities.c0(capabilities.b, SurfaceTexture.class);
        this.mCameraManager.p0(new Size(1920, 1080));
        Log.d(TAG, "updatePictureAndPreviewSize previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        this.mAlgorithmPreviewSize = new Size(1280, 960);
        this.mCameraManager.Y(null);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        C0996g capabilities2 = this.mCameraManager.getCapabilities();
        C0649x3.g(capabilities2.b0(35, capabilities2.b), 0, 0, this.mModuleIndex, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
        this.mCameraManager.Y(C0649x3.c(this.mModuleIndex, C0649x3.f426a));
        Log.d(TAG, "updatePictureAndPreviewSize sizeLimit 0, mPictureSize " + this.mCameraManager.o0() + ", mAlgorithmPreviewSize " + this.mAlgorithmPreviewSize, new Object[0]);
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void updatePreviewSurface() {
        super.updatePreviewSurface();
        O5.d dVar = this.mCallback.Cf().f27131o;
        int i10 = dVar.f22000i;
        int i11 = dVar.f22001j;
        FenShenCam.renderInit(i10, i11, 0, 0, i10, i11);
    }

    public void updateRecordingTime(long j10) {
        String strE = Ti.b.e(j10 + 500);
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.updateRecordingTime(strE);
        }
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
        GLES20.glViewport(0, 0, this.mSurfaceWidth, this.mSurfaceHeight);
        FenShenCam.render();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void onShutterButtonClick(int i10, boolean z4) {
        if (checkShutterCondition() || z4) {
            if (i10 == 110) {
                getActivityOpt().ifPresent(new V1.x(16));
                c1 c1VarA = c1.a();
                if (c1VarA != null) {
                    c1VarA.hideRecommendDescTip("speech_shutter_desc");
                }
            }
            this.mModuleStateMgr.q(i10);
            InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
            if (interfaceC1087o0A != null) {
                interfaceC1087o0A.Ze(1);
            }
            LogU.i(TAG, "onShutterButtonClick mIsDuringShooting = " + this.mIsDuringShooting);
            if (!this.mIsDuringShooting) {
                this.mIsDuringShooting = true;
                e1.a().disableTopBarItem(true, 164);
                V3.A.a().b();
                if (this.mCameraManager.n()) {
                    this.mCameraManager.N().d(true);
                }
                if (this.mCameraManager.O()) {
                    this.mCameraManager.N().i(true);
                }
                this.mCameraManager.N().I(1);
                this.mCameraManager.r().q0();
            }
            if (z4 || this.mCaptureState.get() != 2) {
                onShutterButtonClick(this.mMode);
            } else {
                Log.w(TAG, "ignore onShutterButtonClick", new Object[0]);
            }
        }
    }

    public void stopCaptureToPreviewResult(FenShenCam.Mode mode) {
        if (mode == FenShenCam.Mode.MCOPY) {
            playCameraSound(3);
        }
    }

    public void initCloneMode(FenShenCam.Mode mode) {
        if ((mode != FenShenCam.Mode.PHOTO || Z.a.f().g("first_show_clone_photo", true)) && (mode != FenShenCam.Mode.VIDEO || Z.a.f().g("first_show_clone_video", true))) {
            return;
        }
        FenShenCam.start();
        this.mPendingStart = false;
    }

    public void startVideoRecording(FenShenCam.Mode mode, V3.A a10) {
        this.mFrameCount = 0;
        this.mInRecording = true;
        FenShenCam.startRecordVideo();
        C1439d.f().r();
    }

    public boolean onCloneMessage(FenShenCam.Mode mode, FenShenCam.Message message, V3.A a10, int i10) {
        if (mode == FenShenCam.Mode.VIDEO && message == FenShenCam.Message.PREVIEW_NO_PERSON && this.mIsDuringShooting) {
            Log.w(TAG, "ignore PREVIEW_NO_PERSON when isShooting", new Object[0]);
            return false;
        }
        if (message != FenShenCam.Message.PREVIEW_NO_PERSON && message != FenShenCam.Message.NO_PERSON) {
            if (message == FenShenCam.Message.START) {
                a10.a3(true);
            }
        } else {
            a10.a3(false);
        }
        boolean z4 = message == FenShenCam.Message.ALIGN_TOO_LARGE_OR_FAILED;
        Log.d(TAG, "updateCaptureMessage " + message.toString(), new Object[0]);
        a10.I(i10, z4);
        return true;
    }

    public void stopVideoRecording(boolean z4, FenShenCam.Mode mode, V3.A a10) {
        if (!z4) {
            FenShenCam.stopRecordVideo();
        } else {
            FenShenCam.cancelVideo();
            FenShenCam.start();
        }
    }

    public void onShutterButtonClick(FenShenCam.Mode mode) {
        this.mCaptureState.compareAndSet(0, 1);
        C1439d.f().r();
        if (mode == FenShenCam.Mode.PHOTO) {
            enableCameraControls(false);
            this.mCameraManager.r().o1(this, null, null);
            playCameraSound(0);
            return;
        }
        FenShenCam.Mode mode2 = this.mMode;
        if (mode2 == FenShenCam.Mode.VIDEO) {
            if (!this.mIsSegmentRecording) {
                LogU.i(TAG, "onShutterButtonClick startVideoRecording");
                playCameraSound(2);
                startVideoRecording();
            } else {
                if (this.mFrameCount < 15) {
                    Log.d(TAG, "ignore onShutterButtonClick cause frameCount < 15", new Object[0]);
                    return;
                }
                LogU.i(TAG, "onShutterButtonClick stopVideoRecording");
                playCameraSound(3);
                enableCameraControls(false);
                stopVideoRecording(false);
            }
            this.mIsSegmentRecording = !this.mIsSegmentRecording;
            return;
        }
        if (mode2 == FenShenCam.Mode.MCOPY) {
            if (!this.mIsSegmentRecording) {
                LogU.i(TAG, "onShutterButtonClick startVideoRecording");
                delayTriggerShooting();
            } else if (this.mFrameCount < 15) {
                Log.d(TAG, "ignore onShutterButtonClick cause frameCount < 15", new Object[0]);
                return;
            } else {
                LogU.i(TAG, "onShutterButtonClick stopVideoRecording");
                stopVideoRecording(false);
                enableCameraControls(false);
            }
            this.mIsSegmentRecording = !this.mIsSegmentRecording;
        }
    }
}
