package s1;

import c1.AbstractC1414c;
import c1.j;
import f0.d0;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;

/* JADX INFO: renamed from: s1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3300a extends AbstractC1414c {

    /* JADX INFO: renamed from: s1.a$a, reason: collision with other inner class name */
    public class C0398a implements j {
        @Override // c1.j
        public final int g() {
            return 1;
        }
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        return new ArrayList();
    }

    @Override // c1.AbstractC1414c, c1.l
    public final j f() {
        if (this.f11613h == null) {
            this.f11613h = new C0398a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    public final int getModuleId() {
        return 161;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        ArrayList arrayList = new ArrayList(6);
        if (((d0) Z.a.i().v(d0.class)).P()) {
            arrayList.add(this.f11611f.d(3));
        }
        return arrayList;
    }
}
