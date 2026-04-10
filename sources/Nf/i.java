package Nf;

import Bf.InterfaceC0759l;
import Bf.Z;
import Of.z;
import Rf.x;
import Rf.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5870a;
    public final InterfaceC0759l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5871c;
    public final LinkedHashMap d;
    public final qg.h<x, z> e;

    public i(g c6, InterfaceC0759l interfaceC0759l, y typeParameterOwner, int i10) {
        l.f(c6, "c");
        l.f(typeParameterOwner, "typeParameterOwner");
        this.f5870a = c6;
        this.b = interfaceC0759l;
        this.f5871c = i10;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i11));
            i11++;
        }
        this.d = linkedHashMap;
        this.e = this.f5870a.f5867a.f5840a.b(new h(this));
    }

    @Override // Nf.k
    public final Z a(x javaTypeParameter) {
        l.f(javaTypeParameter, "javaTypeParameter");
        z zVarInvoke = this.e.invoke(javaTypeParameter);
        return zVarInvoke != null ? zVarInvoke : this.f5870a.b.a(javaTypeParameter);
    }
}
