package rg;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;
import rg.Z;
import sg.InterfaceC3354b;

/* JADX INFO: renamed from: rg.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3259f extends Lambda implements lf.l<Z.a, We.s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f28009a;
    public final /* synthetic */ Z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3354b f28010c;
    public final /* synthetic */ ug.h d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3259f(ArrayList arrayList, Z z4, InterfaceC3354b interfaceC3354b, ug.h hVar) {
        super(1);
        this.f28009a = arrayList;
        this.b = z4;
        this.f28010c = interfaceC3354b;
        this.d = hVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final We.s invoke(Z.a aVar) {
        Z.a runForkingPoint = aVar;
        kotlin.jvm.internal.l.f(runForkingPoint, "$this$runForkingPoint");
        Iterator it = this.f28009a.iterator();
        while (it.hasNext()) {
            runForkingPoint.a(new C3258e(this.b, this.f28010c, (ug.h) it.next(), this.d));
        }
        return We.s.f9920a;
    }
}
