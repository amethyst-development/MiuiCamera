package Nf;

import Bf.InterfaceC0759l;
import Of.z;
import Rf.x;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends Lambda implements l<x, z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f5869a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f5869a = iVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Type inference failed for: r2v1, types: [We.f, java.lang.Object] */
    @Override // lf.l
    public final z invoke(x xVar) {
        x typeParameter = xVar;
        kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
        i iVar = this.f5869a;
        Integer num = (Integer) iVar.d.get(typeParameter);
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        g gVar = iVar.f5870a;
        kotlin.jvm.internal.l.f(gVar, "<this>");
        g gVar2 = new g(gVar.f5867a, iVar, gVar.f5868c);
        InterfaceC0759l interfaceC0759l = iVar.b;
        return new z(b.b(gVar2, interfaceC0759l.getAnnotations()), typeParameter, iVar.f5871c + iIntValue, interfaceC0759l);
    }
}
