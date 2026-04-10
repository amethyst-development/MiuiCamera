package A3;

import A.C0540b3;
import A.RunnableC0578j1;
import La.c;
import O1.C0967a;
import P5.AbstractC0984a;
import S3.g;
import V3.InterfaceC1094s0;
import V3.InterfaceC1097u;
import V3.InterfaceC1098u0;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import b0.C1293d0;
import b0.C1302i;
import b0.C1303i0;
import b0.C1305j0;
import b0.C1309l0;
import com.android.camera.Camera;
import com.android.camera.features.mode.street.ui.FragmentStreetWorkspace;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterClient;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.milive.ui.FragmentLiveMasterProcess;
import f0.C2311m;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import s0.C3290b;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f440a;
    public final /* synthetic */ Object b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f440a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InterfaceC3314j cameraManager;
        switch (this.f440a) {
            case 0:
                ((W3.b) obj).la(((b0.D0) this.b).f11195k);
                return;
            case 1:
                b0.U0 u02 = (b0.U0) this.b;
                u02.getClass();
                ((InterfaceC1094s0) obj).showOrHideExtra(u02, O9.f.pref_camera_whitebalance_title_abbr, true);
                return;
            case 2:
                ((V3.e1) obj).hideExtraMenu();
                ((V3.c1) this.b).setRecordingTimeState(2);
                return;
            case 3:
                C1305j0 c1305j0 = (C1305j0) obj;
                F3.n nVar = (F3.n) this.b;
                nVar.getClass();
                if (c1305j0.b) {
                    int i10 = nVar.d;
                    if (!c1305j0.isSupportMode(i10) || ((Boolean) Z.a.i().t(C2311m.class).map(new C1303i0(i10, 0)).orElse(Boolean.FALSE)).booleanValue()) {
                        return;
                    }
                    Wb.g.g(((Float) Z.a.a().t(C1309l0.class).map(new A2.a(nVar, 1)).orElse(Float.valueOf(1.0f))).floatValue(), i10);
                    c1305j0.setComponentValue(i10, String.valueOf(-1.0f));
                    return;
                }
                return;
            case 4:
                H0.a aVar = (H0.a) obj;
                ((SparseArray) this.b).put(aVar.f3238a, aVar.f3239c);
                return;
            case 5:
                La.a aVar2 = (La.a) this.b;
                c.d dVar = (c.d) obj;
                if (aVar2.n() == dVar.b) {
                    synchronized (dVar) {
                        dVar.f4890c = aVar2.f4868l;
                        dVar.notifyAll();
                        break;
                    }
                    return;
                }
                return;
            case 6:
                FragmentStreetWorkspace.Mi((FragmentStreetWorkspace) this.b, (InterfaceC1098u0) obj);
                return;
            case 7:
                FragmentLiveBaseMusic fragmentLiveBaseMusic = (FragmentLiveBaseMusic) this.b;
                fragmentLiveBaseMusic.getClass();
                ((Rc.h) obj).cf(fragmentLiveBaseMusic);
                return;
            case 8:
                ((R3.m) this.b).f8156c.getClass();
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, O9.f.pref_camera_iso_title_abbr);
                return;
            case 9:
                V3.c1 c1Var = (V3.c1) obj;
                FragmentLiveMasterProcess fragmentLiveMasterProcess = (FragmentLiveMasterProcess) this.b;
                fragmentLiveMasterProcess.getClass();
                Optional<U> map = Rc.h.impl().map(new C0737w0(11));
                Boolean bool = Boolean.FALSE;
                boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
                boolean zBooleanValue2 = ((Boolean) g.a.f8386a.d(Rc.i.class).map(new C0737w0(0)).orElse(bool)).booleanValue();
                if (zBooleanValue || zBooleanValue2) {
                    c1Var.alertTopMasterMusicHint(8, false);
                    return;
                } else {
                    c1Var.alertTopMasterMusicHint(0, Z3.a.j() || fragmentLiveMasterProcess.d.isInWorkSpaceRecording());
                    return;
                }
            case 10:
                ((b0.r) this.b).invoke(obj);
                return;
            case 11:
                ((b0.r) this.b).invoke(obj);
                return;
            case 12:
                Uri uri = (Uri) this.b;
                Camera camera = (Camera) obj;
                camera.f12078C1.getClass();
                if (camera.f11991m || uri == null) {
                    Log.d("GalleryHelper", "gotoGalleryFromUri: camera = " + camera + ", uri = " + uri, new Object[0]);
                    return;
                }
                try {
                    Log.d("GalleryHelper", "gotoGalleryFromUri: thumbnail uri = " + uri, new Object[0]);
                    if (!camera.isInMultiWindowMode() && !C3290b.Z() && camera.Si().f18266i != null && (cameraManager = camera.Si().f18266i.getCameraManager()) != null) {
                        camera.f12082G1 = true;
                        Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0578j1(0, camera, cameraManager));
                    }
                    e0.q qVarF = Z.a.f();
                    N9.f.i(22, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
                    camera.startActivity(C0540b3.a(camera, null, uri, null, 0.0f));
                    camera.yh(M9.c.e);
                    if (camera.Si().f18266i != null) {
                        if (!camera.isInMultiWindowMode()) {
                            camera.Si().f18266i.getUserEventMgr().enableCameraControls(false);
                        }
                        G4.a.f("goto_gallery", null, null, "none");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    Log.d("GalleryHelper", A.W.d(e, "gotoGalleryFromUri: ex = "), new Object[0]);
                    return;
                }
            case 13:
                ImageView imageView = (ImageView) obj;
                Object tag = imageView.getTag();
                if ((tag instanceof r2.g) && ((r2.g) tag).f27820c == 169) {
                    return;
                }
                ((List) this.b).add(imageView);
                return;
            case 14:
                ((V3.c1) obj).alertSwitchTip("ultra_pixel", 0, ((C1293d0) this.b).f11271a);
                return;
            case 15:
                ((Camera2Module) this.b).lambda$showPostCaptureAlert$33((V3.P0) obj);
                return;
            case 16:
                ((SlowMotionModule) this.b).lambda$doLaterReleaseIfNeed$5((V3.S0) obj);
                return;
            case 17:
                ((O1.v) this.b).invoke(obj);
                return;
            case 18:
                ((FragmentFriendDisplay) this.b).lambda$initRemoteUI$3((V3.P0) obj);
                return;
            case 19:
                ((FragmentCinemasterClient) this.b).lambda$initView$0((InterfaceC1097u) obj);
                return;
            case 20:
                ((V3.e1) obj).onHdrClick((View) this.b);
                return;
            case 21:
                TopBarUtils.lambda$getCclockExtraItemBuilder$68((C1302i) this.b, (V3.c1) obj);
                return;
            case 22:
                TopBarUtils.lambda$getMotionCaptureBuilder$38((b0.L) this.b, (V3.B) obj);
                return;
            case 23:
                ((C0967a) this.b).invoke(obj);
                return;
            case 24:
                ((com.android.camera2.compat.theme.custom.mm.top.A0) this.b).invoke(obj);
                return;
            case 25:
                ((com.android.camera2.compat.theme.custom.mm.top.M0) this.b).invoke(obj);
                return;
            case 26:
                ((com.android.camera2.compat.theme.custom.mm.top.A0) this.b).invoke(obj);
                return;
            case 27:
                ((com.android.camera2.compat.theme.custom.mm.top.M0) this.b).invoke(obj);
                return;
            case 28:
                ((FragmentExtraTopConfig) this.b).lambda$showManualParameterResetDialog$4((V3.B) obj);
                return;
            default:
                ((DualVideoModuleBase) this.b).lambda$resetEvValue$25((AbstractC0984a) obj);
                return;
        }
    }
}
