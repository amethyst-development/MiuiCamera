package com.android.camera.features.mode.cosmeticmirror;

import A.B2;
import A.RunnableC0645x;
import A.RunnableC0648x2;
import A.W2;
import A3.C0687g2;
import A3.F;
import Bg.l;
import C3.G;
import Ge.a;
import Ib.g;
import N5.C0959h;
import P5.AbstractC0984a;
import P5.C0998h;
import P5.H;
import P5.J;
import P5.W0;
import Sc.c;
import V1.p;
import V3.InterfaceC1064d;
import V3.InterfaceC1069f0;
import V3.InterfaceC1087o0;
import V3.c1;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Handler;
import android.util.Pair;
import android.util.Range;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.data.data.h;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.E;
import com.android.camera.module.K;
import com.android.camera.module.M;
import com.android.camera.module.N;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.android.camera2.compat.theme.custom.mm.top.P0;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.d;
import d3.i;
import f0.C2320w;
import g1.C2621b;
import g1.C2622c;
import h1.InterfaceC2673a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import l4.j;
import l4.v;
import o5.C3090f;
import s0.C3294f;
import s3.C3305a;
import v3.C3461e;
import v9.f;
import x3.C3619e;

/* JADX INFO: loaded from: classes2.dex */
public class CosmeticMirrorModule extends Camera2Module implements M {
    private static final long CHECK_HIBERNATE = 60000;
    private static final float DEVIATION = 0.01f;
    public static final int SEEKBAR_ANIMATION_DELAY = 360;
    private static final String TAG = "CosmeticMirrorModule";
    private long mHibernateTime;
    private v.a mSaveRequestBuilder;
    private ValueAnimator mZoomRatioAnimator;
    private float[] mZoomStageList;

    public class a extends C3461e {
        public a(CosmeticMirrorModule cosmeticMirrorModule) {
            super(cosmeticMirrorModule);
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final void onReviewCancelClicked() {
            CosmeticMirrorModule cosmeticMirrorModule = CosmeticMirrorModule.this;
            if (((BaseModule) cosmeticMirrorModule).mCallback != null) {
                ((BaseModule) cosmeticMirrorModule).mCallback.G3();
            }
            G4.a.f("quit_screenshot", Boolean.TRUE, "click", "none");
            if (cosmeticMirrorModule.isCaptureAlertShown()) {
                cosmeticMirrorModule.hideCaptureReview();
            }
            cosmeticMirrorModule.trackCosmeticMirrorInfo("giveup");
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final void onReviewDoneClicked() {
            CosmeticMirrorModule cosmeticMirrorModule = CosmeticMirrorModule.this;
            cosmeticMirrorModule.enableCameraControls(false);
            j jVarL2 = ((BaseModule) cosmeticMirrorModule).mCallback.L2();
            if (jVarL2 != null && cosmeticMirrorModule.mSaveRequestBuilder != null) {
                v.a aVar = cosmeticMirrorModule.mSaveRequestBuilder;
                aVar.getClass();
                v vVar = new v(aVar);
                vVar.f23614Z = aVar.f23616v;
                vVar.f23615a0 = aVar.f23617w;
                f fVar = cosmeticMirrorModule.mSaveRequestBuilder.f23518m;
                jVarL2.c(vVar);
            }
            cosmeticMirrorModule.trackCosmeticMirrorInfo("save");
            cosmeticMirrorModule.hideCaptureReview();
        }

        @Override // v3.C3461e, V3.InterfaceC1088p
        public final boolean onShutterButtonClick(int i10) {
            CosmeticMirrorModule cosmeticMirrorModule = CosmeticMirrorModule.this;
            if (!cosmeticMirrorModule.checkShutterCondition()) {
                return false;
            }
            cosmeticMirrorModule.takePreviewSnapShoot();
            C1439d.f().r();
            return false;
        }
    }

    public static class b extends G {
        public final Matrix b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f13105c;

        public b(CosmeticMirrorModule cosmeticMirrorModule) {
            super(cosmeticMirrorModule);
            this.b = new Matrix();
            this.f13105c = new RectF();
        }

        @Override // C3.G, P5.AbstractC0984a.e
        public final void a(J[] jArr, C3619e c3619e, Rect rect) {
            C3090f c3090fCf;
            CosmeticMirrorModule cosmeticMirrorModule = (CosmeticMirrorModule) c().orElse(null);
            if (cosmeticMirrorModule == null || !cosmeticMirrorModule.getModuleState().w() || (c3090fCf = cosmeticMirrorModule.getModuleCallback().Cf()) == null || !c3090fCf.f27132p.f1133K || jArr == 0) {
                return;
            }
            H h10 = cosmeticMirrorModule.getCameraManager().N().f6521a;
            if (h10 != null && h10.f6675f0 == null) {
                Rect rectD = C0998h.d(cosmeticMirrorModule.getCameraManager().getCapabilities());
                for (J j10 : jArr) {
                    ArrayList arrayList = j10.f6778c;
                    float fL0 = cosmeticMirrorModule.getZoomManager().l0();
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        Rect rect2 = (Rect) arrayList.get(i10);
                        RectF rectF = this.f13105c;
                        rectF.set(rect2);
                        int iCenterX = rectD.centerX();
                        int iCenterY = rectD.centerY();
                        Matrix matrix = this.b;
                        matrix.reset();
                        matrix.postTranslate(-iCenterX, -iCenterY);
                        matrix.postScale(fL0, fL0);
                        matrix.postTranslate(iCenterX, iCenterY);
                        matrix.mapRect(rectF);
                        rect2.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jArr.length > 0 && jCurrentTimeMillis - cosmeticMirrorModule.mHibernateTime > 60000) {
                cosmeticMirrorModule.mHibernateTime = jCurrentTimeMillis;
                AutoLockManager.a().b();
            }
            InterfaceC1087o0.impl().ifPresent(new c(jArr, c3619e, cosmeticMirrorModule, rect, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCaptureReview() {
        enableCameraControls(true);
        InterfaceC2673a.impl().ifPresent(new i(2));
        this.mSaveRequestBuilder = null;
        if (this.mCameraManager.r().Z()) {
            resumePreview();
        } else {
            l.u(CameraSchedulers.sCameraSetupScheduler, new F(this, 28));
        }
    }

    private void hideTopAlertAndFace() {
        c1.impl().ifPresent(new C1638v(5));
        InterfaceC1087o0.impl().ifPresent(new p(29));
    }

    private void initZoomRatioAnimator() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.mZoomRatioAnimator = valueAnimator;
        valueAnimator.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f));
        this.mZoomRatioAnimator.setDuration(500L);
        this.mZoomRatioAnimator.removeAllUpdateListeners();
        this.mZoomRatioAnimator.addUpdateListener(new C2622c(this, 0));
    }

    private void initZoomStage() {
        Range<Float> rangeF = getZoomManager().F();
        int iRound = Math.round(((Float) rangeF.getUpper()).floatValue() - ((Float) rangeF.getLower()).floatValue()) + 1;
        if (iRound <= 2) {
            return;
        }
        this.mZoomStageList = new float[iRound];
        for (int i10 = 0; i10 < iRound; i10++) {
            this.mZoomStageList[i10] = ((Float) rangeF.getLower()).floatValue() + i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCaptureAlertShown() {
        return this.mCameraManager.D() == 0;
    }

    private boolean isEyes(int i10) {
        return i10 < 2 && i10 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hideTopAlertAndFace$2(c1 c1Var) {
        c1Var.alertRecommendTipHint(8, (String) null, 0L);
        c1Var.isZoomTipShowing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initZoomRatioAnimator$5(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue("ZOOM_PROPERTY")).floatValue();
        Point point = new Point(((Integer) valueAnimator.getAnimatedValue("ZOOM_PROPERTY_CX")).intValue(), ((Integer) valueAnimator.getAnimatedValue("ZOOM_PROPERTY_CY")).intValue());
        this.mCameraManager.N().f6521a.f6675f0 = C3294f.t() ? null : point;
        Log.d(TAG, "onAnimationUpdate(): zoom ratio = " + fFloatValue + ", center = " + point, new Object[0]);
        getZoomManager().c0(fFloatValue, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActive$6(InterfaceC2673a interfaceC2673a) {
        interfaceC2673a.g7(getZoomManager().l0());
        interfaceC2673a.ob(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActive$7() {
        InterfaceC2673a.impl().ifPresent(new P0(this, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDoubleTap$1(Point point, InterfaceC1087o0 interfaceC1087o0) {
        Pair<Integer, Rect> pairKi = interfaceC1087o0.ki(point.x, point.y, true);
        zoomForRect(((Integer) pairKi.first).intValue(), (Rect) pairKi.second);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInactive$8() {
        enableCameraControls(true);
        this.mSaveRequestBuilder = null;
        InterfaceC1069f0.impl().ifPresent(new C2621b(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSingleTapUp$0(Point point, InterfaceC1087o0 interfaceC1087o0) {
        trackFaceSingleTapUpEvent(((Integer) interfaceC1087o0.ki(point.x, point.y, false).first).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$previewCallback$13(InterfaceC1069f0 interfaceC1069f0, Bitmap bitmap) {
        showCaptureReview();
        interfaceC1069f0.i0(bitmap);
        interfaceC1069f0.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$previewCallback$14(Bitmap bitmap, InterfaceC1069f0 interfaceC1069f0) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new RunnableC0645x(5, this, interfaceC1069f0, bitmap));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showCaptureReview$10(InterfaceC1087o0 interfaceC1087o0) {
        interfaceC1087o0.Rc(false);
        interfaceC1087o0.Ze(7);
        interfaceC1087o0.ig(false);
    }

    private float lookForZoomStage() {
        if (this.mZoomStageList == null) {
            return 1.0f;
        }
        float fL0 = getZoomManager().l0();
        float[] fArr = this.mZoomStageList;
        if (fL0 >= fArr[fArr.length - 1]) {
            return fArr[0];
        }
        for (float f10 : fArr) {
            if (f10 > fL0) {
                return f10;
            }
        }
        return 1.0f;
    }

    private void showCaptureReview() {
        if (isCaptureAlertShown()) {
            return;
        }
        enableCameraControls(false);
        this.mCameraManager.I0().M0();
        InterfaceC2673a.impl().ifPresent(new com.android.camera.features.mode.capture.p(27));
        stopFaceDetection(true);
        pausePreview();
        InterfaceC1087o0.impl().ifPresent(new d(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void takePreviewSnapShoot() {
        if (this.mCameraManager.D() == 3) {
            return;
        }
        this.mCameraManager.j(3);
        this.mCameraManager.N().W(-8);
        N n5 = new N(this, this.mCameraManager.r(), this.mCallback.L2(), this);
        this.mCameraManager.r().p1(this);
        this.mCallback.Cf().e = n5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackCosmeticMirrorInfo(String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.b(new H4.b());
        iVar.c(str, "attr_value");
        iVar.c(String.valueOf(h.J(224)), "attr_zoom_ratio");
        iVar.d();
    }

    private void trackDoubleZoom(int i10, float f10) {
        if (i10 < 0) {
            P4.c.b("double_click_1x", false, 224, f10);
        } else if (isEyes(i10)) {
            P4.c.b("double_click_eyes", false, 224, f10);
        } else {
            P4.c.b("double_click_mouth", false, 224, f10);
        }
    }

    private void trackFaceSingleTapUpEvent(int i10) {
        if (i10 < 0) {
            return;
        }
        if (isEyes(i10)) {
            G4.a.f("click_eyes", Boolean.TRUE, "click", "none");
        } else {
            G4.a.f("click_mouth", Boolean.TRUE, "click", "none");
        }
    }

    private void zoomForRect(int i10, Rect rect) {
        float fLookForZoomStage;
        int i11 = 1;
        Log.d(TAG, B2.f(rect, "applyCropRegion : mCameraFace = "), new Object[0]);
        if (this.mZoomRatioAnimator == null && !C3294f.t()) {
            initZoomRatioAnimator();
        }
        Rect rectD = C0998h.d(this.mCameraManager.getCapabilities());
        Point point = this.mCameraManager.N().f6521a.f6675f0;
        if (point == null) {
            point = new Point(rectD.centerX(), rectD.centerY());
        }
        if (rect == null || rect.width() == 0 || rect.height() == 0) {
            fLookForZoomStage = lookForZoomStage();
            this.mCameraManager.N().f6521a.f6675f0 = null;
            this.mCameraManager.q0();
        } else {
            fLookForZoomStage = Math.min(Xb.H.e(rectD, rect), ((Float) getZoomManager().F().getUpper()).floatValue());
            this.mCameraManager.N().f6521a.f6675f0 = C3294f.t() ? null : new Point(rect.centerX(), rect.centerY());
            this.mCameraManager.R();
        }
        Point point2 = this.mCameraManager.N().f6521a.f6675f0;
        if (point2 == null) {
            point2 = new Point(rectD.centerX(), rectD.centerY());
        }
        ((C2320w) Z.a.i().v(C2320w.class)).f21982c.put(Z.a.f().z(), point2);
        if (C3294f.t()) {
            InterfaceC2673a.impl().ifPresent(new C0687g2(fLookForZoomStage, i11));
        } else {
            this.mZoomRatioAnimator.setValues(PropertyValuesHolder.ofInt("ZOOM_PROPERTY_CX", point.x, point2.x), PropertyValuesHolder.ofInt("ZOOM_PROPERTY_CY", point.y, point2.y), PropertyValuesHolder.ofFloat("ZOOM_PROPERTY", getZoomManager().l0(), fLookForZoomStage));
            this.mZoomRatioAnimator.start();
        }
        trackDoubleZoom(i10, fLookForZoomStage);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module
    public C3461e genCameraAction() {
        return new a(this);
    }

    @Override // com.android.camera.module.BaseModule
    public AbstractC0984a.e genFaceDetectionCallback() {
        return new b(this);
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new C0959h(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        if (C3294f.t()) {
            return true;
        }
        return super.isCameraSwitchingDuringZoomingAllowed();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean isReceiveDoubleTap() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, V3.R0, com.android.camera.module.J, fb.InterfaceC2586a
    public boolean isRecording() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isZoomEnabled() {
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        this.mHandler.post(new RunnableC0648x2(this, 24));
        initZoomStage();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public boolean onDoubleTap(MotionEvent motionEvent) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z() || !this.mCameraManager.r().X() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || isInCountDown()) {
            Log.w(TAG, "ignore onDoubleTap", new Object[0]);
            return false;
        }
        if (this.mTimerBurst.isShooting()) {
            Log.w(TAG, "ignore onDoubleTap isInTimerBurstShotting", new Object[0]);
            return false;
        }
        this.mDoubleTapedTime = System.currentTimeMillis();
        Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        mapTapCoordinate(point);
        if (isCaptureAlertShown()) {
            hideCaptureReview();
        }
        InterfaceC1087o0.impl().ifPresent(new E(this, point, 1));
        return true;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule
    public void onInactive() {
        if (isCaptureAlertShown()) {
            this.mHandler.post(new W2(this, 25));
        }
        super.onInactive();
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public void onPictureTakenFinished(boolean z4, long j10, int i10) {
        this.mCallback.Cf().e = null;
        this.mCameraManager.j(1);
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, P5.AbstractC0984a.i
    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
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

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase
    public void onShutter(@NonNull W0 w02, int i10) {
        this.mCallback.Cf().w(De.c.e, Boolean.valueOf(com.android.camera.data.data.v.x(this.mModuleIndex)), De.b.f1936a);
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onSingleTapUp(int i10, int i11, boolean z4) {
        if (this.mModuleStateMgr.isPaused() || this.mCameraManager.r() == null || hasCameraException() || !this.mCameraManager.r().Z() || !this.mCameraManager.r().X() || this.mCameraManager.D() == 3 || this.mCameraManager.D() == 0 || isInCountDown()) {
            Log.w(TAG, "ignore onDoubleTap", new Object[0]);
            return;
        }
        if (this.mCameraManager.i0() && ((Float) getZoomManager().F().getUpper()).floatValue() - getZoomManager().l0() >= DEVIATION) {
            Point point = new Point(i10, i11);
            mapTapCoordinate(point);
            if (handleBackStackFromTapDown(i10, i11)) {
                return;
            }
            tryRemoveCountDownMessage();
            InterfaceC1087o0.impl().ifPresent(new S0.g(3, this, point));
        }
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onUserInteraction() {
        super.onUserInteraction();
        hideTopAlertAndFace();
    }

    @Override // com.android.camera.module.Camera2Module, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void performKeyClicked(int i10, String str, KeyEvent keyEvent, boolean z4) {
        Log.d(TAG, "performKeyClicked: " + i10 + " | function " + str + " | pressed " + z4 + " | repeatCount " + keyEvent.getRepeatCount(), new Object[0]);
    }

    @Override // com.android.camera.module.M
    public void previewCallback(v.a aVar, Bitmap bitmap) {
        this.mSaveRequestBuilder = aVar;
        playCameraSound(0);
        InterfaceC1064d.impl().ifPresent(new a2.d(24));
        trackGeneralInfo(false, getModuleState().G(), ((C3305a) getAppStateMgr()).f28160r != null, this.mAiSceneMgr.b, null);
        InterfaceC1069f0.impl().ifPresent(new F2.f(5, this, bitmap));
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    public boolean showFocusViewWhenCaf() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.Camera2Module, com.xiaomi.camera.module.PhotoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }
}
