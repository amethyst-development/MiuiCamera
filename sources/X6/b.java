package X6;

import J6.AbstractC0891a;
import K6.f;
import R6.AbstractC1040b;
import R6.C1042d;
import Z6.A;
import Z6.B;
import Z6.C;
import Z6.C1134e;
import Z6.C1137h;
import Z6.C1138i;
import Z6.C1140k;
import Z6.C1144o;
import Z6.C1147s;
import Z6.C1149u;
import Z6.C1150v;
import Z6.C1152x;
import Z6.C1153y;
import Z6.G;
import Z6.J;
import Z6.K;
import Z6.L;
import Z6.M;
import Z6.O;
import Z6.Q;
import Z6.S;
import Z6.V;
import Z6.X;
import Z6.Y;
import Z6.z;
import b7.C1359e;
import java.io.File;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends p implements Serializable {
    public static final HashMap<String, J6.n<?>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, Class<? extends J6.n<?>>> f10046c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L6.r f10047a;

    static {
        HashMap<String, Class<? extends J6.n<?>>> map = new HashMap<>();
        HashMap<String, J6.n<?>> map2 = new HashMap<>();
        map2.put(String.class.getName(), new S(String.class));
        V v2 = V.f10443c;
        map2.put(StringBuffer.class.getName(), v2);
        map2.put(StringBuilder.class.getName(), v2);
        map2.put(Character.class.getName(), v2);
        map2.put(Character.TYPE.getName(), v2);
        map2.put(Integer.class.getName(), new A(Integer.class));
        Class cls = Integer.TYPE;
        map2.put(cls.getName(), new A(cls));
        map2.put(Long.class.getName(), new B(Long.class));
        Class cls2 = Long.TYPE;
        map2.put(cls2.getName(), new B(cls2));
        String name = Byte.class.getName();
        z zVar = z.f10490c;
        map2.put(name, zVar);
        map2.put(Byte.TYPE.getName(), zVar);
        String name2 = Short.class.getName();
        C c6 = C.f10423c;
        map2.put(name2, c6);
        map2.put(Short.TYPE.getName(), c6);
        map2.put(Double.class.getName(), new C1152x(Double.class));
        Class cls3 = Double.TYPE;
        map2.put(cls3.getName(), new C1152x(cls3));
        String name3 = Float.class.getName();
        C1153y c1153y = C1153y.f10489c;
        map2.put(name3, c1153y);
        map2.put(Float.TYPE.getName(), c1153y);
        map2.put(Boolean.TYPE.getName(), new C1134e(true));
        map2.put(Boolean.class.getName(), new C1134e(false));
        map2.put(BigInteger.class.getName(), new C1150v(BigInteger.class));
        map2.put(BigDecimal.class.getName(), new C1150v(BigDecimal.class));
        map2.put(Calendar.class.getName(), C1137h.f10460f);
        map2.put(Date.class.getName(), C1140k.f10461f);
        HashMap map3 = new HashMap();
        map3.put(URL.class, new V(URL.class, 0));
        map3.put(URI.class, new V(URI.class, 0));
        map3.put(Currency.class, new V(Currency.class, 0));
        map3.put(UUID.class, new Y(null));
        map3.put(Pattern.class, new V(Pattern.class, 0));
        map3.put(Locale.class, new V(Locale.class, 0));
        map3.put(AtomicBoolean.class, K.class);
        map3.put(AtomicInteger.class, L.class);
        map3.put(AtomicLong.class, M.class);
        map3.put(File.class, C1144o.class);
        map3.put(Class.class, C1138i.class);
        C1149u c1149u = C1149u.f10486c;
        map3.put(Void.class, c1149u);
        map3.put(Void.TYPE, c1149u);
        for (Map.Entry entry : map3.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof J6.n) {
                map2.put(((Class) entry.getKey()).getName(), (J6.n) value);
            } else {
                map.put(((Class) entry.getKey()).getName(), (Class) value);
            }
        }
        map.put(b7.C.class.getName(), X.class);
        b = map2;
        f10046c = map;
    }

    public b(L6.r rVar) {
        this.f10047a = rVar == null ? new L6.r(null, null, null) : rVar;
    }

    public static InterfaceC3694r.b a(J6.C c6, R6.q qVar, J6.i iVar, Class cls) throws J6.k {
        InterfaceC3694r.a aVar;
        InterfaceC3694r.b bVar;
        InterfaceC3694r.b bVarJ;
        J6.A a10 = c6.f3931a;
        InterfaceC3694r.b bVarB = a10.f4795g.b;
        AbstractC0891a abstractC0891a = qVar.d;
        if (abstractC0891a != null && (bVarJ = abstractC0891a.J(qVar.e)) != null) {
            bVarB = bVarB.b(bVarJ);
        }
        InterfaceC3694r.b bVar2 = a10.e(cls).f4771a;
        if (bVar2 != null) {
            bVarB = bVar2;
        }
        InterfaceC3694r.b bVar3 = a10.e(iVar.f3983a).f4771a;
        if (bVar3 == null) {
            bVar3 = null;
        }
        if (bVar3 == null) {
            return bVarB;
        }
        InterfaceC3694r.a aVar2 = bVar3.f30295a;
        int iOrdinal = aVar2.ordinal();
        Class<?> cls2 = bVarB.f30296c;
        InterfaceC3694r.a aVar3 = bVarB.f30295a;
        if (iOrdinal == 5) {
            InterfaceC3694r.a aVar4 = InterfaceC3694r.a.f30293g;
            Class<?> cls3 = bVar3.d;
            if (cls3 == null || cls3 == Void.class) {
                cls3 = null;
                aVar = aVar4;
            } else {
                aVar = InterfaceC3694r.a.f30292f;
            }
            if (cls2 == Void.class) {
                cls2 = null;
            }
            Class<?> cls4 = cls3 != Void.class ? cls3 : null;
            bVar = (aVar3 == aVar4 && aVar == aVar4 && cls2 == null && cls4 == null) ? InterfaceC3694r.b.e : new InterfaceC3694r.b(aVar3, aVar, cls2, cls4);
        } else {
            if (iOrdinal == 6 || aVar2 == bVarB.b) {
                return bVarB;
            }
            bVar = new InterfaceC3694r.b(aVar3, aVar2, cls2, bVarB.d);
        }
        return bVar;
    }

    public static J6.n e(J6.C c6, AbstractC1040b abstractC1040b) throws J6.k {
        Object objV = c6.f3931a.d().V(abstractC1040b);
        if (objV == null) {
            return null;
        }
        J6.n<Object> nVarG = c6.G(abstractC1040b, objV);
        Object objR = c6.f3931a.d().R(abstractC1040b);
        b7.k kVarC = objR != null ? c6.c(objR) : null;
        if (kVarC == null) {
            return nVarG;
        }
        c6.e();
        return new J(kVarC, kVarC.getOutputType(), nVarG);
    }

    public static boolean f(J6.A a10, R6.q qVar) {
        f.b bVarU = a10.d().U(qVar.e);
        return (bVarU == null || bVarU == f.b.f4255c) ? a10.k(J6.p.USE_STATIC_TYPING) : bVarU == f.b.b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v26, resolved type: T8.c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n b(J6.C c6, J6.i iVar) throws J6.k {
        J6.n nVarG;
        R6.j jVarF;
        J6.n aVar;
        J6.n aVar2;
        J6.A a10 = c6.f3931a;
        R6.q qVarQ = a10.q(iVar);
        L6.r rVar = this.f10047a;
        q[] qVarArr = rVar.b;
        if (qVarArr.length > 0) {
            nVarG = null;
            int i10 = 0;
            while (true) {
                if (i10 >= qVarArr.length) {
                    break;
                }
                if (i10 >= qVarArr.length) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 + 1;
                J6.n nVarA = qVarArr[i10].a(a10, iVar, qVarQ);
                if (nVarA != null) {
                    nVarG = nVarA;
                    break;
                }
                i10 = i11;
                nVarG = nVarA;
            }
        } else {
            nVarG = null;
        }
        if (nVarG == null) {
            AbstractC0891a abstractC0891aD = c6.f3931a.d();
            C1042d c1042d = qVarQ.e;
            Object objS = abstractC0891aD.s(c1042d);
            nVarG = objS != null ? c6.G(c1042d, objS) : null;
            if (nVarG == null) {
                O.d dVar = O.f10438a;
                Class<?> cls = iVar.f3983a;
                if (cls == null || cls == Object.class) {
                    nVarG = new O.b();
                } else if (cls == String.class) {
                    nVarG = O.f10438a;
                } else {
                    Class<?> clsG = cls.isPrimitive() ? b7.i.G(cls) : cls;
                    if (clsG == Integer.class) {
                        aVar2 = new O.a(5, clsG);
                    } else if (clsG == Long.class) {
                        aVar2 = new O.a(6, clsG);
                    } else if (clsG.isPrimitive() || Number.class.isAssignableFrom(clsG)) {
                        aVar2 = new O.a(8, clsG);
                    } else if (clsG == Class.class) {
                        aVar2 = new O.a(3, clsG);
                    } else if (Date.class.isAssignableFrom(clsG)) {
                        aVar2 = new O.a(1, clsG);
                    } else if (Calendar.class.isAssignableFrom(clsG)) {
                        aVar2 = new O.a(2, clsG);
                    } else if (clsG == UUID.class) {
                        aVar2 = new O.a(8, clsG);
                    } else if (clsG == byte[].class) {
                        aVar2 = new O.a(7, clsG);
                    } else {
                        nVarG = null;
                    }
                    nVarG = aVar2;
                }
                if (nVarG == null) {
                    R6.C c10 = qVarQ.b;
                    if (c10 != null) {
                        if (!c10.f8174i) {
                            c10.g();
                        }
                        LinkedList<R6.j> linkedList = c10.f8182q;
                        if (linkedList == null) {
                            jVarF = null;
                        } else {
                            if (linkedList.size() > 1) {
                                c10.h("Multiple 'as-key' properties defined (%s vs %s)", c10.f8182q.get(0), c10.f8182q.get(1));
                                throw null;
                            }
                            jVarF = c10.f8182q.get(0);
                        }
                        if (jVarF == null) {
                            jVarF = qVarQ.f();
                        }
                        if (jVarF != null) {
                            J6.n nVarB = b(c6, jVarF.f());
                            if (a10.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                                b7.i.e(jVarF.j(), a10.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                            }
                            nVarG = new C1147s(jVarF, null, nVarB);
                        } else if (cls == null) {
                            aVar = new O.a(8, cls);
                            nVarG = aVar;
                        } else if (cls == Enum.class) {
                            aVar = new O.b();
                            nVarG = aVar;
                        } else {
                            Annotation[] annotationArr = b7.i.f11433a;
                            if (Enum.class.isAssignableFrom(cls)) {
                                nVarG = new O.c(cls, b7.m.a(a10, cls));
                            }
                            aVar = new O.a(8, cls);
                            nVarG = aVar;
                        }
                    }
                }
            }
        }
        if (rVar.a()) {
            C1359e c1359eB = rVar.b();
            while (c1359eB.hasNext()) {
                ((g) c1359eB.next()).getClass();
            }
        }
        return nVarG;
    }

    public final U6.h c(J6.A a10, J6.i iVar) {
        ArrayList arrayList;
        R6.q qVarJ = a10.j(iVar.f3983a);
        AbstractC0891a abstractC0891aD = a10.d();
        C1042d c1042d = qVarJ.e;
        U6.g gVarZ = abstractC0891aD.Z(iVar, a10, c1042d);
        if (gVarZ == null) {
            a10.b.getClass();
            arrayList = null;
            gVarZ = null;
        } else {
            a10.d.getClass();
            AbstractC0891a abstractC0891aD2 = a10.d();
            HashMap map = new HashMap();
            V6.n.a(c1042d, new U6.b(c1042d.b, null), a10, abstractC0891aD2, map);
            arrayList = new ArrayList(map.values());
        }
        if (gVarZ == null) {
            return null;
        }
        return gVarZ.b(a10, iVar, arrayList);
    }

    public final Q d(J6.C c6, J6.i iVar, R6.q qVar) throws J6.k {
        if (J6.m.class.isAssignableFrom(iVar.f3983a)) {
            return G.f10434c;
        }
        R6.j jVarF = qVar.f();
        if (jVarF == null) {
            return null;
        }
        J6.A a10 = c6.f3931a;
        a10.getClass();
        boolean zK = a10.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS);
        J6.A a11 = c6.f3931a;
        if (zK) {
            b7.i.e(jVarF.j(), a11.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        J6.i iVarF = jVarF.f();
        J6.n nVarE = e(c6, jVarF);
        if (nVarE == null) {
            nVarE = (J6.n) iVarF.f3984c;
        }
        U6.h hVarC = (U6.h) iVarF.d;
        if (hVarC == null) {
            hVarC = c(a11, iVarF);
        }
        return new C1147s(jVarF, hVarC, nVarE);
    }
}
