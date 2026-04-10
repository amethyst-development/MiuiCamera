package uc;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends Lambda implements lf.l<Ac.a, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f28809a = new t(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(Ac.a aVar) {
        Ac.a it = aVar;
        kotlin.jvm.internal.l.f(it, "it");
        return Boolean.valueOf((it instanceof zc.o) || kotlin.jvm.internal.l.a(it.b(), "type_time"));
    }
}
