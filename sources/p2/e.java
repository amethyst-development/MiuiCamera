package p2;

import java.util.Objects;
import p2.C3132a;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends C3132a implements Comparable<e> {

    public static class a extends C3132a.C0378a<a> {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(e eVar) {
        e eVar2 = eVar;
        return (eVar2 == null || eVar2.e == -1 || this.f27390r < eVar2.f27390r) ? 1 : -1;
    }

    @Override // p2.C3132a
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e.class == obj.getClass() && super.equals(obj) && this.f27390r == ((e) obj).f27390r;
    }

    @Override // p2.C3132a
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.f27390r));
    }
}
