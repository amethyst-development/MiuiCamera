package E2;

import A.X;
import A.b4;
import A3.s2;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.Z;
import Eg.C0856u;
import Eg.J;
import Hf.C0873d;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.CameraAppImpl;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.common.base.Ascii;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.util.ab;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.C3277y;
import rg.M;
import rg.b0;
import rg.c0;
import rg.h0;
import rg.i0;
import rg.j0;
import rg.m0;
import rg.p0;
import rg.q0;
import vf.C3530W;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static CameraAppImpl f2128a;

    public static /* synthetic */ void a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = al.f19774N;
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static final String b(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        kotlin.jvm.internal.l.e(parameterTypes, "parameterTypes");
        sb2.append(Xe.k.N(parameterTypes, "", "(", ")", C3530W.f29504a, 24));
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.l.e(returnType, "returnType");
        sb2.append(C0873d.b(returnType));
        return sb2.toString();
    }

    public static String c(String str) {
        String[] strArrSplit = str.replaceAll("\\t", "").split("\\n");
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(strArrSplit.length, 20);
        for (int i10 = 0; i10 < iMin; i10++) {
            strArrSplit[i10] = strArrSplit[i10].replaceAll("((java:)|(length=)|(index=)|(Index:)|(Size:))\\d+", "$1XX").replaceAll("\\$[0-9a-fA-F]{1,10}@[0-9a-fA-F]{1,10}|@[0-9a-fA-F]{1,10}|0x[0-9a-fA-F]{1,10}", "XX").replaceAll("\\d+[B,KB,MB]*", "");
        }
        for (int i11 = 0; i11 < iMin && (!strArrSplit[i11].contains("...") || !strArrSplit[i11].contains("more")); i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append('\n');
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(sb2.toString().getBytes("UTF-8"));
            StringBuilder sb3 = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i12 = b & 255;
                if (i12 < 16) {
                    sb3.append(SessionDescription.SUPPORTED_SDP_VERSION);
                }
                sb3.append(Integer.toHexString(i12));
            }
            return sb3.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UnsupportedEncodingException", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("NoSuchAlgorithmException", e2);
        }
    }

    public static int d(String str, String str2) {
        if (str2 == null) {
            throw new RuntimeException("版本号不能为空");
        }
        String[] strArrSplit = str.split(ab.f20373a);
        String[] strArrSplit2 = str2.split(ab.f20373a);
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        int length = 0;
        for (int i10 = 0; i10 < iMin; i10++) {
            length = strArrSplit[i10].length() - strArrSplit2[i10].length();
            if (length != 0 || (length = strArrSplit[i10].compareTo(strArrSplit2[i10])) != 0) {
                break;
            }
        }
        return length != 0 ? length : strArrSplit.length - strArrSplit2.length;
    }

    public static void e(String str, String str2) {
        o(3, "MarketSdk-".concat(str), str2);
    }

    public static void f(String str, String str2) {
        o(0, "MarketSdk-".concat(str), str2);
    }

    public static void g(String str, String str2, Exception exc) {
        String strConcat = "MarketSdk-".concat(str);
        if (TextUtils.isEmpty(str2) || str2.length() <= 3000) {
            q(strConcat, str2, exc);
            return;
        }
        int i10 = 0;
        while (i10 <= str2.length() / 3000) {
            int i11 = i10 * 3000;
            i10++;
            int iMin = Math.min(str2.length(), i10 * 3000);
            if (i11 < iMin) {
                q(strConcat, str2.substring(i11, iMin), exc);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: rg.C */
    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC3250C h(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        if (abstractC3250C instanceof p0) {
            return ((p0) abstractC3250C).k0();
        }
        return null;
    }

    public static int i(byte[] bArr) {
        int i10;
        byte b;
        byte b4;
        byte b10;
        byte b11;
        long j10;
        byte b12;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 94, 94);
        int[] iArr2 = iArr[20];
        iArr2[35] = 599;
        int[] iArr3 = iArr[49];
        iArr3[26] = 598;
        int[] iArr4 = iArr[41];
        iArr4[38] = 597;
        int[] iArr5 = iArr[17];
        iArr5[26] = 596;
        int[] iArr6 = iArr[32];
        iArr6[42] = 595;
        int[] iArr7 = iArr[39];
        iArr7[42] = 594;
        int[] iArr8 = iArr[45];
        iArr8[49] = 593;
        int[] iArr9 = iArr[51];
        iArr9[57] = 592;
        int[] iArr10 = iArr[50];
        iArr10[47] = 591;
        int[] iArr11 = iArr[42];
        iArr11[90] = 590;
        int[] iArr12 = iArr[52];
        iArr12[65] = 589;
        int[] iArr13 = iArr[53];
        iArr13[47] = 588;
        int[] iArr14 = iArr[19];
        iArr14[82] = 587;
        int[] iArr15 = iArr[31];
        iArr15[19] = 586;
        int[] iArr16 = iArr[40];
        iArr16[46] = 585;
        int[] iArr17 = iArr[24];
        iArr17[89] = 584;
        int[] iArr18 = iArr[23];
        iArr18[85] = 583;
        iArr2[28] = 582;
        iArr11[20] = 581;
        int[] iArr19 = iArr[34];
        iArr19[38] = 580;
        iArr8[9] = 579;
        int[] iArr20 = iArr[54];
        iArr20[50] = 578;
        int[] iArr21 = iArr[25];
        iArr21[44] = 577;
        int[] iArr22 = iArr[35];
        iArr22[66] = 576;
        iArr2[55] = 575;
        int[] iArr23 = iArr[18];
        iArr23[85] = 574;
        iArr2[31] = 573;
        iArr3[17] = 572;
        iArr4[16] = 571;
        iArr22[73] = 570;
        iArr2[34] = 569;
        int[] iArr24 = iArr[29];
        iArr24[44] = 568;
        iArr22[38] = 567;
        iArr3[9] = 566;
        int[] iArr25 = iArr[46];
        iArr25[33] = 565;
        iArr3[51] = 564;
        iArr16[89] = 563;
        int[] iArr26 = iArr[26];
        iArr26[64] = 562;
        iArr20[51] = 561;
        iArr20[36] = 560;
        iArr7[4] = 559;
        iArr13[13] = 558;
        iArr17[92] = 557;
        int[] iArr27 = iArr[27];
        iArr27[49] = 556;
        int[] iArr28 = iArr[48];
        iArr28[6] = 555;
        int[] iArr29 = iArr[21];
        iArr29[51] = 554;
        int[] iArr30 = iArr[30];
        iArr30[40] = 553;
        iArr11[92] = 552;
        iArr15[78] = 551;
        iArr21[82] = 550;
        int[] iArr31 = iArr[47];
        iArr31[0] = 549;
        iArr19[19] = 548;
        iArr31[35] = 547;
        iArr29[63] = 546;
        int[] iArr32 = iArr[43];
        iArr32[75] = 545;
        iArr29[87] = 544;
        iArr22[59] = 543;
        iArr21[34] = 542;
        iArr29[27] = 541;
        iArr7[26] = 540;
        iArr19[26] = 539;
        iArr7[52] = 538;
        iArr10[57] = 537;
        int[] iArr33 = iArr[37];
        iArr33[79] = 536;
        iArr26[24] = 535;
        int[] iArr34 = iArr[22];
        iArr34[1] = 534;
        iArr23[40] = 533;
        iArr4[33] = 532;
        iArr13[26] = 531;
        iArr20[86] = 530;
        iArr2[16] = 529;
        iArr25[74] = 528;
        iArr30[19] = 527;
        iArr8[35] = 526;
        iArr8[61] = 525;
        iArr30[9] = 524;
        iArr4[53] = 523;
        iArr4[13] = 522;
        iArr10[34] = 521;
        iArr13[86] = 520;
        iArr31[47] = 519;
        iArr34[28] = 518;
        iArr10[53] = 517;
        iArr7[70] = 516;
        int[] iArr35 = iArr[38];
        iArr35[15] = 515;
        iArr11[88] = 514;
        int[] iArr36 = iArr[16];
        iArr36[29] = 513;
        iArr27[90] = 512;
        iArr24[12] = 511;
        int[] iArr37 = iArr[44];
        iArr37[22] = 510;
        iArr19[69] = 509;
        iArr17[10] = 508;
        iArr37[11] = 507;
        iArr7[92] = 506;
        iArr3[48] = 505;
        iArr15[46] = 504;
        iArr14[50] = 503;
        iArr29[14] = 502;
        iArr6[28] = 501;
        iArr23[3] = 500;
        iArr13[9] = 499;
        iArr19[80] = 498;
        iArr28[88] = 497;
        iArr25[53] = 496;
        iArr34[53] = 495;
        int[] iArr38 = iArr[28];
        iArr38[10] = 494;
        iArr37[65] = 493;
        iArr2[10] = 492;
        iArr16[76] = 491;
        iArr31[8] = 490;
        iArr10[74] = 489;
        iArr18[62] = 488;
        iArr3[65] = 487;
        iArr38[87] = 486;
        int[] iArr39 = iArr[15];
        iArr39[48] = 485;
        iArr34[7] = 484;
        iArr14[42] = 483;
        iArr4[20] = 482;
        iArr26[55] = 481;
        iArr29[93] = 480;
        iArr15[76] = 479;
        iArr19[31] = 478;
        iArr2[66] = 477;
        iArr9[33] = 476;
        iArr19[86] = 475;
        iArr33[67] = 474;
        iArr13[53] = 473;
        iArr16[88] = 472;
        iArr7[10] = 471;
        iArr17[3] = 470;
        iArr27[25] = 469;
        iArr26[15] = 468;
        iArr29[88] = 467;
        iArr12[62] = 466;
        iArr25[81] = 465;
        iArr35[72] = 464;
        iArr5[30] = 463;
        iArr12[92] = 462;
        iArr19[90] = 461;
        iArr29[7] = 460;
        int[] iArr40 = iArr[36];
        iArr40[13] = 459;
        iArr8[41] = 458;
        iArr6[5] = 457;
        iArr26[89] = 456;
        iArr18[87] = 455;
        iArr2[39] = 454;
        iArr27[23] = 453;
        iArr21[59] = 452;
        iArr3[20] = 451;
        iArr20[77] = 450;
        iArr27[67] = 449;
        iArr31[33] = 448;
        iArr4[17] = 447;
        iArr14[81] = 446;
        iArr36[66] = 445;
        iArr8[26] = 444;
        iArr3[81] = 443;
        iArr13[55] = 442;
        iArr36[26] = 441;
        iArr20[62] = 440;
        iArr2[70] = 439;
        iArr11[35] = 438;
        iArr2[57] = 437;
        iArr19[36] = 436;
        iArr25[63] = 435;
        iArr14[45] = 434;
        iArr29[10] = 433;
        iArr12[93] = 432;
        iArr21[2] = 431;
        iArr30[57] = 430;
        iArr4[24] = 429;
        iArr38[43] = 428;
        iArr8[86] = 427;
        iArr9[56] = 426;
        iArr33[28] = 425;
        iArr12[69] = 424;
        iArr32[92] = 423;
        iArr4[31] = 422;
        iArr33[87] = 421;
        iArr31[36] = 420;
        iArr36[16] = 419;
        iArr16[56] = 418;
        iArr17[55] = 417;
        iArr5[1] = 416;
        iArr22[57] = 415;
        iArr27[50] = 414;
        iArr26[14] = 413;
        iArr10[40] = 412;
        iArr7[19] = 411;
        iArr14[89] = 410;
        iArr24[91] = 409;
        iArr5[89] = 408;
        iArr7[74] = 407;
        iArr25[39] = 406;
        iArr16[28] = 405;
        iArr8[68] = 404;
        iArr32[10] = 403;
        iArr11[13] = 402;
        iArr37[81] = 401;
        iArr4[47] = 400;
        iArr28[58] = 399;
        iArr32[68] = 398;
        iArr36[79] = 397;
        iArr14[5] = 396;
        iArr20[59] = 395;
        iArr5[36] = 394;
        iArr23[0] = 393;
        iArr4[5] = 392;
        iArr4[72] = 391;
        iArr36[39] = 390;
        iArr20[0] = 389;
        iArr9[16] = 388;
        iArr24[36] = 387;
        iArr31[5] = 386;
        iArr31[51] = 385;
        iArr37[7] = 384;
        iArr22[30] = 383;
        iArr26[9] = 382;
        iArr36[7] = 381;
        iArr6[1] = 380;
        int[] iArr41 = iArr[33];
        iArr41[76] = 379;
        iArr19[91] = 378;
        iArr12[36] = 377;
        iArr26[77] = 376;
        iArr22[48] = 375;
        iArr16[80] = 374;
        iArr4[92] = 373;
        iArr27[93] = 372;
        iArr39[17] = 371;
        iArr36[76] = 370;
        iArr9[12] = 369;
        iArr23[20] = 368;
        iArr39[54] = 367;
        iArr10[5] = 366;
        iArr41[22] = 365;
        iArr33[57] = 364;
        iArr38[47] = 363;
        iArr11[31] = 362;
        iArr23[2] = 361;
        iArr32[64] = 360;
        iArr18[47] = 359;
        iArr38[79] = 358;
        iArr21[45] = 357;
        iArr18[91] = 356;
        iArr34[19] = 355;
        iArr21[46] = 354;
        iArr34[36] = 353;
        iArr20[85] = 352;
        iArr25[20] = 351;
        iArr27[37] = 350;
        iArr26[81] = 349;
        iArr11[29] = 348;
        iArr15[90] = 347;
        iArr4[59] = 346;
        iArr17[65] = 345;
        iArr37[84] = 344;
        iArr17[90] = 343;
        iArr35[54] = 342;
        iArr38[70] = 341;
        iArr27[15] = 340;
        iArr38[80] = 339;
        iArr24[8] = 338;
        iArr8[80] = 337;
        iArr13[37] = 336;
        iArr38[65] = 335;
        iArr18[86] = 334;
        iArr7[45] = 333;
        iArr13[32] = 332;
        iArr35[68] = 331;
        iArr8[78] = 330;
        iArr32[7] = 329;
        iArr25[82] = 328;
        iArr27[38] = 327;
        iArr36[62] = 326;
        iArr17[17] = 325;
        iArr34[70] = 324;
        iArr12[28] = 323;
        iArr18[40] = 322;
        iArr38[50] = 321;
        iArr11[91] = 320;
        iArr31[76] = 319;
        iArr39[42] = 318;
        iArr32[55] = 317;
        iArr24[84] = 316;
        iArr37[90] = 315;
        iArr13[16] = 314;
        iArr34[93] = 313;
        iArr19[10] = 312;
        iArr6[53] = 311;
        iArr32[65] = 310;
        iArr38[7] = 309;
        iArr22[46] = 308;
        iArr29[39] = 307;
        iArr37[18] = 306;
        iArr16[10] = 305;
        iArr20[53] = 304;
        iArr35[74] = 303;
        iArr38[26] = 302;
        iArr39[13] = 301;
        iArr7[34] = 300;
        iArr7[46] = 299;
        iArr11[66] = 298;
        iArr41[58] = 297;
        iArr39[56] = 296;
        iArr23[51] = 295;
        iArr3[68] = 294;
        iArr30[37] = 293;
        iArr9[84] = 292;
        iArr9[9] = 291;
        iArr16[70] = 290;
        iArr4[84] = 289;
        iArr38[64] = 288;
        iArr6[88] = 287;
        iArr17[5] = 286;
        iArr13[23] = 285;
        iArr11[27] = 284;
        iArr34[38] = 283;
        iArr6[86] = 282;
        iArr19[30] = 281;
        iArr35[63] = 280;
        iArr17[59] = 279;
        iArr34[81] = 278;
        iArr6[11] = 277;
        iArr9[21] = 276;
        iArr20[41] = 275;
        iArr29[50] = 274;
        iArr18[89] = 273;
        iArr14[87] = 272;
        iArr26[7] = 271;
        iArr30[75] = 270;
        iArr32[84] = 269;
        iArr9[25] = 268;
        iArr36[67] = 267;
        iArr6[9] = 266;
        iArr28[51] = 265;
        iArr7[7] = 264;
        iArr37[88] = 263;
        iArr12[24] = 262;
        iArr18[34] = 261;
        iArr6[75] = 260;
        iArr14[10] = 259;
        iArr38[91] = 258;
        iArr6[83] = 257;
        iArr21[75] = 256;
        iArr13[45] = 255;
        iArr24[85] = 254;
        iArr13[59] = 253;
        iArr36[2] = 252;
        iArr14[78] = 251;
        iArr39[75] = 250;
        iArr9[42] = 249;
        iArr8[67] = 248;
        iArr39[74] = 247;
        iArr21[81] = 246;
        iArr33[62] = 245;
        iArr36[55] = 244;
        iArr23[38] = 243;
        iArr18[23] = 242;
        iArr35[30] = 241;
        iArr5[28] = 240;
        iArr37[73] = 239;
        iArr18[78] = 238;
        iArr16[77] = 237;
        iArr35[87] = 236;
        iArr27[19] = 235;
        iArr35[82] = 234;
        iArr33[22] = 233;
        iArr4[30] = 232;
        iArr20[9] = 231;
        iArr6[30] = 230;
        iArr30[52] = 229;
        iArr16[84] = 228;
        iArr13[57] = 227;
        iArr27[27] = 226;
        iArr35[64] = 225;
        iArr23[43] = 224;
        iArr18[69] = 223;
        iArr38[12] = 222;
        iArr10[78] = 221;
        iArr10[1] = 220;
        iArr26[88] = 219;
        iArr40[40] = 218;
        iArr41[89] = 217;
        iArr4[28] = 216;
        iArr15[77] = 215;
        iArr25[1] = 214;
        iArr31[19] = 213;
        iArr22[55] = 212;
        iArr4[21] = 211;
        iArr27[10] = 210;
        iArr6[77] = 209;
        iArr26[37] = 208;
        iArr2[33] = 207;
        iArr4[52] = 206;
        iArr6[18] = 205;
        iArr35[13] = 204;
        iArr2[18] = 203;
        iArr2[24] = 202;
        iArr8[19] = 201;
        iArr23[53] = 200;
        int[][] iArrL = l();
        int length = bArr.length;
        long j11 = 0;
        long j12 = 1;
        int i11 = 0;
        int i12 = 1;
        int i13 = 1;
        while (i11 < length - 1) {
            byte b13 = bArr[i11];
            if (b13 >= 0) {
                i11++;
            } else {
                i13++;
                if (-95 <= b13 && b13 <= -9 && -95 <= (b12 = bArr[i11 + 1]) && b12 <= -2) {
                    i12++;
                    j12 += 500;
                    int i14 = b13 + 95;
                    int i15 = iArr[i14][b12 + 95];
                    j10 = i15 != 0 ? i15 : (15 > i14 || i14 >= 55) ? 0 : 200;
                } else if (-127 > b13 || b13 > -2 || ((-128 > (b11 = bArr[i11 + 1]) || b11 > -2) && (64 > b11 || b11 > 126))) {
                    if (-127 <= b13 && b13 <= -2 && (i10 = i11 + 3) < length && 48 <= (b = bArr[i11 + 1]) && b <= 57 && -127 <= (b4 = bArr[i11 + 2]) && b4 <= -2 && 48 <= (b10 = bArr[i10]) && b10 <= 57) {
                        i12++;
                    }
                    i11 += 2;
                } else {
                    i12++;
                    j12 += 500;
                    int i16 = iArrL[b13 + Ascii.DEL][(64 > b11 || b11 > 126) ? b11 + 192 : b11 - 64];
                    if (i16 == 0) {
                        i16 = 0;
                    }
                    j10 = i16;
                }
                j11 += j10;
                i11 += 2;
            }
        }
        return ((int) (((j11 / j12) * 50.0f) + ((i12 / i13) * 50.0f))) - 1;
    }

    public static String j() {
        return new SimpleDateFormat(Global.getContext().getResources().getString(u9.d.time_stamp_date_format_minute), Locale.ENGLISH).format(new Date());
    }

    public static final q0 k(q0 q0Var, AbstractC3250C origin) {
        kotlin.jvm.internal.l.f(q0Var, "<this>");
        kotlin.jvm.internal.l.f(origin, "origin");
        return w(q0Var, h(origin));
    }

    public static int[][] l() {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 126, 191);
        int[] iArr2 = iArr[52];
        iArr2[132] = 600;
        int[] iArr3 = iArr[73];
        iArr3[135] = 599;
        int[] iArr4 = iArr[49];
        iArr4[123] = 598;
        int[] iArr5 = iArr[77];
        iArr5[146] = 597;
        int[] iArr6 = iArr[81];
        iArr6[123] = 596;
        int[] iArr7 = iArr[82];
        iArr7[144] = 595;
        int[] iArr8 = iArr[51];
        iArr8[179] = 594;
        int[] iArr9 = iArr[83];
        iArr9[154] = 593;
        int[] iArr10 = iArr[71];
        iArr10[139] = 592;
        int[] iArr11 = iArr[64];
        iArr11[139] = 591;
        int[] iArr12 = iArr[85];
        iArr12[144] = 590;
        iArr2[125] = 589;
        int[] iArr13 = iArr[88];
        iArr13[25] = 588;
        iArr6[106] = 587;
        iArr6[148] = 586;
        int[] iArr14 = iArr[62];
        iArr14[137] = 585;
        int[] iArr15 = iArr[94];
        iArr15[0] = 584;
        int[] iArr16 = iArr[1];
        iArr16[64] = 583;
        int[] iArr17 = iArr[67];
        iArr17[163] = 582;
        int[] iArr18 = iArr[20];
        iArr18[190] = 581;
        int[] iArr19 = iArr[57];
        iArr19[131] = 580;
        int[] iArr20 = iArr[29];
        iArr20[169] = 579;
        int[] iArr21 = iArr[72];
        iArr21[143] = 578;
        int[] iArr22 = iArr[0];
        iArr22[173] = 577;
        int[] iArr23 = iArr[11];
        iArr23[23] = 576;
        int[] iArr24 = iArr[61];
        iArr24[141] = 575;
        int[] iArr25 = iArr[60];
        iArr25[123] = 574;
        iArr6[114] = 573;
        iArr7[131] = 572;
        iArr17[156] = 571;
        iArr10[167] = 570;
        iArr18[50] = 569;
        iArr5[132] = 568;
        int[] iArr26 = iArr[84];
        iArr26[38] = 567;
        iArr[26][29] = 566;
        int[] iArr27 = iArr[74];
        iArr27[187] = 565;
        iArr14[116] = 564;
        iArr17[135] = 563;
        int[] iArr28 = iArr[5];
        iArr28[86] = 562;
        iArr21[186] = 561;
        int[] iArr29 = iArr[75];
        iArr29[161] = 560;
        int[] iArr30 = iArr[78];
        iArr30[130] = 559;
        iArr15[30] = 558;
        iArr26[72] = 557;
        iArr16[67] = 556;
        iArr29[172] = 555;
        iArr27[185] = 554;
        int[] iArr31 = iArr[53];
        iArr31[160] = 553;
        int[] iArr32 = iArr[123];
        iArr32[14] = 552;
        int[] iArr33 = iArr[79];
        iArr33[97] = 551;
        iArr12[110] = 550;
        iArr30[171] = 549;
        iArr2[131] = 548;
        int[] iArr34 = iArr[56];
        iArr34[100] = 547;
        int[] iArr35 = iArr[50];
        iArr35[182] = 546;
        iArr15[64] = 545;
        int[] iArr36 = iArr[106];
        iArr36[74] = 544;
        iArr23[102] = 543;
        iArr31[124] = 542;
        iArr[24][3] = 541;
        int[] iArr37 = iArr[86];
        iArr37[148] = 540;
        iArr31[184] = 539;
        iArr37[147] = 538;
        iArr[96][161] = 537;
        iArr7[77] = 536;
        int[] iArr38 = iArr[59];
        iArr38[146] = 535;
        iArr26[126] = 534;
        iArr33[132] = 533;
        iArr12[123] = 532;
        iArr10[101] = 531;
        iArr12[106] = 530;
        iArr[6][184] = 529;
        iArr19[156] = 528;
        iArr29[104] = 527;
        iArr35[137] = 526;
        iArr33[133] = 525;
        int[] iArr39 = iArr[76];
        iArr39[108] = 524;
        iArr19[142] = 523;
        iArr26[130] = 522;
        iArr2[128] = 521;
        int[] iArr40 = iArr[47];
        iArr40[44] = 520;
        iArr2[152] = 519;
        int[] iArr41 = iArr[54];
        iArr41[104] = 518;
        iArr[30][47] = 517;
        iArr10[123] = 516;
        iArr2[107] = 515;
        iArr[45][84] = 514;
        iArr[107][118] = 513;
        iArr28[161] = 512;
        int[] iArr42 = iArr[48];
        iArr42[126] = 511;
        iArr17[170] = 510;
        iArr[43][6] = 509;
        int[] iArr43 = iArr[70];
        iArr43[112] = 508;
        iArr37[174] = 507;
        iArr26[166] = 506;
        iArr33[130] = 505;
        iArr19[141] = 504;
        iArr6[178] = 503;
        iArr34[187] = 502;
        iArr6[162] = 501;
        iArr31[104] = 500;
        iArr32[35] = 499;
        iArr43[169] = 498;
        int[] iArr44 = iArr[69];
        iArr44[164] = 497;
        int[] iArr45 = iArr[109];
        iArr45[61] = 496;
        iArr3[130] = 495;
        iArr14[134] = 494;
        iArr41[125] = 493;
        iArr33[105] = 492;
        iArr43[165] = 491;
        iArr10[189] = 490;
        int[] iArr46 = iArr[23];
        iArr46[147] = 489;
        iArr8[139] = 488;
        iArr40[137] = 487;
        iArr5[123] = 486;
        iArr37[183] = 485;
        int[] iArr47 = iArr[63];
        iArr47[173] = 484;
        iArr33[144] = 483;
        iArr26[159] = 482;
        iArr25[91] = 481;
        int[] iArr48 = iArr[66];
        iArr48[187] = 480;
        iArr3[114] = 479;
        iArr12[56] = 478;
        iArr10[149] = 477;
        iArr26[189] = 476;
        int[] iArr49 = iArr[104];
        iArr49[31] = 475;
        iArr9[82] = 474;
        int[] iArr50 = iArr[68];
        iArr50[35] = 473;
        iArr23[77] = 472;
        iArr[15][155] = 471;
        iArr9[153] = 470;
        iArr10[1] = 469;
        iArr31[190] = 468;
        iArr35[135] = 467;
        int[] iArr51 = iArr[3];
        iArr51[147] = 466;
        iArr42[136] = 465;
        iArr48[166] = 464;
        int[] iArr52 = iArr[55];
        iArr52[159] = 463;
        iArr7[150] = 462;
        int[] iArr53 = iArr[58];
        iArr53[178] = 461;
        iArr11[102] = 460;
        iArr[16][106] = 459;
        iArr50[110] = 458;
        iArr41[14] = 457;
        iArr25[140] = 456;
        iArr[91][71] = 455;
        iArr41[150] = 454;
        iArr30[177] = 453;
        iArr30[117] = 452;
        iArr49[12] = 451;
        iArr3[150] = 450;
        iArr8[142] = 449;
        iArr6[145] = 448;
        iArr48[183] = 447;
        iArr8[178] = 446;
        iArr29[107] = 445;
        int[] iArr54 = iArr[65];
        iArr54[119] = 444;
        iArr44[176] = 443;
        iArr38[122] = 442;
        iArr30[160] = 441;
        iArr12[183] = 440;
        iArr[105][16] = 439;
        iArr3[110] = 438;
        iArr49[39] = 437;
        iArr[119][16] = 436;
        iArr39[162] = 435;
        iArr17[152] = 434;
        iArr7[24] = 433;
        iArr3[121] = 432;
        iArr9[83] = 431;
        iArr7[145] = 430;
        iArr4[133] = 429;
        iArr15[13] = 428;
        iArr53[139] = 427;
        iArr27[189] = 426;
        iArr48[177] = 425;
        iArr12[184] = 424;
        iArr52[183] = 423;
        iArr10[107] = 422;
        iArr23[98] = 421;
        iArr21[153] = 420;
        int[] iArr55 = iArr[2];
        iArr55[137] = 419;
        iArr38[147] = 418;
        iArr53[152] = 417;
        iArr52[144] = 416;
        iArr3[125] = 415;
        iArr2[154] = 414;
        iArr43[178] = 413;
        iArr33[148] = 412;
        iArr47[143] = 411;
        iArr35[140] = 410;
        iArr40[145] = 409;
        iArr42[123] = 408;
        iArr34[107] = 407;
        iArr26[83] = 406;
        iArr38[112] = 405;
        iArr[124][72] = 404;
        iArr33[99] = 403;
        iArr51[37] = 402;
        iArr[114][55] = 401;
        iArr12[152] = 400;
        iArr25[47] = 399;
        iArr54[96] = 398;
        iArr27[110] = 397;
        iArr37[182] = 396;
        iArr35[99] = 395;
        iArr17[186] = 394;
        iArr6[74] = 393;
        int[] iArr56 = iArr[80];
        iArr56[37] = 392;
        iArr[21][60] = 391;
        iArr[110][12] = 390;
        iArr25[162] = 389;
        iArr20[115] = 388;
        iArr9[130] = 387;
        iArr2[136] = 386;
        iArr47[114] = 385;
        iArr4[127] = 384;
        iArr9[109] = 383;
        iArr48[128] = 382;
        iArr30[136] = 381;
        iArr6[180] = 380;
        iArr39[104] = 379;
        iArr34[156] = 378;
        iArr24[23] = 377;
        iArr[4][30] = 376;
        iArr44[154] = 375;
        iArr[100][37] = 374;
        iArr41[177] = 373;
        iArr46[119] = 372;
        iArr10[171] = 371;
        iArr26[146] = 370;
        iArr18[184] = 369;
        iArr37[76] = 368;
        iArr27[132] = 367;
        iArr40[97] = 366;
        iArr7[137] = 365;
        iArr15[56] = 364;
        iArr[92][30] = 363;
        iArr[19][117] = 362;
        iArr42[173] = 361;
        iArr55[136] = 360;
        iArr[7][182] = 359;
        iArr27[188] = 358;
        int[] iArr57 = iArr[14];
        iArr57[132] = 357;
        iArr14[172] = 356;
        iArr[25][39] = 355;
        iArr12[129] = 354;
        iArr11[98] = 353;
        iArr17[127] = 352;
        iArr21[167] = 351;
        iArr19[143] = 350;
        iArr39[187] = 349;
        iArr9[181] = 348;
        iArr26[10] = 347;
        iArr52[166] = 346;
        iArr52[188] = 345;
        int[] iArr58 = iArr[13];
        iArr58[151] = 344;
        iArr14[124] = 343;
        iArr31[136] = 342;
        iArr36[57] = 341;
        iArr40[166] = 340;
        iArr45[30] = 339;
        iArr30[114] = 338;
        iArr9[19] = 337;
        iArr34[162] = 336;
        iArr25[177] = 335;
        iArr13[9] = 334;
        iArr27[163] = 333;
        iArr2[156] = 332;
        iArr10[180] = 331;
        iArr25[57] = 330;
        iArr21[173] = 329;
        iArr7[91] = 328;
        iArr8[186] = 327;
        iArr29[86] = 326;
        iArr29[78] = 325;
        iArr39[170] = 324;
        iArr25[147] = 323;
        iArr7[75] = 322;
        iArr56[148] = 321;
        iArr37[150] = 320;
        iArr58[95] = 319;
        iArr22[11] = 318;
        iArr26[190] = 317;
        iArr39[166] = 316;
        iArr57[72] = 315;
        iArr17[144] = 314;
        iArr26[44] = 313;
        iArr21[125] = 312;
        iArr48[127] = 311;
        iArr25[25] = 310;
        iArr43[146] = 309;
        iArr33[135] = 308;
        iArr41[135] = 307;
        iArr25[104] = 306;
        iArr52[132] = 305;
        iArr15[2] = 304;
        iArr41[133] = 303;
        iArr34[190] = 302;
        iArr53[174] = 301;
        iArr56[144] = 300;
        iArr12[113] = 299;
        return iArr;
    }

    public static boolean m(int i10) {
        return (i10 == 38 || i10 == 1 || i10 == 4) && L.c();
    }

    public static String n(FragmentActivity fragmentActivity, boolean z4) {
        FileInputStream fileInputStreamOpenFileInput;
        StringBuilder sb2 = new StringBuilder();
        File fileStreamPath = fragmentActivity.getFileStreamPath("video-prompter-temp.txt");
        if (fileStreamPath != null && fileStreamPath.exists() && fileStreamPath.length() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                fileInputStreamOpenFileInput = fragmentActivity.openFileInput("video-prompter-temp.txt");
            } catch (IOException e) {
                b4.c(Global.getApplication(), R.string.gvp, false);
                Log.e("VideoPrompterTextUtil", X.h(e, new StringBuilder("loadTextContent: ")), new Object[0]);
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStreamOpenFileInput));
                if (z4) {
                    try {
                        sb2.append("\n");
                    } finally {
                    }
                }
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                    sb2.append("\n");
                    b4.c(Global.getApplication(), R.string.gvp, false);
                    Log.e("VideoPrompterTextUtil", X.h(e, new StringBuilder("loadTextContent: ")), new Object[0]);
                }
                Log.d("VideoPrompterTextUtil", "loadTextContent: cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                String strV = v(sb2.toString(), '\n');
                bufferedReader.close();
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                return strV;
            } finally {
            }
        }
        return null;
    }

    public static void o(int i10, String str, String str2) {
        if (TextUtils.isEmpty(str2) || str2.length() <= 3000) {
            p(i10, str, str2);
            return;
        }
        int i11 = 0;
        while (i11 <= str2.length() / 3000) {
            int i12 = i11 * 3000;
            i11++;
            int iMin = Math.min(str2.length(), i11 * 3000);
            if (i12 < iMin) {
                p(i10, str, str2.substring(i12, iMin));
            }
        }
    }

    public static void p(int i10, String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        if (i10 == 0) {
            android.util.Log.e(str, str2);
            return;
        }
        if (i10 == 1) {
            android.util.Log.w(str, str2);
            return;
        }
        if (i10 == 2) {
            android.util.Log.i(str, str2);
        } else if (i10 == 3) {
            android.util.Log.d(str, str2);
        } else {
            if (i10 != 4) {
                return;
            }
            android.util.Log.v(str, str2);
        }
    }

    public static void q(String str, String str2, Exception exc) {
        if (str2 == null) {
            str2 = "";
        }
        android.util.Log.e(str, str2, exc);
    }

    public static String r(FileInputStream fileInputStream) {
        int i10;
        int i11;
        int i12;
        byte b;
        byte b4;
        int i13;
        byte b10;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
        bufferedInputStream.mark(4);
        byte[] bArr = new byte[3];
        try {
            bufferedInputStream.read(bArr);
            bufferedInputStream.reset();
        } catch (IOException e) {
            Log.e("VideoPrompterTextUtil", X.h(e, new StringBuilder("convertCodeAndGetText: ")), new Object[0]);
        }
        byte b11 = bArr[0];
        String strName = "utf-8";
        if (b11 != -17 || bArr[1] != -69 || bArr[2] != -65) {
            if (b11 == -1 && bArr[1] == -2) {
                strName = "unicode";
            } else if (b11 == -2 && bArr[1] == -1) {
                strName = "utf-16be";
            } else if (b11 == -1 && bArr[1] == -1) {
                strName = "utf-16le";
            } else {
                bufferedInputStream.mark(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
                byte[] bArr2 = new byte[PlaybackException.ERROR_CODE_DRM_UNSPECIFIED];
                try {
                    bufferedInputStream.read(bArr2);
                    bufferedInputStream.reset();
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    while (i14 < 6000) {
                        byte b12 = bArr2[i14];
                        if ((b12 & Ascii.DEL) == b12) {
                            i15++;
                        } else if (-64 <= b12 && b12 <= -33 && (i13 = i14 + 1) < 6000 && -128 <= (b10 = bArr2[i13]) && b10 <= -65) {
                            i16 += 2;
                            i14 = i13;
                        } else if (-32 <= b12 && b12 <= -17 && (i12 = i14 + 2) < 6000 && -128 <= (b = bArr2[i14 + 1]) && b <= -65 && -128 <= (b4 = bArr2[i12]) && b4 <= -65) {
                            i16 += 3;
                            i14 = i12;
                        }
                        i14++;
                    }
                    if (i15 == 6000 || ((i10 = (int) ((i16 / (PlaybackException.ERROR_CODE_DRM_UNSPECIFIED - i15)) * 100.0f)) <= 98 && (i10 <= 95 || i16 <= 30))) {
                        i10 = 0;
                    }
                    i11 = i(bArr2);
                } catch (IOException e2) {
                    Log.e("VideoPrompterTextUtil", X.h(e2, new StringBuilder("checkCodingTypeWithoutFlag: ")), new Object[0]);
                }
                if (i11 > i10 && i11 >= 50) {
                    strName = "gb18030";
                } else if (i10 <= i11 || i10 < 50) {
                    strName = Charset.defaultCharset().name();
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream, strName));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                    sb2.append("\n");
                } finally {
                }
            }
            if (sb2.length() <= 0 || !sb2.substring(0, 1).contentEquals("\ufeff")) {
                String strV = v(sb2.toString(), ' ');
                bufferedReader.close();
                return strV;
            }
            String strSubstring = sb2.substring(1, sb2.length());
            bufferedReader.close();
            return strSubstring;
        } catch (IOException e4) {
            b4.c(Global.getApplication(), R.string.gvp, false);
            Log.e("VideoPrompterTextUtil", X.h(e4, new StringBuilder("readTxt: ")), new Object[0]);
            return null;
        }
    }

    public static final Object s(Object obj) {
        return obj instanceof C0856u ? We.l.a(((C0856u) obj).f2480a) : obj;
    }

    public static m0 t(List list, i0 i0Var, InterfaceC0758k interfaceC0758k, ArrayList arrayList) {
        if (i0Var == null) {
            a(1);
            throw null;
        }
        if (interfaceC0758k == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        m0 m0VarU = u(list, i0Var, interfaceC0758k, arrayList, null);
        if (m0VarU != null) {
            return m0VarU;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m0 u(List list, i0 i0Var, InterfaceC0758k interfaceC0758k, ArrayList arrayList, boolean[] zArr) {
        m0 m0Var;
        if (i0Var == null) {
            a(6);
            throw null;
        }
        if (interfaceC0758k == null) {
            a(7);
            throw null;
        }
        if (arrayList == null) {
            a(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Z z4 = (Z) it.next();
            Ef.X xE0 = Ef.X.E0(interfaceC0758k, z4.getAnnotations(), z4.p(), z4.r(), z4.getName(), i10, z4.a0());
            map.put(z4.i(), new h0(xE0.m()));
            map2.put(z4, xE0);
            arrayList.add(xE0);
            i10++;
        }
        c0.a aVar = c0.b;
        b0 b0Var = new b0(map, false);
        m0 m0VarF = m0.f(i0Var, b0Var);
        m0 m0VarF2 = m0.f(new j0(i0Var), b0Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Z z7 = (Z) it2.next();
            Ef.X x2 = (Ef.X) map2.get(z7);
            for (AbstractC3250C abstractC3250C : z7.getUpperBounds()) {
                InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
                if (interfaceC0755hC instanceof Z) {
                    Z typeParameter = (Z) interfaceC0755hC;
                    kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
                    m0Var = s2.m(typeParameter, null, 6) ? m0VarF : m0VarF2;
                }
                AbstractC3250C abstractC3250CJ = m0Var.j(3, abstractC3250C);
                if (abstractC3250CJ == null) {
                    return null;
                }
                if (abstractC3250CJ != abstractC3250C && zArr != null) {
                    zArr[0] = true;
                }
                if (x2.f2322l) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + x2.G0());
                }
                if (!J.f(abstractC3250CJ)) {
                    x2.f2321k.add(abstractC3250CJ);
                }
            }
            if (x2.f2322l) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + x2.G0());
            }
            x2.f2322l = true;
        }
        return m0VarF;
    }

    public static String v(String str, char c6) {
        int length;
        if (str == null || c6 == 0 || (length = str.length()) == 0) {
            return null;
        }
        while (length > 0 && str.charAt(length - 1) <= c6) {
            length--;
        }
        return length < str.length() ? str.substring(0, length) : str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: rg.q0 */
    /* JADX WARN: Multi-variable type inference failed */
    public static final q0 w(q0 q0Var, AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(q0Var, "<this>");
        if (q0Var instanceof p0) {
            return w(((p0) q0Var).getOrigin(), abstractC3250C);
        }
        if (abstractC3250C == null || abstractC3250C.equals(q0Var)) {
            return q0Var;
        }
        if (q0Var instanceof rg.J) {
            return new M((rg.J) q0Var, abstractC3250C);
        }
        if (q0Var instanceof AbstractC3275w) {
            return new C3277y((AbstractC3275w) q0Var, abstractC3250C);
        }
        throw new We.h();
    }
}
