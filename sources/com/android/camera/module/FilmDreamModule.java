package com.android.camera.module;

import A.C0624s3;
import A.D1;
import A.K0;
import A.O1;
import A.S3;
import A3.C0713o;
import A3.C0740x0;
import A3.R0;
import Ge.a;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import S3.g;
import V3.F0;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.O0;
import V3.c1;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCaptureSession;
import android.location.Location;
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
import b0.C1297f0;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.data.observeable.RxData;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.loader.camera2.FocusTask;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import j3.C2791b;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import l4.E;
import p4.C3134a;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import v3.C3470n;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FilmDreamModule extends BaseModule implements AbstractC0984a.f, InterfaceC1088p {
    private static final int MSG_WAIT_SHUTTER_SOUND_FINISH = 256;
    private static final long START_RECORDING_OFFSET = 300;
    private static final String TAG = "FilmDreamModule";
    private com.android.camera.data.observeable.a mFilmDreamProcessing;
    private V3.N mLiveConfigChanges;
    private int mOldOriginVolumeStream;
    private long mOnResumeTime;
    private long mTouchFocusStartingTime;
    private int mQuality = 5;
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
            FilmDreamModule filmDreamModule = FilmDreamModule.this;
            if (filmDreamModule.mModuleStateMgr.isPaused() || !Jg.i.t(System.currentTimeMillis(), filmDreamModule.mTouchFocusStartingTime, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) || filmDreamModule.mCameraManager.I0() == null || !filmDreamModule.mCameraManager.I0().L0() || filmDreamModule.isRecording()) {
                return;
            }
            FilmDreamModule.super.onDeviceKeepMoving(d);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            FilmDreamModule filmDreamModule = FilmDreamModule.this;
            return filmDreamModule.mModuleStateMgr.w() && filmDreamModule.mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.p
        @JacocoForceIgnore
        public final void d(float f10, boolean z4) {
            Log.d(FilmDreamModule.TAG, A.S.e(f10, "onDeviceOrientationChanged: "), new Object[0]);
            FilmDreamModule filmDreamModule = FilmDreamModule.this;
            if (z4) {
                f10 = ((C3305a) filmDreamModule.mAppStateMgr).f28147c;
            }
            ((C3305a) filmDreamModule.mAppStateMgr).d = f10;
            if (filmDreamModule.mModuleStateMgr.g()) {
                EffectController.q().K(filmDreamModule.getShootRotation(((C3305a) filmDreamModule.mAppStateMgr).d));
            }
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void e(float f10, float f11) {
            if (FilmDreamModule.this.mModuleStateMgr.isPaused() || !com.android.camera.data.data.o.K()) {
                return;
            }
            EffectController.q().Q(f10, f11);
        }

        @Override // com.android.camera.SensorStateManager.p
        public final void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    @JacocoForceIgnore
    private void doLaterReleaseIfNeed() {
        K k10 = this.mCallback;
        if (k10 != null && k10.isActivityPaused()) {
            this.mCallback.a1();
            this.mCallback.sf(this, true);
        }
    }

    private ContentValues genContentValues(int i10) {
        String str = new SimpleDateFormat(Global.getContext().getString(R.string.gvc), Locale.ENGLISH).format(new Date(System.currentTimeMillis()));
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(com.android.camera.module.video.D.a(i10));
        String string = sbG.toString();
        String strB = com.android.camera.module.video.D.b(i10);
        String str2 = l4.C.f23452f + '/' + string;
        Log.v(TAG, "genContentValues: path=" + str2);
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", str);
        contentValues.put("_display_name", string);
        contentValues.put("mime_type", strB);
        contentValues.put("_data", str2);
        contentValues.put("resolution", Integer.toString(this.mCameraManager.L().getWidth()) + "x" + Integer.toString(this.mCameraManager.L().getHeight()));
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        return contentValues;
    }

    @JacocoIgnore(ignore = false, key = "isEISPreviewSupported", type = 2)
    private boolean isEisOn() {
        return !this.mCameraManager.x0() && C0998h.M0(this.mCameraManager.getCapabilities());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$9() {
        updatePreferenceTrampoline(95);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onNewUriArrived$6(String str, Uri uri, V3.O o10) {
        ContentValues contentValuesI = o10.i();
        if (contentValuesI == null) {
            return;
        }
        String asString = contentValuesI.getAsString("title");
        String asString2 = contentValuesI.getAsString("_data");
        Log.d(TAG, A.N.g("newUri: ", str, " | ", asString), new Object[0]);
        if (asString.equals(str)) {
            o10.g(uri, asString2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onNewUriArrived$7(String str, Uri uri) {
        g.a.f8386a.d(V3.O.class).ifPresent(new E(str, uri, 0));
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
        com.android.camera.data.observeable.a aVar = this.mFilmDreamProcessing;
        aVar.f12836a.a(this).subscribe(new G1.f(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setOrientationParameter$5() {
        this.mCameraManager.N().y(((C3305a) this.mAppStateMgr).f28147c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$2(FragmentActivity fragmentActivity) {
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
        updatePreferenceInWorkThread(X.j.f9991k);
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
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new D1(this, 21));
        }
    }

    private void showPreview() {
        V3.O.a().p(genContentValues(2));
    }

    @MainThread
    private void startVideoRecording() {
        if (isDeparted() || this.mLiveConfigChanges.isRecording()) {
            return;
        }
        Log.e(TAG, "startVideoRecording", new Object[0]);
        keepScreenOn();
        C1439d.f().r();
        O0 o0A = O0.a();
        o0A.le(this);
        getActivityOpt().ifPresent(new C0713o(this, 14));
        this.mLiveConfigChanges.onOrientationChanged(0, ((C3305a) this.mAppStateMgr).b, this.mCameraManager.l());
        this.mLiveConfigChanges.e();
        o0A.onStart();
        listenPhoneState(true);
    }

    private void updateBeauty() {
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
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List listC0 = capabilities.c0(capabilities.b, SurfaceTexture.class);
        this.mLiveConfigChanges.getClass();
        this.mCameraManager.p0(new Size(3840, 2160));
        Log.d(TAG, "previewSize: " + this.mCameraManager.L().toString(), new Object[0]);
        this.mCameraManager.Y(null);
        Size sizeE = C3470n.e(listC0, (double) com.android.camera.data.data.h.H(1.7777777f, this.mCameraManager.getCapabilities()), C3294f.f28100f, C3294f.f28101g);
        Log.d(TAG, "displaySize: " + sizeE.toString(), new Object[0]);
        updateCameraScreenNailSize(sizeE.getWidth(), sizeE.getHeight());
    }

    private void updateVideoStabilization() {
        if (isDeviceAndModuleAlive()) {
            if (!isEisOn()) {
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

    @JacocoForceIgnore
    public boolean checkStopVideoRecording(boolean z4, O0 o02) {
        Handler handler = this.mHandler;
        if (handler == null || !handler.hasMessages(256)) {
            return (!z4 || this.mLiveConfigChanges.v()) && this.mModuleStateMgr.w() && o02 != null;
        }
        this.mHandler.removeMessages(256);
        Log.d(TAG, "skip stopVideoRecording & remove startVideoRecording", new Object[0]);
        return false;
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
    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 != 2) {
            if (i10 == 3) {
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
                    } else if (i10 != 42 && i10 != 50 && i10 != 66) {
                        if (i10 == 95) {
                            initializeMetaDataCallback(this);
                        } else if (i10 != 137) {
                            if (i10 == 139) {
                                updateOpMode();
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
                                } else {
                                    updateModuleRelated();
                                }
                            }
                        }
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
            getWindowOpt().ifPresent(new com.android.camera.features.mode.capture.f(10));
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
            getWindowOpt().ifPresent(new a2.d(14));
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
        if (i10 != 256) {
            return super.handleMessage(i10, message);
        }
        startVideoRecording();
        return true;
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
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(256)) {
            return true;
        }
        V3.N n5 = this.mLiveConfigChanges;
        return n5 != null && n5.isRecording();
    }

    @Override // V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isSaving() {
        com.android.camera.data.observeable.a aVar = this.mFilmDreamProcessing;
        return aVar != null && aVar.getCurrentState() == 6;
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
        return !isRecording();
    }

    @Override // com.android.camera.module.BaseModule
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
        Bg.l.u(CameraSchedulers.sASDScheduler, new S3(this, 24));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onActionStop() {
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(256)) {
            this.mHandler.removeMessages(256);
            Log.d(TAG, "skip stopVideoRecording & remove startVideoRecording", new Object[0]);
        }
        if (isRecording()) {
            stopVideoRecording(true, false);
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

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onBackPressed() {
        if (isRecording()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
            if (jCurrentTimeMillis - ((C3305a) interfaceC3306b).f28146a > com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                ((C3305a) interfaceC3306b).f28146a = jCurrentTimeMillis;
                LogU.i(TAG, "onBackPressed, press again to stop recording");
                c1.impl().ifPresent(new C1527n(4));
            } else {
                stopVideoRecording(true, false);
            }
            return true;
        }
        V3.O oA = V3.O.a();
        if (oA == null) {
            return super.onBackPressed();
        }
        com.android.camera.data.observeable.a aVar = this.mFilmDreamProcessing;
        if (aVar != null && aVar.getCurrentState() != 6) {
            oA.o();
        }
        return true;
    }

    public void onCameraOpened() {
        S3.g gVar = g.a.f8386a;
        V3.N n5 = (V3.N) gVar.c(V3.N.class);
        this.mLiveConfigChanges = n5;
        if (n5 == null) {
            getModuleCallback().H4().f(V3.N.class);
            V3.N n10 = (V3.N) gVar.c(V3.N.class);
            this.mLiveConfigChanges = n10;
            n10.W();
        }
        this.mLiveConfigChanges.q7();
        initializeFocusManager();
        updatePreferenceTrampoline(X.j.f9990j);
        startPreview();
        this.mCallback.B().f56A = com.android.camera.data.data.v.h();
        this.mCallback.Cf().D(this.mLiveConfigChanges);
        this.mFilmDreamProcessing = (com.android.camera.data.observeable.a) Z.a.d().a(com.android.camera.data.observeable.a.class);
        this.mOnResumeTime = SystemClock.uptimeMillis();
        this.mHandler.sendEmptyMessage(4);
        this.mHandler.sendEmptyMessage(31);
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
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
        if (i10 != 1) {
            if (i10 == 2 && focusTask.d) {
                Log.v(TAG, String.format(Locale.ENGLISH, "AutoFocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
                return;
            }
            return;
        }
        Log.v(TAG, String.format(Locale.ENGLISH, "FocusTime=%1$dms focused=%2$b", Long.valueOf(focusTask.c()), Boolean.valueOf(focusTask.d)));
        if (!this.mCameraManager.I0().G0() && this.mCameraManager.D() != 3) {
            this.mCameraManager.j(1);
        }
        this.mCameraManager.I0().p0(focusTask);
        this.mCallback.zh().h();
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        Log.d(TAG, "onInactive", new Object[0]);
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().M0();
        }
        K k10 = this.mCallback;
        if (k10 != null) {
            if (k10.B().f83y != null) {
                this.mCallback.Cf().D(null);
                this.mCallback.Cf().requestRender();
            }
            this.mCallback.zh().h();
        }
        resetScreenOn();
        closeCamera();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.mCallback.zh().m(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004c  */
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
        com.android.camera.data.observeable.a aVar = this.mFilmDreamProcessing;
        int currentState = aVar != null ? aVar.getCurrentState() : 0;
        if (currentState != 0 && currentState != 1) {
            return false;
        }
        if (i10 == 24 || i10 == 25) {
            if (handleVolumeKeyEvent(i10 == 24 || i10 == 88, true, keyEvent, keyEvent.getDevice() != null ? keyEvent.getDevice().isExternal() : false)) {
                return true;
            }
        } else if (i10 == 27 || i10 == 66) {
            if (keyEvent.getRepeatCount() == 0) {
                V3.O oA = V3.O.a();
                if (oA != null) {
                    oA.H();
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

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        super.onNewUriArrived(uri, z4, str, z7);
        if (this.mModuleStateMgr.w()) {
            this.mHandler.post(new R0(8, str, uri));
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onOrientationChanged(int i10, int i11, int i12) {
        setOrientation(i10, i11);
        V3.N n5 = this.mLiveConfigChanges;
        if (n5 != null) {
            n5.onOrientationChanged(i10, i11, this.mCameraManager.l());
        }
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
        getActivityOpt().ifPresent(new K0(this, 15));
        O0 o0A = O0.a();
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.setAlertAnim(false);
        }
        o0A.onFinish();
        V3.B.a().c1(null, false);
        doLaterReleaseIfNeed();
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        getActivityOpt().ifPresent(new C0740x0(this, 13));
        O0 o0A = O0.a();
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.setAlertAnim(false);
        }
        o0A.onFinish();
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.c1(null, false);
        } else {
            Log.w(TAG, "onReviewDoneClicked: get ConfigChanges return null. ", new Object[0]);
        }
        doLaterReleaseIfNeed();
    }

    @Override // V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        LogU.i(TAG, "onShutterButtonClick ");
        com.android.camera.data.observeable.a aVar = this.mFilmDreamProcessing;
        int currentState = aVar != null ? aVar.getCurrentState() : 0;
        if (!isRecording() && currentState == 0) {
            V3.N n5 = this.mLiveConfigChanges;
            if (n5 != null && !n5.x0()) {
                return false;
            }
            if (!checkCallingState()) {
                Log.d(TAG, "ignore in calling state", new Object[0]);
                O0.a().Ye();
                return false;
            }
            Handler handler = this.mHandler;
            if (handler == null || handler.hasMessages(256) || !C0624s3.c()) {
                LogU.i(TAG, "onShutterButtonClick startVideoRecording");
                startVideoRecording();
            } else {
                playCameraSound(2);
                this.mHandler.sendEmptyMessageDelayed(256, 300L);
            }
            this.mModuleStateMgr.q(i10);
            InterfaceC1072h interfaceC1072hA = InterfaceC1072h.a();
            if (interfaceC1072hA != null) {
                interfaceC1072hA.Ua();
            }
        } else if (this.mLiveConfigChanges.isRecording()) {
            LogU.i(TAG, "onShutterButtonClick stopVideoRecording");
            stopVideoRecording(true, true);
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
    @JacocoForceIgnore
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || !this.mCameraManager.r().Z() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0) {
            return;
        }
        if (!this.mCameraManager.i0()) {
            Log.w(TAG, "onSingleTapUp: frame not available", new Object[0]);
            return;
        }
        if (handleBackStackFromTapDown(i10, i11) || isRecording()) {
            return;
        }
        InterfaceC1087o0.impl().get().w9(true);
        this.mTouchFocusStartingTime = System.currentTimeMillis();
        Point point = new Point(i10, i11);
        mapTapCoordinate(point);
        unlockAEAF();
        handlePreviewTouchEvent(z4, point);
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
        gVar.a(V3.R0.class, this);
        gVar.a(V3.I.class, this);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.u()) {
            getModuleCallback().H4().d(V3.B.class, InterfaceC1098u0.class, F0.class, O0.class);
        } else {
            getModuleCallback().H4().d(V3.B.class, F0.class, O0.class);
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
        handler.post(new O1(this, 20));
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording() || isSaving();
    }

    public void startPreview() {
        if (isDeviceAndModuleAlive()) {
            this.mCameraManager.r().D0(this);
            this.mCameraManager.r().J0(this);
            this.mCameraManager.N().R(this.mCameraManager.L());
            this.mQuality = C1297f0.g(this.mCameraManager.L());
            this.mModuleStateMgr.n(this.mCallback.h0());
            Log.d(TAG, " startPreview", new Object[0]);
            checkDisplayOrientation();
            this.mLiveConfigChanges.B8(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight(), this.mCameraManager.G0());
            Surface surface = new Surface(this.mLiveConfigChanges.e3());
            if (isSelectingCapturedResult()) {
                return;
            }
            this.mCameraManager.r().d1(surface, 0, null, this.mOperatingMode, false, this);
        }
    }

    public void startSaveToLocal() {
        V3.O oA = V3.O.a();
        ContentValues contentValuesI = oA.i();
        C3134a c3134aW = oA.w();
        if (contentValuesI == null || c3134aW == null) {
            return;
        }
        c3134aW.j(System.currentTimeMillis());
        contentValuesI.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2791b.a("com.xiaomi.film_dream", null, C2791b.b(30)));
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
        aVar.f23480x = arrayList;
        getModuleCallback().L2().e(aVar.a(), false);
    }

    public void stopVideoRecording(boolean z4, boolean z7) {
        C1439d.f().r();
        O0 o0A = O0.a();
        if (checkStopVideoRecording(z7, o0A)) {
            Log.e(TAG, "stopVideoRecording", new Object[0]);
            keepScreenOnAwhile();
            o0A.onPause();
            if (z4) {
                this.mLiveConfigChanges.m();
            }
            showPreview();
            if (this.mLiveConfigChanges.o0()) {
                o0A.onFinish();
                if (!this.mModuleStateMgr.isPaused()) {
                    playCameraSound(3);
                }
            }
            listenPhoneState(false);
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
        Log.d(TAG, "unRegisterModulePersistProtocol", new Object[0]);
        K k10 = this.mCallback;
        if (k10 != null) {
            if (k10.B().f83y != null) {
                this.mCallback.Cf().D(null);
                this.mCallback.Cf().requestRender();
            }
            this.mCallback.H4().a();
        }
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(V3.R0.class, this);
        gVar.b(V3.I.class, this);
        getModuleCallback().H4().c();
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
