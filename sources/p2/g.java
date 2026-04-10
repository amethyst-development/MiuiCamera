package p2;

import java.util.Objects;
import p2.C3132a;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends C3132a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f27415t;

    public static class a extends C3132a.C0378a<a> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public b f27416s;

        public final g a() {
            g gVar = new g(this);
            gVar.f27415t = this.f27416s;
            return gVar;
        }
    }

    public interface b {
        void onUpdate();
    }

    @Override // p2.C3132a
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        g gVar = (g) obj;
        return a() == gVar.a() && this.f27378f == gVar.f27378f;
    }

    @Override // p2.C3132a
    public final int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(a()));
    }

    @Override // p2.C3132a
    public final String toString() {
        return "NormalPanelEntranceItem{mGravity=" + a() + "} " + super.toString();
    }
}
