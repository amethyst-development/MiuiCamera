package com.android.camera.module.video;

import A.C0592m0;
import A.C0655z;
import A.H0;
import A.H2;
import A.RunnableC0556f;
import A.S;
import A.W2;
import A3.C0690h1;
import A3.C0727t;
import A3.C0736w;
import A3.C0741x1;
import C3.l0;
import C3.t0;
import Eg.V;
import Ge.a;
import Hb.a;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1064d;
import V3.S0;
import V3.c1;
import V3.e1;
import android.content.Intent;
import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.Y;
import com.android.camera.ThermalDetector;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.K;
import com.android.camera.module.VideoBase;
import com.android.camera.module.VideoModule;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.miui.extravideo.interpolation.VideoInterpolator;
import com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.XiaomiAlgoMediaInterpolator;
import com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.XiaomiVideoInterpolator;
import com.xiaomi.camera.basic.Global;
import defpackage.C0491;
import io.reactivex.schedulers.Schedulers;
import j3.C2791b;
import java.io.File;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p4.C3134a;
import s3.C3305a;
import s3.InterfaceC3306b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class SlowMotionModule extends VideoModule {
    private static final int INTERPOLATOR_ACCURACY = 1;
    private static final int RECORDING_DEVIATION = 50000;
    private static final int SLOW_END_TIME;
    private static final int SLOW_START_TIME;
    private static final int SLOW_TIME;
    public static final String VIDEO_MODE_120 = "fps120";
    public static final String VIDEO_MODE_240 = "fps240";
    public static final String VIDEO_MODE_480 = "fps480";
    public static final String VIDEO_MODE_960 = "fps960";
    private Boolean mDumpOrig960;
    private int mHeight;
    private Boolean mIsNeededPassRecord = Boolean.FALSE;
    private XiaomiAlgoMediaInterpolator mMediaInterpolator;
    private int mWidth;

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        SLOW_START_TIME = c3593b.e.H5();
        C0491 c0491 = c3593b.e;
        SLOW_TIME = c0491.G5();
        SLOW_END_TIME = c0491.F5();
    }

    private VideoBase.e getTagsListener(VideoBase.e eVar) {
        return new Lc.b(5, this, eVar);
    }

    @JacocoForceIgnore
    private boolean isActivityResumed() {
        K moduleCallback = getModuleCallback();
        return (moduleCallback == null || moduleCallback.isActivityPaused()) ? false : true;
    }

    private boolean isDump960Orig() {
        if (this.mDumpOrig960 == null) {
            this.mDumpOrig960 = Wb.f.c("camera.record.960origdump", false) ? Boolean.TRUE : Boolean.FALSE;
        }
        return this.mDumpOrig960.booleanValue();
    }

    public static void keyTriggerEvent(@NonNull String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_video_960";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        S.l(iVar, "attr_trigger_mode", "none", "attr_feature_name", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$consumeMotionResult$11(S0 s02) {
        s02.t3(this.mModuleIndex, 255, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$consumeMotionResult$12(c1 c1Var) {
        c1Var.alertMotionDetectionTip(8, getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doLaterReleaseIfNeed$5(S0 s02) {
        s02.Nf(this.mModuleIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getTagsListener$10(VideoBase.e eVar, List list) {
        if (eVar != null) {
            list.add(new C2791b.a("com.xiaomi.slow_moment", null, C2791b.b(this.mUserRecordSetting.f15722z)));
            eVar.a(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActive$8() {
        XiaomiAlgoMediaInterpolator xiaomiAlgoMediaInterpolator = new XiaomiAlgoMediaInterpolator(this.mWidth, this.mHeight, 1);
        this.mMediaInterpolator = xiaomiAlgoMediaInterpolator;
        xiaomiAlgoMediaInterpolator.init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInactive$9(S0 s02) {
        s02.Nf(this.mModuleIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showHighTemperatureTips$14() {
        stopVideoRecording(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$slowMotionSuperClickEvent$6(S0 s02) {
        s02.i2(this.mModuleIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$slowMotionSuperClickEvent$7(S0 s02) {
        s02.t3(this.mModuleIndex, 255, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSuperSlowMotionMotionUi$4(S0 s02) {
        s02.Nf(getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$useBackUpdateMotionRect$1(S0 s02) {
        s02.Nf(getModuleIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$useBackUpdateMotionRect$2(c1 c1Var) {
        c1Var.alertMotionDetectionTip(8, getModuleIndex());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(10:5|SW:6|21|(7:(2:24|(1:26)(1:28))(1:30)|29|83|32|(11:34|(1:36)(1:38)|39|(3:41|(1:43)|46)|47|(1:49)|50|(1:52)(1:53)|(1:55)(1:56)|57|(5:59|(1:62)|85|63|(2:65|66))(0))(0)|67|(2:73|87)(1:74))(1:31)|27|83|32|(0)(0)|67|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[Catch: all -> 0x00a7, TryCatch #1 {all -> 0x00a7, blocks: (B:32:0x007a, B:34:0x007e, B:39:0x0093, B:41:0x009d, B:43:0x00a3, B:46:0x00a9, B:47:0x00ac, B:49:0x00f7, B:50:0x012b, B:55:0x013d, B:57:0x017e, B:59:0x018b, B:56:0x016f), top: B:83:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c3 A[ORIG_RETURN, RETURN] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String postProcessVideo(C3134a c3134a) {
        byte b;
        int i10;
        int i11;
        int i12;
        boolean z4;
        boolean zDoDecodeAndEncodeSync;
        int i13;
        File file = new File(c3134a.f());
        String name = file.getName();
        File file2 = new File(Global.getContext().getCacheDir(), name);
        if (name == null) {
            return null;
        }
        String str = this.mUserRecordSetting.f15704h;
        switch (str.hashCode()) {
            case -1299788783:
                b = !str.equals("slow_motion_1920") ? (byte) -1 : (byte) 3;
                break;
            case -1299730100:
                if (str.equals("slow_motion_3840")) {
                    b = 4;
                    break;
                }
                break;
            case -1150304479:
                if (str.equals("slow_motion_480")) {
                    b = 0;
                    break;
                }
                break;
            case -1150299736:
                if (str.equals("slow_motion_960")) {
                    b = 2;
                    break;
                }
                break;
        }
        int i14 = 480;
        if (b != 0) {
            if (b != 3) {
                i14 = 960;
                if (b != 4) {
                    i10 = PsExtractor.VIDEO_STREAM_MASK;
                } else {
                    i13 = 3840;
                }
            } else {
                i13 = 1920;
            }
            i11 = i13;
            i12 = i14;
            if (C3594c.f29867m) {
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.w();
                boolean z10 = c3593b.e.r4();
                if (file.length() == 0) {
                    FileDescriptor fileDescriptorC = c3134a.c();
                    if (fileDescriptorC != null) {
                        fileDescriptorC.sync();
                    }
                    c3134a.b();
                }
                LogK.i(this.TAG, " postProcessVideo: start srcFPS:" + i12 + ", dstFPS:" + i11 + ", originalFile:" + file.getAbsolutePath() + ", originalFile length:" + file.length() + ", destFile:" + file2.getAbsolutePath() + ", supportEditor:" + z10);
                boolean zIsDump960Orig = isDump960Orig();
                if (zIsDump960Orig) {
                    Xb.t.a(file, new File(file2.getAbsolutePath() + ".orig.mp4"), false);
                    Log.d(this.TAG, "destFile.getAbsolutePath() = " + file2.getAbsolutePath(), new Object[0]);
                }
                boolean z11 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.K0() == 1) {
                    Log.d(this.TAG, " originalFile=" + file.length(), new Object[0]);
                    zDoDecodeAndEncodeSync = XiaomiVideoInterpolator.doXiaomiAlgoDecodeAndEncodeSync(i12, i11, file.getAbsolutePath(), file2.getAbsolutePath(), SLOW_START_TIME, SLOW_TIME, SLOW_END_TIME, getSeekToDuration(), z10, zIsDump960Orig);
                } else {
                    zDoDecodeAndEncodeSync = VideoInterpolator.doDecodeAndEncodeSync(i12, i11, file.getAbsolutePath(), file2.getAbsolutePath(), z10, zIsDump960Orig);
                }
                LogK.d(this.TAG, "postProcessVideo: end ");
                FileDescriptor fileDescriptorC2 = c3134a.c();
                if (zDoDecodeAndEncodeSync) {
                    z4 = q4.d.h(fileDescriptorC2, file2.getAbsolutePath());
                    try {
                        c3134a.b();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            Log.e(this.TAG, "960fps processing failed.", th);
                            if (!z4) {
                                Log.e(this.TAG, "960fps processing failed. delete the files.", new Object[0]);
                            }
                            file2.delete();
                            if (z4) {
                            }
                        } catch (Throwable th3) {
                            if (!z4) {
                                Log.e(this.TAG, "960fps processing failed. delete the files.", new Object[0]);
                                file.delete();
                            }
                            file2.delete();
                            throw th3;
                        }
                    }
                    if (!z4) {
                        Log.e(this.TAG, "960fps processing failed. delete the files.", new Object[0]);
                        file.delete();
                    }
                }
            }
            file2.delete();
            if (z4) {
                return file2.getAbsolutePath();
            }
            return null;
        }
        i10 = 120;
        i12 = i10;
        i11 = i14;
        if (C3594c.f29867m) {
        }
        file2.delete();
        if (z4) {
        }
    }

    public static void trackDetectionRecord(boolean z4) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_slow_motion_mode";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(V.c(z4), "attr_motion_detection_trigger_video");
        iVar.d();
    }

    private void trackNewSlowMotionVideoRecorded() {
        SystemClock.uptimeMillis();
        long j10 = this.mRecordRuntimeInfo.f15798c;
        if (this.mCameraManager.r() != null) {
            String str = this.mUserRecordSetting.f15704h;
            ArrayList<String> arrayList = y.f15822a;
            if ("slow_motion_120".equals(str) || "slow_motion_240".equals(this.mUserRecordSetting.f15704h)) {
                trackVideoInfo(this.mTrackInfoBuilder);
            }
        }
    }

    @Override // com.android.camera.module.VideoBase
    public void addVideoTrackParams(a.C0047a c0047a) {
        Y.a aVar;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c;
        Y y10 = (Y) Z.a.a().v(Y.class);
        if (y10 != null && (aVar = y10.f11249f.get(this.mUserRecordSetting.f15704h)) != null) {
            c0047a.f3430a.f3414h = aVar.f11250a;
        }
        String str = this.mUserRecordSetting.f15704h;
        ArrayList<String> arrayList = y.f15822a;
        boolean zEquals = "slow_motion_120".equals(str);
        String str2 = VIDEO_MODE_240;
        c0047a.f3430a.e = zEquals ? VIDEO_MODE_120 : VIDEO_MODE_240;
        int i10 = this.mCameraManager.N().f6521a.f6684h0;
        Hb.a aVar2 = c0047a.f3430a;
        aVar2.f3413g = i10;
        aVar2.f3417k = jUptimeMillis / 1000;
        Y y11 = (Y) Z.a.a().v(Y.class);
        if ("slow_motion_3840".equals(y11 != null ? y11.getComponentValue(this.mModuleIndex) : "")) {
            e0.q qVarF = Z.a.f();
            c0047a.f3430a.f3429w.put("attr_motion_detection_video", com.android.camera.data.data.j.M(qVarF.B(qVarF.f21573r)) ? "on" : "off");
            c0047a.f3430a.f3429w.put("attr_slow_motion_3840_video", "on");
        }
        if ("slow_motion_120".equals(this.mUserRecordSetting.f15704h)) {
            str2 = VIDEO_MODE_120;
        }
        c0047a.f3430a.f3429w.put("attr_video_mode", str2);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void appendModuleExternalASD(B3.b bVar) {
        super.appendModuleExternalASD(bVar);
        bVar.a(new l0());
        bVar.a(new t0());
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void consumeMotionResult(Long l8) {
        if (isRecording() && com.android.camera.data.data.j.r() && com.android.camera.data.data.j.M(this.mModuleIndex) && l8.longValue() > 0) {
            Log.d(this.TAG, "mMotionDetectionResult = " + l8, new Object[0]);
            this.mUserRecordSetting.f15721y = SystemClock.elapsedRealtimeNanos();
            B b = this.mUserRecordSetting;
            if (b.f15721y - b.f15720x < 1000000000) {
                Log.d(this.TAG, "less than 1s. bypass", new Object[0]);
                this.mUserRecordSetting.f15721y = 0L;
                return;
            }
            this.mRecordRuntimeInfo.f15806m = SystemClock.uptimeMillis();
            if (this.mHandler.hasCallbacks(this.mDelayStopRecording)) {
                this.mHandler.removeCallbacks(this.mDelayStopRecording);
            }
            this.mHandler.postDelayed(this.mDelayStopRecording, 2000L);
            com.android.camera.data.data.j.t0(true);
            S0.impl().ifPresent(new C0655z(this, 23));
            c1.impl().ifPresent(new C0690h1(this, 12));
            InterfaceC1064d.impl().ifPresent(new V1.p(17));
            Log.d(this.TAG, "motion detection success!", new Object[0]);
            com.android.camera.data.data.j.u0(false);
            this.mCameraManager.N().Q(com.android.camera.data.data.j.r());
            this.mRecorderController.f15819l.b();
            trackDetectionRecord(true);
        }
    }

    public boolean disableSLowMotionRecord(String str) {
        if (isRecording()) {
            return false;
        }
        ArrayList<String> arrayList = y.f15822a;
        if ("slow_motion_480_direct".equals(str)) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.D2()) {
                return true;
            }
        }
        if ("slow_motion_960_direct".equals(str)) {
            return true;
        }
        if ("slow_motion_960".equals(str)) {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.D2()) {
                return true;
            }
        }
        if ("slow_motion_1920".equals(str)) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.D2()) {
                return true;
            }
        }
        return "slow_motion_3840".equals(str);
    }

    @Override // com.android.camera.module.VideoBase
    public void doLaterReleaseIfNeed() {
        super.doLaterReleaseIfNeed();
        if (Xe.u.O(y.f15822a, this.mUserRecordSetting.f15704h) && !this.mCallback.isActivityPaused()) {
            if (isTextureExpired()) {
                Log.d(this.TAG, "doLaterReleaseIfNeed: restartModule...", new Object[0]);
                this.mCallback.jc(this.mModuleIndex);
            } else {
                Log.d(this.TAG, "doLaterReleaseIfNeed: dismissBlurCover...", new Object[0]);
                this.mCallback.G3();
            }
        }
        if (!com.android.camera.data.data.j.M(this.mModuleIndex) || this.mRecordRuntimeInfo.f15804k) {
            return;
        }
        S0.impl().ifPresent(new A3.B(this, 16));
    }

    @Override // com.android.camera.module.VideoModule
    public boolean doVideoPostProcess(long j10) {
        String strD;
        L3.l lVarG = L3.l.g();
        lVarG.n(L3.a.f4678g0);
        lVarG.b(L3.a.f4644A0);
        C3134a c3134a = this.mUserRecordSetting.f15705i;
        if (c3134a != null && (strD = c3134a.d()) != null) {
            if (Xe.u.O(y.f15822a, this.mUserRecordSetting.f15704h)) {
                if (!this.mRecordRuntimeInfo.f15804k || !isActivityResumed() || this.mIsNeededPassRecord.booleanValue()) {
                    Log.d(this.TAG, V1.A.c(j10, "uncomplete video.="), new Object[0]);
                    D.d(strD);
                    keyTriggerEvent("fps_960_too_short");
                    if (com.android.camera.data.data.j.C(this.mModuleIndex)) {
                        isNeedPassThisRecord(false);
                    }
                    return false;
                }
                C3593b c3593b = C3593b.C0436b.f29857a;
                int iF = c3593b.e.N6() ? P9.c.b().f(8000, 1) : -1;
                L3.a aVar = L3.a.f4688l0;
                lVarG.n(aVar);
                String strPostProcessVideo = postProcessVideo(this.mRecorderController.e.f15705i);
                lVarG.p(aVar);
                if (c3593b.e.N6()) {
                    P9.c.b().i(iF);
                }
                if (strPostProcessVideo == null) {
                    Log.d(this.TAG, "postProcessVideo failed", new Object[0]);
                    this.mUserRecordSetting.f15710n = null;
                    keyTriggerEvent("fps_960_process_failed");
                    return false;
                }
                this.mUserRecordSetting.f15710n.put("_data", strPostProcessVideo);
                if (this.mCameraManager.r() != null) {
                    trackVideoInfo(this.mTrackInfoBuilder);
                }
                return true;
            }
        }
        return true;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexSrgbDpyP3ColorSpaceDescription();
    }

    public long getSeekToDuration() {
        long j10;
        if (com.android.camera.data.data.j.M(this.mModuleIndex)) {
            B b = this.mUserRecordSetting;
            j10 = (((b.f15721y - b.f15720x) / 1000) - (((long) SLOW_START_TIME) * 1000000)) + 50000;
        } else {
            j10 = 0;
        }
        Log.d(this.TAG, V1.A.c(j10, "seekTo = "), new Object[0]);
        return j10;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J, fb.InterfaceC2586a
    @NonNull
    public L5.a getZoomManager() {
        if (this.mZoomManager == null) {
            this.mZoomManager = new N5.z(this);
        }
        return this.mZoomManager;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean isCameraSwitchingDuringZoomingAllowed() {
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return (!C3593b.u() || (i10 = this.mModuleIndex) != 172 || com.android.camera.data.data.h.A0(i10) || this.mCameraManager.x0() || isRecording()) ? false : true;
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

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void isNeedPassThisRecord(boolean z4) {
        this.mIsNeededPassRecord = Boolean.valueOf(z4);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule, V3.R0
    public boolean isSaving() {
        return this.mRecordRuntimeInfo.f15804k;
    }

    public boolean isSelfDevelopedAlgorithm() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.K0() == 1) {
            if (Xe.u.O(y.f15822a, this.mUserRecordSetting.f15704h)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase
    public boolean isSupportResetTouchAFWhileRecording() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    @JacocoForceIgnore
    public boolean isZoomEnabled() {
        boolean zBooleanValue;
        Boolean bool = Wb.g.d;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            ArrayList arrayList = new ArrayList();
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.F4()) {
                arrayList.add(F3.f.T().W());
            }
            arrayList.add(F3.f.T().O(F3.f.T().x()));
            if (c3593b.a1() && F3.f.T().j() >= 0) {
                arrayList.add(F3.f.T().V());
            }
            c3593b.U0();
            Wb.g.d = Boolean.TRUE;
            int i10 = 0;
            while (i10 < arrayList.size() - 1) {
                C0996g c0996g = (C0996g) arrayList.get(i10);
                i10++;
                C0996g c0996g2 = (C0996g) arrayList.get(i10);
                float fW = C0998h.W(c0996g);
                Float fA = c0996g2 == null ? null : c0996g2.A();
                if (fW > 0.0f && fA != null && fW < fA.floatValue()) {
                    Log.d("ZoomUtil", "mSlowMotionSupportsFingerZoom is set to false, currentLensSlowMotionMaxZoom: " + fW + ", nextLensZoomMin: " + fA, new Object[0]);
                    Wb.g.d = Boolean.FALSE;
                }
            }
            zBooleanValue = Wb.g.d.booleanValue();
        }
        if (zBooleanValue || isRecording()) {
            return super.isZoomEnabled();
        }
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        int i10 = this.mUserRecordSetting.b;
        if (i10 == 5) {
            this.mWidth = 1280;
            this.mHeight = 720;
        } else if (i10 == 6) {
            this.mWidth = 1920;
            this.mHeight = 1080;
        }
        if (isSelfDevelopedAlgorithm()) {
            Bg.l.u(Schedulers.io(), new RunnableC0556f(this, 19));
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused()) {
            return true;
        }
        if ((Xe.u.O(y.f15822a, this.mUserRecordSetting.f15704h) && this.mRecordRuntimeInfo.f15804k) || useBackToStopRecording()) {
            return true;
        }
        return super.onBackPressed();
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

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onInactive() {
        super.onInactive();
        if (com.android.camera.data.data.j.M(this.mModuleIndex) && !this.mRecordRuntimeInfo.f15804k) {
            S0.impl().ifPresent(new C0592m0(this, 8));
        }
        if (this.mMediaInterpolator == null || !isSelfDevelopedAlgorithm()) {
            return;
        }
        this.mMediaInterpolator.unInit();
    }

    @Override // com.android.camera.module.VideoModule
    public void onMediaRecorderReleased(boolean z4) {
        super.onMediaRecorderReleased(z4);
        updateSuperSlowMotionMotionUi();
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

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public void showHighTemperatureTips() {
        int i10 = 17;
        if (isRecording()) {
            Y y10 = (Y) Z.a.a().v(Y.class);
            if (!"slow_motion_960_direct".equals(y10.getComponentValue(172))) {
                if (!"slow_motion_480_direct".equals(y10.getComponentValue(172))) {
                    return;
                }
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.D2()) {
                    return;
                }
            }
            if (ThermalDetector.a()) {
                c1.impl().ifPresent(new a2.e(i10));
                this.mHandler.postDelayed(new W2(this, i10), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        }
    }

    @Override // com.android.camera.module.VideoModule
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public boolean slowMotionSuperClickEvent() {
        if (!com.android.camera.data.data.j.C(this.mModuleIndex)) {
            return true;
        }
        Log.d(this.TAG, "CameraSettings.getMotionDetectionState(): " + com.android.camera.data.data.j.r(), new Object[0]);
        c1 c1VarA = c1.a();
        if (c1VarA != null && !isRecording() && !com.android.camera.data.data.j.r() && this.mModuleIndex == 172) {
            if (Xe.u.O(y.f15822a, this.mUserRecordSetting.f15704h) && com.android.camera.data.data.j.M(this.mModuleIndex)) {
                Log.d(this.TAG, "wait for motion detection or second click shutter button", new Object[0]);
                S0.impl().ifPresent(new C0736w(this, 20));
                c1VarA.alertMotionDetectionTip(0, getModuleIndex());
                this.mCameraManager.N().Q(com.android.camera.data.data.j.M(this.mModuleIndex));
                updatePreferenceTrampoline(96);
                this.mCameraManager.r().q0();
                com.android.camera.data.data.j.u0(true);
                Z.a.i().m("pref_camera_back_change_state", false);
                return true;
            }
        }
        if (c1VarA != null && this.mModuleIndex == 172) {
            if (Xe.u.O(y.f15822a, this.mUserRecordSetting.f15704h) && com.android.camera.data.data.j.M(this.mModuleIndex) && com.android.camera.data.data.j.r()) {
                B b = this.mUserRecordSetting;
                if (b.f15721y == 0) {
                    b.f15721y = SystemClock.elapsedRealtimeNanos();
                }
                this.mRecordRuntimeInfo.f15806m = SystemClock.uptimeMillis();
                com.android.camera.data.data.j.t0(true);
                c1VarA.alertMotionDetectionTip(8, getModuleIndex());
                S0.impl().ifPresent(new H0(this, 15));
                if (this.mHandler.hasCallbacks(this.mDelayStopRecording)) {
                    this.mHandler.removeCallbacks(this.mDelayStopRecording);
                }
                this.mRecorderController.f15819l.b();
                InterfaceC1064d.impl().ifPresent(new V1.p(17));
                this.mHandler.postDelayed(this.mDelayStopRecording, 2000L);
                com.android.camera.data.data.j.u0(false);
                this.mCameraManager.N().Q(com.android.camera.data.data.j.r());
                trackDetectionRecord(false);
            }
        }
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public void startCameraSession(boolean z4) {
        startHighSpeedRecordSession();
    }

    @Override // com.android.camera.module.VideoModule
    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public boolean superSlowMotionDisableRecord() {
        c1 c1VarA;
        if (!disableSLowMotionRecord(((Y) Z.a.a().v(Y.class)).getComponentValue(172)) || (c1VarA = c1.a()) == null) {
            return false;
        }
        e1.impl().ifPresent(new C0727t(17));
        return c1VarA.alertSlowMotionDisableRecordTip(0);
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, com.android.camera.module.J
    public boolean supportEvOverlap() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(Z.a.f().z());
        return false;
    }

    @Override // com.android.camera.module.VideoModule
    public void updateFpsRange() {
        if (isDeviceAndModuleAlive()) {
            LogK.i(this.TAG, "updateFpsRange: mHfrFPSRange=" + this.mUserRecordSetting.f15703g);
            this.mCameraManager.N().d0(this.mUserRecordSetting.f15703g);
        }
    }

    @Override // com.android.camera.module.VideoModule, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }

    public void updateSuperSlowMotionMotionUi() {
        InterfaceC1064d.impl().ifPresent(new V1.x(23));
        S0.impl().ifPresent(new H2(this, 16));
    }

    @Override // com.android.camera.module.VideoModule
    public boolean useBackToStopRecording() {
        if (!this.mRecordRuntimeInfo.f15799f) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (jCurrentTimeMillis - ((C3305a) interfaceC3306b).f28146a <= com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            useBackUpdateMotionRect();
            stopVideoRecording(false);
            return true;
        }
        ((C3305a) interfaceC3306b).f28146a = jCurrentTimeMillis;
        LogU.i(this.TAG, "onBackPressed, press again to stop recording");
        c1.impl().ifPresent(new Vc.a(22));
        return true;
    }

    public void useBackUpdateMotionRect() {
        if (checkRecordTimeValid(false) && com.android.camera.data.data.j.C(this.mModuleIndex)) {
            S0.impl().ifPresent(new E3.b(this, 16));
            com.android.camera.data.data.j.t0(false);
            Z.a.i().m("pref_camera_back_change_state", true);
            isNeedPassThisRecord(true);
            if (this.mHandler.hasCallbacks(this.mDelayStopRecording)) {
                this.mHandler.removeCallbacks(this.mDelayStopRecording);
            }
            this.mRecorderController.f15819l.b();
            c1.impl().ifPresent(new C0741x1(this, 22));
        }
    }
}
