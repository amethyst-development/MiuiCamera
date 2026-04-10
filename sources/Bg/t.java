package Bg;

import V3.B;
import V3.j1;
import b0.C1293d0;
import b0.L;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1271a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Bg.w.J(Bg.h, lf.l):Bg.e, Nf.e.iterator():java.util.Iterator<Cf.c>, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$260(android.view.View):void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getUltraPixelItemBuilder():r2.g$a] */
    public /* synthetic */ t(int i10) {
        this.f1271a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f1271a) {
            case 0:
                return Boolean.valueOf(obj == null);
            case 1:
                j1 it = (j1) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.H0(6);
                return We.s.f9920a;
            case 2:
                B configChanges = (B) obj;
                kotlin.jvm.internal.l.f(configChanges, "configChanges");
                configChanges.bd(160, false);
                return We.s.f9920a;
            case 3:
                return TopConfigItemUtil.getUltraPixelItemBuilder$lambda$424((C1293d0) obj);
            default:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$260$lambda$258((L) obj);
        }
    }
}
