package com.android.camera2.compat.theme.custom.mm.top;

import A.C0565g3;
import A.C0655z;
import A.H2;
import L0.C0916h;
import L0.C0926s;
import L0.C0929v;
import L0.InterfaceC0915g;
import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import java.util.ArrayList;
import java.util.function.Consumer;
import kb.InterfaceC2845a;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1638v implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17461a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.C2.run():void, com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.hideTopAlertAndFace():void, com.android.camera.features.mode.idcard.IdCardModule.lambda$handleSaveFinishIfNeed$4():void, com.android.camera.fragment.manually.FragmentManuallyExtra.onManuallyDataChanged(com.android.camera.data.data.c, java.lang.String, java.lang.String, boolean, int, int):void, com.android.camera.fragment.mode.more.FragmentMoreModePopup.h0():void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getAiAudioZoomItemBuilder$86(android.view.View):void, com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule.switchRenderRemoteItem():void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.switchRenderRemoteItem():void, com.xiaomi.mimoji.common.module.MimojiModule.onRenderRequested():void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.Zc():void, ob.m.onClientHeartbeat():void, s4.b.onNext(java.lang.Long):void, s4.i.Qb():void, s4.i.Z9(int):boolean, s4.i.xd(int, int):void, v3.f.a.onFocusStateChanged(com.android.camera.module.loader.camera2.FocusTask):void] */
    public /* synthetic */ C1638v(int i10) {
        this.f17461a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17461a) {
            case 0:
                ((V3.B) obj).i7(178);
                return;
            case 1:
                C0929v c0929v = ((L0.X) obj).b;
                ArrayList<InterfaceC0915g> arrayListB = c0929v.b(true);
                if (arrayListB.size() == M0.f.f().f5072a.size()) {
                    return;
                }
                if (arrayListB.size() > M0.f.f().f5072a.size()) {
                    InterfaceC0915g interfaceC0915g = arrayListB.stream().filter(new C0916h(2)).findFirst().get();
                    com.android.camera.data.data.v.g().getClass();
                    synchronized (c0929v.f4618c) {
                        c0929v.f4617a.removeIf(new C0565g3(2));
                        c0929v.g(false);
                        c0929v.d.removeIf(new C0926s(interfaceC0915g, 0));
                        break;
                    }
                } else if (arrayListB.size() < M0.f.f().f5072a.size()) {
                    com.android.camera.data.data.v.g().getClass();
                    c0929v.g(false);
                    M0.f.f().f5072a.stream().forEachOrdered(new C0655z(c0929v, 7));
                }
                com.android.camera.data.data.v.g().getClass();
                ArrayList<InterfaceC0915g> arrayList = c0929v.f4617a;
                for (InterfaceC0915g interfaceC0915g2 : arrayList) {
                    interfaceC0915g2.d(M0.h.f5077a, false);
                    com.android.camera.data.data.v.g().b.a().forEach(new H2(interfaceC0915g2, 2));
                }
                arrayList.forEach(new A.F(23));
                arrayListB.forEach(new A.A(27));
                return;
            case 2:
                ((Yc.d) obj).requestRender();
                return;
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                oVar.c(8, interfaceC1065d0.y5(12) + interfaceC1065d0.y5(8), 24);
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                return;
            case 4:
                ((InterfaceC1065d0) obj).U3(22, 4088, 2);
                return;
            case 5:
                CosmeticMirrorModule.lambda$hideTopAlertAndFace$2((V3.c1) obj);
                return;
            case 6:
                ((V3.B) obj).Ah(false);
                return;
            case 7:
                ((V3.U) obj).showOrHideFriendHostSign(false);
                return;
            case 8:
                ((S3.d) obj).onReceiveHeartBeat();
                return;
            case 9:
                ((V3.c1) obj).hideAlert();
                return;
            case 10:
                ((V3.U) obj).callRemoteOnStopTimer();
                return;
            case 11:
                ((InterfaceC2845a) obj).t1();
                return;
            case 12:
                ((AbstractC0984a) obj).b0(true);
                return;
            default:
                ((V3.L0) obj).Q();
                return;
        }
    }
}
