package com.android.camera.module;

import A.C0550d3;
import A.C0598n1;
import A.C0611q;
import A.C0624s3;
import A.C0644w3;
import A.C0649x3;
import A.D1;
import A.K0;
import A.R2;
import A.RunnableC0532a0;
import A.RunnableC0621s0;
import A.RunnableC0650y;
import A3.C0;
import A3.C0730u;
import A3.C0736w;
import C3.C0779g;
import C3.z0;
import Ge.a;
import L0.C0920l;
import L3.f;
import L3.l;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1033z;
import P5.W0;
import P5.a1;
import P9.n;
import S3.g;
import V3.F0;
import V3.InterfaceC1060b;
import V3.InterfaceC1064d;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.InterfaceC1108z0;
import V3.O0;
import V3.R0;
import V3.c1;
import V3.f1;
import V3.i1;
import Xb.C1115e;
import Xb.C1116f;
import a5.C1161a;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.location.Location;
import android.media.Image;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Size;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import b3.C1345e;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.b;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogP;
import com.android.camera.log.LogU;
import com.android.camera.module.loader.camera2.FocusTask;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.bean.CloudWmAttribute;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.GraphDescriptorBean;
import f0.C2300b;
import f0.l0;
import j6.C2796a;
import j6.C2797b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import ma.C2972a;
import n9.C3012E;
import o5.C3090f;
import org.json.JSONException;
import r9.C3231b;
import s0.C3290b;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import s3.InterfaceC3314j;
import v3.C3470n;
import v9.C3497a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class SuperMoonModule extends BaseModule implements InterfaceC1088p, f1, AbstractC0984a.f, AbstractC0984a.i {
    private static final long CAPTURE_DURATION_THRESHOLD = 12000;
    private static final String TAG = "SuperMoonModule";
    private boolean m3ALocked;
    private int mAFEndLogTimes;
    private String mAlgorithmName;
    private float[] mApertures;
    private Intent mBroadcastIntent;
    private long mCaptureStartTime;
    private boolean mEnableParallelSession;
    private boolean mEnabledPreviewThumbnail;
    protected Size mFakeSatTeleOutputSize;
    protected Size mFakeSatTelePictureSize;
    protected Size mFakeSatUltraTeleOutputSize;
    protected Size mFakeSatUltraTelePictureSize;
    protected Size mFakeSatUltraWideOutputSize;
    protected Size mFakeSatUltraWidePictureSize;
    protected Size mFakeSatWideOutputSize;
    protected Size mFakeSatWidePictureSize;
    private float[] mFocalLengths;
    private int mJpegRotation;
    private Location mLocation;
    private boolean mLongPressedAutoFocus;
    private H.m mMajorItem;
    private H.m mMinorItem;
    private long mOnResumeTime;
    protected int mOutputPictureFormat;
    protected Size mOutputPictureSize;
    protected Size mSensorRawImageSize;
    private P9.u mServiceStatusListener;
    private int mShootOrientation;
    private float mShootRotation;
    protected Size mTelePictureSize;
    protected Size mUltraTelePictureSize;
    protected Size mUltraWidePictureSize;
    private volatile boolean mWaitSaveFinish;
    protected Size mWidePictureSize;
    public O5.k mZoomMapController;
    private final Object mCameraDeviceLock = new Object();
    private boolean mVolumeLongPress = false;
    private boolean mMultiSnapStatus = false;
    private boolean mBlockQuickShot = !Jg.i.s();
    private boolean mParallelSessionConfigured = false;
    private final Object mParallelSessionLock = new Object();
    private int mIsShowLyingDirectHintStatus = -1;
    private int mCurrentAiScene = -1;
    private final SensorStateManager.p mSensorStateListener = new a();

    public class a implements SensorStateManager.p {
        public a() {
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void a(double d) {
            SuperMoonModule superMoonModule = SuperMoonModule.this;
            if (superMoonModule.mModuleStateMgr.isPaused() || superMoonModule.mCameraManager.I0() == null || superMoonModule.mMultiSnapStatus || superMoonModule.is3ALocked() || ((Boolean) InterfaceC1087o0.impl().map(new C0598n1(17)).orElse(Boolean.FALSE)).booleanValue()) {
                return;
            }
            SuperMoonModule.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            SuperMoonModule superMoonModule = SuperMoonModule.this;
            return superMoonModule.mModuleStateMgr.w() && superMoonModule.mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            SuperMoonModule superMoonModule = SuperMoonModule.this;
            ((C3305a) superMoonModule.mAppStateMgr).d = !z4 ? f10 : ((C3305a) superMoonModule.mAppStateMgr).f28147c;
            if (superMoonModule.mCameraManager.D() != 3 || superMoonModule.mModuleStateMgr.g()) {
                EffectController.q().K(superMoonModule.getShootRotation(((C3305a) superMoonModule.mAppStateMgr).d));
            }
            if (superMoonModule.mModuleStateMgr.isPaused() || z4 || f10 == -1.0f) {
                return;
            }
            int iD = M9.a.d(Math.round(f10), ((C3305a) superMoonModule.mAppStateMgr).f28147c);
            superMoonModule.setOrientation(iD, (superMoonModule.getDisplayRotation() + iD) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (SuperMoonModule.this.mModuleStateMgr.isPaused() || !com.android.camera.data.data.o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void g(boolean z4) {
            SuperMoonModule superMoonModule = SuperMoonModule.this;
            if (superMoonModule.mModuleStateMgr.isPaused()) {
                return;
            }
            int i10 = superMoonModule.mIsShowLyingDirectHintStatus;
            int i11 = ((C3305a) superMoonModule.mAppStateMgr).b;
            if (i10 != (z4 ? 1 : 0) + i11) {
                superMoonModule.mIsShowLyingDirectHintStatus = i11 + (z4 ? 1 : 0);
                superMoonModule.mHandler.removeMessages(58);
                if (!z4) {
                    Handler handler = superMoonModule.mHandler;
                    handler.sendMessageDelayed(handler.obtainMessage(58, 0, ((C3305a) superMoonModule.mAppStateMgr).b), 500L);
                } else {
                    Handler handler2 = superMoonModule.mHandler;
                    handler2.sendMessageDelayed(handler2.obtainMessage(58, 1, ((C3305a) superMoonModule.mAppStateMgr).b), 400L);
                    Handler handler3 = superMoonModule.mHandler;
                    handler3.sendMessageDelayed(handler3.obtainMessage(58, 0, ((C3305a) superMoonModule.mAppStateMgr).b), 5000L);
                }
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public static class b implements P9.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<AbstractC0984a> f15604a;
        public final WeakReference<SuperMoonModule> b;

        public b(AbstractC0984a abstractC0984a, SuperMoonModule superMoonModule) {
            this.f15604a = new WeakReference<>(abstractC0984a);
            this.b = new WeakReference<>(superMoonModule);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        @Override // P9.u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(P9.o oVar, int i10) {
            SuperMoonModule superMoonModule = this.b.get();
            if (superMoonModule == null || 4 == oVar.f7732A) {
                return;
            }
            if (Z.a.f().Q()) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.I1()) {
                    superMoonModule.onPictureTakenFinished(true, oVar.e, 0);
                }
            }
            AbstractC0984a abstractC0984a = this.f15604a.get();
            if (abstractC0984a != null) {
                abstractC0984a.g0();
            }
        }

        @Override // P9.u
        @JacocoForceIgnore
        public final void b(P9.o oVar) {
            SuperMoonModule superMoonModule = this.b.get();
            if (superMoonModule == null || oVar == null || !oVar.f() || !Z.a.f().Q()) {
                return;
            }
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.I1()) {
                return;
            }
            superMoonModule.onPictureTakenFinished(true, oVar.e, 0);
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private void beginParallelProcess(P9.o oVar) {
        Log.i(TAG, "algo begin: " + oVar.f7786q + " | " + Thread.currentThread().getName(), new Object[0]);
        if (this.mServiceStatusListener == null) {
            this.mServiceStatusListener = new b(this.mCameraManager.r(), this);
            Optional.ofNullable(b.c.f12763a.a()).ifPresent(new C0736w(this, 18));
        }
    }

    private void blockSnapClickUntilSaveFinish() {
        Log.i(TAG, "blockSnapClickUntilFinish", new Object[0]);
        this.mWaitSaveFinish = true;
        this.mHandler.sendEmptyMessageDelayed(61, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void configParallelSession() {
        GraphDescriptorBean graphDescriptorBean;
        int iA = C3231b.a(this.mCameraManager.r().f6950a);
        if (Z.a.f().Q()) {
            graphDescriptorBean = new GraphDescriptorBean(CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT, 1, true, iA);
        } else {
            if (iA == 0) {
                iA = 513;
            }
            graphDescriptorBean = new GraphDescriptorBean(0, 1, true, iA);
        }
        Log.d(TAG, "configParallelSession: pictureSize = " + this.mCameraManager.o0() + ", outputSize = " + this.mOutputPictureSize + ", outputFormat = " + this.mOutputPictureFormat, new Object[0]);
        BufferFormat bufferFormat = new BufferFormat(this.mCameraManager.o0().getWidth(), this.mCameraManager.o0().getHeight(), 35, graphDescriptorBean);
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            c0201bA.b(bufferFormat);
            l4.j jVarL2 = this.mCallback.L2();
            P9.r rVarC = c0201bA.c();
            if (rVarC != null) {
                rVarC.f7878i = jVarL2;
            } else {
                Log.w("LocalParallelService", "setImageSaver: null processor", new Object[0]);
            }
            com.android.camera.b.b().setOutputPictureSpec(this.mOutputPictureSize.getWidth(), this.mOutputPictureSize.getHeight(), this.mOutputPictureFormat);
            C3593b.C0436b.f29857a.e.getClass();
            com.android.camera.b.this.d = false;
            P9.r rVarC2 = c0201bA.c();
            if (rVarC2 != null) {
                rVarC2.f7887r = false;
            } else {
                Log.w("LocalParallelService", "setSRRequireReprocess: null processor", new Object[0]);
            }
            synchronized (this.mParallelSessionLock) {
                this.mParallelSessionConfigured = true;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private boolean enablePreviewAsThumbnail() {
        return this.mEnableParallelSession;
    }

    @JacocoForceIgnore
    private int getCountDownTimes() {
        int intExtra;
        Intent intent;
        Intent intent2 = this.mBroadcastIntent;
        if (intent2 != null) {
            intExtra = intent2.getIntExtra("android.intent.extra.TIMER_DURATION_SECONDS", -1);
        } else {
            K k10 = this.mCallback;
            intExtra = (k10 == null || (intent = k10.Zb().f10117a) == null) ? -1 : intent.getIntExtra("android.intent.extra.TIMER_DURATION_SECONDS", -1);
        }
        if (intExtra == -1) {
            return com.android.camera.data.data.v.d();
        }
        Intent intent3 = this.mBroadcastIntent;
        if (intent3 != null) {
            intent3.removeExtra("android.intent.extra.TIMER_DURATION_SECONDS");
        } else {
            getActivityOpt().ifPresent(new V1.v(23));
        }
        if (intExtra != 0) {
            return intExtra != 5 ? 3 : 5;
        }
        return 0;
    }

    private ec.b getDeviceWaterMarkParam() {
        boolean zN0 = com.android.camera.data.data.h.n0();
        boolean zR0 = com.android.camera.data.data.h.r0();
        boolean z4 = com.android.camera.data.data.h.m0() && com.android.camera.data.data.h.Y0();
        ec.e eVarH = com.android.camera.data.data.o.h(z4);
        ec.e eVarW = com.android.camera.data.data.o.w(z4);
        if (Xb.I.b(Global.getApplication())) {
            eVarH = ec.e.a(eVarH);
            eVarW = ec.e.a(eVarW);
        }
        boolean zX = com.android.camera.data.data.v.x(this.mModuleIndex);
        ec.b bVar = new ec.b(zR0);
        bVar.b = zX;
        bVar.f21664c = !Xb.I.b(Global.getContext());
        bVar.d = zN0 ? com.android.camera.data.data.o.g() : "";
        bVar.e = eVarH;
        bVar.f21665f = eVarW;
        return bVar;
    }

    private v9.f getPictureInfo() {
        v9.f fVar = new v9.f();
        fVar.b(isFrontMirror());
        fVar.f(this.mCameraManager.x0());
        fVar.f29209f = isPictureUseDualFrontCamera();
        fVar.c(((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(this.mModuleIndex));
        fVar.e(this.mOperatingMode);
        fVar.f29228y = this.mModuleIndex;
        fVar.e = false;
        fVar.d = 0;
        try {
            fVar.b.put("AIScene", 0);
        } catch (JSONException e) {
            Log.e("PictureInfo", "setAIScene JSONException occurs ", e);
        }
        fVar.f29212i = this.mMultiSnapStatus;
        int iK = com.android.camera.data.data.h.K();
        fVar.f29211h = iK;
        try {
            fVar.b.put("filterId", iK);
        } catch (JSONException e2) {
            Log.e("PictureInfo", "setFilter JSONException occurs ", e2);
        }
        com.android.camera.data.data.j.f(this.mModuleIndex);
        int actualCameraId = getActualCameraId();
        if (actualCameraId == F3.f.T().A()) {
            fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearUltra");
        } else if (actualCameraId == F3.f.T().h() && C3593b.C0436b.f29857a.e.R6()) {
            fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearMacro");
        } else if (actualCameraId == F3.f.T().j()) {
            fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearTele");
        } else if (actualCameraId == F3.f.T().s()) {
            fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearTele4x");
        } else if (actualCameraId == F3.f.T().x()) {
            fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_RearWide");
        } else if (actualCameraId == F3.f.T().F()) {
            fVar.f29221r = androidx.concurrent.futures.a.e(actualCameraId, "_rear");
        }
        float[] fArr = this.mFocalLengths;
        if (fArr != null && fArr.length > 0) {
            fVar.f29222s = fArr[0];
        }
        float[] fArr2 = this.mApertures;
        if (fArr2 != null && fArr2.length > 0) {
            fVar.f29223t = fArr2[0];
        }
        InterfaceC1087o0.impl().ifPresent(new C0920l(3, this, fVar));
        fVar.f29202I = this.mOperatingMode;
        float f10 = getZoomManager().f5111j;
        fVar.f29215l = f10;
        try {
            fVar.b.put("zoomMultiple", f10);
        } catch (JSONException e4) {
            Log.e("PictureInfo", "setZoomMulti JSONException occurs ", e4);
        }
        if (this.mCameraManager.r() != null) {
            fVar.f29214k = this.mCameraManager.r().s().f6680g0;
            MeteringRectangle[] meteringRectangleArr = this.mCameraManager.r().s().f6662c;
            if (meteringRectangleArr != null && meteringRectangleArr.length > 0) {
                MeteringRectangle meteringRectangle = meteringRectangleArr[0];
                if (meteringRectangle == null) {
                    fVar.f29216m = SessionDescription.SUPPORTED_SDP_VERSION;
                } else {
                    fVar.f29219p = meteringRectangle;
                    fVar.f29217n = meteringRectangle.getX();
                    fVar.f29218o = meteringRectangle.getY();
                }
            }
        }
        fVar.a();
        return fVar;
    }

    @JacocoForceIgnore
    private Size getSatPictureSize() {
        int iG = this.mCameraManager.r().G();
        if (iG == 1) {
            return this.mUltraWidePictureSize;
        }
        if (iG == 2) {
            return this.mWidePictureSize;
        }
        if (iG == 3) {
            return this.mTelePictureSize;
        }
        if (iG == 4) {
            return this.mUltraTelePictureSize;
        }
        Log.e(TAG, C0644w3.i("getSatPictureSize: invalid satMasterCameraId ", iG), new Object[0]);
        return this.mWidePictureSize;
    }

    private static String getTiltShiftMode() {
        return null;
    }

    private void handleSaveFinishIfNeed() {
        this.mWaitSaveFinish = false;
        this.mHandler.removeMessages(61);
    }

    @JacocoIgnore(ignore = false, key = "isSatPipSupported", type = 2)
    private void initZoomMapControllerIfNeeded() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.a1() && this.mZoomMapController == null && !this.mCameraManager.x0() && C0998h.k1(capabilities)) {
            this.mZoomMapController = new O5.k(this.mCallback, false, capabilities.h0(), capabilities);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean is3ALocked() {
        return this.m3ALocked;
    }

    private boolean isCannotGotoGallery() {
        return this.mModuleStateMgr.isPaused() || this.mModuleStateMgr.M() || needKeepCoverView() || this.mMultiSnapStatus || this.mCameraManager.D() == 0 || isQueueFull() || isInCountDown();
    }

    private boolean isFrontMirror() {
        return false;
    }

    @JacocoForceIgnore
    private boolean isImageSaverFull() {
        l4.j jVarL2 = this.mCallback.L2();
        if (jVarL2 == null) {
            Log.w(TAG, "isParallelQueueFull: ImageSaver is null", new Object[0]);
            return false;
        }
        if (!jVarL2.l()) {
            return false;
        }
        Log.d(TAG, "isParallelQueueFull: ImageSaver queue is full", new Object[0]);
        return true;
    }

    @JacocoForceIgnore
    private boolean isInMultiSurfaceSatMode() {
        return this.mCameraManager.r().U();
    }

    @JacocoForceIgnore
    private boolean isParallelQueueFull() {
        if (!this.mEnableParallelSession || this.mCallback.L2() == null) {
            return false;
        }
        if (isImageSaverFull()) {
            return true;
        }
        b.C0201b c0201bA = b.c.f12763a.a();
        if (c0201bA != null) {
            return c0201bA.k();
        }
        Log.w(TAG, "isParallelQueueFull: NOTICE: CHECK WHY BINDER IS NULL!", new Object[0]);
        return false;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private boolean isParallelSessionConfigured() {
        boolean z4;
        if (!this.mEnableParallelSession) {
            return true;
        }
        synchronized (this.mParallelSessionLock) {
            z4 = this.mParallelSessionConfigured;
        }
        return z4;
    }

    private boolean isQueueFull() {
        return this.mEnableParallelSession ? isParallelQueueFull() : isImageSaverFull();
    }

    private boolean isSupportCloudWm() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return L9.r.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$beginParallelProcess$10(b.C0201b c0201b) {
        P9.u uVar = this.mServiceStatusListener;
        c0201b.getClass();
        com.android.camera.b.this.b = new WeakReference<>(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCountDownTimes$3(FragmentActivity fragmentActivity) {
        fragmentActivity.getIntent().removeExtra("android.intent.extra.TIMER_DURATION_SECONDS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getPictureInfo$0(v9.f fVar, InterfaceC1087o0 interfaceC1087o0) {
        RectF[] rectFArrV8 = interfaceC1087o0.v8(this.mCameraManager.o0());
        if (rectFArrV8 == null || rectFArrV8.length == 0) {
            rectFArrV8 = interfaceC1087o0.Z8(this.mCameraManager.o0());
        }
        String strL = Ae.b.l(rectFArrV8);
        if (TextUtils.isEmpty(strL)) {
            return;
        }
        fVar.f29220q = strL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleMessage$16(Message message, V3.B b4) {
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        int i10 = ((C3305a) interfaceC3306b).b;
        C3305a c3305a = (C3305a) interfaceC3306b;
        b4.O1(message.arg1, (360 - (i10 >= 0 ? c3305a.b % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (c3305a.b % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY)) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$13() {
        updatePreferenceTrampoline(X.j.f9983A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPreviewSessionSuccess$8(FragmentActivity fragmentActivity) {
        fragmentActivity.getIntent().removeExtra("android.intent.extra.CAMERA_OPEN_ONLY");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPreviewSessionSuccess$9(FragmentActivity fragmentActivity) {
        fragmentActivity.getIntent().removeExtra("android.intent.extra.TIMER_DURATION_SECONDS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onShutterButtonClick$6(v9.g gVar, c1 c1Var) {
        c1Var.isShowBacklightSelector();
        gVar.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameAvailable$7() {
        this.mCallback.zh().l(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$12() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    private void lockAEAF() {
        Log.d(TAG, "lockAEAF", new Object[0]);
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().l0(true);
        }
        this.m3ALocked = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void onShutter() {
        if (this.mCameraManager.D() == 0) {
            Log.d(TAG, "onShutter: preview stopped", new Object[0]);
            return;
        }
        Log.v(TAG, "mShutterLag = " + (System.currentTimeMillis() - this.mCaptureStartTime) + "ms");
        updateEnablePreviewThumbnail();
        Log.d(TAG, "onShutter mEnabledPreviewThumbnail:" + this.mEnabledPreviewThumbnail, new Object[0]);
        if (this.mEnabledPreviewThumbnail) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.y0()) {
                playCameraSound(0);
                C3090f c3090fCf = this.mCallback.Cf();
                De.a aVar = De.a.f1930c;
                getCameraRotation();
                c3090fCf.y(aVar);
            } else {
                this.mCallback.Cf().w(De.c.f1938a, Boolean.TRUE);
            }
        }
        if (needKeepCoverView() || this.mMultiSnapStatus || !this.mBlockQuickShot) {
            return;
        }
        resetStatusToIdle();
    }

    private void prepareNormalCapture() {
        Log.d(TAG, "prepareNormalCapture E", new Object[0]);
        this.mEnabledPreviewThumbnail = false;
        this.mCaptureStartTime = System.currentTimeMillis();
        P5.G gN = this.mCameraManager.N();
        long j10 = this.mCaptureStartTime;
        gN.getClass();
        Log.d("CameraConfigManager", "setCaptureTime: " + j10, new Object[0]);
        gN.f6521a.f6650Z0 = j10;
        if (!this.mMultiSnapStatus) {
            L3.l lVarG = L3.l.g();
            f.a aVar = new f.a();
            aVar.f4722a = this.mCameraManager.x0();
            aVar.b = this.mModuleIndex;
            lVarG.n(L3.m.a(new L3.f(aVar)));
        }
        this.mCameraManager.j(3);
        this.mMajorItem = null;
        this.mMinorItem = null;
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        if (c2300b != null) {
            H.m mVarJ = c2300b.j();
            this.mMajorItem = mVarJ;
            this.mMajorItem = (mVarJ == null || !mVarJ.f3225a.equals("super_moon_reset")) ? this.mMajorItem : null;
            H.m mVar = (c2300b.g() && c2300b.f21783h == 188) ? c2300b.f21782g : null;
            this.mMinorItem = mVar;
            this.mMinorItem = (mVar == null || !mVar.f3225a.equals("super_moon_reset")) ? this.mMinorItem : null;
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_superMoon_";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new C1161a(this.mMajorItem, this.mMinorItem));
        iVar.d();
        if (this.mMajorItem == null && this.mMinorItem == null) {
            this.mJpegRotation = Ag.c.u(this.mCameraManager.G0(), ((C3305a) this.mAppStateMgr).f28147c, 90);
        } else {
            this.mJpegRotation = 90;
            Log.d(TAG, "prepareNormalCapture: watermark switch on, force change jpeg rotation to 90", new Object[0]);
        }
        Log.i(TAG, "prepareNormalCapture: mOrientation = " + ((C3305a) this.mAppStateMgr).f28147c + ", mJpegRotation = " + this.mJpegRotation, new Object[0]);
        P5.G gN2 = this.mCameraManager.N();
        int i10 = this.mJpegRotation;
        P5.H h10 = gN2.f6521a;
        if (h10.f6623S != i10) {
            h10.f6623S = i10;
        }
        Location locationC = q3.b.j().f27599a.c();
        this.mCameraManager.N().f6521a.f6653a = locationC;
        this.mLocation = locationC;
        updateMfnr();
        updateSuperResolution();
        updateShotDetermine();
        String strA = C0550d3.a(System.currentTimeMillis());
        LogK.i(TAG, "prepareNormalCapture title = " + strA);
        String strE = l4.C.e(strA, C2796a.c(this.mOutputPictureFormat));
        this.mCameraManager.N().V(strE, true, false, l4.C.t(Xb.t.g(new File(strE))));
        this.mAlgorithmName = this.mMutexModePicker.b != 1 ? "" : "HDR";
        setPictureOrientation();
        Log.d(TAG, "prepareNormalCapture X", new Object[0]);
    }

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f10006z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrientation(int i10, int i11) {
        if (i10 == -1) {
            return;
        }
        ((C3305a) this.mAppStateMgr).f28147c = i10;
        EffectController effectControllerQ = EffectController.q();
        getShootOrientation(((C3305a) this.mAppStateMgr).f28147c);
        effectControllerQ.getClass();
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
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0650y(this, 19));
        }
    }

    private void setPictureOrientation() {
        this.mShootRotation = this.mCallback.zh().d ? ((C3305a) this.mAppStateMgr).f28147c : ((C3305a) this.mAppStateMgr).d;
        int i10 = ((C3305a) this.mAppStateMgr).f28147c;
        if (i10 == -1) {
            i10 = 0;
        }
        this.mShootOrientation = i10;
    }

    private void startNormalCapture(int i10) {
        LogK.i(TAG, "startNormalCapture mode -> " + i10);
        this.mCallback.U7();
        if (l4.C.q()) {
            LogK.i(TAG, "Not enough space or storage not ready. remaining=" + l4.C.h());
            return;
        }
        blockSnapClickUntilSaveFinish();
        prepareNormalCapture();
        this.mHandler.sendEmptyMessageDelayed(50, 12000L);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null) {
            Log.e(TAG, "startNormalCapture exception: cameraDevice is null!", new Object[0]);
            return;
        }
        a1.a aVar = new a1.a();
        aVar.f7019f = ((P5.Z) abstractC0984aR).E();
        aVar.f7025l = com.android.camera.data.data.j.L();
        a1 a1VarA = P5.c1.a(getModuleIndex(), aVar, abstractC0984aR.A(), false);
        Log.i(TAG, "create snapParamV1: " + a1VarA, new Object[0]);
        this.mCameraManager.r().Q0(a1VarA);
        this.mCameraManager.r().o1(this, this.mCallback.L2(), null);
        this.mBlockQuickShot = true;
        Log.d(TAG, "isParallelSessionEnable:" + isParallelSessionEnable() + ", and block quick shot", new Object[0]);
    }

    private void unlockAEAF() {
        Log.d(TAG, "unlockAEAF", new Object[0]);
        this.m3ALocked = false;
        if (this.mCameraManager.n() && isDeviceAndModuleAlive()) {
            this.mCameraManager.r().r1();
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().l0(false);
        }
    }

    private void updateASD() {
        this.mCameraManager.F0(true);
    }

    private void updateAiScene() {
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.N().k(true);
            this.mCameraManager.N().h(35);
            Log.d(TAG, "updateAiScene call setASDScene with AI_SCENE_MODE_MOON", new Object[0]);
        }
    }

    private void updateEnablePreviewThumbnail() {
        boolean zEnablePreviewAsThumbnail = enablePreviewAsThumbnail();
        this.mEnabledPreviewThumbnail = zEnablePreviewAsThumbnail;
        this.mCallback.Eg(zEnablePreviewAsThumbnail);
        Log.d(TAG, "updateEnablePreviewThumbnail mEnabledPreviewThumbnail:" + this.mEnabledPreviewThumbnail, new Object[0]);
    }

    private void updateFilter() {
        int iK = com.android.camera.data.data.h.K();
        Log.v(TAG, "updateFilter: 0x" + Integer.toHexString(iK));
        EffectController.q().L(iK);
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().q0();
        }
    }

    private void updateFocusMode() {
        Log.d(TAG, "updateFocusMode E", new Object[0]);
        int iA0 = this.mCameraManager.I0().a0(getFocusMode());
        this.mCameraManager.a0(iA0);
        if (iA0 == 0) {
            this.mCameraManager.N().H((C0998h.A(this.mCameraManager.getCapabilities()) * com.android.camera.data.data.j.k()) / 1000.0f);
        }
        Log.d(TAG, "updateFocusMode X", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMfnr", type = 2)
    private void updateMfnr() {
        if (this.mCameraManager.r() != null) {
            Log.d(TAG, "closeMfnr", new Object[0]);
            this.mCameraManager.N().O(-1, false);
        }
    }

    private void updateOIS() {
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.N().C(true);
            Log.d(TAG, "updateOIS call setEnableOIS with true", new Object[0]);
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    private void updateOutputSize(@NonNull Size size) {
        if (C3594c.f29863i && this.mCameraManager.r() != null) {
            C0996g c0996gF = this.mCameraManager.r().F();
            size = C0649x3.c(this.mModuleIndex, c0996gF.b0(256, c0996gF.b));
        }
        this.mOutputPictureSize = size;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updatePictureAndPreviewSize() {
        int i10;
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (!this.mEnableParallelSession) {
            boolean z4 = C3593b.f29847h;
            i10 = C3593b.C0436b.f29857a.y0() ? 35 : 256;
        }
        int[] iArrD = this.mCameraManager.r().D();
        if (iArrD == null) {
            Log.e(TAG, "updatePictureAndPreviewSize: opMode = " + this.mOperatingMode + ", opMode of cc = " + this.mCameraManager.getCapabilities().C() + ", cc = " + this.mCameraManager.getCapabilities() + ", SAT cc = " + F3.f.T().U() + ", PhysicalIds = " + this.mCameraManager.getCapabilities().F(), new Object[0]);
            throw new RuntimeException("SuperMoon Mode must with SAT!!");
        }
        Log.d(TAG, V1.A.g(new StringBuilder("[SAT] camera list: "), iArrD), new Object[0]);
        boolean z7 = false;
        for (int i11 : iArrD) {
            if (i11 == F3.f.T().A()) {
                C0996g c0996gW = F3.f.T().W();
                if (c0996gW != null) {
                    C0998h.M3(this.mOperatingMode, c0996gW);
                    List<Size> listB0 = c0996gW.b0(i10, c0996gW.b);
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.h1() > 0) {
                        C0649x3.g(listB0, 1, c3593b.e.h1(), this.mModuleIndex, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
                        this.mUltraWidePictureSize = C0649x3.c(this.mModuleIndex, C0649x3.f426a);
                    } else {
                        this.mUltraWidePictureSize = getBestPictureSize(listB0);
                        if (C0998h.Q0(c0996gW)) {
                            this.mFakeSatUltraWidePictureSize = getBestPictureSize(C0998h.b0(c0996gW));
                            P5.G gN = this.mCameraManager.N();
                            Size size = this.mFakeSatUltraWidePictureSize;
                            if (!Objects.equals(gN.f6521a.f6552B, size)) {
                                P5.H h10 = gN.f6521a;
                                if (!Objects.equals(h10.f6552B, size)) {
                                    h10.f6552B = size;
                                }
                            }
                            this.mFakeSatUltraWideOutputSize = getBestPictureSize(C0998h.a0(c0996gW));
                            P5.G gN2 = this.mCameraManager.N();
                            Size size2 = this.mFakeSatUltraWideOutputSize;
                            if (!Objects.equals(gN2.f6521a.f6557C, size2)) {
                                P5.H h11 = gN2.f6521a;
                                if (!Objects.equals(h11.f6557C, size2)) {
                                    h11.f6557C = size2;
                                }
                            }
                            Locale locale = Locale.ENGLISH;
                            Log.d(TAG, "FAKE_SAT_UW: " + this.mFakeSatUltraWidePictureSize + " -> " + this.mFakeSatUltraWideOutputSize, new Object[0]);
                            z7 = true;
                        }
                    }
                }
            } else if (i11 == F3.f.T().x()) {
                C0996g c0996gY = F3.f.T().Y();
                if (c0996gY != null) {
                    C0998h.M3(this.mOperatingMode, c0996gY);
                    List<Size> listB02 = c0996gY.b0(i10, c0996gY.b);
                    C3593b c3593b2 = C3593b.C0436b.f29857a;
                    if (c3593b2.Y0()) {
                        C0649x3.g(listB02, 1, c3593b2.e.n1(), this.mModuleIndex, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
                        this.mWidePictureSize = C0649x3.c(this.mModuleIndex, C0649x3.f426a);
                    } else {
                        this.mWidePictureSize = getBestPictureSize(listB02);
                    }
                    if (C0998h.Q0(c0996gY)) {
                        this.mFakeSatWidePictureSize = getBestPictureSize(C0998h.b0(c0996gY));
                        this.mCameraManager.N().G(this.mFakeSatWidePictureSize);
                        this.mFakeSatWideOutputSize = getBestPictureSize(C0998h.a0(c0996gY));
                        this.mCameraManager.N().F(this.mFakeSatWideOutputSize);
                        Locale locale2 = Locale.ENGLISH;
                        Log.d(TAG, "FAKE_SAT_W: " + this.mFakeSatWidePictureSize + " -> " + this.mFakeSatWideOutputSize, new Object[0]);
                        z7 = true;
                    }
                }
            } else if (i11 == F3.f.T().j()) {
                C0996g c0996gV = F3.f.T().V();
                if (c0996gV != null) {
                    C0998h.M3(this.mOperatingMode, c0996gV);
                    this.mTelePictureSize = getBestPictureSize(c0996gV.b0(i10, c0996gV.b));
                    if (C0998h.Q0(c0996gV)) {
                        this.mFakeSatTelePictureSize = getBestPictureSize(C0998h.b0(c0996gV));
                        P5.G gN3 = this.mCameraManager.N();
                        Size size3 = this.mFakeSatWidePictureSize;
                        if (!Objects.equals(gN3.f6521a.f6572F, size3)) {
                            P5.H h12 = gN3.f6521a;
                            if (!Objects.equals(h12.f6572F, size3)) {
                                h12.f6572F = size3;
                            }
                        }
                        this.mFakeSatTeleOutputSize = getBestPictureSize(C0998h.a0(c0996gV));
                        P5.G gN4 = this.mCameraManager.N();
                        Size size4 = this.mFakeSatWideOutputSize;
                        if (!Objects.equals(gN4.f6521a.f6577G, size4)) {
                            P5.H h13 = gN4.f6521a;
                            if (!Objects.equals(h13.f6577G, size4)) {
                                h13.f6577G = size4;
                            }
                        }
                        Locale locale3 = Locale.ENGLISH;
                        Log.d(TAG, "FAKE_SAT_T: " + this.mFakeSatTelePictureSize + " -> " + this.mFakeSatTeleOutputSize, new Object[0]);
                        z7 = true;
                    }
                }
            } else if (i11 == F3.f.T().s()) {
                C0996g c0996gX = F3.f.T().X();
                if (c0996gX != null) {
                    C0998h.M3(this.mOperatingMode, c0996gX);
                    List<Size> listB03 = c0996gX.b0(i10, c0996gX.b);
                    C3593b.C0436b.f29857a.e.getClass();
                    this.mUltraTelePictureSize = getBestPictureSize(listB03);
                    if (C0998h.Q0(c0996gX)) {
                        this.mFakeSatUltraTelePictureSize = getBestPictureSize(C0998h.b0(c0996gX));
                        P5.G gN5 = this.mCameraManager.N();
                        Size size5 = this.mFakeSatUltraTelePictureSize;
                        if (!Objects.equals(gN5.f6521a.f6581H, size5)) {
                            P5.H h14 = gN5.f6521a;
                            if (!Objects.equals(h14.f6581H, size5)) {
                                h14.f6581H = size5;
                            }
                        }
                        this.mFakeSatUltraTeleOutputSize = getBestPictureSize(C0998h.a0(c0996gX));
                        P5.G gN6 = this.mCameraManager.N();
                        Size size6 = this.mFakeSatUltraTeleOutputSize;
                        if (!Objects.equals(gN6.f6521a.f6585I, size6)) {
                            P5.H h15 = gN6.f6521a;
                            if (!Objects.equals(h15.f6585I, size6)) {
                                h15.f6585I = size6;
                            }
                        }
                        Locale locale4 = Locale.ENGLISH;
                        Log.d(TAG, "FAKE_SAT_UT: " + this.mFakeSatUltraTelePictureSize + " -> " + this.mFakeSatUltraTeleOutputSize, new Object[0]);
                        z7 = true;
                    }
                }
                P5.G gN7 = this.mCameraManager.N();
                Size size7 = this.mUltraTelePictureSize;
                if (!Objects.equals(gN7.f6521a.f6737s, size7)) {
                    P5.H h16 = gN7.f6521a;
                    if (!Objects.equals(h16.f6737s, size7)) {
                        h16.f6737s = size7;
                    }
                }
            }
        }
        if (capabilities != null && capabilities.k0() && !z7) {
            this.mFakeSatWidePictureSize = getBestPictureSize(C0998h.b0(capabilities));
            this.mCameraManager.N().G(this.mFakeSatWidePictureSize);
            this.mFakeSatWideOutputSize = getBestPictureSize(C0998h.a0(capabilities));
            this.mCameraManager.N().F(this.mFakeSatWideOutputSize);
            Locale locale5 = Locale.ENGLISH;
            Log.d(TAG, "FAKE_SAT_V1: " + this.mFakeSatWidePictureSize + " -> " + this.mFakeSatWideOutputSize, new Object[0]);
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b3 = C3593b.C0436b.f29857a;
        c3593b3.U0();
        Locale locale6 = Locale.ENGLISH;
        Log.d(TAG, "ultraWideSize: " + this.mUltraWidePictureSize + ", wideSize: " + this.mWidePictureSize + ", teleSize: " + this.mTelePictureSize, new Object[0]);
        P5.G gN8 = this.mCameraManager.N();
        Size size8 = this.mUltraWidePictureSize;
        if (!Objects.equals(gN8.f6521a.f6722p, size8)) {
            P5.H h17 = gN8.f6521a;
            if (!Objects.equals(h17.f6722p, size8)) {
                h17.f6722p = size8;
            }
        }
        P5.G gN9 = this.mCameraManager.N();
        Size size9 = this.mWidePictureSize;
        if (!Objects.equals(gN9.f6521a.f6727q, size9)) {
            P5.H h18 = gN9.f6521a;
            if (!Objects.equals(h18.f6727q, size9)) {
                h18.f6727q = size9;
            }
        }
        P5.G gN10 = this.mCameraManager.N();
        Size size10 = this.mTelePictureSize;
        if (!Objects.equals(gN10.f6521a.f6732r, size10)) {
            P5.H h19 = gN10.f6521a;
            if (!Objects.equals(h19.f6732r, size10)) {
                h19.f6732r = size10;
            }
        }
        this.mCameraManager.Y(getSatPictureSize());
        List listC0 = capabilities.c0(capabilities.b, SurfaceTexture.class);
        float fI = com.android.camera.data.data.h.I(this.mCameraManager.o0().getWidth(), this.mCameraManager.o0().getHeight(), this.mCameraManager.getCapabilities());
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.p0(C3470n.d(this.mModuleIndex, interfaceC3314j.G0(), listC0, fI, null, false));
        this.mCameraManager.N().R(this.mCameraManager.L());
        this.mCameraManager.r().v0(this.mCameraManager.L());
        this.mCameraManager.r().u0(35);
        if (c3593b3.y0()) {
            this.mOutputPictureFormat = 35;
            InterfaceC3314j interfaceC3314j2 = this.mCameraManager;
            interfaceC3314j2.Y(interfaceC3314j2.L());
        } else {
            this.mOutputPictureFormat = 256;
        }
        String str = "JPEG";
        Log.d(TAG, A.Q.e("updateSize: use ", C2796a.c(this.mOutputPictureFormat) ? "HEIC" : "JPEG", " as preferred output image format"), new Object[0]);
        if (this.mEnableParallelSession) {
            this.mOutputPictureSize = this.mCameraManager.o0();
            Log.d(TAG, "updateSize: algoUp picture size (" + (C2796a.c(this.mOutputPictureFormat) ? "HEIC" : "JPEG") + "): " + this.mOutputPictureSize, new Object[0]);
        }
        if (this.mEnableParallelSession) {
            str = "YUV";
        } else if (C2796a.c(this.mOutputPictureFormat)) {
            str = "HEIC";
        }
        Log.d(TAG, "updateSize: picture size (" + str + "): " + this.mCameraManager.o0() + ", preview size: " + this.mCameraManager.L() + ", sensor raw image size: " + this.mSensorRawImageSize, new Object[0]);
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
        checkDisplayOrientation();
    }

    private void updateShotDetermine() {
        this.mEnableParallelSession = isParallelSessionEnable();
        boolean z4 = C3593b.f29847h;
        int i10 = C3593b.C0436b.f29857a.y0() ? 16 : 8;
        LogK.d(TAG, "enableParallel=" + this.mEnableParallelSession + " shotType=" + i10);
        this.mCameraManager.N().W(i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    private void updateSuperResolution() {
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.N().Y(true);
            Log.d(TAG, "call SuperResolution", new Object[0]);
        }
    }

    private void updateZsl() {
        if (this.mCameraManager.r() != null) {
            Log.d(TAG, "updateZsl setEnableZsl to true", new Object[0]);
            this.mCameraManager.N().D(true);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        C0779g c0779g = new C0779g();
        c0779g.f1475h = -1;
        bVar.a(c0779g);
        if (this.mZoomMapController != null) {
            bVar.a(new z0());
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

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean checkShutterCondition() {
        if (isBlockSnap() || isIgnoreTouchEvent()) {
            Log.w(TAG, "checkShutterCondition: blockSnap=" + isBlockSnap() + " ignoreTouchEvent=" + isIgnoreTouchEvent(), new Object[0]);
            return false;
        }
        if (l4.C.q()) {
            Log.w(TAG, "checkShutterCondition: low storage", new Object[0]);
            return false;
        }
        if (isIn3OrMoreSatMode()) {
            Optional<U> map = a4.b.impl().map(new C0611q(14));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) a4.b.impl().map(new A3.H(11)).orElse(bool)).booleanValue()) {
                Log.w(TAG, "checkShutterCondition: 3SAT zooming", new Object[0]);
                return false;
            }
        }
        InterfaceC1072h.impl().ifPresent(new i1(7));
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void closeCamera() {
        Log.d(TAG, "closeCamera: E", new Object[0]);
        this.mCameraManager.j(0);
        synchronized (this.mCameraDeviceLock) {
            try {
                if (this.mCameraManager.r() != null) {
                    if (this.mMultiSnapStatus) {
                        this.mCameraManager.r().e();
                        this.mMultiSnapStatus = false;
                    }
                    this.mCameraManager.r().P0(null);
                    this.mCameraManager.r().J0(null);
                    this.mCameraManager.r().b = null;
                    this.mCameraManager.r().D0(null);
                    this.mCameraManager.N().k(false);
                    if (C0998h.p1(this.mCameraManager.getCapabilities())) {
                        this.mCameraManager.N().g(false);
                    }
                    this.m3ALocked = false;
                    this.mCameraManager.F0(false);
                    P5.G gN = this.mCameraManager.N();
                    P5.H h10 = gN.f6521a;
                    if (h10.f6695j1) {
                        h10.f6695j1 = false;
                        gN.c().ifPresent(new P5.A(gN, 3));
                    }
                    P5.G gN2 = this.mCameraManager.N();
                    P5.H h11 = gN2.f6521a;
                    if (h11.f6700k1) {
                        h11.f6700k1 = false;
                        gN2.c().ifPresent(new C1033z(gN2, 4));
                    }
                    this.mCameraManager.N().C(false);
                    this.mCameraManager.N().Y(false);
                    this.mCameraManager.N().O(-1, false);
                    this.mCameraManager.N().s(false);
                    this.mCameraManager.R0(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().l0(false);
            this.mCameraManager.I0().destroy();
        }
        Log.d(TAG, "closeCamera: X", new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 2) {
            updateFilter();
        } else if (i10 == 3) {
            getCameraManager().F(false);
        } else if (i10 == 24) {
            getZoomManager().v2();
        } else if (i10 != 25) {
            switch (i10) {
                case 7:
                    updateJpegQuality();
                    break;
                case 12:
                    setEvValue();
                    break;
                case 14:
                    updateFocusMode();
                    break;
                case 20:
                    updateOIS();
                    break;
                case 22:
                    updateZsl();
                    break;
                case 30:
                    updateSuperResolution();
                    break;
                case 34:
                    updateMfnr();
                    break;
                case 36:
                    updateAiScene();
                    break;
                case 44:
                    updateShotDetermine();
                    break;
                case 55:
                    updateModuleRelated();
                    break;
                case 70:
                    updateASD();
                    break;
                case 79:
                    this.mCameraManager.M();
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
                case 139:
                    updateOpMode();
                    break;
                case 51966:
                    updateSessionParams();
                    break;
                default:
                    return super.consumePreference(i10);
            }
        } else {
            focusCenter();
        }
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public P.f getApertureManager() {
        if (this.mApertureManager == null) {
            this.mApertureManager = new P.c(this);
        }
        return this.mApertureManager;
    }

    @Override // V3.f1
    public /* bridge */ /* synthetic */ boolean getAutoHDRTargetState() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isFakeSatV2Supported", type = 2)
    public Size getBestPictureSize(List<Size> list) {
        C0649x3.g(list, 0, getMaxPictureSize(), this.mModuleIndex, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
        return C0649x3.c(this.mModuleIndex, C0649x3.f426a);
    }

    @Override // com.android.camera.module.J
    public long getCaptureStartTime() {
        return this.mCaptureStartTime;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @JacocoForceIgnore
    public int getMaxPictureSize() {
        return 0;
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

    public O5.k getZoomMapController() {
        return this.mZoomMapController;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    @Override // com.android.camera.module.BaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new Vc.a(16));
        } else if (i10 == 4) {
            checkActivityOrientation();
            if (SystemClock.uptimeMillis() - this.mOnResumeTime < 5000) {
                this.mHandler.sendEmptyMessageDelayed(4, 100L);
            }
        } else if (i10 != 9) {
            if (i10 == 10) {
                onCameraOpenedFail();
            } else if (i10 == 17) {
                this.mHandler.removeMessages(17);
                this.mHandler.removeMessages(3);
                getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.j(15));
                this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
            } else if (i10 == 31) {
                setOrientationParameter();
            } else if (i10 == 53) {
                onShutterButtonClick(this.mModuleStateMgr.t());
            } else if (i10 == 58) {
                V3.B.impl().ifPresent(new C0730u(this, message, 2));
            } else if (i10 == 64) {
                onWaitingFocusFinished();
            } else if (i10 == 50) {
                Log.w(TAG, "Oops, capture timeout later release timeout!", new Object[0]);
                onPictureTakenFinished(false, 0L, 0);
            } else if (i10 != 51) {
                if (i10 == 60) {
                    Log.d(TAG, "fallback timeout", new Object[0]);
                    this.mCameraManager.T0(0);
                    this.mCameraManager.C(false);
                    this.mCameraManager.c(-1);
                    if (this.mCameraManager.w() && this.mCameraManager.D() == 1) {
                        this.mCameraManager.X0(false);
                        this.mHandler.sendEmptyMessage(64);
                    }
                } else {
                    if (i10 != 61) {
                        return super.handleMessage(i10, message);
                    }
                    Log.d(TAG, "wait save finish timeout", new Object[0]);
                    this.mWaitSaveFinish = false;
                }
            }
        }
        return true;
    }

    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isBlockSnap() {
        b.C0201b c0201bA;
        if (Z.a.f().Q()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.I1() && (c0201bA = b.c.f12763a.a()) != null && !c0201bA.i()) {
                Log.i(TAG, "is shoting super night and discard snap", new Object[0]);
                return true;
            }
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.y0() && !MIVICaptureManager.isSnapshotAvailable()) {
            Log.d(TAG, "isBlockSnap: mivi queue is full", new Object[0]);
            return true;
        }
        boolean z10 = this.mCameraManager.D() == 3;
        if (!z10) {
            b.C0201b c0201bA2 = b.c.f12763a.a();
            z10 = c0201bA2 != null && c0201bA2.g();
        }
        if (this.mModuleStateMgr.isPaused() || this.mModuleStateMgr.M() || needKeepCoverView() || this.mMultiSnapStatus || this.mCameraManager.D() == 0 || z10) {
            return true;
        }
        return (this.mCameraManager.r() != null && this.mCameraManager.r().N(this.mMutexModePicker.a())) || isQueueFull() || isInCountDown() || this.mWaitSaveFinish || !isParallelSessionConfigured() || this.mHandler.hasMessages(64);
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        if (this.mCameraManager.D() == 3) {
            return true;
        }
        return this.mModuleStateMgr.isPaused() || this.mModuleStateMgr.M() || needKeepCoverView() || this.mMultiSnapStatus || this.mCameraManager.D() == 0 || (this.mCameraManager.r() != null && this.mCameraManager.r().N(true)) || isQueueFull() || this.mWaitSaveFinish || isInCountDown();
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

    @Override // com.android.camera.module.BaseModule
    public boolean isNeedMute() {
        return Z.a.i().f21938H;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isParallelSessionEnable() {
        boolean z4 = C3593b.f29847h;
        return !C3593b.C0436b.f29857a.y0();
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    public final boolean isPictureUseDualFrontCamera() {
        return this.mCameraManager.r().f6950a == F3.f.T().f() && !C3593b.C0436b.f29857a.e.N1();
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
        return com.android.camera.data.data.o.j0();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isZoomEnabled() {
        boolean z4;
        if (this.mCameraManager.D() == 3 || this.mCameraManager.x0() || this.mCameraManager.r() == null) {
            z4 = false;
        } else {
            z4 = true;
            if (this.mCameraManager.r().N(true) || !this.mCameraManager.i0()) {
            }
        }
        Log.d(TAG, A.O.b("isZoomEnabled: ", z4), new Object[0]);
        return z4;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needFaceDetection() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Bg.l.u(CameraSchedulers.sASDScheduler, new A.Z(this, 16));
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

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        if (this.mTimerBurst.isShooting()) {
            this.mTimerBurst.Qb();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.mCallback.zh().n(this.mSensorStateListener);
        onCameraOpened();
        keepScreenOnAwhile();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // P5.AbstractC0984a.i
    public void onAllHalFrameReceived() {
        if (getCountDownTimes() < 1 && (this.mModuleStateMgr.t() != 160 || !Objects.equals(this.mModuleStateMgr.o(), Global.getContext().getString(R.string.gcb)))) {
            C1439d.f().r();
        }
        onPictureTakenFinished(true, 0L, -1);
    }

    @Override // com.android.camera.module.BaseModule, B3.i
    public void onAsdChanged(@NonNull B3.e eVar) {
        O5.k kVar;
        super.onAsdChanged(eVar);
        if (!(eVar instanceof D3.a) || (kVar = this.mZoomMapController) == null) {
            return;
        }
        kVar.g((D3.a) eVar, ((s4.e) Z.a.g().v(s4.e.class)).b());
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onBroadcastReceived(Context context, Intent intent) {
        if (intent == null || !this.mModuleStateMgr.w()) {
            return;
        }
        if ("android.media.action.VOICE_COMMAND".equals(intent.getAction())) {
            Log.d(TAG, "on Receive voice control broadcast action intent", new Object[0]);
            String strG = C1116f.g(intent);
            this.mBroadcastIntent = intent;
            if (strG.equals("CAPTURE")) {
                if (isBlockSnap()) {
                    Log.w(TAG, "on voice control: block snap", new Object[0]);
                    this.mBroadcastIntent = null;
                    return;
                }
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_action";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new B4.a(this.mModuleIndex));
                iVar.d();
                onShutterButtonClick(this.mModuleStateMgr.t());
                this.mBroadcastIntent = null;
            }
        } else if ("com.android.camera.action.SPEECH_SHUTTER".equals(intent.getAction())) {
            Log.d(TAG, "on Receive speech shutter broadcast action intent", new Object[0]);
            if (isBlockSnap()) {
                Log.w(TAG, "on Speech shutter: block snap", new Object[0]);
                return;
            } else {
                if (((Boolean) InterfaceC1108z0.impl().map(new A.J(15)).orElse(Boolean.FALSE)).booleanValue()) {
                    Log.w(TAG, "on Speech shutter: ingore caz mode changing", new Object[0]);
                    return;
                }
                onShutterButtonClick(110);
            }
        }
        super.onBroadcastReceived(context, intent);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    public void onCameraOpened() {
        initZoomMapControllerIfNeeded();
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f10005y);
        startPreview();
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCapabilityChanged(C0996g c0996g) {
        super.onCapabilityChanged(c0996g);
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().O0(c0996g);
        }
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().f0(c0996g);
        }
    }

    @Override // P5.AbstractC0984a.i
    public void onCaptureCompleted(boolean z4) {
        LogK.i(TAG, "onCaptureCompleted success=" + Boolean.TRUE);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onCaptureProgress(W0 w02, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public void onCaptureShutter(W0 w02) {
        Log.d(TAG, "onCaptureShutter: cameraState = " + this.mCameraManager.D() + ", isParallel = " + this.mEnableParallelSession, new Object[0]);
        onShutter();
    }

    @Override // P5.AbstractC0984a.i
    public P9.o onCaptureStart(P9.o oVar, P5.N n5) {
        this.mCameraManager.r().t1();
        if (isDeparted()) {
            Log.w(TAG, "onCaptureStart: departed", new Object[0]);
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.B1()) {
                oVar.f7741J = true;
            }
            oVar.f7738G = true;
            return oVar;
        }
        oVar.f7800x = this.mServiceStatusListener;
        int i10 = oVar.f7760c;
        W0 w02 = n5.f6805a;
        boolean z7 = w02 != null && w02.f6855a;
        if (!this.mEnabledPreviewThumbnail && (!Z.a.i().E() || oVar.f7733B <= 1)) {
            onShutter();
            com.android.camera.data.data.j.v0(true);
        }
        StringBuilder sb2 = new StringBuilder("onCaptureStart: inputSize = ");
        Size size = n5.b;
        sb2.append(size);
        LogK.i(TAG, sb2.toString());
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.y0() && ((isIn3OrMoreSatMode() || isInMultiSurfaceSatMode()) && (!size.equals(this.mCameraManager.o0()) || C3594c.f29863i))) {
            this.mCameraManager.Y(size);
            updateOutputSize(size);
        }
        Size size2 = this.mOutputPictureSize;
        if (size2 == null) {
            size2 = size;
        }
        LogK.i(TAG, "onCaptureStart: outputSize = " + size2);
        int i11 = this.mOutputPictureFormat;
        boolean zC = C2796a.c(i11);
        LogK.i(TAG, "onCaptureStart: outputFormat = ".concat(zC ? "HEIC" : "JPEG"));
        R2 r2R = com.android.camera.data.data.h.r();
        int i12 = zC ? r2R.b : r2R.f146a;
        LogK.i(TAG, "onCaptureStart: outputQuality = " + i12);
        C0996g capabilities = this.mCameraManager.getCapabilities();
        CameraCharacteristics cameraCharacteristics = capabilities == null ? null : capabilities.d;
        this.mFocalLengths = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        this.mApertures = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_APERTURES);
        Size sizeL = this.mCameraManager.L();
        P9.p pVar = new P9.p();
        pVar.f7806C = "";
        R2 r22 = R2.NORMAL;
        pVar.f7819Q = 87;
        pVar.f7828Z = false;
        pVar.f7830a0 = (byte) 0;
        pVar.f7831b0 = false;
        pVar.f7842i = sizeL;
        pVar.f7844j = size;
        pVar.f7812I = size2;
        pVar.f7813J = i11;
        if (i10 == 1 || i10 == 14 || i10 == 20) {
            pVar.f7846k = new Size(this.mSensorRawImageSize.getWidth(), this.mSensorRawImageSize.getHeight());
        }
        String strB = C1345e.b(Global.getApplication(), this.mLocation);
        boolean zE = C1345e.e(Global.getApplication());
        pVar.f7804A = C0998h.n3(this.mCameraManager.getCapabilities()) && !(C2796a.c(i11) && com.android.camera.data.data.j.X() && C0998h.G0(this.mCameraManager.getCapabilities()));
        pVar.f7828Z = C0998h.Z1(this.mCameraManager.getCapabilities());
        com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
        C1345e.f(C2972a.d(this.mLocation), strB, zE);
        CloudWmAttribute cloudWmAttribute = bVarA != null ? new CloudWmAttribute(bVarA.z(), bVarA.w()) : null;
        if (cloudWmAttribute == null) {
            Log.d(TAG, "onCaptureStart item is null", new Object[0]);
        }
        pVar.f7832c = com.android.camera.data.data.h.n0();
        pVar.e = com.android.camera.data.data.o.s0();
        pVar.f7836f = Z.a.f().i("pref_westcoast_watermark_figure", 1);
        D5.b.a().getClass();
        pVar.f7829a = D5.b.b() && isSupportCloudWm();
        pVar.b = L9.r.a();
        pVar.f7851m0 = cloudWmAttribute;
        D5.b.a().getClass();
        pVar.f7833c0 = D5.b.c();
        pVar.f7834d0 = com.android.camera.data.data.o.G();
        pVar.f7835e0 = Integer.parseInt(com.android.camera.data.data.v.e());
        pVar.f7838g = isFrontMirror();
        pVar.f7840h = C3294f.z();
        pVar.f7852n = P0.d.f6481y;
        pVar.f7854o = P0.d.f6464V;
        pVar.f7855p = P0.d.f6465W;
        pVar.f7856q = P0.d.f6466Y;
        pVar.f7857r = 0;
        pVar.f7858s = 0;
        pVar.f7859t = 0;
        pVar.f7848l = EffectController.q().l();
        pVar.f7850m = EffectController.q().n();
        int i13 = ((C3305a) this.mAppStateMgr).f28147c;
        if (-1 == i13) {
            i13 = 0;
        }
        pVar.f7861v = i13;
        pVar.f7862w = this.mJpegRotation;
        pVar.f7863x = !Xb.I.b(Global.getContext());
        pVar.f7865z = this.mShootOrientation;
        pVar.f7806C = C3012E.d();
        pVar.f7805B = this.mLocation;
        pVar.f7807D = strB;
        pVar.f7808E = zE;
        pVar.f7809F = com.android.camera.data.data.h.Y0() ? E2.x.j() : null;
        pVar.f7810G = this.mCameraManager.x0();
        pVar.f7814K = isPictureUseDualFrontCamera();
        pVar.L = this.mAlgorithmName;
        pVar.f7815M = getPictureInfo();
        pVar.f7816N = "";
        pVar.f7817O = getTiltShiftMode();
        pVar.f7818P = getDeviceWaterMarkParam();
        pVar.f7819Q = i12;
        pVar.f7820R = true;
        pVar.f7822T = this.mMajorItem;
        pVar.f7823U = this.mMinorItem;
        pVar.f7847k0 = C3290b.p(0);
        pVar.f7843i0 = this.mCaptureStartTime;
        pVar.f7853n0 = r9.d.b();
        oVar.f7788r = pVar;
        oVar.f7734C = (z7 || this.mEnabledPreviewThumbnail) ? false : true;
        oVar.f7792t = this.mModuleIndex;
        oVar.f7796v = isWCGOn();
        oVar.f7798w = isWCGOn() ? Jg.i.k() : null;
        oVar.f7737F = this.mCameraManager.getCapabilities() != null && C0998h.y0(this.mCameraManager.getCapabilities()) && C0998h.i(this.mCameraManager.getCapabilities()) == F3.f.T().F();
        oVar.f7735D = false;
        if (c3593b.B1()) {
            oVar.f7741J = true;
        }
        LogK.i(TAG, "onCaptureStart: isParallel = " + this.mEnableParallelSession + ", shotType = " + oVar.f7760c);
        if (this.mEnableParallelSession) {
            beginParallelProcess(oVar);
        }
        return oVar;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // V3.f1
    public /* bridge */ /* synthetic */ void onExtraMenuVisibilityChange(boolean z4) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onFlashReady() {
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    @JacocoForceIgnore
    public void onFocusAreaChanged(int i10, int i11) {
        updateFocusAreaForAF(i10, i11);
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
        String str;
        if (this.mCameraManager.i0() && !isDeparted()) {
            int i10 = focusTask.f15663a;
            if (i10 == 1) {
                Log.v(TAG, String.format(Locale.ENGLISH, "FocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
                if (!this.mCameraManager.I0().G0() && this.mCameraManager.D() != 3) {
                    this.mCameraManager.j(1);
                }
                this.mCameraManager.I0().p0(focusTask);
                this.mCallback.zh().h();
                if (focusTask.d && this.m3ALocked) {
                    this.mCameraManager.L0().ifPresent(new Uc.b(20));
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (focusTask.d) {
                    Log.v(TAG, String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            if (focusTask.d()) {
                this.mAFEndLogTimes = 0;
                str = "onAutoFocusMoving start";
            } else if (this.mAFEndLogTimes == 0) {
                str = "onAutoFocusMoving end. result=" + focusTask.d;
                this.mAFEndLogTimes++;
            } else {
                str = null;
            }
            if (C2797b.b && str != null) {
                Log.v(TAG, str);
            }
            if (this.mCameraManager.D() != 3 || focusTask.f15663a == 3) {
                if (this.m3ALocked) {
                    return;
                }
                this.mCameraManager.I0().p0(focusTask);
            } else if (focusTask.d) {
                this.mCameraManager.I0().p0(focusTask);
            }
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new D1(this, 22));
        super.onInactive();
        O5.k kVar = this.mZoomMapController;
        if (kVar != null) {
            kVar.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        boolean z4 = false;
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (i10 == 24 || i10 == 25) {
            boolean z7 = i10 == 24 || i10 == 88;
            if (keyEvent.getDevice() != null && keyEvent.getDevice().isExternal()) {
                z4 = true;
            }
            if (handleVolumeKeyEvent(z7, true, keyEvent, z4)) {
                return true;
            }
        } else {
            if (i10 == 27 || i10 == 66) {
                if (keyEvent.getRepeatCount() == 0) {
                    performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
                }
                return true;
            }
            if (i10 != 80) {
                if (i10 == 87 || i10 == 88) {
                }
            } else if (keyEvent.getRepeatCount() == 0 && !ignoreFocusKeyEvent(true)) {
                onShutterButtonFocus(true, 1);
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 == 4 && ((Boolean) InterfaceC1072h.impl().map(new C0(12)).orElse(Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onLayoutModeChanged(k3.g gVar, k3.g gVar2) {
        super.onLayoutModeChanged(gVar, gVar2);
        O5.k kVar = this.mZoomMapController;
        if (kVar != null) {
            kVar.c();
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onLongPress(float f10, float f11) {
        int i10 = (int) f10;
        int i11 = (int) f11;
        if (isInTapableRect(i10, i11)) {
            onSingleTapUp(i10, i11, true);
            if (!this.mCameraManager.G() || this.mCameraManager.N().f6521a.f6694j0 == 0) {
                return;
            }
            lockAEAF();
        }
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    @JacocoForceIgnore
    public void onMeteringAreaChanged(int i10, int i11) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || !this.mModuleStateMgr.w()) {
            return;
        }
        Rect rectT0 = getCameraManager().t0();
        Rect rectD = C0998h.d(this.mCameraManager.getCapabilities());
        this.mCallback.zh().i(this.mCameraManager.I0().n0(rectT0, rectD) != null);
        this.mCameraManager.N().e(this.mCameraManager.I0().b0(i10, rectT0, rectD, i11));
        this.mCameraManager.r().q0();
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        K k10;
        if (!this.mModuleStateMgr.g() || ((k10 = this.mCallback) != null && k10.zh().d)) {
            setOrientation(i10, i11);
        }
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) {
        l.b bVar;
        LogK.i(TAG, "onPictureTakenFinished: succeed = " + z4);
        if (z4) {
            L3.l lVarG = L3.l.g();
            lVarG.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedList<l.b> linkedList = new LinkedList();
            synchronized (lVarG.f4738f) {
                try {
                    for (L3.a aVar : lVarG.b.keySet()) {
                        if (aVar != null && (bVar = lVarG.b.get(aVar)) != null && bVar.e) {
                            Trace.endAsyncSection(aVar.name(), 1);
                            bVar.d = jCurrentTimeMillis;
                            bVar.e = false;
                            linkedList.add(bVar);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (l.b bVar2 : linkedList) {
                lVarG.a(bVar2.f4749a, bVar2.a(), new String[0]);
                lVarG.l(bVar2.a(), bVar2.f4749a.name());
            }
            LogP.i("PerformanceManager", "Ignore this stop event, there is no event in start status.");
            InterfaceC1064d.impl().ifPresent(new com.android.camera.features.mode.capture.i(10));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.mCaptureStartTime;
            trackGeneralInfo(false, null, this.mLocation != null, this.mCurrentAiScene, Boolean.valueOf(this.m3ALocked), null, null, Long.valueOf(j10), null);
            String captureType = L3.m.f4751a.toString();
            LinkedHashMap linkedHashMap = D4.i.f1850a;
            kotlin.jvm.internal.l.f(captureType, "captureType");
            D4.i.a(new D4.g(captureType, jCurrentTimeMillis2));
            Log.d(TAG, V1.A.d(jCurrentTimeMillis2, "mCaptureStartTime(from onShutterButtonClick start to jpegCallback finished) = ", "ms"), new Object[0]);
            if (this.mLongPressedAutoFocus) {
                this.mLongPressedAutoFocus = false;
                this.mCameraManager.I0().P0();
            }
            handleSaveFinishIfNeed();
        }
        if (!needKeepCoverView() && !this.mMultiSnapStatus && this.mBlockQuickShot) {
            resetStatusToIdle();
        }
        this.mHandler.removeMessages(50);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3312h
    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public void onPreviewPixelsRead(byte[] bArr, int i10, int i11, De.c cVar, boolean z4) {
        Log.d(TAG, "onPreviewPixelsRead E", new Object[0]);
        C3090f c3090fCf = this.mCallback.Cf();
        De.a aVar = De.a.f1930c;
        getCameraRotation();
        c3090fCf.y(aVar);
        playCameraSound(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
        boolean z7 = this.mCameraManager.x0() && !isFrontMirror();
        synchronized (this.mCameraDeviceLock) {
            try {
                if (this.mModuleStateMgr.w() && isDeviceAndModuleAlive()) {
                    Bitmap bitmapB = r9.e.b(bitmapCreateBitmap, z7, ((C3305a) this.mAppStateMgr).f28147c, com.android.camera.data.data.j.T(), com.android.camera.data.data.v.x(this.mModuleIndex), false);
                    if (bitmapB == null) {
                        Log.w(TAG, "onPreviewPixelsRead: bitmap is null!", new Object[0]);
                        return;
                    }
                    R2 r22 = R2.NORMAL;
                    byte[] bArrF = C1115e.f(87, bitmapB);
                    if (bArrF.length > 0) {
                        Log.w(TAG, "onPreviewPixelsRead: jpegData is null!", new Object[0]);
                        return;
                    }
                    int i12 = this.mOutputPictureFormat;
                    StringBuilder sb2 = new StringBuilder("onPreviewPixelsRead: isParallel = ");
                    sb2.append(this.mEnableParallelSession);
                    sb2.append(", format = ");
                    sb2.append(C2796a.c(i12) ? "HEIC" : "JPEG");
                    sb2.append(", data = ");
                    sb2.append(bArrF);
                    Log.d(TAG, sb2.toString(), new Object[0]);
                    P9.o oVar = new P9.o(this.mCameraManager.N().f6521a.b(), System.currentTimeMillis(), this.mCaptureStartTime, this.mCameraManager.r().f6950a, -1);
                    com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                    C1345e.f(C2972a.d(this.mLocation), C1345e.b(Global.getApplication(), this.mLocation), C1345e.e(Global.getApplication()));
                    CloudWmAttribute cloudWmAttribute = bVarA != null ? new CloudWmAttribute(bVarA.z(), bVarA.w()) : null;
                    if (cloudWmAttribute == null) {
                        Log.d(TAG, "onPreviewPixelsRead item is null", new Object[0]);
                    }
                    oVar.f7734C = this.mEnableParallelSession;
                    oVar.a(0, bArrF);
                    Size size = new Size(i10, i11);
                    Size size2 = new Size(i10, i11);
                    Size size3 = new Size(i10, i11);
                    P9.p pVar = new P9.p();
                    pVar.f7806C = "";
                    pVar.f7819Q = 87;
                    pVar.f7828Z = false;
                    pVar.f7830a0 = (byte) 0;
                    pVar.f7831b0 = false;
                    pVar.f7842i = size;
                    pVar.f7844j = size2;
                    pVar.f7812I = size3;
                    pVar.f7813J = i12;
                    pVar.f7861v = ((C3305a) this.mAppStateMgr).f28147c;
                    D5.b.a().getClass();
                    pVar.f7829a = D5.b.b() && isSupportCloudWm();
                    pVar.b = L9.r.a();
                    pVar.f7851m0 = cloudWmAttribute;
                    pVar.f7860u = ((C3305a) this.mAppStateMgr).f28147c;
                    pVar.f7853n0 = r9.d.b();
                    pVar.f7847k0 = C3290b.p(0);
                    oVar.f7788r = pVar;
                    oVar.l(EffectController.q().c());
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.B1()) {
                        oVar.f7741J = true;
                    }
                    this.mCallback.L2().p(oVar, null, null, null, null);
                    Log.d(TAG, "onPreviewPixelsRead X", new Object[0]);
                    return;
                }
                Log.d(TAG, "onPreviewPixelsRead: module is dead", new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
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
        Log.d(TAG, "onPreviewSessionSuccess: " + Thread.currentThread().getName() + " " + this, new Object[0]);
        if (cameraCaptureSession == null || !this.mModuleStateMgr.w()) {
            Log.d(TAG, A.S.g(1, new StringBuilder("onPreviewSessionSuccess null session or module not alive.")), new Object[0]);
            return;
        }
        if (!needKeepCoverView()) {
            this.mHandler.sendEmptyMessage(9);
        }
        if (this.mEnableParallelSession) {
            n.e.f7730a.b.post(new RunnableC0532a0(this, 18));
        }
        previewWhenSessionSuccess();
        if (this.mCallback.Zb().c()) {
            if (this.mCallback.Zb().o()) {
                getActivityOpt().ifPresent(new V1.p(14));
                return;
            }
            getActivityOpt().ifPresent(new P.a(24));
            if (this.mCallback.d1()) {
                return;
            }
            this.mHandler.sendEmptyMessageDelayed(53, 1000L);
            this.mCallback.v2();
        }
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewDoneClicked() {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        if (i10 == 110) {
            getActivityOpt().ifPresent(new V1.x(16));
            c1.impl().ifPresent(new C1527n(5));
        }
        Optional<V3.a1> optionalImpl = V3.a1.impl();
        if (!optionalImpl.isPresent() || optionalImpl.get().Z9(i10)) {
            return false;
        }
        c1.impl().ifPresent(new K0(new v9.g(), 16));
        if (!checkShutterCondition()) {
            return false;
        }
        this.mCameraManager.r().f6959m = false;
        this.mModuleStateMgr.q(i10);
        LogU.i(TAG, "onShutterButtonClick " + this.mCameraManager.D());
        this.mCameraManager.I0().K0();
        this.mCameraManager.I0().E0(2);
        if (!this.mCameraManager.I0().G0()) {
            return true;
        }
        enableCameraControls(false);
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonLongClick() {
        if (isDoingAction()) {
            Log.d(TAG, "onShutterButtonLongClick: doing action", new Object[0]);
            return false;
        }
        if (this.mCameraManager.k() == 0 || !shouldCheckSatFallbackState()) {
            this.mCallback.U7();
            return false;
        }
        Log.d(TAG, "onShutterButtonLongClick: sat fallback", new Object[0]);
        return false;
    }

    @Override // V3.InterfaceC1088p
    public void onShutterButtonLongClickCancel(boolean z4) {
        if (z4) {
            onShutterButtonClick(10);
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        Log.v(TAG, "onSingleTapUp mPaused: " + this.mModuleStateMgr.isPaused() + "; mCamera2Device: " + this.mCameraManager.r() + "; isInCountDown: " + isInCountDown() + "; getCameraState: " + this.mCameraManager.D() + "; mMultiSnapStatus: " + this.mMultiSnapStatus + "; SuperMoonModule: " + this);
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z() || !this.mCameraManager.r().X() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || isInCountDown() || this.mMultiSnapStatus || !this.mCameraManager.i0() || handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        tryRemoveCountDownMessage();
        if (this.mCameraManager.a() || this.mCameraManager.e0()) {
            InterfaceC1087o0.impl().ifPresent(new a2.i(13));
            Point point = new Point(i10, i11);
            mapTapCoordinate(point);
            unlockAEAF();
            this.mCameraManager.j(2);
            handlePreviewTouchEvent(z4, point);
            if (this.mCameraManager.a() || !this.mCameraManager.e0()) {
                return;
            }
            this.mCallback.zh().h();
        }
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3312h
    public void onSurfaceTextureUpdated(Q0.b bVar) {
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().h0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onThumbnailClicked(View view) {
        if (this.mWaitSaveFinish) {
            Log.d(TAG, "onThumbnailClicked: CannotGotoGallery...mWaitSaveFinish", new Object[0]);
            return;
        }
        if (!this.mEnableParallelSession) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.y0()) {
                if (isCannotGotoGallery()) {
                    Log.d(TAG, "onThumbnailClicked: CannotGotoGallery...", new Object[0]);
                    return;
                }
            } else if (isDoingAction()) {
                Log.d(TAG, "onThumbnailClicked: DoingAction..", new Object[0]);
                return;
            }
        }
        gotoGallery(false);
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    @JacocoForceIgnore
    public boolean onWaitingFocusFinished() {
        if (isBlockSnap() || !this.mModuleStateMgr.w()) {
            return false;
        }
        if (this.mCameraManager.k() == 0 || !shouldCheckSatFallbackState()) {
            this.mCameraManager.X0(false);
            startNormalCapture(this.mModuleStateMgr.t());
        } else {
            this.mCameraManager.X0(true);
            Log.w(TAG, "capture check: sat fallback", new Object[0]);
        }
        return true;
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
        Log.v(TAG, "pausePreview");
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().j0();
        }
        this.mCameraManager.j(0);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.D() == 0 || isModeEditing()) {
            return;
        }
        if (!isDoingAction()) {
            restoreBottom();
        }
        if (keyEvent.getRepeatCount() != 0) {
            if (isInCountDown() || !z4 || this.mVolumeLongPress) {
                return;
            }
            boolean zOnShutterButtonLongClick = onShutterButtonLongClick();
            this.mVolumeLongPress = zOnShutterButtonLongClick;
            if (zOnShutterButtonLongClick || !this.mLongPressedAutoFocus) {
                return;
            }
            this.mVolumeLongPress = true;
            return;
        }
        if (!z4) {
            onShutterButtonFocus(false, 0);
            if (this.mVolumeLongPress) {
                this.mVolumeLongPress = false;
                onShutterButtonLongClickCancel(false);
                return;
            }
            return;
        }
        onShutterButtonFocus(true, 1);
        if (str.equals(Global.getContext().getString(R.string.gcb))) {
            this.mTimerBurst.xd(2, 160);
        } else {
            trackKeyShutterEvent(keyEvent, false, i10);
            onShutterButtonClick(i10);
        }
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(f1.class, this);
        getModuleCallback().H4().d(V3.B.class, InterfaceC1098u0.class, F0.class, O0.class, InterfaceC1060b.class);
        this.mTimerBurst.registerProtocol();
    }

    public void resetStatusToIdle() {
        Log.d(TAG, "reset Status to Idle", new Object[0]);
        this.mCameraManager.j(1);
        enableCameraControls(true);
        this.mBlockQuickShot = false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void resumePreview() {
        Log.v(TAG, "resumePreview");
        previewWhenSessionSuccess();
        this.mBlockQuickShot = !Jg.i.s();
    }

    public void setCurrentAiScene(int i10) {
        this.mCurrentAiScene = i10;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4 && C0624s3.c()) {
            C0624s3.a().d(1, 0, 4, 7, 9, 2, 3);
        }
        if (z4 && this.mCameraManager.r() != null) {
            this.mCameraManager.r().m0();
        }
        if (z4 && com.android.camera.data.data.o.D()) {
            this.mHandler.post(new RunnableC0621s0(this, 19));
        }
    }

    public void startPreview() {
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().D0(this);
            this.mCameraManager.r().J0(this);
            Log.d(TAG, "startPreview: set PictureSize with " + this.mCameraManager.o0(), new Object[0]);
            this.mCameraManager.r().O0(this.mCameraManager.o0());
            this.mCameraManager.r().M0(this.mOutputPictureFormat);
            StringBuilder sbJ = A.N.j(TAG, "startPreview: set PictureFormat to ".concat(C2796a.c(this.mOutputPictureFormat) ? "HEIC" : "JPEG"), new Object[0], "startPreview: surfaceTexture = ");
            sbJ.append(this.mCallback.getSurfaceTexture());
            Log.d(TAG, sbJ.toString(), new Object[0]);
            Surface surfaceA = this.mCallback.getSurfaceTexture().a();
            this.mModuleStateMgr.n(this.mCallback.h0());
            O5.k kVar = this.mZoomMapController;
            this.mCameraManager.r().d1(surfaceA, 0, kVar != null ? kVar.a() : null, this.mOperatingMode, this.mEnableParallelSession, this);
            P5.G gN = this.mCameraManager.N();
            P5.H h10 = gN.f6521a;
            if (!h10.f6700k1) {
                h10.f6700k1 = true;
                gN.c().ifPresent(new C1033z(gN, 4));
            }
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void startTimerCapture(int i10) {
        K k10;
        if (!this.mModuleStateMgr.w() || (k10 = this.mCallback) == null || k10.isActivityPaused()) {
            return;
        }
        onShutterButtonFocus(true, 3);
        startNormalCapture(this.mModuleStateMgr.t());
        onShutterButtonFocus(false, 0);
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
    public void tryRemoveCountDownMessage() {
        this.mTimerBurst.F7();
        this.mTimerBurst.tryRemoveCountDownMessage();
        if (((l0) Z.a.i().v(l0.class)).i() || 163 == this.mModuleIndex) {
            c1.impl().ifPresent(new a2.e(15));
        }
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        Log.d(TAG, "unRegisterProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(f1.class, this);
        this.mCallback.H4().c();
        this.mTimerBurst.unRegisterProtocol();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    public void updateJpegQuality() {
        this.mCameraManager.N().M(com.android.camera.data.data.h.r().f146a);
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getZoomManager()LL5/a; */
    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public M5.g getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.B(this);
        }
        return (M5.g) this.mZoomManager;
    }
}
