package androidx.constraintlayout.core.motion.utils;

import A.M;

/* JADX INFO: loaded from: classes.dex */
public class Schlick extends Easing {
    private static final boolean DEBUG = false;
    double eps;
    double mS;
    double mT;

    public Schlick(String str) {
        this.str = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.mS = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i10 = iIndexOf2 + 1;
        this.mT = Double.parseDouble(str.substring(i10, str.indexOf(44, i10)).trim());
    }

    private double dfunc(double d) {
        double d10 = this.mT;
        if (d < d10) {
            double d11 = this.mS;
            return ((d11 * d10) * d10) / ((((d10 - d) * d11) + d) * M.b(d10, d, d11, d));
        }
        double d12 = this.mS;
        return ((d10 - 1.0d) * ((d10 - 1.0d) * d12)) / (((((d10 - d) * (-d12)) - d) + 1.0d) * ((((d10 - d) * (-d12)) - d) + 1.0d));
    }

    private double func(double d) {
        double d10 = this.mT;
        if (d < d10) {
            return (d10 * d) / (((d10 - d) * this.mS) + d);
        }
        return ((d - 1.0d) * (1.0d - d10)) / ((1.0d - d) - ((d10 - d) * this.mS));
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double get(double d) {
        return func(d);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double getDiff(double d) {
        return dfunc(d);
    }
}
