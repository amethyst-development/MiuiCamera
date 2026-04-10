package p;

import A.C0542c0;
import android.graphics.PointF;
import java.util.List;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractC3128f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f27355i;

    public i(List<C3731a<PointF>> list) {
        super(list);
        this.f27355i = new PointF();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.AbstractC3123a
    public final Object g(C3731a c3731a, float f10) {
        T t10;
        T t11 = c3731a.b;
        if (t11 == 0 || (t10 = c3731a.f30539c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) t11;
        PointF pointF2 = (PointF) t10;
        z.c<A> cVar = this.e;
        if (cVar != 0) {
            c3731a.f30540f.getClass();
            e();
            PointF pointF3 = (PointF) cVar.b(pointF, pointF2);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = this.f27355i;
        float f11 = pointF.x;
        float fD = C0542c0.d(pointF2.x, f11, f10, f11);
        float f12 = pointF.y;
        pointF4.set(fD, C0542c0.d(pointF2.y, f12, f10, f12));
        return pointF4;
    }
}
