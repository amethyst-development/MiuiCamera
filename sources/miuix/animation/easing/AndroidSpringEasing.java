package miuix.animation.easing;

import miuix.animation.motion.AndroidDampedHarmonicMotion;
import miuix.animation.motion.Motion;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidSpringEasing extends SpringEasing implements PhysicalEasing {
    public AndroidSpringEasing(double d, double d10) {
        super(d, d10);
    }

    @Override // miuix.animation.easing.SpringEasing
    public Motion newMotion(double d) {
        return new AndroidDampedHarmonicMotion(getZeta(), getOmega(), d, 0.0d);
    }
}
