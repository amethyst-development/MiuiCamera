package rg;

/* JADX INFO: renamed from: rg.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3271s extends r {
    public final J b;

    public AbstractC3271s(J j10) {
        this.b = j10;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        return z4 == E0() ? this : this.b.H0(z4).J0(C0());
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return newAttributes != C0() ? new L(this, newAttributes) : this;
    }

    @Override // rg.r
    public final J M0() {
        return this.b;
    }
}
