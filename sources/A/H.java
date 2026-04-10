package A;

import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1082m;
import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.constant.CategoryType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.function.Consumer;
import kb.InterfaceC2845a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.G.accept(java.lang.Object):void, A.T3.accept(java.lang.Object):void, A.a0.run():void, A.h0.run():void, A3.q.accept(java.lang.Object):void, H1.e.onClick(android.view.View):void, K1.b.onClick(android.view.View):void, P.c.R5():void, Qc.e.a(int, android.view.View):void, com.android.camera.Camera.yj(com.android.camera.Camera, java.lang.Throwable):void, com.android.camera.features.mode.portrait.PortraitModule.lambda$onPictureTakenFinished$7():void, com.android.camera.features.mode.street.ui.FragmentStreet.ie(java.lang.String, boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.addExtraExclusionRequest(V3.d0, o3.o, boolean):void] */
    public /* synthetic */ H(int i10) {
        this.f42a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f42a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((InterfaceC1082m) obj).f1();
                break;
            case 1:
                ((com.android.camera.module.J) obj).setDeparted();
                break;
            case 2:
                ((V3.c1) obj).alertSlideSwitchLayout(true, 221);
                break;
            case 3:
                ((V3.c1) obj).alertSwitchTip("ai", 8, R.string.g9_);
                break;
            case 4:
                ((V3.j1) obj).H0(4);
                break;
            case 5:
                ((V3.e1) obj).updateConfigItem(189);
                break;
            case 6:
                ((V3.j1) obj).C6();
                break;
            case 7:
                ((V3.e1) obj).updateConfigItem(193);
                break;
            case 8:
                ((V3.B) obj).m2(null, false, false);
                break;
            case 9:
                ((InterfaceC2845a) obj).J2();
                break;
            case 10:
                V3.e1 e1Var = (V3.e1) obj;
                e1Var.updateConfigItem(214);
                e1Var.reverseExpandTopBar(true);
                break;
            case 11:
                ((V3.B) obj).i7(254);
                break;
            case 12:
                ((V3.B) obj).i7(146);
                break;
            case 13:
                ((InterfaceC1094s0) obj).refreshFragment(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, 0);
                break;
            case 14:
                ((y2.g) obj).mo27if();
                break;
            case 15:
                ((y2.g) obj).wg();
                break;
            case 16:
                ((InterfaceC1086o) obj).ib(36, false, false, new Object[0]);
                break;
            case 17:
                ((S3.j) obj).Sb();
                break;
            case 18:
                ((InterfaceC1064d) obj).h9(false);
                break;
            case 19:
                ((Me.t) obj).d();
                break;
            case 20:
                ((InterfaceC1058a) obj).i9(false);
                break;
            case 21:
                ((V3.B) obj).J5();
                break;
            case 22:
                ((V3.B) obj).V0();
                break;
            case 23:
                V3.j1 j1Var = (V3.j1) obj;
                if (j1Var.isShowing()) {
                    j1Var.refreshTopMenu();
                    j1Var.dismiss(2, 7);
                }
                break;
            case 24:
                ((Rc.i) obj).dismiss(2, 6);
                break;
            case 25:
                CloudFilterItem cloudFilterItem = (CloudFilterItem) obj;
                switch (cloudFilterItem.getModeType()) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                        if (cloudFilterItem.getCameraId() == CameraType.CAMERA_BACK_ID.getValue()) {
                            cloudFilterItem.setFilterId(Ec.a.k(10, cloudFilterItem.getFilterId()));
                        } else {
                            cloudFilterItem.setFilterId(Ec.a.k(2, cloudFilterItem.getFilterId()));
                        }
                        cloudFilterItem.setCategoryType(Integer.parseInt("7"));
                        break;
                    case 5:
                        if (cloudFilterItem.getCategoryType() != CategoryType.FILTER.getValue()) {
                            cloudFilterItem.setFilterId(Ec.a.k(17, cloudFilterItem.getFilterId()));
                            cloudFilterItem.setCategoryType(Integer.parseInt("17"));
                        } else {
                            cloudFilterItem.setFilterId(Ec.a.k(10, cloudFilterItem.getFilterId()));
                            cloudFilterItem.setCategoryType(Integer.parseInt("7"));
                        }
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        if (cloudFilterItem.getCategoryType() != CategoryType.CINEMATIC_LUT.getValue()) {
                            cloudFilterItem.setFilterId(Ec.a.k(7, cloudFilterItem.getFilterId()));
                            cloudFilterItem.setCategoryType(Integer.parseInt("16"));
                        } else {
                            cloudFilterItem.setFilterId(Ec.a.k(18, cloudFilterItem.getFilterId()));
                            cloudFilterItem.setCategoryType(Integer.parseInt("18"));
                        }
                        break;
                }
                break;
            case 26:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 215)) {
                    interfaceC1065d0.U3(7, 215, 2);
                }
                break;
            case 27:
                ((S3.j) obj).z7(4);
                break;
            case 28:
                ((InterfaceC1086o) obj).Bc();
                break;
            default:
                ((InterfaceC1086o) obj).Bc();
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.ActivityBase.W3(boolean):void] */
    public /* synthetic */ H(boolean z4) {
        this.f42a = 0;
    }
}
