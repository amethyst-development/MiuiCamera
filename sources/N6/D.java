package N6;

import b7.C;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5617a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D() {
        this.f5617a = new ArrayList();
    }

    public final void a(J6.g gVar, Object obj, b7.C c6) throws IOException {
        ArrayList arrayList = this.f5617a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            M6.u uVar = (M6.u) arrayList.get(i10);
            C.a aVarC0 = c6.c0(c6.b);
            aVarC0.Y();
            uVar.g(aVarC0, gVar, obj);
        }
    }

    public D(ArrayList arrayList) {
        this.f5617a = arrayList;
    }
}
