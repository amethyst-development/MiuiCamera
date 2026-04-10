package com.xiaomi.mimoji.common.module;

import A.C0591m;
import A.C0592m0;
import A.C0624s3;
import A.C0630u;
import A.C0644w3;
import A.H0;
import A.N2;
import A.N3;
import A.RunnableC0556f;
import A.S;
import A.Z;
import A3.C0;
import A3.C0680f;
import A3.C0745z;
import A3.F0;
import Bg.l;
import C3.G;
import C3.I;
import Ch.j;
import Ge.a;
import Jg.i;
import P5.AbstractC0984a;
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
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1075i0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.InterfaceC1106y0;
import V3.InterfaceC1107z;
import V3.InterfaceC1108z0;
import V3.O0;
import V3.R0;
import V3.c1;
import V3.e1;
import V3.f1;
import V3.i1;
import Xb.C1113c;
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
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import b0.D;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.data.data.o;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.p;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.s;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.fragment.top.C1528o;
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
import com.android.camera2.compat.theme.custom.mm.top.P0;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.material.search.k;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.camera.rx.CameraSchedulers;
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
public class MimojiVideoModule extends BaseModule implements AbstractC0984a.f, InterfaceC1088p, AbstractC0984a.i, F, f1 {
    private static final int BLUETOOTH_SCO_DELAY = 300;
    private static final int CALLER_STEP = 3;
    private static final int CHECK_DISPLAY_ROTATION_DELAY = 100;
    private static final int CHECK_DISPLAY_ROTATION_TIME = 5000;
    private static final int DISAPPEAR_TIME = 3000;
    private static final int LAND_ORIENTATION = 90;
    private static final int RECODE_PREVIEW_HEIGHT = 1920;
    private static final int RECODE_PREVIEW_WIDTH = 1080;
    private static final int START_PREVIEW_DELAY = 10;
    public static final int STOP_RECORD_FOROM_BACK = 2;
    public static final int STOP_RECORD_FOROM_NORMAL = 0;
    public static final int STOP_RECORD_FOROM_RELEASE = 1;
    private static final String TAG = "MIMOJI_MimojiVideoModule";
    public static final int VALID_VIDEO_TIME = 1000;
    private C1497p mBeautyValues;
    private boolean mIsLowLight;
    private String mLastFlashMode;
    private Yc.f mMiConfigChanges;
    private Yc.g mMimojiVideoEditor;
    private int mOldOriginVolumeStream;
    private long mOnResumeTime;
    private long mRecordTime;
    private int mTotalDelayTime;
    private long mTouchFocusStartingTime;
    private Yc.b mimojiControl;
    private boolean misFaceLocationOk;
    int mPendingAsdScene = -2;
    int mCurrentAsdScene = -3;
    private int mStopRecordType = 0;
    private int mDeviceOrientation = 90;
    private final SensorStateManager.p mSensorStateListener = new a();
    private Runnable mStartPreviewRunnable = new b();

    public class a extends SensorStateManager.o {
        public a() {
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void a(double d) {
            if (((Boolean) InterfaceC1087o0.impl().map(new C0630u(24)).orElse(Boolean.FALSE)).booleanValue()) {
                return;
            }
            MimojiVideoModule mimojiVideoModule = MimojiVideoModule.this;
            if (((BaseModule) mimojiVideoModule).mModuleStateMgr.isPaused() || !i.t(System.currentTimeMillis(), mimojiVideoModule.mTouchFocusStartingTime, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || ((BaseModule) mimojiVideoModule).mCameraManager.I0() == null || !((BaseModule) mimojiVideoModule).mCameraManager.I0().L0()) {
                return;
            }
            MimojiVideoModule.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            MimojiVideoModule mimojiVideoModule = MimojiVideoModule.this;
            return ((BaseModule) mimojiVideoModule).mModuleStateMgr.w() && ((BaseModule) mimojiVideoModule).mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            MimojiVideoModule mimojiVideoModule = MimojiVideoModule.this;
            if (z4) {
                f10 = ((C3305a) ((BaseModule) mimojiVideoModule).mAppStateMgr).f28147c;
            }
            ((C3305a) ((BaseModule) mimojiVideoModule).mAppStateMgr).d = f10;
            if (((BaseModule) mimojiVideoModule).mModuleStateMgr.g()) {
                EffectController.q().K(mimojiVideoModule.getShootRotation(((C3305a) ((BaseModule) mimojiVideoModule).mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (((BaseModule) MimojiVideoModule.this).mModuleStateMgr.isPaused() || !o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            LogC.v(MimojiVideoModule.TAG, "mStartPreviewRunnable: start", new Object[0]);
            MimojiVideoModule mimojiVideoModule = MimojiVideoModule.this;
            mimojiVideoModule.mStartPreviewRunnable = null;
            if (!OfflineSessionManager.getInstance().isSessionOffline()) {
                mimojiVideoModule.mTotalDelayTime += 10;
                l.v(CameraSchedulers.sCameraSetupScheduler, this, 10L);
                return;
            }
            mimojiVideoModule.startPreview();
            if (mimojiVideoModule.mTotalDelayTime > 0) {
                LogC.v(MimojiVideoModule.TAG, "startPreview delay " + mimojiVideoModule.mTotalDelayTime + " ms", new Object[0]);
            }
            mimojiVideoModule.mTotalDelayTime = 0;
        }
    }

    public static class c extends G {
        @Override // C3.G, P5.AbstractC0984a.e
        public final void a(J[] jArr, C3619e c3619e, Rect rect) {
            MimojiVideoModule mimojiVideoModule = (MimojiVideoModule) c().orElse(null);
            if (mimojiVideoModule == null || !mimojiVideoModule.isCreated()) {
                return;
            }
            C0996g capabilities = mimojiVideoModule.getCameraManager().getCapabilities();
            if (jArr == null || capabilities == null) {
                return;
            }
            v vVar = (v) Z.a.d().a(v.class);
            InterfaceC1075i0 interfaceC1075i0 = (InterfaceC1075i0) g.a.f8386a.c(InterfaceC1075i0.class);
            if (interfaceC1075i0 == null || mimojiVideoModule.mimojiControl == null || !vVar.c()) {
                return;
            }
            interfaceC1075i0.Id(jArr, C0998h.d(capabilities), rect);
            mimojiVideoModule.misFaceLocationOk = interfaceC1075i0.r7();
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
        cVar.setListener(new L2.i(vVar));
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
            c1.impl().ifPresent(new x(28));
            return;
        }
        switch (i10) {
            case 9:
            case 11:
                if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue) || "105".equals(componentValue)) {
                    setAutoFlashTargetState(true);
                    c1.impl().ifPresent(new p(24));
                    updatePreferenceInWorkThread(10);
                } else if ("103".equals(componentValue)) {
                    setAutoFlashTargetState(true);
                    c1.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(4));
                    Log.d(TAG, "enterAsdScene(): turn off HDR as FLASH has higher priority than HDR", new Object[0]);
                    updatePreferenceInWorkThread(10);
                }
                break;
            case 10:
                if ("105".equals(componentValue)) {
                    setAutoFlashTargetState(true);
                    c1.impl().ifPresent(new com.android.camera.features.mode.capture.f(21));
                    updatePreferenceInWorkThread(10);
                }
                break;
        }
    }

    private void exitAsdScene(int i10) {
        if (i10 != -1) {
            if (i10 == 0) {
                String componentValue = ((D) Z.a.a().v(D.class)).getComponentValue(this.mModuleIndex);
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(componentValue) || "101".equals(componentValue) || ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue)) {
                    return;
                }
                c1.impl().ifPresent(new s(19, (byte) 0));
                return;
            }
            switch (i10) {
                case 9:
                case 11:
                    String componentValue2 = ((D) Z.a.a().v(D.class)).getComponentValue(this.mModuleIndex);
                    if (ExifInterface.GPS_MEASUREMENT_3D.equals(componentValue2) || "105".equals(componentValue2) || "103".equals(componentValue2)) {
                        c1.impl().ifPresent(new a2.e(27));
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

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    private void initBluetoothSco() {
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(63)) {
            this.mHandler.removeMessages(63);
            this.mHandler.sendEmptyMessage(63);
        }
        U.a.a(getModuleIndex());
        C1540c.b();
        Global.getContext();
        getModuleIndex();
        N3.a();
    }

    private void initMimojiControl() {
        getActivityOpt().ifPresent(new P0(this, 7));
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
    public static /* synthetic */ boolean lambda$addViewForGestureRecognize$10(v vVar, MotionEvent motionEvent) {
        if (vVar.g()) {
            return ((Boolean) Yc.b.impl().map(new g(motionEvent, 0)).orElse(Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$addViewForGestureRecognize$9(MotionEvent motionEvent, Yc.b bVar) {
        return Boolean.valueOf(bVar.L1(motionEvent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initMimojiControl$0(FragmentActivity fragmentActivity) {
        this.mOldOriginVolumeStream = fragmentActivity.getVolumeControlStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$25() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onInactive$8() {
        c1.impl().ifPresent(new a2.i(25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewCancelClicked$19(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewDoneClicked$16(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewDoneClicked$18() {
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
    public void lambda$setOrientationParameter$21() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$13(S3.e eVar) {
        eVar.E4(Global.getContext(), getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$14(FragmentActivity fragmentActivity) {
        this.mOldOriginVolumeStream = fragmentActivity.getVolumeControlStream();
        fragmentActivity.setVolumeControlStream(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopVideoRecording$15(S3.e eVar) {
        eVar.rd(Global.getContext(), getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateFlashPreference$23(String str) {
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

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(X.j.f9991k);
        Z.a.i().s(t0.class);
    }

    private void setAutoFlashTargetState(boolean z4) {
        D d = (D) Z.a.a().v(D.class);
        if (z4 != d.f11184h) {
            d.f11184h = z4;
            e1.impl().ifPresent(new Wc.a(26));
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
            l.u(CameraSchedulers.sCameraSetupScheduler, new com.xiaomi.microfilm.vlog.vv.s(this, 1));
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
            return;
        }
        if (((v) Z.a.d().a(v.class)).f()) {
            InterfaceC1065d0.impl().ifPresent(new Zc.c(26));
        } else if (t.a(t.f8592h)) {
            Yc.d.a().N4();
        } else {
            onReviewCancelClicked();
        }
    }

    @MainThread
    private void startVideoRecording() {
        InterfaceC1106y0 interfaceC1106y0 = (InterfaceC1106y0) g.a.f8386a.c(InterfaceC1106y0.class);
        this.mCameraManager.a1(true);
        v vVar = (v) Z.a.d().a(v.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = vVar.f8606g == 2;
        boolean z7 = jCurrentTimeMillis - this.mRecordTime >= 1000;
        Yc.f fVar = this.mMiConfigChanges;
        boolean z10 = (fVar == null || fVar.L() == null) ? false : true;
        if (isRecordStopping() || interfaceC1106y0 != null || z4 || !z7 || !z10) {
            Log.d(TAG, "startVideoRecording: fail ", new Object[0]);
            return;
        }
        if (C0624s3.c()) {
            playCameraSound(2);
        }
        keepScreenOn();
        Global.getContext();
        N3.a();
        int i10 = 26;
        S3.e.impl().ifPresent(new H0(this, i10));
        getActivityOpt().ifPresent(new C0592m0(this, i10));
        O0 o0A = O0.a();
        o0A.le(this);
        initBluetoothSco();
        C1439d.f().r();
        o0A.onStart();
        if (!checkCallingState()) {
            o0A.Ye();
            return;
        }
        listenPhoneState(true);
        this.mMiConfigChanges.e();
        this.mRecordTime = System.currentTimeMillis();
        Yc.g gVar = this.mMimojiVideoEditor;
        if (gVar != null) {
            gVar.aa(this.mCameraManager.L().getHeight(), this.mCameraManager.L().getWidth(), ((C3305a) this.mAppStateMgr).f28147c);
        }
        trackGeneralInfo(false, this.mBeautyValues, false, 0, null);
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
        Size sizeD = C3470n.d(this.mModuleIndex, this.mCameraManager.G0(), listC0, C2973a.b(com.android.camera.data.data.j.s(this.mModuleIndex)), new Size(RECODE_PREVIEW_WIDTH, RECODE_PREVIEW_HEIGHT), false);
        this.mCameraManager.p0(sizeD);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.Y(interfaceC3314j.L());
        Log.d(TAG, "previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        Log.d(TAG, "displaySize: " + C3470n.e(listC0, (double) com.android.camera.data.data.h.I(RECODE_PREVIEW_WIDTH, RECODE_PREVIEW_HEIGHT, this.mCameraManager.getCapabilities()), C3294f.f28100f, C3294f.f28101g).toString(), new Object[0]);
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
            getWindowOpt().ifPresent(new a2.e(28));
        } else if (i10 == 4) {
            checkActivityOrientation();
            if (SystemClock.uptimeMillis() - this.mOnResumeTime < 5000) {
                this.mHandler.sendEmptyMessageDelayed(4, 100L);
            }
        } else if (i10 == 9) {
            Yc.f fVar = this.mMiConfigChanges;
            if (fVar != null) {
                fVar.X6(this.mCameraManager.x0(), this.mCameraManager.L());
                if (((v) Z.a.d().a(v.class)).b(0) == 0) {
                    this.mMiConfigChanges.Y0(1);
                }
            }
        } else if (i10 == 17) {
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(3);
            getWindowOpt().ifPresent(new C1527n(19));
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
        return isRecording();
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

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return ((v) Z.a.d().a(v.class)).f8606g == 2;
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
        l.u(CameraSchedulers.sASDScheduler, new f(this, 0));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        if (isRecording()) {
            stopVideoRecording(1);
        }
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
        if (this.mMiConfigChanges != null && vVar.c()) {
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
        if (!vVar.g()) {
            return true;
        }
        B bA = B.a();
        if (bA != null) {
            bA.x5(0);
        }
        if (!isRecording()) {
            return super.onBackPressed();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        if (jCurrentTimeMillis - c3305a.f28146a > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            c3305a.f28146a = jCurrentTimeMillis;
            LogU.i(TAG, "onBackPressed, press again to stop recording");
            c1.impl().ifPresent(new C1527n(18));
        } else {
            stopVideoRecording(2);
        }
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
        if ("com.android.camera.action.SPEECH_SHUTTER".equals(intent.getAction())) {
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
        if (Xb.G.c() && isRecording()) {
            stopVideoRecording(1);
        }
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
    public /* bridge */ /* synthetic */ void onCaptureShutter(W0 w02) {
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
            handler2.post(new F0(2));
        }
        K k12 = this.mCallback;
        if (k12 != null) {
            k12.zh().m(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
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
        } else if (i10 == 27 || i10 == 66) {
            if (keyEvent.getRepeatCount() == 0) {
                if (isSelectingCapturedResult()) {
                    g.a.f8386a.d(Yc.d.class).ifPresent(new C1528o(12));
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

    /* JADX WARN: Code restructure failed: missing block: B:30:0x003e, code lost:
    
        if (handleVolumeKeyEvent(r5 == 24 || r5 == 88, false, r6, r6.getDevice() != null && r6.getDevice().isExternal()) != false) goto L31;
     */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 != 27 && i10 != 66) {
                if (i10 == 24 || i10 == 25) {
                    if (isSelectingCapturedResult()) {
                        return true;
                    }
                }
            }
            return true;
        }
        if (((Boolean) InterfaceC1072h.impl().map(new C0(12)).orElse(Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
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
        g.a.f8386a.d(Yc.d.class).ifPresent(new V1.p(27));
    }

    @Override // V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        Log.d(TAG, S.g(3, new StringBuilder("onReviewCancelClicked caller =")), new Object[0]);
        getActivityOpt().ifPresent(new com.xiaomi.microfilm.vlog.mode.a(this, 2));
        O0.impl().ifPresent(new C0680f(27));
        Yc.f.impl().ifPresent(new a2.d(21));
        if (doLaterReleaseIfNeed()) {
            return;
        }
        finishRestoreFocus();
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j == null || interfaceC3314j.r() == null || this.mStopRecordType != 0) {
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
        getActivityOpt().ifPresent(new C0745z(this, 29));
        O0.a().onFinish();
        InterfaceC1064d.impl().ifPresent(new com.android.camera.features.mode.capture.j(26));
        l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0556f(this, 28));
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
            c1.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(3));
        }
        this.mModuleStateMgr.q(i10);
        v vVar = (v) Z.a.d().a(v.class);
        int iB = ((v) Z.a.d().a(v.class)).b(0);
        int i11 = vVar.f8606g;
        if (iB == 1 || iB == 2) {
            if (i11 == 2) {
                stopVideoRecording(0);
            } else {
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "M_funArMimoji2_";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c(Boolean.valueOf(vVar.f8616q), "attr_mimoji_split_screen");
                iVar.d();
                startVideoRecording();
                InterfaceC1072h.impl().ifPresent(new i1(7));
            }
        } else if (iB == 3) {
            if (this.mIsLowLight) {
                Log.d(TAG, "mimoji create low light!: ", new Object[0]);
                return false;
            }
            Yc.f fVar = this.mMiConfigChanges;
            if (fVar != null) {
                fVar.P();
            }
        }
        return true;
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonLongClick() {
        return onShutterButtonClick(10);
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
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || !this.mCameraManager.i0() || handleBackStackFromTapDown(i10, i11)) {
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
        InterfaceC1087o0.impl().ifPresent(new Wc.a(27));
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
        if (isRecording()) {
            stopVideoRecording(1);
            onReviewCancelClicked();
        }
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
                return;
            }
            if (!isSelectingCapturedResult()) {
                trackKeyShutterEvent(keyEvent, false, i10);
                onShutterButtonClick(i10);
            } else {
                Yc.d dVarA = Yc.d.a();
                if (dVarA != null) {
                    dVarA.s6();
                }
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
            getModuleCallback().H4().d(B.class, InterfaceC1098u0.class, V3.F0.class, O0.class);
        } else {
            getModuleCallback().H4().d(B.class, V3.F0.class, O0.class);
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        previewWhenSessionSuccess();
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
            this.mHandler.post(new Z(this, 21));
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

    public void stopVideoRecording(int i10) {
        Log.d(TAG, C0644w3.i("stopVideoRecording: ", i10), new Object[0]);
        this.mStopRecordType = i10;
        if (this.mMiConfigChanges == null) {
            return;
        }
        ((C3305a) this.mAppStateMgr).f28146a = 0L;
        if (System.currentTimeMillis() - this.mRecordTime <= 1000) {
            if (i10 != 1) {
                Log.d(TAG, "too fast to stop recording. ", new Object[0]);
                return;
            }
            l.u(CameraSchedulers.sCameraWorkScheduler, new k(this, 8));
        }
        listenPhoneState(false);
        this.mCameraManager.a1(false);
        S3.e.impl().ifPresent(new C0591m(this, 24));
        Global.getContext();
        N3.a();
        boolean z4 = i10 != 0;
        if (((v) Z.a.d().a(v.class)).f()) {
            if (System.currentTimeMillis() - this.mRecordTime > 1000) {
                showPreview();
            }
            this.mMiConfigChanges.J(i10);
            if (z4) {
                this.mRecordTime = System.currentTimeMillis();
                onReviewCancelClicked();
            }
        } else {
            if (this.mCallback.isActivityPaused()) {
                C1540c.a();
            } else {
                U.a.a(this.mCallback.Zh());
            }
            if (z4) {
                this.mRecordTime = System.currentTimeMillis();
                this.mMiConfigChanges.J(i10);
                onReviewCancelClicked();
                if (C0624s3.c() && i10 == 2) {
                    playCameraSound(3);
                    return;
                }
                return;
            }
            if (System.currentTimeMillis() - this.mRecordTime > 1000 && !isRecordStopping()) {
                this.mRecordTime = System.currentTimeMillis();
                this.mMiConfigChanges.J(i10);
                showPreview();
            }
        }
        if (C0624s3.c()) {
            playCameraSound(3);
        }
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
            this.mHandler.post(new k(requestFlashMode, 7));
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
