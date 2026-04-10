package V6;

import A.N;
import U6.c;
import a7.q;
import b7.i;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.EnumMap;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public class k extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U6.c f8989c;

    public k(J6.i iVar, a7.o oVar, U6.c cVar) {
        super(iVar, oVar);
        this.f8989c = cVar;
    }

    @Override // U6.f
    public String a(Object obj) {
        return f(obj, obj.getClass(), this.f9000a);
    }

    @Override // U6.f
    public final String b() {
        return "class name used as type id";
    }

    @Override // U6.f
    public final String c(Class cls, Object obj) {
        return f(obj, cls, this.f9000a);
    }

    @Override // U6.f
    public final J6.i d(J6.g gVar, String str) throws IOException {
        return g(gVar, str);
    }

    public final String f(Object obj, Class<?> cls, a7.o oVar) {
        Class<?> declaringClass;
        Class<?> declaringClass2;
        Annotation[] annotationArr = b7.i.f11433a;
        if (Enum.class.isAssignableFrom(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (!name.startsWith("java.util.")) {
            if (name.indexOf(36) < 0 || b7.i.p(cls) == null) {
                return name;
            }
            J6.i iVar = this.b;
            return b7.i.p(iVar.f3983a) == null ? iVar.f3983a.getName() : name;
        }
        if (obj instanceof EnumSet) {
            EnumSet enumSet = (EnumSet) obj;
            if (enumSet.isEmpty()) {
                i.b bVar = i.b.e;
                Field field = bVar.f11437a;
                if (field == null) {
                    throw new IllegalStateException("Cannot figure out type parameter for `EnumSet` (odd JDK platform?), problem: " + bVar.f11438c);
                }
                try {
                    declaringClass2 = (Class) field.get(enumSet);
                } catch (Exception e) {
                    throw new IllegalArgumentException(e);
                }
            } else {
                declaringClass2 = ((Enum) enumSet.iterator().next()).getDeclaringClass();
            }
            return oVar.g(oVar.d(null, declaringClass2, a7.o.f10750f), EnumSet.class).O();
        }
        if (!(obj instanceof EnumMap)) {
            return name;
        }
        EnumMap enumMap = (EnumMap) obj;
        if (enumMap.isEmpty()) {
            i.b bVar2 = i.b.e;
            Field field2 = bVar2.b;
            if (field2 == null) {
                throw new IllegalStateException("Cannot figure out type parameter for `EnumMap` (odd JDK platform?), problem: " + bVar2.d);
            }
            try {
                declaringClass = (Class) field2.get(enumMap);
            } catch (Exception e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            declaringClass = ((Enum) enumMap.keySet().iterator().next()).getDeclaringClass();
        }
        a7.n nVar = a7.o.f10750f;
        return oVar.i(EnumMap.class, oVar.d(null, declaringClass, nVar), oVar.d(null, Object.class, nVar)).O();
    }

    public J6.i g(J6.g gVar, String str) throws IOException {
        J6.i iVarJ;
        gVar.getClass();
        int iIndexOf = str.indexOf(60);
        c.b bVar = c.b.b;
        J6.i iVar = this.b;
        U6.c cVar = this.f8989c;
        if (iIndexOf > 0) {
            str.substring(0, iIndexOf);
            if (cVar.b() == bVar) {
                throw gVar.J(iVar, str, "Configured `PolymorphicTypeValidator` (of type " + b7.i.f(cVar) + ") denied resolution");
            }
            a7.q qVar = gVar.e().f10768c;
            qVar.getClass();
            q.a aVar = new q.a(str.trim());
            iVarJ = qVar.b(aVar);
            if (aVar.hasMoreTokens()) {
                throw a7.q.a(aVar, "Unexpected tokens after complete type");
            }
            if (!iVarJ.C(iVar.f3983a)) {
                throw gVar.J(iVar, str, "Not a subtype");
            }
        } else {
            if (cVar.b() == bVar) {
                throw gVar.J(iVar, str, "Configured `PolymorphicTypeValidator` (of type " + b7.i.f(cVar) + ") denied resolution");
            }
            try {
                Class<?> clsL = gVar.e().l(str);
                if (!iVar.D(clsL)) {
                    throw gVar.J(iVar, str, "Not a subtype");
                }
                iVarJ = gVar.f3950c.b.f4760a.j(iVar, clsL, false);
            } catch (ClassNotFoundException unused) {
                iVarJ = null;
            } catch (Exception e) {
                throw gVar.J(iVar, str, N.g("problem: (", e.getClass().getName(), ") ", b7.i.i(e)));
            }
        }
        if (iVarJ != null) {
            return iVarJ;
        }
        gVar.D(iVar, str, "no such class found");
        return null;
    }
}
