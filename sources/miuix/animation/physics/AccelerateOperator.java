package miuix.animation.physics;

/* JADX INFO: loaded from: classes6.dex */
public class AccelerateOperator implements PhysicsOperator {
    @Override // miuix.animation.physics.PhysicsOperator
    public void getParameters(double[] dArr, double[] dArr2) {
        dArr2[0] = dArr[0] * 1000.0d;
    }

    @Override // miuix.animation.physics.PhysicsOperator
    public double updateVelocity(double d, double d10, double d11, double d12, double... dArr) {
        return (d10 * d12) + d;
    }
}
