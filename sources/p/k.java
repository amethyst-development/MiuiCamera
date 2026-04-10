package p;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import r.C3199a;
import y.C3648c;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AbstractC3123a<t.m, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t.m f27357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f27358j;

    public k(List<C3731a<t.m>> list) {
        super(list);
        this.f27357i = new t.m();
        this.f27358j = new Path();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [z.a, float] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // p.AbstractC3123a
    public final Path g(C3731a<t.m> c3731a, float f10) {
        t.m mVar = c3731a.b;
        t.m mVar2 = c3731a.f30539c;
        t.m mVar3 = this.f27357i;
        if (mVar3.b == null) {
            mVar3.b = new PointF();
        }
        mVar3.f28420c = mVar.f28420c || mVar2.f28420c;
        ArrayList arrayList = mVar.f28419a;
        int size = arrayList.size();
        int size2 = mVar2.f28419a.size();
        ArrayList arrayList2 = mVar2.f28419a;
        if (size != size2) {
            C3648c.b("Curves must have the same number of control points. Shape 1: " + arrayList.size() + "\tShape 2: " + arrayList2.size());
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        ArrayList arrayList3 = mVar3.f28419a;
        if (arrayList3.size() < iMin) {
            for (int size3 = arrayList3.size(); size3 < iMin; size3++) {
                arrayList3.add(new C3199a());
            }
        } else if (arrayList3.size() > iMin) {
            for (int size4 = arrayList3.size() - 1; size4 >= iMin; size4--) {
                arrayList3.remove(arrayList3.size() - 1);
            }
        }
        PointF pointF = mVar.b;
        PointF pointF2 = mVar2.b;
        float fD = y.f.d(pointF.x, pointF2.x, f10);
        float fD2 = y.f.d(pointF.y, pointF2.y, f10);
        if (mVar3.b == null) {
            mVar3.b = new PointF();
        }
        mVar3.b.set(fD, fD2);
        for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
            C3199a c3199a = (C3199a) arrayList.get(size5);
            C3199a c3199a2 = (C3199a) arrayList2.get(size5);
            PointF pointF3 = c3199a.f27777a;
            PointF pointF4 = c3199a2.f27777a;
            ((C3199a) arrayList3.get(size5)).f27777a.set(y.f.d(pointF3.x, pointF4.x, f10), y.f.d(pointF3.y, pointF4.y, f10));
            C3199a c3199a3 = (C3199a) arrayList3.get(size5);
            PointF pointF5 = c3199a.b;
            float f11 = pointF5.x;
            PointF pointF6 = c3199a2.b;
            c3199a3.b.set(y.f.d(f11, pointF6.x, f10), y.f.d(pointF5.y, pointF6.y, f10));
            C3199a c3199a4 = (C3199a) arrayList3.get(size5);
            PointF pointF7 = c3199a.f27778c;
            float f12 = pointF7.x;
            PointF pointF8 = c3199a2.f27778c;
            c3199a4.f27778c.set(y.f.d(f12, pointF8.x, f10), y.f.d(pointF7.y, pointF8.y, f10));
        }
        Path path = this.f27358j;
        path.reset();
        PointF pointF9 = mVar3.b;
        path.moveTo(pointF9.x, pointF9.y);
        PointF pointF10 = y.f.f30219a;
        pointF10.set(pointF9.x, pointF9.y);
        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
            C3199a c3199a5 = (C3199a) arrayList3.get(i10);
            PointF pointF11 = c3199a5.f27777a;
            boolean zEquals = pointF11.equals(pointF10);
            PointF pointF12 = c3199a5.b;
            PointF pointF13 = c3199a5.f27778c;
            if (zEquals && pointF12.equals(pointF13)) {
                path.lineTo(pointF13.x, pointF13.y);
            } else {
                path.cubicTo(pointF11.x, pointF11.y, pointF12.x, pointF12.y, pointF13.x, pointF13.y);
            }
            pointF10.set(pointF13.x, pointF13.y);
        }
        if (mVar3.f28420c) {
            path.close();
        }
        return path;
    }
}
