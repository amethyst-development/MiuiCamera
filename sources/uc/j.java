package uc;

import kotlin.jvm.internal.Lambda;
import zc.C3777f;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends Lambda implements lf.l<Ac.a, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f28799a = new j(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(Ac.a aVar) {
        Ac.a it = aVar;
        kotlin.jvm.internal.l.f(it, "it");
        return Boolean.valueOf((it instanceof C3777f) && it.getId().equals("custom_icon"));
    }
}
