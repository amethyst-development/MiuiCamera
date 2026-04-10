package p;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import m.C2932d;
import z.C3731a;

/* JADX INFO: renamed from: p.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3129g extends C3731a<PointF> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public Path f27349o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C3731a<PointF> f27350p;

    public C3129g(C2932d c2932d, C3731a<PointF> c3731a) {
        super(c2932d, c3731a.b, c3731a.f30539c, c3731a.d, c3731a.e, c3731a.f30540f);
        this.f27350p = c3731a;
        d();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        T t10 = this.f30539c;
        T t11 = this.b;
        boolean z4 = (t10 == 0 || t11 == 0 || !((PointF) t11).equals(((PointF) t10).x, ((PointF) t10).y)) ? false : true;
        T t12 = this.f30539c;
        if (t12 == 0 || z4) {
            return;
        }
        PointF pointF = (PointF) t11;
        PointF pointF2 = (PointF) t12;
        C3731a<PointF> c3731a = this.f27350p;
        PointF pointF3 = c3731a.f30547m;
        PointF pointF4 = c3731a.f30548n;
        PathMeasure pathMeasure = y.g.f30220a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f10 = pointF3.x + pointF.x;
            float f11 = pointF.y + pointF3.y;
            float f12 = pointF2.x;
            float f13 = f12 + pointF4.x;
            float f14 = pointF2.y;
            path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        }
        this.f27349o = path;
    }
}
