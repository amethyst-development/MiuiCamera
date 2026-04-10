package Of;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends Lambda implements lf.l<Rf.p, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6309a = new f(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(Rf.p pVar) {
        Rf.p it = pVar;
        kotlin.jvm.internal.l.f(it, "it");
        return Boolean.valueOf(!it.isStatic());
    }
}
