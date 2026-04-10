package kg;

import Bf.T;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends Lambda implements InterfaceC2906a<List<? extends T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f23369a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar) {
        super(0);
        this.f23369a = oVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final List<? extends T> invoke() {
        o oVar = this.f23369a;
        return Xe.m.A(dg.h.f(oVar.b), dg.h.g(oVar.b));
    }
}
