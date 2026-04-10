package Hf;

import ag.C1199f;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import sf.InterfaceC3332d;

/* JADX INFO: renamed from: Hf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0877h extends AbstractC0875f implements Rf.e {
    public final Object[] b;

    public C0877h(C1199f c1199f, Object[] objArr) {
        super(c1199f);
        this.b = objArr;
    }

    @Override // Rf.e
    public final ArrayList getElements() {
        Object[] objArr = this.b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            kotlin.jvm.internal.l.c(obj);
            Class<?> cls = obj.getClass();
            List<InterfaceC3332d<? extends Object>> list = C0873d.f3543a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new w(null, (Enum) obj) : obj instanceof Annotation ? new C0876g(null, (Annotation) obj) : obj instanceof Object[] ? new C0877h(null, (Object[]) obj) : obj instanceof Class ? new s(null, (Class) obj) : new y(null, obj));
        }
        return arrayList;
    }
}
