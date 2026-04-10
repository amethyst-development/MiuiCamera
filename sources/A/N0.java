package A;

import A3.C0663a2;
import A3.C0737w0;
import C3.C0774b;
import L0.C0910b;
import L0.Y;
import V3.InterfaceC1065d0;
import V3.InterfaceC1072h;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import V3.InterfaceC1092r0;
import V3.InterfaceC1093s;
import android.view.View;
import b0.C1308l;
import b0.C1316p;
import b0.C1327v;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.VolumeControlPanel;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.beauty.BaseBeautyMakeupFragment;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.dialog.AutoHibernationFragment;
import com.android.camera.fragment.film.FilmItem;
import com.android.camera.fragment.film.FragmentFilmGallery;
import com.android.camera2.compat.theme.custom.mm.top.editor.TopEditorHelperKt;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f111a;
    public final /* synthetic */ Object b;

    public /* synthetic */ N0(Object obj, int i10) {
        this.f111a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AvatarItem avatarItem;
        int i10 = 2;
        int i11 = 1;
        Object obj2 = this.b;
        switch (this.f111a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((com.android.camera.module.J) obj).notifyUICreated((o3.p) obj2);
                break;
            case 1:
                ((InterfaceC1093s) obj).setGainValue(((VolumeControlPanel) obj2).f12740a);
                break;
            case 2:
                o3.o oVarD = C0589l2.d(7, 16777206, 2);
                oVarD.f27103c = new o3.x();
                oVarD.d = new A3.F((b0.U0) obj2, i10);
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
            case 3:
                ((C1327v) obj).E(TopEditorHelperKt.initConfigItem(Optional.ofNullable(((C0663a2) obj2).f638a).map(new C0737w0(i11))), L9.r.c());
                break;
            case 4:
                ((C0774b) obj2).invoke(obj);
                break;
            case 5:
                ((InterfaceC1086o) obj).ib(41, ((C3.q0) obj2).f1558g, com.android.camera.data.data.h.M0(), new Object[0]);
                break;
            case 6:
                M0.g gVar = ((C0910b) obj2).f4562a;
                ((Y.a) obj).a();
                break;
            case 7:
                Integer num = (Integer) obj;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj2;
                if (num.intValue() != 1000) {
                    concurrentHashMap.put(M0.g.MAIN_SOURCE, num);
                } else {
                    concurrentHashMap.put(M0.g.REMOTE_SOURCE, num);
                }
                break;
            case 8:
                ((O1.l) obj2).invoke(obj);
                break;
            case 9:
                ((O1.j) obj2).invoke(obj);
                break;
            case 10:
                ((C0774b) obj2).invoke(obj);
                break;
            case 11:
                ((U1.c) obj).initView(((FragmentBottomPopupTips) obj2).f13765m);
                break;
            case 12:
                int i12 = FragmentBottomAction.f13776r0;
                ((InterfaceC1088p) obj).onCameraPickerClicked((View) obj2);
                break;
            case 13:
                AutoHibernationFragment autoHibernationFragment = (AutoHibernationFragment) obj2;
                autoHibernationFragment.getClass();
                ((InterfaceC1072h) obj).v3(autoHibernationFragment);
                break;
            case 14:
                V3.c1 c1Var = (V3.c1) obj;
                c1Var.alertAiDetectTipHint(8, 0, -1L);
                c1Var.alertFaceDetect(false, -1);
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.E0() && (avatarItem = (AvatarItem) obj2) != null && avatarItem.e()) {
                    c1Var.alertSlideSwitchLayout(true, 514);
                }
                c1Var.reInitAlert(true);
                break;
            case 15:
                ((C1308l) obj2).invoke(obj);
                break;
            case 16:
                V3.B b = (V3.B) obj;
                FilmItem filmItem = ((FragmentFilmGallery) obj2).f14223m;
                if (filmItem != null) {
                    b.c1(filmItem, true);
                }
                break;
            case 17:
                ((BasePanelFragment) obj2).lambda$showSlideMaskView$10((V3.G0) obj);
                break;
            case 18:
                ((C1316p) obj2).invoke(obj);
                break;
            case 19:
                ((InterfaceC1092r0) obj).z1(R.string.f1y, ((BaseBeautyMakeupFragment) obj2).ah(), "AI_BEAUTY", true);
                break;
            case 20:
                BeautyJsonParamsFragment.ti((BeautyJsonParamsFragment) obj2, (com.android.camera.data.data.w) obj);
                break;
            case 21:
                ((X2.b) obj2).invoke(obj);
                break;
            case 22:
                ((C0774b) obj2).invoke(obj);
                break;
            case 23:
                ((V2.d) obj2).invoke(obj);
                break;
            case 24:
                ((com.android.camera2.compat.theme.custom.mm.top.F0) obj2).invoke(obj);
                break;
            case 25:
                ((com.android.camera2.compat.theme.custom.mm.top.F0) obj2).invoke(obj);
                break;
            case 26:
                ((com.android.camera2.compat.theme.custom.mm.top.f1) obj2).invoke(obj);
                break;
            case 27:
                ((com.android.camera2.compat.theme.custom.mm.top.f1) obj2).invoke(obj);
                break;
            case 28:
                ((C0774b) obj2).invoke(obj);
                break;
            default:
                ((com.android.camera2.compat.theme.custom.mm.top.f1) obj2).invoke(obj);
                break;
        }
    }
}
