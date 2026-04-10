package Of;

import Bg.e;
import Xe.F;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rf.g f6271a;
    public final Lambda b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0081a f6272c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f6273f;

    /* JADX INFO: renamed from: Of.a$a, reason: collision with other inner class name */
    public static final class C0081a extends Lambda implements lf.l<Rf.q, Boolean> {
        public C0081a() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
        /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.internal.n, lf.l] */
        @Override // lf.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke(Rf.q qVar) {
            boolean z4;
            boolean zIsEmpty;
            Rf.q m4 = qVar;
            kotlin.jvm.internal.l.f(m4, "m");
            boolean z7 = false;
            if (((Boolean) a.this.b.invoke(m4)).booleanValue()) {
                if (m4.p().f3559a.isInterface()) {
                    String strB = m4.getName().b();
                    int iHashCode = strB.hashCode();
                    if (iHashCode != -1776922004) {
                        if (iHashCode != -1295482945) {
                            if (iHashCode == 147696667 && strB.equals("hashCode")) {
                                zIsEmpty = ((ArrayList) m4.e()).isEmpty();
                            }
                        } else if (strB.equals("equals")) {
                            Rf.z zVar = (Rf.z) Xe.u.l0(m4.e());
                            Rf.w type = zVar != null ? zVar.getType() : null;
                            Rf.j jVar = type instanceof Rf.j ? (Rf.j) type : null;
                            if (jVar != null) {
                                Rf.i iVarF = jVar.f();
                                if (iVarF instanceof Rf.g) {
                                    zIsEmpty = ((Rf.g) iVarF).c().b().equals("java.lang.Object");
                                }
                            }
                        }
                        zIsEmpty = false;
                    } else if (!strB.equals("toString")) {
                        zIsEmpty = false;
                    }
                    if (zIsEmpty) {
                        z4 = true;
                    }
                    if (!z4) {
                    }
                } else {
                    z4 = false;
                    if (!z4) {
                        z7 = true;
                    }
                }
            }
            return Boolean.valueOf(z7);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: lf.l<? super Rf.p, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.jvm.internal.n, lf.l] */
    /* JADX WARN: Type inference failed for: r5v6, types: [kotlin.jvm.internal.n, lf.l] */
    public a(Rf.g jClass, lf.l<? super Rf.p, Boolean> memberFilter) {
        kotlin.jvm.internal.l.f(jClass, "jClass");
        kotlin.jvm.internal.l.f(memberFilter, "memberFilter");
        this.f6271a = jClass;
        this.b = (Lambda) memberFilter;
        C0081a c0081a = new C0081a();
        this.f6272c = c0081a;
        Bg.e eVarE = Bg.w.E(Xe.u.N(jClass.getMethods()), c0081a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e.a aVar = new e.a(eVarE);
        while (aVar.hasNext()) {
            Object next = aVar.next();
            C1199f name = ((Rf.q) next).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(next);
        }
        this.d = linkedHashMap;
        Bg.e eVarE2 = Bg.w.E(Xe.u.N(this.f6271a.getFields()), this.b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        e.a aVar2 = new e.a(eVarE2);
        while (aVar2.hasNext()) {
            Object next2 = aVar2.next();
            linkedHashMap2.put(((Rf.n) next2).getName(), next2);
        }
        this.e = linkedHashMap2;
        ArrayList arrayListO = this.f6271a.o();
        ?? r52 = this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListO) {
            if (((Boolean) r52.invoke(obj)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        int iH = F.H(Xe.m.y(arrayList2, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iH < 16 ? 16 : iH);
        for (Object obj2 : arrayList2) {
            linkedHashMap3.put(((Rf.v) obj2).getName(), obj2);
        }
        this.f6273f = linkedHashMap3;
    }

    @Override // Of.b
    public final Rf.v a(C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        return (Rf.v) this.f6273f.get(name);
    }

    @Override // Of.b
    public final Set<C1199f> b() {
        Bg.e eVarE = Bg.w.E(Xe.u.N(this.f6271a.getMethods()), this.f6272c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e.a aVar = new e.a(eVarE);
        while (aVar.hasNext()) {
            linkedHashSet.add(((Rf.q) aVar.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // Of.b
    public final Set<C1199f> c() {
        return this.f6273f.keySet();
    }

    @Override // Of.b
    public final Rf.n d(C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        return (Rf.n) this.e.get(name);
    }

    @Override // Of.b
    public final Collection<Rf.q> e(C1199f name) {
        kotlin.jvm.internal.l.f(name, "name");
        List list = (List) this.d.get(name);
        return list != null ? list : Xe.w.f10168a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.n, lf.l] */
    @Override // Of.b
    public final Set<C1199f> f() {
        Bg.e eVarE = Bg.w.E(Xe.u.N(this.f6271a.getFields()), this.b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e.a aVar = new e.a(eVarE);
        while (aVar.hasNext()) {
            linkedHashSet.add(((Rf.n) aVar.next()).getName());
        }
        return linkedHashSet;
    }
}
