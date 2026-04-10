package A3;

import A.C0542c0;
import A.C0594m2;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import ag.C1196c;
import ag.C1199f;
import android.graphics.Rect;
import android.media.CamcorderProfile;
import android.util.Log;
import com.faceunity.pta_server.fuPTAServer;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.mediaprocess.EffectNotifier;
import hf.C2706d;
import hg.C2718b;
import java.io.File;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import mb.C2973a;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rf.C3246d;
import rg.AbstractC3250C;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: A3.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0671c2 implements EffectNotifier, Q3.a {
    public static LinkedHashSet A(C1199f c1199f, Collection collection, AbstractCollection abstractCollection, Of.e eVar, Gf.g gVar, dg.m mVar) {
        if (c1199f == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (eVar == null) {
            a(9);
            throw null;
        }
        if (gVar == null) {
            a(10);
            throw null;
        }
        if (mVar != null) {
            return y(c1199f, collection, abstractCollection, eVar, gVar, mVar, true);
        }
        a(11);
        throw null;
    }

    public static void B(String str) {
        Cc.b.b(0, "PTAClientWrapper", "setData dataPath:" + str);
        Cc.b.b(1, "PTAClientWrapper", "setData setDataMark:" + (Xb.t.i(str) ? fuPTAServer.setDataFromFilename(str) : false));
    }

    public static boolean C(int i10, boolean z4) {
        if (!C3290b.b()) {
            if (C3290b.f()) {
                return i10 != 3;
            }
            if (C3290b.b()) {
                return C3294f.f28101g - C3290b.p(i10).right > 0;
            }
            if (!Y.a.f10219f.b || z4) {
                return i10 == 0 || i10 == 4;
            }
            return false;
        }
        if (C3290b.e()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                if (i10 == 5) {
                    return true;
                }
                if (i10 == 4 && C3294f.f28108n && C3294f.z()) {
                    return true;
                }
                return i10 == 0 && C3294f.f28108n && C3294f.z();
            }
        }
        return C3290b.d() ? C3294f.f28101g - C3290b.p(i10).right > 0 : i10 == 1;
    }

    public static BigDecimal D(char[] cArr, int i10, int i11, int i12, int i13) {
        if (i11 <= i13) {
            return i11 == 0 ? BigDecimal.ZERO : new BigDecimal(cArr, i10, i11).movePointRight(i12);
        }
        int i14 = i11 / 2;
        return D(cArr, i10, i14, (i12 + i11) - i14, i13).add(D(cArr, i10 + i14, i11 - i14, i12, i13));
    }

    public static final C2706d E(File file) {
        List list;
        String path = file.getPath();
        kotlin.jvm.internal.l.c(path);
        int iK = k(path);
        String strSubstring = path.substring(0, iK);
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iK);
        kotlin.jvm.internal.l.e(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            list = Xe.w.f10168a;
        } else {
            List listG0 = Cg.p.g0(strSubstring2, new char[]{File.separatorChar});
            ArrayList arrayList = new ArrayList(Xe.m.y(listG0, 10));
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new C2706d(new File(strSubstring), list);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static String F(G7.i iVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("moduleKey", iVar.f3080a);
        JSONArray jSONArray = new JSONArray();
        for (G7.h hVar : iVar.b) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("itemKey", hVar.f3078a);
            jSONObject2.put("version", hVar.f3079c);
            jSONObject2.put("ruleId", hVar.b);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("itemInfo", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.l.e(string, "result.toString()");
        return string;
    }

    public static void G(String str, String str2) {
        Log.v(str, c(str2));
    }

    public static /* synthetic */ void a(int i10) {
        String str = i10 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 18 ? 3 : 2];
        switch (i10) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static String b() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(calendar.getTime());
    }

    public static String c(String str) {
        return "" + Thread.currentThread().getId() + " " + str;
    }

    public static void d(int i10) {
        if (2 > i10 || i10 >= 37) {
            StringBuilder sbG = Mf.f.g(i10, "radix ", " was not in valid range ");
            sbG.append(new C3246d(2, 36, 1));
            throw new IllegalArgumentException(sbG.toString());
        }
    }

    public static final void e(Bf.F f10, C1196c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(f10, "<this>");
        kotlin.jvm.internal.l.f(fqName, "fqName");
        if (f10 instanceof Bf.H) {
            ((Bf.H) f10).c(fqName, arrayList);
        } else {
            arrayList.addAll(f10.b(fqName));
        }
    }

    public static void g(String str, String str2) {
        Log.d(str, c(str2));
    }

    public static final boolean h(char c6, char c10, boolean z4) {
        if (c6 == c10) {
            return true;
        }
        if (!z4) {
            return false;
        }
        char upperCase = Character.toUpperCase(c6);
        char upperCase2 = Character.toUpperCase(c10);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static Bf.d0 i(C1199f c1199f, InterfaceC0752e interfaceC0752e) {
        if (c1199f == null) {
            a(19);
            throw null;
        }
        if (interfaceC0752e == null) {
            a(20);
            throw null;
        }
        Collection<InterfaceC0751d> constructors = interfaceC0752e.getConstructors();
        if (constructors.size() != 1) {
            return null;
        }
        for (Bf.d0 d0Var : constructors.iterator().next().e()) {
            if (d0Var.getName().equals(c1199f)) {
                return d0Var;
            }
        }
        return null;
    }

    public static final String j() {
        return (String) Y9.d.b().a("", "pref_privacy_watermark");
    }

    public static final int k(String str) {
        int iV;
        char c6 = File.separatorChar;
        int iV2 = Cg.p.V(str, c6, 0, false, 4);
        if (iV2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c6 || (iV = Cg.p.V(str, c6, 2, false, 4)) < 0) {
                return 1;
            }
            int iV3 = Cg.p.V(str, c6, iV + 1, false, 4);
            return iV3 >= 0 ? iV3 + 1 : str.length();
        }
        if (iV2 > 0 && str.charAt(iV2 - 1) == ':') {
            return iV2 + 1;
        }
        if (iV2 == -1 && Cg.p.S(str, NameUtil.COLON)) {
            return str.length();
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int l(int i10, int i11) {
        int iN = 4;
        int i12 = 3;
        b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
        int i13 = 5;
        if (i10 == 161) {
            iN = com.android.camera.data.data.v.x(i10) ? 5 : 1;
        } else if (i10 != 162) {
            if (i10 != 164 && i10 != 169 && i10 != 172 && i10 != 217) {
                if (i10 == 254) {
                    int iB = ((f0.u0) Z.a.i().v(f0.u0.class)).b();
                    if (iB == 4) {
                        iN = 0;
                    } else if (iB != 5) {
                        iN = iB;
                    }
                } else if (i10 != 179) {
                    if (i10 == 180) {
                        if (com.android.camera.data.data.v.x(i10)) {
                            iN = 5;
                        } else if (u10.getComponentValue(i10).equals("2.39x1_new")) {
                            iN = 6;
                        }
                    } else if (i10 != 189 && i10 != 190) {
                        if (i10 != 203) {
                            if (i10 == 204) {
                                boolean z4 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.n0();
                            } else if (i10 != 219 && i10 != 220) {
                                if (i10 != 226) {
                                    if (i10 != 227) {
                                        switch (i10) {
                                            case 182:
                                                iN = 0;
                                                break;
                                            case 183:
                                            case 185:
                                                break;
                                            case 184:
                                                break;
                                            default:
                                                switch (i10) {
                                                    case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                                                    case 208:
                                                    case 209:
                                                    case 210:
                                                    case 211:
                                                    case 212:
                                                    case 213:
                                                    case 214:
                                                        break;
                                                    default:
                                                        if (!com.android.camera.data.data.v.x(i10)) {
                                                            String componentValue = u10.b;
                                                            if (componentValue == null) {
                                                                componentValue = u10.getComponentValue(i10);
                                                            }
                                                            componentValue.getClass();
                                                            switch (componentValue) {
                                                                case "1x1":
                                                                    i12 = 4;
                                                                    break;
                                                                case "3x2":
                                                                    i12 = 2;
                                                                    break;
                                                                case "4x3":
                                                                    i12 = 0;
                                                                    break;
                                                                case "16x9":
                                                                    i12 = 1;
                                                                    break;
                                                                case "2.39x1":
                                                                    i12 = 5;
                                                                    break;
                                                            }
                                                            i13 = i12;
                                                        }
                                                        if (i10 != 163 || !u10.k() || com.android.camera.data.data.j.X()) {
                                                            iN = i13;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    }
                                }
                            }
                        } else if (((Tc.v) Z.a.d().a(Tc.v.class)).f8610k != 2) {
                            String componentValue2 = u10.b;
                            if (componentValue2 == null) {
                                componentValue2 = u10.getComponentValue(i10);
                            }
                            float fB = C2973a.b(componentValue2);
                            if (fB == 1.3333333f) {
                                iN = 0;
                            } else if (fB != 1.7777777f) {
                                if (fB != 1.0f) {
                                    iN = fB == 2.39f ? 5 : 3;
                                }
                            }
                        }
                    }
                }
            }
        } else if (com.android.camera.data.data.v.x(i10)) {
            iN = 5;
        } else if (i11 != -1 && CamcorderProfile.hasProfile(0, i11)) {
            CamcorderProfile camcorderProfile = CamcorderProfile.get(0, i11);
            iN = C3294f.n(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        } else if (C3294f.t()) {
            String componentValue3 = u10.b;
            if (componentValue3 == null) {
                componentValue3 = u10.getComponentValue(i10);
            }
            componentValue3.getClass();
            switch (componentValue3.hashCode()) {
                case 50858:
                    if (componentValue3.equals("1x1")) {
                    }
                    break;
                case 52781:
                    if (componentValue3.equals("3x2")) {
                    }
                    break;
                case 53743:
                    if (componentValue3.equals("4x3")) {
                    }
                    break;
                case 1515430:
                    if (componentValue3.equals("16x9")) {
                    }
                    break;
                case 1475517403:
                    if (componentValue3.equals("2.39x1")) {
                    }
                    break;
            }
            /*  JADX ERROR: Method code generation error
                java.lang.NullPointerException: Switch insn not found in header
                	at java.base/java.util.Objects.requireNonNull(Objects.java:235)
                	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                */
            /*
                java.lang.String r0 = "2.39x1"
                java.lang.String r1 = "16x9"
                java.lang.String r2 = "4x3"
                java.lang.String r3 = "3x2"
                java.lang.String r4 = "1x1"
                r5 = -1
                r6 = 4
                r7 = 3
                r8 = 2
                r9 = 0
                r10 = 1
                b0.W0 r11 = Z.a.a()
                java.lang.Class<b0.U> r12 = b0.U.class
                java.lang.Object r11 = r11.v(r12)
                b0.U r11 = (b0.U) r11
                r12 = 161(0xa1, float:2.26E-43)
                r13 = 5
                if (r14 == r12) goto L1ba
                r12 = 162(0xa2, float:2.27E-43)
                if (r14 == r12) goto L14f
                r15 = 164(0xa4, float:2.3E-43)
                if (r14 == r15) goto L1ba
                r15 = 169(0xa9, float:2.37E-43)
                if (r14 == r15) goto L1ba
                r15 = 172(0xac, float:2.41E-43)
                if (r14 == r15) goto L1ba
                r15 = 217(0xd9, float:3.04E-43)
                if (r14 == r15) goto L1ba
                r15 = 254(0xfe, float:3.56E-43)
                if (r14 == r15) goto L138
                r15 = 179(0xb3, float:2.51E-43)
                if (r14 == r15) goto L1ba
                r15 = 180(0xb4, float:2.52E-43)
                if (r14 == r15) goto L122
                r15 = 189(0xbd, float:2.65E-43)
                if (r14 == r15) goto L1ba
                r15 = 190(0xbe, float:2.66E-43)
                if (r14 == r15) goto L1ba
                r15 = 203(0xcb, float:2.84E-43)
                if (r14 == r15) goto Le0
                r15 = 204(0xcc, float:2.86E-43)
                if (r14 == r15) goto Ld8
                r15 = 219(0xdb, float:3.07E-43)
                if (r14 == r15) goto L1ba
                r15 = 220(0xdc, float:3.08E-43)
                if (r14 == r15) goto L1ba
                r15 = 226(0xe2, float:3.17E-43)
                if (r14 == r15) goto Ld5
                r15 = 227(0xe3, float:3.18E-43)
                if (r14 == r15) goto L122
                switch(r14) {
                    case 182: goto Ld2;
                    case 183: goto L1ba;
                    case 184: goto Le0;
                    case 185: goto L1ba;
                    default: goto L64;
                }
            L64:
                switch(r14) {
                    case 207: goto L1ba;
                    case 208: goto L1ba;
                    case 209: goto L1ba;
                    case 210: goto L1ba;
                    case 211: goto L1ba;
                    case 212: goto L1ba;
                    case 213: goto L1ba;
                    case 214: goto L1ba;
                    default: goto L67;
                }
            L67:
                boolean r15 = com.android.camera.data.data.v.x(r14)
                if (r15 == 0) goto L6f
                goto Lbd
            L6f:
                java.lang.String r15 = r11.b
                if (r15 == 0) goto L74
                goto L78
            L74:
                java.lang.String r15 = r11.getComponentValue(r14)
            L78:
                r15.getClass()
                int r12 = r15.hashCode()
                switch(r12) {
                    case 50858: goto La7;
                    case 52781: goto L9e;
                    case 53743: goto L95;
                    case 1515430: goto L8c;
                    case 1475517403: goto L83;
                    default: goto L82;
                }
            L82:
                goto Laf
            L83:
                boolean r15 = r15.equals(r0)
                if (r15 != 0) goto L8a
                goto Laf
            L8a:
                r5 = r6
                goto Laf
            L8c:
                boolean r15 = r15.equals(r1)
                if (r15 != 0) goto L93
                goto Laf
            L93:
                r5 = r7
                goto Laf
            L95:
                boolean r15 = r15.equals(r2)
                if (r15 != 0) goto L9c
                goto Laf
            L9c:
                r5 = r8
                goto Laf
            L9e:
                boolean r15 = r15.equals(r3)
                if (r15 != 0) goto La5
                goto Laf
            La5:
                r5 = r10
                goto Laf
            La7:
                boolean r15 = r15.equals(r4)
                if (r15 != 0) goto Lae
                goto Laf
            Lae:
                r5 = r9
            Laf:
                switch(r5) {
                    case 0: goto Lbb;
                    case 1: goto Lb9;
                    case 2: goto Lb7;
                    case 3: goto Lb5;
                    case 4: goto Lb3;
                    default: goto Lb2;
                }
            Lb2:
                goto Lbc
            Lb3:
                r7 = r13
                goto Lbc
            Lb5:
                r7 = r10
                goto Lbc
            Lb7:
                r7 = r9
                goto Lbc
            Lb9:
                r7 = r8
                goto Lbc
            Lbb:
                r7 = r6
            Lbc:
                r13 = r7
            Lbd:
                r15 = 163(0xa3, float:2.28E-43)
                if (r14 != r15) goto Lcf
                boolean r15 = r11.k()
                if (r15 == 0) goto Lcf
                boolean r15 = com.android.camera.data.data.j.X()
                if (r15 != 0) goto Lcf
                goto L1c2
            Lcf:
                r6 = r13
                goto L1c2
            Ld2:
                r6 = r9
                goto L1c2
            Ld5:
                r6 = r10
                goto L1c2
            Ld8:
                boolean r15 = w7.C3593b.f29847h
                w7.b r15 = w7.C3593b.C0436b.f29857a
                r15.n0()
                goto Ld5
            Le0:
                h0.a r15 = Z.a.d()
                java.lang.Class<Tc.v> r0 = Tc.v.class
                h0.c r15 = r15.a(r0)
                Tc.v r15 = (Tc.v) r15
                int r15 = r15.f8610k
                if (r15 != r8) goto Lf2
                goto L1c2
            Lf2:
                java.lang.String r15 = r11.b
                if (r15 == 0) goto Lf7
                goto Lfb
            Lf7:
                java.lang.String r15 = r11.getComponentValue(r14)
            Lfb:
                float r15 = mb.C2973a.b(r15)
                r0 = 1068149418(0x3faaaaaa, float:1.3333333)
                int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
                if (r0 != 0) goto L107
                goto Ld2
            L107:
                r0 = 1071877688(0x3fe38e38, float:1.7777777)
                int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
                if (r0 != 0) goto L10f
                goto Ld5
            L10f:
                r0 = 1065353216(0x3f800000, float:1.0)
                int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
                if (r0 != 0) goto L117
                goto L1c2
            L117:
                r0 = 1075377603(0x4018f5c3, float:2.39)
                int r15 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
                if (r15 != 0) goto L11f
                goto Lcf
            L11f:
                r6 = r7
                goto L1c2
            L122:
                boolean r15 = com.android.camera.data.data.v.x(r14)
                if (r15 == 0) goto L129
                goto Lcf
            L129:
                java.lang.String r15 = r11.getComponentValue(r14)
                java.lang.String r0 = "2.39x1_new"
                boolean r15 = r15.equals(r0)
                if (r15 == 0) goto Ld5
                r6 = 6
                goto L1c2
            L138:
                f0.s0 r15 = Z.a.i()
                java.lang.Class<f0.u0> r0 = f0.u0.class
                java.lang.Object r15 = r15.v(r0)
                f0.u0 r15 = (f0.u0) r15
                int r15 = r15.b()
                if (r15 == r6) goto Ld2
                if (r15 == r13) goto Ld5
                r6 = r15
                goto L1c2
            L14f:
                boolean r12 = com.android.camera.data.data.v.x(r14)
                if (r12 == 0) goto L157
                goto Lcf
            L157:
                if (r15 == r5) goto L16d
                boolean r12 = android.media.CamcorderProfile.hasProfile(r9, r15)
                if (r12 == 0) goto L16d
                android.media.CamcorderProfile r15 = android.media.CamcorderProfile.get(r9, r15)
                int r0 = r15.videoFrameWidth
                int r15 = r15.videoFrameHeight
                int r6 = s0.C3294f.n(r0, r15)
                goto L1c2
            L16d:
                boolean r15 = s0.C3294f.t()
                if (r15 == 0) goto Ld5
                java.lang.String r15 = r11.b
                if (r15 == 0) goto L178
                goto L17c
            L178:
                java.lang.String r15 = r11.getComponentValue(r14)
            L17c:
                r15.getClass()
                int r11 = r15.hashCode()
                switch(r11) {
                    case 50858: goto L1ab;
                    case 52781: goto L1a2;
                    case 53743: goto L199;
                    case 1515430: goto L190;
                    case 1475517403: goto L187;
                    default: goto L186;
                }
            L186:
                goto L1b3
            L187:
                boolean r15 = r15.equals(r0)
                if (r15 != 0) goto L18e
                goto L1b3
            L18e:
                r5 = r6
                goto L1b3
            L190:
                boolean r15 = r15.equals(r1)
                if (r15 != 0) goto L197
                goto L1b3
            L197:
                r5 = r7
                goto L1b3
            L199:
                boolean r15 = r15.equals(r2)
                if (r15 != 0) goto L1a0
                goto L1b3
            L1a0:
                r5 = r8
                goto L1b3
            L1a2:
                boolean r15 = r15.equals(r3)
                if (r15 != 0) goto L1a9
                goto L1b3
            L1a9:
                r5 = r10
                goto L1b3
            L1ab:
                boolean r15 = r15.equals(r4)
                if (r15 != 0) goto L1b2
                goto L1b3
            L1b2:
                r5 = r9
            L1b3:
                switch(r5) {
                    case 0: goto L1c2;
                    case 1: goto L1b8;
                    case 2: goto Ld2;
                    case 3: goto Ld5;
                    case 4: goto Lcf;
                    default: goto L1b6;
                }
            L1b6:
                goto L11f
            L1b8:
                r6 = r8
                goto L1c2
            L1ba:
                boolean r15 = com.android.camera.data.data.v.x(r14)
                if (r15 == 0) goto Ld5
                goto Lcf
            L1c2:
                java.lang.String r15 = "configVariables mode:"
                java.lang.String r0 = ", uiStyle:"
                java.lang.String r14 = A.B2.e(r14, r6, r15, r0)
                java.lang.Object[] r15 = new java.lang.Object[r9]
                java.lang.String r0 = "PaintConditionUtil"
                com.android.camera.log.Log.i(r0, r14, r15)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: A3.C0671c2.l(int, int):int");
        }

        public static void m(String str, String str2) {
            Log.i(str, c(str2));
        }

        public static final boolean n(Bf.F f10, C1196c fqName) {
            kotlin.jvm.internal.l.f(f10, "<this>");
            kotlin.jvm.internal.l.f(fqName, "fqName");
            return f10 instanceof Bf.H ? ((Bf.H) f10).a(fqName) : t(f10, fqName).isEmpty();
        }

        public static boolean o(int i10) {
            if (203 == i10) {
                return !((Tc.v) Z.a.d().a(Tc.v.class)).c();
            }
            return false;
        }

        public static final boolean p() {
            return ((Boolean) Y9.d.b().a(Boolean.FALSE, "pref_privacy_watermark_enabled")).booleanValue();
        }

        public static void q(int i10) {
            if (204 == i10) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.n0();
            }
        }

        public static boolean r(char c6) {
            return Character.isWhitespace(c6) || Character.isSpaceChar(c6);
        }

        public static void s(Object obj, String str) {
            if (obj == null) {
                throw new NullPointerException(str.concat(" cannot be null"));
            }
        }

        public static final ArrayList t(Bf.F f10, C1196c fqName) {
            kotlin.jvm.internal.l.f(f10, "<this>");
            kotlin.jvm.internal.l.f(fqName, "fqName");
            ArrayList arrayList = new ArrayList();
            e(f10, fqName, arrayList);
            return arrayList;
        }

        public static BigDecimal u(String str) {
            String strK;
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            try {
                return length < 500 ? new BigDecimal(charArray, 0, length) : v(charArray, length, length / 10);
            } catch (ArithmeticException | NumberFormatException e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "Not a valid number representation";
                }
                if (length <= 1000) {
                    strK = new String(charArray, 0, length);
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(new String(Arrays.copyOfRange(charArray, 0, 1000)));
                    sb2.append("(truncated, full length is ");
                    strK = C0542c0.k(sb2, " chars)", charArray.length);
                }
                throw new NumberFormatException(A.N.g("Value \"", strK, "\" can not be represented as `java.math.BigDecimal`, reason: ", message));
            }
        }

        public static BigDecimal v(char[] cArr, int i10, int i11) {
            int i12;
            BigDecimal bigDecimalD;
            int i13 = i10;
            int i14 = -1;
            int i15 = -1;
            int i16 = 0;
            boolean z4 = false;
            boolean z7 = false;
            int i17 = 0;
            boolean z10 = false;
            for (int i18 = 0; i18 < i13; i18++) {
                char c6 = cArr[i18];
                if (c6 != '+') {
                    if (c6 == 'E' || c6 == 'e') {
                        if (i14 >= 0) {
                            throw new NumberFormatException("Multiple exponent markers");
                        }
                        i14 = i18;
                    } else if (c6 != '-') {
                        if (c6 == '.') {
                            if (i15 >= 0) {
                                throw new NumberFormatException("Multiple decimal points");
                            }
                            i15 = i18;
                        } else if (i15 >= 0 && i14 == -1) {
                            i16++;
                        }
                    } else if (i14 >= 0) {
                        if (z7) {
                            throw new NumberFormatException("Multiple signs in exponent");
                        }
                        z7 = true;
                    } else {
                        if (z4) {
                            throw new NumberFormatException("Multiple signs in number");
                        }
                        i17 = i18 + 1;
                        z4 = true;
                        z10 = true;
                    }
                } else if (i14 >= 0) {
                    if (z7) {
                        throw new NumberFormatException("Multiple signs in exponent");
                    }
                    z7 = true;
                } else {
                    if (z4) {
                        throw new NumberFormatException("Multiple signs in number");
                    }
                    i17 = i18 + 1;
                    z4 = true;
                }
            }
            if (i14 >= 0) {
                i12 = Integer.parseInt(new String(cArr, i14 + 1, (i13 - i14) - 1));
                long j10 = i12;
                long j11 = ((long) i16) - j10;
                if (j11 > 2147483647L || j11 < -2147483648L) {
                    StringBuilder sb2 = new StringBuilder("Scale out of range: ");
                    sb2.append(j11);
                    sb2.append(" while adjusting scale ");
                    sb2.append(i16);
                    throw new NumberFormatException(C0594m2.c(j10, " to exponent ", sb2));
                }
                i16 = (int) j11;
                i13 = i14;
            } else {
                i12 = 0;
            }
            if (i15 >= 0) {
                int i19 = (i13 - i15) - 1;
                bigDecimalD = D(cArr, i17, i15 - i17, i12, i11).add(D(cArr, i15 + 1, i19, i12 - i19, i11));
            } else {
                bigDecimalD = D(cArr, i17, i13 - i17, i12, i11);
            }
            if (i16 != 0) {
                bigDecimalD = bigDecimalD.setScale(i16);
            }
            return z10 ? bigDecimalD.negate() : bigDecimalD;
        }

        public static final void w(Jf.a aVar, Jf.b from, InterfaceC0752e scopeOwner, C1199f name) {
            kotlin.jvm.internal.l.f(aVar, "<this>");
            kotlin.jvm.internal.l.f(from, "from");
            kotlin.jvm.internal.l.f(scopeOwner, "scopeOwner");
            kotlin.jvm.internal.l.f(name, "name");
        }

        public static final void x(Jf.a aVar, Jf.b from, Bf.E scopeOwner, C1199f name) {
            kotlin.jvm.internal.l.f(aVar, "<this>");
            kotlin.jvm.internal.l.f(from, "from");
            kotlin.jvm.internal.l.f(scopeOwner, "scopeOwner");
            kotlin.jvm.internal.l.f(name, "name");
            scopeOwner.c().b();
            kotlin.jvm.internal.l.e(name.b(), "name.asString()");
        }

        public static LinkedHashSet y(C1199f c1199f, Collection collection, Collection collection2, InterfaceC0752e interfaceC0752e, ng.r rVar, dg.m mVar, boolean z4) {
            if (c1199f == null) {
                a(12);
                throw null;
            }
            if (collection == null) {
                a(13);
                throw null;
            }
            if (interfaceC0752e == null) {
                a(15);
                throw null;
            }
            if (rVar == null) {
                a(16);
                throw null;
            }
            if (mVar == null) {
                a(17);
                throw null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            mVar.h(c1199f, collection, collection2, interfaceC0752e, new Lf.a(rVar, linkedHashSet, z4));
            return linkedHashSet;
        }

        public static LinkedHashSet z(C1199f c1199f, AbstractCollection abstractCollection, Collection collection, InterfaceC0752e interfaceC0752e, ng.r rVar, dg.m mVar) {
            if (c1199f == null) {
                a(0);
                throw null;
            }
            if (interfaceC0752e == null) {
                a(3);
                throw null;
            }
            if (rVar == null) {
                a(4);
                throw null;
            }
            if (mVar != null) {
                return y(c1199f, abstractCollection, collection, interfaceC0752e, rVar, mVar, false);
            }
            a(5);
            throw null;
        }

        public rg.f0 f(Bf.Z z4, Pf.a typeAttr, rg.d0 typeParameterUpperBoundEraser, AbstractC3250C erasedUpperBound) {
            kotlin.jvm.internal.l.f(typeAttr, "typeAttr");
            kotlin.jvm.internal.l.f(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
            kotlin.jvm.internal.l.f(erasedUpperBound, "erasedUpperBound");
            if (!(typeAttr instanceof Pf.a)) {
                kotlin.jvm.internal.l.f(typeAttr, "typeAttr");
                kotlin.jvm.internal.l.f(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
                kotlin.jvm.internal.l.f(erasedUpperBound, "erasedUpperBound");
                return new rg.h0(3, erasedUpperBound);
            }
            if (!typeAttr.f7936c) {
                typeAttr = Pf.a.a(typeAttr, Pf.b.f7938a, false, null, null, 61);
            }
            int iOrdinal = typeAttr.b.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return new rg.h0(1, erasedUpperBound);
                }
                throw new We.h();
            }
            int iR = z4.r();
            boolean z7 = true;
            if (iR != 1) {
                if (iR == 2) {
                    z7 = false;
                } else if (iR != 3) {
                    throw null;
                }
            }
            if (!z7) {
                return new rg.h0(1, C2718b.e(z4).n());
            }
            List<Bf.Z> parameters = erasedUpperBound.D0().getParameters();
            kotlin.jvm.internal.l.e(parameters, "erasedUpperBound.constructor.parameters");
            return !parameters.isEmpty() ? new rg.h0(3, erasedUpperBound) : rg.o0.l(z4, typeAttr);
        }

        @Override // Q3.a
        public Rect overlayRect(int i10, Rect rect) {
            return i10 == 5 ? C3290b.q(1, false) : rect;
        }
    }
