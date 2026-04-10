package com.android.camera.module;

import A.C0644w3;
import A.M2;
import A.P1;
import Ge.a;
import Hb.a;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.W0;
import S3.g;
import V3.F0;
import V3.I0;
import V3.InterfaceC1071g0;
import V3.InterfaceC1081l0;
import V3.InterfaceC1083m0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.InterfaceC1107z;
import V3.O0;
import V3.R0;
import V3.c1;
import V3.o1;
import V3.r1;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.opengl.EGLContext;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import b0.C1297f0;
import c5.C1426a;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d0.C2188a;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.SyncFailedException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import l4.E;
import p4.C3134a;
import s0.C3290b;
import s3.C3305a;
import s3.InterfaceC3314j;
import u3.C3408d;
import u3.e;
import v3.C3470n;
import v9.C3497a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FunModule extends VideoBase implements InterfaceC1083m0, InterfaceC1071g0, AbstractC0984a.i {
    private static final int FRAME_RATE = 30;
    private static final long START_OFFSET_MS = 450;
    public static final String VIDEO_MODE_FUN = "fun";
    private CountDownTimer mCountDownTimer;
    private SparseArray<B3.f> mInterceptors;
    private u3.f mLastMuxer;
    private C3408d mMediaAudioEncoder;
    private final e.a mMediaEncoderListener;
    private u3.g mMediaVideoEncoder;
    private u3.f mMuxer;
    private int mQuality;
    private com.android.camera.ui.e0 mRenderEngine;
    private long mRequestStartTime;
    private boolean mScopedStorage;
    private C3134a mVideoFile;
    private float mSpeed = 1.0f;
    private final float[] SPEEDS = {3.0f, 2.0f, 1.0f, 0.5f, 0.33f};
    private ArrayList<g> mPendingSaveTaskList = new ArrayList<>();

    public class a extends B3.g {
        public a() {
        }

        @Override // B3.f
        public final void a() {
            Y3.e eVar = (Y3.e) g.a.f8386a.c(Y3.e.class);
            if (eVar == null || !eVar.l()) {
                return;
            }
            FunModule.this.enableCameraControls(false);
        }
    }

    public class b extends B3.g {
        public b() {
        }

        @Override // B3.f
        public final void a() {
            InterfaceC1107z interfaceC1107z = (InterfaceC1107z) g.a.f8386a.c(InterfaceC1107z.class);
            if (interfaceC1107z == null || !interfaceC1107z.l()) {
                return;
            }
            FunModule.this.enableCameraControls(false);
        }
    }

    public class c extends B3.g {
        @Override // B3.f
        public final void a() {
            InterfaceC1081l0 interfaceC1081l0 = (InterfaceC1081l0) g.a.f8386a.c(InterfaceC1081l0.class);
            if (interfaceC1081l0 != null) {
                interfaceC1081l0.l();
            }
        }
    }

    public class d extends B3.g {
        public d() {
        }

        @Override // B3.f
        public final void a() {
            o1 o1Var = (o1) g.a.f8386a.c(o1.class);
            if (o1Var == null || !o1Var.l()) {
                return;
            }
            FunModule.this.enableCameraControls(false);
        }
    }

    public class e extends CountDownTimer {
        public e(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            FunModule.this.stopVideoRecording(false);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            String strE = Ti.b.e(((long) (FunModule.this.mSpeed * j10)) + 500);
            c1 c1VarA = c1.a();
            if (c1VarA != null) {
                c1VarA.updateRecordingTime(strE);
            }
        }
    }

    public static class f implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<FunModule> f15590a;

        @Override // u3.e.a
        public final void a(u3.e eVar, boolean z4) {
            FunModule funModule;
            Log.v("EncoderListener", "onStopped: encoder=" + eVar);
            if (!z4 || (funModule = this.f15590a.get()) == null) {
                return;
            }
            funModule.executeSaveTask(true);
        }
    }

    public final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15591a;
        public ContentValues b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f15592c;
    }

    public FunModule() {
        f fVar = new f();
        fVar.f15590a = new WeakReference<>(this);
        this.mMediaEncoderListener = fVar;
        this.mUserRecordSetting.f15712p = 2;
    }

    private boolean initializeRecorder() {
        if (this.mCameraManager.r() == null) {
            Log.e(this.TAG, "initializeRecorder: null camera", new Object[0]);
            return false;
        }
        Log.v(this.TAG, "initializeRecorder");
        if (isCaptureIntent()) {
            getActivityOpt().ifPresent(new P1(this, 14));
        }
        this.mRecordRuntimeInfo.f15805l = ((C3305a) this.mAppStateMgr).f28147c;
        try {
            releaseLastMediaRecorder();
            Uri uri = this.mIntentVideoUri;
            if (uri != null) {
                this.mMuxer = new u3.f(uri);
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.android.camera.module.video.B b4 = this.mUserRecordSetting;
                b4.f15711o = com.android.camera.module.video.D.c(-1, b4.f15711o, jCurrentTimeMillis);
                com.android.camera.module.video.B b10 = this.mUserRecordSetting;
                b10.f15710n = com.android.camera.module.video.D.f(b10, b10.f15712p, -1, b10.f15711o, null, false, true, false);
                com.android.camera.module.video.B b11 = this.mUserRecordSetting;
                b11.f15714r = b11.f15710n.getAsString("_data");
                boolean zB = l4.C.B(this.mUserRecordSetting.f15714r);
                this.mScopedStorage = zB;
                if (zB) {
                    C3134a c3134a = new C3134a(Global.getApplication());
                    this.mVideoFile = c3134a;
                    c3134a.g(null, false);
                    C3134a c3134a2 = this.mVideoFile;
                    c3134a2.d = this.mUserRecordSetting.f15710n;
                    this.mMuxer = new u3.f(c3134a2.h());
                } else {
                    this.mMuxer = new u3.f(this.mUserRecordSetting.f15714r);
                }
            }
            EGLContext eGLContext = getModuleCallback().Cf().f27132p.f1146h;
            a.C0042a c0042a = Ge.a.f3097a;
            this.mMediaVideoEncoder = new u3.g(eGLContext, c0042a, c0042a, null, this.mMuxer, this.mMediaEncoderListener, this.mUserRecordSetting.f15701c.getWidth(), this.mUserRecordSetting.f15701c.getHeight());
            C3408d c3408d = new C3408d(this.mMuxer, this.mMediaEncoderListener);
            this.mMediaAudioEncoder = c3408d;
            u3.g gVar = this.mMediaVideoEncoder;
            float f10 = this.mSpeed;
            gVar.d = f10;
            c3408d.d = f10;
            u3.f fVar = this.mMuxer;
            u3.g gVar2 = fVar.e;
            if (gVar2 != null) {
                gVar2.k();
            }
            C3408d c3408d2 = fVar.f28716f;
            if (c3408d2 != null) {
                c3408d2.j();
            }
            Log.d(this.TAG, "rotation: " + ((C3305a) this.mAppStateMgr).b, new Object[0]);
            this.mMuxer.f28714a.setOrientationHint(((C3305a) this.mAppStateMgr).b);
            return true;
        } catch (IOException e2) {
            Log.e(this.TAG, "initializeRecorder: ", e2);
            return false;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedMovieSolid", type = 0)
    private boolean isEisOn() {
        return !this.mCameraManager.x0() && com.android.camera.data.data.h.C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeRecorder$0(FragmentActivity fragmentActivity) {
        parseIntent(fragmentActivity.getIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$2() {
        updatePreferenceTrampoline(X.j.f9992l);
    }

    private void onStartRecorderFail() {
        enableCameraControls(true);
        C1540c.a();
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.Ye();
        }
    }

    private void onStartRecorderSucceed() {
        enableCameraControls(true);
        getZoomManager().d1();
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.start_video_recording"));
        this.mRecordRuntimeInfo.f15799f = true;
        this.mRecordRuntimeInfo.f15798c = SystemClock.uptimeMillis();
        listenPhoneState(true);
        getZoomManager().x2(true);
        updateRecordingTime();
        keepScreenOn();
        AutoLockManager.a().c();
        new HashMap().put("attr_3a_locked", Boolean.valueOf(this.m3ALocked));
        trackGeneralInfo(false, this.mUserRecordSetting.f15719w, false, 0, Boolean.valueOf(this.m3ALocked));
    }

    private void releaseLastMediaRecorder() {
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("releaseLastMediaRecorder ");
        sb2.append(this.mLastMuxer != null);
        Log.d(str, sb2.toString(), new Object[0]);
        u3.f fVar = this.mLastMuxer;
        if (fVar != null) {
            fVar.a();
            this.mLastMuxer = null;
        }
    }

    private void releaseMediaRecorder() {
        Log.v(this.TAG, "releaseMediaRecorder");
        u3.f fVar = this.mMuxer;
        if (fVar != null) {
            this.mLastMuxer = fVar;
            syncAndCloseFD();
            this.mUserRecordSetting.a();
        }
    }

    private void releaseResources() {
        closeCamera();
        releaseMediaRecorder();
        releaseLastMediaRecorder();
    }

    private void setVideoSize(int i10, int i11) {
        if (this.mCameraManager.l() % 180 == 0) {
            this.mUserRecordSetting.f15701c = new Size(i10, i11);
        } else {
            this.mUserRecordSetting.f15701c = new Size(i11, i10);
        }
    }

    private boolean startRecorder() {
        if (!initializeRecorder()) {
            Log.e(this.TAG, "fail to initialize recorder", new Object[0]);
            return false;
        }
        long jCurrentTimeMillis = START_OFFSET_MS - (System.currentTimeMillis() - this.mRequestStartTime);
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        boolean zB = this.mMuxer.b(jCurrentTimeMillis, com.android.camera.data.data.h.G0(getModuleIndex()));
        if (!zB) {
            this.mMuxer.d();
            showConfirmMessage(R.string.fds, R.string.fdr);
            releaseMediaRecorder();
        }
        return zB;
    }

    private void syncAndCloseFD() {
        C3134a c3134a = this.mVideoFile;
        if (c3134a != null) {
            FileDescriptor fileDescriptorC = c3134a.c();
            if (fileDescriptorC != null) {
                try {
                    fileDescriptorC.sync();
                } catch (SyncFailedException e2) {
                    Log.w(this.TAG, e2);
                    Log.e(this.TAG, "fd sync failed.", e2);
                }
            }
            this.mVideoFile.b();
        }
    }

    private void updateFilter() {
        int iK = com.android.camera.data.data.h.K();
        Log.v(this.TAG, "updateFilter: 0x" + Integer.toHexString(iK));
        EffectController.q().L(iK);
    }

    private void updateFpsRange() {
        if (C3594c.f29863i) {
            this.mCameraManager.N().d0(new Range<>(5, 30));
            this.mCameraManager.N().J(new Range<>(5, 30));
        } else {
            this.mCameraManager.N().d0(new Range<>(30, 30));
            this.mCameraManager.N().J(new Range<>(30, 30));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updatePictureAndPreviewSize() {
        Size size;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List listC0 = capabilities.c0(capabilities.b, SurfaceTexture.class);
        float fI = com.android.camera.data.data.h.I(16, 9, this.mCameraManager.getCapabilities());
        int iT = com.android.camera.data.data.j.t(this.mCameraManager.r().f6950a, this.mModuleIndex);
        Log.d(this.TAG, C0644w3.i("updatePictureAndPreviewSize quality: ", iT), new Object[0]);
        if (iT == 5) {
            size = new Size(1280, 720);
        } else if (C3290b.b()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            size = C3593b.T() ? null : new Size(1920, 1080);
        }
        Size size2 = size;
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.p0(C3470n.d(this.mModuleIndex, interfaceC3314j.G0(), listC0, fI, size2, false));
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        Log.d(this.TAG, "previewSize: " + this.mCameraManager.L(), new Object[0]);
    }

    private void updateVideoStabilization() {
        if (isDeviceAndModuleAlive()) {
            if (!isEisOn()) {
                this.mCameraManager.N().B(false);
                this.mCameraManager.N().C(true);
                this.mCallback.Cf().m(1.0f, 1.0f);
                if (C3594c.f29863i && this.mCameraManager.r().f6950a == F3.f.T().A()) {
                    this.mCallback.Cf().m(0.8f, 0.8f);
                    return;
                }
                return;
            }
            Log.d(this.TAG, "videoStabilization: EIS isEISPreviewSupported = " + C0998h.M0(this.mCameraManager.getCapabilities()), new Object[0]);
            this.mCameraManager.N().C(false);
            this.mCameraManager.N().B(true);
            if (C0998h.M0(this.mCameraManager.getCapabilities())) {
                return;
            }
            this.mCallback.Cf().m(0.8f, 0.8f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addSaveTask(String str, ContentValues contentValues) {
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        g gVar = new g();
        gVar.f15591a = str;
        gVar.b = contentValues;
        synchronized (this) {
            this.mPendingSaveTaskList.add(gVar);
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void closeCamera() {
        super.closeCamera();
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
                } else if (i10 != 42 && i10 != 50) {
                    if (i10 == 66) {
                        updateThermalLevel();
                    } else if (i10 != 79) {
                        if (i10 == 95) {
                            initializeMetaDataCallback(this);
                        } else if (i10 == 104) {
                            getApertureManager().s();
                        } else if (i10 == 114) {
                            getExposureModeManager().m();
                        } else if (i10 == 51966) {
                            updateSessionParams();
                        } else if (i10 != 47 && i10 != 48 && i10 != 54) {
                            if (i10 != 55) {
                                switch (i10) {
                                    case 9:
                                        updateAntiBanding(com.android.camera.data.data.o.b());
                                        break;
                                    case 10:
                                        updateFlashPreference();
                                        break;
                                    case 11:
                                        break;
                                    case 12:
                                        setEvValue();
                                        break;
                                    case 13:
                                        updateBeauty();
                                        break;
                                    case 14:
                                        updateVideoFocusMode();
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
                                                    case 137:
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
                            } else {
                                updateModuleRelated();
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public void executeSaveTask(boolean z4) {
        synchronized (this) {
            while (!this.mPendingSaveTaskList.isEmpty()) {
                try {
                    g gVarRemove = this.mPendingSaveTaskList.remove(0);
                    Log.d(this.TAG, "executeSaveTask: " + gVarRemove.f15591a, new Object[0]);
                    Location locationC = q3.b.j().f27599a.c();
                    if (locationC == null) {
                        locationC = q3.b.j().f27599a.e();
                    }
                    int iB = r9.d.b();
                    if (gVarRemove.f15592c == null) {
                        E.a aVar = new E.a();
                        aVar.f23474r = gVarRemove.f15591a;
                        aVar.f23476t = gVarRemove.b;
                        aVar.f23477u = true;
                        aVar.f23517l = locationC;
                        aVar.f23479w = iB;
                        this.mCallback.L2().f(aVar.a());
                    } else {
                        E.a aVar2 = new E.a();
                        aVar2.f23509a = gVarRemove.f15592c;
                        aVar2.f23474r = gVarRemove.f15591a;
                        aVar2.f23476t = gVarRemove.b;
                        aVar2.f23477u = true;
                        aVar2.f23478v = false;
                        aVar2.f23517l = locationC;
                        aVar2.f23479w = iB;
                        aVar2.f23475s = null;
                        aVar2.f23480x = null;
                        this.mCallback.L2().e(aVar2.a(), true);
                    }
                    if (z4) {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            doLaterReleaseIfNeed();
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexSrgbDpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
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

    @Override // V3.InterfaceC1083m0
    public float getRecordSpeed() {
        return this.mSpeed;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // V3.InterfaceC1083m0
    public /* bridge */ /* synthetic */ long getStartRecordingTime() {
        return 0L;
    }

    @Override // com.android.camera.module.VideoBase
    public String getTag() {
        return "FunModule";
    }

    @Override // V3.InterfaceC1083m0
    public /* bridge */ /* synthetic */ long getTotalRecordingTime() {
        return 0L;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.s(this);
        }
        return this.mZoomManager;
    }

    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
    }

    @Override // com.android.camera.module.VideoBase
    public boolean isAEAFLockSupported() {
        int i10 = this.mModuleIndex;
        return (i10 == 209 || i10 == 210 || i10 == 220 || i10 == 211) ? false : true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return (!C3593b.u() || (i10 = this.mModuleIndex) != 161 || com.android.camera.data.data.h.A0(i10) || this.mCameraManager.x0() || this.mRecordRuntimeInfo.f15799f || this.mRecordRuntimeInfo.f15797a) ? false : true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isNeedMute() {
        return this.mRecordRuntimeInfo.f15799f;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase
    public boolean isSupportResetTouchAFWhileRecording() {
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase
    public boolean isVolumeControlStream() {
        if (this.mModuleIndex != 220) {
            return super.isVolumeControlStream();
        }
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        int i10 = this.mModuleIndex;
        if (i10 == 220) {
            return false;
        }
        switch (i10) {
            case 209:
            case 210:
            case 211:
                return false;
            default:
                return super.isZoomEnabled();
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Bg.l.u(CameraSchedulers.sASDScheduler, new A3.F(this, 19));
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.mInterceptors = new SparseArray<>();
        int i10 = this.mModuleIndex;
        if (i10 != 220) {
            switch (i10) {
                case 209:
                    this.mInterceptors.put(1, new a());
                    break;
                case 210:
                    this.mInterceptors.put(1, new b());
                    break;
                case 211:
                    this.mInterceptors.put(1, new c());
                    break;
            }
        } else {
            this.mInterceptors.put(1, new d());
        }
        this.mCallback.zh().n(this.mSensorStateListener);
        this.mCallback.zh().j(com.android.camera.data.data.o.K());
        this.mRenderEngine = this.mCallback.Cf();
        enableCameraControls(false);
        this.mVideoFocusMode = 3;
        onCameraOpened();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onAllHalFrameReceived() {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    public void onCameraOpened() {
        readVideoPreferences();
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9990j);
        startPreview();
        setRecordSpeed(Integer.valueOf(com.android.camera.data.data.s.b()).intValue());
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
        this.mCallback.Cf().w(De.c.e, Boolean.FALSE, De.b.f1936a);
        T4.a.a("mi_live_click_kaleidoscope_capture");
    }

    @Override // P5.AbstractC0984a.i
    public P9.o onCaptureStart(P9.o oVar, P5.N n5) {
        return oVar;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onFlashReady() {
    }

    @Override // com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        releaseResources();
        this.mCallback.zh().h();
        stopFaceDetection(true);
        resetScreenOn();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // V3.InterfaceC1071g0
    @JacocoIgnore(ignore = false, key = "needShowKaleidoscope", type = 0)
    public void onKaleidoscopeChanged(String str) {
        updatePreferenceTrampoline(71);
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 24) {
            if (i10 == 25) {
            }
            return super.onKeyDown(i10, keyEvent);
        }
        r1 r1VarA = r1.a();
        if (r1VarA != null && r1VarA.isShow() && r1VarA.Vb()) {
            r1VarA.Qc();
        }
        if (220 == this.mModuleIndex) {
            this.mModuleStateMgr.N(Global.getApplication().getString(R.string.gcc));
            return false;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) {
        this.mCallback.Cf().y(De.a.f1934i);
        this.mCallback.Cf().e = null;
        this.mCameraManager.j(1);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        super.onPreviewSessionSuccess(cameraCaptureSession);
        if (!isCreated()) {
            Log.w(this.TAG, "onPreviewSessionSuccess: module is not ready", new Object[0]);
            return;
        }
        Log.d(this.TAG, "onPreviewSessionSuccess: " + cameraCaptureSession, new Object[0]);
        updatePreferenceInWorkThread(X.j.f9991k);
    }

    @Override // com.android.camera.module.VideoBase
    @MainThread
    public void onPreviewStart() {
        if (this.mPreviewing) {
            onShutterButtonFocus(true, 3);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onSharedPreferenceChanged() {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null) {
            return;
        }
        readVideoPreferences();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onShineChanged(int i10) {
        if (i10 == 196) {
            updatePreferenceTrampoline(2);
            InterfaceC1087o0.impl().get().E3();
        } else if (i10 == 239) {
            updatePreferenceInWorkThread(13);
        } else if (i10 != 246) {
            throw new RuntimeException("unknown configItem changed");
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        B3.f fVar;
        LogU.i(this.TAG, "onShutterButtonClick  isRecording=" + this.mRecordRuntimeInfo.f15799f + " inStartingFocusRecording=" + this.mInStartingFocusRecording);
        this.mInStartingFocusRecording = false;
        ((C3305a) this.mAppStateMgr).f28146a = 0L;
        if (isIgnoreTouchEvent()) {
            Log.w(this.TAG, "onShutterButtonClick: ignore touch event", new Object[0]);
            return false;
        }
        SparseArray<B3.f> sparseArray = this.mInterceptors;
        if (sparseArray != null && (fVar = sparseArray.get(1)) != null) {
            fVar.a();
            return false;
        }
        O0 o0A = O0.a();
        if (this.mRecordRuntimeInfo.f15799f) {
            LogU.i(this.TAG, "onShutterButtonClick stopVideoRecording");
            stopVideoRecording(false);
        } else {
            o0A.le(this);
            if (!checkCallingState()) {
                o0A.Ye();
                return false;
            }
            this.mCallback.U7();
            if (l4.C.q()) {
                o0A.Ye();
                return false;
            }
            this.mModuleStateMgr.q(i10);
            enableCameraControls(false);
            playCameraSound(2);
            this.mRequestStartTime = System.currentTimeMillis();
            if (this.mCameraManager.I0().H0()) {
                LogU.i(this.TAG, "onShutterButtonClick startVideoRecording");
                startVideoRecording();
            } else {
                Log.v(this.TAG, "wait for autoFocus");
                this.mInStartingFocusRecording = true;
            }
        }
        return true;
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z()) {
            return;
        }
        if (!this.mCameraManager.i0()) {
            Log.w(this.TAG, "onSingleTapUp: frame not available", new Object[0]);
            return;
        }
        if (handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        InterfaceC1087o0.impl().ifPresent(new com.android.camera.features.mode.capture.p(7));
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        unlockAEAF();
        handlePreviewTouchEvent(z4, point);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3312h
    public void onSurfaceTextureUpdated(Q0.b bVar) {
        u3.g gVar;
        boolean z4;
        synchronized (this) {
            gVar = this.mMediaVideoEncoder;
            z4 = this.mRecordRuntimeInfo.f15799f;
        }
        if (gVar == null || !z4) {
            return;
        }
        gVar.j((Q0.e) bVar);
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onThermalConstrained() {
        super.onThermalConstrained();
        if (this.mRecordRuntimeInfo.f15799f) {
            stopVideoRecording(false);
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void pausePreview() {
        Log.v(this.TAG, "pausePreview");
        this.mPreviewing = false;
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().j0();
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().y0();
        }
    }

    @Override // com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    public void readVideoPreferences() {
        setMaxDuration(Integer.parseInt(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(getModuleIndex())));
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(I0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(InterfaceC1071g0.class, this);
        gVar.a(InterfaceC1083m0.class, this);
        getModuleCallback().H4().d(V3.B.class, InterfaceC1098u0.class, F0.class, O0.class);
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        Log.v(this.TAG, "resumePreview");
        this.mPreviewing = true;
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().q0();
        }
    }

    @Override // V3.InterfaceC1083m0
    public void setMaxDuration(long j10) {
        this.mUserRecordSetting.f15700a = (int) (j10 + START_OFFSET_MS);
    }

    @Override // V3.InterfaceC1083m0
    public void setRecordSpeed(int i10) {
        this.mSpeed = this.SPEEDS[i10];
    }

    @Override // com.android.camera.module.VideoBase
    public void startPreview() {
        Log.d(this.TAG, "startPreview: " + this.mPreviewing, new Object[0]);
        if (isDeviceAndModuleAlive() && this.mCameraManager.L() != null) {
            checkDisplayOrientation();
            setVideoSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
            this.mQuality = C1297f0.g(this.mCameraManager.L());
            this.mCameraManager.r().O0(this.mCameraManager.L());
            this.mModuleStateMgr.n(this.mCallback.h0());
            this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), 0, null, this.mOperatingMode, false, this);
            this.mCameraManager.I0().y0();
            if (this.mCameraManager.k0()) {
                this.mCameraManager.r().D0(this);
            }
            this.mPreviewing = true;
        }
    }

    @Override // com.android.camera.module.VideoBase
    public void startVideoRecording() {
        super.startVideoRecording();
        Log.v(this.TAG, "startVideoRecording");
        this.mCameraManager.a1(true);
        this.mIntentVideoUri = null;
        C1540c.b();
        if (!startRecorder()) {
            onStartRecorderFail();
            return;
        }
        C1439d.f().r();
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onStart();
        }
        M2.g(this.TAG, "startVideoRecording process done");
        onStartRecorderSucceed();
    }

    @Override // com.android.camera.module.VideoBase
    public boolean stopVideoRecording(boolean z4) {
        this.mCameraManager.a1(false);
        if (!this.mRecordRuntimeInfo.f15799f) {
            return false;
        }
        super.stopVideoRecording(z4);
        if (is3ALocked()) {
            unlockAEAF();
        }
        this.mRecordRuntimeInfo.f15799f = false;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c;
        this.mMuxer.d();
        if (!this.mModuleStateMgr.isPaused()) {
            playCameraSound(3);
        }
        releaseMediaRecorder();
        String str = this.mUserRecordSetting.f15714r;
        boolean z7 = str == null;
        if (!z7 && jUptimeMillis < 1000) {
            com.android.camera.module.video.D.d(str);
            z7 = true;
        }
        if (!z7) {
            if (this.mScopedStorage) {
                Uri uri = this.mVideoFile.f27439a;
                com.android.camera.module.video.B b4 = this.mUserRecordSetting;
                addSaveTask(uri, b4.f15714r, b4.f15710n);
            } else {
                com.android.camera.module.video.B b10 = this.mUserRecordSetting;
                addSaveTask(b10.f15714r, b10.f15710n);
            }
        }
        getZoomManager().i1();
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.stop_video_recording"));
        listenPhoneState(false);
        animateHold();
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C1439d.f().r();
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onFinish();
        }
        if (this.mCameraManager.r() != null) {
            a.C0047a c0047a = new a.C0047a();
            c0047a.f3430a.f3410a = this.mCameraManager.x0();
            c0047a.f3430a.b = getActualCameraId();
            int moduleIndex = getModuleIndex();
            Hb.a aVar = c0047a.f3430a;
            aVar.f3411c = moduleIndex;
            aVar.d = false;
            aVar.e = VIDEO_MODE_FUN;
            aVar.f3412f = this.mQuality;
            int i10 = this.mCameraManager.N().f6521a.f6684h0;
            Hb.a aVar2 = c0047a.f3430a;
            aVar2.f3413g = i10;
            aVar2.f3414h = 30;
            aVar2.f3415i = 0;
            aVar2.f3416j = this.mUserRecordSetting.f15719w;
            aVar2.f3417k = jUptimeMillis / 1000;
            aVar2.f3418l = false;
            aVar2.f3420n = null;
            aVar2.f3421o = false;
            C3305a c3305a = (C3305a) this.mAppStateMgr;
            aVar2.f3422p = c3305a.e;
            aVar2.f3423q = c3305a.f28149g;
            c0047a.f3430a.f3424r = com.android.camera.data.data.j.d0(this.mModuleIndex, this.mCameraManager.getCapabilities());
            String strF = C1426a.f(getModuleIndex());
            Hb.a aVar3 = c0047a.f3430a;
            aVar3.f3426t = strF;
            trackVideoRecorded(aVar3);
        }
        if (!z4 && 3 != this.mVideoFocusMode) {
            InterfaceC1087o0.impl().get().Ze(2);
            setVideoFocusMode(3, false);
            updatePreferenceInWorkThread(14);
        }
        getZoomManager().x2(false);
        C1540c.a();
        keepScreenOnAwhile();
        AutoLockManager.a().b();
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    public void takePreviewSnapShoot() {
        if (this.mCameraManager.D() == 3) {
            return;
        }
        this.mCameraManager.j(3);
        this.mCameraManager.N().W(-8);
        N n5 = new N(this, this.mCameraManager.r(), this.mCallback.L2());
        this.mCameraManager.r().p1(this);
        this.mCallback.Cf().e = n5;
        triggerSnapShotInVideo();
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(I0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(InterfaceC1071g0.class, this);
        gVar.b(InterfaceC1083m0.class, this);
        this.mCallback.H4().c();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.VideoBase
    public void updateRecordingTime() {
        super.updateRecordingTime();
        if (this.mRecordRuntimeInfo.f15799f) {
            CountDownTimer countDownTimer = this.mCountDownTimer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            float f10 = this.mUserRecordSetting.f15700a;
            float f11 = this.mSpeed;
            e eVar = new e((long) (f10 / f11), (long) (1000.0f / f11));
            this.mCountDownTimer = eVar;
            eVar.start();
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    public void addSaveTask(Uri uri, String str, ContentValues contentValues) {
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        g gVar = new g();
        gVar.f15591a = str;
        gVar.b = contentValues;
        gVar.f15592c = uri;
        synchronized (this) {
            this.mPendingSaveTaskList.add(gVar);
        }
    }
}
