package vf;

import Bf.InterfaceC0767u;
import cg.AbstractC1455c;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: vf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3547q extends Lambda implements lf.l<InterfaceC0767u, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3547q f29578a = new C3547q(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final CharSequence invoke(InterfaceC0767u interfaceC0767u) {
        InterfaceC0767u descriptor = interfaceC0767u;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        return AbstractC1455c.f11845c.w(descriptor) + " | " + C3529V.c(descriptor).a();
    }
}
