package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Contrast {
    private static final double CONTRAST_RATIO_EPSILON = 0.04d;
    private static final double LUMINANCE_GAMUT_MAP_TOLERANCE = 0.4d;
    public static final double RATIO_30 = 3.0d;
    public static final double RATIO_45 = 4.5d;
    public static final double RATIO_70 = 7.0d;
    public static final double RATIO_MAX = 21.0d;
    public static final double RATIO_MIN = 1.0d;

    private Contrast() {
    }

    public static double darker(double d, double d10) {
        if (d >= 0.0d && d <= 100.0d) {
            double dYFromLstar = ColorUtils.yFromLstar(d);
            double d11 = ((dYFromLstar + 5.0d) / d10) - 5.0d;
            if (d11 >= 0.0d && d11 <= 100.0d) {
                double dRatioOfYs = ratioOfYs(dYFromLstar, d11);
                double dAbs = Math.abs(dRatioOfYs - d10);
                if (dRatioOfYs < d10 && dAbs > CONTRAST_RATIO_EPSILON) {
                    return -1.0d;
                }
                double dLstarFromY = ColorUtils.lstarFromY(d11) - LUMINANCE_GAMUT_MAP_TOLERANCE;
                if (dLstarFromY >= 0.0d && dLstarFromY <= 100.0d) {
                    return dLstarFromY;
                }
            }
        }
        return -1.0d;
    }

    public static double darkerUnsafe(double d, double d10) {
        return Math.max(0.0d, darker(d, d10));
    }

    public static double lighter(double d, double d10) {
        if (d >= 0.0d && d <= 100.0d) {
            double dYFromLstar = ColorUtils.yFromLstar(d);
            double d11 = ((dYFromLstar + 5.0d) * d10) - 5.0d;
            if (d11 >= 0.0d && d11 <= 100.0d) {
                double dRatioOfYs = ratioOfYs(d11, dYFromLstar);
                double dAbs = Math.abs(dRatioOfYs - d10);
                if (dRatioOfYs < d10 && dAbs > CONTRAST_RATIO_EPSILON) {
                    return -1.0d;
                }
                double dLstarFromY = ColorUtils.lstarFromY(d11) + LUMINANCE_GAMUT_MAP_TOLERANCE;
                if (dLstarFromY >= 0.0d && dLstarFromY <= 100.0d) {
                    return dLstarFromY;
                }
            }
        }
        return -1.0d;
    }

    public static double lighterUnsafe(double d, double d10) {
        double dLighter = lighter(d, d10);
        if (dLighter < 0.0d) {
            return 100.0d;
        }
        return dLighter;
    }

    public static double ratioOfTones(double d, double d10) {
        return ratioOfYs(ColorUtils.yFromLstar(d), ColorUtils.yFromLstar(d10));
    }

    public static double ratioOfYs(double d, double d10) {
        double dMax = Math.max(d, d10);
        if (dMax != d10) {
            d = d10;
        }
        return (dMax + 5.0d) / (d + 5.0d);
    }
}
