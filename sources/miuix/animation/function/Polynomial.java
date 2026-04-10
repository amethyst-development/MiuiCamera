package miuix.animation.function;

import A.C0644w3;

/* JADX INFO: loaded from: classes6.dex */
public class Polynomial implements Differentiable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f24397a;
    private Function derivative;

    public Polynomial(int i10, double... dArr) {
        int i11 = 1;
        int i12 = i10 + 1;
        if (dArr.length != i12) {
            throw new IllegalArgumentException(C0644w3.i("params must have a length of ", i12));
        }
        if (dArr[0] != 0.0d) {
            this.f24397a = dArr;
            return;
        }
        while (i11 < dArr.length && dArr[i11] == 0.0d) {
            i11++;
        }
        i11 = i11 == dArr.length ? i11 - 1 : i11;
        double[] dArr2 = new double[dArr.length - i11];
        this.f24397a = dArr2;
        System.arraycopy(dArr, i11, dArr2, 0, dArr2.length);
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        double d10 = this.f24397a[0];
        int i10 = 1;
        while (true) {
            double[] dArr = this.f24397a;
            if (i10 >= dArr.length) {
                return d10;
            }
            d10 = (d10 * d) + dArr[i10];
            i10++;
        }
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            double[] dArr = this.f24397a;
            if (dArr.length == 1) {
                this.derivative = Constant.ZERO;
            } else {
                int length = dArr.length;
                int i10 = length - 1;
                double[] dArr2 = new double[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    dArr2[i11] = ((double) (i10 - i11)) * this.f24397a[i11];
                }
                this.derivative = new Polynomial(length - 2, dArr2);
            }
        }
        return this.derivative;
    }
}
