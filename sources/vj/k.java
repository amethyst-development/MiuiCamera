package vj;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends Lambda implements lf.l<Throwable, We.s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f29687a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b bVar) {
        super(1);
        this.f29687a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final We.s invoke(Throwable th2) {
        this.f29687a.cancel();
        return We.s.f9920a;
    }
}
