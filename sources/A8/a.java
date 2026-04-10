package A8;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.l;
import vj.c;
import vj.v;
import vj.z;
import wj.f;
import wj.g;
import z8.C3763c;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f893a;

    public a(g gVar) {
        this.f893a = gVar;
    }

    @Override // vj.c.a
    public final vj.c<?, ?> a(Type returnType, Annotation[] annotations, v retrofit) {
        boolean z4;
        l.f(returnType, "returnType");
        l.f(annotations, "annotations");
        l.f(retrofit, "retrofit");
        Class<?> clsE = z.e(returnType);
        boolean z7 = false;
        if (!l.a(clsE, C3763c.class)) {
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z4 = false;
                    break;
                }
                if (C8.b.class.isInstance(annotations[i10])) {
                    z4 = true;
                    break;
                }
                i10++;
            }
            if (!z4) {
                throw new TypeNotPresentException("ApiObservable", new Throwable("Type " + clsE + " is not " + C3763c.class + " or " + C8.b.class + " method"));
            }
        }
        int length2 = annotations.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length2) {
                break;
            }
            if (C8.b.class.isInstance(annotations[i11])) {
                z7 = true;
                break;
            }
            i11++;
        }
        if (z7) {
            return null;
        }
        vj.c<?, ?> cVarA = this.f893a.a(new c(((ParameterizedType) returnType).getActualTypeArguments()), annotations, retrofit);
        l.c(cVarA);
        return new b((f) cVarA);
    }
}
