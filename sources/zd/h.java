package zd;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f30778a;
    public e b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return l.a(this.f30778a, hVar.f30778a) && l.a(this.b, hVar.b);
    }

    public final int hashCode() {
        a aVar = this.f30778a;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        e eVar = this.b;
        return iHashCode + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "SubCategoryViewRelationParams(selectedColor=" + this.f30778a + ", selectedItem=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public h(int i10) {
        this.f30778a = null;
        this.b = null;
    }
}
