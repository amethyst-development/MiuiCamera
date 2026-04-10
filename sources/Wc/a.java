package Wc;

import A.C0589l2;
import L0.X;
import S3.d;
import V3.B;
import V3.E;
import V3.E0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1092r0;
import V3.InterfaceC1095t;
import V3.K;
import V3.c1;
import V3.e1;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.module.BaseModule;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.disposables.CompositeDisposable;
import java.util.function.Consumer;
import o3.x;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9892a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.b.onChanged(java.lang.Object):void, A.e1.run():void, A.i.run():void, com.android.camera.fragment.BaseFragment.showHideTopBar(boolean):void, com.android.camera.fragment.beauty.BeautyJsonParamsFragment.onFunctionClick(android.widget.AdapterView<?>, android.view.View, int, long):void, com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess.N(boolean):void, com.android.camera.fragment.dual.FragmentZoomPanel.D6(android.view.MotionEvent):void, com.android.camera.fragment.fastmotion.FragmentFastMotionProExtra.onExclusionCallback(boolean):void, com.android.camera.fragment.film.FragmentFilmDreamProcess.onSnapClick():void, com.android.camera.fragment.film.FragmentTimeBackflowProcess.onSnapClick():void, com.android.camera.fragment.top.FragmentTopConfig.onTimerClick(android.view.View):void, com.android.camera.fragment.top.FragmentTopMenu.Cf(int, boolean):void, com.android.camera.fragment.top.FragmentTopMenu.onExpandValueChange(com.android.camera.data.data.c, java.lang.String, java.lang.String, int):void, com.android.camera.fragment.top.FragmentTopMenu.xi(android.view.View):void, com.android.camera.module.AmbilightModule.onShutterButtonClick(int):boolean, com.android.camera.module.BaseModule.onActive():void, com.android.camera.module.FakerModule.handleMessage(int, android.os.Message):boolean, com.android.camera.module.FriendModule.onShutterButtonClick(int):boolean, com.android.camera.module.VideoBase.handleMessage(int, android.os.Message):boolean, com.android.camera.module.VideoModule.takeVideoSnapShoot(boolean):boolean, com.android.camera.panorama.NativeMemoryAllocator.<clinit>():void, com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.updateExposureModeAssociateParam(int):void, com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace.notifyLayoutChange():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.onSingleTapUp(int, int, boolean):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.reStartCurrentModule():void, com.xiaomi.mimoji.common.module.MimojiModule.onSingleTapUp(int, int, boolean):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onSingleTapUp(int, int, boolean):void, com.xiaomi.mimoji.common.module.MimojiVideoModule.setAutoFlashTargetState(boolean):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.Zc():void] */
    public /* synthetic */ a(int i10) {
        this.f9892a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace.Li(V3.d0):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f9892a) {
            case 0:
                ((E0) obj).td("mimojifu2");
                break;
            case 1:
                ((E) obj).onStopClicked();
                break;
            case 2:
                BaseModule baseModule = (BaseModule) obj;
                P4.c.a(baseModule.getModuleIndex(), "slider", baseModule.isRecording());
                break;
            case 3:
                ((X3.c) obj).resetManuallyUnselected();
                break;
            case 4:
                ((InterfaceC1088p) obj).onShutterButtonClick(10);
                break;
            case 5:
                ((InterfaceC1088p) obj).onShutterButtonClick(10);
                break;
            case 6:
                ((e1) obj).updateConfigItem(194);
                break;
            case 7:
                BaseFragment.lambda$showHideTopBar$4((K) obj);
                break;
            case 8:
                ((BaseModule) obj).playCameraSound(11);
                break;
            case 9:
                ((InterfaceC1092r0) obj).Wg(o.x(), "AI_BEAUTY");
                break;
            case 10:
                ((c1) obj).alertTopBarOperationTip("timer", 0, R.string.grw);
                break;
            case 11:
                ((B) obj).T2();
                break;
            case 12:
                ((c1) obj).checkLutTopAlert(0);
                break;
            case 13:
                ((B) obj).i7(170);
                break;
            case 14:
                ((c1) obj).hideRecommendDescTip("speech_shutter_desc");
                break;
            case 15:
                ((InterfaceC1087o0) obj).k0(false);
                break;
            case 16:
                ((Window) obj).clearFlags(128);
                break;
            case 17:
                ((d) obj).callHostFriendSnap();
                break;
            case 18:
                ((Window) obj).clearFlags(128);
                break;
            case 19:
                VideoModule.lambda$takeVideoSnapShoot$47((FragmentActivity) obj);
                break;
            case 20:
                ((E0) obj).td("panorama");
                break;
            case 21:
                ((InterfaceC1095t) obj).notifyDataSetChange();
                break;
            case 22:
                FragmentManualWorkspace.lambda$notifyLayoutChange$7((InterfaceC1065d0) obj);
                break;
            case 23:
                ((X) obj).c(true);
                break;
            case 24:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 25:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 26:
                MimojiVideoModule.lambda$setAutoFlashTargetState$1((e1) obj);
                break;
            case 27:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 28:
                o3.o oVarD = C0589l2.d(22, 0, 3);
                oVarD.f27103c = new x();
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
            default:
                CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                o3.o oVarD2 = C0589l2.d(22, 0, 3);
                oVarD2.f27103c = new x();
                ((InterfaceC1065d0) obj).Bd(oVarD2);
                break;
        }
    }
}
