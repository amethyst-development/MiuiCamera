package wg;

import eg.InterfaceC2273b;
import kotlin.jvm.internal.Lambda;
import lf.l;
import rg.q0;

/* JADX INFO: renamed from: wg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3605b extends Lambda implements l<q0, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3605b f29944a = new C3605b(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(q0 q0Var) {
        q0 it = q0Var;
        kotlin.jvm.internal.l.e(it, "it");
        return Boolean.valueOf(it.D0() instanceof InterfaceC2273b);
    }
}
