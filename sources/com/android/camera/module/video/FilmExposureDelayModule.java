package com.android.camera.module.video;

import A.C0605o3;
import A.b4;
import Ge.a;
import P5.C0996g;
import P5.C1031y;
import P5.G;
import P5.H;
import V3.InterfaceC1064d;
import V3.L0;
import V3.O0;
import V3.c1;
import Xb.C1113c;
import android.app.Application;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.util.Range;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.K;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d6.C2215h;
import d6.J;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import j3.C2791b;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p4.C3134a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FilmExposureDelayModule extends VideoModule {
    private boolean mAbandonExposureFilmModeRecord = false;
    private Disposable mExposureFilmModeRecordDisposable;

    public class a implements VideoBase.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ VideoBase.e f15729a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(VideoBase.e eVar) {
            this.f15729a = eVar;
        }

        @Override // com.android.camera.module.VideoBase.e
        public final void a(List<C2791b.a> list) {
            VideoBase.e eVar = this.f15729a;
            if (eVar != null) {
                list.add(new C2791b.a("com.xiaomi.film_exposuredelay", null, C2791b.b(FilmExposureDelayModule.this.mUserRecordSetting.f15722z)));
                eVar.a(list);
            }
        }
    }

    private VideoBase.e getTagsListener(VideoBase.e eVar) {
        return new a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartRecorderExposureFilmMode$1(Integer num) throws Exception {
        if (num.intValue() == 5000) {
            this.mAbandonExposureFilmModeRecord = false;
            InterfaceC1064d interfaceC1064dA = InterfaceC1064d.a();
            if (interfaceC1064dA != null) {
                interfaceC1064dA.Rf();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateRecordingTimeUI$0(long j10, String str, c1 c1Var) {
        L0 l0A;
        c1Var.updateFastmotionProRecordingTime(Ti.b.e(j10), str);
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.f4() || (l0A = L0.a()) == null) {
            return;
        }
        l0A.tg(Ti.b.e(j10), str);
    }

    private void onStartRecorderExposureFilmMode() {
        if (VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
            setVideoFocusMode(1, true);
            resumePreview();
            this.mAbandonExposureFilmModeRecord = true;
            this.mExposureFilmModeRecordDisposable = Observable.just(5000).delaySubscription(5000L, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new C0605o3(this, 2));
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void applyTags(@NonNull VideoBase.e eVar) {
        super.applyTags(getTagsListener(eVar));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean checkRecordTimeValid(boolean z4) {
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return a.j.f3102c;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.m(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isEisOn() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isEnableScreenShot(boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isIgnoreSingleTap() {
        return isRecording();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    @JacocoIgnore(ignore = false, key = "isSupportAfGridResults", type = 2)
    public boolean needShowAfGridView(boolean z4) {
        if (isRecording()) {
            return false;
        }
        return super.needShowAfGridView(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        V3.B bA;
        if (!this.mCameraManager.i0()) {
            V3.B bA2 = V3.B.a();
            if (bA2 == null) {
                return false;
            }
            bA2.c1(null, false);
            return true;
        }
        if (!this.mModuleStateMgr.isPaused() && !this.mCallback.isActivityPaused() && !useBackToStopRecording() && (bA = V3.B.a()) != null) {
            bA.c1(null, false);
        }
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    @Override // com.android.camera.module.VideoModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMediaRecorderReleased(boolean z4) {
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        if (c3134a.f27439a != null) {
            Application application = Global.getApplication();
            Uri uri = this.mUserRecordSetting.f15705i.f27439a;
            kotlin.jvm.internal.l.f(application, "<this>");
            kotlin.jvm.internal.l.f(uri, "uri");
            if (C1113c.g(new X2.b(1, application, uri)) == 0) {
                b4.c(Global.getContext(), R.string.fw0, false);
                D.d(this.mUserRecordSetting.f15705i.d());
                this.mUserRecordSetting.f15705i.a();
            }
        } else {
            String filePath = c3134a.d();
            kotlin.jvm.internal.l.f(filePath, "filePath");
            if (C1113c.g(new Bg.n(filePath, 2)) == 0) {
            }
        }
        super.onMediaRecorderReleased(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public void onStartRecorderSucceed() {
        super.onStartRecorderSucceed();
        onStartRecorderExposureFilmMode();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.VideoModule
    public void startCameraSession(boolean z4) {
        startRecordSession();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public void updateFpsRange() {
        if (isDeviceAndModuleAlive()) {
            C0996g capabilities = this.mCameraManager.getCapabilities();
            if (capabilities.f7273e0 == null) {
                capabilities.f7273e0 = new Range<>(30, 30);
                J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21093q1;
                if (capabilities.B0(j10.b())) {
                    int[] iArr = (int[]) d6.K.g(capabilities.d, j10, d6.K.f20871a);
                    if (iArr != null && iArr.length == 2) {
                        capabilities.f7273e0 = new Range<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                    }
                }
            }
            Range<Integer> range = capabilities.f7273e0;
            Log.d(this.TAG, "MODE_FILM_EXPOSUREDELAY bestRange = " + range, new Object[0]);
            this.mCameraManager.N().J(range);
            this.mCameraManager.N().d0(range);
            G gN = this.mCameraManager.N();
            H h10 = gN.f6521a;
            if (1 != h10.f6630T2) {
                h10.f6630T2 = (byte) 1;
            }
            gN.c().ifPresent(new C1031y(gN, 1));
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateRecordStateWhenStopRecording() {
        if (VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.mUserRecordSetting.e)) {
            Disposable disposable = this.mExposureFilmModeRecordDisposable;
            if (disposable != null && !disposable.isDisposed()) {
                this.mExposureFilmModeRecordDisposable.dispose();
                this.mExposureFilmModeRecordDisposable = null;
            }
            O0 o0A = O0.a();
            if (o0A != null) {
                if (!this.mAbandonExposureFilmModeRecord) {
                    o0A.B2(1);
                } else {
                    enableCameraControls(true);
                    o0A.onFinish();
                }
            }
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void updateRecordingTimeUI(B b, long j10, String str) {
        c1.impl().ifPresent(new V1.u(j10, str));
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
