package o;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import m.C2938j;
import p.AbstractC3123a;
import t.r;

/* JADX INFO: loaded from: classes.dex */
public final class p implements l, AbstractC3123a.InterfaceC0375a {
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2938j f27040c;
    public final p.k d;
    public boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f27039a = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h2.i f27041f = new h2.i();

    public p(C2938j c2938j, u.b bVar, t.p pVar) {
        pVar.getClass();
        this.b = pVar.d;
        this.f27040c = c2938j;
        AbstractC3123a<t.m, Path> abstractC3123aA = pVar.f28427c.a();
        this.d = (p.k) abstractC3123aA;
        bVar.b(abstractC3123aA);
        abstractC3123aA.a(this);
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.e = false;
        this.f27040c.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(i10);
            if (interfaceC3066b instanceof r) {
                r rVar = (r) interfaceC3066b;
                if (rVar.f27048c == r.a.f28439a) {
                    ((ArrayList) this.f27041f.f22313a).add(rVar);
                    rVar.b(this);
                }
            }
            i10++;
        }
    }

    @Override // o.l
    public final Path getPath() {
        boolean z4 = this.e;
        Path path = this.f27039a;
        if (z4) {
            return path;
        }
        path.reset();
        if (this.b) {
            this.e = true;
            return path;
        }
        path.set(this.d.f());
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f27041f.c(path);
        this.e = true;
        return path;
    }
}
