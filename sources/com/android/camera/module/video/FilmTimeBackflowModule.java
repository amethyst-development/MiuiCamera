package com.android.camera.module.video;

import A.N;
import A.N2;
import Ge.a;
import S3.g;
import V3.O0;
import V3.Q;
import V3.S;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.K;
import com.android.camera.module.VideoModule;
import com.miui.extravideo.common.VideoPostProcessor;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.FileDescriptor;
import java.util.Optional;
import p4.C3134a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FilmTimeBackflowModule extends VideoModule {
    private com.android.camera.data.observeable.b mFilmTimeBackflowProcessing;
    private Q mTimeBackflowConfig;

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onNewUriArrived$0(String str, Uri uri) {
        C3134a c3134a;
        if (S.impl().isPresent()) {
            B b = this.mUserRecordSetting;
            if (b == null || (c3134a = b.f15705i) == null) {
                Log.e(this.TAG, "mUserRecordSetting or mVideoFile is null", new Object[0]);
                return;
            }
            ContentValues contentValues = c3134a.d;
            if (contentValues == null) {
                return;
            }
            String asString = contentValues.getAsString("title");
            String asString2 = contentValues.getAsString("_data");
            Log.d(this.TAG, N.g("newUri: ", str, " | ", asString), new Object[0]);
            if (asString.equals(str)) {
                S.impl().get().g(uri, asString2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String postProcessVideo(C3134a c3134a) {
        boolean z4;
        boolean zDoRevertVideoSync;
        FileDescriptor fileDescriptorC;
        String strN = Xb.t.n(c3134a.d(), "");
        if (TextUtils.isEmpty(strN)) {
            Log.e(this.TAG, N2.g("postProcessVideo: file path invalid! ", strN), new Object[0]);
            return null;
        }
        File file = new File(strN);
        String strN2 = Xb.t.n(file.getName(), "");
        if (TextUtils.isEmpty(strN2)) {
            Log.e(this.TAG, N2.g("postProcessVideo: file name invalid! ", strN2), new Object[0]);
            return null;
        }
        File file2 = new File(Global.getContext().getCacheDir(), strN2);
        try {
            if (file.length() == 0) {
                FileDescriptor fileDescriptorC2 = c3134a.c();
                if (fileDescriptorC2 != null) {
                    fileDescriptorC2.sync();
                }
                c3134a.b();
            }
            zDoRevertVideoSync = VideoPostProcessor.doRevertVideoSync(file.getAbsolutePath(), file2.getAbsolutePath());
            LogK.d(this.TAG, "postProcessVideo: end ");
            fileDescriptorC = c3134a.c();
        } catch (Throwable th2) {
            th = th2;
            z4 = false;
        }
        if (zDoRevertVideoSync) {
            z4 = q4.d.h(fileDescriptorC, file2.getAbsolutePath());
            try {
                c3134a.b();
            } catch (Throwable th3) {
                th = th3;
                try {
                    Log.e(this.TAG, "960fps processing failed.", th);
                    if (!z4) {
                        Log.e(this.TAG, "960fps processing failed. delete the files.", new Object[0]);
                    }
                    file2.delete();
                    if (z4) {
                    }
                } catch (Throwable th4) {
                    if (!z4) {
                        Log.e(this.TAG, "960fps processing failed. delete the files.", new Object[0]);
                        file.delete();
                    }
                    file2.delete();
                    throw th4;
                }
            }
            if (!z4) {
                Log.e(this.TAG, "960fps processing failed. delete the files.", new Object[0]);
                file.delete();
            }
        }
        file2.delete();
        if (z4) {
            return null;
        }
        return file2.getAbsolutePath();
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
        boolean z7 = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c < 1000;
        if (z4 || !z7) {
            this.mFilmTimeBackflowProcessing.updateState(6);
            return true;
        }
        Log.w(this.TAG, "stopVideoRecording fail. Should record less 1s.", new Object[0]);
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean doVideoPostProcess(long j10) {
        Log.d(this.TAG, "doVideoPostProcess", new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int iF = c3593b.e.N6() ? P9.c.b().f(8000, 1) : -1;
        L3.l lVarG = L3.l.g();
        L3.a aVar = L3.a.f4678g0;
        lVarG.n(aVar);
        String strPostProcessVideo = postProcessVideo(this.mRecorderController.e.f15705i);
        L3.l.g().p(aVar);
        if (c3593b.e.N6()) {
            P9.c.b().i(iF);
        }
        if (strPostProcessVideo != null) {
            return true;
        }
        Log.d(this.TAG, "postProcessVideo failed", new Object[0]);
        this.mUserRecordSetting.f15710n = null;
        return false;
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
            this.mZoomManager = new N5.o(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public boolean isEnableScreenShot(boolean z4) {
        return false;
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        if (this.mInStartingFocusRecording) {
            this.mInStartingFocusRecording = false;
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.onFinish();
            }
        }
        if (this.mRecordRuntimeInfo.f15797a) {
            return;
        }
        this.mTimeBackflowConfig.j();
        pauseRecording(true);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        getModuleCallback().H4().f(Q.class);
        Q q10 = (Q) g.a.f8386a.c(Q.class);
        this.mTimeBackflowConfig = q10;
        q10.W();
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        S sA;
        V3.B bA;
        if (this.mFilmTimeBackflowProcessing == null) {
            this.mFilmTimeBackflowProcessing = (com.android.camera.data.observeable.b) Z.a.d().a(com.android.camera.data.observeable.b.class);
        }
        int currentState = this.mFilmTimeBackflowProcessing.getCurrentState();
        if ((currentState == 5 || currentState == 4) && (sA = S.a()) != null) {
            com.android.camera.data.observeable.b bVar = this.mFilmTimeBackflowProcessing;
            if (bVar != null && bVar.getCurrentState() != 6) {
                sA.o();
            }
            return true;
        }
        if (!this.mCameraManager.i0()) {
            Optional<V3.B> optionalImpl = V3.B.impl();
            optionalImpl.ifPresent(new Vc.a(21));
            return optionalImpl.isPresent();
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

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        com.android.camera.data.observeable.b bVar = this.mFilmTimeBackflowProcessing;
        int currentState = bVar != null ? bVar.getCurrentState() : 0;
        if ((currentState == 5 || currentState == 4) && (i10 == 24 || i10 == 25)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J
    public void onNewUriArrived(Uri uri, boolean z4, String str, boolean z7) {
        C3134a c3134a;
        super.onNewUriArrived(uri, z4, str, z7);
        if (this.mModuleStateMgr.w()) {
            this.mHandler.post(new o(0, this, str, uri));
            return;
        }
        if (S.impl().isPresent()) {
            B b = this.mUserRecordSetting;
            if (b == null || (c3134a = b.f15705i) == null) {
                Log.e(this.TAG, "mUserRecordSetting or mVideoFile is null", new Object[0]);
                return;
            }
            S.impl().get().xh(c3134a.d);
            S.impl().get().Lc(uri);
            S.impl().get().setTitle(str);
        }
    }

    @Override // com.android.camera.module.VideoModule
    public void onPauseButtonClick() {
        boolean z4 = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c < 1000;
        LogU.i(this.TAG, "onPauseButtonClick: isRecordingPaused=" + this.mRecordRuntimeInfo.f15797a + " isRecording=" + this.mRecordRuntimeInfo.f15799f + " timeValid=" + z4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mRecordRuntimeInfo.f15799f) {
            u uVar = this.mRecordRuntimeInfo;
            if (jCurrentTimeMillis - uVar.e < 500 || z4) {
                return;
            }
            uVar.e = jCurrentTimeMillis;
            if (uVar.f15797a) {
                this.mTimeBackflowConfig.n();
                resumeRecording();
            } else {
                this.mTimeBackflowConfig.j();
                pauseRecording(true);
            }
        }
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.c1(null, false);
        }
        doLaterReleaseIfNeed();
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        V3.B bA = V3.B.a();
        if (bA != null) {
            bA.c1(null, false);
        }
        doLaterReleaseIfNeed();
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void startVideoRecording() {
        this.mTimeBackflowConfig.e();
        super.startVideoRecording();
        if (S.impl().isPresent()) {
            S.impl().get().K(this.mRecorderController.e.f15716t - 90);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public boolean stopVideoRecording(boolean z4) {
        if (this.mFilmTimeBackflowProcessing == null) {
            this.mFilmTimeBackflowProcessing = (com.android.camera.data.observeable.b) Z.a.d().a(com.android.camera.data.observeable.b.class);
        }
        this.mTimeBackflowConfig.m();
        return super.stopVideoRecording(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public void updateRecordingTime() {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
