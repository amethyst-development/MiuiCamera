package L8;

import A.C0542c0;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.util.ArrayList;
import org.apache.poi.hpsf.Constants;
import org.apache.poi.hssf.record.BOFRecord;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final int[] d = {75, 94, 170, 265, 322, 398, 469, 553, 583, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 678, 735, 754, ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB32_R8G8B8A8, 849, 887, Constants.CP_GBK, 1050, 1069, 1126, 1145, 1164, 1183, 1259, 1278, 1308, 1373, 1403, 1441, 1460, 1498, 1555, 1593, 1612, 1631, 1642, 2033, 2128, 2147, 2242, 2614, 2728, 2910, 3062, 3244, 3339, 3616, 3711, 3730, 3825, 4007, 4159, 4197, 4322, 4341, 4379, 4417, 4531, 4599, 4694, 4713, 4789, 4808, 4971, 5085, 5104, 5161, 5180, 5199, 5294, 5305, 5476, 5677, 5696, 5772, 5791, 5848, 5886, 6049, 6068, 6144, 6163, 6258, 6402, 6440, 6497, 6516, 6630, 6641, 6660, 6679, 6736, 6774, 6850, 6869, 6899, 6918, 6994, 7013, 7032, 7051, 7070, 7089, 7108, 7127, 7146, 7222, 7271, 7290, 7309, 7366, 7385, 7404, 7442, 7461, 7480, 7491, 7499, 7594, 7624, 7643, 7662, 7681, 7719, 7738, 7814, 7863, 7882, 7901, 7939, 7958, 7977, 7996, 8034, 8053, 8072, 8091, 8121, 8159, 8186, 8216, 8235, 8254, 8273, 8311, 8330, 8341, 8349, 8368, 8444, 8463, 8474, 8493, 8531, 8569, 8588, 8626, 8664, 8683, 8694, 8702, 8713, 8721, 8751, 8789, 8808, 8816, 8827, 8846, 8884, 8903, 8922, 8941, 8971, 9036, 9066, 9085, 9104, 9123, 9142, 9161, 9180, 9199, 9218, 9256, 9294, 9313, 9324, 9343, 9362, 9381, 9419, 9438, 9476, 9514, 9533, 9544, 9552, 9563, 9571, 9582, 9601, 9639, 9658, 9666, 9677, 9696, 9734, 9753, 9772, 9791, 9802, 9821, 9886, 9897, 9916, 9935, 9954, 9973, 9992};
    public static final int[] e = {37, 56, 113, 132, 151, 189, 208, 227, 246, 284, 303, 341, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY, 379, 417, 436, 458, 477, 496, 515, 534, 572, 591, 629, 648, 667, 697, 716, 792, 811, 830, 868, TypedValues.Custom.TYPE_REFERENCE, 925, 944, 963, 982, 1001, 1020, 1039, 1058, 1088, 1153, 1202, 1221, 1240, 1297, 1335, 1392, 1411, 1422, 1430, 1517, 1525, BOFRecord.VERSION, 1574, 3358, 3472, 3806, 3988, 4751, 4941, 5066, 5123, 5275, 5343, 5438, 5457, 5495, 5533, 5552, 5715, 5810, 5829, 5905, 5924, 6421, 6535, 6793, 6812, 6888, 6907, 7002, 7184, 7260, 7279, 7374, 7556, 7746, 7757, 7776, 7833, 7852, 7871, 7966, 8015, 8110, 8129, 8148, 8224, 8243, 8338, 8406, 8425, 8482, 8501, 8520, 8558, 8596, 8607, 8615, 8645, 8740, 8778, 8835, 8865, 8930, 8960, 8979, 8998, 9017, 9055, 9074, 9093, 9112, 9150, 9188, 9237, 9275, 9332, 9351, 9370, 9408, 9427, 9446, 9457, 9465, 9495, 9560, 9590, 9628, 9647, 9685, 9715, 9742, 9780, 9810, 9818, 9829, 9848, 9867, 9905, 9924, 9943, 9962, 10000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f4816f = {11, 12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static c f4817g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4818a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4819c = new ArrayList();

    public c(int i10) {
        boolean z4;
        int i11;
        int i12;
        int i13;
        double[] dArr;
        double dL;
        this.f4818a = i10;
        double[] dArr2 = new double[27];
        double[] dArr3 = new double[16];
        int[] iArr = new int[15];
        int[] iArr2 = new int[15];
        double dFloor = Math.floor((((double) (i10 - 2000)) * 365.2422d) + 180.0d);
        double dFloor2 = (Math.floor(((dFloor - 355.0d) + 183.0d) / 365.2422d) * 365.2422d) + 355.0d;
        dFloor2 = M8.b.a(dFloor2) > dFloor ? dFloor2 - 365.2422d : dFloor2;
        int i14 = 0;
        int i15 = 0;
        while (i15 < 26) {
            dArr2[i15] = M8.b.a((((double) i15) * 15.2184d) + dFloor2);
            i15++;
            iArr = iArr;
        }
        int[] iArr3 = iArr;
        int i16 = 0;
        while (i16 < 31) {
            if (i16 == 0) {
                dL = M8.b.l(dArr2[0] - 15.2184d);
            } else if (i16 <= 26) {
                dL = M8.b.l(dArr2[i16 - 1]);
            } else {
                dArr = dArr3;
                dL = M8.b.l((((double) (i16 - 26)) * 15.2184d) + dArr2[25]);
                this.f4819c.add(Double.valueOf(dL + 2451545.0d));
                i16++;
                dArr3 = dArr;
            }
            dArr = dArr3;
            this.f4819c.add(Double.valueOf(dL + 2451545.0d));
            i16++;
            dArr3 = dArr;
        }
        double[] dArr4 = dArr3;
        double dB = M8.b.b(dArr2[0]);
        dB = dB > dArr2[0] ? dB - 29.53d : dB;
        for (int i17 = 0; i17 < 16; i17++) {
            dArr4[i17] = M8.b.b((((double) i17) * 29.5306d) + dB);
        }
        int i18 = 0;
        while (i18 < 15) {
            int i19 = i18 + 1;
            iArr3[i18] = (int) (dArr4[i19] - dArr4[i18]);
            iArr2[i18] = i18;
            i18 = i19;
        }
        int i20 = i10 - 1;
        int[] iArr4 = d;
        int i21 = 0;
        while (true) {
            if (i21 >= 220) {
                z4 = false;
                break;
            } else {
                if (i10 == iArr4[i21]) {
                    z4 = true;
                    break;
                }
                i21++;
            }
        }
        if (z4) {
            i11 = 13;
        } else {
            int[] iArr5 = e;
            int i22 = 0;
            while (true) {
                if (i22 < 156) {
                    if (i10 == iArr5[i22]) {
                        i11 = 14;
                        break;
                    }
                    i22++;
                } else if (dArr4[13] <= dArr2[24]) {
                    i11 = 1;
                    while (true) {
                        int i23 = i11 + 1;
                        if (dArr4[i23] <= dArr2[i11 * 2] || i11 >= 13) {
                            break;
                        } else {
                            i11 = i23;
                        }
                    }
                } else {
                    i11 = 16;
                }
            }
        }
        for (int i24 = i11; i24 < 15; i24++) {
            iArr2[i24] = iArr2[i24] - 1;
        }
        int i25 = -1;
        while (i14 < 15) {
            double d10 = dArr4[i14] + 2451545.0d;
            int i26 = iArr2[i14];
            int[] iArr6 = f4816f;
            int i27 = iArr6[i26 % 12];
            if (1724360.0d <= d10 && d10 < 1729794.0d) {
                i27 = iArr6[(i26 + 1) % 12];
            } else if (1807724.0d <= d10 && d10 < 1808699.0d) {
                i27 = iArr6[(i26 + 1) % 12];
            } else if (d10 == 1729794.0d || d10 == 1808699.0d) {
                i27 = 12;
            }
            i20 = i27 < (i25 == -1 ? i27 : i25) ? i20 + 1 : i20;
            if (i14 == i11) {
                i12 = -i27;
            } else if (d10 == 1729794.0d || d10 == 1808699.0d) {
                i12 = -11;
            } else {
                i13 = i27;
                this.b.add(new b(i20, i13, iArr3[i14], d10));
                i14++;
                i25 = i27;
            }
            i13 = i12;
            this.b.add(new b(i20, i13, iArr3[i14], d10));
            i14++;
            i25 = i27;
        }
    }

    public final String toString() {
        return C0542c0.k(new StringBuilder(), "", this.f4818a);
    }
}
