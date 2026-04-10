package V1;

import V3.H0;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1092r0;
import V3.InterfaceC1100v0;
import V3.InterfaceC1105y;
import V3.U;
import V3.c1;
import V3.e1;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import b1.InterfaceC1337a;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.J;
import com.android.camera.module.SuperMoonModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import f0.d0;
import j6.C2796a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8944a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.f.run():void, L2.k.d1(int, boolean, android.view.View):void, Ya.d.onClick(android.view.View):void, com.android.camera.features.mode.street.StreetModule.streetShootConfig():void, com.android.camera.fragment.FragmentBeauty.initView(android.view.View):void, com.android.camera.fragment.FragmentBeauty.onDestroyView():void, com.android.camera.fragment.beauty.BeautyJsonParamsFragment.ch():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.clone.FragmentCloneProcess.ud(com.android.camera.fragment.clone.FragmentCloneProcess, boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.si(int, boolean):void, com.android.camera.fragment.top.FragmentTopConfig.sf(com.android.camera.data.data.c, java.lang.String, java.lang.String):void, com.android.camera.fragment.top.FragmentTopMenu.onExclusionCallback(boolean):void, com.android.camera.module.AmbilightModule.stopAmbilightShooting():void, com.android.camera.module.BaseModule.lambda$exitAutoHibernation$25():void, com.android.camera.module.BaseModule.onCoverViewShown():void, com.android.camera.module.Camera2Module.performKeyClicked(int, java.lang.String, android.view.KeyEvent, boolean):void, com.android.camera.module.FriendModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.LongExposureModule.stopRecordingUIConfig():void, com.android.camera.module.SuperMoonModule.getCountDownTimes():int, com.android.camera.module.VideoBase.resetFocusState(double):void, com.android.camera.module.WideSelfieModule.handleMessage(int, android.os.Message):boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.lambda$showOrHideExtra$13(int, int, boolean, com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineManuallyAdapter, int, java.util.Optional, com.android.camera.data.data.c, V3.d0):void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess.hideClient():void, com.android.camera2.compat.theme.custom.mm.top.TimerBurstView.reset():void, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.unRegister(S3.f):void] */
    public /* synthetic */ v(int i10) {
        this.f8944a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f8944a) {
            case 0:
                int i10 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).i7(241);
                break;
            case 1:
                o3.o oVar = new o3.o();
                oVar.d(22, SplitElfFile.SectionHeader.SHN_COMMON, 3).f27101g = new Vc.b(0);
                oVar.d(22, SplitElfFile.SectionHeader.SHN_ABS, 3).f27101g = new Vc.b(0);
                oVar.d(22, 65524, 3).f27101g = new Vc.b(0);
                oVar.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVar);
                break;
            case 2:
                ((InterfaceC1105y) obj).onGiveUpClicked();
                break;
            case 3:
                ((InterfaceC1065d0) obj).U3(8, 16777209, 2);
                break;
            case 4:
                C2796a.e((Window) obj);
                break;
            case 5:
                ((InterfaceC1100v0) obj).Re();
                break;
            case 6:
                ((X3.c) obj).resetManuallyUnselected();
                break;
            case 7:
                ((V3.B) obj).B1(248, com.android.camera.data.data.c.VALUE_ON);
                break;
            case 8:
                ((V3.B) obj).Q0("e");
                break;
            case 9:
                V3.B b = (V3.B) obj;
                d0 d0Var = (d0) Z.a.i().v(d0.class);
                ArrayList arrayListF = d0Var.F();
                String str = ((com.android.camera.data.data.d) arrayListF.get(0)).f12804p;
                if (arrayListF.size() > 1) {
                    str = ((com.android.camera.data.data.d) arrayListF.get(1)).f12804p;
                }
                String strB = d0Var.B(5);
                Iterator it = arrayListF.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((com.android.camera.data.data.d) it.next()).f12804p.equals(strB)) {
                            str = strB;
                        }
                    }
                }
                b.lh(arrayListF, 5, str);
                break;
            case 10:
                StreetModule.lambda$streetShootConfig$3((FragmentActivity) obj);
                break;
            case 11:
                ((InterfaceC1058a) obj).F2();
                break;
            case 12:
                ((X3.e) obj).D8();
                break;
            case 13:
                ((InterfaceC1092r0) obj).xe(false);
                break;
            case 14:
                ((e1) obj).updateConfigItem(208);
                break;
            case 15:
                ((V3.B) obj).T2();
                break;
            case 16:
                ((a4.d) obj).Sc(false);
                break;
            case 17:
                ((c1) obj).setRecordingTimeState(2);
                break;
            case 18:
                ((InterfaceC1337a) obj).Cb();
                break;
            case 19:
                ((InterfaceC1087o0) obj).Ze(7);
                break;
            case 20:
                ((U) obj).callRemoteOnShutterButtonClick(20);
                break;
            case 21:
                ((Window) obj).clearFlags(128);
                break;
            case 22:
                ((c1) obj).updateRecordingTimeStyle(true);
                break;
            case 23:
                SuperMoonModule.lambda$getCountDownTimes$3((FragmentActivity) obj);
                break;
            case 24:
                ((InterfaceC1087o0) obj).w9(false);
                break;
            case 25:
                ((Window) obj).addFlags(128);
                break;
            case 26:
                ((H0) obj).Sd();
                break;
            case 27:
                ((InterfaceC1065d0) obj).U3(7, -7, 2);
                break;
            case 28:
                FragmentCinemasterProcess.lambda$hideClient$11((J) obj);
                break;
            default:
                ((StrikethroughDrawable) obj).reset();
                break;
        }
    }
}
