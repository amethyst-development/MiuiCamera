package P8;

import P8.l;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x<K, V> extends l<Map<K, V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f7664c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<K> f7665a;
    public final l<V> b;

    public class a implements l.e {
        @Override // P8.l.e
        @Nullable
        public final l<?> a(Type type, Set<? extends Annotation> set, y yVar) {
            Class<?> clsC;
            Type[] actualTypeArguments;
            if (!set.isEmpty() || (clsC = B.c(type)) != Map.class) {
                return null;
            }
            if (type == Properties.class) {
                actualTypeArguments = new Type[]{String.class, String.class};
            } else {
                if (!Map.class.isAssignableFrom(clsC)) {
                    throw new IllegalArgumentException();
                }
                Type typeF = Q8.c.f(type, clsC, Q8.c.c(type, clsC, Map.class), new LinkedHashSet());
                actualTypeArguments = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments() : new Type[]{Object.class, Object.class};
            }
            return new x(yVar, actualTypeArguments[0], actualTypeArguments[1]).nullSafe();
        }
    }

    public x(y yVar, Type type, Type type2) {
        yVar.getClass();
        Set<Annotation> set = Q8.c.f8026a;
        this.f7665a = yVar.a(type, set);
        this.b = yVar.a(type2, set);
    }

    @Override // P8.l
    public final Object fromJson(q qVar) throws IOException {
        w wVar = new w();
        qVar.b();
        while (qVar.e()) {
            qVar.n();
            K kFromJson = this.f7665a.fromJson(qVar);
            V vFromJson = this.b.fromJson(qVar);
            Object objPut = wVar.put(kFromJson, vFromJson);
            if (objPut != null) {
                throw new n("Map key '" + kFromJson + "' has multiple values at path " + qVar.getPath() + ": " + objPut + " and " + vFromJson);
            }
        }
        qVar.d();
        return wVar;
    }

    @Override // P8.l
    public final void toJson(v vVar, Object obj) throws IOException {
        vVar.b();
        for (Map.Entry<K, V> entry : ((Map) obj).entrySet()) {
            if (entry.getKey() == null) {
                throw new n("Map key is null at " + vVar.getPath());
            }
            int iH = vVar.h();
            if (iH != 5 && iH != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            vVar.f7644h = true;
            this.f7665a.toJson(vVar, entry.getKey());
            this.b.toJson(vVar, entry.getValue());
        }
        vVar.e();
    }

    public final String toString() {
        return "JsonAdapter(" + this.f7665a + "=" + this.b + ")";
    }
}
