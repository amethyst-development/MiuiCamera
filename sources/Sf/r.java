package Sf;

import kotlin.jvm.internal.Lambda;
import rg.I;
import rg.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends Lambda implements lf.l<q0, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f8472a = new r(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(q0 q0Var) {
        q0 it = q0Var;
        kotlin.jvm.internal.l.f(it, "it");
        return Boolean.valueOf(it instanceof I);
    }
}
