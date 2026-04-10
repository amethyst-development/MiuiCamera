package miuix.animation.easing;

import A.C0542c0;
import miuix.animation.motion.DampedHarmonicMotion;
import miuix.animation.motion.Motion;

/* JADX INFO: loaded from: classes6.dex */
public class SpringGravityEasing extends SpringEasing implements PhysicalEasing {
    private final double acceleration;

    public SpringGravityEasing(double d, double d10, double d11) {
        super(d, d10);
        this.acceleration = d11;
    }

    public final double getAcceleration() {
        return this.acceleration;
    }

    @Override // miuix.animation.easing.SpringEasing
    public Motion newMotion(double d) {
        return new DampedHarmonicMotion(getZeta(), getOmega(), d, this.acceleration);
    }

    @Override // miuix.animation.easing.SpringEasing
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SpringPhy(");
        sb2.append(getZeta());
        sb2.append(", ");
        sb2.append(getOmega());
        sb2.append(", ");
        return C0542c0.j(sb2, this.acceleration, ")");
    }
}
