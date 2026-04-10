package A3;

import I2.C0886c;
import V3.InterfaceC1058a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1092r0;
import V3.InterfaceC1095t;
import android.graphics.ColorFilter;
import android.widget.FrameLayout;
import b0.C1312n;
import com.android.camera.R;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.manually.FragmentManualPictureStyle;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import com.xiaomi.renderengine.log.LogRE;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0690h1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f695a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0690h1(Object obj, int i10) {
        this.f695a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.TopAlertImp.G(V3.B, V3.e1):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f695a) {
            case 0:
                b0.U0 u02 = (b0.U0) this.b;
                u02.getClass();
                ((X3.c) obj).showOrHideExtra(u02, O9.f.pref_camera_whitebalance_title_abbr, true);
                break;
            case 1:
                ((FragmentPolaroidReview) this.b).f13188f = true;
                ((V3.B) obj).i7(181);
                break;
            case 2:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                ArrayList<String> arrayList = H.d.d;
                interfaceC1058a.i9(arrayList.isEmpty());
                if (!arrayList.isEmpty()) {
                    interfaceC1058a.X4((H.m) this.b);
                }
                break;
            case 3:
                Me.t tVar = (Me.t) obj;
                A5.a aVar = (A5.a) this.b;
                tVar.c(aVar);
                LogRE.d("PictureRenderEngine", "Set renderer " + tVar + " Attribute: " + aVar);
                break;
            case 4:
                ((K9.a) obj).e.forEach(new L9.e(0, (ArrayList) this.b));
                break;
            case 5:
                ((C0886c) this.b).invoke(obj);
                break;
            case 6:
                ((R3.q) this.b).b.getClass();
                ((InterfaceC1095t) obj).notifySpecifyDataSetChange(O9.f.pref_camera_whitebalance_title_abbr);
                break;
            case 7:
                ((C1312n) this.b).invoke(obj);
                break;
            case 8:
                ((com.android.camera.fragment.u) this.b).invoke(obj);
                break;
            case 9:
                ((InterfaceC1092r0) obj).Wg(((BeautyJsonParamsFragment) this.b).getContext().getColor(Y.a.f10219f.b ? R.color.beauty_func_back_halo_mm : R.color.beauty_func_back_mm), "AI_BEAUTY");
                break;
            case 10:
                FragmentTopConfig.wc((FragmentTopConfig) this.b, (V3.c1) obj);
                break;
            case 11:
                ((VideoModule) this.b).lambda$prepareRecordingUI$17((V3.J) obj);
                break;
            case 12:
                ((SlowMotionModule) this.b).lambda$consumeMotionResult$12((V3.c1) obj);
                break;
            case 13:
                ZoomViewMM.c cVar = (ZoomViewMM.c) obj;
                cVar.b = ((ZoomViewMM) this.b).f16820r0.getInterpolation(Math.min(1.0f, cVar.b + 0.1f));
                break;
            case 14:
                ((FragmentFriendDisplay) this.b).lambda$refreshRatioTargetStyle$8((V3.b1) obj);
                break;
            case 15:
                FragmentCineManually.lambda$showOrHideExtra$14((Optional) this.b, (InterfaceC1065d0) obj);
                break;
            case 16:
                ((FragmentCineManuallyExtra) this.b).lambda$initPadOrFlodingCineExtraListLayout$2((FrameLayout.LayoutParams) obj);
                break;
            case 17:
                ((V3.e1) obj).showTips((V3.B) this.b, true);
                break;
            case 18:
                ((InterfaceC1072h) obj).v3((V3.Y) this.b);
                break;
            case 19:
                ((C0886c) this.b).invoke(obj);
                break;
            case 20:
                ((C0886c) this.b).invoke(obj);
                break;
            case 21:
                ((com.android.camera2.compat.theme.custom.mm.top.W0) this.b).invoke(obj);
                break;
            case 22:
                ((C0886c) this.b).invoke(obj);
                break;
            case 23:
                ((com.android.camera2.compat.theme.custom.mm.top.O0) this.b).invoke(obj);
                break;
            case 24:
                ((C1312n) this.b).invoke(obj);
                break;
            case 25:
                ((ColorImageView) obj).setColorFilter((ColorFilter) this.b);
                break;
            case 26:
                ((com.android.camera2.compat.theme.custom.mm.top.editor.b) this.b).invoke(obj);
                break;
            case 27:
                ((J0.a) obj).onConnectivityStateChanged((I0.c) this.b);
                break;
            case 28:
                M0.i iVar = (M0.i) obj;
                if (iVar.f5079a != ((L0.A) this.b)) {
                    iVar.a(M0.h.f5078c);
                } else {
                    iVar.a(M0.h.b);
                }
                break;
            default:
                ((FragmentManualPictureStyle) this.b).getClass();
                InterfaceC1065d0.mh(16777214, ((InterfaceC1065d0) obj).u0(7));
                break;
        }
    }
}
