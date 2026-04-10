package uc;

import kotlin.jvm.internal.Lambda;
import zc.C3774c;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Lambda implements lf.l<Ac.a, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f28801a = new l(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(Ac.a aVar) {
        Ac.a it = aVar;
        kotlin.jvm.internal.l.f(it, "it");
        return Boolean.valueOf((it instanceof C3774c) || kotlin.jvm.internal.l.a(it.b(), "type_exif"));
    }
}
