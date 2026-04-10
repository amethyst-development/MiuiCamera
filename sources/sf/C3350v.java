package sf;

import A.C0535a3;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;
import vf.C3521M;

/* JADX INFO: renamed from: sf.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3350v {

    /* JADX INFO: renamed from: sf.v$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28351a;

        static {
            int[] iArr = new int[EnumC3346r.values().length];
            try {
                EnumC3346r enumC3346r = EnumC3346r.f28343a;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC3346r enumC3346r2 = EnumC3346r.f28343a;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EnumC3346r enumC3346r3 = EnumC3346r.f28343a;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28351a = iArr;
        }
    }

    public static final String a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        Bg.h hVarB = Bg.q.B(C3351w.f28352a, type);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = hVarB.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb2.append(((Class) next).getName());
        sb2.append(Cg.m.L(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, Bg.w.C(hVarB)));
        return sb2.toString();
    }

    public static final Type b(InterfaceC3343o interfaceC3343o, boolean z4) {
        InterfaceC3333e interfaceC3333eF = interfaceC3343o.f();
        if (interfaceC3333eF instanceof InterfaceC3344p) {
            return new C3349u((InterfaceC3344p) interfaceC3333eF);
        }
        if (!(interfaceC3333eF instanceof InterfaceC3332d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC3343o);
        }
        InterfaceC3332d interfaceC3332d = (InterfaceC3332d) interfaceC3333eF;
        Class clsN = z4 ? C0535a3.n(interfaceC3332d) : C0535a3.m(interfaceC3332d);
        List<C3345q> listH = interfaceC3343o.h();
        if (listH.isEmpty()) {
            return clsN;
        }
        if (!clsN.isArray()) {
            return c(clsN, listH);
        }
        if (clsN.getComponentType().isPrimitive()) {
            return clsN;
        }
        C3345q c3345q = (C3345q) Xe.u.l0(listH);
        if (c3345q == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC3343o);
        }
        EnumC3346r enumC3346r = c3345q.f28341a;
        int i10 = enumC3346r == null ? -1 : a.f28351a[enumC3346r.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return clsN;
        }
        if (i10 != 2 && i10 != 3) {
            throw new We.h();
        }
        C3521M c3521m = c3345q.b;
        kotlin.jvm.internal.l.c(c3521m);
        Type typeB = b(c3521m, false);
        return typeB instanceof Class ? clsN : new C3329a(typeB);
    }

    public static final C3348t c(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(d((C3345q) it.next()));
            }
            return new C3348t(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(Xe.m.y(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(d((C3345q) it2.next()));
            }
            return new C3348t(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        C3348t c3348tC = c(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(Xe.m.y(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(d((C3345q) it3.next()));
        }
        return new C3348t(cls, c3348tC, arrayList3);
    }

    public static final Type d(C3345q c3345q) {
        EnumC3346r enumC3346r = c3345q.f28341a;
        if (enumC3346r == null) {
            return C3352x.f28353c;
        }
        C3521M c3521m = c3345q.b;
        kotlin.jvm.internal.l.c(c3521m);
        int iOrdinal = enumC3346r.ordinal();
        if (iOrdinal == 0) {
            return b(c3521m, true);
        }
        if (iOrdinal == 1) {
            return new C3352x(null, b(c3521m, true));
        }
        if (iOrdinal == 2) {
            return new C3352x(b(c3521m, true), null);
        }
        throw new We.h();
    }
}
