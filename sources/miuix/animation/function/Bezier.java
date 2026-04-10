package miuix.animation.function;

import A.M;

/* JADX INFO: loaded from: classes6.dex */
public class Bezier implements Differentiable {
    private static final Bezier ZERO = new Bezier(null, null, null);
    private Differentiable derivative;
    private final double[] originX;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double[] f24378p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double[] f24379x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double[] f24380y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Bezier(double... dArr) {
        double[] dArr2 = new double[dArr.length / 2];
        this.f24379x = dArr2;
        this.originX = dArr2;
        this.f24380y = new double[dArr.length / 2];
        int i10 = 0;
        while (true) {
            double[] dArr3 = this.f24379x;
            if (i10 >= dArr3.length) {
                return;
            }
            int i11 = i10 * 2;
            dArr3[i10] = dArr[i11];
            this.f24380y[i10] = dArr[i11 + 1];
            i10++;
        }
    }

    private double getTForXValue(double d) {
        double d10;
        double d11 = 0.0d;
        double d12 = d;
        double d13 = 1.0d;
        int i10 = 0;
        double dSolveAxis = 0.0d;
        while (true) {
            if (i10 >= 8) {
                d10 = d13;
                break;
            }
            dSolveAxis = solveAxis(this.originX, d12);
            d10 = d13;
            double dSolveAxis2 = (solveAxis(this.originX, d12 + 1.0E-6d) - dSolveAxis) / 1.0E-6d;
            double d14 = dSolveAxis - d;
            if (Math.abs(d14) < 1.0E-6d) {
                return d12;
            }
            if (Math.abs(dSolveAxis2) < 1.0E-6d) {
                break;
            }
            if (dSolveAxis < d) {
                d11 = d12;
            } else {
                d10 = d12;
            }
            d12 -= d14 / dSolveAxis2;
            i10++;
            d13 = d10;
        }
        double d15 = d10;
        for (int i11 = 0; Math.abs(dSolveAxis - d) > 1.0E-6d && i11 < 8; i11++) {
            if (dSolveAxis < d) {
                d11 = d12;
                d12 = (d12 + d15) / 2.0d;
            } else {
                d15 = d12;
                d12 = (d12 + d11) / 2.0d;
            }
            dSolveAxis = solveAxis(this.originX, d12);
        }
        return d12;
    }

    private double linearInterpolate(double d, double d10, double d11) {
        return M.b(d10, d, d11, d);
    }

    private double solveAxis(double[] dArr, double d) {
        if (d == 0.0d) {
            return dArr[0];
        }
        if (d == 1.0d) {
            return dArr[dArr.length - 1];
        }
        double[] dArr2 = this.f24378p;
        if (dArr2 == null || dArr2.length < dArr.length) {
            this.f24378p = new double[dArr.length];
        }
        System.arraycopy(dArr, 0, this.f24378p, 0, dArr.length);
        for (int length = dArr.length - 1; length > 0; length--) {
            int i10 = 0;
            while (i10 < length) {
                double[] dArr3 = this.f24378p;
                int i11 = i10 + 1;
                dArr3[i10] = linearInterpolate(dArr3[i10], dArr3[i11], d);
                i10 = i11;
            }
        }
        return this.f24378p[0];
    }

    private Bezier solveDerivative() {
        int length;
        Bezier bezier = ZERO;
        if (this == bezier || (length = this.f24380y.length - 1) <= 1) {
            return bezier;
        }
        double[] dArr = new double[length];
        double[] dArr2 = new double[length];
        int i10 = 0;
        while (i10 < length) {
            double d = length;
            double[] dArr3 = this.f24379x;
            int i11 = i10 + 1;
            dArr[i10] = (dArr3[i11] - dArr3[i10]) * d;
            double[] dArr4 = this.f24380y;
            dArr2[i10] = (dArr4[i11] - dArr4[i10]) * d;
            i10 = i11;
        }
        return new Bezier(this.f24379x, dArr, dArr2);
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        if (this == ZERO) {
            return 0.0d;
        }
        double tForXValue = getTForXValue(d);
        if (this.originX == this.f24379x) {
            return solveAxis(this.f24380y, tForXValue);
        }
        double dSolveAxis = solveAxis(this.f24380y, tForXValue) / solveAxis(this.f24379x, tForXValue);
        if (Double.isNaN(dSolveAxis)) {
            return 0.0d;
        }
        return Math.min(1000000.0d, Math.max(dSolveAxis, -1000000.0d));
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            this.derivative = solveDerivative();
        }
        return this.derivative;
    }

    private Bezier(double[] dArr, double[] dArr2, double[] dArr3) {
        this.originX = dArr;
        this.f24379x = dArr2;
        this.f24380y = dArr3;
    }
}
