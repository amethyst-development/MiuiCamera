package com.xiaomi.microfilm.vlog.mode;

import A.C0644w3;
import A.E1;
import A.H0;
import A.N;
import A.RunnableC0556f;
import A.RunnableC0571i;
import A.RunnableC0616r0;
import A.W;
import A.Y1;
import A3.C0693i0;
import Bg.l;
import Ge.a;
import Jg.i;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.W0;
import S3.g;
import Tc.f;
import V3.B;
import V3.F0;
import V3.I;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.O0;
import V3.R0;
import X.j;
import Xb.G;
import Xb.t;
import Y3.g;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.DialogInterface;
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
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.observeable.RxData;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.fragment.s;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.loader.camera2.FocusTask;
import com.android.camera.module.video.D;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import j3.C2791b;
import j6.C2797b;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import l4.E;
import miuix.appcompat.app.AlertDialog;
import p4.C3134a;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import v3.C3470n;
import v9.C3497a;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class LiveModuleSubVV extends BaseModule implements AbstractC0984a.f, InterfaceC1088p, AbstractC0984a.i {
    private static final String TAG = "LiveModuleSubVV";
    private String mBaseFileName;
    protected C1497p mBeautyValues;
    private Y3.a mLiveConfigChanges;
    private int mOldOriginVolumeStream;
    private long mOnResumeTime;
    private long mTouchFocusStartingTime;
    private com.android.camera.data.observeable.d mVmProcessing;
    private boolean mIsPreviewing = false;
    protected SensorStateManager.p mSensorStateListener = new a();

    public class a implements SensorStateManager.p {
        public a() {
        }

        @Override // com.android.camera.SensorStateManager.p
        @JacocoForceIgnore
        public final void a(double d) {
            if (InterfaceC1087o0.impl().get().If(true)) {
                return;
            }
            LiveModuleSubVV liveModuleSubVV = LiveModuleSubVV.this;
            if (((BaseModule) liveModuleSubVV).mModuleStateMgr.isPaused() || !i.t(System.currentTimeMillis(), liveModuleSubVV.mTouchFocusStartingTime, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || ((BaseModule) liveModuleSubVV).mCameraManager.I0() == null || !((BaseModule) liveModuleSubVV).mCameraManager.I0().L0() || liveModuleSubVV.isRecording()) {
                return;
            }
            LiveModuleSubVV.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            LiveModuleSubVV liveModuleSubVV = LiveModuleSubVV.this;
            return ((BaseModule) liveModuleSubVV).mModuleStateMgr.w() && ((BaseModule) liveModuleSubVV).mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.p
        @JacocoForceIgnore
        public final void d(float f10, boolean z4) {
            LiveModuleSubVV liveModuleSubVV = LiveModuleSubVV.this;
            if (z4) {
                f10 = ((C3305a) ((BaseModule) liveModuleSubVV).mAppStateMgr).f28147c;
            }
            ((C3305a) ((BaseModule) liveModuleSubVV).mAppStateMgr).d = f10;
            if (((BaseModule) liveModuleSubVV).mCameraManager.D() != 3 || ((BaseModule) liveModuleSubVV).mModuleStateMgr.g()) {
                EffectController.q().K(liveModuleSubVV.getShootRotation(((C3305a) ((BaseModule) liveModuleSubVV).mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (((BaseModule) LiveModuleSubVV.this).mModuleStateMgr.isPaused() || !o.K()) {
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
        LogK.v(TAG, "genContentValues: path=" + string);
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", strCreateName);
        contentValues.put("_display_name", string2);
        contentValues.put("mime_type", strB);
        contentValues.put("_data", string);
        contentValues.put("resolution", Integer.toString(this.mCameraManager.L().getWidth()) + "x" + Integer.toString(this.mCameraManager.L().getHeight()));
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        return contentValues;
    }

    private List<C2791b.a> getLiveVVTags() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2791b.a("com.xiaomi.live_vv", null, C2791b.b(30)));
        return arrayList;
    }

    private int initLiveConfig() {
        Y3.a aVarA = Y3.a.a();
        this.mLiveConfigChanges = aVarA;
        if (aVarA == null) {
            getModuleCallback().H4().f(Y3.a.class);
            Y3.a aVarA2 = Y3.a.a();
            this.mLiveConfigChanges = aVarA2;
            aVarA2.W();
        }
        this.mLiveConfigChanges.q7();
        this.mLiveConfigChanges.getClass();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$14() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onNewUriArrived$12(String str, Uri uri, g gVar) {
        ContentValues contentValuesI = gVar.i();
        if (contentValuesI == null) {
            return;
        }
        String asString = contentValuesI.getAsString("title");
        String asString2 = contentValuesI.getAsString("_data");
        Log.d(TAG, N.g("newUri: ", str, " | ", asString), new Object[0]);
        if (asString.equals(str)) {
            gVar.g(uri, asString2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onNewUriArrived$13(String str, Uri uri) {
        g.a.f8386a.d(Y3.g.class).ifPresent(new Y1(6, str, uri));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewCancelClicked$8(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReviewDoneClicked$7(FragmentActivity fragmentActivity) {
        fragmentActivity.setVolumeControlStream(this.mOldOriginVolumeStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setFrameAvailable$4(RxData.c cVar) throws Exception {
        onProcessingSateChanged(((Integer) cVar.f12835a).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setFrameAvailable$5() {
        com.android.camera.data.observeable.d dVar = this.mVmProcessing;
        if (dVar != null) {
            dVar.f12839a.a(this).subscribe(new f(this, 4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$9() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showAuthError$0(FragmentActivity fragmentActivity, DialogInterface dialogInterface, int i10) {
        fragmentActivity.startActivity(new Intent("android.settings.DATE_SETTINGS"));
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showAuthError$1(DialogInterface dialogInterface, int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showAuthError$2(final FragmentActivity fragmentActivity) {
        AlertDialog.a aVar = new AlertDialog.a(fragmentActivity);
        aVar.H(R.string.fp9);
        aVar.n(R.string.fp8);
        aVar.d(false);
        aVar.B(R.string.fp7, new DialogInterface.OnClickListener() { // from class: com.xiaomi.microfilm.vlog.mode.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                LiveModuleSubVV.lambda$showAuthError$0(fragmentActivity, dialogInterface, i10);
            }
        });
        aVar.s(R.string.gm_, new c());
        aVar.L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAuthError$3() {
        getActivityOpt().ifPresent(new s(17, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startSaveToLocal$11(Y3.g gVar) {
        ContentValues contentValuesI = gVar.i();
        C3134a c3134aW = gVar.w();
        if (contentValuesI == null || c3134aW == null) {
            return;
        }
        c3134aW.j(System.currentTimeMillis());
        contentValuesI.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        Location locationC = q3.b.j().f27599a.c();
        if (locationC == null) {
            locationC = q3.b.j().f27599a.e();
        }
        int iB = r9.d.b();
        E.a aVar = new E.a();
        aVar.f23509a = c3134aW.f27439a;
        aVar.f23474r = null;
        aVar.f23476t = c3134aW.d;
        aVar.f23477u = true;
        aVar.f23478v = false;
        aVar.f23517l = locationC;
        aVar.f23479w = iB;
        aVar.f23475s = null;
        aVar.f23480x = getLiveVVTags();
        this.mCallback.L2().e(aVar.a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$6(FragmentActivity fragmentActivity) {
        this.mOldOriginVolumeStream = fragmentActivity.getVolumeControlStream();
        fragmentActivity.setVolumeControlStream(3);
    }

    private void onProcessingSateChanged(int i10) {
        if (i10 != 7) {
            return;
        }
        pausePreview();
    }

    private void previewWhenSessionSuccess() {
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(j.f9991k);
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
            l.u(CameraSchedulers.sCameraSetupScheduler, new E1(this, 25));
        }
    }

    @JacocoForceIgnore
    private void showAuthError() {
        this.mHandler.post(new RunnableC0571i(this, 26));
    }

    @MainThread
    private void startVideoRecording() {
        keepScreenOn();
        this.mCameraManager.a1(true);
        O0 o0A = O0.a();
        o0A.le(this);
        Y3.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.K3();
            getActivityOpt().ifPresent(new com.xiaomi.microfilm.vlog.mode.a(this, 0));
        }
        C1439d.f().r();
        o0A.onStart();
        listenPhoneState(true);
        trackGeneralInfo(false, this.mBeautyValues, false, 0, Boolean.FALSE);
    }

    @JacocoForceIgnore
    private void trackLiveRecordingParams() {
    }

    private void trackLiveVideoParams() {
        this.mLiveConfigChanges.u2();
    }

    private void updateDeviceOrientation() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    private void updateFilter() {
        int iK = h.K();
        Log.v(TAG, "updateFilter: 0x" + Integer.toHexString(iK));
        EffectController.q().L(iK);
    }

    private void updateFocusMode() {
        this.mCameraManager.a0(this.mCameraManager.I0().a0(getFocusMode()));
    }

    private void updateFpsRange() {
        this.mCameraManager.N().J(new Range<>(30, 30));
    }

    private void updatePictureAndPreviewSize() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List listC0 = capabilities.c0(capabilities.b, SurfaceTexture.class);
        this.mLiveConfigChanges.getClass();
        this.mCameraManager.p0(new Size(3840, 2160));
        Log.d(TAG, "previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        this.mCameraManager.Y(null);
        Size sizeE = C3470n.e(listC0, (double) h.H(1.7777777f, this.mCameraManager.getCapabilities()), C3294f.f28100f, C3294f.f28101g);
        Log.d(TAG, "displaySize: " + sizeE.toString(), new Object[0]);
        updateCameraScreenNailSize(sizeE.getWidth(), sizeE.getHeight());
    }

    private void updateVideoStabilization() {
        if (isDeviceAndModuleAlive()) {
            if (this.mCameraManager.x0() || !C0998h.M0(this.mCameraManager.getCapabilities())) {
                Log.d(TAG, "videoStabilization: OIS", new Object[0]);
                this.mCameraManager.N().B(false);
                this.mCameraManager.N().C(true);
                this.mCallback.Cf().m(1.0f, 1.0f);
                return;
            }
            Log.d(TAG, "videoStabilization: EIS", new Object[0]);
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
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    @Override // com.android.camera.module.BaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 2) {
            updateFilter();
        } else if (i10 == 3) {
            getCameraManager().F(false);
        } else if (i10 == 14) {
            updateFocusMode();
        } else if (i10 != 15) {
            if (i10 == 19 || i10 == 20) {
                updateFpsRange();
            } else if (i10 == 24) {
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
                        } else if (i10 != 137) {
                            if (i10 == 139) {
                                updateOpMode();
                            } else if (i10 == 51966) {
                                updateSessionParams();
                            } else if (i10 != 47) {
                                if (i10 != 48 && i10 != 54) {
                                    if (i10 != 55) {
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
                                    } else {
                                        updateModuleRelated();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public void doReverse() {
        Y3.a aVar = this.mLiveConfigChanges;
        if (aVar == null || aVar.isRecording()) {
            return;
        }
        LogK.i(TAG, "doReverse");
        this.mLiveConfigChanges.x();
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

    @Override // com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new C1527n(16));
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
            getWindowOpt().ifPresent(new Zc.c(23));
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

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        return false;
    }

    @Override // V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return isRecording() || this.mCameraManager.D() == 3;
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
    @JacocoForceIgnore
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
        Y3.a aVar = this.mLiveConfigChanges;
        return aVar != null && aVar.isRecording();
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isSaving() {
        com.android.camera.data.observeable.d dVar = this.mVmProcessing;
        return dVar != null && dVar.getCurrentState() == 7;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isSelectingCapturedResult() {
        return false;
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
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean judgeTapableRectByUiStyle() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        l.u(CameraSchedulers.sASDScheduler, new RunnableC0616r0(this, 28));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        if (isRecording()) {
            stopVideoRecording(true);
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
        Y3.g gVarA = Y3.g.a();
        if (gVarA == null) {
            return super.onBackPressed();
        }
        com.android.camera.data.observeable.d dVar = this.mVmProcessing;
        if (dVar == null || dVar.getCurrentState() == 7) {
            return true;
        }
        gVarA.o();
        return true;
    }

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onCameraError(int i10) {
        if (G.c() && isRecording()) {
            stopVideoRecording(true);
        }
        super.onCameraError(i10);
    }

    public void onCameraOpened() {
        int iInitLiveConfig = initLiveConfig();
        if (iInitLiveConfig == 2 || iInitLiveConfig == 3 || iInitLiveConfig == 4) {
            showAuthError();
            return;
        }
        initializeFocusManager();
        updatePreferenceTrampoline(j.f9990j);
        startPreview();
        this.mVmProcessing = (com.android.camera.data.observeable.d) Z.a.d().a(com.android.camera.data.observeable.d.class);
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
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
            if (focusTask.f15666g) {
                return;
            }
        } else if (i10 != 3) {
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
            boolean zO0 = this.mLiveConfigChanges.o0();
            if (!this.mIsPreviewing || !zO0) {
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

    @Override // P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        super.onNewUriArrived(uri, z4, str, z7);
        if (this.mModuleStateMgr.w()) {
            this.mHandler.post(new Fc.h(5, str, uri));
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
        Y3.a aVar = this.mLiveConfigChanges;
        if (aVar != null) {
            aVar.onOrientationChanged(i10, i11, i12);
        }
        if (!this.mModuleStateMgr.g() || this.mCallback.zh().d) {
            setOrientation(i10, i11);
        }
    }

    @JacocoForceIgnore
    public void onPauseButtonClick() {
        O0 o0A = O0.a();
        if (this.mLiveConfigChanges.isRecording()) {
            this.mLiveConfigChanges.g9();
            if (o0A != null) {
                LogU.i(TAG, "onPauseButtonClick onPause");
                o0A.onPause();
                return;
            }
            return;
        }
        trackLiveRecordingParams();
        this.mLiveConfigChanges.k1();
        if (o0A != null) {
            LogU.i(TAG, "onPauseButtonClick onResume");
            o0A.onResume();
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

    @Override // V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        getActivityOpt().ifPresent(new com.xiaomi.microfilm.dualcam.mode.g(this, 2));
        O0.a().onFinish();
        this.mIsPreviewing = false;
        B bA = B.a();
        if (bA != null) {
            bA.k2(null, false, false);
        }
        doLaterReleaseIfNeed();
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        getActivityOpt().ifPresent(new H0(this, 24));
        O0.a().onFinish();
        this.mIsPreviewing = false;
        B bA = B.a();
        if (bA != null) {
            bA.k2(null, false, true);
        }
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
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
        LogU.i(TAG, "onShutterButtonClick");
        Y3.a aVar = this.mLiveConfigChanges;
        int iN6 = aVar != null ? aVar.n6() : 1;
        if (iN6 != 2) {
            if (iN6 == 3) {
                LogU.i(TAG, "onShutterButtonClick stopVideoRecording");
                stopVideoRecording(false);
            }
        } else {
            if (!checkCallingState()) {
                Log.d(TAG, "ignore in calling state", new Object[0]);
                O0 o0A = O0.a();
                o0A.le(this);
                o0A.Ye();
                return false;
            }
            LogU.i(TAG, "onShutterButtonClick startVideoRecording");
            startVideoRecording();
            InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
            if (interfaceC1072hA != null) {
                interfaceC1072hA.Ua();
            }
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
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || !this.mCameraManager.r().Z() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || !this.mCameraManager.i0() || handleBackStackFromTapDown(i10, i11)) {
            return;
        }
        InterfaceC1087o0.impl().ifPresent(new Y1.d(25));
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
        if (keyEvent.getRepeatCount() == 0 && z4) {
            if (isIgnoreTouchEvent()) {
                Log.w(TAG, "ignore volume key", new Object[0]);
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
        S3.g gVar = g.a.f8386a;
        gVar.a(InterfaceC1088p.class, this);
        gVar.a(R0.class, this);
        gVar.a(I.class, this);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.u()) {
            getModuleCallback().H4().d(B.class, InterfaceC1098u0.class, F0.class, O0.class);
        } else {
            getModuleCallback().H4().d(B.class, F0.class, O0.class);
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void resumePreview() {
        previewWhenSessionSuccess();
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        Handler handler = this.mHandler;
        if (!z4 || handler == null) {
            return;
        }
        handler.post(new RunnableC0556f(this, 26));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording() || isSaving();
    }

    public void showPreview() {
        ContentValues contentValuesGenContentValues = genContentValues(2, 0, false);
        Y3.g gVarA = Y3.g.a();
        contentValuesGenContentValues.put("is_pending", (Integer) 1);
        gVarA.p(contentValuesGenContentValues);
        this.mIsPreviewing = true;
    }

    public void startPreview() {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.r().D0(this);
            this.mCameraManager.r().J0(this);
            this.mCameraManager.N().R(this.mCameraManager.L());
            this.mModuleStateMgr.n(this.mCallback.h0());
            Log.d(TAG, "LiveModule, startPreview", new Object[0]);
            checkDisplayOrientation();
            this.mLiveConfigChanges.B8(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight(), this.mCameraManager.G0());
            if (isSelectingCapturedResult()) {
                return;
            }
            this.mCameraManager.r().d1(new Surface(this.mLiveConfigChanges.e3()), 0, null, this.mOperatingMode, false, this);
        }
    }

    public void startSaveToLocal() {
        g.a.f8386a.d(Y3.g.class).ifPresent(new C0693i0(this, 23));
    }

    public void stopVideoRecording(boolean z4) {
        LogK.i(TAG, "stopVideoRecording fromRelease=" + z4);
        O0 o0A = O0.a();
        if (!this.mModuleStateMgr.w() || o0A == null) {
            return;
        }
        this.mCameraManager.a1(false);
        keepScreenOnAwhile();
        o0A.onPause();
        this.mLiveConfigChanges.g9();
        if (this.mLiveConfigChanges.o0()) {
            trackLiveVideoParams();
            showPreview();
            o0A.onFinish();
        }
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
    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void unRegisterModulePersistProtocol() {
        super.unRegisterModulePersistProtocol();
        Log.d(TAG, "unRegisterModulePersistProtocol", new Object[0]);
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
        gVar.b(I.class, this);
        this.mCallback.H4().c();
    }

    public void unlockAEAF() {
        Log.d(TAG, "unlockAEAF", new Object[0]);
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
