package com.xiaomi.microfilm.vlogpro.mode;

import A.C0557f0;
import A.C0627t1;
import A.C0644w3;
import A.E1;
import A.N;
import A.N3;
import A.S;
import A.W;
import A.W2;
import A.X;
import A.X3;
import A3.C0745z;
import A3.q2;
import Bg.l;
import Ge.a;
import Jg.i;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.W0;
import Qc.q;
import S3.g;
import V3.B;
import V3.F0;
import V3.I;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.O0;
import V3.R0;
import V3.j1;
import V3.p1;
import V3.s1;
import X.g;
import X.j;
import Xb.G;
import Xb.t;
import Zc.c;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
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
import c1.p;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.data.observeable.RxData;
import com.android.camera.data.observeable.e;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.s;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera.module.video.D;
import com.android.camera2.compat.theme.custom.mm.top.g1;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import j3.C2791b;
import j6.C2797b;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import l4.E;
import p4.C3134a;
import r9.d;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import v9.C3497a;

/* JADX INFO: loaded from: classes6.dex */
public class VlogProModule extends BaseModule implements AbstractC0984a.f, InterfaceC1088p, AbstractC0984a.i {
    private boolean m3ALocked;
    private C0557f0 mAudioMonitorPlayer;
    private String mBaseFileName;
    protected C1497p mBeautyValues;
    private int mOldOriginVolumeStream;
    private long mOnResumeTime;
    private long mTouchFocusStartingTime;
    private p1 mVlogProConfigChanges;
    private final String TAG = "VlogProModule@" + hashCode();
    private boolean mIsStopKaraoke = false;
    private int mQuality = 6;
    private boolean mIsPreviewing = false;
    protected SensorStateManager.p mSensorStateListener = new a();
    private e mFVProcessing = (e) Z.a.d().a(e.class);

    public class a implements SensorStateManager.p {
        public a() {
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void a(double d) {
            if (InterfaceC1087o0.impl().get().If(true)) {
                return;
            }
            VlogProModule vlogProModule = VlogProModule.this;
            if (((BaseModule) vlogProModule).mModuleStateMgr.isPaused() || !i.t(System.currentTimeMillis(), vlogProModule.mTouchFocusStartingTime, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || vlogProModule.is3ALocked() || ((BaseModule) vlogProModule).mCameraManager.I0() == null || !((BaseModule) vlogProModule).mCameraManager.I0().L0()) {
                return;
            }
            VlogProModule.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            VlogProModule vlogProModule = VlogProModule.this;
            return ((BaseModule) vlogProModule).mModuleStateMgr.w() && ((BaseModule) vlogProModule).mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void d(float f10, boolean z4) {
            VlogProModule vlogProModule = VlogProModule.this;
            ((C3305a) ((BaseModule) vlogProModule).mAppStateMgr).d = !z4 ? f10 : ((C3305a) ((BaseModule) vlogProModule).mAppStateMgr).f28147c;
            if (((BaseModule) vlogProModule).mCameraManager.D() != 3 || ((BaseModule) vlogProModule).mModuleStateMgr.g()) {
                EffectController.q().K(vlogProModule.getShootRotation(((C3305a) ((BaseModule) vlogProModule).mAppStateMgr).d));
            }
            ((BaseModule) vlogProModule).mHandler.removeMessages(33);
            if (((BaseModule) vlogProModule).mModuleStateMgr.isPaused() || z4 || f10 == -1.0f) {
                return;
            }
            int iD = M9.a.d(Math.round(f10), ((C3305a) ((BaseModule) vlogProModule).mAppStateMgr).f28147c);
            ((BaseModule) vlogProModule).mHandler.obtainMessage(33, iD, (vlogProModule.getDisplayRotation() + iD) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY).sendToTarget();
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (((BaseModule) VlogProModule.this).mModuleStateMgr.isPaused() || !o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    private String createName(long j10, int i10) {
        if (i10 > 0) {
            return this.mBaseFileName;
        }
        String str = new SimpleDateFormat(Global.getContext().getString(R.string.gvc), Locale.ENGLISH).format(new Date(j10));
        this.mBaseFileName = str;
        return str;
    }

    private void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 != null && k10.isActivityPaused()) {
            this.mCallback.a1();
            this.mCallback.sf(this, true);
        }
    }

    private void finishVideoRecording() {
        Log.d(this.TAG, C0644w3.i("finishVideoRecording state: ", getRecorderState()), new Object[0]);
        if (getRecorderState() == 3) {
            stopVideoRecording(true);
        } else {
            cancelVideoRecording();
        }
    }

    private ContentValues genContentValues(int i10, int i11, boolean z4) {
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
        String str2 = this.TAG;
        Locale locale2 = Locale.ENGLISH;
        LogK.v(str2, "genContentValues: path=" + string);
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", strCreateName);
        contentValues.put("_display_name", string2);
        contentValues.put("mime_type", strB);
        contentValues.put("_data", string);
        if (this.mCameraManager.L() != null) {
            contentValues.put("resolution", this.mCameraManager.L().getWidth() + "x" + this.mCameraManager.L().getHeight());
        }
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        return contentValues;
    }

    private int getRecorderState() {
        p1 p1Var = this.mVlogProConfigChanges;
        if (p1Var != null) {
            return p1Var.s();
        }
        return 0;
    }

    private List<C2791b.a> getVlogProTags() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2791b.a("com.xiaomi.live_vv", null, C2791b.b(30)));
        return arrayList;
    }

    private void initOrientationByWorkSpace() {
        com.xiaomi.microfilm.vlogpro.vp.a aVarA;
        int iH;
        VPItem vPItem = (VPItem) Z.a.g().v(VPItem.class);
        if (vPItem == null || (aVarA = this.mFVProcessing.a(g.d, vPItem.f15870id)) == null || aVarA.e() == 0 || (iH = aVarA.h()) == -1) {
            return;
        }
        this.mVlogProConfigChanges.d1(iH);
    }

    private void initVlogProConfig() {
        p1 p1VarA = p1.a();
        this.mVlogProConfigChanges = p1VarA;
        if (p1VarA == null) {
            getModuleCallback().H4().f(p1.class);
            p1 p1VarA2 = p1.a();
            this.mVlogProConfigChanges = p1VarA2;
            p1VarA2.W();
        }
        this.mVlogProConfigChanges.q7();
        p1 p1Var = this.mVlogProConfigChanges;
        C3305a c3305a = (C3305a) this.mAppStateMgr;
        p1Var.onOrientationChanged(c3305a.f28147c, c3305a.b, 0);
    }

    private boolean isEisOn() {
        return C0998h.M0(this.mCameraManager.getCapabilities());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$10() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNewUriArrived$8(String str, Uri uri, s1 s1Var) {
        ContentValues contentValuesI = s1Var.i();
        if (contentValuesI == null) {
            return;
        }
        String asString = contentValuesI.getAsString("title");
        String asString2 = contentValuesI.getAsString("_data");
        Log.d(this.TAG, N.g("newUri: ", str, " | ", asString), new Object[0]);
        if (asString.equals(str)) {
            s1Var.g(uri, asString2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNewUriArrived$9(String str, Uri uri) {
        s1.impl().ifPresent(new C3.D(this, str, uri, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewCancelClicked$4(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewDoneClicked$3(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setFrameAvailable$0(RxData.c cVar) throws Exception {
        onProcessingSateChanged(((Integer) cVar.f12835a).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setFrameAvailable$1() {
        e eVar = this.mFVProcessing;
        if (eVar != null) {
            eVar.f12840a.a(this).subscribe(new q(this, 8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$5() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startSaveToLocal$7(s1 s1Var) {
        ContentValues contentValuesI = s1Var.i();
        C3134a c3134aW = s1Var.w();
        if (contentValuesI == null || c3134aW == null) {
            return;
        }
        c3134aW.j(System.currentTimeMillis());
        contentValuesI.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        Location locationC = q3.b.j().f27599a.c();
        if (locationC == null) {
            locationC = q3.b.j().f27599a.e();
        }
        int iB = d.b();
        E.a aVar = new E.a();
        aVar.f23509a = c3134aW.f27439a;
        aVar.f23474r = null;
        aVar.f23476t = c3134aW.d;
        aVar.f23477u = true;
        aVar.f23478v = false;
        aVar.f23517l = locationC;
        aVar.f23479w = iB;
        aVar.f23475s = null;
        aVar.f23480x = getVlogProTags();
        getModuleCallback().L2().e(aVar.a(), false);
    }

    private void onProcessingSateChanged(int i10) {
        if (i10 != 2) {
            if (i10 != 5) {
                return;
            }
            pausePreview();
        } else if (this.mCameraManager.D() == 0) {
            resumePreview();
        }
    }

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(j.f9993m);
        updatePreferenceTrampoline(71);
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
            l.u(CameraSchedulers.sCameraSetupScheduler, new W2(this, 22));
        }
    }

    @MainThread
    private void startVideoRecording() {
        p1 p1Var = this.mVlogProConfigChanges;
        if (p1Var == null || p1Var.T()) {
            Log.d(this.TAG, "recorder not ready", new Object[0]);
            return;
        }
        if (((Boolean) s1.impl().map(new C0627t1(23)).orElse(Boolean.FALSE)).booleanValue()) {
            Log.d(this.TAG, "isPreviewing ignore recording: ", new Object[0]);
            return;
        }
        LogU.i(this.TAG, "onShutterButtonClick startVideoRecording");
        keepScreenOn();
        this.mCameraManager.a1(true);
        trackGeneralInfo(false, this.mBeautyValues, false, 0, Boolean.valueOf(this.m3ALocked));
        O0 o0A = O0.a();
        o0A.le(this);
        FragmentActivity activity = getActivity();
        if (this.mVlogProConfigChanges != null && activity != null) {
            if (activity.getRequestedOrientation() == 4) {
                lockScreenOrientation(true);
            }
            this.mVlogProConfigChanges.e();
            this.mOldOriginVolumeStream = activity.getVolumeControlStream();
            activity.setVolumeControlStream(3);
        }
        C1439d.f().r();
        o0A.onStart();
        listenPhoneState(true);
    }

    private void updateBeauty() {
        if (this.mBeautyValues == null) {
            this.mBeautyValues = new C1497p();
        }
        h.X(this.mBeautyValues, this.mCameraManager.getCapabilities(), this.mModuleIndex);
        Log.d(this.TAG, "updateBeauty(): " + this.mBeautyValues, new Object[0]);
        this.mCameraManager.N().q(this.mBeautyValues);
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

    private void updatePictureAndPreviewSize() {
        this.mQuality = h.G(this.mCameraManager.r().f6950a, this.mModuleIndex);
        this.mCameraManager.p0(new Size(1920, 1080));
        Log.d(this.TAG, "previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        this.mCameraManager.Y(null);
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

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

    public void cancelVideoRecording() {
        Log.d(this.TAG, "cancelVideoRecording", new Object[0]);
        O0 o0A = O0.a();
        if (!this.mModuleStateMgr.w() || o0A == null) {
            return;
        }
        this.mCameraManager.a1(false);
        keepScreenOnAwhile();
        o0A.onPause();
        o0A.onFinish();
        this.mVlogProConfigChanges.h0();
        listenPhoneState(false);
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
    @JacocoForceIgnore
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
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a5  */
    @Override // com.android.camera.module.BaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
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
                    if (i10 == 55) {
                        updateModuleRelated();
                    } else if (i10 == 66) {
                        updateThermalLevel();
                    } else if (i10 != 67) {
                        switch (i10) {
                            case 3:
                                break;
                            case 42:
                            case 50:
                            case 79:
                            case 87:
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
                                switch (i10) {
                                    case 9:
                                        updateAntiBanding(o.b());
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
                                        updateFocusMode();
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
                                                return super.consumePreference(i10);
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        updateVideoBokeh();
                    }
                }
            }
        }
        return true;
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
    public c1.o getModuleDeviceParam() {
        int i10 = this.mModuleIndex;
        int iG0 = this.mCameraManager.G0();
        int actualCameraId = this.mCameraManager.getActualCameraId();
        C0996g capabilities = this.mCameraManager.getCapabilities();
        boolean zIsEisOn = isEisOn();
        p pVar = new p();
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

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new a2.i(23));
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
            getWindowOpt().ifPresent(new s(18, (byte) 0));
            this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
            return true;
        }
        if (i10 == 31) {
            setOrientationParameter();
            return true;
        }
        if (i10 != 51) {
            return super.handleMessage(i10, message);
        }
        onCameraOpenedFail();
        return true;
    }

    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
    }

    public boolean is3ALocked() {
        return this.m3ALocked;
    }

    public boolean isAEAFLockSupported() {
        return true;
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return false;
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
        int recorderState = getRecorderState();
        return recorderState == 2 || recorderState == 3 || recorderState == 4;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isSaving() {
        e eVar = this.mFVProcessing;
        return eVar != null && eVar.getCurrentState() == 10;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.ui.InterfaceC1588t
    public boolean isShowAeAfLockIndicator() {
        return this.m3ALocked;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return false;
    }

    public void lockAEAF() {
        Log.d(this.TAG, "lockAEAF", new Object[0]);
        if (this.mCameraManager.n()) {
            this.mCameraManager.N().d(true);
        }
        this.mCameraManager.I0().l0(true);
        this.m3ALocked = true;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean needDrawFace() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        l.u(CameraSchedulers.sASDScheduler, new X3(this, 22));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        if (isRecording()) {
            finishVideoRecording();
        } else if (isSaving()) {
            return;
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
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onAllHalFrameReceived() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        s1 s1VarA = s1.a();
        if (s1VarA == null) {
            return super.onBackPressed();
        }
        e eVar = this.mFVProcessing;
        if (eVar == null || eVar.getCurrentState() == 10) {
            return true;
        }
        s1VarA.o();
        return true;
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraError(int i10) {
        if (G.c() && isRecording()) {
            finishVideoRecording();
        }
        super.onCameraError(i10);
    }

    public void onCameraOpened() {
        initVlogProConfig();
        initializeFocusManager();
        updatePreferenceTrampoline(j.f9990j);
        startPreview();
        initOrientationByWorkSpace();
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
        Global.getContext();
        N3.d(getModuleIndex());
    }

    @Override // V3.InterfaceC1088p
    public boolean onCameraPickerClicked(View view) {
        int recorderState = getRecorderState();
        return (recorderState == 1 || recorderState == 4) ? false : true;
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

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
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
            Log.v(this.TAG, String.format(Locale.ENGLISH, "FocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
            if (!this.mCameraManager.I0().G0() && this.mCameraManager.D() != 3) {
                this.mCameraManager.j(1);
            }
            this.mCameraManager.I0().p0(focusTask);
            this.mCallback.zh().h();
            if (focusTask.d && this.m3ALocked) {
                this.mCameraManager.r().b0(true);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (focusTask.d) {
                Log.v(this.TAG, String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
            }
        } else {
            if (i10 != 3) {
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
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        Log.d(this.TAG, "onInactive", new Object[0]);
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mCallback.Cf().D(null);
        this.mCallback.zh().m(false);
        this.mVlogProConfigChanges = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.mModuleStateMgr.isPaused()) {
            return true;
        }
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (i10 == 24 || i10 == 25) {
            if (!s1.impl().isPresent() || !s1.impl().get().K4()) {
                if (handleVolumeKeyEvent(i10 == 24 || i10 == 88, true, keyEvent, keyEvent.getDevice() != null ? keyEvent.getDevice().isExternal() : false)) {
                    return true;
                }
            }
        } else if (i10 == 27 || i10 == 66) {
            if (keyEvent.getRepeatCount() == 0) {
                if (this.mIsPreviewing) {
                    Y3.g gVarA = Y3.g.a();
                    if (gVarA != null) {
                        gVarA.H();
                    }
                } else {
                    performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
                }
                return true;
            }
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
        super.onNewUriArrived(uri, z4, str, z7);
        if (this.mModuleStateMgr.w()) {
            this.mHandler.post(new q2(4, str, this, uri));
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
        p1 p1Var = this.mVlogProConfigChanges;
        if (p1Var != null) {
            p1Var.onOrientationChanged(i10, i11, i12);
        }
        if (!this.mModuleStateMgr.g() || this.mCallback.zh().d) {
            setOrientation(i10, i11);
        }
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
    public void onReviewCancelClicked() {
        getActivityOpt().ifPresent(new E3.b(this, 27));
        O0.a().onFinish();
        this.mIsPreviewing = false;
        B bA = B.a();
        if (bA != null) {
            bA.m2(null, false, false);
        }
        listenPhoneState(false);
        doLaterReleaseIfNeed();
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        getActivityOpt().ifPresent(new g1(this, 3));
        O0.a().onFinish();
        this.mIsPreviewing = false;
        B bA = B.a();
        if (bA != null) {
            bA.m2(null, false, true);
        }
        listenPhoneState(false);
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onShineChanged(int i10) {
        if (i10 == 239) {
            updatePreferenceInWorkThread(13);
        } else if (i10 != 246) {
            throw new RuntimeException("unknown configItem changed");
        }
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        if (!this.mModuleStateMgr.w()) {
            return false;
        }
        j1.impl().ifPresent(new com.android.camera.features.mode.capture.i(20));
        int recorderState = getRecorderState();
        X.k(recorderState, "onShutterButtonClick ", this.TAG);
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogK.i(str, "onShutterButtonClick mode=" + i10 + ", state=" + recorderState);
        if (recorderState != 1) {
            if (recorderState == 2) {
                pauseVideoRecording();
            } else if (recorderState == 4) {
                resumeVideoRecording();
            }
        } else {
            if (!checkCallingState()) {
                Log.d(this.TAG, "ignore in calling state", new Object[0]);
                return false;
            }
            startVideoRecording();
        }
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
        InterfaceC1087o0.impl().ifPresent(new c(24));
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        unlockAEAF();
        handlePreviewTouchEvent(z4, point);
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onThumbnailClicked(View view) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
        this.mCameraManager.r().j0();
        this.mCameraManager.j(0);
    }

    public void pauseVideoRecording() {
        Log.d(this.TAG, "pauseVideoRecording", new Object[0]);
        O0 o0A = O0.a();
        if (!this.mVlogProConfigChanges.v()) {
            Log.d(this.TAG, "too fast to pause recording.", new Object[0]);
            return;
        }
        p1 p1Var = this.mVlogProConfigChanges;
        if (p1Var != null) {
            p1Var.j();
            if (o0A != null) {
                o0A.onPause();
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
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

    @Override // com.android.camera.module.BaseModule, S3.a
    public void registerProtocol() {
        super.registerProtocol();
        Log.d(this.TAG, "registerProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(I.class, this);
        gVar.a(R0.class, this);
        getModuleCallback().H4().d(B.class, InterfaceC1098u0.class, F0.class, O0.class);
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void resumePreview() {
        previewWhenSessionSuccess();
    }

    public void resumeVideoRecording() {
        LogU.i(this.TAG, "onShutterButtonClick resumeVideoRecording");
        O0 o0A = O0.a();
        p1 p1Var = this.mVlogProConfigChanges;
        if (p1Var != null) {
            p1Var.n();
            if (o0A != null) {
                o0A.onResume();
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        Handler handler = this.mHandler;
        if (!z4 || handler == null) {
            return;
        }
        handler.post(new E1(this, 27));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording() || isSaving();
    }

    public void showPreview() {
        ContentValues contentValuesGenContentValues = genContentValues(2, 0, false);
        s1 s1VarA = s1.a();
        contentValuesGenContentValues.put("is_pending", (Integer) 1);
        s1VarA.p(contentValuesGenContentValues);
        this.mIsPreviewing = true;
    }

    public void startPreview() {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.r().D0(this);
            this.mCameraManager.r().J0(this);
            this.mCameraManager.r().O0(this.mCameraManager.o0());
            this.mCameraManager.N().R(this.mCameraManager.L());
            this.mModuleStateMgr.n(this.mCallback.h0());
            Log.d(this.TAG, " startPreview", new Object[0]);
            this.mVlogProConfigChanges.B8(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight(), this.mCameraManager.G0());
            SurfaceTexture surfaceTextureE3 = this.mVlogProConfigChanges.e3();
            Log.d(this.TAG, "InputSurfaceTexture " + surfaceTextureE3, new Object[0]);
            this.mCameraManager.r().d1(surfaceTextureE3 == null ? this.mCallback.getSurfaceTexture().a() : new Surface(surfaceTextureE3), 0, null, this.mOperatingMode, false, this);
        }
    }

    public void startSaveToLocal() {
        s1.impl().ifPresent(new C0745z(this, 27));
    }

    public void stopVideoRecording(boolean z4) {
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        LogK.i(str, "stopVideoRecording fromRelease=" + z4);
        O0 o0A = O0.a();
        if (!this.mModuleStateMgr.w() || o0A == null) {
            return;
        }
        this.mCameraManager.a1(false);
        keepScreenOnAwhile();
        o0A.onFinish();
        this.mVlogProConfigChanges.m();
        listenPhoneState(false);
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
    @JacocoForceIgnore
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public int supportScreenOrientation(int i10) {
        e eVar;
        com.xiaomi.microfilm.vlogpro.vp.a aVarA;
        int iH;
        VPItem vPItem = (VPItem) Z.a.g().v(VPItem.class);
        return (vPItem == null || (eVar = this.mFVProcessing) == null || (aVarA = eVar.a(X.g.d, vPItem.f15870id)) == null || aVarA.e() == 0 || (iH = aVarA.h()) == -1) ? super.supportScreenOrientation(i10) : C3294f.l(iH, super.supportScreenOrientation(i10));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void unRegisterModulePersistProtocol() {
        super.unRegisterModulePersistProtocol();
        Log.d(this.TAG, "unRegisterModulePersistProtocol", new Object[0]);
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
        Log.d(this.TAG, "unRegisterProtocol", new Object[0]);
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(I.class, this);
        gVar.b(R0.class, this);
        this.mCallback.H4().c();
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

    @Override // com.android.camera.module.BaseModule
    public void updateFlashPreference() {
        setFlashMode(((b0.D) Z.a.a().v(b0.D.class)).getComponentValue(this.mModuleIndex));
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
