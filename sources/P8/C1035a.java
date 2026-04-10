package P8;

import P8.l;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: P8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1035a extends l<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0088a f7590c = new C0088a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f7591a;
    public final l<Object> b;

    /* JADX INFO: renamed from: P8.a$a, reason: collision with other inner class name */
    public class C0088a implements l.e {
        @Override // P8.l.e
        @Nullable
        public final l<?> a(Type type, Set<? extends Annotation> set, y yVar) {
            Type genericComponentType = type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : type instanceof Class ? ((Class) type).getComponentType() : null;
            if (genericComponentType == null || !set.isEmpty()) {
                return null;
            }
            Class<?> clsC = B.c(genericComponentType);
            yVar.getClass();
            return new C1035a(clsC, yVar.b(genericComponentType, Q8.c.f8026a, null)).nullSafe();
        }
    }

    public C1035a(Class<?> cls, l<Object> lVar) {
        this.f7591a = cls;
        this.b = lVar;
    }

    @Override // P8.l
    public final Object fromJson(q qVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        qVar.a();
        while (qVar.e()) {
            arrayList.add(this.b.fromJson(qVar));
        }
        qVar.c();
        Object objNewInstance = Array.newInstance(this.f7591a, arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // P8.l
    public final void toJson(v vVar, Object obj) throws IOException {
        vVar.a();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.b.toJson(vVar, Array.get(obj, i10));
        }
        vVar.d();
    }

    public final String toString() {
        return this.b + ".array()";
    }
}
