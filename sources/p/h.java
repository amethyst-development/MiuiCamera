package p;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC3128f<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f27351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f27352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3129g f27353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PathMeasure f27354l;

    public h(ArrayList arrayList) {
        super(arrayList);
        this.f27351i = new PointF();
        this.f27352j = new float[2];
        this.f27354l = new PathMeasure();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p.AbstractC3123a
    public final Object g(C3731a c3731a, float f10) {
        C3129g c3129g = (C3129g) c3731a;
        Path path = c3129g.f27349o;
        if (path == null) {
            return (PointF) c3731a.b;
        }
        z.c<A> cVar = this.e;
        if (cVar != 0) {
            c3129g.f30540f.getClass();
            T t10 = c3129g.f30539c;
            e();
            PointF pointF = (PointF) cVar.b(c3129g.b, t10);
            if (pointF != null) {
                return pointF;
            }
        }
        C3129g c3129g2 = this.f27353k;
        PathMeasure pathMeasure = this.f27354l;
        if (c3129g2 != c3129g) {
            pathMeasure.setPath(path, false);
            this.f27353k = c3129g;
        }
        float length = pathMeasure.getLength() * f10;
        float[] fArr = this.f27352j;
        pathMeasure.getPosTan(length, fArr, null);
        PointF pointF2 = this.f27351i;
        pointF2.set(fArr[0], fArr[1]);
        return pointF2;
    }
}
