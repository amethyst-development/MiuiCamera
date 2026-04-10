package com.android.camera.module.pano;

import A.C0624s3;
import A.C0649x3;
import A.J;
import A.P0;
import A.S3;
import A3.C0740x0;
import Bg.l;
import Ge.a;
import Hg.g;
import Ib.i;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.G;
import S3.g;
import V1.p;
import V3.B;
import V3.H0;
import V3.InterfaceC1072h;
import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import V3.InterfaceC1108z0;
import V3.O0;
import V3.R0;
import X.j;
import Xb.C1116f;
import a2.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.hardware.SensorEvent;
import android.hardware.camera2.CameraCaptureSession;
import android.os.Message;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.C1426a;
import com.android.camera.R;
import com.android.camera.SensorStateManager;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.f;
import com.android.camera.fragment.s;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.panorama.GyroscopeRoundDetector;
import com.android.camera.panorama.MorphoPanoramaGP3;
import com.android.camera.panorama.PanoramaSetting;
import com.android.camera.panorama.RoundDetector;
import com.android.camera.panorama.SensorFusion;
import com.android.camera.panorama.SensorInfoManager;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import l4.C;
import s0.C3294f;
import s3.InterfaceC3314j;
import v3.C3470n;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PanoramaModuleBase extends BaseModule implements InterfaceC1088p {
    private static final int MAX_BURST_BUFFER_SIZE = 4;
    private static final int SENSOR_LIST = 154;
    private static final String TAG = "PanoramaModuleBase";
    protected int mCameraOrientation;
    protected int mGoalAngle;
    protected int mGoalAngleVertical;
    private boolean mIsRegisterSensorListener;
    protected boolean mIsVertical;
    protected String mMistatsStopMode;
    protected PanoramaSetting mPanoramaSetting;
    protected int mPictureHeight;
    protected int mPictureWidth;
    protected RoundDetector mRoundDetector;
    protected SensorFusion mSensorFusion;
    protected ArrayList<SensorInfoManager> mSensorInfoManagerList;
    protected int mSmallPreviewHeight;
    protected int mSmallPreviewHeightVertical;
    protected Size mThumbnailViewSize;
    protected float mViewAngleH;
    protected float mViewAngleV;
    protected final MorphoPanoramaGP3.InitParam mInitParam = new MorphoPanoramaGP3.InitParam();
    private final SensorStateManager.p mSensorStateListener = new a();

    public class a extends SensorStateManager.o {
        public a() {
        }

        @Override // com.android.camera.SensorStateManager.p
        public final boolean c() {
            PanoramaModuleBase panoramaModuleBase = PanoramaModuleBase.this;
            return ((BaseModule) panoramaModuleBase).mModuleStateMgr.w() && ((BaseModule) panoramaModuleBase).mCameraManager.D() != 0;
        }

        @Override // com.android.camera.SensorStateManager.o, com.android.camera.SensorStateManager.p
        public final void onSensorChanged(SensorEvent sensorEvent) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.B3()) {
                PanoramaModuleBase.this.mSensorFusion.onSensorChanged(sensorEvent);
            }
        }
    }

    private Size getBestPanoPictureSize(List<Size> list, int i10) {
        Size sizeA;
        C0649x3.g(list, 0, i10, this.mModuleIndex, this.mCameraManager.G0(), this.mCameraManager.getCapabilities());
        int i11 = C3294f.f28101g;
        int i12 = C3294f.f28100f;
        if (i11 < i12) {
            i12 = i11;
            i11 = i12;
        }
        double dAbs = Math.abs((((double) i11) / ((double) i12)) - 2.0d);
        ArrayList<Size> arrayList = C0649x3.f426a;
        if (dAbs < 0.02d) {
            sizeA = C0649x3.a(arrayList, 2.0f, 0);
            if (g.s(sizeA)) {
                sizeA = C0649x3.a(arrayList, 1.7777777f, 0);
            }
        } else {
            sizeA = C0649x3.a(arrayList, 1.7777777f, 0);
        }
        return g.s(sizeA) ? arrayList.get(0) : sizeA;
    }

    @JacocoForceIgnore
    private Size getThumbnailViewSize() {
        int iWidth;
        int dimensionPixelSize;
        H0 h02 = (H0) g.a.f8386a.c(H0.class);
        if (h02 == null) {
            return null;
        }
        int iYb = h02.Yb();
        this.mIsVertical = iYb == 5 || iYb == 6;
        Size sizeTf = h02.Tf();
        if (sizeTf != null) {
            return new Size(sizeTf.getWidth(), sizeTf.getHeight());
        }
        Resources resources = Global.getApplication().getResources();
        if (this.mIsVertical) {
            iWidth = resources.getDimensionPixelSize(R.dimen.d6u);
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.d6v);
        } else {
            iWidth = v.f().width();
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.d6r);
        }
        return new Size(iWidth, dimensionPixelSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFirstFrameArrived$4() {
        updatePreferenceTrampoline(j.f10000t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerProtocol$0(K k10) {
        k10.H4().d(B.class, O0.class, InterfaceC1098u0.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$registerSensorListener$2(K k10) {
        k10.zh().n(this.mSensorStateListener);
        SensorStateManager sensorStateManagerZh = k10.zh();
        boolean z4 = C3593b.f29847h;
        sensorStateManagerZh.g(154, C3593b.C0436b.f29857a.e.i2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$unRegisterProtocol$1(K k10) {
        k10.H4().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$unRegisterSensorListener$3(K k10) {
        k10.zh().n(null);
        k10.zh().o(154);
    }

    private void registerSensorListener() {
        if (this.mIsRegisterSensorListener) {
            return;
        }
        this.mIsRegisterSensorListener = true;
        this.mRoundDetector = new GyroscopeRoundDetector();
        Optional.ofNullable(this.mCallback).ifPresent(new C0740x0(this, 16));
    }

    private void setupCaptureParams() {
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            this.mCameraManager.N().I(4);
            this.mCameraManager.N().e0(1.0f);
            abstractC0984aR.C0(0);
            String strB = o.b();
            this.mCameraManager.N().n(Integer.parseInt(strB));
            Log.d(TAG, "antiBanding=" + strB, new Object[0]);
            this.mCameraManager.N().D(isZslPreferred());
            this.mCameraManager.N().C(false);
        }
    }

    private void startSession() {
        K moduleCallback = getModuleCallback();
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (moduleCallback == null || abstractC0984aR == null) {
            Log.e(TAG, "startSession: camera has been closed", new Object[0]);
            return;
        }
        this.mCameraManager.N().R(this.mCameraManager.L());
        abstractC0984aR.v0(this.mCameraManager.L());
        abstractC0984aR.O0(this.mCameraManager.o0());
        abstractC0984aR.N0(4);
        abstractC0984aR.M0(35);
        this.mModuleStateMgr.n(moduleCallback.h0());
        abstractC0984aR.d1(moduleCallback.getSurfaceTexture().a(), !C3594c.f29863i ? 1 : 0, null, this.mOperatingMode, false, this);
    }

    private void unRegisterSensorListener() {
        if (this.mIsRegisterSensorListener) {
            this.mIsRegisterSensorListener = false;
            Optional.ofNullable(this.mCallback).ifPresent(new s(11, (byte) 0));
        }
    }

    private void updatePictureAndPreviewSize() {
        C0996g capabilities = this.mCameraManager.getCapabilities();
        List<Size> listB0 = capabilities.b0(256, capabilities.b);
        boolean z4 = C3593b.f29847h;
        Size bestPanoPictureSize = getBestPanoPictureSize(listB0, C3593b.C0436b.f29857a.e.q0());
        C0996g capabilities2 = this.mCameraManager.getCapabilities();
        List listC0 = capabilities2.c0(capabilities2.b, SurfaceTexture.class);
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        interfaceC3314j.p0(C3470n.d(this.mModuleIndex, interfaceC3314j.G0(), listC0, h.I(bestPanoPictureSize.getWidth(), bestPanoPictureSize.getHeight(), this.mCameraManager.getCapabilities()), null, false));
        this.mCameraManager.Y(bestPanoPictureSize);
        this.mPictureWidth = this.mCameraManager.o0().getWidth();
        this.mPictureHeight = this.mCameraManager.o0().getHeight();
        LogK.i(TAG, "pictureSize= " + bestPanoPictureSize.getWidth() + "X" + bestPanoPictureSize.getHeight() + " previewSize=" + this.mCameraManager.L().getWidth() + "X" + this.mCameraManager.L().getHeight());
        updateCameraScreenNailSize(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    private void updatePreviewFps() {
        InterfaceC3314j interfaceC3314j = this.mCameraManager;
        if (interfaceC3314j == null || interfaceC3314j.N() == null) {
            return;
        }
        G gN = this.mCameraManager.N();
        boolean z4 = C3593b.f29847h;
        gN.J(C3593b.C0436b.f29857a.e.o0());
    }

    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public boolean checkShutterCondition() {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.D() == 0 || isIgnoreTouchEvent() || getModuleCallback() == null) {
            return false;
        }
        if (!isDoingAction()) {
            return true;
        }
        Log.w(TAG, "onShutterButtonClick: isDoingAction", new Object[0]);
        return false;
    }

    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.BaseModule
    public void closeCamera() {
        Log.d(TAG, "closeCamera: start", new Object[0]);
        synchronized (this.mCameraManager.N0()) {
            try {
                this.mCameraManager.j(0);
                if (this.mCameraManager.r() != null) {
                    this.mCameraManager.r().b = null;
                    this.mCameraManager.r().l1(true);
                    this.mCameraManager.R0(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d(TAG, "closeCamera: end", new Object[0]);
    }

    @Override // com.android.camera.module.BaseModule
    public boolean consumePreference(int i10) {
        if (i10 == 1) {
            updatePictureAndPreviewSize();
        } else if (i10 == 19) {
            updatePreviewFps();
        } else if (i10 == 32) {
            setupCaptureParams();
        } else if (i10 == 55) {
            updateModuleRelated();
        } else if (i10 == 66) {
            updateThermalLevel();
        } else if (i10 == 95) {
            initializeMetaDataCallback(this);
        } else if (i10 == 104) {
            getApertureManager().s();
        } else if (i10 == 114) {
            getExposureModeManager().m();
        } else if (i10 == 51966) {
            updateSessionParams();
        } else if (i10 == 138) {
            updateESPDisplay();
        } else {
            if (i10 != 139) {
                return super.consumePreference(i10);
            }
            updateOpMode();
        }
        return true;
    }

    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean handleMessage(int i10, @NonNull Message message) {
        if (i10 == 3) {
            getWindowOpt().ifPresent(new f(13));
            return true;
        }
        if (i10 == 17) {
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(3);
            getWindowOpt().ifPresent(new d(15));
            this.mHandler.sendEmptyMessageDelayed(3, getScreenDelay());
            return true;
        }
        if (i10 == 51) {
            onCameraOpenedFail();
            return true;
        }
        if (i10 == 9) {
            initPreviewLayout();
            return true;
        }
        if (i10 != 10) {
            return super.handleMessage(i10, message);
        }
        this.mCameraManager.E0();
        onCameraException();
        return true;
    }

    public void initPreviewLayout() {
        K moduleCallback = getModuleCallback();
        if (!this.mModuleStateMgr.w() || moduleCallback == null) {
            return;
        }
        moduleCallback.B().g(this.mCameraManager.L().getWidth(), this.mCameraManager.L().getHeight());
    }

    public abstract /* synthetic */ boolean isDoingAction();

    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return isShooting();
    }

    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    public abstract boolean isShooting();

    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isZslPreferred() {
        return !C3594c.f29863i;
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @SuppressLint({"WrongConstant"})
    public void notifyFirstFrameArrived(int i10) {
        super.notifyFirstFrameArrived(i10);
        l.u(CameraSchedulers.sASDScheduler, new S3(this, 26));
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onActionStop() {
        stopShooting(false, true, "stop_capture_press_back");
        K moduleCallback = getModuleCallback();
        if (moduleCallback == null || !moduleCallback.isActivityPaused()) {
            return;
        }
        moduleCallback.a1();
        moduleCallback.sf(this, true);
    }

    @Override // com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        boolean z4 = C3593b.f29847h;
        this.mGoalAngle = C3593b.C0436b.f29857a.e.p0();
        this.mGoalAngleVertical = 280;
        this.mSmallPreviewHeight = 1080;
        this.mSmallPreviewHeight = (int) Global.getContext().getResources().getDimension(R.dimen.d6r);
        this.mSmallPreviewHeightVertical = 1080;
        EffectController.q().I(P0.d.f6479w, true);
        onCameraOpened();
        this.mRoundDetector = new RoundDetector();
        this.mPanoramaSetting = new PanoramaSetting();
        SensorFusion sensorFusion = new SensorFusion(true);
        this.mSensorFusion = sensorFusion;
        int mode = sensorFusion.setMode(1);
        if (mode != 0) {
            Log.e(TAG, String.format(Locale.US, "SensorFusion.setMode error ret:0x%08X", Integer.valueOf(mode)), new Object[0]);
        }
        int offsetMode = this.mSensorFusion.setOffsetMode(0);
        if (offsetMode != 0) {
            Log.e(TAG, String.format(Locale.US, "SensorFusion.setOffsetMode error ret:0x%08X", Integer.valueOf(offsetMode)), new Object[0]);
        }
        int appState = this.mSensorFusion.setAppState(1);
        if (appState != 0) {
            Log.e(TAG, String.format(Locale.US, "SensorFusion.setAppState error ret:0x%08X", Integer.valueOf(appState)), new Object[0]);
        }
        this.mSensorInfoManagerList = new ArrayList<>();
        keepScreenOnAwhile();
        registerSensorListener();
    }

    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        if (!isShooting()) {
            return super.onBackPressed();
        }
        stopShooting(true, false, "stop_capture_press_back");
        return true;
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
                i iVar = new i();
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
                if (((Boolean) InterfaceC1108z0.impl().map(new J(15)).orElse(Boolean.FALSE)).booleanValue()) {
                    Log.w(TAG, "on Speech shutter: ingore caz mode changing", new Object[0]);
                    return;
                }
                onShutterButtonClick(110);
            }
        }
        super.onBroadcastReceived(context, intent);
    }

    public void onCameraOpened() {
        checkDisplayOrientation();
        updatePreferenceTrampoline(j.f9998r);
        startSession();
        this.mHandler.sendEmptyMessage(9);
        Log.v(TAG, "SetupCameraThread done");
        this.mViewAngleH = C0998h.l0(this.mCameraManager.getCapabilities(), false);
        this.mViewAngleV = C0998h.l0(this.mCameraManager.getCapabilities(), true);
        this.mCameraOrientation = C0998h.U(this.mCameraManager.getCapabilities());
    }

    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        this.mHandler.removeCallbacksAndMessages(null);
        closeCamera();
        resetScreenOn();
        unRegisterSensorListener();
        SensorFusion sensorFusion = this.mSensorFusion;
        if (sensorFusion != null) {
            sensorFusion.release();
        }
        abandonModuleCallback();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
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
        if (i10 != 27 && i10 != 66) {
            if (i10 != 87 && i10 != 88) {
                switch (i10) {
                    case 23:
                        if (keyEvent.getRepeatCount() == 0) {
                            performKeyClicked(50, Global.getContext().getString(R.string.gc9), keyEvent, true);
                            return true;
                        }
                        break;
                }
            } else {
                boolean z7 = i10 == 24 || i10 == 88;
                if (keyEvent.getDevice() != null && keyEvent.getDevice().isExternal()) {
                    z4 = true;
                }
                if (handleVolumeKeyEvent(z7, true, keyEvent, z4)) {
                    return true;
                }
            }
        } else if (keyEvent.getRepeatCount() == 0) {
            performKeyClicked(parseKeyCameraTriggerMode(keyEvent), Global.getContext().getString(R.string.gc9), keyEvent, true);
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.mModuleStateMgr.isPaused()) {
            return true;
        }
        if (i10 == 4) {
            Optional<InterfaceC1072h> optionalImpl = InterfaceC1072h.impl();
            if (optionalImpl.isPresent() && optionalImpl.get().s1()) {
                return true;
            }
        } else if (i10 == 27 || i10 == 66) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public void onLayoutModeChanged(k3.g gVar, k3.g gVar2) {
        super.onLayoutModeChanged(gVar, gVar2);
        if (isShooting()) {
            stopShooting(false, false, "stop_capture_out_of_range");
        }
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession) {
    }

    @Override // P5.AbstractC0984a.d
    @JacocoForceIgnore
    public void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession) {
        K moduleCallback = getModuleCallback();
        if (isTextureExpired() && moduleCallback != null && moduleCallback.na()) {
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
        this.mCameraManager.j(1);
        updatePreferenceInWorkThread(j.f9999s);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onRenderRequested() {
        H0.impl().ifPresent(new p(16));
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewCancelClicked() {
    }

    @Override // V3.InterfaceC1088p
    @JacocoForceIgnore
    public void onReviewDoneClicked() {
    }

    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        if (!checkShutterCondition()) {
            return false;
        }
        LogU.i(TAG, "onShutterButtonClick");
        Locale locale = Locale.US;
        LogK.i(TAG, "onShutterButtonClick mode = " + i10);
        this.mModuleStateMgr.q(i10);
        if (isShooting()) {
            LogU.i(TAG, "onShutterButtonClick stopShooting");
            stopShooting(true, false, "stop_capture_press_stop");
        } else {
            this.mCallback.U7();
            if (C.q()) {
                O0.impl().ifPresent(new P0(29));
                return false;
            }
            Size thumbnailViewSize = getThumbnailViewSize();
            this.mThumbnailViewSize = thumbnailViewSize;
            if (thumbnailViewSize == null) {
                Log.w(TAG, "onShutterButtonClick return, thumbnailViewSize is null", new Object[0]);
                return false;
            }
            LogU.i(TAG, "onShutterButtonClick startShooting");
            startShooting();
        }
        return true;
    }

    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    public /* bridge */ /* synthetic */ boolean onShutterButtonLongClick() {
        return false;
    }

    public /* bridge */ /* synthetic */ void onShutterButtonLongClickCancel(boolean z4) {
    }

    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z()) {
            return;
        }
        if (this.mCameraManager.i0()) {
            handleBackStackFromTapDown(i10, i11);
        } else {
            Log.w(TAG, "onSingleTapUp: frame not available", new Object[0]);
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void onThermalConstrained() {
        super.onThermalConstrained();
        stopShooting(false, false, "stop_capture_thermal");
    }

    @Override // V3.InterfaceC1088p
    public void onThumbnailClicked(View view) {
        if (this.mModuleStateMgr.isPaused() || isIgnoreTouchEvent()) {
            return;
        }
        gotoGallery(false);
    }

    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        if (this.mModuleStateMgr.isPaused() || isShooting()) {
            return;
        }
        keepScreenOnAwhile();
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void pausePreview() {
        Log.v(TAG, "pausePreview");
        synchronized (this.mCameraManager.N0()) {
            try {
                if (this.mCameraManager.r() == null) {
                    Log.e(TAG, "pausePreview: camera has been closed", new Object[0]);
                } else {
                    this.mCameraManager.r().j0();
                    this.mCameraManager.j(0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        if (!isModeEditing() && keyEvent.getRepeatCount() == 0 && z4) {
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
        Optional.ofNullable(getModuleCallback()).ifPresent(new com.android.camera.features.mode.capture.p(10));
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        Log.v(TAG, "resumePreview");
        synchronized (this.mCameraManager.N0()) {
            try {
                AbstractC0984a abstractC0984aR = this.mCameraManager.r();
                if (abstractC0984aR != null) {
                    checkDisplayOrientation();
                    if (this.mCameraManager.n()) {
                        this.mCameraManager.N().d(false);
                    }
                    if (this.mCameraManager.O()) {
                        this.mCameraManager.N().i(false);
                    }
                    this.mCameraManager.N().I(4);
                    abstractC0984aR.q0();
                    this.mCameraManager.j(1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoForceIgnore
    public void sendOpenFailMessage() {
        this.mHandler.sendEmptyMessage(10);
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public void setFrameAvailable(boolean z4) {
        super.setFrameAvailable(z4);
        if (z4 && C0624s3.c()) {
            C0624s3.a().d(2, 3);
        }
    }

    @Override // com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return isRecording();
    }

    public abstract void startShooting();

    public abstract void stopShooting(boolean z4, boolean z7);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @MainThread
    public void stopShooting(boolean z4, boolean z7, String str) {
        this.mMistatsStopMode = str;
        stopShooting(z4, z7);
    }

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
    public void trackModeCustomInfo(v9.g gVar) {
        String strK = C1426a.k(v.l(Global.getContext()));
        i iVar = new i();
        iVar.f3746a = "M_panorama_";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar.b = gVar2;
        iVar.b(new Q4.a());
        iVar.a(gVar);
        iVar.c(strK, "attr_panorama_direction");
        iVar.d();
    }

    @Override // com.android.camera.module.BaseModule, S3.a
    public void unRegisterProtocol() {
        super.unRegisterProtocol();
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1088p.class, this);
        gVar.b(R0.class, this);
        Optional.ofNullable(getModuleCallback()).ifPresent(new Vc.a(20));
    }

    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
