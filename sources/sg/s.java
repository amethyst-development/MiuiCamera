package sg;

import kotlin.jvm.internal.D;
import rg.AbstractC3250C;
import sf.InterfaceC3334f;
import sg.k;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s extends kotlin.jvm.internal.j implements lf.p<AbstractC3250C, AbstractC3250C, Boolean> {
    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public final String getName() {
        return "isStrictSupertype";
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3334f getOwner() {
        return D.f23411a.b(q.class);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final String getSignature() {
        return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Boolean mo1invoke(AbstractC3250C abstractC3250C, AbstractC3250C abstractC3250C2) {
        AbstractC3250C p02 = abstractC3250C;
        AbstractC3250C p12 = abstractC3250C2;
        kotlin.jvm.internal.l.f(p02, "p0");
        kotlin.jvm.internal.l.f(p12, "p1");
        ((q) this.receiver).getClass();
        k.b.getClass();
        l lVar = k.a.b;
        return Boolean.valueOf(lVar.d(p02, p12) && !lVar.d(p12, p02));
    }
}
