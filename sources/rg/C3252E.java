package rg;

import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: rg.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3252E extends Lambda implements lf.l<sg.g, J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f27977a;
    public final /* synthetic */ List<f0> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.i f27978c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3252E(List list, kg.i iVar, Y y10, a0 a0Var, boolean z4) {
        super(1);
        this.f27977a = a0Var;
        this.b = list;
        this.f27978c = iVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final J invoke(sg.g gVar) {
        sg.g kotlinTypeRefiner = gVar;
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        int i10 = C3251D.f27974a;
        C3251D.a(this.f27977a, kotlinTypeRefiner, this.b);
        return null;
    }
}
