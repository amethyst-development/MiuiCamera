package Of;

import A.W;
import ag.C1199f;
import cg.C1456d;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import rg.f0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends Lambda implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6310a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Object obj, int i10) {
        super(1);
        this.f6310a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f6310a) {
            case 0:
                C1199f it = (C1199f) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return k.v((k) this.b, it);
            default:
                f0 it2 = (f0) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                if (it2.a()) {
                    return CloudFilterItem.FILTER_TYPE_ALL;
                }
                AbstractC3250C type = it2.getType();
                kotlin.jvm.internal.l.e(type, "it.type");
                String strY = ((C1456d) this.b).Y(type);
                if (it2.b() == 1) {
                    return strY;
                }
                return W.m(it2.b()) + ' ' + strY;
        }
    }
}
