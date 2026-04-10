package rg;

import cg.AbstractC1455c;
import cg.C1456d;
import java.util.List;
import ug.InterfaceC3430e;

/* JADX INFO: renamed from: rg.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3275w extends q0 implements InterfaceC3430e {
    public final J b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f28034c;

    public AbstractC3275w(J lowerBound, J upperBound) {
        kotlin.jvm.internal.l.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.f(upperBound, "upperBound");
        this.b = lowerBound;
        this.f28034c = upperBound;
    }

    @Override // rg.AbstractC3250C
    public final List<f0> B0() {
        return K0().B0();
    }

    @Override // rg.AbstractC3250C
    public Y C0() {
        return K0().C0();
    }

    @Override // rg.AbstractC3250C
    public final a0 D0() {
        return K0().D0();
    }

    @Override // rg.AbstractC3250C
    public boolean E0() {
        return K0().E0();
    }

    public abstract J K0();

    public abstract String L0(C1456d c1456d, C1456d c1456d2);

    @Override // rg.AbstractC3250C
    public kg.i l() {
        return K0().l();
    }

    public String toString() {
        return AbstractC1455c.f11845c.Y(this);
    }
}
