package yj;

import P8.p;
import P8.y;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.ResponseBody;
import vj.f;
import vj.v;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f30535a;

    public a(y yVar) {
        this.f30535a = yVar;
    }

    public static Set<? extends Annotation> c(Annotation[] annotationArr) {
        LinkedHashSet linkedHashSet = null;
        for (Annotation annotation : annotationArr) {
            if (annotation.annotationType().isAnnotationPresent(p.class)) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.add(annotation);
            }
        }
        return linkedHashSet != null ? Collections.unmodifiableSet(linkedHashSet) : Collections.emptySet();
    }

    @Override // vj.f.a
    public final f a(Type type, Annotation[] annotationArr) {
        return new b(this.f30535a.b(type, c(annotationArr), null));
    }

    @Override // vj.f.a
    public final f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, v vVar) {
        return new c(this.f30535a.b(type, c(annotationArr), null));
    }
}
