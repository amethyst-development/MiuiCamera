package wf;

import A.C0535a3;
import Hf.C0873d;
import Xe.G;
import Xe.m;
import Xe.u;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import sf.InterfaceC3332d;
import wf.f;

/* JADX INFO: renamed from: wf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3602a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f29918a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC0438a f29919c;
    public final List<Method> d;
    public final ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f29920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f29921g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: wf.a$a, reason: collision with other inner class name */
    public static final class EnumC0438a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0438a f29922a;
        public static final EnumC0438a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ EnumC0438a[] f29923c;

        static {
            EnumC0438a enumC0438a = new EnumC0438a("CALL_BY_NAME", 0);
            f29922a = enumC0438a;
            EnumC0438a enumC0438a2 = new EnumC0438a("POSITIONAL_CALL", 1);
            b = enumC0438a2;
            f29923c = new EnumC0438a[]{enumC0438a, enumC0438a2};
        }

        public EnumC0438a() {
            throw null;
        }

        public static EnumC0438a valueOf(String str) {
            return (EnumC0438a) Enum.valueOf(EnumC0438a.class, str);
        }

        public static EnumC0438a[] values() {
            return (EnumC0438a[]) f29923c.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: wf.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29924a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ b[] f29925c;

        static {
            b bVar = new b("JAVA", 0);
            f29924a = bVar;
            b bVar2 = new b("KOTLIN", 1);
            b = bVar2;
            f29925c = new b[]{bVar, bVar2};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f29925c.clone();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3602a(Class jClass, ArrayList arrayList, EnumC0438a enumC0438a, b bVar, List methods) {
        l.f(jClass, "jClass");
        l.f(methods, "methods");
        this.f29918a = jClass;
        this.b = arrayList;
        this.f29919c = enumC0438a;
        this.d = methods;
        List list = methods;
        ArrayList arrayList2 = new ArrayList(m.y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.e = arrayList2;
        List<Method> list2 = this.d;
        ArrayList arrayList3 = new ArrayList(m.y(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> it3 = ((Method) it2.next()).getReturnType();
            l.e(it3, "it");
            List<InterfaceC3332d<? extends Object>> list3 = C0873d.f3543a;
            Class<? extends Object> cls = C0873d.f3544c.get(it3);
            if (cls != null) {
                it3 = cls;
            }
            arrayList3.add(it3);
        }
        this.f29920f = arrayList3;
        List<Method> list4 = this.d;
        ArrayList arrayList4 = new ArrayList(m.y(list4, 10));
        Iterator<T> it4 = list4.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((Method) it4.next()).getDefaultValue());
        }
        this.f29921g = arrayList4;
        if (this.f29919c == EnumC0438a.b && bVar == b.f29924a) {
            ArrayList arrayList5 = this.b;
            l.f(arrayList5, "<this>");
            ArrayList arrayList6 = new ArrayList(m.y(arrayList5, 10));
            boolean z4 = false;
            for (Object obj : arrayList5) {
                boolean z7 = true;
                if (!z4 && l.a(obj, "value")) {
                    z4 = true;
                    z7 = false;
                }
                if (z7) {
                    arrayList6.add(obj);
                }
            }
            if (!arrayList6.isEmpty()) {
                throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            }
        }
    }

    @Override // wf.f
    public final /* bridge */ /* synthetic */ Member a() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    @Override // wf.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call(Object[] args) {
        Object obj;
        String qualifiedName;
        l.f(args, "args");
        f.a.a(this, args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i10 >= length) {
                return c.a(this.f29918a, G.P(u.y0(arrayList2, arrayList)), this.d);
            }
            Object array = args[i10];
            int i12 = i11 + 1;
            ArrayList arrayList3 = this.f29920f;
            if (array == null) {
                if (this.f29919c == EnumC0438a.f29922a) {
                    obj = this.f29921g.get(i11);
                } else {
                    Class cls = (Class) arrayList3.get(i11);
                    if (array instanceof Class) {
                        obj = null;
                    } else {
                        if (array instanceof InterfaceC3332d) {
                            array = C0535a3.m((InterfaceC3332d) array);
                        } else if (array instanceof Object[]) {
                            Object[] objArr = (Object[]) array;
                            if (!(objArr instanceof Class[])) {
                                if (objArr instanceof InterfaceC3332d[]) {
                                    l.d(array, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                                    InterfaceC3332d[] interfaceC3332dArr = (InterfaceC3332d[]) array;
                                    ArrayList arrayList4 = new ArrayList(interfaceC3332dArr.length);
                                    for (InterfaceC3332d interfaceC3332d : interfaceC3332dArr) {
                                        arrayList4.add(C0535a3.m(interfaceC3332d));
                                    }
                                    array = arrayList4.toArray(new Class[0]);
                                } else {
                                    array = objArr;
                                }
                            }
                            obj = null;
                        }
                        obj = cls.isInstance(array) ? array : null;
                    }
                }
            }
            if (obj == null) {
                String str = (String) arrayList2.get(i11);
                Class cls2 = (Class) arrayList3.get(i11);
                InterfaceC3332d interfaceC3332dB = l.a(cls2, Class.class) ? D.f23411a.b(InterfaceC3332d.class) : (cls2.isArray() && l.a(cls2.getComponentType(), Class.class)) ? D.f23411a.b(InterfaceC3332d[].class) : C0535a3.p(cls2);
                if (l.a(interfaceC3332dB.getQualifiedName(), D.f23411a.b(Object[].class).getQualifiedName())) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(interfaceC3332dB.getQualifiedName());
                    sb2.append('<');
                    Class<?> componentType = C0535a3.m(interfaceC3332dB).getComponentType();
                    l.e(componentType, "kotlinClass.java.componentType");
                    sb2.append(C0535a3.p(componentType).getQualifiedName());
                    sb2.append('>');
                    qualifiedName = sb2.toString();
                } else {
                    qualifiedName = interfaceC3332dB.getQualifiedName();
                }
                throw new IllegalArgumentException("Argument #" + i11 + ' ' + str + " is not of the required type " + qualifiedName);
            }
            arrayList.add(obj);
            i10++;
            i11 = i12;
        }
    }

    @Override // wf.f
    public final List<Type> getParameterTypes() {
        return this.e;
    }

    @Override // wf.f
    public final Type getReturnType() {
        return this.f29918a;
    }

    public /* synthetic */ C3602a(Class cls, ArrayList arrayList, EnumC0438a enumC0438a) {
        b bVar = b.b;
        ArrayList arrayList2 = new ArrayList(m.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        this(cls, arrayList, enumC0438a, bVar, arrayList2);
    }
}
