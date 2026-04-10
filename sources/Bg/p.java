package Bg;

import V3.B;
import V3.H;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1267a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Bg.q.z(Bg.h):Bg.f, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$41(android.view.View):void] */
    public /* synthetic */ p(int i10) {
        this.f1267a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f1267a) {
            case 0:
                return obj;
            case 1:
                H p10 = (H) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                p10.k9();
                return We.s.f9920a;
            default:
                return TopConfigItemUtil.getAiAudioSingleItemBuilder$lambda$41$lambda$39((B) obj);
        }
    }
}
