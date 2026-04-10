package miuix.animation.easing;

import A.C0542c0;
import miuix.animation.motion.FreeDampedMotion;
import miuix.animation.motion.Motion;

/* JADX INFO: loaded from: classes6.dex */
public class DampingEasing implements PhysicalEasing {
    private final double acceleration;
    private final double damping;

    public DampingEasing(double d, double d10) {
        if (d < 0.0d) {
            throw new IllegalArgumentException("damping must not be negative");
        }
        this.damping = d;
        this.acceleration = d10;
    }

    public final double getAcceleration() {
        return this.acceleration;
    }

    public final double getDamping() {
        return this.damping;
    }

    @Override // miuix.animation.FolmeEase
    public Motion newMotion() {
        return new FreeDampedMotion(this.damping, this.acceleration);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Damping(");
        sb2.append(this.damping);
        sb2.append(", ");
        return C0542c0.j(sb2, this.acceleration, ")");
    }
}
