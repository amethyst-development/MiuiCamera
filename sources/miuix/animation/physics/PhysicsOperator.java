package miuix.animation.physics;

/* JADX INFO: loaded from: classes6.dex */
public interface PhysicsOperator {
    void getParameters(double[] dArr, double[] dArr2);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    default void getParameters(float[] fArr, double[] dArr) {
        double[] dArr2 = new double[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            dArr2[i10] = fArr[i10];
        }
        getParameters(dArr2, dArr);
    }

    double updateVelocity(double d, double d10, double d11, double d12, double... dArr);
}
