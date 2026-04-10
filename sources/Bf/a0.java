package Bf;

import hg.C2718b;
import hg.C2720d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import tg.C3393i;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 {

    public static final class a extends Lambda implements lf.l<InterfaceC0758k, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1205a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(InterfaceC0758k interfaceC0758k) {
            InterfaceC0758k it = interfaceC0758k;
            kotlin.jvm.internal.l.f(it, "it");
            return Boolean.valueOf(it instanceof InterfaceC0748a);
        }
    }

    public static final class b extends Lambda implements lf.l<InterfaceC0758k, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f1206a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(InterfaceC0758k interfaceC0758k) {
            InterfaceC0758k it = interfaceC0758k;
            kotlin.jvm.internal.l.f(it, "it");
            return Boolean.valueOf(!(it instanceof InterfaceC0757j));
        }
    }

    public static final class c extends Lambda implements lf.l<InterfaceC0758k, Bg.h<? extends Z>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f1207a = new c(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Bg.h<? extends Z> invoke(InterfaceC0758k interfaceC0758k) {
            InterfaceC0758k it = interfaceC0758k;
            kotlin.jvm.internal.l.f(it, "it");
            List<Z> typeParameters = ((InterfaceC0748a) it).getTypeParameters();
            kotlin.jvm.internal.l.e(typeParameters, "it as CallableDescriptor).typeParameters");
            return Xe.u.N(typeParameters);
        }
    }

    public static final K a(rg.J j10, InterfaceC0756i interfaceC0756i, int i10) {
        if (interfaceC0756i == null || C3393i.f(interfaceC0756i)) {
            return null;
        }
        int size = interfaceC0756i.n().size() + i10;
        if (interfaceC0756i.q()) {
            List<rg.f0> listSubList = j10.B0().subList(i10, size);
            InterfaceC0758k interfaceC0758kD = interfaceC0756i.d();
            return new K(interfaceC0756i, listSubList, a(j10, interfaceC0758kD instanceof InterfaceC0756i ? (InterfaceC0756i) interfaceC0758kD : null, size));
        }
        if (size != j10.B0().size()) {
            dg.i.o(interfaceC0756i);
        }
        return new K(interfaceC0756i, j10.B0().subList(i10, j10.B0().size()), null);
    }

    public static final List<Z> b(InterfaceC0756i interfaceC0756i) {
        List<Z> parameters;
        Object next;
        rg.a0 a0VarI;
        kotlin.jvm.internal.l.f(interfaceC0756i, "<this>");
        List<Z> declaredTypeParameters = interfaceC0756i.n();
        kotlin.jvm.internal.l.e(declaredTypeParameters, "declaredTypeParameters");
        if (!interfaceC0756i.q() && !(interfaceC0756i.d() instanceof InterfaceC0748a)) {
            return declaredTypeParameters;
        }
        int i10 = C2718b.f22506a;
        C2720d c2720d = C2720d.f22509a;
        Bg.h hVarD = Bg.w.D(Bg.q.B(c2720d, interfaceC0756i), 1);
        a predicate = a.f1205a;
        kotlin.jvm.internal.l.f(predicate, "predicate");
        List listK = Bg.w.K(Bg.w.H(Bg.w.E(new Bg.x(hVarD, predicate), b.f1206a), c.f1207a));
        Iterator it = Bg.w.D(Bg.q.B(c2720d, interfaceC0756i), 1).iterator();
        while (true) {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next instanceof InterfaceC0752e) {
                break;
            }
        }
        InterfaceC0752e interfaceC0752e = (InterfaceC0752e) next;
        if (interfaceC0752e != null && (a0VarI = interfaceC0752e.i()) != null) {
            parameters = a0VarI.getParameters();
        }
        if (parameters == null) {
            parameters = Xe.w.f10168a;
        }
        if (listK.isEmpty() && parameters.isEmpty()) {
            List<Z> declaredTypeParameters2 = interfaceC0756i.n();
            kotlin.jvm.internal.l.e(declaredTypeParameters2, "declaredTypeParameters");
            return declaredTypeParameters2;
        }
        ArrayList<Z> arrayListH0 = Xe.u.h0(listK, parameters);
        ArrayList arrayList = new ArrayList(Xe.m.y(arrayListH0, 10));
        for (Z it2 : arrayListH0) {
            kotlin.jvm.internal.l.e(it2, "it");
            arrayList.add(new C0750c(it2, interfaceC0756i, declaredTypeParameters.size()));
        }
        return Xe.u.h0(declaredTypeParameters, arrayList);
    }
}
