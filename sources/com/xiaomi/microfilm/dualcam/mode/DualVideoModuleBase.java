package com.xiaomi.microfilm.dualcam.mode;

import A.A;
import A.B;
import A.B2;
import A.C0551e;
import A.C0557f0;
import A.C0559f2;
import A.C0565g3;
import A.C0576j;
import A.C0580j3;
import A.C0592m0;
import A.C0606p;
import A.C0607p0;
import A.C0611q;
import A.C0635v;
import A.E1;
import A.E2;
import A.G2;
import A.H0;
import A.M;
import A.M2;
import A.O;
import A.O1;
import A.P1;
import A.RunnableC0549d2;
import A.RunnableC0556f;
import A.T0;
import A.X3;
import A.Y0;
import A3.C0690h1;
import A3.C0696j;
import A3.C0709m1;
import A3.C0714o0;
import A3.C0740x0;
import A3.V;
import F3.s;
import Ge.a;
import Hb.a;
import L0.C0916h;
import L0.C0917i;
import L0.C0918j;
import L0.C0919k;
import L0.C0928u;
import L0.C0929v;
import L0.EnumC0933z;
import L0.G;
import L0.H;
import L0.InterfaceC0915g;
import L0.P;
import L0.T;
import L0.X;
import L0.Z;
import L0.d0;
import M0.f;
import O1.C0969c;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import V3.A0;
import V3.B0;
import V3.F0;
import V3.I;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.O0;
import V3.Q0;
import V3.R0;
import V3.V0;
import V3.Z0;
import V3.c1;
import V3.e1;
import V3.f1;
import V3.i1;
import Xb.C1113c;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import ca.HandlerThreadC1434a;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.C1481b;
import com.android.camera.fragment.RunnableC1502f;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.C1540c;
import com.android.camera.module.VideoBase;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera.module.video.u;
import com.android.camera2.compat.theme.custom.mm.top.C1617k;
import com.android.camera2.compat.theme.custom.mm.top.g1;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d6.C2215h;
import d6.J;
import d6.K;
import defpackage.C0491;
import defpackage.C0509;
import f0.C2289B;
import f0.h0;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.Disposable;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import miuix.animation.Folme;
import miuix.animation.utils.VelocityMonitor;
import o3.m;
import o3.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import s3.InterfaceC3314j;
import tb.C3377a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DualVideoModuleBase extends VideoBase implements f1, I0.a, I0.b {
    protected C0557f0 mAudioMonitorPlayer;
    private volatile int mCurrentTapId;
    protected boolean mHasMiniComposeType;
    protected boolean mKeepRecorderWhenSwitching;
    protected boolean mMainFrameIsAvailable;
    protected H0.f mMultiRecorderManager;
    private int mRecorderPausedTimes;
    private int mRecorderResumeTimes;
    protected I0.d mRemoteOnlineController;
    private int mRenderCaptureTimes;
    private X mRenderManager;
    private Z mRenderTrigger;
    protected N0.b mRotateAnimator;
    private boolean mSubFocusAreaSupported;
    private F3.r mSubFocusManager;
    protected long mVideoRecordTime;
    private boolean mSubFrameReady = false;
    private boolean mCoverAnimNeed = true;
    protected boolean mIsStopKaraoke = false;
    public boolean mRecorderBusy = false;
    private boolean mTouchViewAdded = false;
    private InterfaceC3314j mSubCameraManager = createCameraManager();
    private final AbstractC0984a.f mFocusCallback = new AbstractC0984a.f() { // from class: com.xiaomi.microfilm.dualcam.mode.o
        @Override // P5.AbstractC0984a.f
        public final void onFocusStateChanged(FocusTask focusTask) {
            this.f18760a.lambda$new$0(focusTask);
        }
    };

    public class a {
        public a() {
        }
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$initDualVideoController$26(Landroid/view/ViewGroup;)V */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addViewForGestureRecognize, reason: merged with bridge method [inline-methods] */
    public void lambda$initDualVideoController$26(ViewGroup viewGroup) {
        N0.c cVar = new N0.c(viewGroup.getContext());
        cVar.setListener(new C0580j3(this, 8));
        viewGroup.addView(cVar, new RelativeLayout.LayoutParams(-1, -1));
        this.mTouchViewAdded = true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public static void applyZoomForDevices(@NonNull AbstractC0984a abstractC0984a) {
        v.g().b.a().stream().filter(new S0.e(abstractC0984a, 2)).forEach(new C0740x0(abstractC0984a, 27));
    }

    private void enableMainSource() {
        if (this.mMainFrameIsAvailable) {
            return;
        }
        this.mMainFrameIsAvailable = true;
        getRenderManager().ifPresent(new i1(26));
    }

    private Optional<s> getFocusManager(int i10) {
        return i10 == this.mCameraManager.r().f6950a ? Optional.ofNullable(this.mCameraManager.I0()) : ((Boolean) getSubCamera2Device().map(new R3.n(i10, 1)).orElse(Boolean.FALSE)).booleanValue() ? Optional.ofNullable(this.mSubFocusManager) : Optional.empty();
    }

    private Optional<InterfaceC1087o0> getMainContent() {
        return InterfaceC1087o0.impl();
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    private Optional<A0> getModeSelector() {
        return A0.impl();
    }

    private int getOperatingMode(AbstractC0984a abstractC0984a) {
        if (abstractC0984a.R()) {
            return 32777;
        }
        C0996g c0996gP = abstractC0984a.p();
        if (c0996gP == null) {
            return 32772;
        }
        if (c0996gP.f7127J0 == null) {
            J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21073n;
            if (c0996gP.B0(j10.b())) {
                Boolean bool = (Boolean) K.g(c0996gP.d, j10, K.f20871a);
                c0996gP.f7127J0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996gP.f7127J0 = Boolean.FALSE;
            }
        }
        if (c0996gP.f7127J0.booleanValue()) {
            return ArcWideSelfieDef.ResultCode.AWS_WARN_DEVICE_ROTATE;
        }
        return 32772;
    }

    private void initDualVideoController() {
        if (this.mTouchViewAdded) {
            return;
        }
        g.a.f8386a.d(B0.class).ifPresent(new H0(this, 23));
    }

    private void initRenderTrigger() {
        this.mRenderTrigger = new Z(getModuleCallback().Cf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$addOrDelRemoteConfig$59(f.a aVar) {
        return aVar.f5074c == 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean lambda$addViewForGestureRecognize$28(MotionEvent motionEvent, final X x2) {
        boolean zAllMatch;
        boolean zBooleanValue;
        boolean z4 = true;
        z4 = true;
        z4 = true;
        z4 = true;
        z4 = true;
        int i10 = 0;
        InterfaceC3306b appStateMgr = getAppStateMgr();
        x2.getClass();
        Point pointG = X.g(new Point((int) motionEvent.getX(), (int) motionEvent.getY()), ((C3305a) appStateMgr).f28150h);
        synchronized (x2.f4537k) {
            zAllMatch = x2.f4536j.stream().filter(new C0928u(z4 ? 1 : 0)).allMatch(new P(i10));
        }
        if (!zAllMatch || x2.b == null || x2.f4542p) {
            z4 = false;
        } else {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setLocation(pointG.x, pointG.y);
            if (motionEventObtain.getActionMasked() != 0) {
                zBooleanValue = false;
            } else {
                final int x6 = (int) motionEventObtain.getX();
                final int y10 = (int) motionEventObtain.getY();
                boolean z7 = C2797b.f22983a;
                if (z7) {
                    Log.d("RenderManager", B2.e(x6, y10, "handleScaling: touch point: ", " "), new Object[0]);
                }
                synchronized (x2.f4537k) {
                    try {
                        Optional<InterfaceC0915g> optionalFindFirst = x2.b.b(false).stream().filter(new Predicate() { // from class: L0.I
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                Rect rectI = ((InterfaceC0915g) obj).i(x2.f4543q);
                                if (rectI == null) {
                                    return false;
                                }
                                rectI.inset(-10, -10);
                                return rectI.contains(x6, y10);
                            }
                        }).findFirst();
                        if (z7) {
                            Log.d("RenderManager", "handleScaling item info: " + optionalFindFirst, new Object[0]);
                        }
                        zBooleanValue = ((Boolean) optionalFindFirst.map(new L0.J(x2, i10)).orElse(Boolean.FALSE)).booleanValue();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (zBooleanValue) {
                a aVar = x2.f4541o;
                DualVideoModuleBase dualVideoModuleBase = DualVideoModuleBase.this;
                dualVideoModuleBase.getRenderManager().ifPresent(new q(aVar, i10));
                if (dualVideoModuleBase.mCameraManager.I0() != null) {
                    dualVideoModuleBase.mCameraManager.I0().I0(7);
                }
                if (v.g().f21748a != 1 && C3294f.f28100f / C3294f.f28101g >= 1.6777778f) {
                    if (x2.b.b(true).stream().anyMatch(new L0.K(i10))) {
                        InterfaceC1064d.impl().ifPresent(new A(26));
                    } else {
                        InterfaceC1064d.impl().ifPresent(new B(24));
                    }
                }
                v.g().b.a().forEach(new H0(x2, 5));
                motionEventObtain.recycle();
            } else if (x2.b.f4617a.stream().anyMatch(new C0917i(z4 ? 1 : 0))) {
                C0929v c0929v = x2.b;
                c0929v.getClass();
                Log.d("CameraItemManager", "updateMiniWindowLocation: " + motionEventObtain.getActionMasked() + " " + motionEventObtain.getX() + " " + motionEventObtain.getY(), new Object[0]);
                int actionMasked = motionEventObtain.getActionMasked();
                if (actionMasked == 0) {
                    float x10 = motionEventObtain.getX();
                    float y11 = motionEventObtain.getY();
                    RectF rectF = new RectF(c0929v.b.a(L0.A.MINI));
                    Log.d("CameraItemManager", "updateMiniWindowLocation: " + rectF, new Object[0]);
                    if (rectF.contains(x10, y11)) {
                        H h10 = c0929v.b;
                        h10.b = true;
                        I2.p pVar = new I2.p(c0929v, z4 ? 1 : 0);
                        VelocityMonitor velocityMonitor = h10.f4511f;
                        velocityMonitor.clear();
                        Point pointB = h10.f4509a.b();
                        velocityMonitor.update(pointB.x, pointB.y);
                        h10.e = pVar;
                        H h11 = c0929v.b;
                        h11.f4510c = x10;
                        h11.d = y11;
                        motionEventObtain.recycle();
                    } else {
                        H h12 = c0929v.b;
                        if (h12.b) {
                            h12.b = false;
                            h12.b();
                        }
                        z4 = false;
                        motionEventObtain.recycle();
                    }
                } else if (actionMasked == 1) {
                    H h13 = c0929v.b;
                    if (h13.b) {
                        h13.b = false;
                        h13.b();
                    } else {
                        z4 = false;
                    }
                    motionEventObtain.recycle();
                } else {
                    if (actionMasked == 2) {
                        if (c0929v.b.b) {
                            int x11 = (int) (motionEventObtain.getX() - c0929v.b.f4510c);
                            float y12 = motionEventObtain.getY();
                            H h14 = c0929v.b;
                            int i11 = (int) (y12 - h14.d);
                            float x12 = motionEventObtain.getX();
                            float y13 = motionEventObtain.getY();
                            h14.f4510c = x12;
                            h14.d = y13;
                            H h15 = c0929v.b;
                            G g2 = h15.f4509a;
                            synchronized (g2) {
                                int i12 = g2.f4506a + x11;
                                g2.f4506a = i12;
                                int i13 = g2.b + i11;
                                g2.b = i13;
                                Rect rect = g2.d;
                                int i14 = rect.left;
                                if (i12 < i14) {
                                    g2.f4506a = i14;
                                }
                                int i15 = g2.f4506a;
                                int i16 = rect.right;
                                if (i15 > i16) {
                                    g2.f4506a = i16;
                                }
                                int i17 = rect.top;
                                if (i13 < i17) {
                                    g2.b = i17;
                                }
                                int i18 = g2.b;
                                int i19 = rect.bottom;
                                if (i18 > i19) {
                                    g2.b = i19;
                                }
                            }
                            h15.e.b();
                            Point pointB2 = h15.f4509a.b();
                            h15.f4511f.update(pointB2.x, pointB2.y);
                            Folme.useValue("xSpeed").setFlags(1L).setTo("xSpeed_tag", Integer.valueOf(pointB2.x));
                            Folme.useValue("ySpeed").setFlags(1L).setTo("ySpeed_tag", Integer.valueOf(pointB2.y));
                        }
                        motionEventObtain.recycle();
                    } else if (actionMasked != 3) {
                    }
                    z4 = false;
                    motionEventObtain.recycle();
                }
            } else if (x2.b.f4617a.stream().anyMatch(new C0917i(i10))) {
                C0929v c0929v2 = x2.b;
                c0929v2.getClass();
                Log.d("CameraItemManager", "selectItem: " + motionEventObtain.getAction(), new Object[0]);
                int actionMasked2 = motionEventObtain.getActionMasked();
                ArrayList<InterfaceC0915g> arrayList = c0929v2.f4617a;
                if (actionMasked2 == 0) {
                    int x13 = (int) motionEventObtain.getX();
                    int y14 = (int) motionEventObtain.getY();
                    for (InterfaceC0915g interfaceC0915g : arrayList) {
                        if (c0929v2.b.a(interfaceC0915g.q()).contains(x13, y14)) {
                            interfaceC0915g.a();
                        }
                    }
                } else if (actionMasked2 == 1 || actionMasked2 == 3) {
                    ((Boolean) arrayList.stream().filter(new C0918j((int) motionEventObtain.getX(), (int) motionEventObtain.getY(), i10)).findFirst().map(new C0919k(c0929v2, i10)).orElse(Boolean.FALSE)).getClass();
                    arrayList.stream().filter(new C0916h(i10)).forEachOrdered(new A.r(19));
                }
                motionEventObtain.recycle();
            } else {
                motionEventObtain.recycle();
                z4 = false;
            }
        }
        return Boolean.valueOf(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$addViewForGestureRecognize$29(final MotionEvent motionEvent) {
        return ((Boolean) getRenderManager().map(new Function() { // from class: com.xiaomi.microfilm.dualcam.mode.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f18756a.lambda$addViewForGestureRecognize$28(motionEvent, (X) obj);
            }
        }).orElse(Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$applyZoomForDevices$45(AbstractC0984a abstractC0984a, M0.i iVar) {
        return M0.f.f().a(iVar.f5079a) == abstractC0984a.f6950a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$applyZoomForDevices$46(M0.i iVar, f.a aVar) {
        return aVar.f5073a == iVar.f5079a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$applyZoomForDevices$47(AbstractC0984a abstractC0984a, f.a aVar) {
        P5.G gR = abstractC0984a.r();
        aVar.getClass();
        gR.e0(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$applyZoomForDevices$48(AbstractC0984a abstractC0984a, M0.i iVar) {
        M0.f.f().f5072a.stream().filter(new T(iVar, 2)).forEach(new P1(abstractC0984a, 22));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelFocus$17(boolean z4, AbstractC0984a abstractC0984a) {
        Log.d(this.TAG, O.b("cancelFocus: sub camera resetFocusMode = ", z4), new Object[0]);
        if (z4) {
            updateSubCameraFocusMode(3);
        }
        this.mCallback.zh().i(false);
        abstractC0984a.d(this.mModuleIndex);
        if (this.mCameraManager.D() != 3) {
            this.mCameraManager.j(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$checkDisplayOrientation$16(X x2) {
        x2.f4550y = ((C3305a) getAppStateMgr()).f28150h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configRecordingAudio$41(S3.e eVar) {
        eVar.E4(Global.getContext(), getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Boolean lambda$getFocusManager$22(int i10, AbstractC0984a abstractC0984a) {
        return Boolean.valueOf(i10 == abstractC0984a.f6950a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lambda$getZoomGroupForTrack$35(M0.i iVar) {
        return iVar.f5079a.f4496a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getZoomGroupForTrack$36(StringBuilder sb2, String str) {
        sb2.append(str);
        sb2.append(":");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasRemoteCamera$67(f.a aVar) {
        return aVar.a() == EnumC0933z.f4626c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initDualVideoController$27(B0 b02) {
        this.mHandler.post(new RunnableC0549d2(8, this, b02.getParent()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeCapabilities$4(AbstractC0984a abstractC0984a) {
        C0998h.M3(getOperatingMode(abstractC0984a), this.mSubCameraManager.getCapabilities());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$0(FocusTask focusTask) {
        if (1 == focusTask.f15663a) {
            Log.d(this.TAG, "focusTime=" + focusTask.c() + "ms focused=" + focusTask.d + " waitForRecording=" + this.mSubFocusManager.G0(), new Object[0]);
            InterfaceC1087o0.impl().get().w9(true);
            this.mSubFocusManager.p0(focusTask);
            this.mCallback.zh().h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$69() {
        updatePreferenceTrampoline(X.j.f9988h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAvailabilityStateChanged$62(I0.c cVar, J0.a aVar) {
        Log.d(this.TAG, "onAvailabilityStateChanged: " + cVar, new Object[0]);
        aVar.onAvailabilityStateChanged(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCameraAbnormal$37() {
        stopVideoRecording(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectivityStateChanged$64(String str, CompletableEmitter completableEmitter) throws Exception {
        this.mRemoteOnlineController.T(str, getRenderManager().get().d(M0.g.REMOTE_SOURCE, d0.e, completableEmitter));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectivityStateChanged$65() throws Exception {
        addOrDelRemoteConfig(true);
        switchRenderRemoteItem();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onInactive$52() {
        g.a.f8386a.d(B0.class).map(new C0607p0(29)).ifPresent(new Zc.c(22));
        this.mTouchViewAdded = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInactive$53(J0.a aVar) {
        Handler handler = this.mHandler;
        Objects.requireNonNull(aVar);
        handler.post(new RunnableC0556f(aVar, 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Boolean lambda$onPreviewSessionSuccess$31(CameraCaptureSession cameraCaptureSession, AbstractC0984a abstractC0984a) {
        return Boolean.valueOf(Integer.parseInt(cameraCaptureSession.getDevice().getId()) == abstractC0984a.f6950a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$onSingleTapUp$19(InterfaceC1072h interfaceC1072h) {
        return Boolean.valueOf(interfaceC1072h.handleBackStackFromTapDown(0, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onSingleTapUp$21(L0.A a10, Point point, boolean z4, s sVar) {
        sVar.C0(a10);
        sVar.onSingleTapUp(point.x, point.y, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerRenderManager$5(V3.G g2) {
        this.mRenderManager = g2.nc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$registerRenderManager$6(X x2) {
        x2.f4541o = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$registerRenderManager$7(SingleEmitter singleEmitter) throws Exception {
        singleEmitter.onSuccess(Integer.valueOf(((C3305a) this.mAppStateMgr).f28147c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerRenderManager$8(Integer num) throws Exception {
        getRenderManager().get().k(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$registerRenderManager$9(X x2) {
        x2.f4550y = ((C3305a) getAppStateMgr()).f28150h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetEvValue$25(AbstractC0984a abstractC0984a) {
        this.mSubCameraManager.N().E(0);
        this.mSubCameraManager.N().i(false);
        com.android.camera.data.data.j.g0();
        abstractC0984a.q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetRecordingAudio$42(S3.e eVar) {
        eVar.rd(Global.getContext(), getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEvValue$24(AbstractC0984a abstractC0984a) {
        if (this.mCameraManager.T() == 2) {
            this.mSubCameraManager.N().i(false);
        } else if (this.mCameraManager.T() == 1 || this.mCameraManager.T() == 3) {
            this.mSubCameraManager.N().E(this.mCameraManager.S());
            if (this.mCameraManager.T() == 1) {
                this.mSubCameraManager.N().i(this.mCameraManager.S() != 0);
            }
        }
        abstractC0984a.q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setFlashMode$2(X x2) {
        x2.f4549x = C3294f.b(37.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$1(X x2) {
        x2.k(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showModeSwitchLayout$11(boolean z4, A0 a02) {
        this.mHandler.post(new h(a02, z4, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$showOrHideBottom$30(boolean z4, InterfaceC1065d0 interfaceC1065d0) {
        o3.o oVar = new o3.o();
        m.a aVar = new m.a(1, z4 ? 6 : 5);
        aVar.f27096c = 241;
        aVar.d = 0;
        oVar.b(new o3.m(aVar));
        oVar.f27103c = new x();
        interfaceC1065d0.Bd(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Surface lambda$startPreviewSession$55(X x2) {
        M0.g gVar = M0.g.SUB_SOURCE;
        int i10 = d0.f4576a;
        return x2.d(gVar, F3.f.T().b0(((C2289B) Z.a.i().v(C2289B.class)).g().get(gVar).intValue()) ? d0.b : d0.f4577c, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPreviewSession$56(AbstractC0984a abstractC0984a) {
        abstractC0984a.i1((Surface) getRenderManager().map(new A3.H(22)).orElse(null), getOperatingMode(abstractC0984a), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopRecorder$43(SingleEmitter singleEmitter) throws Exception {
        this.mMultiRecorderManager.c(singleEmitter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopRecorder$44(Boolean bool) throws Exception {
        onMediaRecorderReleased();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$stopVideoRecording$39(X x2) {
        return Integer.valueOf(x2.f4546t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$stopVideoRecording$40(X x2) {
        C1439d.f().r();
        x2.getClass();
        Log.d("RenderManager", "stopRecording: ", new Object[0]);
        synchronized (x2.f4537k) {
            x2.f4533g = false;
            x2.f4530a = null;
            x2.i();
        }
        x2.f4546t = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchRemoteCamera$57(String str, CompletableEmitter completableEmitter) throws Exception {
        this.mRemoteOnlineController.T(str, getRenderManager().get().d(M0.g.REMOTE_SOURCE, d0.e, completableEmitter));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchRemoteCamera$58() throws Exception {
        addOrDelRemoteConfig(true);
        switchRenderRemoteItem();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchThumbnailFunction$13(boolean z4, InterfaceC1064d interfaceC1064d) {
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        activity.runOnUiThread(new RunnableC1502f(interfaceC1064d, z4, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryAnimBlackCover$61() {
        synchronized (this) {
            try {
                wait(50L);
            } catch (InterruptedException e) {
                Log.w(this.TAG, e);
            }
        }
        e1.impl().ifPresent(new a2.i(21));
        V3.X xA = V3.X.a();
        if (xA != null) {
            xA.U2();
        }
        getMainContent().ifPresent(new C1527n(21));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$unlockAEAF$23(AbstractC0984a abstractC0984a) {
        this.mSubFocusManager.f2733v = false;
        this.mSubCameraManager.N().d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateBeauty$49(AbstractC0984a abstractC0984a) {
        if (abstractC0984a.R()) {
            this.mSubCameraManager.N().q(this.mUserRecordSetting.f15719w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateFaceDetection$15(AbstractC0984a abstractC0984a) {
        if (abstractC0984a.R()) {
            this.mSubCameraManager.N().f0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateFpsRange$54(Range range, AbstractC0984a abstractC0984a) {
        this.mSubCameraManager.N().J(range);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateModuleRelated$51(AbstractC0984a abstractC0984a) {
        abstractC0984a.K0(this.mModuleIndex, F3.f.T().b0(abstractC0984a.f6950a) ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateMtkPipDevices$14(int[] iArr, AbstractC0984a abstractC0984a) {
        this.mSubCameraManager.N().f6521a.f6772z2 = iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateRemoteCameraUi$66(InterfaceC1064d interfaceC1064d) {
        interfaceC1064d.g1(this.mRemoteOnlineController.isStreaming());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$updateSubCameraFocusMode$32(int i10, AbstractC0984a abstractC0984a) {
        if (abstractC0984a.p() == null) {
            Log.w(this.TAG, K2.j.g(i10, "updateSubCameraFocusMode: focusMode = ", ", but device is null..."), new Object[0]);
        } else if (C1113c.d(abstractC0984a.p().Y(), i10)) {
            this.mSubCameraManager.N().I(i10);
        }
    }

    private void onMediaRecorderReleased() {
        this.mRecorderBusy = false;
        C1540c.a();
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.stop_video_recording"));
        keepScreenOnAwhile();
    }

    private void registerRecorderManager() {
        S3.g gVar = g.a.f8386a;
        if (((V0) gVar.c(V0.class)) == null) {
            com.android.camera.module.K moduleCallback = getModuleCallback();
            if (getActivity() == null) {
                return;
            } else {
                moduleCallback.H4().f(V0.class);
            }
        }
        H0.f fVarWa = ((V0) gVar.c(V0.class)).Wa(this.mCallback.L2());
        this.mMultiRecorderManager = fVarWa;
        this.mRecordRuntimeInfo.f15799f = fVarWa.a();
        this.mRecordRuntimeInfo.f15797a = this.mMultiRecorderManager.b();
    }

    private void registerRemoteService() {
        if (Q0.a() == null) {
            getModuleCallback().H4().f(Q0.class);
        }
        if (dc.b.a()) {
            this.mRemoteOnlineController = (I0.d) Q0.a();
        }
    }

    @SuppressLint({"CheckResult"})
    private void registerRenderManager() {
        S3.g gVar = g.a.f8386a;
        if (!gVar.d(V3.G.class).isPresent()) {
            com.android.camera.module.K moduleCallback = getModuleCallback();
            if (getActivity() == null) {
                return;
            } else {
                moduleCallback.H4().f(V3.G.class);
            }
        }
        int i10 = 1;
        gVar.d(V3.G.class).ifPresent(new e(this, i10));
        getRenderManager().ifPresent(new f(this, i10));
        Single.create(new androidx.constraintlayout.core.state.a(this)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Tc.f(this, 3));
        getRenderManager().ifPresent(new k(this, 1));
        getModuleCallback().Cf().D(getRenderManager().get());
        getModuleCallback().G(false);
    }

    private void setSubFocusSize(Size size) {
        F3.r rVar = this.mSubFocusManager;
        if (rVar == null) {
            return;
        }
        rVar.q0(size.getWidth(), size.getHeight());
        this.mSubFocusManager.Z(size.getWidth(), size.getHeight());
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    private void showSetupWizard() {
        if (dc.b.a()) {
            com.android.camera.module.K moduleCallback = getModuleCallback();
            FragmentActivity activity = getActivity();
            if (moduleCallback == null || activity == null || activity.isFinishing()) {
                return;
            }
            if (!pb.b.d(Global.getContext()) || !pb.b.b()) {
                moduleCallback.mf("RemoteOnlineTipsDialogFragment");
                return;
            }
            I0.d dVar = this.mRemoteOnlineController;
            if (dVar != null) {
                Optional.ofNullable(dVar.f3648l).ifPresent(new com.android.camera.features.mode.capture.i(17));
            }
        }
    }

    private void startMainPreviewSession() {
        Log.d(this.TAG, "startPreviewSession", new Object[0]);
        if (isDeviceAndModuleAlive()) {
            checkDisplayOrientation();
            this.mCameraManager.r().D0(this);
            this.mCameraManager.r().O0(this.mCameraManager.L());
            Surface surfaceA = this.mCallback.getSurfaceTexture().a();
            this.mModuleStateMgr.n(this.mCallback.h0());
            this.mCameraManager.r().i1(surfaceA, getOperatingMode(this.mCameraManager.r()), this);
            this.mCameraManager.I0().y0();
            this.mPreviewing = true;
        }
    }

    private void startPreviewSession() {
        startMainPreviewSession();
        getRenderManager().ifPresent(new C1527n(14));
        initDualVideoController();
        getSubCamera2Device().ifPresent(new f(this, 0));
    }

    @SuppressLint({"CheckResult"})
    private void stopRecorder() {
        Single.create(new C0559f2(this, 7)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Y0(this, 7));
        doLaterReleaseIfNeed();
    }

    private void trackDualVideo() {
        if (getRenderManager().isPresent()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
            trackUnSupportChooseDualVideo();
        }
    }

    private void updateFaceDetection() {
        getSubCamera2Device().ifPresent(new j(this, 0));
        if (this.mCameraManager.r().R()) {
            this.mCameraManager.N().f0();
        }
    }

    private void updateFpsRange() {
        boolean z4 = C3593b.f29847h;
        Range<Integer> rangeCreate = C3593b.C0436b.f29857a.e.o5() ? Range.create(24, 24) : Range.create(30, 30);
        this.mCameraManager.N().J(rangeCreate);
        getSubCamera2Device().ifPresent(new C0551e(3, this, rangeCreate));
    }

    private void updateMtkPipDevices() {
        if (C3594c.f29863i) {
            ConcurrentHashMap<M0.g, Integer> concurrentHashMapH = v.g().h();
            int iIntValue = concurrentHashMapH.get(M0.g.MAIN_SOURCE).intValue();
            int[] iArr = {concurrentHashMapH.get(M0.g.SUB_SOURCE).intValue(), iIntValue};
            if (iArr[0] < 0 || iIntValue < 0) {
                int actualCameraId = this.mCameraManager.getActualCameraId();
                int actualCameraId2 = this.mSubCameraManager.getActualCameraId();
                Log.d(this.TAG, "onCameraOpened ids: " + Arrays.toString(iArr) + ", id: " + actualCameraId + ", subId: " + actualCameraId2, new Object[0]);
                if (actualCameraId > 0 && actualCameraId2 > 0) {
                    iArr = new int[]{actualCameraId, actualCameraId2};
                }
            }
            getSubCamera2Device().ifPresent(new S0.c(4, this, iArr));
            this.mCameraManager.N().f6521a.f6772z2 = iArr;
        }
    }

    private void updateSubCameraFocusMode(int i10) {
        getSubCamera2Device().ifPresent(new T1.b(this, i10, 3));
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void addOrDelRemoteConfig(boolean z4) {
        boolean zAnyMatch = M0.f.f().f5072a.stream().anyMatch(new C0709m1(3));
        if (z4 && !zAnyMatch) {
            M0.f fVarF = M0.f.f();
            synchronized (fVarF) {
                if (!fVarF.f5072a.stream().anyMatch(new H0.b(3))) {
                    ArrayList<f.a> arrayList = fVarF.f5072a;
                    arrayList.add(new f.a(M0.f.d(arrayList.size()), 1000, "remote"));
                }
            }
        } else if (z4 || !zAnyMatch) {
            Log.d(this.TAG, "addOrDelRemoteConfig: miss match info!", new Object[0]);
        } else {
            M0.f fVarF2 = M0.f.f();
            synchronized (fVarF2) {
                fVarF2.f5072a.removeIf(new C0565g3(3));
            }
        }
        if (z4) {
            v.g().k(1);
        }
    }

    @Override // com.android.camera.module.VideoBase
    public void addVideoTrackParams(a.C0047a c0047a) {
        h0 h0Var = (h0) Z.a.i().v(h0.class);
        c0047a.f3430a.f3418l = h0Var != null ? h0Var.isSwitchOn(this.mModuleIndex) : false;
        u uVar = this.mRecordRuntimeInfo;
        uVar.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis() - uVar.f15798c;
        if (uVar.f15797a) {
            jUptimeMillis = uVar.b;
        }
        c0047a.f3430a.f3417k = this.mUserRecordSetting.e(this.mModuleIndex, jUptimeMillis) / 1000;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, F3.r.b
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void cancelFocus(boolean z4) {
        Log.d(this.TAG, "cancelFocus: isDeviceAndModuleAlive=" + isDeviceAndModuleAlive() + ", isFrameAvailable=" + this.mCameraManager.i0() + ", resetFocusMode=" + z4, new Object[0]);
        if (!isDeviceAndModuleAlive() || !this.mCameraManager.i0()) {
            Log.e(this.TAG, "cancelFocus: device not alive or frame not available", new Object[0]);
        } else if (this.mCurrentTapId == this.mCameraManager.r().f6950a) {
            super.cancelFocus(z4);
        } else {
            getSubCamera2Device().ifPresent(new p(this, z4, 0));
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void checkDisplayOrientation() {
        if (isCreated()) {
            super.checkDisplayOrientation();
            getRenderManager().ifPresent(new g(this, 0));
            F3.r rVar = this.mSubFocusManager;
            if (rVar != null) {
                rVar.f0(this.mCameraManager.l());
            }
        }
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
        getSubCamera2Device().ifPresent(new com.android.camera.features.mode.capture.j(22));
    }

    public void configRecordingAudio() {
        this.mCameraManager.a1(true);
        S3.e.impl().ifPresent(new g1(this, 2));
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 3) {
            getCameraManager().F(false);
        } else if (i10 == 19) {
            updateFpsRange();
        } else if (i10 == 24) {
            getZoomManager().v2();
        } else if (i10 == 31) {
            updateVideoStabilization();
        } else if (i10 == 55) {
            updateModuleRelated();
        } else if (i10 == 95) {
            initializeMetaDataCallback(this);
        } else if (i10 == 104) {
            getApertureManager().s();
        } else if (i10 == 114) {
            getExposureModeManager().m();
        } else if (i10 == 51966) {
            updateSessionParams();
        } else if (i10 == 9) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            updateAntiBanding(com.android.camera.data.data.o.b());
        } else if (i10 != 10) {
            switch (i10) {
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
                        case 138:
                            updateESPDisplay();
                            break;
                        case 139:
                            updateOpMode();
                            break;
                        case 140:
                            updateSunriseSunsetTimestamp();
                            break;
                        default:
                            return super.consumePreference(i10);
                    }
                    break;
            }
        } else {
            updateFlashPreference();
        }
        return true;
    }

    public /* bridge */ /* synthetic */ boolean getAutoHDRTargetState() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean getNormalHDRTargetState() {
        return true;
    }

    public Optional<X> getRenderManager() {
        return Optional.ofNullable(this.mRenderManager);
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    public Optional<AbstractC0984a> getSubCamera2Device() {
        return this.mSubCameraManager.L0();
    }

    public Optional<c1> getTopAlert() {
        return c1.impl();
    }

    public String getZoomGroupForTrack() {
        ArrayList arrayList = new ArrayList(((C2289B) Z.a.i().v(C2289B.class)).b.a());
        arrayList.sort(Comparator.comparingInt(new i()));
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            M0.f.f().b(((M0.i) it.next()).f5079a).ifPresent(new E3.b(sb2, 26));
        }
        return sb2.toString();
    }

    public boolean handleBackStack() {
        return InterfaceC1072h.a().s1();
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public boolean hasRemoteCamera() {
        return M0.f.f().f5072a.stream().anyMatch(new C0606p(3));
    }

    @Override // com.android.camera.module.BaseModule
    public void initializeCapabilities() {
        super.initializeCapabilities();
        getSubCamera2Device().ifPresent(new P1(this, 21));
    }

    @Override // com.android.camera.module.BaseModule
    public void initializeFocusManager() {
        super.initializeFocusManager();
        if (getSubCamera2Device().isPresent()) {
            C0996g c0996gP = getSubCamera2Device().get().p();
            this.mSubFocusManager = new F3.r(c0996gP, this, getSubCamera2Device().get().R(), Looper.getMainLooper(), isSupportAFSaliency());
            Rect rect = this.mCallback.B().f68j;
            setSubFocusSize(new Size(rect.width(), rect.height()));
            getSubCamera2Device().get().D0(this.mFocusCallback);
            this.mSubFocusAreaSupported = C0998h.w0(c0996gP);
        }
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
        return (this.mRecordRuntimeInfo.f15799f && !this.mRecordRuntimeInfo.f15797a) || super.isNeedMute();
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        H0.f fVar = this.mMultiRecorderManager;
        return fVar != null && fVar.a();
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public boolean isRecordingPaused() {
        return isRecording() && this.mMultiRecorderManager.b();
    }

    public boolean isRenderAnimating() {
        return ((Boolean) getRenderManager().map(new C0635v(28)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.module.VideoBase
    public boolean isSupportResetTouchAFWhileRecording() {
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        if (!getRenderManager().isPresent()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        return ((Boolean) getRenderManager().map(new C0611q(27)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.module.BaseModule
    public boolean judgeTapableRectByUiStyle() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        Bg.l.u(CameraSchedulers.sASDScheduler, new E2(this, 24));
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    public void notifyFocusAreaUpdate(boolean z4) {
        if (this.mCameraManager.r() == null) {
            return;
        }
        if (this.mCurrentTapId == this.mCameraManager.r().f6950a) {
            super.notifyFocusAreaUpdate(z4);
            return;
        }
        com.android.camera.module.K k10 = this.mCallback;
        if (k10 == null || k10.isActivityPaused() || !this.mModuleStateMgr.w() || !getSubCamera2Device().isPresent()) {
            return;
        }
        Rect rectD = C0998h.d(getSubCamera2Device().get().p());
        Rect rectM = Wb.g.m(rectD, getZoomManager().f5111j);
        this.mCallback.zh().i(this.mSubFocusManager.n0(rectM, rectD) != null);
        this.mSubCameraManager.N().e(this.mSubFocusManager.n0(rectM, rectD));
        if (this.mSubFocusAreaSupported) {
            this.mSubCameraManager.N().f(this.mSubFocusManager.j(rectM, rectD, false));
        }
        int focusMode = getFocusMode();
        if (!this.mSubFocusAreaSupported || focusMode == 0) {
            getSubCamera2Device().get().q0();
        }
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void notifyLayoutTypeToRemoteDevice(int i10) {
        I0.d dVar = this.mRemoteOnlineController;
        if (dVar == null || !dVar.isStreaming()) {
            return;
        }
        I0.d dVar2 = this.mRemoteOnlineController;
        synchronized (dVar2) {
            if (dVar2.isStreaming()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("method", "set_layout_type");
                    jSONObject.put("params", new JSONArray().put(i10));
                    jSONObject.put("version", "1.0");
                    synchronized (dVar2) {
                        int i11 = dVar2.f3647k + 1;
                        dVar2.f3647k = i11;
                        jSONObject.put(TtmlNode.ATTR_ID, i11);
                        dVar2.f3644h.asyncRpc(jSONObject.toString());
                    }
                } catch (JSONException e) {
                    C3377a.e(3, I0.d.f3639m, "setLayoutType", e);
                }
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void notifyRecordingStateToRemoteDevice(int i10) {
        I0.d dVar = this.mRemoteOnlineController;
        if (dVar == null || !dVar.isStreaming()) {
            return;
        }
        I0.d dVar2 = this.mRemoteOnlineController;
        synchronized (dVar2) {
            if (dVar2.isStreaming()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("method", "set_recording_state");
                    jSONObject.put("params", new JSONArray().put(i10));
                    jSONObject.put("version", "1.0");
                    synchronized (dVar2) {
                        int i11 = dVar2.f3647k + 1;
                        dVar2.f3647k = i11;
                        jSONObject.put(TtmlNode.ATTR_ID, i11);
                        dVar2.f3644h.asyncRpc(jSONObject.toString());
                    }
                } catch (JSONException e) {
                    C3377a.e(3, I0.d.f3639m, "setRecordingState", e);
                }
            }
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onActionStop() {
        if (!this.mKeepRecorderWhenSwitching || this.mCallback.isActivityPaused()) {
            super.onActionStop();
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        EffectController.q().L(P0.d.f6479w);
        initRenderTrigger();
        for (HandlerThreadC1434a.C0197a c0197a : getCookieStore().b()) {
            Log.d(this.TAG, "enumerating: " + c0197a.e, new Object[0]);
            ConcurrentHashMap<M0.g, Integer> concurrentHashMapH = v.g().h();
            if (c0197a.e != null && concurrentHashMapH.size() == 2 && c0197a.e.f6950a == v.g().g().get(M0.g.SUB_SOURCE).intValue()) {
                Log.d(this.TAG, "setCameraDevice: " + c0197a.e, new Object[0]);
                this.mSubCameraManager.R0(c0197a.e);
                c0197a.e.b = new G2(this.mCallback);
            }
        }
        this.mCallback.zh().n(this.mSensorStateListener);
        registerRenderManager();
        registerRecorderManager();
        registerRemoteService();
        super.onActive();
        this.mVideoFocusMode = 3;
        onCameraOpened();
        registerRenderManager();
        this.mRotateAnimator = new N0.b(360 - ((C3305a) this.mAppStateMgr).b);
        I0.d dVar = this.mRemoteOnlineController;
        if (dVar != null) {
            Optional.ofNullable(dVar.f3648l).ifPresent(new Uc.b(29));
            I0.d dVar2 = this.mRemoteOnlineController;
            synchronized (dVar2) {
                dVar2.f3640a = this;
            }
            I0.d dVar3 = this.mRemoteOnlineController;
            synchronized (dVar3) {
                dVar3.b = this;
            }
        }
        this.mHasMiniComposeType = getRenderManager().get().f();
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(com.android.camera.module.K k10, int i10, int i11, Intent intent) {
    }

    @Override // I0.a
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void onAvailabilityStateChanged(@NonNull I0.c cVar) {
        I0.d dVar = this.mRemoteOnlineController;
        if (dVar != null) {
            Optional.ofNullable(dVar.f3648l).ifPresent(new C1617k(1, this, cVar));
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.Q3()) {
            return super.onBackPressed();
        }
        V3.B.impl().ifPresent(new Y1.d(23));
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraAbnormal(int i10, int i11) {
        P5.Z z4;
        if (this.mRecordRuntimeInfo.f15799f) {
            this.mHandler.post(new E1(this, 24));
        }
        HandlerThreadC1434a.b cookieStore = getCookieStore();
        if (cookieStore != null) {
            for (HandlerThreadC1434a.C0197a c0197a : cookieStore.b()) {
                if (c0197a != null && (z4 = c0197a.e) != null) {
                    z4.R1(0);
                }
            }
        }
        super.onCameraAbnormal(i10, i11);
    }

    public void onCameraOpened() {
        updateMtkPipDevices();
        updateFaceDetection();
        updateBeauty();
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9986f);
        startPreviewSession();
        this.mCurrentTapId = this.mCameraManager.r().f6950a;
    }

    @Override // I0.b
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    @SuppressLint({"CheckResult"})
    public void onConnectivityStateChanged(@NonNull I0.c cVar) {
        boolean z4;
        I0.d dVar;
        if (getModuleCallback() != null && (dVar = this.mRemoteOnlineController) != null) {
            Optional.ofNullable(dVar.f3648l).ifPresent(new C0690h1(cVar, 27));
        }
        I0.d dVar2 = this.mRemoteOnlineController;
        if (dVar2 != null) {
            synchronized (dVar2) {
                z4 = dVar2.f3646j;
            }
            if (!z4) {
                int i10 = cVar.f3638i;
                if (i10 == 2) {
                    String strC = cVar.c();
                    Log.d(this.TAG, "startStreaming", new Object[0]);
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_remote_online";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c(TtmlNode.START, "attr_rol_streaming");
                    iVar.d();
                    Completable.create(new C1481b(this, strC)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Sc.e(this, 1));
                    return;
                }
                if (i10 == 3 || i10 == 7) {
                    boolean zIsStreaming = this.mRemoteOnlineController.isStreaming();
                    Log.d(this.TAG, O.b("stopStreaming: ", zIsStreaming), new Object[0]);
                    FragmentActivity activity = getActivity();
                    if (zIsStreaming && activity != null && !activity.isFinishing()) {
                        Optional.ofNullable(this.mRemoteOnlineController.f3648l).ifPresent(new m(0));
                    }
                    this.mRemoteOnlineController.h0();
                    releaseRemote();
                    updateRemoteCameraUi();
                    return;
                }
                return;
            }
        }
        Log.d(this.TAG, "onConnectivityStateChanged: suspended: " + cVar, new Object[0]);
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    public /* bridge */ /* synthetic */ void onExtraMenuVisibilityChange(boolean z4) {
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
        this.mSubCameraManager.release();
        X3 x32 = new X3(this, 20);
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        activity.runOnUiThread(x32);
        N0.b bVar = this.mRotateAnimator;
        if (bVar != null) {
            bVar.f5581a.clear();
            this.mRotateAnimator = null;
        }
        super.onInactive();
        Z z4 = this.mRenderTrigger;
        z4.getClass();
        Log.d("RenderTrigger", "release: ", new Object[0]);
        synchronized (z4.f4558j) {
            try {
                Timer timer = z4.e;
                if (timer != null) {
                    timer.cancel();
                    z4.e = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Disposable disposable = z4.d;
        if (disposable != null) {
            disposable.dispose();
        }
        z4.f4557i.requestRender();
        z4.f4557i = null;
        I0.d dVar = this.mRemoteOnlineController;
        if (dVar != null) {
            Optional.ofNullable(dVar.f3648l).ifPresent(new com.android.camera.fragment.s(16, (byte) 0));
            I0.d dVar2 = this.mRemoteOnlineController;
            synchronized (dVar2) {
                dVar2.f3640a = null;
            }
            I0.d dVar3 = this.mRemoteOnlineController;
            synchronized (dVar3) {
                dVar3.b = null;
            }
            Optional.ofNullable(this.mRemoteOnlineController.f3648l).ifPresent(new C0740x0(this, 26));
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onLongPress(float f10, float f11) {
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        int i13;
        super.onOrientationChanged(i10, i11, i12);
        N0.b bVar = this.mRotateAnimator;
        if (bVar != null) {
            int i14 = CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            int i15 = 360 - i11;
            int i16 = i15 >= 0 ? i15 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (i15 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            int i17 = bVar.f5582c;
            if (i17 == i16) {
                return;
            }
            int i18 = bVar.b;
            int i19 = i16 - i17;
            if (i19 < 0) {
                i19 += CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            }
            if (i19 > 180) {
                i19 -= 360;
            }
            boolean z4 = i19 >= 0;
            bVar.f5582c = i16;
            int i20 = i16 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            ValueAnimator valueAnimator = bVar.d;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (z4) {
                i13 = i18 == 360 ? 0 : i18;
                if (i20 != 0) {
                }
                Log.d("RotateAnimator", B2.e(i18, i20, "disposeRotation: ", "-> "), new Object[0]);
                StringBuilder sb2 = new StringBuilder("disposeRotation: ");
                sb2.append(i13);
                Log.d("RotateAnimator", M.g(sb2, "-> ", i14), new Object[0]);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i13, i14);
                bVar.d = valueAnimatorOfInt;
                valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                bVar.d.removeAllUpdateListeners();
                bVar.d.addUpdateListener(new N0.a(bVar, 0));
                bVar.d.start();
            }
            if (i18 != 0) {
                i14 = i18;
            }
            i13 = i14;
            i14 = i20;
            Log.d("RotateAnimator", B2.e(i18, i20, "disposeRotation: ", "-> "), new Object[0]);
            StringBuilder sb22 = new StringBuilder("disposeRotation: ");
            sb22.append(i13);
            Log.d("RotateAnimator", M.g(sb22, "-> ", i14), new Object[0]);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i13, i14);
            bVar.d = valueAnimatorOfInt2;
            valueAnimatorOfInt2.setInterpolator(new LinearInterpolator());
            bVar.d.removeAllUpdateListeners();
            bVar.d.addUpdateListener(new N0.a(bVar, 0));
            bVar.d.start();
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onPreviewLayoutChanged(Rect rect, int i10) {
        super.onPreviewLayoutChanged(rect, i10);
        setSubFocusSize(new Size(rect.width(), rect.height()));
    }

    @Override // com.android.camera.module.VideoBase, P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession) {
        if (((Boolean) getSubCamera2Device().map(new C0969c(cameraCaptureSession, 3)).orElse(Boolean.FALSE)).booleanValue()) {
            updateSubCameraFocusMode(3);
            getSubCamera2Device().ifPresent(new Uc.b(22));
        } else {
            updatePreferenceInWorkThread(X.j.f9987g);
            super.onPreviewSessionSuccess(cameraCaptureSession);
            this.mMainFrameIsAvailable = false;
        }
    }

    @Override // com.android.camera.module.VideoBase
    @MainThread
    public void onPreviewStart() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderRequested() {
        enableMainSource();
        if (this.mRenderTrigger == null || !getSubCamera2Device().isPresent()) {
            com.android.camera.module.K k10 = this.mCallback;
            if (k10 != null) {
                k10.Cf().requestRender();
            }
        } else {
            Z z4 = this.mRenderTrigger;
            ObservableEmitter<Integer> observableEmitter = z4.f4553c;
            if (observableEmitter != null && !observableEmitter.isDisposed()) {
                synchronized (z4.f4558j) {
                    z4.f4553c.onNext(1);
                }
            }
        }
        tryAnimBlackCover();
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, final boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || !getSubCamera2Device().isPresent() || hasCameraException() || !this.mCameraManager.r().X() || !getRenderManager().isPresent() || isRenderAnimating()) {
            return;
        }
        v.g().getClass();
        if (!((Boolean) InterfaceC1072h.impl().map(new C0576j(20)).orElse(Boolean.TRUE)).booleanValue() && isInTapableRect(i10, i11)) {
            Point point = new Point(i10, i11);
            Ec.a.m();
            Rect rectH = C3294f.h(1);
            final Point point2 = new Point(point.x - rectH.left, point.y - rectH.top);
            Point pointG = X.g(point, ((C3305a) getAppStateMgr()).f28150h);
            X x2 = getRenderManager().get();
            final float f10 = pointG.x;
            final float f11 = pointG.y;
            C0929v c0929v = x2.b;
            L0.A a10 = L0.A.UNDEFINED;
            final L0.A a11 = c0929v == null ? a10 : (L0.A) c0929v.b(true).stream().filter(new Predicate() { // from class: L0.O
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                    return interfaceC0915g.t().b.contains((int) f10, (int) f11) && interfaceC0915g.q() != A.MINI && interfaceC0915g.isVisible();
                }
            }).findFirst().map(new C0714o0(6)).orElse(a10);
            if (a11 == a10) {
                return;
            }
            InterfaceC1087o0.impl().ifPresent(new Wc.a(24));
            this.mTouchFocusStartingTime = System.currentTimeMillis();
            unlockAEAF();
            this.mCameraManager.j(2);
            X x6 = getRenderManager().get();
            final float f12 = pointG.x;
            final float f13 = pointG.y;
            C0929v c0929v2 = x6.b;
            this.mCurrentTapId = c0929v2 != null ? ((Integer) c0929v2.d().stream().filter(new Predicate() { // from class: L0.N
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                    return interfaceC0915g.t().b.contains((int) f12, (int) f13) && interfaceC0915g.q() != A.MINI;
                }
            }).findFirst().map(new A3.H(6)).orElse(-1)).intValue() : -1;
            getFocusManager(this.mCurrentTapId).ifPresent(new Consumer() { // from class: com.xiaomi.microfilm.dualcam.mode.n
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Point point3 = point2;
                    DualVideoModuleBase.lambda$onSingleTapUp$21(a11, point3, z4, (s) obj);
                }
            });
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder("onSingleTapUp: id = ");
            sb2.append(this.mCurrentTapId);
            sb2.append(", is main camera = ");
            sb2.append(this.mCurrentTapId == this.mCameraManager.r().f6950a);
            sb2.append(", type = ");
            sb2.append(a11);
            Log.d(str, sb2.toString(), new Object[0]);
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        if (!this.mTouchViewAdded) {
            initDualVideoController();
        }
        super.onUserInteraction();
    }

    @Override // com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
    }

    @Override // com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @JacocoForceIgnore
    public void reStartCurrentModule() {
        Log.d(this.TAG, "switchSelecteWindowToRecord: ", new Object[0]);
        if (isRenderAnimating() || !this.mMainFrameIsAvailable) {
            return;
        }
        getRenderManager().ifPresent(new Wc.a(23));
        getRenderManager().ifPresent(new V1.p(25));
        getModuleCallback().Cf().requestRender();
        M9.a.e(this, false, 64);
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(I.class, this);
        getModuleCallback().H4().d(V3.B.class, InterfaceC1098u0.class, F0.class, O0.class);
    }

    @JacocoForceIgnore
    public void releaseRemote() {
    }

    @Override // com.android.camera.module.BaseModule, V3.I
    public void resetEvValue(boolean z4) {
        super.resetEvValue(z4);
        getSubCamera2Device().ifPresent(new A3.B(this, 29));
    }

    @Override // com.android.camera.module.VideoBase
    public void resetFocusState(double d) {
        super.resetFocusState(d);
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("resetFocusState: isRecording=");
        sb2.append(isRecording());
        sb2.append(", isNeedCancelAutoFocus = ");
        F3.r rVar = this.mSubFocusManager;
        sb2.append(rVar != null && rVar.L0());
        Log.v(str, sb2.toString());
        F3.r rVar2 = this.mSubFocusManager;
        if (rVar2 == null || !rVar2.L0()) {
            return;
        }
        if ((!isRecording() || isSupportResetTouchAFWhileRecording()) && this.mSubFocusManager.r0()) {
            InterfaceC1087o0.impl().ifPresent(new C1527n(13));
        }
    }

    public void resetRecordingAudio() {
        this.mCameraManager.a1(false);
        S3.e.impl().ifPresent(new e(this, 0));
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void resumePreview() {
    }

    @Override // com.android.camera.module.BaseModule
    public void setEvValue() {
        if (this.mModuleStateMgr.w()) {
            if (this.mCurrentTapId == this.mCameraManager.r().f6950a) {
                this.mSubCameraManager.N().i(false);
                super.setEvValue();
            } else {
                this.mCameraManager.N().i(false);
                getSubCamera2Device().ifPresent(new q(this, 1));
            }
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void setFlashMode(String str) {
        super.setFlashMode(str);
        if (this.mCameraManager.N().f6521a.f6684h0 == 2) {
            getRenderManager().ifPresent(new C1528o(8));
        } else {
            getRenderManager().ifPresent(new m(1));
        }
    }

    @Override // com.android.camera.module.VideoBase
    public void setOrientationParameter() {
        super.setOrientationParameter();
        getRenderManager().ifPresent(new T0(this, 27));
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void showModeSwitchLayout(boolean z4) {
        getModeSelector().ifPresent(new A.Q0(this, z4, 2));
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void showOrHideBottom(boolean z4) {
        InterfaceC1065d0.impl().ifPresent(new C0696j(z4, 4));
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    public void startFocus() {
        Log.d(this.TAG, "startFocus: isDeviceAndModuleAlive=" + isDeviceAndModuleAlive() + ", isFrameAvailable=" + this.mCameraManager.i0(), new Object[0]);
        if (!isDeviceAndModuleAlive() || !this.mCameraManager.i0()) {
            Log.e(this.TAG, "startFocus: device not alive or frame not available", new Object[0]);
            return;
        }
        if (this.mCurrentTapId == this.mCameraManager.r().f6950a) {
            super.startFocus();
        } else if (getSubCamera2Device().isPresent()) {
            Log.d(this.TAG, "startFocus: sub camera", new Object[0]);
            this.mCallback.zh().i(true);
            getSubCamera2Device().get().D0(this.mFocusCallback);
            getSubCamera2Device().get().W0(new FocusTask(1), this.mModuleIndex);
        }
    }

    @Override // com.android.camera.module.VideoBase
    @JacocoForceIgnore
    public void startPreview() {
    }

    @Override // com.android.camera.module.VideoBase
    public boolean stopVideoRecording(boolean z4) {
        Log.d(this.TAG, "stopVideoRecording: ", new Object[0]);
        super.stopVideoRecording(z4);
        g.a.f8386a.d(Z0.class).ifPresent(new com.android.camera.features.mode.capture.p(21));
        lockScreenOrientation(false);
        if (getRenderManager().isPresent() && ((Boolean) getRenderManager().map(new V(16)).orElse(Boolean.FALSE)).booleanValue()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
            this.mRenderCaptureTimes = ((Integer) getRenderManager().map(new C0714o0(24)).orElse(0)).intValue();
            getRenderManager().ifPresent(new a2.e(25));
        }
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onFinish();
        }
        resetRecordingAudio();
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        M2.g(str, "stopVideoRecording>> " + this.mMultiRecorderManager.a());
        if (!this.mMultiRecorderManager.a()) {
            return false;
        }
        notifyRecordingStateToRemoteDevice(4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1087o0.impl().ifPresent(new Vc.a(17));
        enableCameraControls(false);
        H0.f fVar = this.mMultiRecorderManager;
        this.mRecorderPausedTimes = fVar.f3254c;
        this.mRecorderResumeTimes = fVar.d;
        trackDualVideo();
        trackVideoInfo(new a.C0047a());
        this.mVideoRecordTime = 0L;
        if (hasRemoteCamera()) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_remote_online";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("stop", "attr_rol_recording");
            iVar.d();
        }
        stopRecorder();
        this.mRecordRuntimeInfo.f15799f = false;
        this.mRecordRuntimeInfo.f15797a = false;
        if (!this.mModuleStateMgr.isPaused() && !this.mCallback.isActivityPaused()) {
            playCameraSound(3);
        }
        AutoLockManager.a().b();
        exitSavePowerMode();
        Log.v(this.TAG, "stopVideoRecording<<time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        switchToGridWindow(2);
        return true;
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    @JacocoForceIgnore
    public boolean supportMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // com.android.camera.module.VideoBase, V3.R0
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    @SuppressLint({"CheckResult"})
    public void switchRemoteCamera() {
        I0.d dVar = this.mRemoteOnlineController;
        if (dVar == null) {
            return;
        }
        if (dVar.isStreaming()) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_remote_online";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("close", "attr_rol_suw_menu");
            iVar.d();
            com.android.camera.module.K moduleCallback = getModuleCallback();
            if (moduleCallback != null) {
                moduleCallback.mf("RemoteOnlineExitDialogFragment");
                return;
            }
            return;
        }
        String strB = Wb.f.b("cam.rcs.debug.streaming_url", null);
        if (!TextUtils.isEmpty(strB)) {
            Log.d(this.TAG, "startStreaming", new Object[0]);
            Completable.create(new com.google.android.datatransport.runtime.scheduling.jobscheduling.e(3, this, strB)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new c2.i(this, 1));
            return;
        }
        Ib.i iVar2 = new Ib.i();
        iVar2.f3746a = "key_remote_online";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar2.b = gVar2;
        iVar2.c(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "attr_rol_suw_menu");
        iVar2.d();
        showSetupWizard();
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void switchRenderRemoteItem() {
        updateRemoteCameraUi();
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void switchThumbnailFunction(boolean z4) {
        getActionProcess().ifPresent(new O1.p(this, z4, 2));
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void switchToGridWindow(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
    }

    public void trackDualVideoCommonClick(String str) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        G4.a.e("value_idle_switch", null, "click", "none");
    }

    public void trackUnSupportChooseDualVideo() {
        Jc.a aVar = new Jc.a(this.mVideoRecordTime, getZoomGroupForTrack(), getRenderManager().get().f());
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_front_back";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(aVar);
        iVar.d();
    }

    public synchronized void tryAnimBlackCover() {
        if (this.mSubFrameReady && this.mMainFrameIsAvailable && this.mCoverAnimNeed) {
            this.mCoverAnimNeed = false;
            this.mHandler.post(new O1(this, 28));
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void unRegisterModulePersistProtocol() {
        super.unRegisterModulePersistProtocol();
        com.android.camera.module.K k10 = this.mCallback;
        if (k10 != null) {
            k10.Cf().D(null);
            this.mCallback.H4().a();
        }
        getRenderManager().ifPresent(new Y1.d(22));
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(I.class, this);
        getModuleCallback().H4().c();
    }

    @Override // com.android.camera.module.VideoBase
    public void unlockAEAF() {
        super.unlockAEAF();
        getSubCamera2Device().ifPresent(new k(this, 0));
    }

    @Override // com.android.camera.module.BaseModule
    public void updateAntiBanding(String str) {
        super.updateAntiBanding(str);
        if (isDeviceAndModuleAlive() && getSubCamera2Device().isPresent()) {
            this.mSubCameraManager.N().n(this.mCameraManager.N().f6521a.f6718o0);
        }
    }

    @Override // com.android.camera.module.VideoBase
    public void updateBeauty() {
        com.android.camera.module.video.B b = this.mUserRecordSetting;
        if (b.f15719w == null) {
            b.f15719w = new C1497p();
        }
        C1497p c1497p = this.mUserRecordSetting.f15719w;
        c1497p.d = 40;
        c1497p.f13721c = 40;
        if (this.mCameraManager.r().R()) {
            this.mCameraManager.N().q(this.mUserRecordSetting.f15719w);
        } else {
            getSubCamera2Device().ifPresent(new j(this, 1));
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.BaseModule
    public void updateModuleRelated() {
        super.updateModuleRelated();
        getSubCamera2Device().ifPresent(new c(this, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updatePictureAndPreviewSize() {
        if (!this.mCameraManager.r().R()) {
            boolean z4 = C3593b.f29847h;
            C0491 c0491 = C3593b.C0436b.f29857a.e;
            c0491.getClass();
            if (c0491 instanceof C0509) {
                this.mCameraManager.p0(new Size(1280, 720));
            } else {
                Ec.a.m();
                this.mCameraManager.p0(new Size(1920, 1080));
            }
        }
        this.mUserRecordSetting.f15701c = new Size(1920, 1080);
        Log.d(this.TAG, "updatePictureAndPreviewSize " + this.mCameraManager.L().toString(), new Object[0]);
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void updateRemoteCameraUi() {
        if (dc.b.a()) {
            getActionProcess().ifPresent(new C0592m0(this, 24));
        }
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // com.android.camera.module.BaseModule
    public void updateSessionParams() {
        super.updateSessionParams();
        if (this.mSubCameraManager.r() == null) {
            return;
        }
        updateSessionParams(this.mSubCameraManager);
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    public void updateVideoStabilization() {
        if (isDeviceAndModuleAlive()) {
            if (!com.android.camera.data.data.h.C0()) {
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getZoomManager()LL5/a; */
    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public M5.g getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.j(this);
        }
        return (M5.g) this.mZoomManager;
    }
}
