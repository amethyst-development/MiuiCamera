package A;

import A3.C0727t;
import P5.C0998h;
import V3.InterfaceC1058a;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1094s0;
import android.app.Dialog;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import w7.C3594c;

/* JADX INFO: renamed from: A.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0617r1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f374a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.A2.accept(java.lang.Object):void, A.G0.accept(java.lang.Object):void, A3.F.run():void, A3.Q0.B1(int, java.lang.String):void, A3.Q0.H4():void, A3.Q0.Rg(int):void, A3.Q0.lh(java.util.List<com.android.camera.data.data.d>, int, java.lang.String):void, A3.Q0.m(int, int):void, A3.Q0.qe(java.lang.String):void, A3.Q0.w8():void, H.d.b.run():void, H1.c.a():void, H2.e.accept(java.lang.Object):void, H2.g.a(android.location.Location):java.util.List<java.lang.String>, L0.l.accept(java.lang.Object):void, N5.p.X(int):void, P.c.b9(float):boolean, com.android.camera.Camera.fj(Y.a$a):void, com.android.camera.Camera.rj():void, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocPreview.wa(android.graphics.Bitmap, float[], android.util.Size, gd.h):void] */
    public /* synthetic */ C0617r1(int i10) {
        this.f374a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f374a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((V3.U0) obj).Ia(false);
                break;
            case 1:
                V3.e1 e1Var = (V3.e1) obj;
                e1Var.setTipsState("ultra_pixel", true);
                e1Var.updateConfigItem(254);
                break;
            case 2:
                ((V3.c1) obj).alertSlideSwitchLayout(true, 514);
                break;
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d0.Wb(7, 251)) {
                    interfaceC1065d0.U3(7, 251, 2);
                }
                break;
            case 4:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                if (!C3594c.f29863i) {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(11, 10, 37, 149);
                } else {
                    j10.getUserEventMgr().updatePreferenceInWorkThread(11, 10, 37, 82, 149);
                }
                break;
            case 5:
                ((V3.H) obj).db();
                break;
            case 6:
                ((V3.n1) obj).uh();
                break;
            case 7:
                ((V3.e1) obj).updateConfigItem(530);
                break;
            case 8:
                com.android.camera.module.J j11 = (com.android.camera.module.J) obj;
                if (C0998h.k2(j11.getCameraManager().getCapabilities())) {
                    j11.getUserEventMgr().updatePreferenceInWorkThread(94);
                }
                break;
            case 9:
                ((V3.H) obj).s2();
                break;
            case 10:
                ((V3.e1) obj).updateConfigItem(149);
                break;
            case 11:
                ((V3.e1) obj).updateConfigItem(209);
                break;
            case 12:
                ((Rc.f) obj).h();
                break;
            case 13:
                ((InterfaceC1087o0) obj).l7(1);
                break;
            case 14:
                ((V3.e1) obj).updateConfigItem(193, 194);
                break;
            case 15:
                ((V3.c1) obj).alertRecommendTipHint(0, Global.getApplication().getResources().getString(R.string.got), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 16:
                InterfaceC1058a interfaceC1058a = (InterfaceC1058a) obj;
                interfaceC1058a.Hd(true, R.string.f00, -1L, 5500L, "LOCATIONLOST");
                interfaceC1058a.Hd(true, R.string.f03, -1L, 800L, "LOCATIONGET");
                break;
            case 17:
                InterfaceC1065d0 interfaceC1065d02 = (InterfaceC1065d0) obj;
                if (!interfaceC1065d02.Wb(7, 4091)) {
                    interfaceC1065d02.U3(7, 4091, 2);
                }
                break;
            case 18:
                ((InterfaceC1058a) obj).Hd(true, R.string.gkj, -1L, 5500L, "LOCATIONLOST");
                break;
            case 19:
                int i10 = WmCustomEditActivity.f15159r;
                ((V3.v1) obj).dh(null);
                break;
            case 20:
                ((InterfaceC1094s0) obj).refreshFragment(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, 0);
                break;
            case 21:
                ((V3.G0) obj).nd(0, false);
                break;
            case 22:
                ((InterfaceC1087o0) obj).Ze(7);
                break;
            case 23:
                ((FilterData) obj).setDownloadState(17);
                break;
            case 24:
                ((V3.c1) obj).alertTopMasterMusicHint(8, false);
                break;
            case 25:
                int i11 = FragmentBottomAction.f13776r0;
                ((V3.B) obj).i7(235);
                break;
            case 26:
                ((com.android.camera.module.J) obj).exitAutoHibernation();
                break;
            case 27:
                Dialog dialog = (Dialog) obj;
                dialog.setCanceledOnTouchOutside(false);
                Optional.ofNullable(dialog.getWindow()).ifPresent(new C0727t(25));
                break;
            case 28:
                ((V3.X) obj).P8();
                break;
            default:
                ((InterfaceC1064d) obj).f7(false);
                break;
        }
    }
}
