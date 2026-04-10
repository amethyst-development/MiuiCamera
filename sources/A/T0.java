package A;

import C3.C0787o;
import I2.C0885b;
import L0.C0929v;
import L0.InterfaceC0915g;
import V3.InterfaceC1088p;
import androidx.fragment.app.FragmentActivity;
import b1.InterfaceC1337a;
import com.android.camera.Camera;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.subtitle.FragmentSubtitle;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoBase;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.top.C1618k0;
import com.android.camera2.compat.theme.custom.mm.top.C1624n0;
import com.android.camera2.compat.theme.custom.mm.top.C1633s0;
import com.android.camera2.compat.theme.custom.mm.top.TopAlertImp;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import f0.C2311m;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import na.C3028d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f153a;
    public final /* synthetic */ Object b;

    public /* synthetic */ T0(Object obj, int i10) {
        this.f153a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig.Ac(com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig, c1.l):void */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bd  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        boolean z4;
        switch (this.f153a) {
            case 0:
                ((V3.D0) obj).Y(((Camera) this.b).f12109d1);
                break;
            case 1:
                V3.c1 c1Var = (V3.c1) obj;
                if (((FragmentSubtitle) this.b).isLandScape()) {
                    c1Var.setAlertAnim(false);
                }
                c1Var.alertSubtitleHint(8, C3028d.pref_video_subtitle);
                break;
            case 2:
                C0787o c0787o = (C0787o) this.b;
                c0787o.getClass();
                ((V3.c1) obj).alertVideoLowBatteryHint(0);
                c0787o.f1550h = false;
                c0787o.f1551i = false;
                break;
            case 3:
                V3.c1 c1Var2 = (V3.c1) obj;
                c1Var2.updateHistogramStatsData(((C3.M) this.b).f1379i);
                c1Var2.refreshHistogramStatsView();
                break;
            case 4:
                V3.B b = (V3.B) obj;
                C3.k0 k0Var = (C3.k0) this.b;
                k0Var.getClass();
                b0.W w5 = (b0.W) Z.a.a().v(b0.W.class);
                boolean z7 = false;
                if (k0Var.f1513l) {
                    Objects.requireNonNull(w5);
                    z4 = w5.h(((CaptureModule) k0Var.f1067a).getModuleIndex());
                }
                if (z4 || (!k0Var.f1508g && k0Var.f1515n)) {
                    z7 = true;
                }
                b.v1(8, z7);
                if (k0Var.f1509h) {
                    if (z4) {
                        com.android.camera.data.data.j.q0(((CaptureModule) k0Var.f1067a).getModuleIndex(), SessionDescription.SUPPORTED_SDP_VERSION);
                    }
                    V3.e1.impl().ifPresent(new E(16));
                    ((CaptureModule) k0Var.f1067a).updateFlashPreference();
                }
                break;
            case 5:
                FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) this.b;
                fragmentPolaroidReview.Zc(true);
                ((FragmentActivity) obj).runOnUiThread(new RunnableC0532a0(fragmentPolaroidReview, 6));
                break;
            case 6:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                C0929v c0929v = (C0929v) this.b;
                c0929v.getClass();
                Q0.e eVar = (Q0.e) interfaceC0915g.t();
                com.android.camera.data.data.v.g().getClass();
                M0.g gVar = M0.g.SUB_SOURCE;
                M0.g gVar2 = M0.g.MAIN_SOURCE;
                M0.g gVar3 = M0.g.REMOTE_SOURCE;
                int iA = M0.f.f().a(interfaceC0915g.o());
                ConcurrentHashMap<M0.g, Integer> concurrentHashMapH = com.android.camera.data.data.v.g().h();
                if (iA == 1000) {
                    eVar.d = c0929v.c(gVar3);
                } else if (concurrentHashMapH.size() != 1) {
                    int iIntValue = concurrentHashMapH.get(gVar2).intValue();
                    int iIntValue2 = concurrentHashMapH.get(gVar).intValue();
                    StringBuilder sbB = C0589l2.b(iA, iIntValue, "changeTexture: ", " main: ", " sub ");
                    sbB.append(iIntValue2);
                    Log.d("CameraItemManager", sbB.toString(), new Object[0]);
                    if (iA == iIntValue) {
                        eVar.d = c0929v.c(gVar2);
                    } else if (iA != iIntValue2) {
                        eVar.d = c0929v.c(gVar3);
                    } else {
                        eVar.d = c0929v.c(gVar);
                    }
                } else {
                    eVar.d = c0929v.c(gVar2);
                }
                break;
            case 7:
                FragmentDollyZoomProcess.Zc((FragmentDollyZoomProcess) this.b, (InterfaceC1088p) obj);
                break;
            case 8:
                ((O1.l) this.b).invoke(obj);
                break;
            case 9:
                ((C0885b) this.b).invoke(obj);
                break;
            case 10:
                ((O1.l) this.b).invoke(obj);
                break;
            case 11:
                ((V3.c1) obj).updateRecordingTime(LongExposureModule.this.mRecordingTime);
                break;
            case 12:
                ((VideoBase) this.b).lambda$exitSavePowerMode$5((InterfaceC1337a) obj);
                break;
            case 13:
                ((FragmentManualWorkspace) this.b).lambda$onViewCreatedAndJumpOut$5((b0.T) obj);
                break;
            case 14:
                ((TopAlertImp) this.b).lambda$hideAlert$5((FragmentTopAlert) obj);
                break;
            case 15:
                TopBarUtils.lambda$getCarPanningItemBuilder$46((C2311m) this.b, (V3.B) obj);
                break;
            case 16:
                ((C1618k0) this.b).invoke(obj);
                break;
            case 17:
                ((C1624n0) this.b).invoke(obj);
                break;
            case 18:
                ((C1633s0) this.b).invoke(obj);
                break;
            case 19:
                ((O1.l) this.b).invoke(obj);
                break;
            case 20:
                ((O1.l) this.b).invoke(obj);
                break;
            case 21:
                ((com.android.camera2.compat.theme.custom.mm.top.V0) this.b).invoke(obj);
                break;
            case 22:
                ((com.android.camera2.compat.theme.custom.mm.top.V0) this.b).invoke(obj);
                break;
            case 23:
                ((O1.l) this.b).invoke(obj);
                break;
            case 24:
                ((O1.l) this.b).invoke(obj);
                break;
            case 25:
                ((com.android.camera2.compat.theme.custom.mm.top.editor.c) this.b).invoke(obj);
                break;
            case 26:
                ((FragmentExtraTopConfig) this.b).lambda$onFoldStateChange$9((c1.l) obj);
                break;
            case 27:
                ((DualVideoModuleBase) this.b).lambda$setOrientationParameter$1((L0.X) obj);
                break;
            case 28:
                ((MiLiveModule) this.b).lambda$startVideoRecording$1((FragmentActivity) obj);
                break;
            default:
                V3.B b4 = (V3.B) obj;
                MiLiveMasterModule.a aVar = (MiLiveMasterModule.a) this.b;
                aVar.getClass();
                if (com.android.camera.data.data.j.I()) {
                    MiLiveMasterModule.this.mLiveMasterProcessing.setEspDisplay(true);
                    b4.i7(181);
                }
                break;
        }
    }
}
