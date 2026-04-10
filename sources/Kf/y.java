package Kf;

import ag.C1196c;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends Lambda implements InterfaceC2906a<String[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f4478a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(0);
        this.f4478a = zVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final String[] invoke() {
        Ye.b bVarJ = Bg.l.j();
        z zVar = this.f4478a;
        bVarJ.add(zVar.f4479a.f4423a);
        F f10 = zVar.b;
        if (f10 != null) {
            bVarJ.add("under-migration:".concat(f10.f4423a));
        }
        for (Map.Entry<C1196c, F> entry : zVar.f4480c.entrySet()) {
            bVarJ.add("@" + entry.getKey() + NameUtil.COLON + entry.getValue().f4423a);
        }
        return (String[]) Bg.l.g(bVarJ).toArray(new String[0]);
    }
}
