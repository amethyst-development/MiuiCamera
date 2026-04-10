package O1;

import A.N2;
import V3.InterfaceC1065d0;
import V3.InterfaceC1108z0;
import V3.c1;
import V3.j1;
import V9.a;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import f0.S;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5940a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioZoomItemBuilder$lambda$59(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLoficItemBuilder$lambda$284(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$302$lambda$300(r2.h$a, b0.O):We.s, j6.g.a(android.app.Activity):void] */
    public /* synthetic */ h(int i10) {
        this.f5940a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5940a) {
            case 0:
                j1 obj2 = (j1) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                return Boolean.valueOf(obj2.isShowing());
            case 1:
                a.c it = (a.c) obj;
                kotlin.jvm.internal.l.f(it, "it");
                a.b bVar = a.b.b;
                a.b bVar2 = it.f9025a;
                return Boolean.valueOf(bVar2 == bVar || bVar2 == a.b.f9007c);
            case 2:
                return Boolean.valueOf(((InterfaceC1108z0) obj).S2());
            case 3:
                c1 it2 = (c1) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                it2.alertUpdateValue(0, 0, null);
                return We.s.f9920a;
            case 4:
                return TopConfigItemUtil.getLoficItemBuilder$lambda$284$lambda$282((S) obj);
            case 5:
                return TopConfigItemUtil.getAiAudioZoomItemBuilder$lambda$59$lambda$57((c1) obj);
            case 6:
                return TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$302$lambda$300$lambda$298((T3.a) obj);
            case 7:
                Log.e("SystemServiceAgent", N2.g("dismissLockScreen: ", ((Throwable) obj).getMessage()), new Object[0]);
                return We.s.f9920a;
            default:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 251));
        }
    }
}
