package Tg;

import A.B2;
import Xe.G;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m<Key, Value, Collection, Builder extends Map<Key, Value>> extends a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f8695a = y.f8714a;
    public final Pg.a<Value> b;

    public m(Pg.a aVar) {
        this.b = aVar;
    }

    @Override // Tg.a
    public final void e(Vg.p pVar, int i10, Object obj, boolean z4) throws Throwable {
        int i11;
        Map builder = (Map) obj;
        kotlin.jvm.internal.l.f(builder, "builder");
        i iVar = ((j) this).f8692c;
        Object objM = pVar.m(iVar, i10, this.f8695a, null);
        if (z4) {
            i11 = pVar.i(iVar);
            if (i11 != i10 + 1) {
                throw new IllegalArgumentException(B2.e(i10, i11, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
            }
        } else {
            i11 = i10 + 1;
        }
        boolean zContainsKey = builder.containsKey(objM);
        Pg.a<Value> aVar = this.b;
        builder.put(objM, (!zContainsKey || (aVar.getDescriptor().getKind() instanceof Rg.c)) ? pVar.m(iVar, i11, aVar, null) : pVar.m(iVar, i11, aVar, G.K(builder, objM)));
    }

    @Override // Pg.a
    public final void serialize(Sg.c cVar, Collection collection) {
        d(collection);
        Vg.q qVar = (Vg.q) cVar;
        i descriptor = ((j) this).f8692c;
        qVar.getClass();
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        Sg.a aVarA = qVar.a(descriptor);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itC = c(collection);
        int i10 = 0;
        while (itC.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itC.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i11 = i10 + 1;
            aVarA.h(descriptor, i10, this.f8695a, key);
            i10 += 2;
            aVarA.h(descriptor, i11, this.b, value);
        }
        aVarA.p(descriptor);
    }
}
