package Tf;

import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements ng.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f8661a = new l();

    @Override // ng.s
    public final AbstractC3250C a(Vf.p proto, String flexibleId, J lowerBound, J upperBound) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(flexibleId, "flexibleId");
        kotlin.jvm.internal.l.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.f(upperBound, "upperBound");
        return !flexibleId.equals("kotlin.jvm.PlatformType") ? C3393i.c(EnumC3392h.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString()) : proto.g(Yf.a.f10333g) ? new Pf.h(lowerBound, upperBound) : C3251D.c(lowerBound, upperBound);
    }
}
