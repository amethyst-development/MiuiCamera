package miuix.animation.physics;

import miuix.animation.physics.DynamicAnimation;

/* JADX INFO: loaded from: classes6.dex */
public final class SpringStepForce extends SpringForce {
    @Override // miuix.animation.physics.SpringForce
    public void init() {
        if (this.mInitialized) {
            return;
        }
        if (this.mFinalPosition == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the miuix.animation starts");
        }
        this.mDampedFreq = Math.min(this.mNaturalFreq * 2.0d * this.mDampingRatio, 60.0d);
        this.mInitialized = true;
    }

    @Override // miuix.animation.physics.SpringForce
    public DynamicAnimation.MassState updateValues(double d, double d10, long j10) {
        init();
        double d11 = j10 / 1.0E9d;
        double stiffness = ((this.mFinalPosition - d) * ((double) getStiffness()) * d11) + ((1.0d - (this.mDampedFreq * d11)) * d10);
        DynamicAnimation.MassState massState = this.mMassState;
        massState.mValue = (float) (((d10 + stiffness) * 0.5d * d11) + d);
        massState.mVelocity = (float) stiffness;
        return massState;
    }
}
