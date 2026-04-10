package h2;

import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.ArrayList;
import java.util.List;
import o.r;
import p.AbstractC3123a;
import z.C3731a;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements s.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f22313a = new ArrayList();

    @Override // s.l
    public AbstractC3123a a() {
        ArrayList arrayList = (ArrayList) this.f22313a;
        return ((C3731a) arrayList.get(0)).c() ? new p.i(arrayList) : new p.h(arrayList);
    }

    @Override // s.l
    public List b() {
        return (ArrayList) this.f22313a;
    }

    public void c(Path path) {
        ArrayList arrayList = (ArrayList) this.f22313a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r rVar = (r) arrayList.get(size);
            PathMeasure pathMeasure = y.g.f30220a;
            if (rVar != null && !rVar.f27047a) {
                y.g.a(path, rVar.d.k() / 100.0f, rVar.e.k() / 100.0f, rVar.f27049f.k() / 360.0f);
            }
        }
    }

    @Override // s.l
    public boolean isStatic() {
        ArrayList arrayList = (ArrayList) this.f22313a;
        return arrayList.size() == 1 && ((C3731a) arrayList.get(0)).c();
    }
}
