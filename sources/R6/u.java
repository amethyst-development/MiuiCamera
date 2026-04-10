package R6;

import J6.AbstractC0891a;
import R6.p;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
public class u {
    public static final G1.l[] b = new G1.l[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Annotation[] f8252c = new Annotation[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0891a f8253a;

    public u(AbstractC0891a abstractC0891a) {
        this.f8253a = abstractC0891a;
    }

    public final p a(p pVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            pVar = pVar.a(annotation);
            if (this.f8253a.n0(annotation)) {
                pVar = d(pVar, annotation);
            }
        }
        return pVar;
    }

    public final p b(Annotation[] annotationArr) {
        p pVarA = p.a.b;
        for (Annotation annotation : annotationArr) {
            pVarA = pVarA.a(annotation);
            if (this.f8253a.n0(annotation)) {
                pVarA = d(pVarA, annotation);
            }
        }
        return pVarA;
    }

    public final p c(p pVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!pVar.d(annotation)) {
                pVar = pVar.a(annotation);
                AbstractC0891a abstractC0891a = this.f8253a;
                if (abstractC0891a.n0(annotation)) {
                    for (Annotation annotation2 : b7.i.j(annotation.annotationType())) {
                        if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !pVar.d(annotation2)) {
                            pVar = pVar.a(annotation2);
                            if (abstractC0891a.n0(annotation2)) {
                                pVar = d(pVar, annotation2);
                            }
                        }
                    }
                }
            }
        }
        return pVar;
    }

    public final p d(p pVar, Annotation annotation) {
        for (Annotation annotation2 : b7.i.j(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention)) {
                if (!this.f8253a.n0(annotation2)) {
                    pVar = pVar.a(annotation2);
                } else if (!pVar.d(annotation2)) {
                    pVar = d(pVar.a(annotation2), annotation2);
                }
            }
        }
        return pVar;
    }
}
