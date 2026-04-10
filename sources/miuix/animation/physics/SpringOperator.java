package miuix.animation.physics;

import A.N;
import miuix.animation.internal.AnimData;

/* JADX INFO: loaded from: classes6.dex */
public class SpringOperator implements PhysicsOperator {
    double[] params;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void updateValues(AnimData animData, double d, double d10, double d11, double d12, boolean z4) {
        double d13;
        double d14 = z4 ? 1.0d : animData.targetValue;
        double d15 = z4 ? animData.progress : animData.value;
        double d16 = animData.velocity;
        double d17 = d15 - d14;
        double dExp = Math.exp(d10 * (-0.5d) * d12);
        double d18 = 0.0d;
        if (d < 0.0d || d >= 1.0d) {
            if (d == 1.0d) {
                double dC = N.c(d10, 0.5d, d17, d16);
                d18 = ((dC * d12) + d17) * dExp;
                animData.velocity = (dC * dExp) + ((-0.5d) * d18 * d10);
            } else if (d > 1.0d) {
                double d19 = (((d10 * 0.5d) * d17) + d16) / d11;
                double d20 = d11 * d12;
                double dCosh = Math.cosh(d20);
                double dSinh = Math.sinh(d20);
                d13 = ((d19 * dSinh) + (d17 * dCosh)) * dExp;
                animData.velocity = (((d17 * dSinh) + (d19 * dCosh)) * d11 * dExp) + ((-0.5d) * d13 * d10);
            }
            if (z4) {
                animData.value = d18 + d14;
                return;
            } else {
                animData.progress = d18 + d14;
                return;
            }
        }
        double d21 = (((d10 * 0.5d) * d17) + d16) / d11;
        double d22 = d11 * d12;
        double dCos = Math.cos(d22);
        double dSin = Math.sin(d22);
        d13 = ((d21 * dSin) + (d17 * dCos)) * dExp;
        animData.velocity = (((d21 * dCos) - (d17 * dSin)) * d11 * dExp) + ((-0.5d) * d13 * d10);
        d18 = d13;
        if (z4) {
        }
    }

    @Override // miuix.animation.physics.PhysicsOperator
    public void getParameters(double[] dArr, double[] dArr2) {
        double d = dArr[0];
        double d10 = 6.283185307179586d / dArr[1];
        double d11 = dArr.length >= 3 ? dArr[2] : 1.0d;
        dArr2[0] = Math.pow(d10, 2.0d) * d11;
        dArr2[1] = 2.0d * d10 * d * d11;
        if (dArr2.length >= 3) {
            if (d > 1.0d) {
                dArr2[2] = Math.sqrt((d * d) - 1.0d) * d10;
            } else {
                if (d < 0.0d || d >= 1.0d) {
                    return;
                }
                dArr2[2] = Math.sqrt(1.0d - (d * d)) * d10;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public double updateVelocity(double d, float f10, float... fArr) {
        if (this.params == null) {
            return d;
        }
        double[] dArr = new double[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            dArr[i10] = fArr[i10];
        }
        double[] dArr2 = this.params;
        return updateVelocity(d, dArr2[0], dArr2[1], f10, dArr);
    }

    @Override // miuix.animation.physics.PhysicsOperator
    @Deprecated
    public double updateVelocity(double d, double d10, double d11, double d12, double... dArr) {
        return ((1.0d - (Math.max(d11, 60.0d) * d12)) * d) + ((double) ((float) ((dArr[0] - dArr[1]) * d10 * d12)));
    }
}
