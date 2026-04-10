package Af;

import Ef.I;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends Lambda implements InterfaceC2906a<n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f949a;
    public final /* synthetic */ qg.c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(h hVar, qg.c cVar) {
        super(0);
        this.f949a = hVar;
        this.b = cVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final n invoke() {
        h hVar = this.f949a;
        I builtInsModule = hVar.k();
        kotlin.jvm.internal.l.e(builtInsModule, "builtInsModule");
        return new n(builtInsModule, this.b, new i(hVar));
    }
}
