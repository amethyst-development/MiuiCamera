package Hf;

import A.C0535a3;
import A.W;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.onetrack.api.am;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.InterfaceC2907b;
import lf.InterfaceC2908c;
import lf.InterfaceC2909d;
import lf.InterfaceC2910e;
import lf.InterfaceC2911f;
import lf.InterfaceC2912g;
import lf.InterfaceC2913h;
import lf.InterfaceC2914i;
import lf.InterfaceC2915j;
import lf.InterfaceC2916k;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.common.NameUtil;
import sf.InterfaceC3332d;

/* JADX INFO: renamed from: Hf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0873d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<InterfaceC3332d<? extends Object>> f3543a;
    public static final Map<Class<? extends Object>, Class<? extends Object>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<Class<? extends Object>, Class<? extends Object>> f3544c;
    public static final Map<Class<? extends We.a<?>>, Integer> d;

    /* JADX INFO: renamed from: Hf.d$a */
    public static final class a extends Lambda implements lf.l<ParameterizedType, ParameterizedType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3545a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final ParameterizedType invoke(ParameterizedType parameterizedType) {
            ParameterizedType it = parameterizedType;
            kotlin.jvm.internal.l.f(it, "it");
            Type ownerType = it.getOwnerType();
            if (ownerType instanceof ParameterizedType) {
                return (ParameterizedType) ownerType;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: Hf.d$b */
    public static final class b extends Lambda implements lf.l<ParameterizedType, Bg.h<? extends Type>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f3546a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Bg.h<? extends Type> invoke(ParameterizedType parameterizedType) {
            ParameterizedType it = parameterizedType;
            kotlin.jvm.internal.l.f(it, "it");
            Type[] actualTypeArguments = it.getActualTypeArguments();
            kotlin.jvm.internal.l.e(actualTypeArguments, "it.actualTypeArguments");
            return Xe.k.B(actualTypeArguments);
        }
    }

    static {
        int i10 = 0;
        Class cls = Boolean.TYPE;
        kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
        List<InterfaceC3332d<? extends Object>> listA = Xe.m.A(e.b(cls), e.b(Byte.TYPE), e.b(Character.TYPE), e.b(Double.TYPE), e.b(Float.TYPE), e.b(Integer.TYPE), e.b(Long.TYPE), e.b(Short.TYPE));
        f3543a = listA;
        List<InterfaceC3332d<? extends Object>> list = listA;
        ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC3332d interfaceC3332d = (InterfaceC3332d) it.next();
            arrayList.add(new We.j(C0535a3.n(interfaceC3332d), C0535a3.o(interfaceC3332d)));
        }
        b = Xe.G.P(arrayList);
        List<InterfaceC3332d<? extends Object>> list2 = f3543a;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC3332d interfaceC3332d2 = (InterfaceC3332d) it2.next();
            arrayList2.add(new We.j(C0535a3.o(interfaceC3332d2), C0535a3.n(interfaceC3332d2)));
        }
        f3544c = Xe.G.P(arrayList2);
        List listA2 = Xe.m.A(InterfaceC2906a.class, lf.l.class, lf.p.class, lf.q.class, lf.r.class, lf.s.class, lf.t.class, lf.u.class, lf.v.class, lf.w.class, InterfaceC2907b.class, InterfaceC2908c.class, InterfaceC2909d.class, InterfaceC2910e.class, InterfaceC2911f.class, InterfaceC2912g.class, InterfaceC2913h.class, InterfaceC2914i.class, InterfaceC2915j.class, InterfaceC2916k.class, lf.m.class, lf.n.class, lf.o.class);
        ArrayList arrayList3 = new ArrayList(Xe.m.y(listA2, 10));
        for (Object obj : listA2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Xe.m.E();
                throw null;
            }
            arrayList3.add(new We.j((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        d = Xe.G.P(arrayList3);
    }

    public static final C1195b a(Class<?> cls) {
        C1195b c1195bA;
        kotlin.jvm.internal.l.f(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(W.c(cls, "Can't compute ClassId for primitive type: "));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(W.c(cls, "Can't compute ClassId for array type: "));
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null && cls.getSimpleName().length() != 0) {
            Class<?> declaringClass = cls.getDeclaringClass();
            return (declaringClass == null || (c1195bA = a(declaringClass)) == null) ? C1195b.j(new C1196c(cls.getName())) : c1195bA.d(C1199f.f(cls.getSimpleName()));
        }
        C1196c c1196c = new C1196c(cls.getName());
        return new C1195b(c1196c.e(), C1196c.j(c1196c.f()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String b(Class<?> cls) {
        kotlin.jvm.internal.l.f(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return Cg.m.M(cls.getName(), NameUtil.PERIOD, '/');
            }
            return "L" + Cg.m.M(cls.getName(), NameUtil.PERIOD, '/') + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals(XmlErrorCodes.DOUBLE)) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals(XmlErrorCodes.INT)) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return am.f19820a;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals(XmlErrorCodes.LONG)) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return ExifInterface.LATITUDE_SOUTH;
                }
                break;
        }
        throw new IllegalArgumentException(W.c(cls, "Unsupported primitive type: "));
    }

    public static final List<Type> c(Type type) {
        kotlin.jvm.internal.l.f(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return Xe.w.f10168a;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return Bg.w.K(Bg.w.H(Bg.q.B(a.f3545a, type), b.f3546a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.l.e(actualTypeArguments, "actualTypeArguments");
        return Xe.k.T(actualTypeArguments);
    }

    public static final ClassLoader d(Class<?> cls) {
        kotlin.jvm.internal.l.f(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        kotlin.jvm.internal.l.e(systemClassLoader, "getSystemClassLoader()");
        return systemClassLoader;
    }
}
