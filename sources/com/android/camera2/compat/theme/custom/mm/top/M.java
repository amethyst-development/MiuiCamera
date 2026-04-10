package com.android.camera2.compat.theme.custom.mm.top;

import A.C0589l2;
import V3.InterfaceC1065d0;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import aa.C1172c;
import com.android.camera.R;
import com.android.camera.module.BaseModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17343a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.u2.run():void, com.android.camera.features.mode.street.a.onClick(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.lambda$getViewfinderBuilder$35(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.g1.accept(java.lang.Object):void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.onBackPressed():boolean, com.xiaomi.microfilm.milive.mode.MiLiveModule.onBackPressed():boolean, com.xiaomi.milive.mode.MiLiveMasterModule.handleMessage(int, android.os.Message):boolean, com.xiaomi.milive.mode.MiLiveMasterModule.onSingleTapUp(int, int, boolean):void, s4.f.run():void, v3.w.g(android.hardware.camera2.CaptureResult, P5.a1$a, boolean):void] */
    public /* synthetic */ M(int i10) {
        this.f17343a = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17343a) {
            case 0:
                TopBarUtils.lambda$getViewfinderBuilder$34((V3.c1) obj);
                break;
            case 1:
                ((V3.c1) obj).alertTopBarOperationTip("unknow", 0, R.string.gkm);
                break;
            case 2:
                ((V3.B) obj).m2(null, false, false);
                break;
            case 3:
                ((InterfaceC1087o0) obj).w9(true);
                break;
            case 4:
                ((Rc.j) obj).onHibernate();
                break;
            case 5:
                ((V3.e1) obj).updateConfigItem(181);
                break;
            case 6:
                ((V3.A0) obj).s0(true);
                break;
            case 7:
                ((V3.B) obj).i7(217);
                break;
            case 8:
                ((InterfaceC1065d0) obj).U3(22, 4088, 3);
                break;
            case 9:
                ((InterfaceC1087o0) obj).Ze(7);
                break;
            case 10:
                BaseModule baseModule = (BaseModule) obj;
                P4.c.a(baseModule.getModuleIndex(), "slider_cosmetic_mirror", baseModule.isRecording());
                break;
            case 11:
                o3.o oVarD = C0589l2.d(7, 16777206, 2);
                oVarD.f27103c = new o3.x();
                ((InterfaceC1065d0) obj).Bd(oVarD);
                break;
            case 12:
                ((InterfaceC1070g) obj).Gf();
                break;
            case 13:
                ((ba.d) obj).d(C1172c.class);
                break;
            case 14:
                ((V3.c1) obj).alertSuperNightSeTip(8);
                break;
            case 15:
                ((V3.c1) obj).alertSuperNightSeTip(0);
                break;
            case 16:
                ((V3.c1) obj).alertSmartCompositionTip(8, R.string.gm5);
                break;
            default:
                ((V3.G0) obj).nd(0, false);
                break;
        }
    }
}
