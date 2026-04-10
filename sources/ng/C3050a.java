package ng;

import ag.C1196c;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Lambda;
import og.C3112a;
import og.c;

/* JADX INFO: renamed from: ng.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3050a extends Lambda implements lf.l<C1196c, Bf.E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3051b f26839a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3050a(AbstractC3051b abstractC3051b) {
        super(1);
        this.f26839a = abstractC3051b;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Bf.E invoke(C1196c c1196c) throws IOException {
        InputStream inputStreamA;
        C1196c fqName = c1196c;
        kotlin.jvm.internal.l.f(fqName, "fqName");
        AbstractC3051b abstractC3051b = this.f26839a;
        Af.v vVar = (Af.v) abstractC3051b;
        vVar.getClass();
        Gf.e eVar = vVar.b;
        if (fqName.h(yf.m.f30449j)) {
            C3112a.f27259m.getClass();
            String strA = C3112a.a(fqName);
            eVar.b.getClass();
            inputStreamA = og.d.a(strA);
        } else {
            inputStreamA = null;
        }
        og.c cVarA = inputStreamA != null ? c.a.a(fqName, vVar.f26840a, vVar.f26841c, inputStreamA) : null;
        if (cVarA == null) {
            return null;
        }
        l lVar = abstractC3051b.d;
        if (lVar != null) {
            cVarA.C0(lVar);
            return cVarA;
        }
        kotlin.jvm.internal.l.n("components");
        throw null;
    }
}
