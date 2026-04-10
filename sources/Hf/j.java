package Hf;

import java.lang.reflect.Member;
import sf.InterfaceC3334f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j extends kotlin.jvm.internal.j implements lf.l<Member, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f3551a = new j(1);

    @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
    public final String getName() {
        return "isSynthetic";
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final InterfaceC3334f getOwner() {
        return kotlin.jvm.internal.D.f23411a.b(Member.class);
    }

    @Override // kotlin.jvm.internal.AbstractC2856d
    public final String getSignature() {
        return "isSynthetic()Z";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(Member member) {
        Member p02 = member;
        kotlin.jvm.internal.l.f(p02, "p0");
        return Boolean.valueOf(p02.isSynthetic());
    }
}
