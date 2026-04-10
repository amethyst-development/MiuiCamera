package A;

import L0.InterfaceC0915g;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1084n;
import V3.InterfaceC1087o0;
import a4.InterfaceC1160a;
import b0.C1289b0;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.BaseModule;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f372a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.F.run():void, H.d.a.b(android.location.Location):void, com.android.camera.ActivityBase.onConfigurationChanged(android.content.res.Configuration):void, com.android.camera.features.mode.street.ui.BaseFragmentStreetZoomRing.Td(float, int, int, boolean):void, com.android.camera.features.mode.street.ui.FragmentStreet.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.onResume():void, com.android.camera.fragment.dual.FragmentZoomPanel.addExtraExclusionRequest(V3.d0, o3.o, boolean):void, com.android.camera.fragment.dual.FragmentZoomToggle.R6():void, com.android.camera.fragment.dual.FragmentZoomToggle.onScrollEnd(boolean, float, int):void, com.android.camera.fragment.fastmotion.FragmentFastMotionExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.zoomring.FragmentZoomRing.Zc(com.android.camera.fragment.zoomring.FragmentZoomRing, boolean, int, float, int):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean, com.xiaomi.milive.mode.MiLiveMasterModule.lambda$prepareWorkSpaceRecording$0(V3.O0):void, com.xiaomi.milive.ui.FragmentLiveTemplate.onClick(android.view.View):void] */
    public /* synthetic */ r(int i10) {
        this.f372a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f372a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((com.android.camera.module.J) obj).getUserEventMgr().onActionStop();
                break;
            case 1:
                ((V3.A) obj).y();
                break;
            case 2:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (interfaceC1065d0.Wb(7, 4093)) {
                    interfaceC1065d0.U3(7, 4093, 3);
                }
                break;
            case 3:
                InterfaceC1087o0 interfaceC1087o0 = (InterfaceC1087o0) obj;
                interfaceC1087o0.j4(true);
                interfaceC1087o0.De(true);
                break;
            case 4:
                ((V3.c1) obj).alertTimerBurstHint(8, R.string.gpx);
                break;
            case 5:
                ((V3.L) obj).Ch(true);
                break;
            case 6:
                ((V3.c1) obj).alertTopMasterMusicHint(8, false);
                break;
            case 7:
                ((V3.W0) obj).og();
                break;
            case 8:
                ((V3.e1) obj).updateConfigItem(194);
                break;
            case 9:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (interfaceC1065d02.Wb(7, 4093)) {
                    interfaceC1065d02.U3(7, 4093, 3);
                }
                break;
            case 10:
                ((V3.c1) obj).hideSwitchTip();
                break;
            case 11:
                ((V3.j1) obj).refreshTopMenu();
                break;
            case 12:
                ((V3.c1) obj).alertRecommendTipHint(0, R.string.f6t, com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 13:
                ((V3.B) obj).i7(199);
                break;
            case 14:
                ((V3.W0) obj).Jf(((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(225), false);
                break;
            case 15:
                ((V3.e1) obj).hideTopBar(true, new int[0]);
                break;
            case 16:
                ((V3.x1) obj).V8();
                break;
            case 17:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                interfaceC1058a.eg("LOCATIONGET");
                interfaceC1058a.eg("LOCATIONLOST");
                break;
            case 18:
                InterfaceC1058a interfaceC1058a2 = (InterfaceC1058a) obj;
                interfaceC1058a2.eg("LOCATIONGET");
                interfaceC1058a2.eg("LOCATIONLOST");
                break;
            case 19:
                ((InterfaceC0915g) obj).b();
                break;
            case 20:
                ((W3.a) obj).l1();
                break;
            case 21:
                ((a4.c) obj).M();
                break;
            case 22:
                ((V3.x1) obj).w1();
                break;
            case 23:
                MiLiveMasterModule miLiveMasterModule = (MiLiveMasterModule) ((BaseModule) obj);
                miLiveMasterModule.stopVideoRecording(false, false);
                miLiveMasterModule.lockScreenOrientation(false);
                break;
            case 24:
                ((Rc.a) obj).D2(null);
                break;
            case 25:
                int i11 = FragmentBottomAction.f13776r0;
                ((InterfaceC1160a) obj).Hh(true);
                break;
            case 26:
                ((V3.Y0) obj).show();
                break;
            case 27:
                ((InterfaceC1084n) obj).yc();
                break;
            case 28:
                ((V3.j1) obj).refreshTopMenu();
                break;
            default:
                ((InterfaceC1064d) obj).c4(true);
                break;
        }
    }
}
