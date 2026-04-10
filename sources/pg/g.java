package pg;

import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import ng.C3048I;
import rg.J;
import sf.InterfaceC3334f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g extends kotlin.jvm.internal.j implements lf.l<Vf.p, J> {
    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public final String getName() {
        return "simpleType";
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3334f getOwner() {
        return D.f23411a.b(l.a.class);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final String getSignature() {
        return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final J invoke(Vf.p pVar) {
        Vf.p p02 = pVar;
        kotlin.jvm.internal.l.f(p02, "p0");
        return ((C3048I) this.receiver).d(p02, true);
    }
}
