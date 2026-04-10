package bg;

import A.P;
import bg.AbstractC1376a;
import bg.C1381f;
import bg.C1382g;
import bg.C1384i;
import bg.C1386k;
import bg.C1396u;
import bg.EnumC1399x;
import bg.InterfaceC1391p;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: bg.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1383h extends AbstractC1376a implements Serializable {

    /* JADX INFO: renamed from: bg.h$a */
    public static abstract class a<MessageType extends AbstractC1383h, BuilderType extends a> extends AbstractC1376a.AbstractC0190a<BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AbstractC1378c f11517a = AbstractC1378c.f11501a;

        /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
        @Override // 
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public abstract BuilderType e(MessageType messagetype);
    }

    /* JADX INFO: renamed from: bg.h$b */
    public static abstract class b<MessageType extends c<MessageType>, BuilderType extends b<MessageType, BuilderType>> extends a<MessageType, BuilderType> implements InterfaceC1392q {
        public C1382g<d> b = C1382g.d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11518c;

        /* JADX DEBUG: Type inference failed for r0v8. Raw type applied. Possible types: bg.g<FieldDescriptorType extends bg.g$a<FieldDescriptorType>>, bg.g<bg.h$d> */
        public final void g(MessageType messagetype) {
            C1395t c1395t;
            if (!this.f11518c) {
                this.b = this.b.clone();
                this.f11518c = true;
            }
            C1382g<d> c1382g = this.b;
            C1382g<d> c1382g2 = messagetype.f11519a;
            c1382g.getClass();
            int i10 = 0;
            while (true) {
                int size = c1382g2.f11515a.b.size();
                c1395t = c1382g2.f11515a;
                if (i10 >= size) {
                    break;
                }
                c1382g.h(c1395t.b.get(i10));
                i10++;
            }
            Iterator<Map.Entry<Object, Object>> it = c1395t.d().iterator();
            while (it.hasNext()) {
                c1382g.h((Map.Entry) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: bg.h$d */
    public static final class d implements C1382g.a<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11521a;
        public final EnumC1399x b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f11522c;

        public d(int i10, EnumC1399x enumC1399x, boolean z4) {
            this.f11521a = i10;
            this.b = enumC1399x;
            this.f11522c = z4;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f11521a - ((d) obj).f11521a;
        }

        @Override // bg.C1382g.a
        public final a g(InterfaceC1391p.a aVar, InterfaceC1391p interfaceC1391p) {
            return ((a) aVar).e((AbstractC1383h) interfaceC1391p);
        }

        @Override // bg.C1382g.a
        public final EnumC1400y getLiteJavaType() {
            return this.b.f11558a;
        }

        @Override // bg.C1382g.a
        public final EnumC1399x getLiteType() {
            return this.b;
        }

        @Override // bg.C1382g.a
        public final int getNumber() {
            return this.f11521a;
        }

        @Override // bg.C1382g.a
        public final boolean isPacked() {
            return false;
        }

        @Override // bg.C1382g.a
        public final boolean isRepeated() {
            return this.f11522c;
        }
    }

    /* JADX INFO: renamed from: bg.h$e */
    public static class e<ContainingType extends InterfaceC1391p, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f11523a;
        public final Type b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC1383h f11524c;
        public final d d;
        public final Method e;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        public e(c cVar, Object obj, AbstractC1383h abstractC1383h, d dVar, Class cls) {
            if (cVar == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (dVar.b == EnumC1399x.f11555f && abstractC1383h == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f11523a = cVar;
            this.b = obj;
            this.f11524c = abstractC1383h;
            this.d = dVar;
            if (!C1384i.a.class.isAssignableFrom(cls)) {
                this.e = null;
                return;
            }
            try {
                this.e = cls.getMethod("valueOf", Integer.TYPE);
            } catch (NoSuchMethodException e) {
                String name = cls.getName();
                throw new RuntimeException(P.f(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e);
            }
        }

        public final Object a(Object obj) {
            if (this.d.b.f11558a != EnumC1400y.ENUM) {
                return obj;
            }
            try {
                return this.e.invoke(null, (Integer) obj);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }

        public final Object b(Object obj) {
            return this.d.b.f11558a == EnumC1400y.ENUM ? Integer.valueOf(((C1384i.a) obj).getNumber()) : obj;
        }
    }

    public static e b(c cVar, AbstractC1383h abstractC1383h, int i10, EnumC1399x.c cVar2, Class cls) {
        return new e(cVar, Collections.emptyList(), abstractC1383h, new d(i10, cVar2, true), cls);
    }

    public static e c(c cVar, Serializable serializable, AbstractC1383h abstractC1383h, int i10, EnumC1399x enumC1399x, Class cls) {
        return new e(cVar, serializable, abstractC1383h, new d(i10, enumC1399x, false), cls);
    }

    /* JADX INFO: renamed from: bg.h$c */
    public static abstract class c<MessageType extends c<MessageType>> extends AbstractC1383h implements InterfaceC1392q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1382g<d> f11519a;

        /* JADX INFO: renamed from: bg.h$c$a */
        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<Map.Entry<d, Object>> f11520a;
            public Map.Entry<d, Object> b;

            public a(c cVar) {
                Iterator<Map.Entry<d, Object>> it;
                C1382g<d> c1382g = cVar.f11519a;
                boolean z4 = c1382g.f11516c;
                C1395t c1395t = c1382g.f11515a;
                if (z4) {
                    Iterator<Map.Entry<K, Object>> it2 = ((C1396u.d) c1395t.entrySet()).iterator();
                    C1386k.b bVar = new C1386k.b();
                    bVar.f11528a = it2;
                    it = bVar;
                } else {
                    it = ((C1396u.d) c1395t.entrySet()).iterator();
                }
                this.f11520a = it;
                if (it.hasNext()) {
                    this.b = it.next();
                }
            }

            public final void a(int i10, C1380e c1380e) throws IOException {
                while (true) {
                    Map.Entry<d, Object> entry = this.b;
                    if (entry == null || entry.getKey().f11521a >= i10) {
                        return;
                    }
                    d key = this.b.getKey();
                    Object value = this.b.getValue();
                    C1382g c1382g = C1382g.d;
                    EnumC1399x enumC1399x = key.b;
                    int i11 = key.f11521a;
                    if (key.f11522c) {
                        Iterator it = ((List) value).iterator();
                        while (it.hasNext()) {
                            C1382g.l(c1380e, enumC1399x, i11, it.next());
                        }
                    } else if (value instanceof C1386k) {
                        C1382g.l(c1380e, enumC1399x, i11, ((C1386k) value).a());
                    } else {
                        C1382g.l(c1380e, enumC1399x, i11, value);
                    }
                    Iterator<Map.Entry<d, Object>> it2 = this.f11520a;
                    if (it2.hasNext()) {
                        this.b = it2.next();
                    } else {
                        this.b = null;
                    }
                }
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public c() {
            this.f11519a = new C1382g<>();
        }

        public final boolean d() {
            int i10 = 0;
            while (true) {
                C1395t c1395t = this.f11519a.f11515a;
                if (i10 >= c1395t.b.size()) {
                    Iterator<Map.Entry<Object, Object>> it = c1395t.d().iterator();
                    while (it.hasNext()) {
                        if (!C1382g.f(it.next())) {
                            return false;
                        }
                    }
                    return true;
                }
                if (!C1382g.f(c1395t.b.get(i10))) {
                    return false;
                }
                i10++;
            }
        }

        public final int e() {
            C1395t c1395t;
            int i10 = 0;
            int iD = 0;
            while (true) {
                c1395t = this.f11519a.f11515a;
                if (i10 >= c1395t.b.size()) {
                    break;
                }
                C1396u<K, V>.b bVar = c1395t.b.get(i10);
                iD += C1382g.d((C1382g.a) bVar.getKey(), bVar.getValue());
                i10++;
            }
            for (Map.Entry<Object, Object> entry : c1395t.d()) {
                iD += C1382g.d((C1382g.a) entry.getKey(), entry.getValue());
            }
            return iD;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: bg.h$e<MessageType extends bg.h$c<MessageType>, Type> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [Type, java.util.ArrayList] */
        public final <Type> Type f(e<MessageType, Type> eVar) {
            k(eVar);
            C1382g<d> c1382g = this.f11519a;
            d dVar = eVar.d;
            Type type = (Type) c1382g.e(dVar);
            if (type == null) {
                return eVar.b;
            }
            if (!dVar.f11522c) {
                return (Type) eVar.a(type);
            }
            if (dVar.b.f11558a != EnumC1400y.ENUM) {
                return type;
            }
            ?? r02 = (Type) new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                r02.add(eVar.a(it.next()));
            }
            return r02;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: bg.h$e<MessageType extends bg.h$c<MessageType>, Type> */
        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean g(e<MessageType, Type> eVar) {
            k(eVar);
            C1382g<d> c1382g = this.f11519a;
            c1382g.getClass();
            d dVar = eVar.d;
            if (dVar.f11522c) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return c1382g.f11515a.get(dVar) != null;
        }

        public final void i() {
            this.f11519a.g();
        }

        /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean j(C1379d c1379d, C1380e c1380e, C1381f c1381f, int i10) throws IOException {
            boolean z4;
            boolean z7;
            Object objBuild;
            InterfaceC1391p interfaceC1391p;
            InterfaceC1391p defaultInstanceForType = getDefaultInstanceForType();
            int i11 = i10 & 7;
            c1381f.getClass();
            e<?, ?> eVar = c1381f.f11513a.get(new C1381f.a(i10 >>> 3, defaultInstanceForType));
            if (eVar == null) {
                z7 = false;
                z4 = true;
            } else {
                d dVar = eVar.d;
                EnumC1399x enumC1399x = dVar.b;
                C1382g c1382g = C1382g.d;
                if (i11 == enumC1399x.b) {
                    z4 = false;
                    z7 = false;
                } else if (dVar.f11522c && enumC1399x.a() && i11 == 2) {
                    z4 = false;
                    z7 = true;
                }
            }
            if (z4) {
                return c1379d.q(i10, c1380e);
            }
            InterfaceC1391p.a aVarNewBuilderForType = null;
            C1382g<d> c1382g2 = this.f11519a;
            if (z7) {
                int iD = c1379d.d(c1379d.k());
                d dVar2 = eVar.d;
                if (dVar2.b != EnumC1399x.f11556g) {
                    while (c1379d.b() > 0) {
                        c1382g2.a(dVar2, C1382g.i(c1379d, dVar2.b));
                    }
                } else if (c1379d.b() > 0) {
                    c1379d.k();
                    throw null;
                }
                c1379d.c(iD);
                return true;
            }
            int iOrdinal = eVar.d.b.f11558a.ordinal();
            d dVar3 = eVar.d;
            if (iOrdinal == 7) {
                c1379d.k();
                dVar3.getClass();
                throw null;
            }
            if (iOrdinal != 8) {
                objBuild = C1382g.i(c1379d, dVar3.b);
            } else {
                if (!dVar3.f11522c && (interfaceC1391p = (InterfaceC1391p) c1382g2.e(dVar3)) != null) {
                    aVarNewBuilderForType = interfaceC1391p.toBuilder();
                }
                if (aVarNewBuilderForType == null) {
                    aVarNewBuilderForType = eVar.f11524c.newBuilderForType();
                }
                if (dVar3.b == EnumC1399x.e) {
                    int i12 = c1379d.f11510i;
                    if (i12 >= 64) {
                        throw new C1385j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    c1379d.f11510i = i12 + 1;
                    aVarNewBuilderForType.h(c1379d, c1381f);
                    c1379d.a((dVar3.f11521a << 3) | 4);
                    c1379d.f11510i--;
                } else {
                    int iK = c1379d.k();
                    if (c1379d.f11510i >= 64) {
                        throw new C1385j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    int iD2 = c1379d.d(iK);
                    c1379d.f11510i++;
                    aVarNewBuilderForType.h(c1379d, c1381f);
                    c1379d.a(0);
                    c1379d.f11510i--;
                    c1379d.c(iD2);
                }
                objBuild = aVarNewBuilderForType.build();
            }
            if (dVar3.f11522c) {
                c1382g2.a(dVar3, eVar.b(objBuild));
                return true;
            }
            c1382g2.j(dVar3, eVar.b(objBuild));
            return true;
        }

        public final void k(e<MessageType, ?> eVar) {
            if (eVar.f11523a != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public c(b<MessageType, ?> bVar) {
            bVar.b.g();
            bVar.f11518c = false;
            this.f11519a = bVar.b;
        }
    }
}
