package e0;

import A.C0576j;
import A.C0589l2;
import A.C0638v2;
import A.N;
import A.N2;
import V1.A;
import V3.Z;
import Xb.C1116f;
import Z.a;
import a0.C1155a;
import a1.C1156a;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pair;
import b0.C1284B;
import b0.C1296f;
import b0.F;
import b0.H;
import b0.J;
import b0.W0;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspace;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.onetrack.util.ab;
import defpackage.C0491;
import f0.s0;
import j6.C2797b;
import j6.C2802g;
import java.util.LinkedHashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21580a;
    public int b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f21581a;

        static {
            r rVar = new r();
            rVar.f21580a = 0;
            rVar.b = -1;
            f21581a = rVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r7 < r4) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a() {
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (iB != 226) {
            if (iB != 254 && Z.a.f().g("pref_retain_camera_mode_key", false)) {
                p pVar = (p) Z.a.f().v(p.class);
                pVar.getClass();
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.n2()) {
                    int iR = p.r(iB);
                    int[] iArrP = pVar.p();
                    String strL = Z.a.f().l("all_support_mode_list", null);
                    if (strL != null) {
                        String[] strArrSplit = strL.split(ab.b);
                        int[] iArr = new int[strArrSplit.length];
                        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                            iArr[i10] = Integer.parseInt(strArrSplit[i10]);
                        }
                        Log.d(pVar.TAG, A.g(new StringBuilder("getAllSupportModeList   = "), iArr), new Object[0]);
                        iArrP = iArr;
                    }
                    int length = iArrP.length;
                    if (C3593b.C0436b.f29857a.e.n2()) {
                        length--;
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 >= iArrP.length) {
                            i11 = -1;
                            break;
                        }
                        int i12 = iArrP[i11];
                        if (i12 == 254) {
                            length = i11;
                        }
                        if (i12 == iR) {
                            break;
                        }
                        i11++;
                    }
                    if (i11 != -1) {
                    }
                }
                return false;
            }
        } else if (Z.a.i().f21953t) {
            return true;
        }
        return Z.a.f().H();
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public static boolean b(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3594c.d() && !F3.f.T().H() && !C3299k.a() && i10 == 1;
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public static boolean c(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3594c.d() && !C3299k.a() && !F3.f.T().H() && i10 == 176;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(C1116f c1116f, boolean z4, boolean z7, boolean z10) {
        int iB;
        String strE = c1116f.e();
        strE.getClass();
        switch (strE) {
            case "MANUAL":
            case "MANUAL_MODE":
                iB = 167;
                break;
            case "MIMOJI":
                iB = 184;
                break;
            case "SQUARE":
            case "CAPTURE":
                iB = 163;
                break;
            case "STREET":
                iB = 225;
                break;
            case "SUPER_NIGHT_VIDEO":
                iB = 214;
                break;
            case "CINEMASTER":
                iB = 164;
                break;
            case "AI_WATERMARK":
                iB = MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
                break;
            case "FRIEND_SHOT_INTER":
                iB = 226;
                break;
            case "COSMETIC_MIRROR":
                iB = 224;
                break;
            case "ULTRA_PIXEL":
                iB = 175;
                break;
            case "DOC":
                iB = 186;
                break;
            case "SLOW_MOTION":
                if (z10) {
                    iB = 172;
                    break;
                } else {
                    iB = 160;
                    break;
                }
                break;
            case "SHORT_VIDEO":
                if (z4) {
                    iB = 183;
                    break;
                } else {
                    iB = !z7 ? 161 : 190;
                    break;
                }
                break;
            case "VIDEO":
                iB = 162;
                break;
            case "CINEMATIC":
                iB = 227;
                break;
            case "FAST_MOTION":
                iB = 169;
                break;
            case "POLAROID":
                iB = 228;
                break;
            case "SUPER_NIGHT":
                iB = 173;
                break;
            case "PORTRAIT":
                iB = 171;
                break;
            case "PANORAMIC":
            case "PANORAMA":
                iB = 166;
                break;
        }
        if (com.android.camera.data.data.h.o0()) {
            if (iB == 160) {
                q qVarF = Z.a.f();
                iB = qVarF.B(qVarF.f21573r);
            }
            int iF = C3294f.t() ? f(iB) : e(iB);
            if (iB != iF) {
                iB = iF;
            }
        }
        if (iB == 160 || C1156a.c(iB) != null) {
            return iB;
        }
        return 163;
    }

    @JacocoForceIgnore
    public static int e(int i10) {
        ((p) Z.a.f().v(p.class)).getClass();
        int[] iArr = {163, 162, 171};
        for (int i11 = 0; i11 < 3; i11++) {
            if (i10 == iArr[i11]) {
                return i10;
            }
        }
        return q.D(Z.a.f().f21573r);
    }

    @JacocoForceIgnore
    public static int f(int i10) {
        ((p) Z.a.f().v(p.class)).getClass();
        int[] iArrO = p.o();
        for (int i11 = 0; i11 < 5; i11++) {
            if (i10 == iArrO[i11]) {
                return i10;
            }
        }
        return q.D(Z.a.f().f21573r);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:663:0x0569 */
    /* JADX DEBUG: Type inference failed for r3v12. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:80:0x0127. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0297 A[Catch: Exception -> 0x02d5, TryCatch #1 {Exception -> 0x02d5, blocks: (B:157:0x0291, B:165:0x02a9, B:169:0x02bb, B:168:0x02b3, B:170:0x02be, B:173:0x02c3, B:175:0x02c9, B:176:0x02cf, B:177:0x02d4, B:160:0x0297, B:163:0x02a0), top: B:658:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02a9 A[Catch: Exception -> 0x02d5, TryCatch #1 {Exception -> 0x02d5, blocks: (B:157:0x0291, B:165:0x02a9, B:169:0x02bb, B:168:0x02b3, B:170:0x02be, B:173:0x02c3, B:175:0x02c9, B:176:0x02cf, B:177:0x02d4, B:160:0x0297, B:163:0x02a0), top: B:658:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02be A[Catch: Exception -> 0x02d5, TryCatch #1 {Exception -> 0x02d5, blocks: (B:157:0x0291, B:165:0x02a9, B:169:0x02bb, B:168:0x02b3, B:170:0x02be, B:173:0x02c3, B:175:0x02c9, B:176:0x02cf, B:177:0x02d4, B:160:0x0297, B:163:0x02a0), top: B:658:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x09a7  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0a76  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0a98  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0aa8  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0b00  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0b1e  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0b31  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0b36  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015d  */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41, types: [int] */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, Integer> g(@NonNull C1116f c1116f, boolean z4, boolean z7, boolean z10) {
        boolean zC;
        boolean zL0;
        int iF;
        int i10;
        String stringExtra;
        String str;
        boolean z11;
        String stringExtra2;
        String str2;
        String str3;
        String str4;
        String queryParameter;
        Uri data;
        boolean z12;
        String str5;
        String string;
        int i11;
        int i12;
        Intent intent;
        Pair<Integer, Integer> pair;
        int i13;
        boolean z13;
        boolean z14;
        C1116f c1116f2;
        String str6;
        boolean z15;
        Pair<Integer, Integer> pair2;
        boolean z16;
        int i14;
        int intExtra;
        String str7;
        String str8;
        int iB;
        int iA;
        int iA2;
        int iE;
        String string2;
        String string3;
        String[] strArr;
        boolean z17;
        int iHashCode;
        String str9;
        boolean z18;
        Object obj;
        Object obj2;
        int i15;
        Object obj3;
        String str10;
        byte b;
        boolean z19;
        W0 w0A;
        Class<C1296f> cls;
        boolean z20;
        boolean z21;
        boolean z22;
        CharSequence charSequence;
        boolean z23;
        int i16;
        ?? A10;
        boolean zB;
        boolean z24;
        boolean z25;
        Intent intent2;
        boolean booleanExtra;
        String str11 = "android.media.action.STILL_IMAGE_CAMERA";
        q qVarF = Z.a.f();
        Z.a.i().f21955v = 0;
        qVarF.f21575t = null;
        qVarF.f21577v = 0;
        Intent intent3 = c1116f.f10117a;
        boolean z26 = C1116f.n(intent3) && C2802g.d();
        zC = c1116f.c();
        boolean z27 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.W();
        zL0 = c3593b.L0();
        boolean z28 = c3593b.C0() || c3593b.D0();
        boolean zB0 = c3593b.B0();
        boolean zO1 = c3593b.O1();
        boolean zN = C1116f.n(c1116f.f10117a);
        Intent intent4 = c1116f.f10117a;
        String action = intent4 == null ? null : intent4.getAction();
        if (action == null) {
            action = "<unknown>";
        }
        switch (action) {
            case "android.media.action.IMAGE_CAPTURE":
            case "android.media.action.IMAGE_CAPTURE_SECURE":
                iF = -1;
                i10 = 1;
                str = null;
                z11 = false;
                break;
            case "android.provider.action.MOTION_PHOTO_CAPTURE":
            case "android.provider.action.MOTION_PHOTO_CAPTURE_SECURE":
                iF = -1;
                i10 = 9;
                str = null;
                z11 = false;
                break;
            case "android.media.action.VOICE_COMMAND":
                Intent intent5 = c1116f.f10117a;
                stringExtra = intent5 == null ? "" : intent5.getStringExtra("com.android.systemui.camera_launch_source");
                str = stringExtra;
                iF = -1;
                i10 = 0;
                z11 = true;
                break;
            case "com.google.zxing.client.android.SCAN":
            case "com.android.camera.action.QR_CODE_CAPTURE":
                iF = -1;
                i10 = 3;
                str = null;
                z11 = false;
                break;
            case "com.android.systemui.action.SYSTEM_UI":
                iF = -1;
                i10 = 7;
                str = null;
                z11 = false;
                break;
            case "com.xiaomi.camera.action.VIDEO_CAST":
                iF = -1;
                i10 = 6;
                str = null;
                z11 = false;
                break;
            case "android.media.action.STILL_IMAGE_CAMERA":
            case "android.media.action.STILL_IMAGE_CAMERA_SECURE":
            case "android.media.action.VIDEO_CAMERA":
                if (!C1116f.k(c1116f.f10117a)) {
                    if ((!zL0 || !C1116f.m(c1116f.f10117a)) && zC) {
                        Intent intent6 = c1116f.f10117a;
                        if (intent6 != null) {
                            stringExtra = intent6.getStringExtra("com.android.systemui.camera_launch_source");
                        }
                        str = stringExtra;
                        iF = -1;
                        i10 = 0;
                        z11 = true;
                        break;
                    }
                    iF = -1;
                    i10 = 0;
                    str = null;
                    z11 = false;
                    break;
                } else {
                    iF = -1;
                    i10 = 8;
                    str = null;
                    z11 = false;
                    break;
                }
                break;
            case "android.media.action.VIDEO_CAPTURE":
                iF = C1116f.f(c1116f.f10117a);
                i10 = 2;
                str = null;
                z11 = false;
                break;
            case "com.android.camera.action.IDPHOTO":
                iF = -1;
                i10 = 5;
                str = null;
                z11 = false;
                break;
            default:
                iF = -1;
                i10 = 0;
                str = null;
                z11 = false;
                break;
        }
        int i17 = iF;
        if (str == null) {
            Intent intent7 = c1116f.f10117a;
            stringExtra2 = intent7 != null ? intent7.getStringExtra("com.android.systemui.camera_launch_source") : "";
        } else {
            stringExtra2 = str;
        }
        qVarF.f21575t = stringExtra2;
        String str12 = "IntentParser";
        Log.d("IntentParser", N2.g("setLaunchSource = ", stringExtra2), new Object[0]);
        if (z11) {
            int iD = d(c1116f, z28, zB0, zO1);
            if (iD == 167) {
                Z.a.a().m("pref_camera_from_pro_video_module", false);
            } else if (iD == 173) {
                Z.a.a().m("pref_camera_from_super_nigtht_video_module", false);
            } else if (iD == 180) {
                Z.a.a().m("pref_camera_from_pro_video_module", true);
            } else if (iD == 184) {
                Z.a.f().m("pref_camera_from_mimoji_video_module", false);
            } else if (iD == 203) {
                Z.a.f().m("pref_camera_from_mimoji_video_module", true);
            } else if (iD == 214) {
                Z.a.a().m("pref_camera_from_super_nigtht_video_module", true);
            }
            q qVarF2 = Z.a.f();
            boolean z29 = z28;
            if (!TextUtils.equals(c1116f.d(), "com.android.camera")) {
                charSequence = "com.android.camera";
                z23 = zB0;
            } else if (intent3 == null) {
                booleanExtra = false;
                Ib.i iVar = new Ib.i();
                z23 = zB0;
                iVar.f3746a = "key_common";
                Ib.g gVar = new Ib.g();
                charSequence = "com.android.camera";
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new H4.h(booleanExtra, iD));
                iVar.d();
            } else {
                try {
                } catch (Exception unused) {
                    booleanExtra = false;
                }
                if (!intent3.hasExtra("android.intent.extra.USE_FRONT_CAMERA")) {
                    throw new Exception("USE_FRONT_CAMERA extras has not been defined!");
                }
                booleanExtra = intent3.getBooleanExtra("android.intent.extra.USE_FRONT_CAMERA", false);
                Ib.i iVar2 = new Ib.i();
                z23 = zB0;
                iVar2.f3746a = "key_common";
                Ib.g gVar2 = new Ib.g();
                charSequence = "com.android.camera";
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.a(new H4.h(booleanExtra, iD));
                iVar2.d();
            }
            if (iD != 160) {
                i16 = i10;
                try {
                    intent2 = c1116f.f10117a;
                } catch (Exception unused2) {
                    Intent intent8 = c1116f.f10117a;
                    if (!(intent8 != null && intent8.getBooleanExtra("NoUiQuery", false))) {
                        if (a()) {
                            qVarF2.getClass();
                        } else {
                            A10 = qVarF2.A(iD);
                            zB = b(A10 == true ? 1 : 0);
                            ?? r02 = A10;
                            if (zB) {
                            }
                            pair2 = new Pair<>(Integer.valueOf((int) r02), Integer.valueOf(!c(iD) ? 166 : iD));
                            int iIntValue = pair2.first.intValue();
                            int iIntValue2 = pair2.second.intValue();
                            StringBuilder sbB = C0589l2.b(iIntValue, iIntValue2, "parseIntent: intent from voice control assist : pendingOpenId = ", ";pendingOpenModule = ", ",newIntentType = ");
                            sbB.append(i16);
                            sbB.append(", justFetch=");
                            sbB.append(z4);
                            Log.d("IntentParser", sbB.toString(), new Object[0]);
                            qVarF.f21573r = i16;
                            ((p) qVarF.v(p.class)).A(i16);
                            qVarF.f21572q = z26;
                            if (!z4) {
                            }
                        }
                    }
                }
                if ((intent2 == null && intent2.hasExtra("android.intent.extra.USE_REAR_CAMERA")) ? c1116f.f10117a.getBooleanExtra("android.intent.extra.USE_REAR_CAMERA", false) : false) {
                    Intent intent9 = c1116f.f10117a;
                    if (intent9 != null) {
                        if (!intent9.hasExtra("android.intent.extra.USE_FRONT_CAMERA")) {
                            throw new Exception("USE_FRONT_CAMERA extras has not been defined!");
                        }
                        A10 = intent9.getBooleanExtra("android.intent.extra.USE_FRONT_CAMERA", false);
                        zB = b(A10 == true ? 1 : 0);
                        ?? r022 = A10;
                        if (zB) {
                            r022 = 0;
                        }
                        pair2 = new Pair<>(Integer.valueOf((int) r022), Integer.valueOf(!c(iD) ? 166 : iD));
                        int iIntValue3 = pair2.first.intValue();
                        int iIntValue22 = pair2.second.intValue();
                        StringBuilder sbB2 = C0589l2.b(iIntValue3, iIntValue22, "parseIntent: intent from voice control assist : pendingOpenId = ", ";pendingOpenModule = ", ",newIntentType = ");
                        sbB2.append(i16);
                        sbB2.append(", justFetch=");
                        sbB2.append(z4);
                        Log.d("IntentParser", sbB2.toString(), new Object[0]);
                        qVarF.f21573r = i16;
                        ((p) qVarF.v(p.class)).A(i16);
                        qVarF.f21572q = z26;
                        if (!z4) {
                            q qVarF3 = Z.a.f();
                            if (iIntValue22 != qVarF3.B(qVarF3.f21573r)) {
                                qVarF3.Y(iIntValue22);
                                L.f15593a = iIntValue22;
                            }
                            if (iIntValue3 != qVarF3.z()) {
                                qVarF3.W(iIntValue3);
                            }
                            if (TextUtils.equals(c1116f.d(), charSequence)) {
                                int iD2 = d(c1116f, z29, z23, zO1);
                                if (iD2 == 160 || iD2 == this.b) {
                                    z25 = true;
                                    StringBuilder sbG = Mf.f.g(iD2, "parse intent, intent mode: ", ", last mode: ");
                                    sbG.append(this.b);
                                    sbG.append(", keep data item running: ");
                                    sbG.append(z25);
                                    Log.d("IntentParser", sbG.toString(), new Object[0]);
                                    if (iD2 > 160) {
                                        this.b = iD2;
                                    }
                                    z24 = z25;
                                } else {
                                    Intent intent10 = c1116f.f10117a;
                                    if (!(intent10 == null ? false : TextUtils.equals(intent10.getStringExtra("com.android.systemui.camera_launch_source"), "desk_widget_launch"))) {
                                        z25 = false;
                                    }
                                    StringBuilder sbG2 = Mf.f.g(iD2, "parse intent, intent mode: ", ", last mode: ");
                                    sbG2.append(this.b);
                                    sbG2.append(", keep data item running: ");
                                    sbG2.append(z25);
                                    Log.d("IntentParser", sbG2.toString(), new Object[0]);
                                    if (iD2 > 160) {
                                    }
                                    z24 = z25;
                                }
                            } else {
                                this.b = -1;
                                z24 = false;
                            }
                            if (!z24) {
                                Z.a.i().z();
                                SparseArray<SimpleArrayMap> sparseArray = ((C1155a) a.C0155a.f10402a.f10400a.f22313a).f10662a;
                                if (sparseArray != null) {
                                    sparseArray.clear();
                                }
                            }
                        }
                    }
                } else {
                    s0 s0VarI = Z.a.i();
                    Intent intent11 = c1116f.f10117a;
                    s0VarI.f21941h = intent11 == null ? false : TextUtils.equals(intent11.getStringExtra("com.android.systemui.camera_launch_source"), "desk_widget_launch");
                }
                A10 = 0;
                zB = b(A10 == true ? 1 : 0);
                ?? r0222 = A10;
                if (zB) {
                }
                pair2 = new Pair<>(Integer.valueOf((int) r0222), Integer.valueOf(!c(iD) ? 166 : iD));
                int iIntValue32 = pair2.first.intValue();
                int iIntValue222 = pair2.second.intValue();
                StringBuilder sbB22 = C0589l2.b(iIntValue32, iIntValue222, "parseIntent: intent from voice control assist : pendingOpenId = ", ";pendingOpenModule = ", ",newIntentType = ");
                sbB22.append(i16);
                sbB22.append(", justFetch=");
                sbB22.append(z4);
                Log.d("IntentParser", sbB22.toString(), new Object[0]);
                qVarF.f21573r = i16;
                ((p) qVarF.v(p.class)).A(i16);
                qVarF.f21572q = z26;
                if (!z4) {
                }
            } else if (!a() || z10) {
                i16 = i10;
                iD = qVarF2.B(i16);
                intent2 = c1116f.f10117a;
                if (intent2 == null) {
                    if ((intent2 == null && intent2.hasExtra("android.intent.extra.USE_REAR_CAMERA")) ? c1116f.f10117a.getBooleanExtra("android.intent.extra.USE_REAR_CAMERA", false) : false) {
                    }
                    A10 = 0;
                    zB = b(A10 == true ? 1 : 0);
                    ?? r02222 = A10;
                    if (zB) {
                    }
                    pair2 = new Pair<>(Integer.valueOf((int) r02222), Integer.valueOf(!c(iD) ? 166 : iD));
                    int iIntValue322 = pair2.first.intValue();
                    int iIntValue2222 = pair2.second.intValue();
                    StringBuilder sbB222 = C0589l2.b(iIntValue322, iIntValue2222, "parseIntent: intent from voice control assist : pendingOpenId = ", ";pendingOpenModule = ", ",newIntentType = ");
                    sbB222.append(i16);
                    sbB222.append(", justFetch=");
                    sbB222.append(z4);
                    Log.d("IntentParser", sbB222.toString(), new Object[0]);
                    qVarF.f21573r = i16;
                    ((p) qVarF.v(p.class)).A(i16);
                    qVarF.f21572q = z26;
                    if (!z4) {
                    }
                }
            } else {
                qVarF2.getClass();
                iD = q.D(i10);
                i16 = i10;
                intent2 = c1116f.f10117a;
            }
        } else {
            int i18 = i10;
            qVarF.f21573r = i18;
            ((p) qVarF.v(p.class)).A(i18);
            this.b = -1;
            String strD = c1116f.d();
            Bundle bundleExtra = intent3.getBundleExtra("foreground_input");
            if (bundleExtra != null) {
                for (String str13 : bundleExtra.keySet()) {
                    String str14 = action;
                    StringBuilder sbI = N.i("foreground_input: ", str13, " | ");
                    sbI.append(bundleExtra.get(str13));
                    Log.d("CameraAgent", sbI.toString(), new Object[0]);
                    str11 = str11;
                    str12 = str12;
                    action = str14;
                }
                str2 = action;
                str3 = str11;
                str4 = str12;
                queryParameter = bundleExtra.getString("in");
            } else {
                str2 = action;
                str3 = "android.media.action.STILL_IMAGE_CAMERA";
                str4 = "IntentParser";
                queryParameter = (!"android.nfc.action.NDEF_DISCOVERED".equals(intent3.getAction()) || (data = intent3.getData()) == null) ? null : data.getQueryParameter("foreground_input");
            }
            if (TextUtils.isEmpty(queryParameter)) {
                i11 = 0;
                string = null;
            } else {
                try {
                    string = new JSONObject(queryParameter).getString("extra_agent_workspace_parameters");
                    i11 = 0;
                } catch (JSONException e) {
                    Log.e("CameraAgent", e.toString(), new Object[0]);
                    z12 = z26;
                    str5 = "com.xiaomi.camera.action.VIDEO_CAST";
                }
            }
            if (TextUtils.isEmpty(string)) {
                string = intent3.getStringExtra("extra_agent_workspace_parameters");
            }
            str5 = "com.xiaomi.camera.action.VIDEO_CAST";
            Log.d("CameraAgent", N2.g("agentString: ", string), new Object[i11]);
            if (!TextUtils.isEmpty(string) && C0638v2.b(strD)) {
                if (bundleExtra != null) {
                    string2 = bundleExtra.getString("action_request_id");
                    string3 = bundleExtra.getString("action_callback_uri");
                } else {
                    string2 = null;
                    string3 = null;
                }
                boolean z30 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.x() <= 0) {
                    C0638v2.a(1, string2, string3);
                } else if (com.xiaomi.camera.cta.requester.c.c()) {
                    String[] strArrSplit = string.split(";");
                    String strSubstring = strArrSplit[0].substring(2);
                    String strSubstring2 = strArrSplit[1].substring(2);
                    String strSubstring3 = strArrSplit[2].substring(2);
                    intent = intent3;
                    int length = strArrSplit.length - 3;
                    String[] strArr2 = new String[length];
                    z12 = z26;
                    i12 = i18;
                    char c6 = 0;
                    System.arraycopy(strArrSplit, 3, strArr2, 0, strArrSplit.length - 3);
                    if ("workspace".equals(strSubstring)) {
                        int i19 = 0;
                        boolean z31 = false;
                        int i20 = -1;
                        int i21 = FragmentTopAlert.FRAGMENT_INFO;
                        while (i19 < length) {
                            String[] keyAndValue = BaseWorkspaceItem.getKeyAndValue(strArr2[i19]);
                            if (keyAndValue[c6].startsWith("pref_camera_mode_key_intent_")) {
                                i21 = Integer.parseInt(keyAndValue[1]);
                            } else if (keyAndValue[0].startsWith("pref_camera_id_key")) {
                                i20 = Integer.parseInt(keyAndValue[1]);
                            } else {
                                z31 = true;
                            }
                            i19++;
                            c6 = 0;
                            z31 = z31;
                        }
                        int i22 = i21;
                        if (i22 == 253) {
                            Log.e("CameraAgent", "mode illegal", new Object[0]);
                            strArr = strArr2;
                        } else {
                            com.android.camera.module.entry.a aVarC = C1156a.c(i22);
                            if (i22 != 228 || aVarC == null) {
                                strArr = strArr2;
                            } else {
                                strArr = strArr2;
                                z17 = ((p) Z.a.f().v(p.class)).f21556f.contains(228);
                                if (aVarC == null) {
                                    if (i22 != 183) {
                                        Log.e("CameraAgent", androidx.concurrent.futures.a.e(i22, " not supported"), new Object[0]);
                                        z17 = false;
                                    } else if (C1156a.c(190) != null) {
                                        i22 = 190;
                                    } else {
                                        Log.e("CameraAgent", androidx.concurrent.futures.a.e(i22, " not supported"), new Object[0]);
                                    }
                                }
                                C3593b.C0436b.f29857a.getClass();
                                boolean z32 = C3594c.c() && C3290b.Z();
                                iHashCode = strSubstring2.hashCode();
                                if (iHashCode == -1997548570) {
                                    if (iHashCode == 1445582840) {
                                        str9 = "CameraAgent";
                                        z21 = z31;
                                        obj = "Function";
                                        obj2 = "Global";
                                        i15 = i20;
                                        strSubstring2.equals(obj);
                                    } else if (iHashCode != 2135814083) {
                                        str9 = "CameraAgent";
                                        z21 = z31;
                                        obj = "Function";
                                        obj2 = "Global";
                                        i15 = i20;
                                    } else {
                                        if (strSubstring2.equals("Global")) {
                                            String featureName = strSubstring3.split("_")[0];
                                            i15 = i20;
                                            obj2 = "Global";
                                            str9 = "CameraAgent";
                                            G4.a.e("target_mode", featureName, "xiaoai", "none");
                                            Ib.i iVar3 = new Ib.i();
                                            iVar3.f3746a = "key_action";
                                            Ib.g gVar3 = new Ib.g();
                                            gVar3.f3742a = new LinkedHashMap();
                                            gVar3.b = new LinkedHashMap();
                                            gVar3.e = new LinkedHashMap();
                                            iVar3.b = gVar3;
                                            kotlin.jvm.internal.l.f(featureName, "featureName");
                                            z22 = z31;
                                            iVar3.a(new B4.a(i22, "agent_scene", featureName, null));
                                            iVar3.d();
                                        } else {
                                            str9 = "CameraAgent";
                                            i15 = i20;
                                            obj2 = "Global";
                                            z22 = z31;
                                        }
                                        obj = "Function";
                                        z21 = z22;
                                    }
                                    obj3 = ManualWorkspace.PREFIX_FOLDER_NAME;
                                    z18 = z21;
                                } else {
                                    str9 = "CameraAgent";
                                    z18 = z31;
                                    obj = "Function";
                                    obj2 = "Global";
                                    i15 = i20;
                                    obj3 = ManualWorkspace.PREFIX_FOLDER_NAME;
                                    strSubstring2.equals(obj3);
                                }
                                if (z17) {
                                    if (z32) {
                                        qVarF.f21577v = 4;
                                    } else {
                                        qVarF.f21577v = 5;
                                    }
                                    C0638v2.a(1, string2, string3);
                                    pair = new Pair<>(0, 163);
                                } else {
                                    String[] strArrSplit2 = strSubstring3.split("_");
                                    if (strArrSplit2.length == 1) {
                                        str10 = strArrSplit2[0];
                                        Z.a.i().f21943j = null;
                                    } else {
                                        String str15 = strArrSplit2[0];
                                        String str16 = strArrSplit2[1];
                                        if (C2797b.f22974R) {
                                            Z.a.i().f21943j = strSubstring3;
                                        } else {
                                            Z.a.i().f21943j = str16;
                                        }
                                        str10 = str15;
                                    }
                                    if (z32) {
                                        ((p) qVarF.v(p.class)).getClass();
                                        int[] iArrO = p.o();
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 >= 5) {
                                                z20 = false;
                                            } else if (iArrO[i23] == i22) {
                                                z20 = true;
                                            } else {
                                                i23++;
                                            }
                                        }
                                        if (z20) {
                                            if (String.valueOf(40961).equals(str10) || String.valueOf(40964).equals(str10) || !z18) {
                                                Log.d(str9, "flip sample, allowed", new Object[0]);
                                            } else {
                                                z20 = false;
                                            }
                                        }
                                        if (!z20) {
                                            Z.a.i().f21943j = null;
                                            qVarF.f21577v = 6;
                                            C0638v2.a(0, string2, string3);
                                            pair = null;
                                        }
                                    }
                                    if (!C2797b.f22994j) {
                                        Z.a.i().f21944k = str10;
                                    }
                                    Z.a.i().f21945l = str10;
                                    String[] strArr3 = !z18 ? null : strArr;
                                    switch (strSubstring2.hashCode()) {
                                        case -1997548570:
                                            b = strSubstring2.equals(obj3) ? (byte) 0 : (byte) -1;
                                            break;
                                        case 1445582840:
                                            if (strSubstring2.equals(obj)) {
                                                b = 1;
                                                break;
                                            }
                                            break;
                                        case 2135814083:
                                            if (strSubstring2.equals(obj2)) {
                                                b = 2;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (b) {
                                        case 0:
                                            Z.a.i().f21949p = strArr3;
                                            break;
                                        case 1:
                                            Z.a.i().getClass();
                                            break;
                                        case 2:
                                            Z.a.i().f21948o = strArr3;
                                            break;
                                    }
                                    if (String.valueOf(40988).equals(str10)) {
                                        if (i22 == 187) {
                                            w0A = Z.a.a();
                                            cls = C1296f.class;
                                        } else {
                                            w0A = Z.a.a();
                                            cls = H.class;
                                        }
                                        C1296f c1296f = (C1296f) w0A.v(cls);
                                        z19 = !(c1296f != null && c1296f.isContain(String.valueOf(0), c1296f.getItems(), false));
                                    } else if (!String.valueOf(41020).equals(str10) || i22 == 175) {
                                        z19 = false;
                                    } else {
                                        C3593b.C0436b.f29857a.z();
                                        z19 = true;
                                    }
                                    if (z19) {
                                        Z.a.i().f21948o = null;
                                        if (z32) {
                                            qVarF.f21577v = 4;
                                        } else {
                                            qVarF.f21577v = 5;
                                        }
                                        C0638v2.a(1, string2, string3);
                                        pair = new Pair<>(0, 163);
                                    } else {
                                        C0638v2.a(0, string2, string3);
                                        if (!String.valueOf(40961).equals(str10)) {
                                            qVarF.f21577v = 1;
                                        } else if (z32) {
                                            qVarF.f21577v = 2;
                                        } else {
                                            qVarF.f21577v = 3;
                                        }
                                        pair = new Pair<>(Integer.valueOf(i15), Integer.valueOf(i22));
                                    }
                                }
                                boolean z33 = !z7 && (a() || (pair == null));
                                i13 = i12;
                                if (this.f21580a != i13) {
                                    z13 = z12;
                                    if (qVarF.f21572q == z13) {
                                        z14 = false;
                                    }
                                    if (pair == null) {
                                        q qVarF4 = Z.a.f();
                                        c1116f2 = c1116f;
                                        Intent intent12 = c1116f2.f10117a;
                                        if (intent12 == null) {
                                            intExtra = -1;
                                            i14 = -1;
                                        } else {
                                            i14 = -1;
                                            intExtra = intent12.getIntExtra("android.intent.extras.CAMERA_FACING", -1);
                                        }
                                        if (intExtra != 0 && intExtra != 1) {
                                            intExtra = i14;
                                        }
                                        if (intExtra != i14) {
                                            Z.a.f().X(intExtra);
                                        }
                                        String str17 = str2;
                                        if (z14 && str5.equals(str17)) {
                                            iA2 = qVarF4.A(162);
                                        } else {
                                            if (c1116f.q()) {
                                                str7 = str3;
                                                if (str7.equals(str17)) {
                                                    iA = qVarF4.A(163);
                                                }
                                                iB = 163;
                                                if (b(iA)) {
                                                    iA = 0;
                                                }
                                                int i24 = 172;
                                                if (iB == 170) {
                                                    if (!C3593b.C0436b.f29857a.O1()) {
                                                        i24 = 162;
                                                    }
                                                } else if ((!Z.a.f().H() || z10) && !z14) {
                                                    i24 = iB;
                                                } else {
                                                    if (iB == 169) {
                                                        C3593b.C0436b.f29857a.h1();
                                                    } else if (iB == 172) {
                                                        C3593b.C0436b.f29857a.b1(iA);
                                                    } else if (iB == 179) {
                                                        i24 = 209;
                                                    } else if (iB == 185) {
                                                        i24 = 210;
                                                    } else if (iB == 189) {
                                                        i24 = 211;
                                                    } else if (iB == 204) {
                                                        if (C3593b.C0436b.f29857a.e.Q3()) {
                                                            i24 = 220;
                                                        }
                                                    } else if (iB != 217) {
                                                        if (iB != 219) {
                                                            if (iB == 182) {
                                                                i24 = 186;
                                                            } else if (iB != 183) {
                                                                if (iB == 207 || iB == 208 || iB == 212 || iB == 213) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i24 = iB;
                                                }
                                                if (b(iA)) {
                                                    iA = 0;
                                                }
                                                int i25 = c(i24) ? 166 : i24;
                                                if (C3294f.t()) {
                                                    int iF2 = f(i25);
                                                    iA = qVarF4.A(iF2);
                                                    i25 = iF2;
                                                }
                                                if (C3294f.w()) {
                                                    iE = e(i25);
                                                    iA = qVarF4.A(iE);
                                                } else {
                                                    iE = i25;
                                                }
                                                if (iE == 214 && !C3593b.C0436b.f29857a.e.X6()) {
                                                    iE = 173;
                                                }
                                                StringBuilder sb2 = new StringBuilder("parseIntent timeOut = ");
                                                sb2.append(z33);
                                                sb2.append(", intentChanged = ");
                                                sb2.append(z14);
                                                sb2.append(", action = ");
                                                sb2.append(str17);
                                                sb2.append(", pendingOpenId = ");
                                                sb2.append(iA);
                                                sb2.append(", pendingOpenModule = ");
                                                androidx.concurrent.futures.a.h(sb2, iE, ", intentCameraId = ", intExtra, ", intentType = ");
                                                sb2.append(i13);
                                                str6 = str4;
                                                Log.d(str6, sb2.toString(), new Object[0]);
                                                pair2 = new Pair<>(Integer.valueOf(iA), Integer.valueOf(iE));
                                                z15 = true;
                                            } else {
                                                str7 = str3;
                                            }
                                            if (c1116f.q()) {
                                                str8 = "android.media.action.VIDEO_CAMERA";
                                                if (str8.equals(str17)) {
                                                    iA2 = qVarF4.A(162);
                                                }
                                            } else {
                                                str8 = "android.media.action.VIDEO_CAMERA";
                                            }
                                            if (z14 && str7.equals(str17)) {
                                                if (zL0) {
                                                    if (C1116f.m(c1116f2.f10117a) && Objects.equals(c1116f.e(), "POLAROID")) {
                                                        iB = 228;
                                                    }
                                                    iA = qVarF4.A(iB);
                                                } else {
                                                    iB = z33 ? 163 : qVarF4.B(i13);
                                                    iA = qVarF4.A(iB);
                                                }
                                            } else if (z14 && str8.equals(str17)) {
                                                iA2 = qVarF4.A(162);
                                            } else if ("com.android.systemui.action.SYSTEM_UI".equals(str17)) {
                                                iA = qVarF4.A(186);
                                                iB = 186;
                                            } else if (i13 == 8) {
                                                iB = 163;
                                                iA = qVarF4.A(163);
                                            } else if (z14 && zN) {
                                                iA = qVarF4.A(163);
                                                iB = 163;
                                            } else if (zL0) {
                                                if (C1116f.m(c1116f2.f10117a) && Objects.equals(c1116f.e(), "POLAROID")) {
                                                    iA = qVarF4.A(228);
                                                    iB = 228;
                                                }
                                            } else if (C1116f.p(c1116f2.f10117a)) {
                                                iA2 = qVarF4.A(162);
                                            } else if (z33) {
                                                qVarF4.getClass();
                                                iB = q.D(i13);
                                                iA = intExtra < 0 ? 0 : qVarF4.A(iB);
                                            } else {
                                                iB = qVarF4.B(i13);
                                                if (intExtra == 1) {
                                                    iB = Z.a.f().B(i13);
                                                    if (iB == 166 || iB == 167) {
                                                        iB = 163;
                                                    } else if (iB == 169) {
                                                        iB = 162;
                                                    } else if (iB != 175 && iB != 225 && iB != 228) {
                                                        switch (iB) {
                                                            case 171:
                                                                boolean z34 = C3593b.f29847h;
                                                                C0491 c0491 = C3593b.C0436b.f29857a.e;
                                                                c0491.getClass();
                                                                if (!c0491.U4()) {
                                                                }
                                                                break;
                                                        }
                                                    }
                                                }
                                                int iA3 = qVarF4.A(iB);
                                                if (iB == 228) {
                                                    boolean z35 = C3593b.f29847h;
                                                    if (C3593b.C0436b.f29857a.L0()) {
                                                        ImagePrinterManger.f13154a.getClass();
                                                        if (ImagePrinterManger.c()) {
                                                            if (iB == 229 && !((Boolean) Z.impl().map(new C0576j(2)).orElse(Boolean.FALSE)).booleanValue()) {
                                                                iB = 225;
                                                            }
                                                        }
                                                        iA = iA3;
                                                    }
                                                    iB = 163;
                                                    iA = iA3;
                                                }
                                            }
                                            if (b(iA)) {
                                            }
                                            int i242 = 172;
                                            if (iB == 170) {
                                            }
                                            if (b(iA)) {
                                            }
                                            if (c(i242)) {
                                            }
                                            if (C3294f.t()) {
                                            }
                                            if (C3294f.w()) {
                                            }
                                            if (iE == 214) {
                                                iE = 173;
                                            }
                                            StringBuilder sb22 = new StringBuilder("parseIntent timeOut = ");
                                            sb22.append(z33);
                                            sb22.append(", intentChanged = ");
                                            sb22.append(z14);
                                            sb22.append(", action = ");
                                            sb22.append(str17);
                                            sb22.append(", pendingOpenId = ");
                                            sb22.append(iA);
                                            sb22.append(", pendingOpenModule = ");
                                            androidx.concurrent.futures.a.h(sb22, iE, ", intentCameraId = ", intExtra, ", intentType = ");
                                            sb22.append(i13);
                                            str6 = str4;
                                            Log.d(str6, sb22.toString(), new Object[0]);
                                            pair2 = new Pair<>(Integer.valueOf(iA), Integer.valueOf(iE));
                                            z15 = true;
                                        }
                                        iA = iA2;
                                        iB = 162;
                                        if (b(iA)) {
                                        }
                                        int i2422 = 172;
                                        if (iB == 170) {
                                        }
                                        if (b(iA)) {
                                        }
                                        if (c(i2422)) {
                                        }
                                        if (C3294f.t()) {
                                        }
                                        if (C3294f.w()) {
                                        }
                                        if (iE == 214) {
                                        }
                                        StringBuilder sb222 = new StringBuilder("parseIntent timeOut = ");
                                        sb222.append(z33);
                                        sb222.append(", intentChanged = ");
                                        sb222.append(z14);
                                        sb222.append(", action = ");
                                        sb222.append(str17);
                                        sb222.append(", pendingOpenId = ");
                                        sb222.append(iA);
                                        sb222.append(", pendingOpenModule = ");
                                        androidx.concurrent.futures.a.h(sb222, iE, ", intentCameraId = ", intExtra, ", intentType = ");
                                        sb222.append(i13);
                                        str6 = str4;
                                        Log.d(str6, sb222.toString(), new Object[0]);
                                        pair2 = new Pair<>(Integer.valueOf(iA), Integer.valueOf(iE));
                                        z15 = true;
                                    } else {
                                        c1116f2 = c1116f;
                                        str6 = str4;
                                        z15 = true;
                                        pair2 = pair;
                                    }
                                    int iIntValue4 = pair2.first.intValue();
                                    int iIntValue5 = pair2.second.intValue();
                                    if (C1116f.s(c1116f2.f10117a)) {
                                        qVarF.f21575t = null;
                                        z16 = false;
                                        Log.d(str6, "setLaunchSource = null", new Object[0]);
                                        intent.removeExtra("com.android.systemui.camera_launch_source");
                                    } else {
                                        z16 = false;
                                    }
                                    if (!z4) {
                                        qVarF.f21567l.put(qVarF.G(), Boolean.valueOf(z33));
                                        if (z14) {
                                            this.f21580a = i13;
                                            qVarF.f21574s = i17;
                                            qVarF.f21572q = z13;
                                        }
                                        q qVarF5 = Z.a.f();
                                        if (iIntValue5 != qVarF5.B(qVarF5.f21573r)) {
                                            qVarF5.Y(iIntValue5);
                                            L.f15593a = iIntValue5;
                                        }
                                        if (iIntValue4 != qVarF5.z()) {
                                            qVarF5.W(iIntValue4);
                                        }
                                        if ((z33 || z14) ? z15 : z16) {
                                            Z.a.i().z();
                                            SparseArray<SimpleArrayMap> sparseArray2 = ((C1155a) a.C0155a.f10402a.f10400a.f22313a).f10662a;
                                            if (sparseArray2 != null) {
                                                sparseArray2.clear();
                                            }
                                        }
                                        q qVarF6 = Z.a.f();
                                        W0 w0A2 = Z.a.a();
                                        int iC = qVarF6.C(iIntValue5, p.r(iIntValue5), iIntValue4, C3294f.t());
                                        s0 s0VarI2 = Z.a.i();
                                        C1155a c1155a = (C1155a) a.C0155a.f10402a.f10400a.f22313a;
                                        int iA4 = c1155a.a(iC, p.r(iC & 255), s0VarI2);
                                        c1155a.b(iA4, iC, s0VarI2);
                                        if (iA4 > 0) {
                                            c1155a.c(iA4, w0A2, iC, new com.android.camera.data.data.c[]{(com.android.camera.data.data.c) w0A2.v(C1284B.class), (com.android.camera.data.data.c) w0A2.v(J.class)});
                                        }
                                        if (iIntValue5 == 162 && qVarF6.H()) {
                                            F f10 = (F) Z.a.a().v(F.class);
                                            W0 w0A3 = Z.a.a();
                                            w0A3.f();
                                            f10.s(w0A3);
                                        }
                                        if (iIntValue5 == 163 || iIntValue5 == 167) {
                                            C3593b.C0436b.f29857a.z();
                                        }
                                    }
                                } else {
                                    z13 = z12;
                                }
                                z14 = true;
                                if (pair == null) {
                                }
                                int iIntValue42 = pair2.first.intValue();
                                int iIntValue52 = pair2.second.intValue();
                                if (C1116f.s(c1116f2.f10117a)) {
                                }
                                if (!z4) {
                                }
                            }
                            if (aVarC == null) {
                            }
                            C3593b.C0436b.f29857a.getClass();
                            if (C3594c.c()) {
                                iHashCode = strSubstring2.hashCode();
                                if (iHashCode == -1997548570) {
                                }
                                if (z17) {
                                }
                                if (z7) {
                                    i13 = i12;
                                    if (this.f21580a != i13) {
                                    }
                                    z14 = true;
                                    if (pair == null) {
                                    }
                                    int iIntValue422 = pair2.first.intValue();
                                    int iIntValue522 = pair2.second.intValue();
                                    if (C1116f.s(c1116f2.f10117a)) {
                                    }
                                    if (!z4) {
                                    }
                                }
                            }
                        }
                        z17 = false;
                        C3593b.C0436b.f29857a.getClass();
                        if (C3594c.c()) {
                        }
                    } else {
                        pair = null;
                        if (z7) {
                        }
                    }
                } else {
                    intent3.removeExtra("foreground_input");
                    C0638v2.a(-103, string2, string3);
                }
            }
            z12 = z26;
            i12 = i18;
            intent = intent3;
            pair = null;
            if (z7) {
            }
        }
        return pair2;
    }
}
