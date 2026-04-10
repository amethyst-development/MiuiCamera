package Eg;

import V3.InterfaceC1065d0;
import V3.InterfaceC1087o0;
import V3.R0;
import V3.c1;
import af.InterfaceC1191h;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class B implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2424a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Eg.C.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioTrackItemBuilder$lambda$53(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$131(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLoficItemBuilder$lambda$284$lambda$282(f0.S):We.s] */
    public /* synthetic */ B(int i10) {
        this.f2424a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f2424a) {
            case 0:
                InterfaceC1191h.a aVar = (InterfaceC1191h.a) obj;
                if (aVar instanceof C) {
                    return (C) aVar;
                }
                return null;
            case 1:
                InterfaceC1065d0 ui2 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(ui2, "ui");
                return Boolean.valueOf(!ui2.u0(13).isEmpty());
            case 2:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                return Boolean.valueOf(p10.Wb(7, 251));
            case 3:
                InterfaceC1087o0 obj2 = (InterfaceC1087o0) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                return Boolean.valueOf(obj2.Nc());
            case 4:
                R0 r02 = (R0) obj;
                return Boolean.valueOf(r02.isDoingAction() || r02.isBlockSnap() || r02.isActivityPaused());
            case 5:
                return TopConfigItemUtil.getAiAudioTrackItemBuilder$lambda$53$lambda$51((c1) obj);
            case 6:
                return TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$131$lambda$129((V3.B) obj);
            default:
                return TopConfigItemUtil.getLoficItemBuilder$lambda$284$lambda$282$lambda$280((V3.B) obj);
        }
    }
}
