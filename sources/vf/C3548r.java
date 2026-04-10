package vf;

import cg.AbstractC1455c;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: vf.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3548r extends Lambda implements lf.l<Bf.M, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3548r f29579a = new C3548r(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final CharSequence invoke(Bf.M m4) {
        Bf.M descriptor = m4;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return AbstractC1455c.f11845c.w(descriptor) + " | " + C3529V.b(descriptor).a();
    }
}
