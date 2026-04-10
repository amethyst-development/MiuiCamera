package rg;

/* JADX INFO: loaded from: classes6.dex */
public final class L extends AbstractC3271s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y f27982c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(J j10, Y attributes) {
        super(j10);
        kotlin.jvm.internal.l.f(attributes, "attributes");
        this.f27982c = attributes;
    }

    @Override // rg.r, rg.AbstractC3250C
    public final Y C0() {
        return this.f27982c;
    }

    @Override // rg.r
    public final r O0(J j10) {
        return new L(j10, this.f27982c);
    }
}
