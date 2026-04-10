package h2;

import java.util.ArrayList;
import java.util.Objects;
import o3.AbstractC3082e;
import o3.o;
import o3.q;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AbstractC3082e {
    public com.android.camera.data.data.c b;

    public static h d(com.android.camera.data.data.c cVar) {
        h hVar = new h();
        hVar.b = cVar;
        return hVar;
    }

    @Override // o3.q
    public final ArrayList c(o oVar, Sc.f fVar) {
        ArrayList arrayList = new ArrayList();
        oVar.forEach(new Sc.c(this, arrayList, fVar, oVar, 2));
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.b, ((h) obj).b);
    }

    public final int hashCode() {
        com.android.camera.data.data.c cVar = this.b;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }

    @Override // o3.q
    public final boolean i() {
        return true;
    }

    @Override // o3.AbstractC3082e, o3.q
    public final boolean j(q qVar) {
        com.android.camera.data.data.c cVar;
        if (!(qVar instanceof h) || (cVar = this.b) == null) {
            return true;
        }
        return cVar.equals(((h) qVar).b);
    }
}
