package com.xiaomi.camera.module;

import A.C0542c0;
import A.C0550d3;
import A.M2;
import A.N2;
import A.O;
import A.R2;
import A3.C0713o;
import C3.C0774b;
import De.d;
import Ge.a;
import J2.b;
import Jg.i;
import P5.AbstractC0984a;
import P5.C0998h;
import P5.N;
import P5.W0;
import V3.InterfaceC1064d;
import V3.L0;
import We.s;
import X.j;
import Z.a;
import android.content.Intent;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.view.KeyEvent;
import androidx.annotation.Nullable;
import androidx.core.math.MathUtils;
import b0.A0;
import b0.C1293d0;
import c1.o;
import com.android.camera.data.data.h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.mm.top.g1;
import com.xiaomi.microfilm.dualcam.mode.g;
import f0.t0;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import o5.C3090f;
import s0.C3290b;
import s3.InterfaceC3310f;
import s3.InterfaceC3314j;
import v3.C3463g;
import v9.C3497a;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0006\u0010\u0014\u001a\u00020\u0013J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0014J\u0012\u0010\u001a\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u001b\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0014J\b\u0010\u001d\u001a\u00020\u0016H\u0014J\b\u0010\u001e\u001a\u00020\u0016H\u0014J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020\nH\u0016J\b\u0010#\u001a\u00020\nH\u0014J\b\u0010$\u001a\u00020\nH\u0016J\b\u0010%\u001a\u00020\nH\u0016J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0007J\u0018\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,H\u0014J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\nH\u0004J\u0006\u0010/\u001a\u00020\u0016J\u0010\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020,H\u0004J\b\u00101\u001a\u00020\nH\u0014J\b\u00102\u001a\u00020\nH\u0017J\u0010\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\nH\u0016J\b\u00105\u001a\u000206H\u0014J\u000e\u00107\u001a\u00020,2\u0006\u00108\u001a\u00020\nJ\b\u00109\u001a\u00020\u0006H\u0014J\b\u0010:\u001a\u00020\nH\u0014J\u0010\u0010;\u001a\u00020\u00162\u0006\u0010<\u001a\u00020\nH\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\n8EX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u00020\n8EX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u00020\n8EX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u0006>"}, d2 = {"Lcom/xiaomi/camera/module/PhotoBase;", "Lcom/android/camera/module/BaseModule;", "Lcom/android/camera2/Camera2Proxy$PictureCallback;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "enabledPreviewThumbnail", "", "()Z", "setEnabledPreviewThumbnail", "(Z)V", "needWaitSaveFinish", "setNeedWaitSaveFinish", "needBlockQuickShot", "setNeedBlockQuickShot", "createModuleStateManager", "Lcom/android/camera/module/image/ImageModuleStateManager;", "getImageModuleState", "onPreviewSessionSuccess", "", "session", "Landroid/hardware/camera2/CameraCaptureSession;", "doWhenPreviewSessionSuccess", "onPreviewSessionFailed", "onPreviewSessionClosed", "resumePreview", "pausePreview", "closeCamera", "beforeCameraClosed", "cameraDevice", "Lcom/android/camera2/Camera2Proxy;", "isDoingAction", "isQueueFull", "supportMultiCaptureByStableCondition", "supportMultiCaptureByRunningCondition", "onCaptureShutter", "quickViewParam", "Lcom/android/camera2/QuickViewParam;", "onShutter", "param", "fromWhere", "", "playSoundNoPreviewThumbnail", "zslSound", "animateCapture", "animateDuration", "needPlayShutterSoundAndLoading", "shouldCaptureDirectly", "cancelFocus", "resetFocusMode", "getEncodingQuality", "Lcom/android/camera/EncodingQuality;", "getPhotoQuality", "isHeic", "generatePhotoTitle", "needASD", "blockSnapClickUntilSaveFinish", "showProgress", "Companion", "base-module_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PhotoBase extends BaseModule implements AbstractC0984a.i {
    private static final float ALPHA_PERCENT_DISPLAY_FAT = 0.3f;
    private static final float ALPHA_PERCENT_NORMAL_SCREEN = 0.7f;
    public static final int SHUTTER_FROM_ANCHOR = 1;
    public static final int SHUTTER_FROM_CAPTURE_START = 0;
    private boolean enabledPreviewThumbnail;
    private volatile boolean needWaitSaveFinish;
    private final String TAG = "PhotoBase";
    private volatile boolean needBlockQuickShot = !i.s();

    /* JADX INFO: Access modifiers changed from: private */
    public static final s animateCapture$lambda$7(L0 it) {
        l.f(it, "it");
        it.animateCapture();
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s blockSnapClickUntilSaveFinish$lambda$9(InterfaceC1064d it) {
        l.f(it, "it");
        it.h9(true);
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s playSoundNoPreviewThumbnail$lambda$5(InterfaceC1064d it) {
        l.f(it, "it");
        it.dc(false);
        return s.f9920a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void animateCapture() {
        t0 t0Var;
        t0 t0Var2 = (t0) a.i().v(t0.class);
        int iB = 0;
        if (t0Var2 != null && t0Var2.e() && (t0Var = (t0) a.i().v(t0.class)) != null) {
            iB = t0Var.b();
        }
        animateCapture(iB);
    }

    public synchronized void beforeCameraClosed(AbstractC0984a cameraDevice) {
        l.f(cameraDevice, "cameraDevice");
    }

    public final void blockSnapClickUntilSaveFinish(boolean showProgress) {
        Log.i(this.TAG, O.b("blockSnapClickUntilFinish: ", showProgress), new Object[0]);
        this.needWaitSaveFinish = true;
        this.mHandler.sendEmptyMessageDelayed(61, 5000L);
        if (showProgress) {
            InterfaceC1064d.impl().ifPresent(new g(new C0774b(6), 5));
        }
    }

    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    public void cancelFocus(boolean resetFocusMode) {
        super.cancelFocus(resetFocusMode);
        if (resetFocusMode && this.mCameraManager.u0()) {
            this.mCameraManager.q0();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void closeCamera() {
        Log.d(this.TAG, "closeCamera: E", new Object[0]);
        this.mCameraManager.j(0);
        synchronized (this) {
            try {
                AbstractC0984a abstractC0984aR = this.mCameraManager.r();
                if (abstractC0984aR != null) {
                    beforeCameraClosed(abstractC0984aR);
                    abstractC0984aR.P0(null);
                    synchronized (abstractC0984aR.d) {
                        abstractC0984aR.f6955i = new WeakReference<>(null);
                    }
                    abstractC0984aR.J0(null);
                    abstractC0984aR.b = null;
                    abstractC0984aR.D0(null);
                    this.mCameraManager.N().k(false);
                    if (C0998h.p1(this.mCameraManager.getCapabilities())) {
                        this.mCameraManager.N().g(false);
                    }
                    abstractC0984aR.l1(true);
                    if (this.mModuleStateMgr.D()) {
                        this.mModuleStateMgr.I(false);
                    }
                    this.mCameraManager.Y0(false);
                    this.mCameraManager.F0(false);
                    this.mCameraManager.N().s(false);
                    Object objN0 = this.mCameraManager.N0();
                    l.e(objN0, "getDeviceLock(...)");
                    synchronized (objN0) {
                        try {
                            boolean z4 = C3593b.f29847h;
                            if (!C3593b.C0436b.f29857a.e.J3()) {
                                this.mCameraManager.R0(null);
                            }
                            s sVar = s.f9920a;
                        } finally {
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        F3.s sVarI0 = this.mCameraManager.I0();
        if (sVarI0 != null) {
            sVarI0.l0(false);
            sVarI0.destroy();
        }
        getModuleCallback().Fb().f();
        Log.d(this.TAG, "closeCamera: X", new Object[0]);
    }

    public void doWhenPreviewSessionSuccess() {
        this.mCameraManager.j(1);
        getModuleState().H(false);
        updatePreferenceInWorkThread(Arrays.copyOf(j.b, 58));
    }

    /* JADX INFO: renamed from: enabledPreviewThumbnail, reason: from getter */
    public final boolean getEnabledPreviewThumbnail() {
        return this.enabledPreviewThumbnail;
    }

    public String generatePhotoTitle() {
        String strA = C0550d3.a(System.currentTimeMillis());
        l.e(strA, "createJpegName(...)");
        return strA;
    }

    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    public R2 getEncodingQuality() {
        return h.r();
    }

    public final C3463g getImageModuleState() {
        InterfaceC3310f moduleState = getModuleState();
        l.d(moduleState, "null cannot be cast to non-null type com.android.camera.module.image.ImageModuleStateManager");
        return (C3463g) moduleState;
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ o getModuleDeviceParam() {
        return null;
    }

    public final int getPhotoQuality(boolean isHeic) {
        R2 encodingQuality = getEncodingQuality();
        int i10 = isHeic ? encodingQuality.b : encodingQuality.f146a;
        return ((C1293d0) C0542c0.g(C1293d0.class)).v() ? MathUtils.clamp(i10, 0, 90) : i10;
    }

    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public /* bridge */ /* synthetic */ void handledSuperNightResult() {
    }

    public boolean isDoingAction() {
        AbstractC0984a abstractC0984aR;
        boolean zN = this.mCameraManager.D() == 3;
        if (zN) {
            Log.d(this.TAG, "isDoingAction: snapshotInProgress", new Object[0]);
            return true;
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.J3() && (abstractC0984aR = this.mCameraManager.r()) != null) {
            zN = abstractC0984aR.N(true);
        }
        return this.mModuleStateMgr.isPaused() || this.mModuleStateMgr.M() || needKeepCoverView() || this.mCameraManager.D() == 0 || zN || isIgnoreTouchEvent() || isInCountDown() || this.mTimerBurst.isShooting() || isQueueFull() || this.needWaitSaveFinish;
    }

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

    public boolean isQueueFull() {
        K moduleCallback = getModuleCallback();
        return moduleCallback != null && moduleCallback.Yf();
    }

    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    public boolean needASD() {
        return false;
    }

    /* JADX INFO: renamed from: needBlockQuickShot, reason: from getter */
    public final boolean getNeedBlockQuickShot() {
        return this.needBlockQuickShot;
    }

    public boolean needPlayShutterSoundAndLoading() {
        return true;
    }

    /* JADX INFO: renamed from: needWaitSaveFinish, reason: from getter */
    public final boolean getNeedWaitSaveFinish() {
        return this.needWaitSaveFinish;
    }

    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    public /* bridge */ /* synthetic */ void onAllHalFrameReceived() {
    }

    public /* bridge */ /* synthetic */ void onButtonStatusFocused(C3497a c3497a) {
    }

    public /* bridge */ /* synthetic */ void onCaptureCompleted(boolean z4) {
    }

    public /* bridge */ /* synthetic */ void onCaptureProgress(W0 w02, CaptureResult captureResult) {
    }

    @Override // P5.AbstractC0984a.i
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public final void onCaptureShutter(W0 quickViewParam) {
        l.f(quickViewParam, "quickViewParam");
        onShutter(quickViewParam, 0);
    }

    public P9.o onCaptureStart(P9.o oVar, N n5) {
        return oVar;
    }

    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    public /* bridge */ /* synthetic */ void onFlashReady() {
    }

    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    public /* bridge */ /* synthetic */ void onMtkNotifyNextCaptureReady() {
    }

    public /* bridge */ /* synthetic */ void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
    }

    public /* bridge */ /* synthetic */ void onPictureTakenFinished(boolean z4, long j10, int i10) {
    }

    public /* bridge */ /* synthetic */ boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
        return false;
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionClosed(CameraCaptureSession session) {
        Log.d(this.TAG, "onPreviewSessionClosed", new Object[0]);
        this.mCameraManager.j(0);
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionFailed(CameraCaptureSession session) {
        K k10;
        Log.d(this.TAG, "onPreviewSessionFailed", new Object[0]);
        if (isTextureExpired() && ((k10 = this.mCallback) == null || k10.na())) {
            Log.d(this.TAG, "sessionFailed due to surfaceTexture expired, retry", new Object[0]);
        } else {
            this.mHandler.sendEmptyMessage(51);
        }
    }

    @Override // P5.AbstractC0984a.d
    public void onPreviewSessionSuccess(CameraCaptureSession session) {
        Log.d(this.TAG, "onPreviewSessionSuccess: " + Thread.currentThread().getName() + " " + this, new Object[0]);
        if (session == null) {
            Log.d(this.TAG, N2.g("onPreviewSessionSuccess: null session. ", DumpTrace.getCallers(1)), new Object[0]);
        } else {
            if (!this.mModuleStateMgr.w()) {
                Log.d(this.TAG, N2.g("onPreviewSessionSuccess: module is not alive. ", DumpTrace.getCallers(1)), new Object[0]);
                return;
            }
            if (!needKeepCoverView()) {
                this.mHandler.sendEmptyMessage(9);
            }
            doWhenPreviewSessionSuccess();
        }
    }

    public void onShutter(W0 param, int i10) {
        boolean zContainsKey;
        l.f(param, "param");
        if (this.mCameraManager.D() == 0) {
            Log.d(this.TAG, "onShutter: preview stopped", new Object[0]);
            return;
        }
        M2.g(this.TAG, String.format(Locale.ENGLISH, "onShutter: shutterLag=%dms", Arrays.copyOf(new Object[]{Long.valueOf(System.currentTimeMillis() - getImageModuleState().f28959y)}, 1)));
        L3.l lVarG = L3.l.g();
        synchronized (lVarG.e) {
            zContainsKey = lVarG.f4737c.containsKey("shot_on_shutter");
        }
        if (zContainsKey) {
            getImageModuleState().f28956A = L3.l.g().c("shot_on_shutter");
        }
    }

    public /* bridge */ /* synthetic */ void onSprdNotifyNextCaptureReady() {
    }

    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public void pausePreview() {
        Log.v(this.TAG, "pausePreview");
        AbstractC0984a abstractC0984aR = this.mCameraManager.r();
        if (abstractC0984aR != null) {
            abstractC0984aR.j0();
        }
        this.mCameraManager.j(0);
    }

    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    public final void playSoundNoPreviewThumbnail(boolean zslSound) {
        if (needPlayShutterSoundAndLoading()) {
            Log.d(this.TAG, "onShutter update thumb progress", new Object[0]);
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (!c3593b.y0() && !c3593b.e.J3()) {
                InterfaceC1064d.impl().ifPresent(new g1(new Bg.o(7), 4));
            }
            if (!((A0) C0542c0.g(A0.class)).m(this.mModuleIndex) && !zslSound && !L.m(this.mModuleIndex)) {
                Log.d(this.TAG, "onShutter: super night se playCameraSound", new Object[0]);
                playCameraSound(0);
                animateCapture();
            }
            InterfaceC3314j interfaceC3314j = this.mCameraManager;
            if (interfaceC3314j == null || interfaceC3314j.N() == null) {
                return;
            }
            this.mCameraManager.N().f6521a.b();
        }
    }

    @Override // com.android.camera.module.BaseModule
    public void resumePreview() {
        Log.v(this.TAG, "resumePreview");
        doWhenPreviewSessionSuccess();
        this.needBlockQuickShot = !i.s();
    }

    public final void setEnabledPreviewThumbnail(boolean z4) {
        this.enabledPreviewThumbnail = z4;
    }

    public final void setNeedBlockQuickShot(boolean z4) {
        this.needBlockQuickShot = z4;
    }

    public final void setNeedWaitSaveFinish(boolean z4) {
        this.needWaitSaveFinish = z4;
    }

    @Override // com.android.camera.module.BaseModule, F3.r.b
    @JacocoIgnore(ignore = false, key = "useLegacyFlashMode", type = 0)
    public boolean shouldCaptureDirectly() {
        AbstractC0984a abstractC0984aR;
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.h7() && (abstractC0984aR = this.mCameraManager.r()) != null && abstractC0984aR.W();
    }

    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    public boolean supportMultiCaptureByRunningCondition() {
        return false;
    }

    public boolean supportMultiCaptureByStableCondition() {
        return false;
    }

    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createModuleStateManager()Ls3/e; */
    @Override // com.android.camera.module.BaseModule
    public C3463g createModuleStateManager() {
        return new C3463g();
    }

    public final void animateCapture(int animateDuration) {
        De.a aVar;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4()) {
            L0.impl().ifPresent(new C0713o(new b(6), 26));
        }
        K moduleCallback = getModuleCallback();
        C3090f c3090fCf = moduleCallback != null ? moduleCallback.Cf() : null;
        if (c3090fCf != null) {
            c3090fCf.d(d.f1943W, Integer.valueOf(animateDuration), Float.valueOf(!C3290b.b() ? 0.7f : ALPHA_PERCENT_DISPLAY_FAT), null);
            if (animateDuration > 0) {
                if (getModuleIndex() == 191) {
                    aVar = De.a.e;
                } else {
                    aVar = De.a.d;
                }
                c3090fCf.y(aVar);
                return;
            }
            c3090fCf.y(De.a.f1930c);
        }
    }
}
