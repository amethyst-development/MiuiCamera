package O6;

import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends E<StackTraceElement> {
    public static final /* synthetic */ int e = 0;
    public final J6.j<?> d;

    public static final class a {
    }

    public z(J6.j<?> jVar) {
        super(StackTraceElement.class);
        this.d = jVar;
    }

    /* JADX DEBUG: Method merged with bridge method: e(Lz6/i;LJ6/g;)Ljava/lang/Object; */
    @Override // J6.j
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final StackTraceElement e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == EnumC3751l.START_OBJECT || enumC3751lE == EnumC3751l.FIELD_NAME) {
            J6.j<?> jVar = this.d;
            (jVar == null ? (a) gVar.P(a.class, abstractC3748i) : (a) jVar.e(abstractC3748i, gVar)).getClass();
            return new StackTraceElement("", "", "", -1);
        }
        if (enumC3751lE != EnumC3751l.START_ARRAY || !gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            gVar.C(this.f6034a, abstractC3748i);
            throw null;
        }
        abstractC3748i.Y();
        StackTraceElement stackTraceElementE = e(abstractC3748i, gVar);
        if (abstractC3748i.Y() == EnumC3751l.END_ARRAY) {
            return stackTraceElementE;
        }
        j0(gVar);
        throw null;
    }
}
