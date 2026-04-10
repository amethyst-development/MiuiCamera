package androidx.constraintlayout.core.motion.utils;

import A.M;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Easing {
    private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String ACCELERATE_NAME = "accelerate";
    private static final String ANTICIPATE = "cubic(0.36, 0, 0.66, -0.56)";
    private static final String ANTICIPATE_NAME = "anticipate";
    private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String DECELERATE_NAME = "decelerate";
    private static final String LINEAR = "cubic(1, 1, 0, 0)";
    private static final String LINEAR_NAME = "linear";
    private static final String OVERSHOOT = "cubic(0.34, 1.56, 0.64, 1)";
    private static final String OVERSHOOT_NAME = "overshoot";
    private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
    String str = "identity";
    static Easing sDefault = new Easing();
    private static final String STANDARD_NAME = "standard";
    public static String[] NAMED_EASING = {STANDARD_NAME, "accelerate", "decelerate", "linear"};

    public static Easing getInterpolator(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new CubicEasing(str);
        }
        if (str.startsWith("spline")) {
            return new StepCurve(str);
        }
        if (str.startsWith("Schlick")) {
            return new Schlick(str);
        }
        switch (str) {
            case "accelerate":
                return new CubicEasing(ACCELERATE);
            case "decelerate":
                return new CubicEasing(DECELERATE);
            case "anticipate":
                return new CubicEasing(ANTICIPATE);
            case "linear":
                return new CubicEasing(LINEAR);
            case "overshoot":
                return new CubicEasing(OVERSHOOT);
            case "standard":
                return new CubicEasing(STANDARD);
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(NAMED_EASING));
                return sDefault;
        }
    }

    public double get(double d) {
        return d;
    }

    public double getDiff(double d) {
        return 1.0d;
    }

    public String toString() {
        return this.str;
    }

    public static class CubicEasing extends Easing {
        private static double d_error = 1.0E-4d;
        private static double error = 0.01d;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        double f11010x1;
        double x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        double f11011y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        double f11012y2;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public CubicEasing(String str) {
            this.str = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f11010x1 = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i10 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i10);
            this.f11011y1 = Double.parseDouble(str.substring(i10, iIndexOf3).trim());
            int i11 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i11);
            this.x2 = Double.parseDouble(str.substring(i11, iIndexOf4).trim());
            int i12 = iIndexOf4 + 1;
            this.f11012y2 = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        private double getDiffX(double d) {
            double d10 = 1.0d - d;
            double d11 = this.f11010x1;
            double d12 = d10 * 3.0d * d10 * d11;
            double d13 = d10 * 6.0d * d;
            double d14 = this.x2;
            return M.b(1.0d, d14, 3.0d * d * d, M.b(d14, d11, d13, d12));
        }

        private double getDiffY(double d) {
            double d10 = 1.0d - d;
            double d11 = this.f11011y1;
            double d12 = d10 * 3.0d * d10 * d11;
            double d13 = d10 * 6.0d * d;
            double d14 = this.f11012y2;
            return M.b(1.0d, d14, 3.0d * d * d, M.b(d14, d11, d13, d12));
        }

        private double getX(double d) {
            double d10 = 1.0d - d;
            double d11 = 3.0d * d10;
            double d12 = d10 * d11 * d;
            double d13 = d11 * d * d;
            return (this.x2 * d13) + (this.f11010x1 * d12) + (d * d * d);
        }

        private double getY(double d) {
            double d10 = 1.0d - d;
            double d11 = 3.0d * d10;
            double d12 = d10 * d11 * d;
            double d13 = d11 * d * d;
            return (this.f11012y2 * d13) + (this.f11011y1 * d12) + (d * d * d);
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        public double get(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d10 = 0.5d;
            double d11 = 0.5d;
            while (d10 > error) {
                d10 *= 0.5d;
                d11 = getX(d11) < d ? d11 + d10 : d11 - d10;
            }
            double d12 = d11 - d10;
            double x2 = getX(d12);
            double d13 = d11 + d10;
            double x6 = getX(d13);
            double y10 = getY(d12);
            return (((d - x2) * (getY(d13) - y10)) / (x6 - x2)) + y10;
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        public double getDiff(double d) {
            double d10 = 0.5d;
            double d11 = 0.5d;
            while (d10 > d_error) {
                d10 *= 0.5d;
                d11 = getX(d11) < d ? d11 + d10 : d11 - d10;
            }
            double d12 = d11 - d10;
            double d13 = d11 + d10;
            return (getY(d13) - getY(d12)) / (getX(d13) - getX(d12));
        }

        public void setup(double d, double d10, double d11, double d12) {
            this.f11010x1 = d;
            this.f11011y1 = d10;
            this.x2 = d11;
            this.f11012y2 = d12;
        }

        public CubicEasing(double d, double d10, double d11, double d12) {
            setup(d, d10, d11, d12);
        }
    }
}
