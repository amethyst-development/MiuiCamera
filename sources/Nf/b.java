package Nf;

import Bf.InterfaceC0754g;
import Kf.x;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    public static final class a extends Lambda implements InterfaceC2906a<x> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f5839a;
        public final /* synthetic */ Cf.h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g gVar, Cf.h hVar) {
            super(0);
            this.f5839a = gVar;
            this.b = hVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Type inference failed for: r1v1, types: [We.f, java.lang.Object] */
        @Override // lf.InterfaceC2906a
        public final x invoke() {
            g gVar = this.f5839a;
            l.f(gVar, "<this>");
            Cf.h additionalAnnotations = this.b;
            l.f(additionalAnnotations, "additionalAnnotations");
            c cVar = gVar.f5867a;
            return cVar.f5853q.b((x) gVar.d.getValue(), additionalAnnotations);
        }
    }

    public static g a(g gVar, InterfaceC0754g interfaceC0754g, Rf.g gVar2, int i10) {
        if ((i10 & 2) != 0) {
            gVar2 = null;
        }
        l.f(gVar, "<this>");
        return new g(gVar.f5867a, gVar2 != null ? new i(gVar, interfaceC0754g, gVar2, 0) : gVar.b, Ag.a.v(We.g.f9909c, new Nf.a(gVar, interfaceC0754g)));
    }

    public static final g b(g gVar, Cf.h additionalAnnotations) {
        l.f(gVar, "<this>");
        l.f(additionalAnnotations, "additionalAnnotations");
        if (additionalAnnotations.isEmpty()) {
            return gVar;
        }
        return new g(gVar.f5867a, gVar.b, Ag.a.v(We.g.f9909c, new a(gVar, additionalAnnotations)));
    }
}
