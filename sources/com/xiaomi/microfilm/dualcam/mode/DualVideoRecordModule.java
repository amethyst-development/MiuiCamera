package com.xiaomi.microfilm.dualcam.mode;

import A.C0550d3;
import A.C0624s3;
import A.C0628t2;
import A.D0;
import A.E;
import A.E0;
import A.H0;
import A.O;
import A.P0;
import A3.B;
import A3.C0684g;
import Ge.a;
import H0.a;
import L0.A;
import L0.C0917i;
import L0.C0929v;
import L0.C0932y;
import L0.EnumC0933z;
import L0.H;
import L0.InterfaceC0915g;
import L0.X;
import L0.d0;
import M0.f;
import P5.AbstractC0984a;
import V3.InterfaceC1064d;
import V3.InterfaceC1087o0;
import V3.O0;
import V3.c1;
import V3.e1;
import Xb.G;
import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.location.Location;
import android.opengl.EGLContext;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c4.C1424a;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.fragment.top.C1533u;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.C1540c;
import com.android.camera.module.K;
import com.android.camera.module.VideoBase;
import com.android.camera.module.video.u;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f8.C2346a;
import f8.C2347b;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import j6.C2797b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import l4.C;
import l4.C2877d;
import l4.h;
import o5.C3090f;
import s3.C3305a;
import s3.InterfaceC3306b;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class DualVideoRecordModule extends DualVideoModuleBase {
    private static final long MIN_RECORDING_TIME = 1000;
    private boolean mAsyncStartingRecorder;
    private long mSoundStartTime;
    private Disposable mStartRecorderDisposable;
    private String mZoomPair;
    private long mPauseClickTime = 0;
    private final a.c mRecorderListener = new a();
    private long mLastSnapTime = 0;

    public class a implements a.c {
        public a() {
        }
    }

    public final class b implements AbstractC0984a.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Location f18745a;

        public b(Location location) {
            this.f18745a = location;
        }

        @Override // P5.AbstractC0984a.i
        public final void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
            int i10 = 1;
            DualVideoRecordModule dualVideoRecordModule = DualVideoRecordModule.this;
            Log.v(((VideoBase) dualVideoRecordModule).TAG, "onPictureTaken");
            if (((BaseModule) dualVideoRecordModule).mModuleStateMgr.isPaused() || bArr == null) {
                return;
            }
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_common";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.b(new A4.a(i10));
            iVar.d();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2347b c2347bC = C2346a.c(bArr);
            Long l8 = C2877d.b;
            int iR = c2347bC.r();
            h.a aVar = new h.a();
            aVar.f23510c = bArr;
            aVar.f23488r = C0550d3.a(jCurrentTimeMillis);
            aVar.f23519n = System.currentTimeMillis();
            aVar.f23517l = this.f18745a;
            aVar.f23512g = dualVideoRecordModule.mUserRecordSetting.f15701c.getWidth();
            aVar.f23513h = dualVideoRecordModule.mUserRecordSetting.f15701c.getHeight();
            aVar.f23514i = iR;
            aVar.f23489s = true;
            aVar.f23490t = -1;
            ((BaseModule) dualVideoRecordModule).mCallback.L2().c(new l4.h(aVar));
        }
    }

    public class c {
        public c() {
        }
    }

    private void disposeStartRecorderDisposable() {
        Disposable disposable = this.mStartRecorderDisposable;
        if (disposable != null) {
            disposable.dispose();
            this.mStartRecorderDisposable = null;
        }
    }

    private int[] getRecorderIds() {
        return v.g().f21748a == 2 ? getSubCamera2Device().isPresent() ? new int[]{1, 2} : new int[]{1, 3} : new int[]{1};
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[PHI: r2
      0x0025: PHI (r2v6 long) = (r2v2 long), (r2v1 long) binds: [B:13:0x002b, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long getRecorderMaxFileSize(int i10) {
        long jH = C.h() - 209715200;
        if (i10 > 0) {
            long j10 = i10;
            if (j10 < jH) {
                jH = j10;
            }
        }
        long j11 = 3670016000L;
        if (jH > 3670016000L) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.E2()) {
                jH = j11;
            } else {
                j11 = com.android.camera.module.video.C.f15723a;
                if (jH < j11) {
                }
            }
        }
        long j12 = this.mUserRecordSetting.f15715s;
        return (j12 <= 0 || j12 >= jH) ? jH : j12;
    }

    private int getRecorderOrientationHint() {
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (((C3305a) interfaceC3306b).f28147c == -1) {
            return 0;
        }
        return ((C3305a) interfaceC3306b).f28147c;
    }

    private void hideHint() {
        getTopAlert().ifPresent(new Y1.d(24));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$hideHint$12(c1 c1Var) {
        int iA = t.i.a(v.g().f21748a);
        int i10 = R.string.fhi;
        if (iA != 0 && iA == 1) {
            i10 = R.string.fhk;
        }
        c1Var.alertDualVideoHint(8, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$notifyRemoteDeviceLayoutType$0(M0.i iVar) {
        return iVar.b == A.MINI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onRecorderStarted$10(X x2) {
        SparseArray sparseArray;
        if (x2.f4533g) {
            return;
        }
        C1439d.f().r();
        H0.f fVar = this.mMultiRecorderManager;
        synchronized (fVar) {
            sparseArray = new SparseArray();
            fVar.f3253a.forEach(new B(sparseArray, 4));
        }
        EGLContext eGLContext = getModuleCallback().Cf().f27132p.f1146h;
        Log.d("RenderManager", "startRecording: ", new Object[0]);
        boolean z4 = x2.d.isEmpty() && x2.e.isEmpty() && x2.f4531c.size() == 0;
        if (C2797b.f22983a && !z4) {
            throw new AssertionError("Assertion failed");
        }
        synchronized (x2.f4537k) {
            try {
                if (x2.f4531c.size() == 0) {
                    for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                        int iKeyAt = sparseArray.keyAt(i10);
                        Surface surface = (Surface) sparseArray.get(iKeyAt);
                        Size size = d0.d;
                        u3.h hVarA = u3.h.a(size.getWidth(), size.getHeight(), "RenderManager");
                        hVarA.f(eGLContext, surface);
                        x2.f4531c.put(iKeyAt, hVarA);
                        x2.h(eGLContext);
                    }
                }
                x2.f4533g = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        x2.f4546t = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$releaseRemote$1(f.a aVar) {
        return aVar.a() == EnumC0933z.f4626c;
    }

    private /* synthetic */ void lambda$releaseRemote$2(Long l8) throws Exception {
        Log.d(this.TAG, "releaseRemote: isAnimating, waiting!", new Object[0]);
        releaseRemote();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$5(O0 o02) {
        o02.le(this);
        o02.onStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:4:0x002b, B:6:0x0043, B:8:0x0047, B:11:0x006c, B:13:0x0073, B:20:0x008e, B:22:0x00ab, B:16:0x007d, B:19:0x008d, B:23:0x00b3), top: B:28:0x002b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$startVideoRecording$6() throws Exception {
        long j10;
        Log.d(this.TAG, "startVideoRecording: going to startRecorder", new Object[0]);
        H0.f fVar = this.mMultiRecorderManager;
        int[] recorderIds = getRecorderIds();
        Location locationC = q3.b.j().f27599a.c();
        Size size = this.mUserRecordSetting.f15701c;
        a.c cVar = this.mRecorderListener;
        long recorderMaxFileSize = getRecorderMaxFileSize(0);
        int recorderOrientationHint = getRecorderOrientationHint();
        synchronized (fVar) {
            try {
                G.b();
                Log.d("MultiRecorderManager", "startRecorder: ", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (fVar.f3253a.isEmpty()) {
                    int i10 = 0;
                    for (int length = recorderIds.length; i10 < length; length = length) {
                        fVar.f3253a.add(new H0.a(recorderIds[i10], locationC, recorderMaxFileSize, recorderOrientationHint, cVar, size));
                        i10++;
                        recorderIds = recorderIds;
                    }
                }
                fVar.e = true;
                c cVar2 = fVar.f3255f;
                if (cVar2 != null) {
                    if (C0624s3.c()) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - DualVideoRecordModule.this.mSoundStartTime;
                        if (jCurrentTimeMillis2 >= 250) {
                            j10 = -1;
                            Log.d("MultiRecorderManager", "wait sound finish: " + j10, new Object[0]);
                            if (j10 != -1) {
                            }
                        } else {
                            j10 = 250 - jCurrentTimeMillis2;
                            Log.d("MultiRecorderManager", "wait sound finish: " + j10, new Object[0]);
                            if (j10 != -1) {
                            }
                        }
                    } else {
                        j10 = -1;
                        Log.d("MultiRecorderManager", "wait sound finish: " + j10, new Object[0]);
                        if (j10 != -1) {
                            new ConditionVariable().block(j10);
                        }
                    }
                }
                fVar.f3253a.forEach(new P0(20));
                fVar.f3254c = 0;
                fVar.d = 0;
                Log.d("MultiRecorderManager", "startRecorder: time spent(ms): " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$7() throws Exception {
        stopVideoRecording(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$8() throws Exception {
        onRecorderStarted(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoRecording$9(Throwable th2) throws Exception {
        onRecorderStarted(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateReselectButton$3(e1 e1Var) {
        e1Var.updateConfigItem(513);
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    private void notifyRemoteDeviceLayoutType() {
        if (v.g().b.a().stream().anyMatch(new C0917i(5))) {
            notifyLayoutTypeToRemoteDevice(1);
        } else {
            notifyLayoutTypeToRemoteDevice(0);
        }
    }

    private void onRecorderStarted(boolean z4) {
        Log.d(this.TAG, O.b("onRecorderStarted: enter succ = ", z4), new Object[0]);
        if (!z4) {
            stopVideoRecording(true);
            Optional.ofNullable(DualVideoRecordModule.this.mCallback).ifPresent(new d(1));
            return;
        }
        this.mAsyncStartingRecorder = false;
        H0.f fVar = this.mMultiRecorderManager;
        synchronized (fVar) {
            fVar.f3255f = null;
        }
        onStartRecorderSucceed();
        trackOnVideoStart();
        notifyRecordingStateToRemoteDevice(1);
        getRenderManager().ifPresent(new E0(this, 19));
        this.mRecordRuntimeInfo.f15799f = true;
        u uVar = this.mRecordRuntimeInfo;
        uVar.f15797a = false;
        uVar.f15798c = SystemClock.uptimeMillis();
        enableCameraControls(true);
    }

    private void onStartRecorderSucceed() {
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.start_video_recording"));
        AutoLockManager.a().c();
        updateRecordingTime();
        keepScreenOn();
        keepPowerSave();
        hideHint();
    }

    private void pauseVideoRecording() {
        pauseVideoRecording2();
        updateReselectButton();
        notifyRecordingStateToRemoteDevice(2);
    }

    private void pauseVideoRecording2() {
        Log.d(this.TAG, "pauseVideoRecording", new Object[0]);
        if (!this.mMultiRecorderManager.a() || this.mMultiRecorderManager.b()) {
            return;
        }
        try {
            H0.f fVar = this.mMultiRecorderManager;
            synchronized (fVar) {
                try {
                    fVar.f3253a.forEach(new C0684g(18));
                } catch (IllegalArgumentException e) {
                    Log.e("MultiRecorderManager", e.getMessage(), new Object[0]);
                }
                fVar.f3254c++;
            }
            this.mRecordRuntimeInfo.f15797a = true;
        } catch (IllegalStateException unused) {
            Log.e(this.TAG, "failed to pause media recorder", new Object[0]);
        }
        this.mHandler.removeMessages(42);
        updateRecordingTime();
    }

    private boolean platformAllowed() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return true;
    }

    private void resumeVideoRecording(O0 o02) {
        resumeVideoRecording2(o02);
        updateReselectButton();
        notifyRecordingStateToRemoteDevice(3);
    }

    private void resumeVideoRecording2(O0 o02) {
        try {
            H0.f fVar = this.mMultiRecorderManager;
            synchronized (fVar) {
                fVar.f3253a.forEach(new E(19));
                fVar.d++;
            }
            this.mHandler.removeMessages(42);
            updateRecordingTime();
            o02.onResume();
            this.mRecordRuntimeInfo.f15797a = false;
        } catch (IllegalStateException e) {
            Log.e(this.TAG, "failed to resume media recorder", e);
            H0.f fVar2 = this.mMultiRecorderManager;
            synchronized (fVar2) {
                Log.v("MultiRecorderManager", "releaseRecorder");
                fVar2.e = false;
                fVar2.f3253a.forEach(new A.C(15));
                o02.Ye();
            }
        }
        if (!getZoomGroupForTrack().equals(this.mZoomPair)) {
            trackDualVideoCommonAttr();
            this.mZoomPair = getZoomGroupForTrack();
        }
        boolean zF = getRenderManager().get().f();
        if (this.mHasMiniComposeType != zF) {
            this.mHasMiniComposeType = zF;
            trackUnSupportChooseDualVideo();
        }
    }

    private void trackDualVideoCommonAttr() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_front_back";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(getZoomGroupForTrack(), "attr_device_type");
        iVar.d();
    }

    private void trackOnVideoStart() {
        this.mZoomPair = getZoomGroupForTrack();
        trackGeneralInfo(false, this.mUserRecordSetting.f15719w, false, 0, Boolean.valueOf(this.m3ALocked));
        if (hasRemoteCamera()) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_remote_online";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(TtmlNode.START, "attr_rol_recording");
            iVar.c(this.mZoomPair, "attr_device_type");
            iVar.d();
        }
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, V3.f1
    public /* bridge */ /* synthetic */ boolean getAutoHDRTargetState() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexSrgbDpyP3ColorSpaceDescription();
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ c1.o getModuleDeviceParam() {
        return null;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, V3.f1
    public /* bridge */ /* synthetic */ boolean getNormalHDRTargetState() {
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.VideoBase
    public String getTag() {
        return "DualVideoRecordModule";
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    public boolean isRecordingTooShort() {
        return SystemClock.uptimeMillis() - this.mRecordRuntimeInfo.f15798c < 1000;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    public void onActionStop() {
        Log.d(this.TAG, "onActionStop: ", new Object[0]);
        if (this.mAsyncStartingRecorder) {
            Log.d(this.TAG, "onActionStop: abort start recorder", new Object[0]);
            disposeStartRecorderDisposable();
        }
        super.onActionStop();
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule
    public void onActive() {
        super.onActive();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        notifyRemoteDeviceLayoutType();
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, s3.InterfaceC3313i
    @JacocoForceIgnore
    public boolean onBackPressed() {
        int i10 = 1;
        if (!this.mCameraManager.i0()) {
            return false;
        }
        if (this.mModuleStateMgr.isPaused() || this.mCallback.isActivityPaused()) {
            return true;
        }
        if (this.mMultiRecorderManager.a()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.n0();
            if (c3593b.e.e3()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C3305a c3305a = (C3305a) this.mAppStateMgr;
                if (jCurrentTimeMillis - c3305a.f28146a > com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                    c3305a.f28146a = jCurrentTimeMillis;
                    LogU.i(this.TAG, "onBackPressed, press again to stop recording");
                    c1.impl().ifPresent(new M(i10));
                } else {
                    stopVideoRecording(false);
                }
                return true;
            }
        }
        if (!this.mMultiRecorderManager.a()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
        }
        return super.onBackPressed();
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public boolean onCameraPickerClicked(View view) {
        handleBackStack();
        boolean z4 = false;
        Log.d(this.TAG, "onCameraPickerClicked: ", new Object[0]);
        if (getRenderManager().isPresent()) {
            X x2 = getRenderManager().get();
            x2.getClass();
            Log.d("RenderManager", "switchTopBottom: ", new Object[0]);
            C0929v c0929v = x2.b;
            if (c0929v != null) {
                Log.d("CameraItemManager", "switchTopBottom ", new Object[0]);
                if (!c0929v.f()) {
                    ArrayList<InterfaceC0915g> arrayList = c0929v.f4617a;
                    boolean zAnyMatch = arrayList.stream().anyMatch(new D0(2));
                    for (InterfaceC0915g interfaceC0915g : arrayList) {
                        if (interfaceC0915g.isVisible()) {
                            int iOrdinal = interfaceC0915g.q().ordinal();
                            H h10 = c0929v.b;
                            switch (iOrdinal) {
                                case 1:
                                    interfaceC0915g.e(A.FULL, h10, false);
                                    break;
                                case 2:
                                    interfaceC0915g.e(A.UP_FULL, h10, false);
                                    break;
                                case 3:
                                    interfaceC0915g.e(A.DOWN_FULL, h10, false);
                                    break;
                                case 4:
                                    interfaceC0915g.e(A.DOWN, h10, false);
                                    break;
                                case 5:
                                    interfaceC0915g.e(A.UP, h10, false);
                                    break;
                                case 6:
                                    interfaceC0915g.e(A.MINI, h10, false);
                                    break;
                            }
                            if (!zAnyMatch) {
                                M0.h selectedIndex = interfaceC0915g.getSelectedIndex();
                                M0.h hVar = M0.h.b;
                                M0.h hVar2 = M0.h.f5078c;
                                if (selectedIndex == hVar) {
                                    interfaceC0915g.d(hVar2, false);
                                } else if (interfaceC0915g.getSelectedIndex() == hVar2) {
                                    interfaceC0915g.d(hVar, false);
                                }
                            }
                        }
                    }
                    z4 = true;
                }
                v.g().b.a().forEach(new H0(x2, 5));
            }
            if (z4) {
                N0.h hVarA = N0.h.d.a();
                if (hVarA != null) {
                    hVarA.b = !hVarA.b;
                }
                C1439d.f().p();
                if (C0628t2.f402f.d) {
                    InterfaceC1064d.impl().ifPresent(new C1528o(9));
                }
                if (this.mMultiRecorderManager.b()) {
                    trackDualVideoCommonClick("value_pause_switch");
                } else {
                    trackDualVideoCommonClick("value_idle_switch");
                }
            }
        }
        if (this.mCameraManager.I0() != null) {
            this.mCameraManager.I0().B0();
            this.mCameraManager.I0().I0(7);
        }
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, V3.f1
    public /* bridge */ /* synthetic */ void onExtraMenuVisibilityChange(boolean z4) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    public void onPauseButtonClick() {
        handleBackStack();
        Log.d(this.TAG, "onPauseButtonClick: isRecordingPaused=" + this.mMultiRecorderManager.b() + " isRecording=" + this.mMultiRecorderManager.a(), new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.mMultiRecorderManager.a() || jCurrentTimeMillis - this.mPauseClickTime < 500) {
            return;
        }
        this.mPauseClickTime = jCurrentTimeMillis;
        O0 o0A = O0.a();
        if (this.mMultiRecorderManager.b()) {
            resumeVideoRecording(o0A);
            G4.a.a("attr_life_state", "click", "video_resume_recording");
        } else {
            pauseVideoRecording();
            G4.a.a("attr_life_state", "click", "video_pause_recording");
            o0A.onPause();
        }
        Log.d(this.TAG, "onPauseButtonClick", new Object[0]);
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        super.onReviewCancelClicked();
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        Log.d(this.TAG, "onShutterButtonClick", new Object[0]);
        if (isIgnoreTouchEvent()) {
            Log.w(this.TAG, "onShutterButtonClick: ignore touch event", new Object[0]);
            return false;
        }
        if (isRecording()) {
            if (getRenderManager().isPresent()) {
                C0929v c0929v = getRenderManager().get().b;
                if (c0929v == null ? false : c0929v.f()) {
                    return false;
                }
            }
            stopVideoRecording(false);
            return true;
        }
        if (!this.mMainFrameIsAvailable || !checkCallingState() || !platformAllowed()) {
            return true;
        }
        startVideoRecording();
        return true;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void releaseRemote() {
        if (!M0.f.f().f5072a.stream().anyMatch(new L0.K(2)) || this.mModuleStateMgr.isPaused()) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void reselectCamera() {
        this.mKeepRecorderWhenSwitching = true;
        InterfaceC1087o0.impl().ifPresent(new C1615j(4));
        showOrHideBottom(false);
        showModeSwitchLayout(false);
        trackDualVideoCommonClick("value_reselect");
        switchToGridWindow(-1);
    }

    @Override // com.android.camera.module.VideoBase, com.android.camera.module.BaseModule, com.android.camera.module.J
    public boolean shouldReleaseLater() {
        return this.mAsyncStartingRecorder || super.shouldReleaseLater();
    }

    @Override // com.android.camera.module.VideoBase
    public void startVideoRecording() {
        super.startVideoRecording();
        if (C.q()) {
            O0.impl().ifPresent(new P0(29));
            return;
        }
        enableCameraControls(false);
        this.mSoundStartTime = System.currentTimeMillis();
        playCameraSound(2);
        H0.f fVar = this.mMultiRecorderManager;
        c cVar = new c();
        synchronized (fVar) {
            fVar.f3255f = cVar;
        }
        C1540c.b();
        lockScreenOrientation(true);
        O0.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.top.P0(this, 5));
        this.mCallback.U7();
        configRecordingAudio();
        this.mRecorderBusy = true;
        disposeStartRecorderDisposable();
        this.mAsyncStartingRecorder = true;
        Completable completableSubscribeOn = Completable.fromAction(new c2.i(this, 2)).subscribeOn(Schedulers.io());
        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
        this.mStartRecorderDisposable = completableSubscribeOn.observeOn(scheduler).doOnDispose(new C1424a(this, 2)).unsubscribeOn(scheduler).subscribe(new Action() { // from class: com.xiaomi.microfilm.dualcam.mode.r
            @Override // io.reactivex.functions.Action
            public final void run() throws Exception {
                this.f18764a.lambda$startVideoRecording$8();
            }
        }, new Lc.a(this, 6));
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase
    public boolean stopVideoRecording(boolean z4) {
        this.mAsyncStartingRecorder = false;
        if (z4 || !isRecordingTooShort()) {
            return super.stopVideoRecording(z4);
        }
        Log.d(this.TAG, "stopVideoRecording: recording too short", new Object[0]);
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public void switchRenderRemoteItem() {
        Log.d(this.TAG, "switchRemoteCamera", new Object[0]);
        v.g().j();
        getRenderManager().ifPresent(new Zc.c(21));
        getRenderManager().ifPresent(new C1638v(1));
        updateRemoteCameraUi();
        if (isRecording()) {
            return;
        }
        switchToGridWindow(2);
    }

    public void takeVideoSnapShot() {
        Log.d(this.TAG, "takeVideoSnapShot", new Object[0]);
        if (System.currentTimeMillis() - this.mLastSnapTime < 200) {
            return;
        }
        this.mLastSnapTime = System.currentTimeMillis();
        if (getRenderManager().isPresent()) {
            Location locationC = q3.b.j().f27599a.c();
            X x2 = getRenderManager().get();
            b bVar = new b(locationC);
            int orientation = this.mCallback.getOrientation();
            CaptureResult captureResultA = this.mCameraManager.r().A();
            AtomicBoolean atomicBoolean = x2.f4544r;
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                x2.f4530a = bVar;
                x2.f4535i = captureResultA;
                C0932y c0932y = x2.f4532f;
                c0932y.getClass();
                boolean z4 = C2797b.f22983a;
                c0932y.f4624a = System.currentTimeMillis();
                c0932y.b = 75;
                if (orientation == -1) {
                    x2.f4545s = 0;
                } else {
                    x2.f4545s = orientation;
                }
                x2.f4546t++;
            }
        } else {
            C3090f c3090fCf = this.mCallback.Cf();
            De.a aVar = De.a.f1930c;
            int i10 = ((C3305a) this.mAppStateMgr).f28147c;
            c3090fCf.y(aVar);
        }
        triggerSnapShotInVideo();
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.VideoBase
    public void updateRecordingTime() {
        long jUptimeMillis;
        super.updateRecordingTime();
        if (this.mMultiRecorderManager.a()) {
            H0.f fVar = this.mMultiRecorderManager;
            synchronized (fVar) {
                H0.a aVar = fVar.f3253a.get(0);
                if (aVar.f3244j) {
                    jUptimeMillis = aVar.f3245k;
                } else {
                    jUptimeMillis = (SystemClock.uptimeMillis() + aVar.f3245k) - aVar.f3246l;
                }
            }
            this.mVideoRecordTime = jUptimeMillis / 1000;
            c1.impl().ifPresent(new C1533u(Ti.b.e(jUptimeMillis), 2));
            this.mHandler.sendEmptyMessageDelayed(42, !this.mMultiRecorderManager.b() ? 1000 - (jUptimeMillis % 1000) : 500L);
        }
    }

    public void updateReselectButton() {
        e1.impl().ifPresent(new com.android.camera.features.mode.capture.i(18));
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase, com.android.camera.module.VideoBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
