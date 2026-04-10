package vf;

import Bf.C0764q;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Ef.C0809l;
import Hf.C0873d;
import ag.C1196c;
import ag.C1199f;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kf.C2850a;
import kg.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC2857e;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.common.NameUtil;
import sf.InterfaceC3332d;
import sf.InterfaceC3339k;
import vf.C3525Q;

/* JADX INFO: renamed from: vf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3546p implements InterfaceC2857e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cg.g f29573a = new Cg.g("<v#(\\d+)>");

    /* JADX INFO: renamed from: vf.p$a */
    public abstract class a {
        public static final /* synthetic */ InterfaceC3339k<Object>[] b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3525Q.a f29574a;

        /* JADX INFO: renamed from: vf.p$a$a, reason: collision with other inner class name */
        public static final class C0429a extends Lambda implements InterfaceC2906a<Gf.h> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AbstractC3546p f29575a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0429a(AbstractC3546p abstractC3546p) {
                super(0);
                this.f29575a = abstractC3546p;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Gf.h invoke() {
                return C3524P.a(this.f29575a.e());
            }
        }

        static {
            kotlin.jvm.internal.E e = kotlin.jvm.internal.D.f23411a;
            b = new InterfaceC3339k[]{e.f(new kotlin.jvm.internal.v(e.b(a.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};
        }

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(AbstractC3546p abstractC3546p) {
            this.f29574a = C3525Q.a(null, new C0429a(abstractC3546p));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: vf.p$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29576a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ b[] f29577c;

        static {
            b bVar = new b("DECLARED", 0);
            f29576a = bVar;
            b bVar2 = new b("INHERITED", 1);
            b = bVar2;
            f29577c = new b[]{bVar, bVar2};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f29577c.clone();
        }
    }

    /* JADX INFO: renamed from: vf.p$c */
    public static final class c extends Af.m {
        @Override // Af.m, Bf.InterfaceC0760m
        public final Object l(C0809l c0809l, Object obj) {
            We.s data = (We.s) obj;
            kotlin.jvm.internal.l.f(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + c0809l);
        }
    }

    public static Method q(Class cls, String str, Class[] clsArr, Class cls2, boolean z4) {
        Class clsP;
        Method methodQ;
        if (z4) {
            clsArr[0] = cls;
        }
        Method methodT = t(cls, str, clsArr, cls2);
        if (methodT != null) {
            return methodT;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodQ = q(superclass, str, clsArr, cls2, z4)) != null) {
            return methodQ;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.l.e(interfaces, "interfaces");
        for (Class<?> superInterface : interfaces) {
            kotlin.jvm.internal.l.e(superInterface, "superInterface");
            Method methodQ2 = q(superInterface, str, clsArr, cls2, z4);
            if (methodQ2 != null) {
                return methodQ2;
            }
            if (z4 && (clsP = Ti.b.p(C0873d.d(superInterface), superInterface.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = superInterface;
                Method methodT2 = t(clsP, str, clsArr, cls2);
                if (methodT2 != null) {
                    return methodT2;
                }
            }
        }
        return null;
    }

    public static Constructor s(Class cls, ArrayList arrayList) {
        try {
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static Method t(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (kotlin.jvm.internal.l.a(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            kotlin.jvm.internal.l.e(declaredMethods, "declaredMethods");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.l.a(method.getName(), str) && kotlin.jvm.internal.l.a(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final void g(ArrayList arrayList, String str, boolean z4) {
        ArrayList arrayListP = p(str);
        arrayList.addAll(arrayListP);
        int size = (arrayListP.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class TYPE = Integer.TYPE;
            kotlin.jvm.internal.l.e(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        if (!z4) {
            arrayList.add(Object.class);
        } else {
            arrayList.remove(DefaultConstructorMarker.class);
            arrayList.add(DefaultConstructorMarker.class);
        }
    }

    public final Method i(String name, String desc) throws ClassNotFoundException {
        Method methodQ;
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        Class[] clsArr = (Class[]) p(desc).toArray(new Class[0]);
        Class clsR = r(Cg.p.V(desc, ')', 0, false, 6) + 1, desc.length(), desc);
        Method methodQ2 = q(n(), name, clsArr, clsR, false);
        if (methodQ2 != null) {
            return methodQ2;
        }
        if (!n().isInterface() || (methodQ = q(Object.class, name, clsArr, clsR, false)) == null) {
            return null;
        }
        return methodQ;
    }

    public abstract Collection<InterfaceC0757j> j();

    public abstract Collection<InterfaceC0767u> k(C1199f c1199f);

    public abstract Bf.M l(int i10);

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Collection<AbstractC3536f<?>> m(kg.i scope, b bVar) {
        AbstractC3536f abstractC3536f;
        kotlin.jvm.internal.l.f(scope, "scope");
        c cVar = new c(this);
        Collection<InterfaceC0758k> collectionA = l.a.a(scope, null, 3);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0758k interfaceC0758k : collectionA) {
            if (interfaceC0758k instanceof InterfaceC0749b) {
                InterfaceC0749b interfaceC0749b = (InterfaceC0749b) interfaceC0758k;
                if (!kotlin.jvm.internal.l.a(interfaceC0749b.getVisibility(), C0764q.f1232h)) {
                    InterfaceC0749b.a kind = interfaceC0749b.getKind();
                    kind.getClass();
                    abstractC3536f = (kind != InterfaceC0749b.a.b) == (bVar == b.f29576a) ? (AbstractC3536f) interfaceC0758k.n0(cVar, We.s.f9920a) : null;
                }
            }
            if (abstractC3536f != null) {
                arrayList.add(abstractC3536f);
            }
        }
        return Xe.u.s0(arrayList);
    }

    public Class<?> n() {
        Class<?> clsE = e();
        List<InterfaceC3332d<? extends Object>> list = C0873d.f3543a;
        kotlin.jvm.internal.l.f(clsE, "<this>");
        Class<? extends Object> cls = C0873d.f3544c.get(clsE);
        return cls == null ? e() : cls;
    }

    public abstract Collection<Bf.M> o(C1199f c1199f);

    public final ArrayList p(String str) {
        int iV;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (str.charAt(i10) != ')') {
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = str.charAt(i11);
            if (Cg.p.R("VZCBSIFJD", cCharAt)) {
                iV = i11 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new C2850a("Unknown type prefix in the method signature: ".concat(str));
                }
                iV = Cg.p.V(str, ';', i10, false, 4) + 1;
            }
            arrayList.add(r(i10, iV, str));
            i10 = iV;
        }
        return arrayList;
    }

    public final Class r(int i10, int i11, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = C0873d.d(e());
            String strSubstring = str.substring(i10 + 1, i11 - 1);
            kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Class<?> clsLoadClass = classLoaderD.loadClass(Cg.m.M(strSubstring, '/', NameUtil.PERIOD));
            kotlin.jvm.internal.l.e(clsLoadClass, "jClass.safeClassLoader.l…d - 1).replace('/', '.'))");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            Class clsR = r(i10 + 1, i11, str);
            C1196c c1196c = X.f29505a;
            kotlin.jvm.internal.l.f(clsR, "<this>");
            return Array.newInstance((Class<?>) clsR, 0).getClass();
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            kotlin.jvm.internal.l.e(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == 'C') {
            return Character.TYPE;
        }
        if (cCharAt == 'B') {
            return Byte.TYPE;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'D') {
            return Double.TYPE;
        }
        throw new C2850a("Unknown type prefix in the method signature: ".concat(str));
    }
}
