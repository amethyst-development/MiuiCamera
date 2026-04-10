package O1;

import V3.InterfaceC1065d0;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketResponse;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import io.reactivex.Observable;
import z8.C3763c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5958a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [W2.c.f():void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getLiveShotItemBuilder$lambda$210$lambda$208(boolean, android.view.View, b0.G):We.s] */
    public /* synthetic */ t(int i10) {
        this.f5958a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f5958a) {
            case 0:
                InterfaceC1065d0 p10 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                if (p10.Wb(7, 208)) {
                    p10.U3(7, 208, 3);
                } else {
                    p10.U3(7, 208, 2);
                }
                return We.s.f9920a;
            case 1:
                MarketResponse it = (MarketResponse) obj;
                kotlin.jvm.internal.l.f(it, "it");
                Observable observableCreate = Observable.create(new G3.a(it, 2));
                kotlin.jvm.internal.l.e(observableCreate, "create(...)");
                return new C3763c(observableCreate);
            default:
                return TopConfigItemUtil.getLiveShotItemBuilder$lambda$210$lambda$208$lambda$202((V3.B) obj);
        }
    }
}
