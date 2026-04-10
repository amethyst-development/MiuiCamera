package W0;

import A.C0542c0;
import P5.C0992e;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import defpackage.C0491;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.IntPredicate;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static ArrayList<P0.d> a() {
        ArrayList<P0.d> arrayList = new ArrayList<>();
        arrayList.add(new P0.d(P0.d.f6479w, R.string.fcm, R.drawable.video_filter_image_none, 0));
        boolean z4 = C3593b.f29847h;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (y yVar : e(C3593b.C0436b.f29857a.e.T0())) {
            switch (yVar.ordinal()) {
                case 110:
                    i12 = 10;
                    i10 = R.string.gva;
                    i11 = R.drawable.video_filter_summer_day;
                    break;
                case 111:
                    i12 = 20;
                    i10 = R.string.gv1;
                    i11 = R.drawable.video_filter_fantasy;
                    break;
                case 112:
                    i12 = 30;
                    i10 = R.string.gv6;
                    i11 = R.drawable.video_filter_meet;
                    break;
                case 113:
                    i12 = 40;
                    i10 = R.string.gvb;
                    i11 = R.drawable.video_filter_wind_sing;
                    break;
                case 114:
                    i12 = 50;
                    i10 = R.string.gv5;
                    i11 = R.drawable.video_filter_lost;
                    break;
                case 115:
                    i12 = 60;
                    i10 = R.string.guw;
                    i11 = R.drawable.video_filter_central;
                    break;
                case 116:
                    i12 = 70;
                    i10 = R.string.gv7;
                    i11 = R.drawable.video_filter_northern_europe;
                    break;
                case 117:
                    i12 = 80;
                    i10 = R.string.gv_;
                    i11 = R.drawable.video_filter_rome;
                    break;
                case 118:
                    i12 = 7;
                    i10 = R.string.fb3;
                    i11 = R.drawable.video_filter_blackgold;
                    break;
                case 119:
                    i12 = 8;
                    i10 = R.string.fc5;
                    i11 = R.drawable.video_filter_orange;
                    break;
                case 120:
                    i12 = 71;
                    i10 = R.string.fc9;
                    i11 = R.drawable.video_filter_cyberpink;
                    break;
                case 121:
                    i12 = 72;
                    i10 = R.string.fb4;
                    i11 = R.drawable.video_filter_blackice;
                    break;
            }
            int i13 = i10;
            int i14 = i11;
            if (i13 != 0) {
                arrayList.add(new P0.d(19, yVar.ordinal(), i13, i14, i12));
                i10 = 0;
                i11 = 0;
            } else {
                i10 = i13;
                i11 = i14;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @JacocoForceIgnore
    public static C1110b b(y yVar, boolean z4, int i10, int i11) {
        C1110b c1110b;
        C1110b c1110b2;
        String[] strArr = yVar.f9752c;
        if (strArr == null || strArr.length == 0) {
            StringBuilder sb2 = new StringBuilder("Can't find the resources corresponding to [ ");
            sb2.append(yVar);
            sb2.append(", ");
            sb2.append(z4);
            sb2.append(", ");
            throw new IllegalStateException(C0542c0.k(sb2, "]", i10));
        }
        int iOrdinal = yVar.f9751a.ordinal();
        float[] fArr = yVar.b;
        switch (iOrdinal) {
            case 1:
                if (i10 == 1) {
                    c1110b2 = new C1110b(64, strArr[2], fArr, i11);
                } else if (i10 != 2) {
                    c1110b = new C1110b(64, z4 ? strArr[1] : strArr[0], fArr, i11);
                    c1110b2 = c1110b;
                } else {
                    c1110b2 = new C1110b(64, strArr[3], fArr, i11);
                }
                break;
            case 2:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
                c1110b2 = new C1110b(512, strArr[0], fArr, i11);
                break;
            case 3:
                c1110b = new C1110b(512, z4 ? strArr[1] : strArr[0], fArr, i11);
                c1110b2 = c1110b;
                break;
            case 7:
            case 13:
                c1110b2 = new C1110b(64, strArr[0], fArr, i11);
                break;
            default:
                c1110b2 = null;
                break;
        }
        Log.d("FilterFactory", "FilterType: " + yVar + "(" + yVar.ordinal() + ", " + c1110b2 + ")", new Object[0]);
        return c1110b2;
    }

    public static y[] c(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (final P0.a aVar : P0.a.values()) {
            if (Arrays.stream(iArr).anyMatch(new IntPredicate() { // from class: W0.w
                @Override // java.util.function.IntPredicate
                public final boolean test(int i10) {
                    return i10 == aVar.f6459a;
                }
            })) {
                arrayList.add(aVar.b[0]);
            }
        }
        y[] yVarArr = new y[arrayList.size()];
        arrayList.toArray(yVarArr);
        return yVarArr;
    }

    public static y[] d(c cVar) {
        ArrayList arrayList = new ArrayList();
        for (y yVar : y.values()) {
            if (yVar.f9751a == cVar) {
                arrayList.add(yVar);
            }
        }
        return (y[]) arrayList.toArray(new y[arrayList.size()]);
    }

    public static y[] e(int[] iArr) {
        boolean z4 = C3593b.f29847h;
        boolean z7 = C3593b.C0436b.f29857a.e.U0() == 5;
        if (Arrays.stream(iArr).anyMatch(new C0992e(2))) {
            return (z7 ? P0.a.f6434m0 : P0.a.f6433m).b;
        }
        if (Arrays.stream(iArr).anyMatch(new n(1))) {
            return (z7 ? P0.a.f6438o0 : P0.a.f6437o).b;
        }
        if (Arrays.stream(iArr).anyMatch(new e(2))) {
            return (z7 ? P0.a.f6442q0 : P0.a.f6445s).b;
        }
        if (Arrays.stream(iArr).anyMatch(new n(2))) {
            return P0.a.f6401C0.b;
        }
        if (Arrays.stream(iArr).anyMatch(new o(2))) {
            return P0.a.f6404F0.b;
        }
        if (Arrays.stream(iArr).anyMatch(new p(2))) {
            return P0.a.f6405G0.b;
        }
        if (Arrays.stream(iArr).anyMatch(new q(2))) {
            return P0.a.f6406H0.b;
        }
        return (z7 ? P0.a.f6446s0 : P0.a.f6441q).b;
    }

    public static y[] f(int[] iArr) {
        boolean z4 = C3593b.f29847h;
        boolean z7 = C3593b.C0436b.f29857a.e.U0() == 5;
        if (Arrays.stream(iArr).anyMatch(new r(2))) {
            return (z7 ? P0.a.f6436n0 : P0.a.f6435n).b;
        }
        if (Arrays.stream(iArr).anyMatch(new C0992e(1))) {
            return (z7 ? P0.a.f6440p0 : P0.a.f6439p).b;
        }
        if (Arrays.stream(iArr).anyMatch(new e(0))) {
            return (z7 ? P0.a.f6444r0 : P0.a.f6447t).b;
        }
        if (Arrays.stream(iArr).anyMatch(new f(0))) {
            return P0.a.f6403E0.b;
        }
        if (!Arrays.stream(iArr).anyMatch(new g(0)) && !Arrays.stream(iArr).anyMatch(new h(0))) {
            return (z7 ? P0.a.f6448t0 : P0.a.f6443r).b;
        }
        return P0.a.f6407I0.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ArrayList<P0.d> g() {
        y[] yVarArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ArrayList<P0.d> arrayList = new ArrayList<>();
        int i16 = 0;
        int i17 = R.string.fcm;
        int i18 = R.drawable.video_filter_image_none;
        P0.d dVar = new P0.d(7, 0, R.string.fcm, R.drawable.video_filter_image_none, 0);
        dVar.f6486h = P9.B.d(7, 0);
        dVar.f6484f = 1;
        arrayList.add(dVar);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int[] iArrT0 = c3593b.e.T0();
        C0491 c0491 = c3593b.e;
        boolean z7 = c0491.U0() == 5;
        if (Arrays.stream(iArrT0).anyMatch(new u(0))) {
            yVarArr = (z7 ? P0.a.f6451v0 : P0.a.f6452w).b;
        } else if (Arrays.stream(iArrT0).anyMatch(new v(0))) {
            yVarArr = (z7 ? P0.a.f6455x0 : P0.a.f6456y).b;
        } else if (Arrays.stream(iArrT0).anyMatch(new d(1))) {
            yVarArr = (z7 ? P0.a.f6400B0 : P0.a.f6412Z).b;
        } else if (Arrays.stream(iArrT0).anyMatch(new e(1))) {
            yVarArr = P0.a.f6403E0.b;
        } else if (Arrays.stream(iArrT0).anyMatch(new f(1)) || Arrays.stream(iArrT0).anyMatch(new g(1))) {
            yVarArr = P0.a.f6407I0.b;
        } else {
            yVarArr = (z7 ? P0.a.f6458z0 : P0.a.f6410W).b;
        }
        if (c0491.U0() == 6) {
            n(yVarArr, arrayList);
        } else {
            int i19 = 1;
            int i20 = 0;
            for (y yVar : yVarArr) {
                int i21 = 20;
                switch (yVar.ordinal()) {
                    case 177:
                        i16 = 13;
                        i17 = R.string.guz;
                        i18 = R.drawable.master_filter_fr_500_mm;
                        i20 = 141;
                        i19 = 48;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 178:
                        i16 = 14;
                        i17 = R.string.guy;
                        i18 = R.drawable.master_filter_fe_250_mm;
                        i20 = 142;
                        i19 = 49;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 179:
                        i20 = 138;
                        i10 = R.string.gv4;
                        i11 = R.drawable.master_filter_literature_art_mm;
                        i21 = 21;
                        i16 = 15;
                        break;
                    case 180:
                        i12 = R.string.gv3;
                        i20 = 137;
                        i11 = R.drawable.master_filter_green_night_mm;
                        i21 = 22;
                        i16 = 16;
                        i10 = i12;
                        break;
                    case 181:
                        i13 = R.drawable.master_filter_orange_honey_mm;
                        i20 = 139;
                        i10 = R.string.gv8;
                        i21 = 23;
                        i16 = 17;
                        i11 = i13;
                        break;
                    case 182:
                        i20 = 136;
                        i10 = R.string.gv2;
                        i11 = R.drawable.master_filter_filene_mm;
                        i21 = 50;
                        i16 = 18;
                        break;
                    case 183:
                        i16 = 19;
                        i20 = 140;
                        i10 = R.string.gv9;
                        i11 = R.drawable.master_filter_romance_mm;
                        i21 = 24;
                        break;
                    case 184:
                        i20 = 135;
                        i19 = 51;
                        i10 = R.string.gux;
                        i11 = R.drawable.master_filter_classical_mm;
                        i16 = 20;
                        i21 = i19;
                        break;
                    case 185:
                        i20 = 121;
                        i10 = R.string.fc3;
                        i11 = R.drawable.master_filter_bbp_mm;
                        i21 = 52;
                        i16 = 21;
                        break;
                    case 186:
                        i20 = 122;
                        i10 = R.string.fc0;
                        i11 = R.drawable.master_filter_mistery_mm;
                        i21 = 53;
                        i16 = 22;
                        break;
                    case 187:
                        i20 = 111;
                        i10 = R.string.fc5;
                        i11 = R.drawable.video_filter_orange;
                        i21 = 54;
                        i16 = 23;
                        break;
                    case 188:
                        i20 = 125;
                        i10 = R.string.fc1;
                        i11 = R.drawable.master_filter_tango_mm;
                        i16 = 24;
                        i21 = 15;
                        break;
                    case 189:
                        i16 = 25;
                        i14 = R.string.fc2;
                        i15 = R.drawable.master_filter_fantasy_mm;
                        i20 = 126;
                        i10 = i14;
                        i11 = i15;
                        i21 = 15;
                        break;
                    case 190:
                        i16 = 26;
                        i17 = R.string.gva;
                        i18 = R.drawable.video_filter_summer_day;
                        i20 = 102;
                        i19 = 55;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 191:
                        i17 = R.string.fbz;
                        i18 = R.drawable.color_effect_image_neutral;
                        i20 = 147;
                        i19 = 32;
                        i16 = 1;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 192:
                        i16 = 2;
                        i17 = R.string.fb6;
                        i18 = R.drawable.color_effect_image_soft;
                        i20 = 148;
                        i19 = 33;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 193:
                        i16 = 3;
                        i17 = R.string.fcd;
                        i18 = R.drawable.color_effect_image_whitening;
                        i20 = 149;
                        i19 = 34;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 194:
                        i16 = 4;
                        i17 = R.string.fb5;
                        i18 = R.drawable.color_effect_image_bright_shining;
                        i20 = 150;
                        i19 = 35;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 195:
                        i17 = R.string.fbf;
                        i18 = R.drawable.color_effect_image_freshness;
                        i20 = 151;
                        i19 = 36;
                        i16 = 5;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 196:
                        i17 = R.string.fb_;
                        i18 = R.drawable.color_effect_image_clearness;
                        i20 = 152;
                        i19 = 37;
                        i16 = 6;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 197:
                        i17 = R.string.fbh;
                        i18 = R.drawable.color_effect_image_c_64;
                        i20 = 153;
                        i19 = 38;
                        i16 = 7;
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                    case 198:
                        i16 = 8;
                        i14 = R.string.fca;
                        i15 = R.drawable.color_effect_image_v_5207;
                        i20 = 154;
                        i10 = i14;
                        i11 = i15;
                        i21 = 15;
                        break;
                    case 199:
                        i16 = 9;
                        i12 = R.string.fbg;
                        i20 = 155;
                        i11 = R.drawable.color_effect_image_h_400;
                        i21 = 16;
                        i10 = i12;
                        break;
                    case 200:
                        i16 = 10;
                        i13 = R.drawable.color_effect_image_cold_white;
                        i20 = 156;
                        i10 = R.string.g4r;
                        i21 = 17;
                        i11 = i13;
                        break;
                    case 201:
                        i16 = 11;
                        i20 = 157;
                        i10 = R.string.g4s;
                        i11 = R.drawable.color_effect_image_original;
                        i21 = 18;
                        break;
                    case 202:
                        i16 = 12;
                        i13 = R.drawable.color_effect_image_classic;
                        i20 = 158;
                        i10 = R.string.fb9;
                        i11 = i13;
                        break;
                    default:
                        i10 = i17;
                        i11 = i18;
                        i21 = i19;
                        break;
                }
                if (i10 == 0 || i11 == 0) {
                    i17 = i10;
                    i18 = i11;
                    i19 = i21;
                } else {
                    P0.d dVar2 = new P0.d("NORMAL", 7, yVar.ordinal(), i10, i11, i16, i21);
                    dVar2.f6486h = P9.B.d(7, i20);
                    arrayList.add(dVar2);
                    i17 = 0;
                    i18 = 0;
                    i19 = 0;
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static void h(y[] yVarArr, ArrayList arrayList) {
        int i10;
        int i11;
        int i12;
        int length = yVarArr.length;
        int i13 = 1;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i14 < length) {
            y yVar = yVarArr[i14];
            int iOrdinal = yVar.ordinal();
            if (iOrdinal != 57) {
                if (iOrdinal == 69) {
                    i17 = 12;
                    i15 = R.string.fcb;
                    i16 = R.drawable.color_effect_image_vivid;
                    i13 = 47;
                } else if (iOrdinal == 76) {
                    i17 = 13;
                    i10 = R.string.fb3;
                    i11 = R.drawable.video_filter_blackgold;
                    i12 = 14;
                } else if (iOrdinal == 87) {
                    i12 = 58;
                    i10 = R.string.fbw;
                    i11 = R.drawable.color_effect_image_p_160nc;
                    i17 = 14;
                } else if (iOrdinal == 223) {
                    i17 = 9;
                    i15 = R.string.f_l;
                    i16 = R.drawable.cinematic_lut_filter_color_crim;
                    i13 = 26;
                } else if (iOrdinal == 225) {
                    i17 = 10;
                    i15 = R.string.f_o;
                    i16 = R.drawable.cinematic_lut_filter_color_rmg;
                    i13 = 28;
                } else if (iOrdinal == 230) {
                    i17 = 7;
                    i15 = R.string.fb8;
                    i16 = R.drawable.color_effect_image_cc;
                    i13 = 73;
                } else if (iOrdinal == 231) {
                    i12 = 72;
                    i10 = R.string.fbx;
                    i11 = R.drawable.color_effect_image_nc;
                    i17 = 8;
                }
                i12 = i13;
                i10 = i15;
                i11 = i16;
            } else {
                i17 = 11;
                i10 = R.string.f_j;
                i11 = R.drawable.master_filter_color_flowers_dream;
                i12 = 8;
            }
            if (i10 == 0 || i11 == 0) {
                i16 = i11;
                i13 = i12;
            } else {
                arrayList.add(new P0.d("NORMAL", 10, yVar.ordinal(), i10, i11, i17, i12));
                i13 = 0;
                i16 = 0;
                i10 = 0;
            }
            i14++;
            i15 = i10;
        }
    }

    public static void i(y[] yVarArr, ArrayList arrayList) {
        int i10;
        int i11;
        int i12;
        int length = yVarArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i13 < length) {
            y yVar = yVarArr[i13];
            switch (yVar.ordinal()) {
                case 51:
                    i16 = 1;
                    i10 = R.string.fbr;
                    i11 = R.drawable.master_filter_vivid_mm;
                    i12 = 2;
                    break;
                case 52:
                    i10 = R.string.fbp;
                    i11 = R.drawable.master_filter_natrural_mm;
                    i16 = 2;
                    i12 = 3;
                    break;
                case 53:
                    i10 = R.string.fbv;
                    i11 = R.drawable.master_filter_color_monochrome_mm;
                    i16 = 3;
                    i12 = 4;
                    break;
                case 54:
                    i10 = R.string.fbu;
                    i11 = R.drawable.master_filter_color_monochrome_high_contrast_mm;
                    i16 = 4;
                    i12 = 5;
                    break;
                case 55:
                    i10 = R.string.fbn;
                    i11 = R.drawable.master_filter_color_sepia_mm;
                    i16 = 5;
                    i12 = 6;
                    break;
                case 56:
                    i10 = R.string.fbm;
                    i11 = R.drawable.master_filter_color_blue_mm;
                    i12 = 7;
                    i16 = 6;
                    break;
                default:
                    i10 = i14;
                    i11 = i15;
                    i12 = i17;
                    break;
            }
            if (i10 == 0 || i11 == 0) {
                i14 = i10;
                i17 = i12;
            } else {
                arrayList.add(new P0.d("LEICA", 10, yVar.ordinal(), i10, i11, i16, i12));
                i14 = 0;
                i17 = 0;
                i11 = 0;
            }
            i13++;
            i15 = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(int i10, y[] yVarArr, ArrayList arrayList) {
        int i11;
        int i12;
        int i13;
        boolean z4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int length = yVarArr.length;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = R.drawable.video_filter_image_none;
        int i23 = R.string.fcm;
        int i24 = i10;
        while (i19 < length) {
            y yVar = yVarArr[i19];
            int iOrdinal = yVar.ordinal();
            if (iOrdinal != 69) {
                int i25 = 14;
                if (iOrdinal != 76) {
                    if (iOrdinal == 87) {
                        i16 = R.string.fbw;
                        i17 = R.drawable.color_effect_image_p_160nc;
                        i21 = 161;
                        i18 = 58;
                    } else if (iOrdinal == 223) {
                        i20 = 9;
                        i23 = R.string.f_l;
                        i22 = R.drawable.cinematic_lut_filter_color_crim;
                        i21 = 144;
                        i24 = 26;
                    } else if (iOrdinal != 225) {
                        if (iOrdinal != 230) {
                            i25 = 8;
                            if (iOrdinal != 231) {
                                z4 = true;
                                switch (iOrdinal) {
                                    case 51:
                                        i21 = 129;
                                        i13 = R.string.fbr;
                                        i12 = R.drawable.master_filter_vivid_mm;
                                        i20 = 1;
                                        i11 = 2;
                                        break;
                                    case 52:
                                        i21 = 130;
                                        i13 = R.string.fbp;
                                        i12 = R.drawable.master_filter_natrural_mm;
                                        i20 = 2;
                                        i11 = 3;
                                        break;
                                    case 53:
                                        i21 = 131;
                                        i13 = R.string.fbv;
                                        i12 = R.drawable.master_filter_color_monochrome_mm;
                                        i20 = 3;
                                        i11 = 4;
                                        break;
                                    case 54:
                                        i21 = 132;
                                        i12 = R.drawable.master_filter_color_monochrome_high_contrast_mm;
                                        i20 = 4;
                                        i11 = 5;
                                        i13 = R.string.fbu;
                                        break;
                                    case 55:
                                        i23 = R.string.fbn;
                                        i22 = R.drawable.master_filter_color_sepia_mm;
                                        i21 = 133;
                                        i20 = 5;
                                        i11 = 6;
                                        i13 = i23;
                                        i12 = i22;
                                        break;
                                    case 56:
                                        i22 = R.drawable.master_filter_color_blue_mm;
                                        i21 = 134;
                                        i13 = R.string.fbm;
                                        i11 = 7;
                                        i20 = 6;
                                        i12 = i22;
                                        break;
                                    case 57:
                                        i20 = 11;
                                        i14 = R.string.f_j;
                                        i15 = R.drawable.master_filter_color_flowers_dream;
                                        i21 = 159;
                                        break;
                                }
                            } else {
                                i16 = R.string.fbx;
                                i17 = R.drawable.color_effect_image_nc;
                                i21 = 168;
                                i18 = 72;
                            }
                        } else {
                            i21 = 167;
                            z4 = false;
                            i11 = 73;
                            i13 = R.string.fb8;
                            i12 = R.drawable.color_effect_image_cc;
                            i20 = 7;
                        }
                        if (i13 != 0 || i12 == 0) {
                            i22 = i12;
                            i24 = i11;
                        } else {
                            P0.d dVar = new P0.d(z4 ? "LEICA" : "NORMAL", 7, yVar.ordinal(), i13, i12, i20, i11);
                            dVar.f6486h = P9.B.d(7, i21);
                            arrayList.add(dVar);
                            i24 = 0;
                            i22 = 0;
                            i13 = 0;
                        }
                        i19++;
                        i23 = i13;
                    } else {
                        i20 = 10;
                        i23 = R.string.f_o;
                        i22 = R.drawable.cinematic_lut_filter_color_rmg;
                        i21 = 146;
                        i24 = 28;
                    }
                    z4 = false;
                    i11 = i18;
                    i13 = i16;
                    i12 = i17;
                    i20 = i25;
                    if (i13 != 0) {
                        i22 = i12;
                        i24 = i11;
                    }
                    i19++;
                    i23 = i13;
                } else {
                    i20 = 13;
                    i14 = R.string.fb3;
                    i15 = R.drawable.video_filter_blackgold;
                    i21 = 110;
                }
                z4 = false;
                i13 = i14;
                i12 = i15;
                i11 = i25;
                if (i13 != 0) {
                }
                i19++;
                i23 = i13;
            } else {
                i20 = 12;
                i23 = R.string.fcb;
                i22 = R.drawable.color_effect_image_vivid;
                i21 = 160;
                i24 = 47;
            }
            z4 = false;
            i11 = i24;
            i13 = i23;
            i12 = i22;
            if (i13 != 0) {
            }
            i19++;
            i23 = i13;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void k(y[] yVarArr, ArrayList arrayList) {
        int i10;
        int i11;
        int i12;
        int length = yVarArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i13 < length) {
            y yVar = yVarArr[i13];
            int iOrdinal = yVar.ordinal();
            if (iOrdinal != 57) {
                if (iOrdinal == 69) {
                    i16 = 2;
                    i14 = R.string.fcb;
                    i15 = R.drawable.color_effect_image_vivid;
                    i17 = 47;
                } else if (iOrdinal == 73) {
                    i14 = R.string.g4u;
                    i15 = R.drawable.color_effect_image_nature;
                    i17 = 25;
                    i16 = 1;
                } else if (iOrdinal != 76) {
                    switch (iOrdinal) {
                        case 83:
                            i16 = 12;
                            i14 = R.string.fc8;
                            i15 = R.drawable.color_effect_image_f_50;
                            i17 = 46;
                            break;
                        case 84:
                            i10 = R.string.fbh;
                            i11 = R.drawable.color_effect_image_c_64;
                            i12 = 38;
                            i16 = 8;
                            break;
                        case 85:
                            i16 = 7;
                            i14 = R.string.fb1;
                            i15 = R.drawable.color_effect_image_v_5207;
                            i17 = 39;
                            break;
                        case 86:
                            i16 = 5;
                            i14 = R.string.fbe;
                            i15 = R.drawable.color_effect_image_h_400;
                            i17 = 40;
                            break;
                        case 87:
                            i16 = 6;
                            i14 = R.string.fbw;
                            i15 = R.drawable.color_effect_image_p_160nc;
                            i17 = 58;
                            break;
                        case 88:
                            i16 = 10;
                            i14 = R.string.fbi;
                            i15 = R.drawable.color_effect_image_p_400h;
                            i17 = 59;
                            break;
                        case 89:
                            i16 = 11;
                            i14 = R.string.fc4;
                            i15 = R.drawable.color_effect_image_c_50d;
                            i17 = 70;
                            break;
                        case 90:
                            i16 = 9;
                            i10 = R.string.fc_;
                            i11 = R.drawable.color_effect_image_g_200;
                            i12 = 69;
                            break;
                    }
                } else {
                    i16 = 3;
                    i14 = R.string.fb3;
                    i15 = R.drawable.video_filter_blackgold;
                    i17 = 14;
                }
                i10 = i14;
                i11 = i15;
                i12 = i17;
            } else {
                i16 = 4;
                i10 = R.string.f_j;
                i11 = R.drawable.master_filter_color_flowers_dream;
                i12 = 8;
            }
            if (i10 == 0 || i11 == 0) {
                i14 = i10;
                i17 = i12;
            } else {
                arrayList.add(new P0.d("NORMAL", 10, yVar.ordinal(), i10, i11, i16, i12));
                i14 = 0;
                i17 = 0;
                i11 = 0;
            }
            i13++;
            i15 = i11;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void l(int i10, y[] yVarArr, ArrayList arrayList) {
        int i11;
        int i12;
        int i13;
        int length = yVarArr.length;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = R.drawable.video_filter_image_none;
        int i18 = R.string.fcm;
        int i19 = i10;
        while (i14 < length) {
            y yVar = yVarArr[i14];
            int iOrdinal = yVar.ordinal();
            if (iOrdinal != 57) {
                if (iOrdinal == 69) {
                    i15 = 2;
                    i18 = R.string.fcb;
                    i17 = R.drawable.color_effect_image_vivid;
                    i16 = 160;
                    i19 = 47;
                } else if (iOrdinal == 73) {
                    i15 = 1;
                    i18 = R.string.g4u;
                    i17 = R.drawable.color_effect_image_nature;
                    i16 = 162;
                    i19 = 25;
                } else if (iOrdinal != 76) {
                    switch (iOrdinal) {
                        case 83:
                            i15 = 12;
                            i18 = R.string.fc8;
                            i17 = R.drawable.color_effect_image_f_50;
                            i16 = 166;
                            i19 = 46;
                            break;
                        case 84:
                            i16 = 153;
                            i13 = 38;
                            i11 = R.string.fbh;
                            i12 = R.drawable.color_effect_image_c_64;
                            i15 = 8;
                            break;
                        case 85:
                            i16 = 154;
                            i13 = 39;
                            i11 = R.string.fb1;
                            i12 = R.drawable.color_effect_image_v_5207;
                            i15 = 7;
                            break;
                        case 86:
                            i15 = 5;
                            i18 = R.string.fbe;
                            i17 = R.drawable.color_effect_image_h_400;
                            i16 = 155;
                            i19 = 40;
                            break;
                        case 87:
                            i15 = 6;
                            i18 = R.string.fbw;
                            i17 = R.drawable.color_effect_image_p_160nc;
                            i16 = 161;
                            i19 = 58;
                            break;
                        case 88:
                            i15 = 10;
                            i18 = R.string.fbi;
                            i17 = R.drawable.color_effect_image_p_400h;
                            i16 = 164;
                            i19 = 59;
                            break;
                        case 89:
                            i15 = 11;
                            i18 = R.string.fc4;
                            i17 = R.drawable.color_effect_image_c_50d;
                            i16 = 165;
                            i19 = 70;
                            break;
                        case 90:
                            i15 = 9;
                            i16 = 163;
                            i11 = R.string.fc_;
                            i12 = R.drawable.color_effect_image_g_200;
                            i13 = 69;
                            break;
                    }
                } else {
                    i15 = 3;
                    i18 = R.string.fb3;
                    i17 = R.drawable.video_filter_blackgold;
                    i16 = 110;
                    i19 = 14;
                }
                i13 = i19;
                i11 = i18;
                i12 = i17;
            } else {
                i15 = 4;
                i16 = 159;
                i11 = R.string.f_j;
                i12 = R.drawable.master_filter_color_flowers_dream;
                i13 = 8;
            }
            if (i11 == 0 || i12 == 0) {
                i17 = i12;
                i19 = i13;
            } else {
                P0.d dVar = new P0.d("NORMAL", 7, yVar.ordinal(), i11, i12, i15, i13);
                dVar.f6486h = P9.B.d(7, i16);
                arrayList.add(dVar);
                i19 = 0;
                i17 = 0;
                i11 = 0;
            }
            i14++;
            i18 = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(int i10, y[] yVarArr, ArrayList arrayList) {
        int i11;
        int i12;
        int i13;
        int length = yVarArr.length;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = R.drawable.video_filter_image_none;
        int i18 = R.string.fcm;
        int i19 = i10;
        while (i14 < length) {
            y yVar = yVarArr[i14];
            int iOrdinal = yVar.ordinal();
            if (iOrdinal == 69) {
                i15 = 11;
                i18 = R.string.fcb;
                i17 = R.drawable.color_effect_image_vivid;
                i16 = 160;
                i19 = 47;
            } else if (iOrdinal == 73) {
                i15 = 10;
                i18 = R.string.g4u;
                i17 = R.drawable.color_effect_image_nature;
                i16 = 162;
                i19 = 25;
            } else if (iOrdinal != 76) {
                if (iOrdinal == 90) {
                    i16 = 163;
                    i13 = R.string.fc_;
                    i12 = R.drawable.color_effect_image_g_200;
                    i15 = 7;
                    i11 = 69;
                } else if (iOrdinal == 230) {
                    i15 = 1;
                    i16 = 167;
                    i13 = R.string.fb8;
                    i12 = R.drawable.color_effect_image_cc;
                    i11 = 73;
                } else if (iOrdinal != 231) {
                    switch (iOrdinal) {
                        case 83:
                            i15 = 9;
                            i18 = R.string.fc8;
                            i17 = R.drawable.color_effect_image_f_50;
                            i16 = 166;
                            i19 = 46;
                            break;
                        case 84:
                            i15 = 6;
                            i18 = R.string.fbh;
                            i17 = R.drawable.color_effect_image_c_64;
                            i16 = 153;
                            i19 = 38;
                            break;
                        case 85:
                            i15 = 5;
                            i18 = R.string.fb1;
                            i17 = R.drawable.color_effect_image_v_5207;
                            i16 = 154;
                            i19 = 39;
                            break;
                        case 86:
                            i15 = 3;
                            i18 = R.string.fbe;
                            i17 = R.drawable.color_effect_image_h_400;
                            i16 = 155;
                            i19 = 40;
                            break;
                        case 87:
                            i15 = 4;
                            i18 = R.string.fbw;
                            i17 = R.drawable.color_effect_image_p_160nc;
                            i16 = 161;
                            i19 = 58;
                            break;
                        case 88:
                            i15 = 8;
                            i18 = R.string.fbi;
                            i17 = R.drawable.color_effect_image_p_400h;
                            i16 = 164;
                            i19 = 59;
                            break;
                    }
                } else {
                    i15 = 2;
                    i18 = R.string.fbx;
                    i17 = R.drawable.color_effect_image_nc;
                    i16 = 168;
                    i19 = 72;
                }
                if (i13 != 0 || i12 == 0) {
                    i17 = i12;
                    i19 = i11;
                } else {
                    P0.d dVar = new P0.d("NORMAL", 7, yVar.ordinal(), i13, i12, i15, i11);
                    dVar.f6486h = P9.B.d(7, i16);
                    arrayList.add(dVar);
                    i19 = 0;
                    i17 = 0;
                    i13 = 0;
                }
                i14++;
                i18 = i13;
            } else {
                i15 = 12;
                i18 = R.string.fb3;
                i17 = R.drawable.video_filter_blackgold;
                i16 = 110;
                i19 = 14;
            }
            i11 = i19;
            i13 = i18;
            i12 = i17;
            if (i13 != 0) {
                i17 = i12;
                i19 = i11;
            }
            i14++;
            i18 = i13;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(y[] yVarArr, ArrayList arrayList) {
        int i10;
        int i11;
        int i12;
        int length = yVarArr.length;
        int i13 = R.string.fcm;
        int i14 = R.drawable.video_filter_image_none;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1;
        while (i15 < length) {
            y yVar = yVarArr[i15];
            int iOrdinal = yVar.ordinal();
            if (iOrdinal == 62) {
                i16 = 10;
                i13 = R.string.g4s;
                i14 = R.drawable.color_effect_image_original;
                i17 = 157;
                i19 = 18;
            } else if (iOrdinal == 66) {
                i16 = 8;
                i13 = R.string.g4r;
                i14 = R.drawable.color_effect_image_cold_white;
                i17 = 156;
                i19 = 17;
            } else if (iOrdinal == 73) {
                i16 = 3;
                i13 = R.string.g4u;
                i14 = R.drawable.color_effect_image_nature;
                i17 = 162;
                i19 = 25;
            } else if (iOrdinal != 78) {
                switch (iOrdinal) {
                    case 84:
                        i16 = 6;
                        i13 = R.string.fbh;
                        i14 = R.drawable.color_effect_image_c_64;
                        i17 = 153;
                        i19 = 38;
                        break;
                    case 85:
                        i16 = 12;
                        i13 = R.string.fb1;
                        i14 = R.drawable.color_effect_image_v_5207;
                        i17 = 154;
                        i19 = 39;
                        i18 = R.string.fca;
                        break;
                    case 86:
                        i16 = 11;
                        i13 = R.string.fbe;
                        i14 = R.drawable.color_effect_image_h_400;
                        i17 = 155;
                        i19 = 40;
                        i18 = R.string.fbg;
                        break;
                    default:
                        switch (iOrdinal) {
                            case 92:
                                i17 = 148;
                                i19 = 33;
                                i12 = R.string.fb6;
                                i11 = R.drawable.color_effect_image_soft;
                                i16 = 1;
                                i10 = i19;
                                break;
                            case 93:
                                i16 = 4;
                                i13 = R.string.fcd;
                                i14 = R.drawable.color_effect_image_whitening;
                                i17 = 149;
                                i19 = 34;
                                break;
                            case 94:
                                i17 = 150;
                                i12 = R.string.fb5;
                                i11 = R.drawable.color_effect_image_bright_shining;
                                i10 = 35;
                                i16 = 7;
                                break;
                            case 95:
                                i16 = 2;
                                i13 = R.string.fbf;
                                i14 = R.drawable.color_effect_image_freshness;
                                i17 = 151;
                                i19 = 36;
                                break;
                            case 96:
                                i16 = 9;
                                i13 = R.string.fb_;
                                i14 = R.drawable.color_effect_image_clearness;
                                i17 = 152;
                                i19 = 37;
                                break;
                        }
                        break;
                }
                if (i12 != 0 || i11 == 0) {
                    i13 = i12;
                    i19 = i10;
                } else {
                    P0.d dVar = new P0.d("NORMAL", 7, yVar.ordinal(), i12, i11, i16, i10);
                    dVar.f6486h = P9.B.d(7, i17);
                    arrayList.add(dVar);
                    Log.v("FilterFactory", "resource=" + i18);
                    i13 = 0;
                    i19 = 0;
                    i11 = 0;
                }
                i15++;
                i14 = i11;
            } else {
                i16 = 5;
                i13 = R.string.fb9;
                i14 = R.drawable.color_effect_image_classic;
                i17 = 158;
                i19 = 20;
            }
            i12 = i13;
            i11 = i14;
            i10 = i19;
            if (i12 != 0) {
                i13 = i12;
                i19 = i10;
            }
            i15++;
            i14 = i11;
        }
    }
}
