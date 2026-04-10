package o3;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC3082e {
    @Override // o3.q
    public final ArrayList c(final o oVar, final Sc.f fVar) {
        final ArrayList arrayList = new ArrayList();
        oVar.forEach(new Consumer(arrayList, fVar, oVar) { // from class: o3.w
            public final /* synthetic */ ArrayList b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ o f27111c;

            {
                this.f27111c = oVar;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                n nVar = (n) obj;
                x xVar = this.f27110a;
                xVar.getClass();
                if (nVar.f27101g.test(nVar)) {
                    return;
                }
                this.b.add(xVar.b(nVar));
                this.f27111c.f(nVar);
            }
        });
        return arrayList;
    }

    @Override // o3.q
    public final boolean i() {
        return true;
    }

    @Override // o3.AbstractC3082e, o3.q
    @JacocoForceIgnore
    public final boolean j(q qVar) {
        if (!(qVar instanceof x)) {
            return false;
        }
        ((x) qVar).getClass();
        return true;
    }

    public final String toString() {
        return "Simple{p=false} ";
    }
}
