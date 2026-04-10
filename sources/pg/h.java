package pg;

import ag.C1199f;
import kotlin.jvm.internal.D;
import rg.J;
import sf.InterfaceC3334f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.j implements lf.l<C1199f, J> {
    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public final String getName() {
        return "getValueClassPropertyType";
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3334f getOwner() {
        return D.f23411a.b(C3164d.class);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final String getSignature() {
        return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final J invoke(C1199f c1199f) {
        C1199f p02 = c1199f;
        kotlin.jvm.internal.l.f(p02, "p0");
        return ((C3164d) this.receiver).D0(p02);
    }
}
