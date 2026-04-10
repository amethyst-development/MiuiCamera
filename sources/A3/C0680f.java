package A3;

import A.C0589l2;
import V3.InterfaceC1065d0;
import V3.InterfaceC1078k;
import V3.InterfaceC1094s0;
import V3.InterfaceC1096t0;
import com.android.camera.R;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.film.FragmentFilmPreview;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import v4.C3484b;

/* JADX INFO: renamed from: A3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0680f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f682a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.F.run():void, P.d.la(byte):boolean, com.android.camera.fragment.BasePanelFragment.showSlideMaskView(boolean):void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.fragment.diraudio.FragmentAudioGain.onExclusionCallback(boolean):void, com.android.camera.module.VideoBase.onActionStop():void, com.xiaomi.milive.music.FragmentMusicRecommend.Ac(com.xiaomi.milive.data.MusicItem):void, com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList.wi(com.xiaomi.mimoji.common.bean.AvatarItem):void, com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen.onClick(android.view.View):void, com.xiaomi.mimoji.common.module.MimojiModule.onReviewCancelClicked():void, com.xiaomi.mimoji.common.module.MimojiVideoModule.onReviewCancelClicked():void] */
    public /* synthetic */ C0680f(int i10) {
        this.f682a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = -1;
        int i11 = 2;
        switch (this.f682a) {
            case 0:
                V3.j1 j1Var = (V3.j1) obj;
                if (j1Var.isShowing()) {
                    j1Var.dismiss(4, 6);
                }
                break;
            case 1:
                String componentValue = ((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(((com.android.camera.module.J) obj).getModuleIndex());
                componentValue.getClass();
                switch (componentValue) {
                    case "normal":
                    case "on":
                        i10 = O9.f.tip_hdr_auto;
                        break;
                    case "off":
                        i10 = O9.f.tip_hdr_off;
                        break;
                    case "auto":
                        i10 = O9.f.tip_hdr_auto;
                        break;
                }
                V3.c1.impl().ifPresent(new C0719q(i10, i11));
                break;
            case 2:
                ((V3.e1) obj).updateConfigItem(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
                break;
            case 3:
                ((V3.e1) obj).updateConfigItem(206);
                break;
            case 4:
                ((V3.L) obj).Ch(true);
                break;
            case 5:
                ((InterfaceC1065d0) obj).U3(7, -2, 2);
                break;
            case 6:
                ((InterfaceC1096t0) obj).resetManually();
                break;
            case 7:
                ((InterfaceC1065d0) obj).U3(8, 16777213, 2);
                break;
            case 8:
                ((V3.j1) obj).dismiss(2, 6);
                break;
            case 9:
                ((V3.B) obj).S4();
                break;
            case 10:
                ((V3.j1) obj).H0(5);
                break;
            case 11:
                ((V3.e1) obj).hideTopBar(true, new int[0]);
                break;
            case 12:
                ((a4.d) obj).kc(true);
                break;
            case 13:
                ((V3.c1) obj).alertQVGASubtitleHint(0, R.string.f1j);
                break;
            case 14:
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, 0);
                break;
            case 15:
                ((Rc.a) obj).h0(0L, "", false);
                break;
            case 16:
                ((V3.A0) obj).Oh(0, false);
                break;
            case 17:
                ((V3.c1) obj).alertTopMasterMusicHint(8, false);
                break;
            case 18:
                ((MiLiveMasterModule) ((BaseModule) obj)).trackLiveVideoParams("quit", "preview_page");
                break;
            case 19:
                ((InterfaceC1065d0) obj).U3(22, 4088, 2);
                break;
            case 20:
                int i12 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).i7(191);
                break;
            case 21:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 65520)) {
                    o3.o oVarD = C0589l2.d(7, 65520, 2);
                    oVarD.c(7, interfaceC1065d0.y5(8) + interfaceC1065d0.y5(7), 24);
                    oVarD.f27103c = new o3.x();
                    interfaceC1065d0.Bd(oVarD);
                }
                break;
            case 22:
                ((V3.j1) obj).H0(6);
                break;
            case 23:
                ((InterfaceC1065d0) obj).h5(16777204);
                break;
            case 24:
                ((V3.j1) obj).refreshTopMenu();
                break;
            case 25:
                ((V3.B) obj).B1(248, com.android.camera.data.data.c.VALUE_ON);
                break;
            case 26:
                BasePanelFragment.lambda$showSlideMaskView$8((V3.G0) obj);
                break;
            case 27:
                ((V3.O0) obj).onFinish();
                break;
            case 28:
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_beauty_click";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                LinkedHashMap linkedHashMap = C3484b.f29088a;
                iVar.a(new x4.b("attr_click_true", String.valueOf(true), "click"));
                iVar.d();
                ((InterfaceC1078k) obj).oi();
                break;
            default:
                com.android.camera.data.data.w wVar = (com.android.camera.data.data.w) obj;
                Log.d("TsBeautyParamsFragmentMM", "restoreBeautyMutexItem:" + wVar.f12825c, new Object[0]);
                wVar.f12827g = false;
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.film.FragmentFilmGallery.onClick(android.view.View):void] */
    public /* synthetic */ C0680f(FragmentFilmPreview fragmentFilmPreview) {
        this.f682a = 23;
    }
}
