package com.xiaomi.mimoji.common.module;

import A.C0;
import A.C0561g;
import A.C0592m0;
import A.C0606p;
import A.C0611q;
import A.C0635v;
import A.C0644w3;
import A.D1;
import A.J3;
import A.N2;
import A.N3;
import A.RunnableC0567h0;
import A.RunnableC0571i;
import A.RunnableC0621s0;
import A.S;
import A.W1;
import A.W2;
import A3.B2;
import A3.C0680f;
import A3.C0720q0;
import A3.C0727t;
import A3.C0745z;
import Bg.l;
import C3.G;
import C3.I;
import Ch.j;
import Ge.a;
import Jg.i;
import P5.AbstractC0984a;
import P5.C0990d;
import P5.C0996g;
import P5.C0998h;
import P5.J;
import P5.N;
import P5.W0;
import S3.g;
import Tc.t;
import Tc.v;
import V1.x;
import V3.B;
import V3.B0;
import V3.F0;
import V3.InterfaceC1064d;
import V3.InterfaceC1072h;
import V3.InterfaceC1075i0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.InterfaceC1107z;
import V3.InterfaceC1108z0;
import V3.O0;
import V3.R0;
import V3.V;
import V3.c1;
import V3.e1;
import V3.f1;
import V3.i1;
import V3.j1;
import Xb.C1113c;
import Xb.C1116f;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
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
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import b0.D;
import b1.InterfaceC1337a;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.data.data.o;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.C1540c;
import com.android.camera.module.F;
import com.android.camera.module.K;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.m;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import f0.t0;
import j3.C2791b;
import j4.C2792a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import l4.E;
import mb.C2973a;
import o5.C3090f;
import p4.C3134a;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import s3.InterfaceC3314j;
import v3.C3470n;
import v9.C3497a;
import w7.C3593b;
import x3.C3619e;

/* JADX INFO: loaded from: classes6.dex */
public class MimojiModule extends BaseModule implements AbstractC0984a.f, InterfaceC1088p, AbstractC0984a.i, F, f1 {
    private static final long CAPTURE_THRESHOLD = 500;
    public static final int IGNORE_GIF_TIME = 1000;
    private static final int START_PREVIEW_DELAY = 10;
    private static final String TAG = "MIMOJI_MimojiModule";
    public static final int VALID_VIDEO_TIME = 1000;
    protected C1497p mBeautyValues;
    private boolean mIsLowLight;
    private String mLastFlashMode;
    private Yc.f mMiConfigChanges;
    private Yc.g mMimojiVideoEditor;
    private int mOldOriginVolumeStream;
    private long mOnResumeTime;
    private long mTouchFocusStartingTime;
    private Yc.b mimojiControl;
    private boolean misFaceLocationOk;
    int mPendingAsdScene = -2;
    int mCurrentAsdScene = -3;
    private boolean mDisableSingleTapUp = false;
    private int mDeviceOrientation = 90;
    private int mLastScreenBrightness = -1;
    private int mTotalDelayTime = 0;
    private long mCaptureTime = 0;
    Runnable mStartPreviewRunnable = new a();
    protected SensorStateManager.p mSensorStateListener = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            LogC.v(MimojiModule.TAG, "mStartPreviewRunnable: start", new Object[0]);
            MimojiModule mimojiModule = MimojiModule.this;
            mimojiModule.mStartPreviewRunnable = null;
            if (!OfflineSessionManager.getInstance().isSessionOffline()) {
                mimojiModule.mTotalDelayTime += 10;
                l.v(CameraSchedulers.sCameraSetupScheduler, this, 10L);
                return;
            }
            mimojiModule.startPreview();
            if (mimojiModule.mTotalDelayTime > 0) {
                LogC.v(MimojiModule.TAG, "startPreview delay " + mimojiModule.mTotalDelayTime + " ms", new Object[0]);
            }
            mimojiModule.mTotalDelayTime = 0;
        }
    }

    public class b extends SensorStateManager.o {
        public b() {
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void a(double d) {
            if (((Boolean) InterfaceC1087o0.impl().map(new C0635v(29)).orElse(Boolean.FALSE)).booleanValue()) {
                return;
            }
            MimojiModule mimojiModule = MimojiModule.this;
            if (((BaseModule) mimojiModule).mModuleStateMgr.isPaused() || !i.t(System.currentTimeMillis(), mimojiModule.mTouchFocusStartingTime, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || ((BaseModule) mimojiModule).mCameraManager.I0() == null || !((BaseModule) mimojiModule).mCameraManager.I0().L0()) {
                return;
            }
            MimojiModule.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            MimojiModule mimojiModule = MimojiModule.this;
            return ((BaseModule) mimojiModule).mModuleStateMgr.w() && ((BaseModule) mimojiModule).mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            MimojiModule mimojiModule = MimojiModule.this;
            if (z4) {
                f10 = ((C3305a) ((BaseModule) mimojiModule).mAppStateMgr).f28147c;
            }
            ((C3305a) ((BaseModule) mimojiModule).mAppStateMgr).d = f10;
            if (((BaseModule) mimojiModule).mModuleStateMgr.g()) {
                EffectController.q().K(mimojiModule.getShootRotation(((C3305a) ((BaseModule) mimojiModule).mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (((BaseModule) MimojiModule.this).mModuleStateMgr.isPaused() || !o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }
    }

    public static class c extends G {
        @Override // C3.G, P5.AbstractC0984a.e
        public final void a(J[] jArr, C3619e c3619e, Rect rect) {
            MimojiModule mimojiModule = (MimojiModule) c().orElse(null);
            if (mimojiModule == null || !mimojiModule.isCreated()) {
                return;
            }
            C0996g capabilities = mimojiModule.getCameraManager().getCapabilities();
            if (jArr == null || capabilities == null) {
                return;
            }
            v vVar = (v) Z.a.d().a(v.class);
            InterfaceC1075i0 interfaceC1075i0 = (InterfaceC1075i0) g.a.f8386a.c(InterfaceC1075i0.class);
            if (interfaceC1075i0 == null || mimojiModule.mimojiControl == null || !vVar.c()) {
                return;
            }
            interfaceC1075i0.Id(jArr, C0998h.d(capabilities), rect);
            mimojiModule.misFaceLocationOk = interfaceC1075i0.r7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViewForGestureRecognize() {
        B0 b02 = (B0) g.a.f8386a.c(B0.class);
        if (b02 == null) {
            return;
        }
        v vVar = (v) Z.a.d().a(v.class);
        ViewGroup parent = b02.getParent();
        N0.c cVar = new N0.c(parent.getContext());
        cVar.setListener(new H1.d(vVar, 13));
        parent.addView(cVar, new RelativeLayout.LayoutParams(-1, -1));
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

    private void enterAsdScene(int i10) {
        setAutoFlashTargetState(false);
        c1 c1VarA = c1.a();
        String componentValue = ((D) Z.a.a().v(D.class)).getComponentValue(this.mModuleIndex);
        if (i10 == -1) {
            if ("105".equals(componentValue)) {
                updatePreferenceInWorkThread(10);
            }
            return;
        }
        if (i10 == 0) {
            if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue)) {
                setAutoFlashTargetState(true);
            }
            Log.d(TAG, "alertFlash", new Object[0]);
            c1VarA.alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
            return;
        }
        switch (i10) {
            case 9:
            case 11:
                if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue) || "105".equals(componentValue)) {
                    setAutoFlashTargetState(true);
                    c1VarA.alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                    updatePreferenceInWorkThread(10);
                } else if ("103".equals(componentValue)) {
                    setAutoFlashTargetState(true);
                    c1VarA.alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                    Log.d(TAG, "enterAsdScene(): turn off HDR as FLASH has higher priority than HDR", new Object[0]);
                    updatePreferenceInWorkThread(10);
                }
                break;
            case 10:
                if ("105".equals(componentValue)) {
                    setAutoFlashTargetState(true);
                    c1VarA.alertFlash(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                    updatePreferenceInWorkThread(10);
                }
                break;
        }
    }

    private void exitAsdScene(int i10) {
        c1 c1VarA = c1.a();
        if (i10 != -1) {
            if (i10 == 0) {
                String componentValue = ((D) Z.a.a().v(D.class)).getComponentValue(this.mModuleIndex);
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(componentValue) || "101".equals(componentValue) || ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue)) {
                    return;
                }
                c1VarA.alertFlash(8, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                return;
            }
            switch (i10) {
                case 9:
                case 11:
                    String componentValue2 = ((D) Z.a.a().v(D.class)).getComponentValue(this.mModuleIndex);
                    if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue2) || "105".equals(componentValue2) || "103".equals(componentValue2)) {
                        c1VarA.alertFlash(8, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, false);
                    }
                    updatePreferenceInWorkThread(10);
                    break;
            }
        }
        updatePreferenceInWorkThread(10);
    }

    private String getRequestFlashMode() {
        String componentValue = ((D) Z.a.a().v(D.class)).getComponentValue(this.mModuleIndex);
        if (!(this.mMutexModePicker.b == 0) && !this.mMutexModePicker.c()) {
            this.mMutexModePicker.getClass();
            if (!componentValue.equals("105")) {
                return SessionDescription.SUPPORTED_SDP_VERSION;
            }
        }
        if (this.mCurrentAsdScene == 9) {
            if (componentValue.equals(ExifInterface.GPS_MEASUREMENT_3D)) {
                return ExifInterface.GPS_MEASUREMENT_2D;
            }
            if (componentValue.equals("105")) {
                return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            if (componentValue.equals("103")) {
                return "101";
            }
        }
        if (componentValue.equals("105")) {
            int i10 = this.mCurrentAsdScene;
            if (i10 == 10) {
                return "104";
            }
            if (i10 == 11) {
                return "106";
            }
            if (i10 == -1) {
                return SessionDescription.SUPPORTED_SDP_VERSION;
            }
        }
        return componentValue;
    }

    private boolean handleHaloFlash(String str, int i10) {
        if (!TextUtils.isEmpty(this.mLastFlashMode)) {
            if ((j.i(0, this.mLastFlashMode) != 0 && j.i(0, str) == 0) || (j.i(0, this.mLastFlashMode) == 105 && j.i(0, str) == 2)) {
                this.mHandler.removeMessages(73);
                this.mHandler.obtainMessage(73, this.mModuleIndex, 0).sendToTarget();
                return true;
            }
            if (j.i(0, str) == 105) {
                if (i10 == 104 || i10 == 106) {
                    this.mHandler.removeMessages(73);
                    this.mHandler.obtainMessage(73, this.mModuleIndex, 1).sendToTarget();
                } else if (i10 != 105 && i10 != 1) {
                    this.mHandler.removeMessages(73);
                    this.mHandler.obtainMessage(73, this.mModuleIndex, 0).sendToTarget();
                }
            }
        }
        return false;
    }

    private void hideTopExtraMenu() {
        e1.impl().ifPresent(new C0727t(17));
        j1.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(2));
    }

    private void initMimojiControl() {
        getActivityOpt().ifPresent(new C0745z(this, 28));
        Yc.b bVarA = Yc.b.a();
        this.mimojiControl = bVarA;
        if (bVarA == null) {
            getModuleCallback().H4().e(Yc.b.class);
            Yc.b bVarA2 = Yc.b.a();
            this.mimojiControl = bVarA2;
            bVarA2.D3(this.mDeviceOrientation);
        }
        Yc.f fVarA = Yc.f.a();
        this.mMiConfigChanges = fVarA;
        if (fVarA == null) {
            getModuleCallback().H4().f(Yc.f.class);
            Yc.f fVarA2 = Yc.f.a();
            this.mMiConfigChanges = fVarA2;
            fVarA2.Y0(((v) Z.a.d().a(v.class)).b(0));
        }
        Yc.g gVarA = Yc.g.a();
        this.mMimojiVideoEditor = gVarA;
        if (gVarA == null) {
            getModuleCallback().H4().f(Yc.g.class);
            this.mMimojiVideoEditor = Yc.g.a();
        }
    }

    private boolean isRecordStopping() {
        return ((v) Z.a.d().a(v.class)).f8606g == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$addViewForGestureRecognize$3(v vVar, MotionEvent motionEvent) {
        Yc.b bVarA;
        if (vVar.g() && (bVarA = Yc.b.a()) != null) {
            return bVarA.L1(motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMimojiControl$0(FragmentActivity fragmentActivity) {
        this.mOldOriginVolumeStream = fragmentActivity.getVolumeControlStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$22() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onInactive$2() {
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.hideSwitchTip();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewCancelClicked$17(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewDoneClicked$14(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewDoneClicked$16() {
        Log.v(TAG, "[WTP]deleteAndSave: E");
        deleteMimojiCache();
        startSaveToLocal(null, null);
        Log.v(TAG, "[WTP]deleteAndSave: X");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAutoFlashTargetState$1(e1 e1Var) {
        e1Var.updateConfigItem(193);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$19() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$startScreenLight$6(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof InterfaceC1337a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.fragment.app.FragmentActivity */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC1337a lambda$startScreenLight$7(FragmentActivity fragmentActivity) {
        return (InterfaceC1337a) fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenLight$8(int i10, InterfaceC1337a interfaceC1337a) {
        this.mLastScreenBrightness = interfaceC1337a.Q5();
        interfaceC1337a.Ac(i10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.fragment.app.FragmentActivity */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InterfaceC1337a lambda$stopScreenLight$10(FragmentActivity fragmentActivity) {
        return (InterfaceC1337a) fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopScreenLight$11(InterfaceC1337a interfaceC1337a) {
        interfaceC1337a.fa(this.mLastScreenBrightness);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopScreenLight$12(V v2) {
        Log.d(TAG, "stopScreenLight: protocol = " + v2 + ", mHandler = " + this.mHandler, new Object[0]);
        v2.a9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$stopScreenLight$13() {
        if (this.mLastScreenBrightness != -1) {
            getActivityOpt().filter(new C0606p(4)).map(new C0611q(28)).ifPresent(new C0592m0(this, 25));
        }
        g.a.f8386a.d(V.class).ifPresent(new com.xiaomi.mimoji.common.module.b(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$stopScreenLight$9(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof InterfaceC1337a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateFlashPreference$21(String str) {
        e1 e1VarA = e1.a();
        if (e1VarA != null) {
            if (str.equals("200")) {
                e1VarA.disableTopBarItem(false, 193);
            } else {
                e1VarA.enableTopBarItem(true, 193);
            }
        }
    }

    private void mimojiLightDetect(Integer num) {
        v vVar = (v) Z.a.d().a(v.class);
        InterfaceC1075i0 interfaceC1075i0 = (InterfaceC1075i0) g.a.f8386a.c(InterfaceC1075i0.class);
        if (this.mimojiControl == null || interfaceC1075i0 == null || !vVar.c()) {
            return;
        }
        if (!this.misFaceLocationOk) {
            interfaceC1075i0.V3(false);
            return;
        }
        interfaceC1075i0.Rb();
        int iIntValue = num.intValue();
        if (iIntValue != 6) {
            switch (iIntValue) {
                case 9:
                case 10:
                case 11:
                    break;
                default:
                    this.mIsLowLight = false;
                    interfaceC1075i0.V3(false);
                    break;
            }
            return;
        }
        this.mIsLowLight = true;
        interfaceC1075i0.V3(true);
    }

    private void prepareCapture() {
        if (isDoingAction() || !turnOnFlash() || this.mCameraManager.D() == 3 || System.currentTimeMillis() - this.mCaptureTime < 500) {
            return;
        }
        hideTopExtraMenu();
        this.mCameraManager.j(3);
        Yc.f fVar = this.mMiConfigChanges;
        if (fVar != null) {
            fVar.Bb(1);
        }
        this.mCameraManager.N().W(-1);
        this.mCameraManager.r().o1(this, this.mCallback.L2(), null);
        trackGeneralInfo(false, this.mBeautyValues, false, 0, null);
        this.mCaptureTime = System.currentTimeMillis();
    }

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f9991k);
        Z.a.i().s(t0.class);
    }

    private void setAutoFlashTargetState(boolean z4) {
        D d = (D) Z.a.a().v(D.class);
        if (z4 != d.f11184h) {
            d.f11184h = z4;
            e1.impl().ifPresent(new m(4));
        }
    }

    private void setCurrentAsdScene(int i10) {
        this.mCurrentAsdScene = i10;
    }

    private void setOrientation(int i10, int i11) {
        if (!this.mModuleStateMgr.w() || i10 == -1) {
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
            l.u(CameraSchedulers.sCameraSetupScheduler, new B2(this, 21));
        }
    }

    private void setPendingAsdScene(int i10) {
        this.mPendingAsdScene = i10;
    }

    private void showPreview() {
        O0 o0A = O0.a();
        if (!this.mModuleStateMgr.w() || o0A == null) {
            return;
        }
        C1439d.f().r();
        keepScreenOnAwhile();
        o0A.y1();
        pausePreview();
        if (this.mimojiControl == null) {
            Log.e(TAG, " mimoji  showPreview contentValues null error", new Object[0]);
        } else if (t.a(t.f8592h)) {
            Yc.d.a().N4();
        } else {
            onReviewCancelClicked();
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    private boolean startScreenLight(int i10, int i11) {
        if (this.mModuleStateMgr.isPaused()) {
            return false;
        }
        getActivityOpt().filter(new C0990d(2)).map(new C0561g(20)).ifPresent(new C0720q0(this, i11, 2));
        Optional optionalD = g.a.f8386a.d(V.class);
        if (!optionalD.isPresent()) {
            return true;
        }
        ((V) optionalD.get()).Y7(i10);
        return ((V) optionalD.get()).hg();
    }

    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    private void stopScreenLight() {
        this.mHandler.post(new D1(this, 29));
    }

    @UiThread
    private void updateAsdSceneResult(int i10) {
        Log.e(TAG, C0644w3.i("update asd scene result,newResult:", i10), new Object[0]);
        exitAsdScene(this.mCurrentAsdScene);
        setCurrentAsdScene(i10);
        enterAsdScene(i10);
    }

    private void updateBeauty() {
        if (((v) Z.a.d().a(v.class)).g()) {
            if (this.mBeautyValues == null) {
                this.mBeautyValues = new C1497p();
            }
            this.mBeautyValues.g();
            Log.d(TAG, "updateBeauty(): " + this.mBeautyValues, new Object[0]);
            this.mCameraManager.N().q(this.mBeautyValues);
        }
    }

    private void updateDeviceOrientation() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    private void updateFilter() {
        int iK = com.android.camera.data.data.h.K();
        Log.v(TAG, "updateFilter: 0x" + Integer.toHexString(iK));
        EffectController.q().L(iK);
    }

    private void updateFocusMode() {
        this.mCameraManager.a0(this.mCameraManager.I0().a0(getFocusMode()));
    }

    private void updateFpsRange() {
        this.mCameraManager.N().J(new Range<>(30, 30));
    }

    private void updateLiveRelated() {
        Yc.b bVar = this.mimojiControl;
        if (bVar != null) {
            this.mCameraManager.getClass();
            int i10 = ((C3305a) this.mAppStateMgr).f28147c;
            bVar.Ha(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight(), this.mCameraManager.x0());
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.f29849j) {
            return;
        }
        this.mCameraManager.r().b1(this.mMiConfigChanges, null);
    }

    private void updatePictureAndPreviewSize() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List listC0 = capabilities.c0(capabilities.b, SurfaceTexture.class);
        Size sizeD = C3470n.d(this.mModuleIndex, this.mCameraManager.G0(), listC0, C2973a.b(com.android.camera.data.data.j.s(this.mModuleIndex)), new Size(1920, 1080), false);
        this.mCameraManager.p0(sizeD);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.Y(interfaceC3314j.L());
        Log.d(TAG, "previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        Log.d(TAG, "displaySize: " + C3470n.e(listC0, (double) com.android.camera.data.data.h.I(16, 9, this.mCameraManager.getCapabilities()), C3294f.f28100f, C3294f.f28101g).toString(), new Object[0]);
        this.mCameraManager.r().v0(sizeD);
        this.mCameraManager.r().u0(35);
        updateCameraScreenNailSize(sizeD.getWidth(), sizeD.getHeight());
    }

    private void updateSoftLightRing() {
        EffectController.q().T(Y.a.f10219f.f10223a, this.mCallback.Cf());
    }

    private void updateVideoStabilization() {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.N().B(false);
            this.mCameraManager.N().C(false);
            this.mCallback.Cf().m(1.0f, 1.0f);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new I(this));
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
        Log.d(TAG, "MimojiModule, closeCamera", new Object[0]);
        Yc.f fVar = this.mMiConfigChanges;
        if (fVar != null) {
            fVar.m6();
        }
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

    @Override // com.android.camera.module.F
    public void consumeFlashAsdResult(int i10) {
        mimojiLightDetect(Integer.valueOf(i10));
        int i11 = this.mPendingAsdScene;
        if (i11 != -2) {
            this.mPendingAsdScene = -2;
            if (isDoingAction() || !this.mModuleStateMgr.w() || this.mCallback.isActivityPaused()) {
                return;
            }
            updateAsdSceneResult(i11);
            i10 = i11;
        }
        if (this.mCurrentAsdScene == i10 || isDoingAction() || !this.mModuleStateMgr.w() || this.mCallback.isActivityPaused()) {
            return;
        }
        updateAsdSceneResult(i10);
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        switch (i10) {
            case 1:
                updatePictureAndPreviewSize();
                return true;
            case 2:
                updateFilter();
                return true;
            case 3:
                getCameraManager().F(false);
                return true;
            case 9:
                updateAntiBanding(o.b());
                return true;
            case 10:
                updateFlashPreference();
                return true;
            case 11:
            case 20:
            case 30:
            case 34:
            case 42:
            case 47:
            case 48:
            case 50:
            case 79:
            case 111:
            case 112:
                return true;
            case 12:
                setEvValue();
                return true;
            case 13:
                updateBeauty();
                return true;
            case 14:
                updateFocusMode();
                return true;
            case 19:
                updateFpsRange();
                return true;
            case 24:
                getZoomManager().v2();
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
            case 104:
                getApertureManager().s();
                return true;
            case 114:
                getExposureModeManager().m();
                return true;
            case 137:
                updateSoftLightRing();
                return true;
            case 138:
                updateESPDisplay();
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

    public void deleteMimojiCache() {
        Log.d(TAG, "delete all cache: ", new Object[0]);
        Xb.t.b(t.f8591g, t.f8595k, t.f8597m, t.f8594j);
    }

    public void finishRestoreFocus() {
        getModuleIndex();
        N3.a();
        o.Q();
        C1540c.a();
    }

    @Override // com.android.camera.module.BaseModule
    public AbstractC0984a.e genFaceDetectionCallback() {
        return new c(this);
    }

    @Override // V3.f1
    public /* bridge */ /* synthetic */ boolean getAutoHDRTargetState() {
        return false;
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

    @Override // V3.f1
    public /* bridge */ /* synthetic */ boolean getNormalHDRTargetState() {
        return true;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new Zc.c(25));
        } else if (i10 == 4) {
            checkActivityOrientation();
            if (SystemClock.uptimeMillis() - this.mOnResumeTime < 5000) {
                this.mHandler.sendEmptyMessageDelayed(4, 100L);
            }
        } else if (i10 == 9) {
            Yc.f fVar = this.mMiConfigChanges;
            if (fVar != null) {
                fVar.X6(this.mCameraManager.x0(), this.mCameraManager.L());
            }
        } else if (i10 == 17) {
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(3);
            getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.i(21));
            this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
        } else if (i10 == 31) {
            setOrientationParameter();
        } else if (i10 == 51) {
            onCameraOpenedFail();
        } else if (i10 != 63) {
            if (i10 != 73) {
                return super.handleMessage(i10, message);
            }
            Y.a aVar = Y.a.f10219f;
            int i11 = message.arg1;
            boolean z4 = message.arg2 == 1;
            aVar.getClass();
            Y.a.n(i11, true, z4, true, false);
        } else {
            if (this.mCallback.isActivityPaused()) {
                C1540c.a();
                return false;
            }
            U.a.a(getModuleIndex());
        }
        return true;
    }

    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
    }

    @Override // com.android.camera.module.BaseModule
    public void initializeCapabilities() {
        super.initializeCapabilities();
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.Q(C1113c.d(interfaceC3314j.getCapabilities().Y(), 4));
    }

    @JacocoForceIgnore
    public boolean isAEAFLockSupported() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        return false;
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        Yc.g gVar;
        v vVar = (v) Z.a.d().a(v.class);
        Log.d(TAG, "isDoingAction: getCameraState: " + this.mCameraManager.D(), new Object[0]);
        return isRecording() || this.mCameraManager.D() == 3 || ((gVar = this.mMimojiVideoEditor) != null && gVar.Se()) || vVar.d() || vVar.e();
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
        return isRecording() || Z.a.i().f21938H;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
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

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isSelectingCapturedResult() {
        Yc.d dVarA = Yc.d.a();
        return dVarA != null && dVarA.d6();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isShowCaptureButton() {
        return isSupportTapShoot();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isSupportTapShoot() {
        return o.j0();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return (this.mCameraManager.D() == 3 || this.mCameraManager.x0() || ((v) Z.a.d().a(v.class)).c() || !this.mCameraManager.i0()) ? false : true;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        l.u(CameraSchedulers.sASDScheduler, new RunnableC0567h0(this, 29));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        initMimojiControl();
        this.mCallback.zh().n(this.mSensorStateListener);
        onCameraOpened();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        this.mCallback.zh().m(true);
        keepScreenOnAwhile();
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
        if (this.mCameraManager.D() == 3) {
            Log.d(TAG, "onBackPressed:avatar is being create ", new Object[0]);
            return true;
        }
        v vVar = (v) Z.a.d().a(v.class);
        if (this.mMiConfigChanges == null || !vVar.c()) {
            if (!vVar.g()) {
                return true;
            }
            B bA = B.a();
            if (bA != null) {
                bA.x5(0);
            }
            return super.onBackPressed();
        }
        this.mMiConfigChanges.g0(1);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_mimoji_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        S.l(iVar, "attr_feature_name", "mimoji_click_create_soft_back", "attr_operate_state", "create");
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public void onBluetoothHeadsetConnected() {
        if (isRecording()) {
            return;
        }
        if (this.mCallback.isActivityPaused()) {
            C1540c.a();
        } else {
            U.a.a(this.mCallback.Zh());
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public void onBluetoothHeadsetDisconnected() {
        getModuleIndex();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.h0();
        if (!Wb.f.c("support_bluetooth_mic", false)) {
            Log.d("BluetoothScoManager", "(stopBluetoothSco)not supported bluetooth headset mic!", new Object[0]);
            return;
        }
        AudioManager audioManagerA = C2792a.a();
        if (audioManagerA.isBluetoothScoAvailableOffCall()) {
            audioManagerA.stopBluetoothSco();
            audioManagerA.setMode(0);
            Log.d("AudioManagerProxy", "stopBluetoothSco", new Object[0]);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public void onBluetoothHeadsetStateChanged(int i10) {
        Log.v(TAG, "<" + getModuleIndex() + "> BluetoothHeadset state" + i10);
        if (i10 == 0) {
            onBluetoothHeadsetDisconnected();
        } else {
            if (i10 != 2) {
                return;
            }
            onBluetoothHeadsetConnected();
        }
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
            if (((Boolean) InterfaceC1108z0.impl().map(new A.J(15)).orElse(Boolean.FALSE)).booleanValue()) {
                Log.w(TAG, "on Speech shutter: ingore caz mode changing", new Object[0]);
                return;
            }
            onShutterButtonClick(110);
        }
        super.onBroadcastReceived(context, intent);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraError(int i10) {
        super.onCameraError(i10);
    }

    public void onCameraOpened() {
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9990j);
        startPreview();
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        if (this.mCallback.isActivityPaused()) {
            C1540c.a();
        } else {
            U.a.a(this.mCallback.Zh());
        }
        Global.getContext();
        N3.d(getModuleIndex());
    }

    @Override // V3.InterfaceC1088p
    public boolean onCameraPickerClicked(View view) {
        if (((v) Z.a.d().a(v.class)).c()) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_mimoji_click";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            S.l(iVar, "attr_feature_name", "mimoji_click_create_switch", "attr_operate_state", "create");
        }
        if (this.mMiConfigChanges == null) {
            return false;
        }
        int iIntValue = ((Integer) view.getTag(R.id.picker_type)).intValue();
        if (194 == iIntValue) {
            this.mMiConfigChanges.Y0(0);
        } else if (195 == iIntValue) {
            this.mMiConfigChanges.Y0(1);
        }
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
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            De.a aVar = De.a.f1930c;
            int i10 = ((C3305a) this.mAppStateMgr).f28147c;
            c3090fCf.y(aVar);
        }
        if (this.mCallback != null) {
            C1439d.f().r();
        }
        this.mCameraManager.j(1);
        playCameraSound(0);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_mimoji_normal_save";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.d();
        Yc.f fVar = this.mMiConfigChanges;
        if (fVar != null) {
            fVar.P();
        }
    }

    @Override // P5.AbstractC0984a.i
    public P9.o onCaptureStart(P9.o oVar, N n5) {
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
        if (i10 == 2) {
            if (focusTask.d) {
                Log.v(TAG, String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
            }
        } else {
            if (i10 != 3) {
                return;
            }
            String str = focusTask.d() ? "onAutoFocusMoving start" : null;
            if (C2797b.b && str != null) {
                Log.v(TAG, str);
            }
            if (this.mCameraManager.D() != 3 || focusTask.f15663a == 3) {
                this.mCameraManager.I0().p0(focusTask);
            }
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        K k10;
        super.onInactive();
        Log.d(TAG, "onInactive", new Object[0]);
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().M0();
        }
        K k11 = this.mCallback;
        if (k11 != null) {
            k11.zh().h();
        }
        resetScreenOn();
        closeCamera();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (C2792a.b() && (k10 = this.mCallback) != null && k10.isActivityPaused()) {
            C1540c.a();
            getModuleIndex();
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.h0();
            if (Wb.f.c("support_bluetooth_mic", false)) {
                AudioManager audioManagerA = C2792a.a();
                if (audioManagerA.isBluetoothScoAvailableOffCall()) {
                    audioManagerA.stopBluetoothSco();
                    audioManagerA.setMode(0);
                    Log.d("AudioManagerProxy", "stopBluetoothSco", new Object[0]);
                }
            } else {
                Log.d("BluetoothScoManager", "(stopBluetoothSco)not supported bluetooth headset mic!", new Object[0]);
            }
        }
        Handler handler2 = this.mHandler;
        if (handler2 != null) {
            handler2.post(new C0(4));
        }
        this.mCallback.zh().m(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.mModuleStateMgr.isPaused()) {
            return true;
        }
        boolean z4 = false;
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (i10 == 24 || i10 == 25) {
            if (!isSelectingCapturedResult()) {
                InterfaceC1107z interfaceC1107z = (InterfaceC1107z) g.a.f8386a.c(InterfaceC1107z.class);
                if (interfaceC1107z != null && interfaceC1107z.isShow()) {
                    Log.d(TAG, C0644w3.i("ignore onKeyDown ", i10), new Object[0]);
                    return false;
                }
                boolean z7 = i10 == 24 || i10 == 88;
                if (keyEvent.getDevice() != null && keyEvent.getDevice().isExternal()) {
                    z4 = true;
                }
                if (handleVolumeKeyEvent(z7, true, keyEvent, z4)) {
                    return true;
                }
            }
        } else if (i10 == 27 || i10 == 66) {
            if (keyEvent.getRepeatCount() == 0) {
                if (isSelectingCapturedResult()) {
                    Yc.d.a().Ag();
                } else {
                    performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
                }
                return true;
            }
        } else if (i10 == 259) {
            onBackPressed();
        } else if (i10 == 87 || i10 == 88) {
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

    public void onMimojiCaptureCallback() {
        this.mCameraManager.j(1);
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            abstractC0984aR.g0();
            if (this.mCameraManager.x0() && abstractC0984aR.W()) {
                stopScreenLight();
            }
        }
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        Yc.d dVarA;
        super.onNewUriArrived(uri, z4, str, z7);
        if (this.mModuleStateMgr.w() && (dVarA = Yc.d.a()) != null) {
            dVarA.x1(uri);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
        this.mDeviceOrientation = i10;
        Yc.b bVar = this.mimojiControl;
        if (bVar != null) {
            bVar.D3(i10);
        }
        ((v) Z.a.d().a(v.class)).f8612m = i10;
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTakenFinished(boolean z4, long j10, int i10) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
        Log.d(TAG, "onPreviewSessionClosed: ", new Object[0]);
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
        if (this.mHandler != null) {
            U.a.a(getModuleIndex());
            this.mHandler.sendEmptyMessage(9);
        }
        previewWhenSessionSuccess();
    }

    @Override // com.android.camera.module.BaseModule
    public void onRenderEngineCreate() {
        super.onRenderEngineCreate();
        C3090f c3090fCf = this.mCallback.Cf();
        if (c3090fCf != null) {
            c3090fCf.b(De.d.f1954f0);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderEngineDestroy() {
        super.onRenderEngineDestroy();
        K k10 = this.mCallback;
        C3090f c3090fCf = k10 != null ? k10.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.g(De.d.f1954f0);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderRequested() {
        g.a.f8386a.d(Yc.d.class).ifPresent(new C1638v(2));
    }

    @Override // V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        Log.d(TAG, S.g(3, new StringBuilder("onReviewCancelClicked caller =")), new Object[0]);
        getActivityOpt().ifPresent(new com.xiaomi.mimoji.common.module.b(this, 0));
        O0.impl().ifPresent(new C0680f(27));
        Yc.f.impl().ifPresent(new C1527n(17));
        if (doLaterReleaseIfNeed()) {
            return;
        }
        finishRestoreFocus();
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j == null || interfaceC3314j.r() == null) {
            return;
        }
        if (this.mCameraManager.r().Z()) {
            resumePreview();
        } else {
            updatePreferenceTrampoline(X.j.f9990j);
            l.u(CameraSchedulers.sCameraSetupScheduler, this.mStartPreviewRunnable);
        }
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        Log.d(TAG, "mimoji void onReviewDoneClicked[]", new Object[0]);
        getActivityOpt().ifPresent(new W1(this, 19));
        O0.a().onFinish();
        InterfaceC1064d.impl().ifPresent(new i1(29));
        l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0571i(this, 27));
        if (doLaterReleaseIfNeed()) {
            return;
        }
        finishRestoreFocus();
        if (this.mCameraManager.r().Z()) {
            resumePreview();
        } else {
            l.u(CameraSchedulers.sCameraSetupScheduler, this.mStartPreviewRunnable);
        }
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onShineChanged(int i10) {
        if (i10 == 239) {
            updatePreferenceInWorkThread(13);
        } else {
            Log.w(TAG, C0644w3.i("onShineChanged configItem error ", i10), new Object[0]);
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        LogU.i(TAG, "onShutterButtonClick");
        if (isIgnoreTouchEvent()) {
            Log.w(TAG, "checkShutterCondition: blockSnap ignoreTouchEvent=" + isIgnoreTouchEvent(), new Object[0]);
            return false;
        }
        if (l4.C.q()) {
            LogK.i(TAG, "Not enough space or storage not ready. remaining=" + l4.C.h());
            return false;
        }
        if (i10 == 110) {
            getActivityOpt().ifPresent(new x(16));
            c1 c1VarA = c1.a();
            if (c1VarA != null) {
                c1VarA.hideRecommendDescTip("speech_shutter_desc");
            }
        }
        this.mModuleStateMgr.q(i10);
        v vVar = (v) Z.a.d().a(v.class);
        int iB = ((v) Z.a.d().a(v.class)).b(0);
        if (iB != 0) {
            if (iB != 3) {
                return true;
            }
            if (this.mIsLowLight) {
                Log.d(TAG, "mimoji create low light!: ", new Object[0]);
                return false;
            }
            Yc.f fVar = this.mMiConfigChanges;
            if (fVar == null) {
                return true;
            }
            fVar.P();
            return true;
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "M_funArMimoji2_";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(Boolean.valueOf(vVar.f8616q), "attr_mimoji_split_screen");
        iVar.d();
        prepareCapture();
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
        if (this.mModuleStateMgr.isPaused() || this.mDisableSingleTapUp || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || !this.mCameraManager.i0() || handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        MimojiItem mimojiItemA = ((v) Z.a.d().a(v.class)).a(2);
        if (mimojiItemA != null && ((MimojiBgItem) mimojiItemA).d > 0) {
            if (isShowCaptureButton() && isSupportTapShoot()) {
                onShutterButtonClick(80);
                return;
            }
            return;
        }
        InterfaceC1087o0.impl().ifPresent(new Wc.a(25));
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        handlePreviewTouchEvent(z4, point);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onThermalConstrained() {
        super.onThermalConstrained();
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
    public void pausePreview() {
        if (this.mCameraManager.N().f6521a.f6684h0 == 2) {
            this.mCameraManager.r().j();
        } else {
            this.mCameraManager.r().j0();
        }
        this.mCameraManager.j(0);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (!isModeEditing() && keyEvent.getRepeatCount() == 0 && z4) {
            if (isIgnoreTouchEvent()) {
                Log.w(TAG, "ignore volume key", new Object[0]);
            } else if (str.equals(Global.getContext().getString(R.string.gcb))) {
                this.mTimerBurst.xd(2, 160);
            } else {
                trackKeyShutterEvent(keyEvent, false, i10);
                onShutterButtonClick(i10);
            }
        }
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.BaseModule
    public void preTransferOrientation(int i10, int i11) {
        super.preTransferOrientation(i10, i11);
        if (i10 == -1) {
            i10 = 0;
        }
        this.mDeviceOrientation = i10;
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(V3.I.class, this);
        gVar.a(f1.class, this);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.u()) {
            getModuleCallback().H4().d(B.class, InterfaceC1098u0.class, F0.class, O0.class);
        } else {
            getModuleCallback().H4().d(B.class, F0.class, O0.class);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        previewWhenSessionSuccess();
    }

    public void setDisableSingleTapUp(boolean z4) {
        this.mDisableSingleTapUp = z4;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        Yc.f fVar = this.mMiConfigChanges;
        if (fVar != null) {
            fVar.m6();
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording() || isSelectingCapturedResult();
    }

    public void startPreview() {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.r().D0(this);
            this.mCameraManager.r().J0(this);
            this.mCameraManager.r().O0(this.mCameraManager.o0());
            this.mCameraManager.N().R(this.mCameraManager.L());
            this.mModuleStateMgr.n(this.mCallback.h0());
            Log.d(TAG, "MimojiModule, startPreview", new Object[0]);
            checkDisplayOrientation();
            this.mCallback.Cf().D(this.mMiConfigChanges);
            this.mCallback.B().f84z = true;
            this.mHandler.post(new W2(this, 23));
            this.mCameraManager.r().d1(this.mCallback.getSurfaceTexture().a(), 1, null, this.mOperatingMode, false, this);
        }
    }

    public void startSaveToLocal(String str, Uri uri) {
        Yc.d dVarA;
        if (this.mimojiControl == null || isRecordStopping()) {
            Log.e(TAG, "startSaveToLocal[] error", new Object[0]);
            return;
        }
        Log.d(TAG, N2.g("startSaveToLocal videoSavePath:", str), new Object[0]);
        if (TextUtils.isEmpty(str) && (dVarA = Yc.d.a()) != null) {
            str = dVarA.Xh();
            uri = dVarA.eb();
        }
        C3134a c3134a = new C3134a(Global.getContext());
        c3134a.a();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_mimoji_normal_save";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.d();
        ContentValues contentValuesE = com.android.camera.module.video.D.e(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight(), str);
        contentValuesE.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        c3134a.d = contentValuesE;
        c3134a.f27439a = uri;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2791b.a("com.xiaomi.mimoji_module", null, C2791b.b(30)));
        Uri uri2 = c3134a.f27439a;
        if ("".equals(C3134a.i(Global.getContext().getContentResolver(), uri2))) {
            return;
        }
        Location locationC = q3.b.j().f27599a.c();
        if (locationC == null) {
            locationC = q3.b.j().f27599a.e();
        }
        int iB = r9.d.b();
        E.a aVar = new E.a();
        aVar.f23509a = uri2;
        aVar.f23474r = null;
        aVar.f23476t = c3134a.d;
        aVar.f23477u = true;
        aVar.f23478v = false;
        aVar.f23517l = locationC;
        aVar.f23479w = iB;
        aVar.f23475s = null;
        aVar.f23480x = arrayList;
        getModuleCallback().L2().e(aVar.a(), true);
    }

    @Override // com.android.camera.module.BaseModule
    public void startTimerCapture(int i10) {
        K k10;
        if (!this.mModuleStateMgr.w() || (k10 = this.mCallback) == null || k10.isActivityPaused()) {
            return;
        }
        onShutterButtonClick(10);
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

    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    public boolean turnOnFlash() {
        if (!this.mCameraManager.r().W() || 101 != this.mCameraManager.N().f6521a.f6684h0) {
            return true;
        }
        return startScreenLight(J3.d.b(Wb.f.e("camera_screen_light_wb", 0)), C0998h.T());
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void unRegisterModulePersistProtocol() {
        super.unRegisterModulePersistProtocol();
        K k10 = this.mCallback;
        if (k10 != null) {
            k10.Cf().D(null);
            this.mCallback.Cf().requestRender();
            this.mCallback.H4().a();
        }
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        gVar.b(V3.I.class, this);
        gVar.b(f1.class, this);
        getModuleCallback().H4().c();
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.BaseModule
    public void updateFlashPreference() {
        String componentValue = ((D) Z.a.a().v(D.class)).getComponentValue(this.mModuleIndex);
        String requestFlashMode = getRequestFlashMode();
        int i10 = j.i(0, requestFlashMode);
        setFlashMode(requestFlashMode);
        if (handleHaloFlash(componentValue, i10)) {
            this.mLastFlashMode = componentValue;
            return;
        }
        String str = this.mLastFlashMode;
        if (str != null && !str.equals(componentValue) && this.mCameraManager.r() != null) {
            this.mCameraManager.r().p0();
        }
        if (((v) Z.a.d().a(v.class)).g()) {
            this.mHandler.post(new RunnableC0621s0(requestFlashMode, 26));
        }
        if (!TextUtils.equals(componentValue, this.mLastFlashMode) && (ExifInterface.GPS_MEASUREMENT_3D.equals(requestFlashMode) || "105".equals(componentValue))) {
            setPendingAsdScene(this.mCurrentAsdScene);
        }
        this.mLastFlashMode = componentValue;
    }

    public void updateGifConfig(boolean z4) {
        if (z4) {
            this.mMiConfigChanges.Y0(2);
        } else {
            this.mMiConfigChanges.Y0(((v) Z.a.d().a(v.class)).b(1));
        }
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
