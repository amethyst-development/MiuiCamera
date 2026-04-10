package ng;

import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public interface s {

    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f26886a = new a();

        @Override // ng.s
        public final AbstractC3250C a(Vf.p proto, String flexibleId, rg.J lowerBound, rg.J upperBound) {
            kotlin.jvm.internal.l.f(proto, "proto");
            kotlin.jvm.internal.l.f(flexibleId, "flexibleId");
            kotlin.jvm.internal.l.f(lowerBound, "lowerBound");
            kotlin.jvm.internal.l.f(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    AbstractC3250C a(Vf.p pVar, String str, rg.J j10, rg.J j11);
}
