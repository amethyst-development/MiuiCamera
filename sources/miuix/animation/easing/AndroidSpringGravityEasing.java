package miuix.animation.easing;

import miuix.animation.motion.AndroidDampedHarmonicMotion;
import miuix.animation.motion.Motion;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidSpringGravityEasing extends SpringGravityEasing implements PhysicalEasing {
    public AndroidSpringGravityEasing(double d, double d10, double d11) {
        super(d, d10, d11);
    }

    @Override // miuix.animation.easing.SpringGravityEasing, miuix.animation.easing.SpringEasing
    public Motion newMotion(double d) {
        return new AndroidDampedHarmonicMotion(getZeta(), getOmega(), d, getAcceleration());
    }
}
