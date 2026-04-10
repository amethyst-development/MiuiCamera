package mb;

import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: renamed from: mb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2973a {
    @JacocoForceIgnore
    public static float a(float f10) {
        if (Math.abs(f10 - 1.1273487f) < 0.02d) {
            return 1.1273487f;
        }
        if (Math.abs(f10 - 1.5f) < 0.02d) {
            return 1.5f;
        }
        if (Math.abs(f10 - 1.1523179f) < 0.02d) {
            return 1.1523179f;
        }
        if (Math.abs(f10 - 0.6327434f) < 0.02d) {
            return 0.6327434f;
        }
        if (Math.abs(f10 - 0.6106557f) < 0.02d) {
            return 0.6106557f;
        }
        double d = f10;
        double d10 = d - 1.7777777777777777d;
        if (Math.abs(d - 1.3333333333333333d) <= Math.abs(d10)) {
            return 1.3333334f;
        }
        double d11 = d - 2.2777777777777777d;
        if (Math.abs(d11) > Math.abs(d - 2.3333333333333335d)) {
            return 2.3333333f;
        }
        double d12 = d - 2.2222222222222223d;
        if (Math.abs(d12) > Math.abs(d11)) {
            return 2.2777777f;
        }
        double d13 = d - 2.1666666666666665d;
        if (Math.abs(d13) > Math.abs(d12)) {
            return 2.2222223f;
        }
        double d14 = d - 2.0d;
        if (Math.abs(d14) > Math.abs(d13)) {
            return 2.1666667f;
        }
        if (Math.abs(d10) > Math.abs(d14)) {
            return 2.0f;
        }
        if (Math.abs(d - 2.0833333333333335d) < Math.abs(d10)) {
            return 2.0833333f;
        }
        double dAbs = Math.abs(d - 1.6d);
        double d15 = d - 1.6666666666666667d;
        if (dAbs < Math.abs(d15)) {
            return 1.6f;
        }
        return Math.abs(d15) < Math.abs(d10) ? 1.6666666f : 1.7777778f;
    }

    @JacocoForceIgnore
    public static float b(String str) {
        str.getClass();
        switch (str) {
            case "18.75x9":
                return 2.0833333f;
            case "10x15.80":
                return 0.6327434f;
            case "10x16.38":
                return 0.6106557f;
            case "2.39x1_new":
            case "2.39x1":
                return 2.39f;
            case "21.35x9":
                return 2.3722222f;
            case "1x1":
                return 1.0f;
            case "3x2":
            case "full_3x2":
                return 1.5f;
            case "7x6":
                return 1.1523179f;
            case "9x8":
                return 1.1273487f;
            case "15x9":
                return 1.6666667f;
            case "16x9":
                return 1.7777777f;
            case "18x9":
                return 2.0f;
            case "19x9":
                return 2.1111112f;
            case "20x9":
                return 2.2222223f;
            case "21x9":
                return 2.3333333f;
            case "16x10":
                return 1.6f;
            case "19.5x9":
                return 2.1666667f;
            case "20.5x9":
                return 2.2777777f;
            default:
                return 1.3333333f;
        }
    }
}
