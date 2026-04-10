package sg;

import kotlin.jvm.internal.D;
import rg.q0;
import sf.InterfaceC3334f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f extends kotlin.jvm.internal.j implements lf.l<ug.g, q0> {
    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public final String getName() {
        return "prepareType";
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3334f getOwner() {
        return D.f23411a.b(e.class);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final String getSignature() {
        return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final q0 invoke(ug.g gVar) {
        ug.g p02 = gVar;
        kotlin.jvm.internal.l.f(p02, "p0");
        return ((e) this.receiver).B(p02);
    }
}
