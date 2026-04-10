package P8;

import P8.l;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h<C extends Collection<T>, T> extends l<C> {
    public static final a b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T> f7602a;

    public class a implements l.e {
        /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: P8.l<C>, P8.l<?> */
        /* JADX DEBUG: Type inference failed for r1v7. Raw type applied. Possible types: P8.l<C>, P8.l<?> */
        @Override // P8.l.e
        @Nullable
        public final l<?> a(Type type, Set<? extends Annotation> set, y yVar) {
            Class<?> clsC = B.c(type);
            if (!set.isEmpty()) {
                return null;
            }
            if (clsC == List.class || clsC == Collection.class) {
                Type typeA = B.a(type);
                yVar.getClass();
                return new i(yVar.b(typeA, Q8.c.f8026a, null)).nullSafe();
            }
            if (clsC != Set.class) {
                return null;
            }
            Type typeA2 = B.a(type);
            yVar.getClass();
            return new j(yVar.b(typeA2, Q8.c.f8026a, null)).nullSafe();
        }
    }

    public h(l lVar) {
        this.f7602a = lVar;
    }

    public final String toString() {
        return this.f7602a + ".collection()";
    }
}
