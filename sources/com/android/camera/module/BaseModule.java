package com.android.camera.module;

import A.B2;
import A.C0534a2;
import A.C0546d;
import A.C0559f2;
import A.C0561g;
import A.C0569h2;
import A.C0577j0;
import A.C0580j3;
import A.C0585k3;
import A.C0589l2;
import A.C0590l3;
import A.C0594m2;
import A.C0598n1;
import A.C0611q;
import A.C0620s;
import A.C0624s3;
import A.C0627t1;
import A.C0629t3;
import A.C0644w3;
import A.D1;
import A.E1;
import A.G2;
import A.J2;
import A.M2;
import A.N2;
import A.O1;
import A.P0;
import A.RunnableC0553e1;
import A.RunnableC0567h0;
import A.RunnableC0616r0;
import A.RunnableC0643w2;
import A.T3;
import A.X0;
import A3.C0676e;
import A3.C0712n1;
import A3.C0714o0;
import A3.C0737w0;
import A3.C0741x1;
import A3.C0745z;
import A3.H0;
import C3.C0785m;
import C3.C0788p;
import C3.C0789q;
import C3.C0790s;
import C3.C0791t;
import C3.C0792u;
import C3.C0794w;
import C3.H;
import C3.i0;
import E4.a;
import F3.r;
import Ge.a;
import Ib.i;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.C1004k;
import P5.C1012o;
import P5.C1019s;
import P5.C1023u;
import P5.C1025v;
import Q1.f;
import S3.g;
import V3.D0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1072h;
import V3.InterfaceC1073h0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1104x0;
import V3.R0;
import V3.a1;
import V3.c1;
import V3.i1;
import V3.j1;
import Xb.C1113c;
import Xb.C1115e;
import Xb.C1116f;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.location.Location;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.WorkerThread;
import androidx.core.math.MathUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleRegistry;
import b0.B0;
import b0.C1287a0;
import b0.C1289b0;
import b0.C1296f;
import b0.C1311m0;
import b0.C1335z;
import b0.E0;
import b0.W0;
import b1.InterfaceC1337a;
import c0.C1409a;
import c4.C1424a;
import ca.HandlerThreadC1434a;
import cc.C1439d;
import com.android.camera.BatteryDetector;
import com.android.camera.ThermalDetector;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.log.LogUtil;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera.ui.InterfaceC1588t;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.renderengine.log.LogRE;
import d5.C2197a;
import d6.C2217j;
import defpackage.C0491;
import ea.C2265a;
import f0.C2290C;
import f0.C2308j;
import f0.C2320w;
import f0.n0;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Function;
import lb.InterfaceC2898a;
import miuix.appcompat.app.AlertDialog;
import o5.C3090f;
import q3.b;
import s0.C3290b;
import s0.C3294f;
import s3.C3305a;
import s3.C3309e;
import s3.InterfaceC3306b;
import s3.InterfaceC3310f;
import s3.InterfaceC3311g;
import s3.InterfaceC3312h;
import s3.InterfaceC3313i;
import s3.InterfaceC3314j;
import t3.C3364a;
import w3.C3581a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseModule implements B3.i, R0, J, InterfaceC3313i, InterfaceC3312h, r.b, InterfaceC1588t, AbstractC0984a.c, AbstractC0984a.d, V3.I, LifecycleOwner, InterfaceC1073h0, i0.a {
    public static final long CAPTURE_DURATION_THRESHOLD = 12000;
    protected static final boolean DEBUG = LogUtil.isDebugOsBuild();
    protected static final int MANUALLY_FOCUS_DISTANCE_GEAR = 10;
    private static final int SCREEN_DELAY = 60000;
    private static final int SCREEN_DELAY_KEYGUARD = 30000;
    protected static final int SCREEN_ORIENTATION_LANDSCAPE = 0;
    private static final int SECOND_SCREEN_SCREEN_DELAY = 110000;
    private static final String TAG = "BaseModule";
    private static final String TASK_ID_UPDATE_FACE_VIEW = "update_face_view";
    protected P.f mApertureManager;
    protected InterfaceC3306b mAppStateMgr;
    protected B3.b mAsdInterceptorChain;
    protected AudioManager mAudioManager;
    protected Intent mBroadcastIntent;
    protected K mCallback;
    protected Q.a mCameraApp;
    protected InterfaceC3314j mCameraManager;
    protected T3.a mCameraSetting;
    private AlertDialog mDialog;
    protected long mDoubleTapedTime;
    protected P.g mExposureModeManager;
    private boolean mFirstFrameArrived;
    protected InterfaceC3311g mFlashAsdManager;
    public boolean mInStartingFocusRecording;
    private Disposable mInitSaliencyCheckerDisposable;
    private boolean mIsSendFaceViewRect;
    private int mMessageId;
    protected c1.m mModuleDevice;
    protected int mModuleIndex;
    protected InterfaceC3310f mModuleStateMgr;
    protected C0629t3 mMutexModePicker;
    protected int mOperatingMode;
    protected a1 mTimerBurst;
    private int mTitleId;
    private Disposable mUpdateWorkThreadDisposable;
    private ObservableEmitter<int[]> mUpdateWorkThreadEmitter;
    protected L5.a mZoomManager;

    @NonNull
    protected final Handler mHandler = new Handler(Looper.getMainLooper(), new d(this));
    protected final C2197a mTrackInfo = new C2197a();
    private final LifecycleRegistry mLifecycleRegistry = new LifecycleRegistry(this);
    protected final Xb.A mPendingTasks = new Xb.A();
    private volatile boolean isNeedResetScreenOn = false;
    private final AudioManager.OnModeChangedListener mModeChangedListener = new AudioManager.OnModeChangedListener() { // from class: com.android.camera.module.l
        @Override // android.media.AudioManager.OnModeChangedListener
        public final void onModeChanged(int i10) {
            this.f15662a.lambda$new$17(i10);
        }
    };
    private final b.a mLocationReceivedListener = new c();

    public class a implements C0629t3.a {
        @Override // A.C0629t3.a
        @JacocoForceIgnore
        public final void a(int i10) {
        }

        @Override // A.C0629t3.a
        @JacocoForceIgnore
        public final void b(int i10) {
        }
    }

    public class b implements Function<Integer, Ge.a> {
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.function.Function
        public final Ge.a apply(Integer num) {
            a.j colorSpaceDescription = BaseModule.this.getColorSpaceDescription();
            Log.d(BaseModule.TAG, "DataSpaceTranslator: " + num + " -> " + colorSpaceDescription, new Object[0]);
            return colorSpaceDescription.f3103a;
        }
    }

    public class c implements b.a {
        public c() {
        }

        @Override // q3.b.a
        public final void a() {
            Location locationC = q3.b.j().f27599a.c();
            if (locationC != null) {
                BaseModule.this.setSunriseSunsetTimestampByCurrentLocation(locationC, true);
            }
        }

        @Override // q3.b.a
        public final void b(Location location) {
            BaseModule.this.setSunriseSunsetTimestampByCurrentLocation(location, true);
        }
    }

    public static class d implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<BaseModule> f15567a;

        public d(BaseModule baseModule) {
            this.f15567a = new WeakReference<>(baseModule);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NonNull Message message) {
            BaseModule baseModule = this.f15567a.get();
            if (baseModule == null) {
                return false;
            }
            if (baseModule.isCreated() && baseModule.getModuleCallback() != null) {
                return baseModule.handleMessage(message.what, message);
            }
            baseModule.mHandler.removeCallbacksAndMessages(null);
            return false;
        }
    }

    public BaseModule() {
        S3.g gVar = g.a.f8386a;
        this.mCameraApp = (Q.a) gVar.c(Q.a.class);
        this.mCameraSetting = (T3.a) gVar.c(T3.a.class);
        this.mTimerBurst = createTimeBurst();
        this.mModuleStateMgr = createModuleStateManager();
        this.mCameraManager = createCameraManager();
        this.mAppStateMgr = new C3305a();
        this.mFlashAsdManager = createFlashAsdManager();
    }

    private void checkScreenOrientation(int i10) {
        int iSupportScreenOrientation;
        int requestedOrientation;
        FragmentActivity activity = getActivity();
        if (!C3294f.z() || activity == null || (iSupportScreenOrientation = supportScreenOrientation(i10)) == (requestedOrientation = activity.getRequestedOrientation())) {
            return;
        }
        Log.d(TAG, A.X.g(iSupportScreenOrientation, requestedOrientation, "changeScreenOrientation r(", "),c(", ")"), new Object[0]);
        activity.setRequestedOrientation(iSupportScreenOrientation);
    }

    private void configFaceDetection() {
        boolean zNeedFaceDetection = needFaceDetection();
        InterfaceC1087o0.impl().ifPresent(new C0745z(this, 13));
        if (zNeedFaceDetection) {
            if (getModuleState().r()) {
                return;
            }
            startFaceDetection();
        } else if (getModuleState().r()) {
            stopFaceDetection(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createUpdateEmitter(ObservableEmitter<int[]> observableEmitter) {
        this.mUpdateWorkThreadEmitter = observableEmitter.serialize();
    }

    private H.a genFaceDetectionParams() {
        boolean z4 = ((C2320w) Z.a.i().v(C2320w.class)).b;
        H.a aVar = new H.a();
        aVar.f1346a = Z.a.f().K();
        aVar.b = (!Z.a.f().f21564i.g() || z4 || getActualCameraId() == F3.f.T().A()) ? false : true;
        aVar.f1347c = z4;
        return aVar;
    }

    private int getInitOrientation() {
        return C3294f.k(C3294f.g(C3294f.z() ? ((WindowManager) Global.getContext().getSystemService(WindowManager.class)).getDefaultDisplay().getRotation() : 0));
    }

    private boolean isInTapableBackRect(int i10, int i11) {
        Rect rectC = this.mModuleStateMgr.c();
        if (rectC == null) {
            return false;
        }
        return Eg.V.f(rectC, judgeTapableRectByUiStyle()).contains(i10, i11);
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    private boolean isTrackFocusOn() {
        return com.android.camera.data.data.o.k0(this.mModuleIndex) && this.mCameraManager.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configFaceDetection$32(InterfaceC1087o0 interfaceC1087o0) {
        interfaceC1087o0.De(needSkipDrawFace());
        interfaceC1087o0.h6(needPinFace());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$enterAutoHibernation$22() {
        if (this.mCallback != null) {
            Log.d(TAG, "enterAutoHibernation", new Object[0]);
            ((C3305a) this.mAppStateMgr).f28148f = true;
            this.mCallback.G(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$exitAutoHibernation$23(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof InterfaceC1337a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.fragment.app.FragmentActivity */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC1337a lambda$exitAutoHibernation$24(FragmentActivity fragmentActivity) {
        return (InterfaceC1337a) fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$exitAutoHibernation$25() {
        getActivityOpt().filter(new C0546d(3)).map(new C0737w0(18)).ifPresent(new V1.v(18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$exitAutoHibernation$26() {
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            boolean z4 = C3593b.f29847h;
            c1VarA.alertAutoHibernationDescTip("auto_hibernation_desc", 8, C3593b.C0436b.f29857a.e.u1() ? t9.c.auto_hibernation_enter_tip_v2 : t9.c.auto_hibernation_enter_tip, 5000L);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.android.camera.module.K */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Activity lambda$getDisplayRotation$12(K k10) {
        return (Activity) k10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$init$2() {
        boolean z4 = BatteryDetector.f12065j;
        BatteryDetector.a.f12072a.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$3() {
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$17(int i10) {
        if (2 == i10 && isRecording()) {
            Log.d(TAG, "OnModeChangedListener-MODE_IN_CALL", new Object[0]);
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC1543f(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$20(InterfaceC1087o0 interfaceC1087o0) {
        interfaceC1087o0.T0(getFocusMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$21(int i10, int i11) {
        this.mCameraManager.I0().c0(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onCameraOpenedFail$14(K k10) {
        return Boolean.valueOf(!k10.isActivityPaused());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDoubleTapStartTrackFocus$13(Rect rect, AbstractC0984a abstractC0984a) {
        this.mCameraManager.I0().s0(abstractC0984a.h1(this.mModuleIndex, rect), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onKeyDown$7(int i10, KeyEvent keyEvent, InterfaceC1104x0 interfaceC1104x0) {
        return Boolean.valueOf(interfaceC1104x0.onKeyDown(i10, keyEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPreviewMetaDataUpdate$15(WeakReference weakReference) {
        K k10 = (K) weakReference.get();
        if (k10 == null) {
            return;
        }
        M2.g(TAG, "onFrameAvailable first frame arrived.");
        k10.T(1);
        k10.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPreviewPixelsRead$10(int i10, int i11, byte[] bArr, De.c cVar) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || !this.mModuleStateMgr.w()) {
            Log.e(TAG, "onPreviewPixelsRead: isAlive false", new Object[0]);
            return;
        }
        F3.s sVarI0 = this.mCameraManager.I0();
        if (sVarI0 == null) {
            Log.e(TAG, "onPreviewPixelsRead: null focusManager", new Object[0]);
            return;
        }
        sVarI0.c0(i10, i11);
        if (sVarI0.D0() == null || sVarI0.D0().length != bArr.length) {
            sVarI0.R0(new byte[bArr.length]);
        }
        System.arraycopy(bArr, 0, sVarI0.D0(), 0, bArr.length);
        if (cVar == De.c.f1939c) {
            getCameraManager().F(true);
        } else {
            InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
            if (interfaceC1087o0A != null) {
                updateFocusAreaForAF(interfaceC1087o0A.M3(), interfaceC1087o0A.l3());
            }
        }
        if (r9.e.f27882g && r9.e.i()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr, 0, i10 * i11 * 4));
            Locale locale = Locale.ENGLISH;
            String str = r9.e.f27879a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("/SaliencyCheck_");
            sb2.append(jCurrentTimeMillis);
            sb2.append("_");
            String strK = C0644w3.k(sb2, i10, "x", i11, FUMediaConstants.IMAGE_FORMAT_JPG);
            C1115e.j(bitmapCreateBitmap, strK);
            Log.d(TAG, "onPreviewPixelsRead dump: ".concat(strK), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onSATMasterIdChanged$38(int i10, C2308j c2308j, j1 j1Var) {
        if (!j1Var.isShowing() || i10 == c2308j.f21883r) {
            return;
        }
        c2308j.m(i10);
        j1Var.refreshTopMenu();
        j1Var.dismiss(2, 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$parseKeyCameraTriggerMode$8(KeyEvent keyEvent, V3.J j10) {
        return Integer.valueOf(j10.df(keyEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$4() {
        if (this.mLifecycleRegistry.getState() != Lifecycle.State.INITIALIZED) {
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameAvailable$0(InterfaceC1087o0 interfaceC1087o0) {
        interfaceC1087o0.mg(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameAvailable$1() {
        InterfaceC1087o0.impl().ifPresent(new C1544g(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfirmMessage$19(int i10, int i11, FragmentActivity fragmentActivity) {
        this.mDialog = Xb.p.b(getActivity(), Global.getApplication().getString(i10), Global.getApplication().getString(i11), Global.getApplication().getString(R.string.ok), null, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFaceDetection$34() throws Exception {
        updateFaceView(true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopFaceDetection$36(boolean z4) throws Exception {
        updateFaceView(false, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateFaceView$37(boolean z4, boolean z7, boolean z10, InterfaceC1087o0 interfaceC1087o0) {
        if (!z4) {
            interfaceC1087o0.y4(-1, false, z10, z7, false);
        } else {
            if (!getModuleState().D() || 1 == this.mCameraManager.N().f6521a.f6694j0) {
                return;
            }
            interfaceC1087o0.y4(this.mCameraManager.l(), true, true, z7, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateFocusDistance$31(AbstractC0984a abstractC0984a) {
        Float fT = abstractC0984a.t();
        if (fT != null) {
            this.mCameraManager.d0(fT.floatValue());
        }
    }

    private void setCameraDevice(AbstractC0984a abstractC0984a) {
        this.mCameraManager.R0(abstractC0984a);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        C0996g capabilities = interfaceC3314j.getCapabilities();
        interfaceC3314j.Q0(capabilities != null && capabilities.y() > 1.0f);
        if (abstractC0984a.R() || !Z.a.f().O()) {
            return;
        }
        Z.a.g().f20616s.put(getModuleIndex(), Integer.valueOf(abstractC0984a.f6950a));
    }

    private void setIgnoreTouchEvent(boolean z4) {
        this.mModuleStateMgr.C(z4);
    }

    private void setModuleCallback(K k10) {
        this.mCallback = k10;
        StringBuilder sb2 = new StringBuilder("setModuleCallback, callback: ");
        sb2.append(k10);
        sb2.append(", ");
        Log.d(TAG, A.S.g(3, sb2), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean shouldApplyUltraWideLDC() {
        boolean zX3;
        boolean z4;
        boolean z7;
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.W1() && !com.android.camera.data.data.o.n0()) {
            int i10 = this.mModuleIndex;
            if (!c3593b.e.W1()) {
                if (Z.a.f().I()) {
                    zX3 = c3593b.e.H4();
                    if (i10 != 163 && i10 != 167) {
                        if (i10 != 173) {
                            if (i10 != 175) {
                                if (i10 != 186) {
                                }
                            } else if (zX3 && P5.O.g()) {
                                zX3 = true;
                            }
                            zX3 = false;
                        } else if (!com.android.camera.data.data.m.h(i10) || !zX3) {
                            zX3 = false;
                        }
                    }
                    if (!zX3) {
                        return false;
                    }
                } else {
                    zX3 = c3593b.e.x3();
                    if (i10 != 163) {
                        if (i10 == 171) {
                            F3.f fVarT = F3.f.T();
                            synchronized (fVarT) {
                                C0996g c0996gP = fVarT.P();
                                if (c0996gP != null) {
                                    z4 = c0996gP.e == fVarT.p();
                                }
                            }
                            if (!z4) {
                                c3593b.e.getClass();
                            } else if (zX3) {
                            }
                        } else if (i10 != 173) {
                            if (i10 == 205) {
                                c3593b.e.getClass();
                            }
                            zX3 = false;
                        } else {
                            z7 = com.android.camera.data.data.m.h(i10) && zX3;
                        }
                        zX3 = z7;
                    }
                    if (!zX3) {
                    }
                }
            }
        }
        if (com.android.camera.data.data.h.A0(this.mModuleIndex) && !c3593b.e.R6() && !c3593b.J1()) {
            return true;
        }
        if ((this.mCameraManager.x0() && c3593b.e.y3()) || this.mCameraManager.r().f6950a == F3.f.T().A() || this.mCameraManager.b()) {
            return com.android.camera.data.data.o.n0();
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    private void showAutoHibernationFragment() {
        this.mCameraApp.me(this);
    }

    private void startFaceDetection() {
        getModuleState().H(true);
        if (getModuleState().D() || !getModuleState().w() || this.mCameraManager.Z() <= 0 || this.mCameraManager.r() == null) {
            return;
        }
        this.mCameraManager.N().f0();
        getModuleState().I(true);
        InterfaceC1087o0.impl().ifPresent(new V1.x(17));
        Xb.A a10 = this.mPendingTasks;
        C1424a c1424a = new C1424a(this, 1);
        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
        a10.getClass();
        kotlin.jvm.internal.l.f(scheduler, "scheduler");
        a10.d(TASK_ID_UPDATE_FACE_VIEW, c1424a, scheduler, 0L);
    }

    private boolean surfaceTextureValid() {
        return this.mCallback.Cf() != null && this.mCallback.Cf().f27132p.f1155q.c();
    }

    private void updateFaceView(final boolean z4, final boolean z7) {
        final boolean zX0 = this.mCameraManager.x0();
        InterfaceC1087o0.impl().ifPresent(new Consumer() { // from class: com.android.camera.module.m
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                boolean z10 = z4;
                boolean z11 = zX0;
                this.f15668a.lambda$updateFaceView$37(z10, z11, z7, (InterfaceC1087o0) obj);
            }
        });
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    private void updateFrontSoftLightStyle(String str) {
        if (C0998h.T1()) {
            f0.f0 f0Var = (f0.f0) Z.a.i().v(f0.f0.class);
            this.mCameraManager.r().H0(Objects.equals(str, "107") ? f0Var.getComponentValue(160) : "-1", f0Var.h());
        } else if (Objects.equals(str, "107")) {
            com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.a().v(C1287a0.class);
            if (cVar.getItems() == null || cVar.getItems().size() == 0) {
                return;
            }
            this.mCameraManager.r().F0(Integer.valueOf(Integer.parseInt(cVar.getComponentValue(this.mModuleIndex))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateParameters(int[] iArr) {
        boolean z4;
        int[] iArr2;
        LogC.v(TAG, "updateParameters: " + Arrays.toString(iArr) + ", " + this, new Object[0]);
        Disposable disposable = this.mUpdateWorkThreadDisposable;
        if (disposable == null || disposable.isDisposed()) {
            Log.e(TAG, "updateParameters: mUpdateWorkThreadDisposable isDisposed. " + this + " " + disposable, new Object[0]);
            return;
        }
        if (isDeviceAndModuleAlive()) {
            Log.d(TAG, "updateParameters: begin to consumePreference..", new Object[0]);
            L3.l lVarG = L3.l.g();
            synchronized (lVarG.e) {
                z4 = lVarG.d;
            }
            if (z4) {
                L3.l.g().m("5.2:applyPreviewSettings");
            }
            for (int i10 : iArr) {
                consumePreference(i10);
            }
            if (z4) {
                L3.l.g().c("5.2:applyPreviewSettings");
            }
            if (!this.mModuleStateMgr.w() || !surfaceTextureValid() || isRepeatingRequestInProgress()) {
                Log.d(TAG, "updateParameters: skip resumePreview on accept. isAlive = " + this.mModuleStateMgr.w() + " isRequestInProgress = " + isRepeatingRequestInProgress(), new Object[0]);
                return;
            }
            if (z4) {
                L3.l.g().c("5:captureSessionReady2startPreview");
                L3.l.g().m("6:[HAL]startPreview2firstFrame");
                K k10 = this.mCallback;
                if (k10 != null && k10.Cf() != null && (iArr2 = this.mCallback.Cf().f27132p.f1139R) != null) {
                    boolean z7 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.q2()) {
                        P9.c.b().a(LongExposureModule.NEXT_UPDATE_DELAY, Process.myPid(), CameraSchedulers.CAMERA_SETUP_TID, ca.d.d().b.getThreadId(), iArr2[0], iArr2[1]);
                    }
                }
            }
            int iQ0 = this.mCameraManager.r().q0();
            if (shouldCheckSatFallbackState()) {
                for (int i11 : iArr) {
                    if (24 == i11) {
                        if (this.mCameraManager.K0() || (Math.abs(this.mCameraManager.K() - this.mCameraManager.N().f6521a.f6658b0) > 0.001f && maySwitchCameraLens(this.mCameraManager.K(), this.mCameraManager.N().f6521a.f6658b0))) {
                            InterfaceC3314j interfaceC3314j = this.mCameraManager;
                            interfaceC3314j.b0(interfaceC3314j.N().f6521a.f6658b0);
                            this.mCameraManager.T0(1);
                            this.mCameraManager.C(false);
                            this.mCameraManager.c(iQ0);
                            this.mHandler.removeMessages(60);
                            this.mHandler.sendEmptyMessageDelayed(60, 2500L);
                            Log.d(TAG, "updateParameters: lastFallbackRequestId = " + this.mCameraManager.S0(), new Object[0]);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // com.android.camera.module.J
    public void abandonModuleCallback() {
        setModuleCallback(null);
    }

    @CallSuper
    public void appendModuleExternalASD(B3.b bVar) {
        bVar.a(new C3.H(genFaceDetectionCallback(), genFaceDetectionParams()));
        bVar.a(new C3.c0());
        bVar.a(new C0792u());
        C3.h0 h0Var = new C3.h0();
        h0Var.f1494j = -1;
        h0Var.f1495k = false;
        bVar.a(h0Var);
        if (C0998h.r3(getCameraCapabilities())) {
            bVar.a(new C0789q());
        }
        bVar.a(new i0(this));
        bVar.a(new C0791t());
        bVar.a(new C0794w(ThermalDetector.b.f12739a));
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.A0();
        if (Z.a.f().O() && ((C2308j) Z.a.i().v(C2308j.class)).f21858e0) {
            C0785m.a aVar = (C0785m.a) this.mApertureManager;
            C0785m c0785m = new C0785m();
            c0785m.f1531i = Float.valueOf(0.0f);
            c0785m.f1532j = false;
            c0785m.f1534l = new WeakReference<>(aVar);
            C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
            if (c1311m0.f21860f0) {
                c0785m.f1535m = c1311m0;
            } else {
                c0785m.f1535m = (C2308j) Z.a.i().v(C2308j.class);
            }
            c0785m.f1536n = X.a.e;
            boolean z4 = C3593b.f29847h;
            int iA = c3593b.e.A();
            if (iA == 1) {
                c0785m.f1536n = C0594m2.g(new StringBuilder(), "", c0785m.f1535m.f21867j);
            } else if (iA == 2) {
                c0785m.f1536n = "4.0";
            }
            bVar.a(c0785m);
        }
        C0996g cameraCapabilities = getCameraCapabilities();
        if (cameraCapabilities != null && cameraCapabilities.B0(d6.I.f20850u2.b())) {
            B3.j c0788p = new C0788p();
            boolean z7 = BatteryDetector.f12065j;
            BatteryDetector batteryDetector = BatteryDetector.a.f12072a;
            batteryDetector.getClass();
            Log.d("BatteryDetector", "setBatteryEmergencySate = 0", new Object[0]);
            batteryDetector.f12071i = 0;
            bVar.a(c0788p);
        }
        if (L3.b.c()) {
            bVar.a(new C0790s());
        }
    }

    public void beforeGotoGallery() {
        InterfaceC1087o0.impl().ifPresent(new P.a(19));
    }

    public float calculateScrollFocusDistance(C0996g c0996g, float f10, int i10) {
        float fA = C0998h.A(c0996g);
        if (!C3594c.f29863i) {
            return MathUtils.clamp((((i10 * fA) / 1000.0f) * 10) + f10, 0.0f, fA);
        }
        float fV = C0998h.v(c0996g);
        return MathUtils.clamp(((((fA - fV) * i10) / 1000.0f) * 10) + f10, fV, fA);
    }

    @JacocoForceIgnore
    public boolean canStartCount() {
        return true;
    }

    public void cancelFocus(boolean z4) {
        if (this.mModuleStateMgr.w() && this.mCameraManager.i0() && this.mCameraManager.D() != 0) {
            Log.d(TAG, A.O.b("cancelFocus resetFocusMode=", z4), new Object[0]);
            synchronized (this.mCameraManager.N0()) {
                try {
                    if (this.mCameraManager.r() != null) {
                        if (z4) {
                            this.mCameraManager.N().I(getFocusMode());
                        }
                        this.mCameraManager.r().d(this.mModuleIndex);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.mCameraManager.D() != 3) {
                this.mCameraManager.j(1);
            }
        }
    }

    @Override // com.android.camera.module.J
    public void checkActivityOrientation() {
        if (!isDeviceAndModuleAlive() || ((C3305a) this.mAppStateMgr).f28150h == getDisplayRotation()) {
            return;
        }
        checkDisplayOrientation();
    }

    public boolean checkCallingState() {
        if (l4.C.q()) {
            this.mCallback.U7();
            return false;
        }
        AudioManager audioManager = this.mAudioManager;
        if (audioManager == null || 2 != audioManager.getMode()) {
            return true;
        }
        showConfirmMessage(t9.c.confirm_recording_fail_title, t9.c.confirm_recording_fail_calling_alert);
        return false;
    }

    public void checkDisplayOrientation() {
        ((C3305a) this.mAppStateMgr).f28150h = getDisplayRotation();
        int iS = Ag.c.s(((C3305a) this.mAppStateMgr).f28150h, this.mCameraManager.G0());
        this.mCameraManager.n0(iS);
        Log.v(TAG, "checkDisplayOrientation: " + ((C3305a) this.mAppStateMgr).f28150h + " | " + iS);
        InterfaceC1087o0.impl().ifPresent(new i1(14));
    }

    public void checkMultiCaptureAllReceived() {
    }

    @JacocoIgnore(ignore = false, key = "isSatFallbackEnable", type = 2)
    public final void checkSatFallback(boolean z4, int i10, long j10) {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null) {
            return;
        }
        if (this.mCameraManager.k() != 2 && z4 && !this.mCameraManager.w()) {
            int iT0 = abstractC0984aR.t0(this.mModuleIndex);
            Log.d(TAG, "checkSatFallback: lastFallbackRequestId = " + iT0 + ",fallbackDetected = " + z4, new Object[0]);
            if (iT0 >= 0) {
                this.mCameraManager.T0(2);
                this.mCameraManager.C(false);
                this.mCameraManager.c(iT0);
                this.mHandler.removeMessages(60);
                this.mHandler.sendEmptyMessageDelayed(60, 2500L);
                return;
            }
            return;
        }
        if (this.mCameraManager.S0() >= 0) {
            if (this.mCameraManager.S0() <= i10) {
                this.mCameraManager.C(true);
                L3.l.g().c("sat_switch");
            }
            StringBuilder sbH = A.P.h("checkSatFallback: fallbackDetected = ", " mFallbackProcessed = ", z4);
            sbH.append(this.mCameraManager.e());
            sbH.append(" requestId = ");
            sbH.append(i10);
            sbH.append("|");
            sbH.append(j10);
            Log.d(TAG, sbH.toString(), new Object[0]);
            if (!this.mCameraManager.e() || z4) {
                return;
            }
            this.mCameraManager.T0(0);
            this.mCameraManager.C(false);
            this.mCameraManager.c(-1);
            this.mHandler.removeMessages(60);
            if (this.mCameraManager.w() && this.mCameraManager.D() == 1) {
                this.mCameraManager.X0(false);
                this.mHandler.sendEmptyMessage(64);
            }
        }
    }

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

    public abstract void closeCamera();

    @CallSuper
    public boolean consumePreference(int i10) {
        if (i10 != 5) {
            Log.w(TAG, C0644w3.i("consumePreference: no consumer for this updateType -> ", i10), new Object[0]);
            return false;
        }
        configFaceDetection();
        return true;
    }

    public InterfaceC3314j createCameraManager() {
        return this.mCameraApp.l2(this);
    }

    public InterfaceC3311g createFlashAsdManager() {
        return new C3581a(this);
    }

    public C3309e createModuleStateManager() {
        return new C3309e();
    }

    public a1 createTimeBurst() {
        return this.mCameraApp.Pd(this);
    }

    @Override // s3.InterfaceC3313i
    public void enableCameraControls(boolean z4) {
        StringBuilder sbH = A.P.h("enableCameraControls: enable = ", ", caller: ", z4);
        sbH.append(DumpTrace.getCallers(3));
        LogK.i(TAG, sbH.toString());
        setIgnoreTouchEvent(!z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void enterAutoHibernation() {
        if (this.mModuleStateMgr.isPaused()) {
            Log.v(TAG, "not enter AutoHibernation cause module is paused, module: " + this.mModuleIndex);
        } else {
            ((C3305a) this.mAppStateMgr).f28149g++;
            showAutoHibernationFragment();
            updateAutoHibernationFirstRecordingTime();
            this.mHandler.post(new RunnableC1543f(this, 1));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void exitAutoHibernation() {
        this.mHandler.removeMessages(65);
        this.mHandler.removeMessages(66);
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        if (c3305a.f28148f) {
            c3305a.f28148f = false;
            this.mCallback.G(false);
            Log.d(TAG, "exitAutoHibernation", new Object[0]);
            this.mHandler.post(new RunnableC0616r0(this, 19));
        }
        this.mHandler.post(new RunnableC0553e1(6));
    }

    public boolean externalMode() {
        return false;
    }

    public void focusCenter() {
        if (this.mCameraManager.r() == null || getModuleIndex() == 167 || getModuleIndex() == 180 || getModuleIndex() == 164) {
            return;
        }
        LogU.i(TAG, "restore continuous center focus when switching lens focus in SAT");
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().v0(true);
        } else {
            cancelFocus(true);
        }
    }

    public AbstractC0984a.e genFaceDetectionCallback() {
        return new C3.G(this);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideo", type = 0)
    public Optional<InterfaceC1064d> getActionProcess() {
        return InterfaceC1064d.impl();
    }

    @Nullable
    public FragmentActivity getActivity() {
        Object obj = this.mCallback;
        if (obj instanceof FragmentActivity) {
            return (FragmentActivity) obj;
        }
        return null;
    }

    public Optional<FragmentActivity> getActivityOpt() {
        return Optional.ofNullable(getActivity());
    }

    @Override // com.android.camera.module.J
    public int getActualCameraId() {
        return this.mCameraManager.getActualCameraId();
    }

    public P.f getApertureManager() {
        if (this.mApertureManager == null) {
            this.mApertureManager = new P.c(this);
        }
        return this.mApertureManager;
    }

    @Override // com.android.camera.module.J
    public InterfaceC3306b getAppStateMgr() {
        return this.mAppStateMgr;
    }

    public Intent getBroadcastIntent() {
        return this.mBroadcastIntent;
    }

    public C0996g getCameraCapabilities() {
        return (C0996g) Optional.ofNullable(getCameraManager()).map(new C0627t1(0)).map(new C0627t1(14)).orElse(null);
    }

    public int getCameraDisplayOrientation() {
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j != null) {
            return interfaceC3314j.l();
        }
        Log.d(TAG, "mCameraManager is null", new Object[0]);
        return 0;
    }

    @Override // B3.i, com.android.camera.module.J
    public InterfaceC3314j getCameraManager() {
        return this.mCameraManager;
    }

    @JacocoForceIgnore
    public int getCameraRotation() {
        return 0;
    }

    public long getCaptureExposureTime() {
        return 0L;
    }

    @Override // com.android.camera.module.J
    @NonNull
    public a.j getColorSpaceDescription() {
        return getColorSpaceDescriptionInner();
    }

    @NonNull
    public abstract a.j getColorSpaceDescriptionInner();

    public HandlerThreadC1434a.b getCookieStore() {
        F3.k.c().getClass();
        return ca.d.c();
    }

    @JacocoForceIgnore
    public String getDebugInfo() {
        return null;
    }

    public int getDisplayRotation() {
        return ((Integer) Optional.ofNullable(this.mCallback).map(new C0737w0(19)).map(new C0737w0(5)).orElse(0)).intValue();
    }

    public P.g getExposureModeManager() {
        if (this.mExposureModeManager == null) {
            this.mExposureModeManager = new P.d(this);
        }
        return this.mExposureModeManager;
    }

    public InterfaceC3311g getFlashAsdManager() {
        return this.mFlashAsdManager;
    }

    public int getFocusMode() {
        return 4;
    }

    @NonNull
    public Handler getHandler() {
        return this.mHandler;
    }

    @Override // androidx.view.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // com.android.camera.module.J
    public K getModuleCallback() {
        return this.mCallback;
    }

    public Optional<K> getModuleCallbackOpt() {
        return Optional.ofNullable(getModuleCallback());
    }

    @Override // B3.i, com.android.camera.module.J
    public int getModuleIndex() {
        return this.mModuleIndex;
    }

    @Override // com.android.camera.module.J
    public InterfaceC3310f getModuleState() {
        return this.mModuleStateMgr;
    }

    @JacocoForceIgnore
    public C0629t3.a getMutexCallback() {
        return new a();
    }

    @Override // com.android.camera.module.J
    public C0629t3 getMutexModePicker() {
        return this.mMutexModePicker;
    }

    @Override // com.android.camera.module.J
    @CallSuper
    public int getOperatingMode() {
        int iB = this.mModuleDevice.b(getModuleDeviceParam());
        this.mOperatingMode = iB;
        return iB;
    }

    public int getScreenDelay() {
        K k10 = this.mCallback;
        if (k10 == null || C1116f.n(k10.Zb().f10117a)) {
            return 30000;
        }
        if (C3290b.Y()) {
            return SECOND_SCREEN_SCREEN_DELAY;
        }
        return 60000;
    }

    public int getShootOrientation(int i10) {
        return ((i10 - getDisplayRotation()) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
    }

    public float getShootRotation(float f10) {
        float displayRotation = f10 + getDisplayRotation();
        while (displayRotation < 0.0f) {
            displayRotation += 360.0f;
        }
        while (displayRotation > 360.0f) {
            displayRotation -= 360.0f;
        }
        return displayRotation;
    }

    @Override // com.android.camera.module.J
    public InterfaceC3312h getSurfaceTextureMgr() {
        return this;
    }

    @NonNull
    public a.j getTexP3DpyP3ColorSpaceDescription() {
        boolean z4 = C3593b.f29847h;
        a.j jVar = (a.j) C3593b.C0436b.f29857a.f29855g.d();
        if (Global.getApplication().getResources().getConfiguration().isScreenWideColorGamut() && jVar.f3103a == Ge.a.b) {
            if (jVar.b == Ge.a.f3098c) {
                return jVar;
            }
        }
        return a.j.f3102c;
    }

    @NonNull
    public a.j getTexSrgbDpyP3ColorSpaceDescription() {
        if (Global.getApplication().getResources().getConfiguration().isScreenWideColorGamut()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.k5()) {
                return new a.j(Ge.a.f3097a, Ge.a.f3098c);
            }
        }
        return a.j.f3102c;
    }

    public C2197a getTrackInfo() {
        return this.mTrackInfo;
    }

    @Override // com.android.camera.module.J
    public InterfaceC3313i getUserEventMgr() {
        return this;
    }

    public a.j getVideoModuleColorSpace() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        a.j jVar = (a.j) c3593b.f29855g.d();
        int moduleIndex = getModuleIndex();
        boolean zIsSwitchOn = ((n0) Z.a.i().v(n0.class)).isSwitchOn(moduleIndex);
        a.f fVar = Ge.a.d;
        a.e eVar = Ge.a.f3098c;
        if (zIsSwitchOn) {
            return new a.j(fVar, eVar);
        }
        if (com.android.camera.data.data.o.X(moduleIndex)) {
            C0996g capabilities = this.mCameraManager.getCapabilities();
            if (C0998h.w3(capabilities) && 10 == C0998h.i0(capabilities)) {
                return new a.j(fVar, Ge.a.f3100g);
            }
        }
        boolean zIsScreenWideColorGamut = Global.getApplication().getResources().getConfiguration().isScreenWideColorGamut();
        C0491 c0491 = c3593b.e;
        if (zIsScreenWideColorGamut && c0491.k5() && !com.android.camera.data.data.h.v0() && !com.android.camera.data.data.h.t0() && !com.android.camera.data.data.h.u0() && !com.android.camera.data.data.h.b1() && !com.android.camera.data.data.o.X(moduleIndex) && !com.android.camera.data.data.j.H()) {
            return new a.j(Ge.a.f3097a, eVar);
        }
        boolean zH = com.android.camera.data.data.j.H();
        a.g gVar = Ge.a.e;
        if (zH) {
            return new a.j(gVar, gVar);
        }
        if (com.android.camera.data.data.h.b1() && c0491.g1() != -1) {
            return new a.j(gVar, eVar);
        }
        if (((C1409a) Z.a.a().v(C1409a.class)).n(2) && com.android.camera.data.data.h.t0()) {
            Ge.a aVar = jVar.f3103a;
            a.h hVar = Ge.a.f3099f;
            if (aVar == hVar && jVar.b == hVar) {
                return jVar;
            }
        }
        return a.j.f3102c;
    }

    /* JADX DEBUG: Type inference failed for r2v2. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<android.view.Window> */
    public Optional<Window> getWindowOpt() {
        return getActivityOpt().map(new A3.U(9));
    }

    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new M5.g(this);
        }
        return this.mZoomManager;
    }

    public final void gotoGallery(boolean z4) {
        beforeGotoGallery();
        getModuleCallbackOpt().ifPresent(new C0676e(z4, 4));
    }

    public boolean handleBackStackFromTapDown(int i10, int i11) {
        Optional<InterfaceC1072h> optionalImpl = InterfaceC1072h.impl();
        if ((C3290b.L() || C3290b.P() || isInTapableBackRect(i10, i11)) && optionalImpl.isPresent() && !optionalImpl.get().handleBackStackFromTapDown(i10, i11)) {
            return !isInTapableRect(i10, i11);
        }
        return true;
    }

    public void handleCountDownSnapClickVibrator() {
        if (this.mModuleStateMgr.t() != 20 && this.mModuleStateMgr.t() != 160) {
            C1439d.f().r();
            return;
        }
        C1439d c1439dF = C1439d.f();
        c1439dF.getClass();
        Log.d("VibratorContext", "postDelayPerformSnapClick", new Object[0]);
        if (c1439dF.f11764c && c1439dF.g()) {
            c1439dF.o(C1439d.b.b);
        }
    }

    public void handleLockFocus() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (isDeviceAndModuleAlive() && this.mCameraManager.i0() && abstractC0984aR != null) {
            Log.v(TAG, "handleLockFocus");
            abstractC0984aR.L();
            this.mCameraManager.Y0(true);
        }
    }

    public boolean handleMessage(int i10, @NonNull Message message) {
        Log.w(TAG, C0644w3.i("handleMessage: no consumer for this message -> ", i10), new Object[0]);
        return false;
    }

    public void handlePreviewTouchEvent(boolean z4, Point point) {
        this.mCameraManager.I0().onSingleTapUp(point.x, point.y, z4);
        if (isShowCaptureButton() && isSupportTapShoot()) {
            this.mCameraManager.I0().E0(4);
        }
    }

    public boolean handleVolumeKeyEvent(boolean z4, boolean z7, KeyEvent keyEvent, boolean z10) {
        int i10;
        if (!this.mModuleStateMgr.w()) {
            return true;
        }
        if (isModeEditing()) {
            Log.d(TAG, "handleVolumeKeyEvent: isModeEditing, ignore volume key event", new Object[0]);
            return false;
        }
        if (((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(Boolean.FALSE)).booleanValue()) {
            Log.d(TAG, "handleVolumeKeyEvent: OCR content displaying, ignore volume key event", new Object[0]);
            return false;
        }
        String strY = com.android.camera.data.data.o.y(z10);
        this.mModuleStateMgr.N(strY);
        String string = Global.getContext().getString(t9.c.pref_camera_volumekey_function_entryvalue_shutter);
        String string2 = Global.getContext().getString(t9.c.pref_camera_volumekey_function_entryvalue_timer);
        Object string3 = Global.getContext().getString(t9.c.pref_camera_volumekey_function_entryvalue_zoom);
        if (Ae.b.o(keyEvent)) {
            strY = string;
        }
        if (strY.equals(string2)) {
            int i11 = this.mModuleIndex;
            if (!com.android.camera.data.data.h.y0(i11) && i11 != 176 && i11 != 166 && (i11 != 187 || (i10 = ((C1296f) Z.a.a().v(C1296f.class)).i(i11)) == 0 || i10 == 4)) {
                performKeyClicked(20, string2, keyEvent, z7);
                return true;
            }
            strY = string;
        }
        if (strY.equals(string)) {
            int i12 = this.mModuleIndex;
            if (i12 != 253 && i12 != 254 && i12 != 255 && i12 != 210 && i12 != 211 && i12 != 220 && i12 != 190 && i12 != 209 && (i12 != 162 || !Z.a.f().T())) {
                performKeyClicked(20, strY, keyEvent, z7);
                return true;
            }
        } else if (strY.equals(string3)) {
            int i13 = this.mModuleIndex;
            if (com.android.camera.data.data.h.i1(i13) && i13 != 211 && i13 != 179 && i13 != 219 && i13 != 190 && i13 != 225 && i13 != 209 && i13 != 176 && i13 != 166 && i13 != 182 && i13 != 227 && ((i13 != 167 || !com.android.camera.data.data.j.X()) && (i13 != 175 || C3593b.C0436b.f29857a.e.e4()))) {
                if (i13 == 204) {
                    C3593b.C0436b.f29857a.n0();
                }
                if (i13 != 191) {
                    getZoomManager().L2(z4, z7, keyEvent, string, 0.1f, false);
                    return true;
                }
            }
            performKeyClicked(20, strY, keyEvent, z7);
            return true;
        }
        return false;
    }

    public boolean hasCameraException() {
        return this.mCameraManager.D0() || this.mCameraManager.t() || !this.mCallback.C9();
    }

    public void idleManuallyFocus() {
        this.mCameraManager.d0(-1.0f);
    }

    public boolean ignoreFocusKeyEvent(boolean z4) {
        int i10;
        if (Z.a.f().K() || (i10 = this.mModuleIndex) == 166 || i10 == 204 || i10 == 172 || i10 == 169 || i10 == 191) {
            return true;
        }
        if (!z4) {
            return false;
        }
        if (ignoreKeyEvent()) {
            return true;
        }
        if (this.mModuleIndex == 227) {
            com.android.camera.data.data.v.B();
        }
        if (!L.o(this.mModuleIndex)) {
            return false;
        }
        int i11 = this.mModuleIndex;
        return (i11 == 225 || i11 == 229) ? !((C1289b0) Z.a.a().v(C1289b0.class)).isSwitchOn(this.mModuleIndex) : !((E0) Z.a.a().v(E0.class)).a();
    }

    public boolean ignoreKeyEvent() {
        return this.mModuleStateMgr.isPaused() || isModeEditing() || isIgnoreTouchEvent() || ((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.module.J
    public final void init() {
        CameraSchedulers.assertCameraSetupThread();
        LogK.i(TAG, String.format(Locale.ENGLISH, "onCreate: moduleIndex->%d, cameraId->%d@%s", Integer.valueOf(this.mModuleIndex), Integer.valueOf(this.mCameraManager.G0()), this));
        this.mCameraManager.c0(this.mModuleIndex);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR == null && !externalMode()) {
            throw new C2265a("Module onCreate: camera device must not be null!");
        }
        if (abstractC0984aR != null) {
            abstractC0984aR.b = new G2(this.mCallback);
        }
        this.mAudioManager = (AudioManager) Global.getApplication().getSystemService("audio");
        C0629t3.a mutexCallback = getMutexCallback();
        C0629t3 c0629t3 = new C0629t3();
        c0629t3.b = 0;
        c0629t3.f405a = mutexCallback;
        this.mMutexModePicker = c0629t3;
        this.mUpdateWorkThreadDisposable = Observable.create(new C0559f2(this, 4)).observeOn(CameraSchedulers.sCameraSetupScheduler).subscribe(new C0569h2(this, 4));
        Log.d(TAG, "create disposable " + this + " " + this.mUpdateWorkThreadDisposable, new Object[0]);
        this.mModuleStateMgr.E(true);
        this.mModuleStateMgr.y(false);
        this.mModuleStateMgr.F(com.android.camera.data.data.o.K());
        this.mModuleStateMgr.e(false);
        this.mHandler.postDelayed(new RunnableC0643w2(2), 500L);
        registerProtocol();
        onRenderEngineCreate();
        this.mCameraManager.N().f6521a.f6566D3 = isWCGOn();
        onActive();
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC1542e(this, 1));
    }

    public void initializeCapabilities() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        this.mCameraManager.Q(C1113c.d(capabilities.Y(), getFocusMode()));
        this.mCameraManager.I(capabilities);
    }

    public void initializeFocusManager() {
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.C0(new F3.r(interfaceC3314j.getCapabilities(), this, this.mCameraManager.x0(), Looper.getMainLooper(), isSupportAFSaliency()));
        Rect rect = this.mCallback.B() != null ? this.mCallback.B().f68j : null;
        if (rect == null || rect.width() <= 0) {
            this.mCameraManager.I0().q0(C3294f.f28101g, C3294f.f28100f);
            this.mCameraManager.I0().Z(C3294f.f28101g, C3294f.f28100f);
        } else {
            this.mCameraManager.I0().q0(this.mCallback.B().f77s, this.mCallback.B().f78t);
            this.mCameraManager.I0().Z(rect.width(), rect.height());
        }
    }

    public final <M extends BaseModule> void initializeMetaDataCallback(M m4) {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            abstractC0984aR.J0(this);
            B3.b bVar = new B3.b();
            this.mAsdInterceptorChain = bVar;
            appendModuleExternalASD(bVar);
            B3.b bVar2 = this.mAsdInterceptorChain;
            if (bVar2 != null) {
                C0996g c0996gP = abstractC0984aR.p();
                ArrayList<B3.d> arrayList = bVar2.f1062a;
                for (B3.d dVar : arrayList) {
                    dVar.f1067a = m4;
                    dVar.b = c0996gP;
                    if (dVar.k()) {
                        bVar2.b.add(dVar);
                    }
                }
                arrayList.clear();
                bVar2.d = Flowable.create(new C0577j0(bVar2, 1), BackpressureStrategy.DROP).observeOn(CameraSchedulers.sASDScheduler).map(new X0(bVar2, 1)).onBackpressureDrop(new B3.a(0)).filter(new C0644w3(1)).observeOn(CameraSchedulers.sMainThreadScheduler).onTerminateDetach().retry(new A.M(1)).subscribe(new A3.Q(bVar2, 1), new A3.S(1));
            }
        }
    }

    public void initializePreferences() {
    }

    @Override // V3.R0
    public boolean isActivityPaused() {
        K k10 = this.mCallback;
        return k10 != null && k10.isActivityPaused();
    }

    public boolean isBlockSnap() {
        return isDoingAction();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedOpticalZoom", type = 0)
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        if (com.android.camera.data.data.m.h(this.mModuleIndex)) {
            C3593b.C0436b.f29857a.getClass();
            return (!C3593b.u() || com.android.camera.data.data.h.A0(this.mModuleIndex) || this.mCameraManager.x0()) ? false : true;
        }
        if (this.mModuleIndex == 175 && !this.mCameraManager.x0() && C3593b.C0436b.f29857a.e.d4()) {
            return (P5.O.g() && P5.O.f()) || (P5.O.g() && P5.O.e()) || ((P5.O.g() && P5.O.h()) || (P5.O.h() && P5.O.e()));
        }
        return false;
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isCaptureIntent() {
        return false;
    }

    public boolean isCineNeedStartStream() {
        return false;
    }

    public boolean isCreated() {
        return this.mModuleStateMgr.isCreated();
    }

    public boolean isDeparted() {
        return this.mModuleStateMgr.isDeparted();
    }

    @Override // com.android.camera.module.J
    public boolean isDeviceAndModuleAlive() {
        boolean z4 = this.mCameraManager.r() != null && this.mModuleStateMgr.w();
        if (!z4) {
            M9.a.b(this.mCameraManager, getModuleState());
        }
        return z4;
    }

    public boolean isHeicPreferred() {
        return false;
    }

    @Override // s3.InterfaceC3313i
    public boolean isIgnoreTouchEvent() {
        return this.mModuleStateMgr.isIgnoreTouchEvent();
    }

    public boolean isIn3OrMoreSatMode() {
        if (36866 == this.mOperatingMode) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.u()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.module.J
    public boolean isInCountDown() {
        return this.mTimerBurst.isInCountDown();
    }

    public boolean isInTapableRect(int i10, int i11) {
        if (this.mModuleStateMgr.s() != null) {
            if (Eg.V.f(this.mModuleStateMgr.s(), judgeTapableRectByUiStyle()).contains(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.ui.InterfaceC1588t
    public boolean isMeteringAreaOnly() {
        return false;
    }

    @Override // com.android.camera.module.J
    public boolean isModeEditing() {
        Optional<D0> optionalImpl = D0.impl();
        if (optionalImpl.isPresent()) {
            return optionalImpl.get().Dg();
        }
        return false;
    }

    public boolean isNeedMute() {
        return false;
    }

    @JacocoForceIgnore
    public boolean isParallelSessionEnable() {
        return false;
    }

    @Override // com.android.camera.module.J
    public boolean isPostProcessing() {
        return false;
    }

    public boolean isReceiveDoubleTap() {
        return false;
    }

    @Override // V3.R0
    public boolean isRecorderStoped() {
        return true;
    }

    @Override // V3.R0
    public boolean isRecorderStopping() {
        return false;
    }

    public boolean isRecording() {
        return false;
    }

    @Override // com.android.camera.module.J
    public boolean isRepeatingRequestInProgress() {
        return false;
    }

    @Override // V3.R0
    public boolean isSatCamera() {
        F3.f fVarT = F3.f.T();
        return fVarT.f2680a.n(getActualCameraId());
    }

    @Override // V3.R0
    public boolean isSaving() {
        return false;
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isSelectingCapturedResult() {
        return false;
    }

    public boolean isSendFaceViewRect() {
        return this.mIsSendFaceViewRect;
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isShot2GalleryOrEnableParallel() {
        return false;
    }

    @Override // com.android.camera.ui.InterfaceC1588t
    public boolean isShowAeAfLockIndicator() {
        return false;
    }

    @Override // com.android.camera.ui.InterfaceC1588t
    public boolean isShowCaptureButton() {
        return false;
    }

    @Override // V3.R0
    public boolean isStartCountCapture() {
        return this.mTimerBurst.Ca();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAFSaliencyCheck", type = 0)
    public boolean isSupportAFSaliency() {
        boolean zN0 = com.android.camera.data.data.h.N0(this.mModuleIndex);
        if (zN0) {
            int i10 = this.mModuleIndex;
            if (i10 == 167 || i10 == 180 || i10 == 164) {
                String strF = com.android.camera.data.data.j.f(i10);
                zN0 = "wide".equals(strF);
                Log.d(TAG, N2.g("isSupportAFSaliency pro mode, lensType=", strF), new Object[0]);
            } else {
                this.mCameraManager.getClass();
                Log.d(TAG, "isSupportAFSaliency mSatMasterCameraId=2", new Object[0]);
                zN0 = true;
            }
        }
        Log.d(TAG, A.O.b("isSupportAFSaliency=", zN0), new Object[0]);
        return zN0;
    }

    public boolean isSupportSunriseSunset() {
        return false;
    }

    @JacocoForceIgnore
    public boolean isSupportTapShoot() {
        return false;
    }

    public final boolean isTextureExpired() {
        K k10 = this.mCallback;
        return k10 == null || k10.h0() != this.mModuleStateMgr.h0();
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public boolean isVideoCastIntent() {
        return false;
    }

    @Override // com.android.camera.module.J
    public boolean isWCGOn() {
        return getColorSpaceDescription().f3103a == Ge.a.b;
    }

    @Override // com.android.camera.module.J
    public boolean isWaitingDoubleTapResult() {
        return System.currentTimeMillis() - this.mDoubleTapedTime <= 500;
    }

    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        return true;
    }

    @JacocoForceIgnore
    public boolean isZoomSegmentEnabled() {
        return isZoomEnabled();
    }

    @JacocoForceIgnore
    public boolean isZslPreferred() {
        return false;
    }

    public boolean judgeTapableRectByUiStyle() {
        return (isRecording() || this.mModuleIndex == 224) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void keepAutoHibernation() {
        if (((C3305a) this.mAppStateMgr).e) {
            InterfaceC1070g.impl().ifPresent(new C0534a2(0));
            exitAutoHibernation();
            long jF = Wb.f.f("hibernation_time", -1L);
            if (jF <= 0) {
                jF = 175000;
            }
            Log.d(TAG, V1.A.c(jF, "keepAutoHibernation, delay millis: "), new Object[0]);
            this.mHandler.sendEmptyMessageDelayed(65, jF);
        }
    }

    public void keepScreenOn() {
        Handler handler;
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || (handler = this.mHandler) == null) {
            return;
        }
        handler.removeMessages(17);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(111);
        this.mHandler.removeMessages(52);
        getWindowOpt().ifPresent(new a2.e(13));
    }

    @Override // com.android.camera.module.J
    public void keepScreenOnAwhile() {
        K k10 = this.mCallback;
        if (k10 == null || this.mHandler == null) {
            return;
        }
        if (!k10.isActivityPaused()) {
            this.isNeedResetScreenOn = false;
            this.mHandler.sendEmptyMessageDelayed(17, 1000L);
        } else if (this.mModuleStateMgr.w() && C1116f.n(this.mCallback.Zb().f10117a)) {
            this.isNeedResetScreenOn = true;
        }
    }

    @Override // com.android.camera.module.J
    public void listenPhoneState(boolean z4) {
        AudioManager audioManager;
        if (this.mCallback == null || (audioManager = this.mAudioManager) == null) {
            Log.w(TAG, "listenPhoneState:params null,listen is returning.", new Object[0]);
            return;
        }
        try {
            if (z4) {
                audioManager.addOnModeChangedListener(Executors.newSingleThreadExecutor(), this.mModeChangedListener);
            } else {
                audioManager.removeOnModeChangedListener(this.mModeChangedListener);
            }
        } catch (IllegalArgumentException e) {
            Log.w(TAG, "It should not be here. " + e.getMessage(), new Object[0]);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void lockScreenOrientation(boolean z4) {
        StringBuilder sbH = A.P.h("lockScreenOrientation E lock=", ", fold state=", z4);
        sbH.append(Q1.e.c().b());
        Log.d(TAG, sbH.toString(), new Object[0]);
        FragmentActivity activity = getActivity();
        K k10 = this.mCallback;
        if (k10 == null || k10.getModeUI() == null || activity == null || !C3294f.z()) {
            return;
        }
        if (z4) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.d() && Q1.e.c().b() == f.a.d) {
                Log.d(TAG, "lockScreenOrientation skip, phone folded!", new Object[0]);
                return;
            }
        }
        if (z4 && activity.getRequestedOrientation() == 14) {
            Log.d(TAG, "lockScreenOrientation skip, locked.", new Object[0]);
            return;
        }
        int iG = z4 ? 14 : k10.getModeUI().f().g();
        activity.setRequestedOrientation(iG);
        Log.d(TAG, "lockScreenOrientation X type=" + iG, new Object[0]);
    }

    @JacocoForceIgnore
    public void mapTapCoordinate(Object obj) {
        if (obj instanceof Point) {
            Point point = (Point) obj;
            point.x -= this.mModuleStateMgr.h().left;
            point.y -= this.mModuleStateMgr.h().top;
        } else if (obj instanceof RectF) {
            RectF rectF = (RectF) obj;
            rectF.left -= this.mModuleStateMgr.h().left;
            rectF.right -= this.mModuleStateMgr.h().left;
            rectF.top -= this.mModuleStateMgr.h().top;
            rectF.bottom -= this.mModuleStateMgr.h().top;
        }
    }

    public boolean maySwitchCameraLens(float f10, float f11) {
        float fD = Wb.g.d();
        if (f10 < f11) {
            if (f10 < 1.0f && f11 >= 1.0f) {
                return true;
            }
            if (f10 < fD && f11 >= fD) {
                return true;
            }
            C3593b.C0436b.f29857a.getClass();
            return C3593b.f29850k >= 4 && f10 < 3.7f && f11 >= 3.7f;
        }
        if (f10 <= f11) {
            return false;
        }
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.f29850k >= 4 && f10 >= 3.7f && f11 < 3.7f) {
            return true;
        }
        if (f10 < fD || f11 >= fD) {
            return f10 >= 1.0f && f11 < 1.0f;
        }
        return true;
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public boolean multiCapture() {
        return false;
    }

    public boolean needDrawFace() {
        return !com.android.camera.data.data.v.e0();
    }

    public boolean needFaceDetection() {
        return ((Boolean) Y9.d.b().a(Boolean.TRUE, "pref_camera_facedetection_key")).booleanValue();
    }

    public boolean needKeepCoverView() {
        return false;
    }

    public boolean needPinFace() {
        return getModuleState().z();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAfGridResults", type = 2)
    public boolean needShowAfGridView(boolean z4) {
        return this.mCameraApp.Y3(this);
    }

    public boolean needSkipDrawFace() {
        return (needFaceDetection() && needDrawFace()) ? false : true;
    }

    public void notifyFirstFrameArrived(int i10) {
        K k10;
        Log.d(TAG, C0644w3.i("notifyFirstFrameArrived ", i10), new Object[0]);
        InterfaceC1087o0.impl().ifPresent(new C0741x1(this, 20));
        if ((i10 == 1 || i10 == 2) && (k10 = this.mCallback) != null) {
            J2 j2B = k10.B();
            if (this.mCameraManager.I0() == null || j2B == null || !com.android.camera.data.data.h.N0(this.mModuleIndex)) {
                return;
            }
            final int i11 = j2B.f75q;
            final int i12 = j2B.f76r;
            Log.d(TAG, "setFrameAvailable, initSaliencyChecker", new Object[0]);
            this.mInitSaliencyCheckerDisposable = Bg.l.v(Schedulers.io(), new Runnable() { // from class: com.android.camera.module.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15658a.lambda$notifyFirstFrameArrived$21(i11, i12);
                }
            }, 2000L);
        }
    }

    @Override // F3.r.b
    public void notifyFocusAreaUpdate(boolean z4) {
        if (!z4) {
            Log.d(TAG, "notifyFocusAreaUpdate not isAFSaliencyCheck", new Object[0]);
            this.mCameraManager.I0().R0(null);
            updatePreferenceTrampoline(3);
        } else {
            K k10 = this.mCallback;
            if (k10 != null) {
                k10.Cf().w(De.c.f1939c, Boolean.TRUE);
            }
        }
    }

    @CallSuper
    public void notifyUICreated(o3.p pVar) {
        Log.d(TAG, "notifyModuleUICreated " + getModuleIndex(), new Object[0]);
    }

    @JacocoForceIgnore
    public void onActionPause() {
    }

    @JacocoForceIgnore
    public void onActionStop() {
    }

    public void onActive() {
        if (externalMode()) {
            return;
        }
        initializeCapabilities();
        getZoomManager().initialize();
        ((P.c) getApertureManager()).G();
        ((P.d) getExposureModeManager()).n();
        initializePreferences();
        if (this.mCameraManager.r() != null) {
            this.mCameraManager.r().J0(this);
        }
        this.mModuleStateMgr.k0(false);
        InterfaceC1087o0.impl().ifPresent(new Wc.a(15));
        Z.a.i().f21940J = this.mCallback.x0().isPurePreview();
    }

    @Override // B3.i
    public void onAsdChanged(@NonNull B3.e eVar) {
    }

    public boolean onBackPressed() {
        return this.mCameraApp.Xa(this);
    }

    @JacocoForceIgnore
    @CallSuper
    public void onBroadcastReceived(Context context, Intent intent) {
    }

    @Override // com.android.camera.module.J
    public void onCameraAbnormal(int i10, int i11) {
        Locale locale = Locale.ENGLISH;
        LogK.e(TAG, "onCameraAbnormal: cameraId = " + i10 + ", reason = " + i11);
        K k10 = this.mCallback;
        FragmentActivity activity = getActivity();
        if (k10 == null || activity == null || activity.isInMultiWindowMode() || k10.isActivityPaused()) {
            return;
        }
        if (i11 == 1) {
            activity.finish();
        } else if (Wb.f.c("camera.debug.skip_recover_from_provider_error", false)) {
            Log.w(TAG, "skip recovering from provider error", new Object[0]);
            activity.finish();
        } else {
            this.mCameraManager.j(0);
            k10.V2(i10);
        }
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraError(int i10) {
        this.mCameraManager.d(i10);
        this.mCameraManager.j(0);
        FragmentActivity activity = getActivity();
        if (this.mCallback == null || activity == null || activity.isInMultiWindowMode()) {
            return;
        }
        if (!this.mCallback.isActivityPaused()) {
            onCameraException();
        } else {
            this.mCallback.sf(this, true);
            activity.finish();
        }
    }

    @JacocoForceIgnore
    public void onCameraException() {
        K k10;
        Log.e(TAG, "onCameraException: mid = " + this.mModuleIndex + ", " + this.mCameraManager.r(), new Object[0]);
        if (Xb.G.c()) {
            K k11 = this.mCallback;
            if (k11 != null && k11.x0() != this) {
                Log.w(TAG, "onCameraException: module changed: prev = " + this, new Object[0]);
                Log.w(TAG, "onCameraException: module changed: curr = " + this.mCallback.x0(), new Object[0]);
                return;
            }
            if ((this.mCameraManager.D0() || this.mCameraManager.t()) && (k10 = this.mCallback) != null && k10.C9()) {
                this.mCameraApp.se(this);
                this.mCallback.y7();
            }
            K k12 = this.mCallback;
            if (k12 != null && k12.C9()) {
                this.mCallback.i1(t9.c.camera_disabled, !this.mCameraManager.z());
                this.mCallback.y7();
            }
        } else {
            sendOpenFailMessage();
        }
        enableCameraControls(false);
        L3.l.g().getClass();
        L3.c.c().clear();
    }

    @JacocoForceIgnore
    public void onCameraOpenedFail() {
        if (((Boolean) getModuleCallbackOpt().map(new H0(11)).orElse(Boolean.FALSE)).booleanValue()) {
            this.mCameraManager.E0();
            onCameraException();
        }
    }

    @Override // com.android.camera.module.J
    public void onCapabilityChanged(C0996g c0996g) {
        this.mCameraManager.I(c0996g);
        LogC.v(TAG, "onCapabilityChanged: mFocusAreaSupported = " + this.mCameraManager.a() + ", mAELockOnlySupported = " + this.mCameraManager.k0(), new Object[0]);
    }

    public void onCoverViewShown() {
        this.mCameraManager.I0().M0();
        pausePreview();
        InterfaceC1087o0.impl().ifPresent(new V1.v(19));
        V3.X.impl().ifPresent(new com.android.camera.fragment.s(6, (byte) 0));
    }

    public boolean onDeviceKeepMoving(double d10) {
        boolean zR0 = this.mCameraManager.I0().r0();
        if (zR0) {
            InterfaceC1087o0.impl().ifPresent(new a2.d(12));
        }
        return zR0;
    }

    @Override // s3.InterfaceC3313i
    public boolean onDoublePointDown() {
        updateSATZooming(2);
        return true;
    }

    @Override // s3.InterfaceC3313i
    public boolean onDoublePointUp() {
        updateSATZooming(-3);
        sendZoomQuickEvent(getZoomManager().l0(), this.mModuleIndex);
        return true;
    }

    @JacocoForceIgnore
    public boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    public void onDoubleTapStartTrackFocus(MotionEvent motionEvent) {
        this.mDoubleTapedTime = System.currentTimeMillis();
        Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        this.mCameraManager.I0().z0(false);
        onSingleTapUp(point.x, point.y, false);
        this.mCameraManager.I0().z0(isSupportAFSaliency());
        mapTapCoordinate(point);
        Rect rectA0 = this.mCameraManager.I0().A0(point.x, getCameraManager().t0(), C0998h.d(this.mCameraManager.getCapabilities()), point.y);
        Log.d(TAG, B2.f(rectA0, "onDoubleTap rect "), new Object[0]);
        this.mCameraManager.L0().ifPresent(new S0.c(1, this, rectA0));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    @Override // V3.I
    @MainThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onEvChanged(int i10, int i11) {
        if (this.mModuleStateMgr.w()) {
            if (supportEvOverlap()) {
                B0 b02 = (B0) Z.a.a().v(B0.class);
                Range<Integer> range = b02.b;
                if (range == null) {
                    Log.e(TAG, " exposureRange is null", new Object[0]);
                    return;
                }
                int iIntValue = ((Integer) range.getLower()).intValue();
                int iIntValue2 = ((Integer) range.getUpper()).intValue();
                if (i11 == 3) {
                    int iX = this.mCameraManager.x() + i10;
                    i10 = iX > iIntValue2 ? iIntValue2 : iX < iIntValue ? iIntValue : iX;
                } else {
                    if (i11 == 1) {
                        this.mCameraManager.f0(i10);
                    }
                    i10 += (int) (Float.parseFloat(b02.getComponentValue(this.mModuleIndex)) / b02.f11178c);
                    if (i10 <= iIntValue2) {
                        if (i10 < iIntValue) {
                        }
                    }
                }
            }
            this.mCameraManager.h0(i10);
            this.mCameraManager.w0(i11);
            if (i11 == 1 || i11 == 3) {
                this.mTrackInfo.f20664a = i10;
                W0 w0A = Z.a.a();
                w0A.f();
                w0A.q("pref_camera_exposure_key", Integer.toString(i10));
                w0A.b();
                C1439d.f().j();
            }
            updatePreferenceInWorkThread(12);
        }
    }

    @Override // s3.InterfaceC3313i
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public void onFlatSelfieOnFolded() {
        if (this.mCallback != null) {
            onActionStop();
            this.mCallback.ac(StartControl.create(getModuleIndex()).setViewConfigType(2).setResetType(2).setNeedBlurAnimation(true));
        }
    }

    @Override // V3.I
    @JacocoForceIgnore
    public void onFocusAreaChanged(int i10, int i11) {
    }

    @Override // V3.InterfaceC1073h0
    public void onFocusPositionChange(int i10, int i11) {
        if (this.mModuleStateMgr.w()) {
            if (1 == i11) {
                this.mCameraManager.q(i10);
                updatePreferenceInWorkThread(129);
            } else if (4 == i11) {
                this.mCameraManager.q(0);
                updatePreferenceInWorkThread(131);
            }
        }
    }

    @Override // s3.InterfaceC3313i
    public boolean onGestureTrack(RectF rectF, boolean z4) {
        return true;
    }

    @Override // s3.InterfaceC3313i
    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public void onGradienterSwitched(boolean z4) {
        this.mModuleStateMgr.F(z4);
        this.mCallback.zh().j(z4);
        this.mCallback.zh().f();
        updatePreferenceTrampoline(2, 5);
    }

    @Override // com.android.camera.module.J
    public void onHdrSceneChanged(boolean z4) {
    }

    @CallSuper
    public void onInactive() {
        Log.i(TAG, "onInactive: E. " + this, new Object[0]);
        q3.b.j().g(this.mLocationReceivedListener);
        this.mModuleStateMgr.e(true);
        Disposable disposable = this.mUpdateWorkThreadDisposable;
        if (disposable != null) {
            disposable.dispose();
            this.mUpdateWorkThreadDisposable = null;
        }
        this.mCameraManager.X0(false);
        this.mCameraManager.f0(0);
        this.mHandler.removeCallbacksAndMessages(null);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.zh().n(null);
        }
        this.mModuleStateMgr.E(false);
        this.mCameraApp.clear();
        this.mCameraManager.release();
        Log.i(TAG, "onInactive: X", new Object[0]);
    }

    @JacocoForceIgnore
    public boolean onKeyDown(final int i10, final KeyEvent keyEvent) {
        if (i10 != 80) {
            return ((Boolean) g.a.f8386a.d(InterfaceC1104x0.class).map(new Function() { // from class: com.android.camera.module.n
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return BaseModule.lambda$onKeyDown$7(i10, keyEvent, (InterfaceC1104x0) obj);
                }
            }).orElse(Boolean.FALSE)).booleanValue();
        }
        if (keyEvent.getRepeatCount() == 0 && !ignoreFocusKeyEvent(true)) {
            this.mModuleStateMgr.k0(true);
            InterfaceC1087o0.impl().ifPresent(new com.android.camera.features.mode.capture.i(9));
            handleLockFocus();
            InputDevice device = keyEvent.getDevice();
            if (device != null && device.isExternal()) {
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_external";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c(device.getName(), "attr_peer_device_name");
                iVar.c("half_press_focus", "attr_operate_state");
                iVar.d();
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    @JacocoForceIgnore
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 == 24 || i10 == 25) {
            if (handleVolumeKeyEvent(i10 == 24 || i10 == 88, false, keyEvent, keyEvent.getDevice() != null && keyEvent.getDevice().isExternal())) {
                return true;
            }
        } else {
            if (i10 == 27 || i10 == 66) {
                performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(t9.c.pref_camera_volumekey_function_entryvalue_shutter), keyEvent, false);
                return true;
            }
            if (i10 == 80) {
                if (keyEvent != null && !ignoreFocusKeyEvent(false)) {
                    cancelFocus(true);
                    this.mModuleStateMgr.k0(false);
                    InterfaceC1087o0.impl().ifPresent(new Qc.c(20));
                }
                return true;
            }
            if (i10 == 193 || i10 == 87 || i10 == 88) {
            }
        }
        InterfaceC1104x0 interfaceC1104x0 = (InterfaceC1104x0) g.a.f8386a.c(InterfaceC1104x0.class);
        if (interfaceC1104x0 != null) {
            return interfaceC1104x0.onKeyUp(i10, keyEvent);
        }
        return false;
    }

    public void onLayoutModeChanged(k3.g gVar, k3.g gVar2) {
        Log.d(TAG, "onLayoutModeChanged " + gVar + " -> " + gVar2, new Object[0]);
    }

    @Override // s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onLongPress(float f10, float f11) {
    }

    @Override // V3.I
    @JacocoForceIgnore
    public void onMeteringAreaChanged(int i10, int i11) {
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public void onModuleReuse(K k10) {
        Log.d(TAG, "onModuleReuse: ", new Object[0]);
        setModuleCallback(k10);
    }

    @JacocoForceIgnore
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
    }

    @Override // com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        if (i10 == -1) {
            return;
        }
        ((C3305a) this.mAppStateMgr).f28147c = i10;
        Q.a aVar = this.mCameraApp;
        getShootOrientation(i10);
        aVar.M9();
        checkActivityOrientation();
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        if (c3305a.b != i11) {
            c3305a.b = i11;
        }
    }

    public void onOriginJpegReceived(byte[] bArr) {
    }

    public void onPreviewLayoutChanged(Rect rect, int i10) {
        P5.H h10;
        K k10 = this.mCallback;
        if (k10 != null) {
            Log.v(TAG, "onPreviewLayoutChanged: " + rect);
            k10.v9(i10, rect);
            J2 j2B = k10.B();
            if (this.mCameraManager.I0() != null && j2B != null) {
                this.mCameraManager.I0().q0(j2B.f77s, j2B.f78t);
                this.mCameraManager.I0().Z(rect.width(), rect.height());
            }
            Size sizeL = this.mCameraManager.L();
            P5.G gN = this.mCameraManager.N();
            if (sizeL == null || gN == null || (h10 = gN.f6521a) == null) {
                return;
            }
            Log.d(TAG, "layoutPreviewSize: " + rect.width() + "x" + rect.height() + " | cameraPreviewSize: " + sizeL.getWidth() + "x" + sizeL.getHeight() + " | frameRatio:" + h10.f6641W2, new Object[0]);
        }
    }

    @Override // P5.AbstractC0984a.c
    public final void onPreviewMetaDataUpdate(CaptureResult captureResult) {
        K k10 = this.mCallback;
        if (k10 == null) {
            return;
        }
        if (!((Boolean) InterfaceC1065d0.impl().map(new C0561g(21)).orElse(Boolean.FALSE)).booleanValue()) {
            Log.w(TAG, "onCaptureResult: wait ui init.", new Object[0]);
            return;
        }
        C3090f c3090fCf = k10.Cf();
        if (c3090fCf == null || c3090fCf.f27132p.f1137P) {
            return;
        }
        B3.b bVar = this.mAsdInterceptorChain;
        if (bVar != null && captureResult != null) {
            FlowableEmitter<CaptureResult> flowableEmitter = bVar.f1063c;
            if (flowableEmitter == null) {
                Log.w("ASDInterceptorChain", "onCaptureResult: emitter is null, returning.", new Object[0]);
            } else {
                flowableEmitter.onNext(captureResult);
            }
        }
        if (!isPurePreview() || this.mFirstFrameArrived) {
            return;
        }
        this.mFirstFrameArrived = true;
        this.mHandler.postAtFrontOfQueue(new RunnableC0567h0(new WeakReference(k10), 20));
    }

    public void onPreviewPixelsRead(final byte[] bArr, final int i10, final int i11, final De.c cVar, boolean z4) {
        StringBuilder sbB = C0589l2.b(i10, i11, "onPreviewPixelsRead E: width=", ", height=", ", readPixelsType=");
        sbB.append(cVar);
        sbB.append(", pixels.length=");
        sbB.append(bArr.length);
        Log.d(TAG, sbB.toString(), new Object[0]);
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        if (C3593b.f29848i && (cVar == De.c.f1939c || cVar == De.c.d)) {
            Log.d(TAG, "onPreviewPixelsRead isAFSaliencyCheck", new Object[0]);
            Bg.l.u(Schedulers.io(), new Runnable() { // from class: com.android.camera.module.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15660a.lambda$onPreviewPixelsRead$10(i10, i11, bArr, cVar);
                }
            });
        }
        Log.d(TAG, "onPreviewPixelsRead X", new Object[0]);
    }

    public void onProcessorJpegFinish() {
    }

    @JacocoForceIgnore
    public void onRemoteControlRequest(String str, Bundle bundle) {
    }

    @CallSuper
    public void onRenderEngineCreate() {
        C3090f c3090fCf = this.mCallback.Cf();
        a.j colorSpaceDescription = getColorSpaceDescription();
        c3090fCf.f27137u = colorSpaceDescription.f3103a;
        c3090fCf.f27138v = colorSpaceDescription.b;
        b bVar = new b();
        Be.k kVar = c3090fCf.f27132p;
        kVar.getClass();
        LogRE.w("PreviewRenderEngine", "setSurfaceTextureDataSpaceTranslator: " + bVar);
        kVar.f1153o = bVar;
        this.mCameraApp.F4(c3090fCf);
        Log.d(TAG, "onRenderEngineCreate, engine = " + c3090fCf + ", " + colorSpaceDescription, new Object[0]);
    }

    public void onRenderEngineDestroy() {
        this.mCameraApp.F4(null);
        Log.d(TAG, "onRenderEngineDestroy", new Object[0]);
    }

    @Override // com.android.camera.module.J
    public void onRenderRequested() {
    }

    public void onSATMasterIdChanged(int i10) {
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().z0(isSupportAFSaliency());
            if (!this.mCameraManager.I0().e0() && !this.mCameraManager.I0().T0()) {
                Log.d(TAG, "onPreviewMetaDataUpdate: restore continuous center focus by SatMasterCameraId changed.", new Object[0]);
                updatePreferenceInWorkThread(25);
            }
        }
        j1.impl().ifPresent(new P.b(i10, (C2308j) Z.a.i().v(C2308j.class)));
    }

    @Override // s3.InterfaceC3313i
    public boolean onScale(s5.c cVar) {
        return getZoomManager().onScale(cVar);
    }

    @Override // s3.InterfaceC3313i
    public boolean onScaleBegin(float f10, float f11) {
        return getZoomManager().a1();
    }

    @Override // s3.InterfaceC3313i
    public void onScaleEnd() {
        Log.d(TAG, "onScaleEnd()", new Object[0]);
        if (((Boolean) a4.b.impl().map(new C0611q(14)).orElse(Boolean.FALSE)).booleanValue()) {
            updateSATZooming(-3);
        }
        getZoomManager().X(2);
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public void onSharedPreferenceChanged() {
    }

    @Override // s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onShineChanged(int i10) {
    }

    public void onSingleTapUp(int i10, int i11, boolean z4) {
    }

    @JacocoForceIgnore
    public void onSurfaceTextureReleased() {
    }

    public void onSurfaceTextureUpdated(Q0.b bVar) {
    }

    @JacocoForceIgnore
    public void onThermalConstrained() {
        if (this.mTimerBurst.isShooting() || Z.a.i().f21957x) {
            this.mTimerBurst.Qb();
        }
        if (isInCountDown()) {
            tryRemoveCountDownMessage();
        }
    }

    public void onUserInteraction() {
    }

    @JacocoForceIgnore
    public boolean onWaitingFocusFinished() {
        return false;
    }

    public void onWindowFocusChanged(boolean z4) {
        K k10;
        if (z4 && this.mHandler != null && (k10 = this.mCallback) != null && !k10.isActivityPaused() && this.mModuleStateMgr.w() && !this.mHandler.hasMessages(17) && this.isNeedResetScreenOn) {
            this.mHandler.sendEmptyMessage(17);
        }
        this.isNeedResetScreenOn = false;
    }

    public void openForShotWithWinFocus() {
        Log.d(TAG, "openForShotWithWinFocus", new Object[0]);
    }

    public void openSettingActivity() {
        this.mCallback.Z6();
    }

    public int parseKeyCameraTriggerMode(KeyEvent keyEvent) {
        if (((Integer) V3.J.impl().map(new C1546i(0, keyEvent)).orElse(0)).intValue() != 1) {
            return 40;
        }
        InterfaceC1088p.impl().ifPresent(new P0(26));
        return 170;
    }

    public abstract void pausePreview();

    @JacocoForceIgnore
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
    }

    public void playCameraSound(int i10) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || this.mModuleStateMgr.isPaused()) {
            Log.d(TAG, "playCameraSound: return", new Object[0]);
        } else if (!isNeedMute() && C0624s3.c()) {
            Log.d(TAG, C0644w3.i("playCameraSound: play ", i10), new Object[0]);
            C0624s3.a().j(i10);
        }
    }

    public void preTransferOrientation(int i10, int i11) {
        if (i10 == -1) {
            i10 = getInitOrientation();
        }
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        ((C3305a) interfaceC3306b).f28147c = i10;
        ((C3305a) interfaceC3306b).b = i11;
    }

    @Override // com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void quickEnterAutoHibernation() {
        if (((C3305a) this.mAppStateMgr).e) {
            Log.d(TAG, "quickEnterAutoHibernation", new Object[0]);
            this.mHandler.removeMessages(65);
            this.mHandler.removeMessages(66);
            this.mHandler.sendEmptyMessage(65);
        }
    }

    public void recheckAndKeepAutoHibernation() {
        updateAutoHibernation();
        keepAutoHibernation();
    }

    public void registerProtocol() {
        Log.d(TAG, "registerProtocol", new Object[0]);
        getZoomManager().registerProtocol();
        ((P.c) getApertureManager()).registerProtocol();
        ((P.d) getExposureModeManager()).registerProtocol();
    }

    @Override // com.android.camera.module.J
    public final void release(boolean z4) {
        Log.d(TAG, "release: E", new Object[0]);
        int iHashCode = this.mCallback.hashCode();
        S3.g gVar = S3.g.d;
        if (gVar != null && gVar.f8384a == iHashCode) {
            unRegisterProtocol();
            if (z4) {
                unRegisterModulePersistProtocol();
                onRenderEngineDestroy();
            }
        }
        onInactive();
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC1542e(this, 0));
        Log.d(TAG, "release: X", new Object[0]);
    }

    public void resetEvValue(boolean z4) {
        if (isDeviceAndModuleAlive()) {
            if (supportEvOverlap()) {
                B0 b02 = (B0) Z.a.a().v(B0.class);
                int i10 = (int) (Float.parseFloat(b02.getComponentValue(this.mModuleIndex)) / b02.f11178c);
                this.mCameraManager.N().E(i10);
                updateEvValueForHdrColorReproduction(i10);
                this.mCameraManager.N().i(false);
                W0 w0A = Z.a.a();
                w0A.f();
                w0A.q("pref_camera_exposure_key", Integer.toString(i10));
                w0A.b();
                this.mCameraManager.f0(0);
            } else {
                ((C2290C) Z.a.i().v(C2290C.class)).reset(this.mModuleIndex);
                this.mCameraManager.N().E(0);
                updateEvValueForHdrColorReproduction(0);
                this.mCameraManager.N().i(false);
                com.android.camera.data.data.j.g0();
            }
            updatePreferenceInWorkThread(new int[0]);
        }
    }

    @Override // V3.InterfaceC1073h0
    public void resetFocusDistance() {
        this.mCameraManager.d0(3.0f);
        updatePreferenceTrampoline(130);
    }

    @Override // com.android.camera.module.J
    public void resetOrientation() {
        ((C3305a) this.mAppStateMgr).b = -1;
    }

    public void resetScreenOn() {
        Handler handler;
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || (handler = this.mHandler) == null) {
            return;
        }
        handler.removeMessages(17);
        this.mHandler.removeMessages(3);
        this.mHandler.removeMessages(111);
        this.mHandler.removeMessages(52);
    }

    @CallSuper
    public void restoreBottom() {
        InterfaceC1072h.impl().ifPresent(new i1(7));
    }

    public abstract void resumePreview();

    public void resumePreviewInWorkThread() {
        updatePreferenceInWorkThread(new int[0]);
    }

    @JacocoForceIgnore
    public void sendOpenFailMessage() {
    }

    @Override // com.android.camera.module.J
    public void sendZoomQuickEvent(float f10, int i10) {
        N9.f.i(7, Float.valueOf(f10), Integer.valueOf(i10));
    }

    @Override // com.android.camera.module.J
    public void setActualCameraId(int i10) {
        this.mCameraManager.setActualCameraId(i10);
    }

    public void setAiAudioZoomLvManually(float f10) {
    }

    @Override // com.android.camera.module.J
    public void setCameraCookie(HandlerThreadC1434a.b bVar) {
        if (bVar != null) {
            Iterator<HandlerThreadC1434a.C0197a> it = bVar.b().iterator();
            while (it.hasNext()) {
                P5.Z z4 = it.next().e;
                Log.d(TAG, "enumerating: " + z4, new Object[0]);
                if (z4 != null) {
                    int actualCameraId = this.mCameraManager.getActualCameraId();
                    int i10 = z4.f6950a;
                    if (i10 == actualCameraId) {
                        Log.i(TAG, "Module onCreate setCameraDevice=" + z4 + ", cameraId=" + i10, new Object[0]);
                        setCameraDevice(z4);
                    }
                }
            }
        }
    }

    @Override // com.android.camera.module.J
    @MainThread
    public final void setDeparted() {
        Log.d(TAG, "setDeparted", new Object[0]);
        Disposable disposable = this.mUpdateWorkThreadDisposable;
        if (disposable != null) {
            disposable.dispose();
            this.mUpdateWorkThreadDisposable = null;
        }
        Disposable disposable2 = this.mInitSaliencyCheckerDisposable;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.mInitSaliencyCheckerDisposable.dispose();
        }
        B3.b bVar = this.mAsdInterceptorChain;
        if (bVar != null) {
            Bg.l.u(CameraSchedulers.sASDScheduler, new O1(bVar, 2));
        }
        this.mModuleStateMgr.y(true);
        this.mCameraManager.setFrameAvailable(false);
    }

    public void setDisEnableAsdChain(boolean z4) {
        B3.b bVar = this.mAsdInterceptorChain;
        if (bVar != null) {
            bVar.e = z4;
        }
    }

    @WorkerThread
    public void setEvValue() {
        if (this.mModuleStateMgr.w()) {
            if (this.mCameraManager.T() == 2) {
                this.mCameraManager.N().i(false);
                return;
            }
            if (this.mCameraManager.T() == 1 || this.mCameraManager.T() == 3) {
                Log.d(TAG, "[VideoSwitch] setEvValue: mCameraManager.getEvValue() = " + this.mCameraManager.S(), new Object[0]);
                this.mCameraManager.N().E(this.mCameraManager.S());
                if (this.mCameraManager.T() == 1) {
                    this.mCameraManager.N().i(this.mCameraManager.S() != 0);
                }
                updateEvValueForHdrColorReproduction(this.mCameraManager.S());
            }
        }
    }

    public void setFlashMode(String str) {
        if (isDeviceAndModuleAlive()) {
            Log.d(TAG, N2.g("flashMode: ", str), new Object[0]);
            this.mCameraManager.r().C0((com.android.camera.data.data.h.t1(ThermalDetector.b.f12739a.f12734c) && ((b0.D) Z.a.a().v(b0.D.class)).b) ? 0 : Ch.j.i(0, str));
            updateFrontSoftLightStyle(str);
        }
    }

    public void setFocusDistance(Float f10) {
    }

    public void setFocusDistanceByGear() {
        float fCalculateScrollFocusDistance = calculateScrollFocusDistance(this.mCameraManager.getCapabilities(), this.mCameraManager.s0(), this.mCameraManager.h());
        P5.G gN = this.mCameraManager.N();
        gN.I(0);
        gN.H(fCalculateScrollFocusDistance);
    }

    public void setFrameAvailable(boolean z4) {
        Log.d(TAG, A.O.b("setFrameAvailable ", z4), new Object[0]);
        this.mCameraManager.setFrameAvailable(z4);
        if (z4) {
            this.mHandler.post(new E1(this, 17));
        }
    }

    public void setNormalHDRTargetState(boolean z4) {
    }

    public void setParameter(C3364a c3364a) {
        setModuleCallback(c3364a.f28515a);
        this.mModuleIndex = c3364a.b;
        checkScreenOrientation(c3364a.f28516c);
        preTransferOrientation(c3364a.d, c3364a.e);
        this.mModuleDevice = c3364a.f28517f;
        this.mCameraManager.J(c3364a.f28518g);
    }

    @Override // s3.InterfaceC3313i
    public void setRectAndUIStyle(Rect rect, Rect rect2, int i10) {
        this.mModuleStateMgr.a(rect);
        this.mModuleStateMgr.L(rect2);
        this.mModuleStateMgr.b(rect2);
    }

    public void setSendFaceViewRect(boolean z4) {
        this.mIsSendFaceViewRect = z4;
    }

    public void setSunriseSunsetTimestampByCurrentLocation(Location location, boolean z4) {
        boolean z7;
        b.C0384b c0384bA = q3.b.j().f27599a.a(location);
        if (c0384bA != null) {
            P5.G gN = this.mCameraManager.N();
            long j10 = c0384bA.f27601a;
            long j11 = c0384bA.b;
            P5.H h10 = gN.f6521a;
            boolean z10 = true;
            if (h10.f6587I2 != j10) {
                h10.f6587I2 = j10;
                z7 = true;
            } else {
                z7 = false;
            }
            Log.d("CameraConfigManager", "setSunriseTimestamp " + j10 + " changed=" + z7, new Object[0]);
            if (z7) {
                gN.c().ifPresent(new C1023u(gN, 4));
            }
            P5.H h11 = gN.f6521a;
            if (h11.f6591J2 != j11) {
                h11.f6591J2 = j11;
            } else {
                z10 = false;
            }
            Log.d("CameraConfigManager", "setSunsetTimestamp " + j11 + " changed=" + z10, new Object[0]);
            if (z10) {
                gN.c().ifPresent(new C1025v(gN, 5));
            }
            if (z4) {
                resumePreviewInWorkThread();
            }
        }
    }

    public void setTrackRect(Rect rect, int i10) {
    }

    public void setupCameraConfigForSessionIfNeed(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities == null || !capabilities.m0(C2217j.f21165T.b())) {
            return;
        }
        interfaceC3314j.N().f6521a.f6625S1 = (com.android.camera.data.data.v.W() ? com.android.camera.data.data.h.U() : com.android.camera.data.data.h.K()) == 0 ? 0 : 1;
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public boolean shouldCaptureDirectly() {
        return false;
    }

    public boolean shouldCheckSatFallbackState() {
        return false;
    }

    @JacocoForceIgnore
    public boolean shouldReleaseLater() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void showAutoHibernationTip() {
        boolean z4 = C3593b.f29847h;
        c1.impl().ifPresent(new C0712n1(C3593b.C0436b.f29857a.e.u1() ? t9.c.auto_hibernation_enter_tip_v2 : t9.c.auto_hibernation_enter_tip, 2));
    }

    @JacocoForceIgnore
    public void showConfirmMessage(@StringRes final int i10, @StringRes final int i11) {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            if (this.mTitleId == i10 || this.mMessageId == i11) {
                return;
            } else {
                this.mDialog.dismiss();
            }
        }
        this.mTitleId = i10;
        this.mMessageId = i11;
        getActivityOpt().ifPresent(new Consumer() { // from class: com.android.camera.module.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f15645a.lambda$showConfirmMessage$19(i10, i11, (FragmentActivity) obj);
            }
        });
    }

    public boolean showFocusViewWhenCaf() {
        return !this.mModuleStateMgr.K();
    }

    @Override // F3.r.b
    public void startFocus() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (isDeviceAndModuleAlive() && this.mCameraManager.i0() && abstractC0984aR != null) {
            Log.v(TAG, "startFocus");
            if (this.mCameraManager.W()) {
                abstractC0984aR.W0(new FocusTask(1), this.mModuleIndex);
            } else {
                abstractC0984aR.q0();
            }
            if (this.mCameraManager.I0() != null) {
                this.mCameraManager.I0().u0(abstractC0984aR.W());
            }
        }
    }

    public void startTimerCapture(int i10) {
    }

    public void stopCameraSound() {
        if (!isNeedMute() && C0624s3.c()) {
            Log.d(TAG, "stop CameraSound: play ", new Object[0]);
            C0624s3 c0624s3A = C0624s3.a();
            c0624s3A.getClass();
            c0624s3A.f392g = Completable.create(new C0580j3(c0624s3A, 0)).subscribeOn(CameraSchedulers.sCameraSetupScheduler).subscribe(new C0585k3(), new C0590l3(0));
        }
    }

    public void stopFaceDetection(final boolean z4) {
        if (getModuleState().r() && getModuleState().D()) {
            if (!C3594c.f29863i || (this.mCameraManager.D() != 3 && this.mCameraManager.D() != 0)) {
                P5.G gN = this.mCameraManager.N();
                gN.getClass();
                Log.v("CameraConfigManager", "stopFaceDetection");
                P5.H h10 = gN.f6521a;
                if (h10.f6586I0) {
                    h10.f6586I0 = false;
                }
                gN.c().ifPresent(new C1012o(gN, 1));
            }
            getModuleState().I(false);
            InterfaceC1087o0.impl().ifPresent(new com.android.camera.features.mode.capture.f(7));
            Xb.A a10 = this.mPendingTasks;
            Action action = new Action() { // from class: com.android.camera.module.h
                @Override // io.reactivex.functions.Action
                public final void run() throws Exception {
                    this.f15654a.lambda$stopFaceDetection$36(z4);
                }
            };
            Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
            a10.getClass();
            kotlin.jvm.internal.l.f(scheduler, "scheduler");
            a10.d(TASK_ID_UPDATE_FACE_VIEW, action, scheduler, 0L);
            getModuleState().H(false);
        }
    }

    public int supportScreenOrientation(int i10) {
        return i10;
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public final void thermalConstrained() {
        Handler handler;
        if (this.mCallback.isActivityPaused() || (handler = this.mHandler) == null) {
            return;
        }
        handler.post(new D1(this, 17));
    }

    @NonNull
    @SuppressLint({"ClassSimpleName"})
    public String toString() {
        int actualCameraId = this.mCameraManager.r() == null ? -1 : this.mCameraManager.getActualCameraId();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(hashCode());
        sb2.append(": mid = ");
        androidx.concurrent.futures.a.h(sb2, this.mModuleIndex, ", cid = ", actualCameraId, ", created = ");
        sb2.append(isCreated());
        sb2.append(", departed = ");
        sb2.append(isDeparted());
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void trackGeneralInfo(boolean z4, C1497p c1497p, boolean z7, int i10, Boolean bool) {
        trackGeneralInfo(z4, c1497p, z7, i10, bool, null, null, null, null);
    }

    public void trackKeyShutterEvent(KeyEvent keyEvent, boolean z4, int i10) {
        boolean z7 = isRecording() || isRecordingPaused();
        boolean zY0 = com.android.camera.data.data.h.y0(getModuleIndex());
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_external";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Mb.a(z7, keyEvent, z4, i10, zY0));
        iVar.d();
    }

    @JacocoForceIgnore
    public void trackModeCustomInfo(v9.g gVar) {
    }

    public void trackPictureTaken(v9.g gVar) {
        int i10;
        String str;
        H.m mVar = gVar.f29236j;
        if (mVar != null && (i10 = mVar.b) != 11 && i10 != 12) {
            Ib.i iVarA = i.a.a("ai_watermark");
            H.m mVar2 = gVar.f29236j;
            iVarA.a(new Gb.a(i10, mVar2.f3225a, String.valueOf(mVar2.f3233l), String.valueOf(gVar.f29237k)));
            iVarA.d();
            Ib.i iVarA2 = i.a.a("ai_watermark");
            switch (i10) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                    str = "ai_watermark_manual";
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    str = "ai_watermark_ai";
                    break;
                default:
                    str = null;
                    break;
            }
            iVarA2.c(str, "ai_watermark_category");
            iVarA2.d();
        }
        trackModeCustomInfo(gVar);
    }

    @JacocoForceIgnore
    public void tryRemoveCountDownMessage() {
    }

    public void unRegisterModulePersistProtocol() {
        Log.d(TAG, "unRegisterModulePersist", new Object[0]);
    }

    public void unRegisterProtocol() {
        Log.d(TAG, "unRegisterProtocol", new Object[0]);
        getZoomManager().unRegisterProtocol();
        ((P.c) getApertureManager()).unRegisterProtocol();
        ((P.d) getExposureModeManager()).unRegisterProtocol();
    }

    public void updateAntiBanding(String str) {
        if (isDeviceAndModuleAlive()) {
            int i10 = Ch.j.i(3, str);
            C0996g capabilities = this.mCameraManager.getCapabilities();
            if (capabilities.f7394u0 == null) {
                capabilities.f7394u0 = (int[]) capabilities.d.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES);
            }
            if (C1113c.d(capabilities.f7394u0, i10)) {
                Log.d(TAG, N2.g("antiBanding: ", str), new Object[0]);
                this.mCameraManager.N().n(i10);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernation() {
        ((C3305a) this.mAppStateMgr).e = com.android.camera.data.data.h.f0(this.mModuleIndex);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public void updateAutoHibernationFirstRecordingTime() {
    }

    public void updateCameraScreenNailSize(int i10, int i11) {
        Log.d(TAG, B2.e(i10, i11, "updateCameraScreenNailSize: ", "x"), new Object[0]);
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Z(i10, i11);
        }
    }

    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public void updateCloseFocus() {
        this.mModuleStateMgr.u(com.android.camera.data.data.v.C(this.mModuleIndex));
        this.mCameraManager.N().r(this.mModuleStateMgr.P());
        this.mCameraManager.N().r(com.android.camera.data.data.v.C(this.mModuleIndex));
        int i10 = this.mModuleIndex;
        if (i10 != 162 || com.android.camera.data.data.v.C(i10)) {
            return;
        }
        com.android.camera.data.data.v.o0(this.mModuleIndex, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public void updateESPDisplay() {
        if (((C1335z) Z.a.a().v(C1335z.class)).f11328a != 0) {
            this.mCameraManager.N().A(com.android.camera.data.data.j.I());
        } else {
            this.mCameraManager.N().A(false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportHighDynamicColorRepFromFilter", type = 2)
    public void updateEvValueForHdrColorReproduction(int i10) {
    }

    @JacocoForceIgnore
    public void updateFlashPreference() {
    }

    public void updateFocusAreaForAF(int i10, int i11) {
        K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || !this.mModuleStateMgr.w() || this.mCameraManager.r() == null) {
            Log.e(TAG, "updateFocusAreaForAF: isAlive false", new Object[0]);
            return;
        }
        boolean zIsSupportAFSaliency = isSupportAFSaliency();
        if (zIsSupportAFSaliency) {
            this.mCameraManager.I0().m0(Ag.c.u(this.mCameraManager.G0(), ((C3305a) this.mAppStateMgr).f28147c, 90), this.mCameraManager.I0().D0());
        }
        Rect rectT0 = getCameraManager().t0();
        Rect rectD = C0998h.d(this.mCameraManager.getCapabilities());
        this.mCallback.zh().i(this.mCameraManager.I0().n0(rectT0, rectD) != null);
        if (zIsSupportAFSaliency) {
            P5.G gN = this.mCameraManager.N();
            MeteringRectangle[] meteringRectangleArrT0 = this.mCameraManager.I0().t0(i10, i11, rectT0, rectD, true, false);
            gN.getClass();
            Log.v("CameraConfigManager", "setSaliencyOriginAFRegions");
            P5.H h10 = gN.f6521a;
            if (!Arrays.equals(h10.d, meteringRectangleArrT0)) {
                h10.d = meteringRectangleArrT0;
                gN.c().ifPresent(new C1004k(gN, 4));
            }
        }
        this.mCameraManager.N().f(this.mCameraManager.I0().t0(i10, i11, rectT0, rectD, true, zIsSupportAFSaliency));
        if (zIsSupportAFSaliency) {
            this.mCameraManager.N().S(this.mCameraManager.I0().o0());
        }
        this.mCameraManager.r().W0(new FocusTask(1), this.mModuleIndex);
    }

    public void updateFocusDistance() {
        this.mCameraManager.L0().ifPresent(new C1544g(this, 1));
    }

    @JacocoIgnore(ignore = false, key = "isSupportFoldState", type = 2)
    public void updateFoldState() {
        this.mCameraManager.N().c().ifPresent(new T3(Q1.e.c().a(), 3));
    }

    public void updateModuleRelated() {
        this.mCameraManager.r().K0(this.mModuleIndex, this.mCameraManager.G0());
    }

    public void updateOpMode() {
        int operatingMode = getOperatingMode();
        if (!F3.f.T().f2680a.b()) {
            C0996g.a aVar = C0996g.f7052S6;
            StringBuilder sbG = Mf.f.g(operatingMode, "setsOperatingMode mode = ", ", sOperatingMode = ");
            sbG.append(C0996g.f7053T6);
            Log.w("CameraCapabilities", sbG.toString(), new Object[0]);
            C0996g.f7053T6 = operatingMode;
            return;
        }
        SparseArray<C0996g> sparseArrayQ = F3.f.T().f2680a.Q();
        if (sparseArrayQ == null || sparseArrayQ.size() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < sparseArrayQ.size(); i10++) {
            C0998h.M3(operatingMode, sparseArrayQ.valueAt(i10));
        }
    }

    @Override // s3.InterfaceC3313i
    public final void updatePreferenceInWorkThread(int... iArr) {
        Disposable disposable = this.mUpdateWorkThreadDisposable;
        if (disposable == null || disposable.isDisposed()) {
            Log.d(TAG, "the mUpdateWorkThreadDisposable is not available." + this.mUpdateWorkThreadDisposable + ". " + this, new Object[0]);
            return;
        }
        LogC.v(TAG, "types:" + Arrays.toString(iArr) + ", " + this, new Object[0]);
        this.mUpdateWorkThreadEmitter.onNext(iArr);
    }

    @Override // s3.InterfaceC3313i
    public final void updatePreferenceTrampoline(int... iArr) {
        for (int i10 : iArr) {
            consumePreference(i10);
        }
    }

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    @CallSuper
    public void updatePreviewSurface() {
        checkDisplayOrientation();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void updateSessionParams() {
        if (this.mCameraManager.r() == null) {
            return;
        }
        updateSessionParams(this.mCameraManager);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSunriseTime", type = 2)
    public void updateSunriseSunsetTimestamp() {
        C0996g capabilities;
        if (!isSupportSunriseSunset()) {
            Log.d(TAG, "current module does not support SunriseSunsetTimestamp", new Object[0]);
            return;
        }
        C0996g capabilities2 = this.mCameraManager.getCapabilities();
        if ((capabilities2 == null || !capabilities2.B0(d6.s.f21383k3.b())) && ((capabilities = this.mCameraManager.getCapabilities()) == null || !capabilities.B0(d6.s.f21388l3.b()))) {
            return;
        }
        Location locationC = q3.b.j().f27599a.c();
        setSunriseSunsetTimestampByCurrentLocation(locationC, false);
        if (locationC == null) {
            q3.b.j().d(this.mLocationReceivedListener);
        }
    }

    @JacocoForceIgnore
    public void updateThermalLevel() {
        this.mCameraManager.U0();
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public void updateTrackFocus() {
        this.mModuleStateMgr.m(isTrackFocusOn());
        P5.G gN = this.mCameraManager.N();
        boolean zK = this.mModuleStateMgr.K();
        gN.getClass();
        Log.d("CameraConfigManager", "setTrackFocusEnable " + zK, new Object[0]);
        P5.H h10 = gN.f6521a;
        if (h10.f6598L2 != zK) {
            h10.f6598L2 = zK;
            gN.c().ifPresent(new C1019s(gN, 0));
        }
        P5.G gN2 = this.mCameraManager.N();
        boolean zK0 = com.android.camera.data.data.o.k0(this.mModuleIndex);
        gN2.getClass();
        Log.d("CameraConfigManager", "setTrackFocusFeatureEnable " + zK0, new Object[0]);
        P5.H h11 = gN2.f6521a;
        if (h11.f6610O2 != zK0) {
            h11.f6610O2 = zK0;
        }
    }

    public void updateUltraWideLDC() {
        P5.G gN = this.mCameraManager.N();
        boolean zShouldApplyUltraWideLDC = shouldApplyUltraWideLDC();
        gN.getClass();
        Log.v("CameraConfigManager", "setUltraWideLDC: " + zShouldApplyUltraWideLDC);
        P5.H h10 = gN.f6521a;
        if (h10.f6553B0 != zShouldApplyUltraWideLDC) {
            h10.f6553B0 = zShouldApplyUltraWideLDC;
            gN.c().ifPresent(new P5.B(gN, 3));
        }
        C0996g capabilities = this.mCameraManager.getCapabilities();
        if (capabilities == null || !capabilities.B0(d6.s.f21369i1.b())) {
            return;
        }
        P5.G gN2 = this.mCameraManager.N();
        boolean zN0 = com.android.camera.data.data.o.n0();
        gN2.getClass();
        Log.v("CameraConfigManager", "setSATUltraWideLDC: " + zN0);
        gN2.c().ifPresent(new C0620s(zN0, 2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void trackGeneralInfo(boolean z4, C1497p c1497p, boolean z7, int i10, Boolean bool, String str, Boolean bool2, Long l8, Integer num) {
        String str2 = (String) getModuleCallbackOpt().map(new C0598n1(16)).map(new C0714o0(18)).orElse(null);
        boolean z10 = false;
        Integer num2 = (Integer) getModuleCallbackOpt().map(new A.J(16)).map(new C0611q(16)).orElse(0);
        num2.getClass();
        a.C0028a c0028a = new a.C0028a();
        c0028a.f2175v = com.android.camera.data.data.v.E();
        c0028a.f2157a = z4;
        c0028a.b = z7;
        c0028a.f2158c = this.mModuleIndex;
        c0028a.d = getModuleState().t();
        c0028a.e = Z.a.f().K();
        c0028a.f2159f = getActualCameraId();
        c0028a.f2160g = c1497p;
        c0028a.f2161h = Boolean.valueOf(getMutexModePicker().a());
        c0028a.f2162i = getModuleState().k();
        c0028a.f2163j = this.mCameraSetting.y6();
        c0028a.f2164k = Integer.valueOf(this.mCameraManager.N().f6521a.f6687h3);
        c0028a.f2165l = bool;
        c0028a.f2166m = Integer.valueOf(getTrackInfo().f20664a);
        c0028a.f2167n = str2;
        c0028a.f2168o = num2;
        c0028a.f2169p = Integer.valueOf(i10);
        if (C0998h.O1(F3.f.T().P()) && Z.a.f().O()) {
            z10 = true;
        }
        c0028a.f2170q = Boolean.valueOf(z10);
        c0028a.f2171r = str;
        c0028a.f2172s = bool2;
        c0028a.f2173t = l8;
        c0028a.f2174u = num;
        c0028a.f2176w = C0998h.O2(this.mCameraManager.getCapabilities());
        E4.a aVarA = c0028a.a();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_capture";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(aVarA);
        iVar.d();
    }

    public void updateSessionParams(InterfaceC3314j interfaceC3314j) {
        setupCameraConfigForSessionIfNeed(interfaceC3314j);
        this.mModuleDevice.g(interfaceC3314j);
    }
}
