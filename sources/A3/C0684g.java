package A3;

import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import V3.InterfaceC1078k;
import V3.InterfaceC1086o;
import V3.InterfaceC1098u0;
import android.media.ImageReader;
import android.os.SystemClock;
import b0.C1293d0;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import f6.InterfaceC2342g;
import java.util.function.Consumer;
import okio.Utf8;

/* JADX INFO: renamed from: A3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0684g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f689a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.A.accept(java.lang.Object):void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.Db():void, A3.Q0.Gc(java.lang.String):void, A3.Q0.Hf(int):void, A3.Q0.U9():void, A3.Q0.Z6():void, A3.Q0.k2(com.xiaomi.microfilm.vlog.vv.VVItem, boolean, boolean):void, A3.Q0.m(int, int):void, A3.Q0.m2(com.xiaomi.microfilm.vlogpro.vp.VPItem, boolean, boolean):void, A3.Q0.mc(android.view.MotionEvent, float):boolean, A3.Q0.qe(java.lang.String):void, A3.Q0.yg(int, boolean):void, J.i.i():boolean, L0.X.i():void, M5.g.L2(boolean, boolean, android.view.KeyEvent, java.lang.String, float, boolean):void, com.android.camera.features.mode.street.ui.BaseFragmentEquipStreet.onClick(android.view.View):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.B7(android.view.View):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.L6(boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess.ie(boolean):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getMenuIndicatorItemBuilder$60(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMenuIndicatorItemBuilder$lambda$242(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.pauseVideoRecording2():void] */
    public /* synthetic */ C0684g(int i10) {
        this.f689a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 1;
        switch (this.f689a) {
            case 0:
                ((V3.c1) obj).alertFaceDetect(false, -1);
                break;
            case 1:
                ((V3.e1) obj).updateConfigItem(206);
                break;
            case 2:
                ((InterfaceC1078k) obj).ch();
                break;
            case 3:
                ((V3.o1) obj).hide();
                break;
            case 4:
                ((V3.B) obj).fc("g", 246);
                break;
            case 5:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (j10 instanceof LongExposureModule) {
                    boolean z4 = !Z.a.f().g("pref_camera_tripod_key", true);
                    LogU.i("ConfigChangeImpl", "configTripodMode: isTripodUiEnable = " + z4);
                    Z.a.f().m("pref_camera_tripod_key", z4);
                    InterfaceC1066e.impl().ifPresent(new C0693i0(j10, i10));
                    InterfaceC1086o.impl().ifPresent(new C0734v0(Z.a.f().g("pref_camera_tripod_key", true), 0));
                }
                break;
            case 6:
                V3.c1 c1Var = (V3.c1) obj;
                C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
                String str = null;
                if (c1293d0 != null) {
                    String str2 = c1293d0.f11272c;
                    c1293d0.f11272c = null;
                    str = str2;
                }
                if (str == null) {
                    c1Var.alertRecommendDescTip("200m_pixel_mode_capture_desc", 0, R.string.g49);
                } else {
                    c1Var.alertRecommendDescTip("200m_pixel_mode_capture_desc", 0, str);
                }
                break;
            case 7:
                ((InterfaceC1065d0) obj).U3(7, 16777214, 2);
                break;
            case 8:
                ((V3.e1) obj).updateConfigItem(163);
                break;
            case 9:
                ((com.android.camera.module.J) obj).onSharedPreferenceChanged();
                break;
            case 10:
                ((V3.e1) obj).updateConfigItem(150);
                break;
            case 11:
                ((InterfaceC1065d0) obj).U3(8, Utf8.REPLACEMENT_CODE_POINT, 2);
                break;
            case 12:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 13:
                ((V3.n1) obj).a4(com.android.camera.data.data.j.v(), true);
                break;
            case 14:
                V3.e1 e1Var = (V3.e1) obj;
                if (e1Var.isExtraMenuShowing()) {
                    e1Var.hideExtraMenu();
                }
                break;
            case 15:
                ((V3.A0) obj).s0(false);
                break;
            case 16:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.M8(6, 16)) {
                    o3.o oVar = new o3.o();
                    oVar.c(6, 1, 20);
                    oVar.f27103c = new o3.x();
                    interfaceC1065d0.Bd(oVar);
                }
                break;
            case 17:
                ((W3.a) obj).W1();
                break;
            case 18:
                H0.a aVar = (H0.a) obj;
                aVar.getClass();
                Log.d("MiRecorder", "pause: ", new Object[0]);
                if (aVar.f3243i) {
                    aVar.b.pause();
                    aVar.f3244j = true;
                    aVar.f3245k = (SystemClock.uptimeMillis() - aVar.f3246l) + aVar.f3245k;
                }
                break;
            case 19:
                ((InterfaceC1058a) obj).i9(true);
                break;
            case 20:
                ((ImageReader) obj).close();
                break;
            case 21:
                ((L0.Y) obj).g();
                break;
            case 22:
                ((InterfaceC1098u0) obj).C4(3);
                break;
            case 23:
                ((MiLiveMasterModule) ((BaseModule) obj)).trackLiveVideoParams("share", "preview_page");
                break;
            case 24:
                int i11 = FragmentBottomAction.f13776r0;
                ((V3.j1) obj).H0(4);
                break;
            case 25:
                int i12 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).i7(PsExtractor.VIDEO_STREAM_MASK);
                break;
            case 26:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                int i13 = FragmentBottomAction.f13776r0;
                o3.o oVar2 = new o3.o();
                oVar2.c(1, interfaceC1065d02.y5(2) + interfaceC1065d02.y5(1), 24);
                oVar2.f27103c = new o3.x();
                oVar2.e = true;
                interfaceC1065d02.Bd(oVar2);
                break;
            case 27:
                InterfaceC1065d0 interfaceC1065d03 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d03.Wb(13, 255)) {
                    interfaceC1065d03.U3(13, 255, 1);
                }
                break;
            case 28:
                ((V3.E) obj).onSaveClicked();
                break;
            default:
                ((a4.c) obj).X(4);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L0.X.b(f6.g, android.util.Size):boolean] */
    public /* synthetic */ C0684g(InterfaceC2342g interfaceC2342g) {
        this.f689a = 21;
    }
}
