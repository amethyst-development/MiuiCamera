package w;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import r.C3199a;
import x.AbstractC3610b;

/* JADX INFO: renamed from: w.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3567B implements H<t.m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3567B f29785a = new C3567B();
    public static final AbstractC3610b.a b = AbstractC3610b.a.a("c", "v", "i", "o");

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // w.H
    public final t.m a(AbstractC3610b abstractC3610b, float f10) throws IOException {
        if (abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29976a) {
            abstractC3610b.a();
        }
        abstractC3610b.b();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zF = false;
        while (abstractC3610b.e()) {
            int iL = abstractC3610b.l(b);
            if (iL == 0) {
                zF = abstractC3610b.f();
            } else if (iL == 1) {
                arrayListC = p.c(abstractC3610b, f10);
            } else if (iL == 2) {
                arrayListC2 = p.c(abstractC3610b, f10);
            } else if (iL != 3) {
                abstractC3610b.m();
                abstractC3610b.n();
            } else {
                arrayListC3 = p.c(abstractC3610b, f10);
            }
        }
        abstractC3610b.d();
        if (abstractC3610b.j() == AbstractC3610b.EnumC0443b.b) {
            abstractC3610b.c();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new t.m(new PointF(), false, Collections.emptyList());
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) arrayListC.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new C3199a(y.f.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), y.f.a(pointF2, (PointF) arrayListC2.get(i10)), pointF2));
        }
        if (zF) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i12 = size - 1;
            arrayList.add(new C3199a(y.f.a((PointF) arrayListC.get(i12), (PointF) arrayListC3.get(i12)), y.f.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new t.m(pointF, zF, arrayList);
    }
}
