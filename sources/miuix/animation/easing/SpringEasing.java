package miuix.animation.easing;

import A.C0542c0;
import miuix.animation.motion.DampedHarmonicMotion;
import miuix.animation.motion.Motion;

/* JADX INFO: loaded from: classes6.dex */
public class SpringEasing implements PhysicalEasing {
    private final double omega;
    private final double zeta;

    public SpringEasing(double d, double d10) {
        if (d < 0.0d) {
            throw new IllegalArgumentException("damping must not be negative");
        }
        if (d10 < 0.0d) {
            throw new IllegalArgumentException("response must not be negative");
        }
        this.zeta = d;
        this.omega = 6.283185307179586d / d10;
    }

    public final double getOmega() {
        return this.omega;
    }

    public final double getZeta() {
        return this.zeta;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // miuix.animation.FolmeEase
    public Motion newMotion() {
        return newMotion(0.0d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Spring(");
        sb2.append(this.zeta);
        sb2.append(", ");
        return C0542c0.j(sb2, this.omega, ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Motion newMotion(double d) {
        return new DampedHarmonicMotion(this.zeta, this.omega, d, 0.0d);
    }
}
