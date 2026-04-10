package Nf;

import Bf.InterfaceC0754g;
import Kf.x;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Lambda implements InterfaceC2906a<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f5838a;
    public final /* synthetic */ InterfaceC0754g b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, InterfaceC0754g interfaceC0754g) {
        super(0);
        this.f5838a = gVar;
        this.b = interfaceC0754g;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Type inference failed for: r2v2, types: [We.f, java.lang.Object] */
    @Override // lf.InterfaceC2906a
    public final x invoke() {
        Cf.h additionalAnnotations = this.b.getAnnotations();
        g gVar = this.f5838a;
        l.f(gVar, "<this>");
        l.f(additionalAnnotations, "additionalAnnotations");
        c cVar = gVar.f5867a;
        return cVar.f5853q.b((x) gVar.d.getValue(), additionalAnnotations);
    }
}
