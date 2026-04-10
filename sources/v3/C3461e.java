package v3;

import A.RunnableC0532a0;
import A3.C0721q1;
import P5.AbstractC0984a;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1088p;
import V3.O0;
import V3.U;
import V3.a1;
import V3.c1;
import android.os.SystemClock;
import android.view.View;
import b0.A0;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import g1.C2621b;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Optional;
import s3.C3305a;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: renamed from: v3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3461e implements InterfaceC1088p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Camera2Module> f28950a;
    public long b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f28951c = -1;
    public boolean d;
    public boolean e;

    public C3461e(Camera2Module camera2Module) {
        this.f28950a = new WeakReference<>(camera2Module);
    }

    public final void m() {
        Camera2Module camera2Module = this.f28950a.get();
        if (camera2Module == null || camera2Module.getImageModuleState().f28960z <= 0) {
            return;
        }
        Log.d("ImageActionImpl", "onShutterButtonLongClickCancel: notify cancel", new Object[0]);
        camera2Module.mCaptureButtonStatus.c(camera2Module.getImageModuleState().f28960z);
        if (camera2Module.mCaptureButtonStatus.b() != 1) {
            Log.d("ImageActionImpl", "onShutterButtonLongClickCancel: button status focusing", new Object[0]);
            return;
        }
        Log.d("ImageActionImpl", "onShutterButtonLongClickCancel: reset button status", new Object[0]);
        camera2Module.getImageModuleState().f28960z = 0L;
        camera2Module.mCaptureButtonStatus = null;
        camera2Module.getCameraManager().r().x0(null);
    }

    public final boolean n() {
        Camera2Module camera2Module = this.f28950a.get();
        if (camera2Module == null) {
            return false;
        }
        this.d = false;
        if (camera2Module.getImageModuleState().f28960z > 0) {
            Log.d("ImageActionImpl", "onShutterButtonLongClick notifyCancel", new Object[0]);
            camera2Module.mCaptureButtonStatus.c(camera2Module.getImageModuleState().f28960z);
            if (camera2Module.mCaptureButtonStatus.b() == 1) {
                Log.d("ImageActionImpl", "onShutterButtonLongClick: reset button status", new Object[0]);
                camera2Module.getImageModuleState().f28960z = 0L;
                camera2Module.mCaptureButtonStatus = null;
                camera2Module.getCameraManager().r().x0(null);
                this.d = true;
            } else {
                Log.d("ImageActionImpl", "onShutterButtonLongClick: button status focusing", new Object[0]);
            }
        } else {
            Log.d("ImageActionImpl", "onShutterButtonLongClick: not down capture", new Object[0]);
            if (Z3.a.b()) {
                Log.d("ImageActionImpl", "onShutterButtonLongClick: doing action", new Object[0]);
                return true;
            }
        }
        return false;
    }

    @Override // V3.InterfaceC1088p
    public void onReviewCancelClicked() {
        Camera2Module camera2Module = this.f28950a.get();
        if (camera2Module == null) {
            return;
        }
        camera2Module.mKeepCoverView = false;
        if (((C3305a) camera2Module.getAppStateMgr()).a()) {
            camera2Module.hidePostCaptureAlert();
        } else {
            camera2Module.getActivityOpt().ifPresent(new C2621b(11));
        }
    }

    @Override // V3.InterfaceC1088p
    public void onReviewDoneClicked() {
        Bg.l.u(Schedulers.io(), new RunnableC0532a0(this, 29));
    }

    @Override // V3.InterfaceC1088p
    public final void onShutterButtonCancel(boolean z4) {
        Camera2Module camera2Module = this.f28950a.get();
        if (camera2Module != null && camera2Module.getImageModuleState().f28960z > 0) {
            if (z4) {
                Log.d("ImageActionImpl", "onShutterButtonCancel: notify up", new Object[0]);
                camera2Module.mCaptureButtonStatus.d(camera2Module.getImageModuleState().f28960z);
            } else {
                Log.d("ImageActionImpl", "onShutterButtonCancel: notify cancel", new Object[0]);
                camera2Module.mCaptureButtonStatus.c(camera2Module.getImageModuleState().f28960z);
            }
            if (camera2Module.mCaptureButtonStatus.b() != 1) {
                Log.d("ImageActionImpl", "onShutterButtonCancel: button status focusing", new Object[0]);
                return;
            }
            Log.d("ImageActionImpl", "onShutterButtonCancel: reset button status", new Object[0]);
            camera2Module.getImageModuleState().f28960z = 0L;
            camera2Module.mCaptureButtonStatus = null;
            camera2Module.getCameraManager().r().x0(null);
        }
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonClick(int i10) {
        InterfaceC3314j cameraManager;
        AbstractC0984a abstractC0984aR;
        Camera2Module camera2Module = this.f28950a.get();
        if (camera2Module == null || (abstractC0984aR = (cameraManager = camera2Module.getCameraManager()).r()) == null) {
            return false;
        }
        StringBuilder sbG = Mf.f.g(i10, "onShutterButtonClick trigger mode ", " downTime: ");
        sbG.append(camera2Module.getImageModuleState().f28960z);
        Log.w("ImageActionImpl", sbG.toString(), new Object[0]);
        if (i10 != 140 && camera2Module.getImageModuleState().f28960z > 0) {
            Log.w("ImageActionImpl", "onShutterButtonClick: notify up", new Object[0]);
            camera2Module.mCaptureButtonStatus.d(camera2Module.getImageModuleState().f28960z);
            if (camera2Module.mCaptureButtonStatus.b() == 1) {
                Log.d("ImageActionImpl", "onShutterButtonClick: reset button status", new Object[0]);
                camera2Module.getImageModuleState().f28960z = 0L;
                camera2Module.mCaptureButtonStatus = null;
                abstractC0984aR.x0(null);
            } else {
                Log.d("ImageActionImpl", "onShutterButtonClick: button status focusing", new Object[0]);
            }
            return false;
        }
        if (i10 == 100) {
            camera2Module.getActivityOpt().ifPresent(new V1.x(16));
        } else if (i10 == 110) {
            camera2Module.getActivityOpt().ifPresent(new V1.x(16));
            c1.impl().ifPresent(new d3.i(10));
        }
        Optional<a1> optionalImpl = a1.impl();
        if (!optionalImpl.isPresent()) {
            return false;
        }
        boolean zCheckShutterCondition = camera2Module.checkShutterCondition();
        if (!s4.i.s(camera2Module.getModuleIndex()) && ((A0) Z.a.a().v(A0.class)).m(camera2Module.getModuleIndex()) && zCheckShutterCondition) {
            O0.impl().ifPresent(new Qc.c(23));
        }
        if (optionalImpl.get().Z9(i10)) {
            U.impl().ifPresent(new C0721q1(i10, 1));
            return false;
        }
        if (!zCheckShutterCondition) {
            return false;
        }
        if (C0998h.c1(cameraManager.getCapabilities()) && ((camera2Module.getNightManager().f29081m || com.android.camera.data.data.v.S()) && (cameraManager.D() == 3 || abstractC0984aR.N(true)))) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.J3()) {
                Log.w("ImageActionImpl", "startNormalCapture : Capture in progress, block night shot", new Object[0]);
                return false;
            }
        }
        if (abstractC0984aR.W() && abstractC0984aR.w() > 0) {
            Log.d("ImageActionImpl", "Block flash shot MiCamera2ShotQueueSize:" + abstractC0984aR.w(), new Object[0]);
            return false;
        }
        abstractC0984aR.s().f6767y2 = SystemClock.elapsedRealtimeNanos();
        camera2Module.getModuleState().q(i10);
        Locale locale = Locale.ENGLISH;
        LogU.i("ImageActionImpl", "onShutterButtonClick " + camera2Module.getCameraManager().D());
        L3.l lVarG = L3.l.g();
        String[] strArr = {"algo_prepare_capture", "shot_prepare_capture", "shot_2_shot", "shot_2_gallery", "shot_create_thumbnail", "shot_on_shutter"};
        lVarG.getClass();
        for (int i11 = 0; i11 < 6; i11++) {
            String str = strArr[i11];
            if (str != null) {
                lVarG.m(str);
            }
        }
        L3.l.g().n(L3.a.f4702s0);
        cameraManager.I0().K0();
        cameraManager.I0().E0(2);
        if (cameraManager.I0().G0()) {
            camera2Module.getUserEventMgr().enableCameraControls(false);
        }
        L3.l lVarG2 = L3.l.g();
        String[] strArr2 = {"algo_capture_total_" + camera2Module.getImageModuleState().f28959y, "shot_2_view_" + camera2Module.getImageModuleState().f28959y};
        lVarG2.getClass();
        for (int i12 = 0; i12 < 2; i12++) {
            String str2 = strArr2[i12];
            if (str2 != null) {
                lVarG2.m(str2);
            }
        }
        return true;
    }

    @Override // V3.InterfaceC1088p
    public boolean onShutterButtonLongClick() {
        Camera2Module camera2Module = this.f28950a.get();
        if (camera2Module != null && !n()) {
            if (camera2Module.getCameraManager().k() != 0 && camera2Module.shouldCheckSatFallbackState()) {
                Log.d("ImageActionImpl", "onShutterButtonLongClick: sat fallback", new Object[0]);
                return false;
            }
            if (camera2Module.getModuleIndex() == 163) {
                return true;
            }
            camera2Module.getModuleCallback().U7();
        }
        return false;
    }

    @Override // V3.InterfaceC1088p
    public void onShutterButtonLongClickCancel(boolean z4) {
        if (this.f28950a.get() != null) {
            m();
            if (z4) {
                onShutterButtonClick(10);
            }
        }
    }

    @Override // V3.InterfaceC1088p
    public final void onThumbnailClicked(View view) {
        Camera2Module camera2Module = this.f28950a.get();
        if (camera2Module == null) {
            Log.d("ImageActionImpl", "onThumbnailClicked: module is null", new Object[0]);
        } else {
            camera2Module.onThumbnailClicked();
        }
    }

    @Override // V3.InterfaceC1088p
    public final void onTouchDownEvent() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.v("ImageActionImpl", "quickshot | snap click -> click at " + jCurrentTimeMillis);
        long j10 = this.b;
        if (j10 != -1) {
            this.f28951c = jCurrentTimeMillis - j10;
        }
        this.b = jCurrentTimeMillis;
        Log.d("ImageActionImpl", V1.A.c(this.f28951c, "quickshot | click event -> clickTimeInterval: "), new Object[0]);
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(InterfaceC1088p.class, this);
    }

    public final boolean s() {
        long j10 = this.f28951c;
        return j10 >= 0 && j10 <= 500;
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(InterfaceC1088p.class, this);
    }
}
