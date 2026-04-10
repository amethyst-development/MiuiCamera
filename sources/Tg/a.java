package Tg;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<Element, Collection, Builder> implements Pg.a<Collection> {
    public abstract Builder a();

    public abstract int b(Builder builder);

    public abstract Iterator<Element> c(Collection collection);

    public abstract int d(Collection collection);

    @Override // Pg.a
    public Collection deserialize(Sg.b bVar) throws Throwable {
        Builder builderA = a();
        int iB = b(builderA);
        Vg.p pVarA = bVar.a(getDescriptor());
        while (true) {
            int i10 = pVarA.i(getDescriptor());
            if (i10 == -1) {
                pVarA.o(getDescriptor());
                return f(builderA);
            }
            e(pVarA, i10 + iB, builderA, true);
        }
    }

    public abstract void e(Vg.p pVar, int i10, Builder builder, boolean z4);

    public abstract Collection f(Builder builder);
}
