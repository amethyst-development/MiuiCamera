package Bf;

import ag.C1199f;
import java.util.ArrayList;
import java.util.Map;
import ug.h;

/* JADX INFO: loaded from: classes6.dex */
public final class C<Type extends ug.h> extends b0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1184a;
    public final Map<C1199f, Type> b;

    public C(ArrayList arrayList) {
        this.f1184a = arrayList;
        Map<C1199f, Type> mapP = Xe.G.P(arrayList);
        if (mapP.size() != arrayList.size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.b = mapP;
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f1184a + ')';
    }
}
