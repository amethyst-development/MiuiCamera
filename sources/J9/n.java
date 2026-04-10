package J9;

import A.C0594m2;
import Eg.C0833f;
import Eg.J;
import Eg.X;
import P9.B;
import Xe.u;
import android.os.Build;
import androidx.view.MutableLiveData;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudwatermark.entity.CloudWatermarkData;
import com.xiaomi.camera.cloudwatermark.entity.WatermarkConfig;
import com.xiaomi.camera.cloudwatermark.entity.WmItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4063c = Ag.a.v(We.g.f9908a, new g(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final We.n f4064a = Ag.a.w(new D9.b(1));
    public final MutableLiveData<List<K9.a>> b = new MutableLiveData<>();

    /* JADX WARN: Failed to find 'out' block for switch in B:135:0x03a5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:43:0x0179. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x06c3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0360 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0680 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(n nVar, float f10, AbstractC1446c abstractC1446c) throws Throwable {
        l lVar;
        float f11;
        CloudWatermarkData cloudWatermarkData;
        List<WatermarkConfig> list;
        WatermarkConfig watermarkConfig;
        ArrayList arrayList;
        Iterator it;
        K9.a aVar;
        long j10;
        float f12;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        K9.b bVar;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Iterator<String> it2;
        K9.b bVar2;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        if (abstractC1446c instanceof l) {
            lVar = (l) abstractC1446c;
            int i10 = lVar.e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(nVar, abstractC1446c);
            }
        }
        Object objE = lVar.f4058c;
        Object obj = EnumC1371a.f11494a;
        int i11 = lVar.e;
        if (i11 == 0) {
            We.l.b(objE);
            f fVar = (f) nVar.f4064a.getValue();
            f11 = f10;
            lVar.f4057a = f11;
            lVar.e = 1;
            fVar.getClass();
            Lg.c cVar = X.f2441a;
            objE = C0833f.e(new d(fVar, null), Lg.b.f5006a, lVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                float f13 = lVar.f4057a;
                cloudWatermarkData = lVar.b;
                We.l.b(objE);
                f11 = f13;
                long jLongValue = ((Number) objE).longValue();
                if (cloudWatermarkData != null) {
                    return null;
                }
                List<WatermarkConfig> list2 = cloudWatermarkData.f18321a;
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    WatermarkConfig watermarkConfig2 = (WatermarkConfig) it3.next();
                    String str28 = watermarkConfig2.f18324a;
                    ArrayList arrayList3 = new ArrayList();
                    String str29 = watermarkConfig2.b;
                    K9.a aVar2 = new K9.a(str28, str29, watermarkConfig2.d, str29, arrayList3);
                    Iterator it4 = u.S(watermarkConfig2.e).iterator();
                    while (true) {
                        boolean zHasNext = it4.hasNext();
                        ArrayList<K9.b> arrayList4 = aVar2.e;
                        if (zHasNext) {
                            WmItem wmItem = (WmItem) it4.next();
                            Iterator it5 = it4;
                            K9.b bVar3 = bVar;
                            K9.b bVar4 = new K9.b(wmItem.f18328a, wmItem.b, wmItem.f18329c, wmItem.d, wmItem.e, wmItem.f18330f, wmItem.f18331g, wmItem.f18332h, wmItem.f18333i, wmItem.f18334j, wmItem.f18335k, wmItem.f18336l, wmItem.f18337m, wmItem.f18338n, wmItem.f18339o);
                            String str30 = Build.DEVICE;
                            kotlin.jvm.internal.l.c(str30);
                            Iterator<String> it6 = bVar3.f4267j.iterator();
                            while (it6.hasNext()) {
                                String next = it6.next();
                                it = it3;
                                aVar = aVar2;
                                Iterator<String> it7 = it6;
                                arrayList = arrayList2;
                                String str31 = "\uf4b2\uf4a5\uf4a4\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                ArrayList<K9.b> arrayList5 = arrayList4;
                                float f14 = f11;
                                j10 = jLongValue;
                                K9.b bVar5 = bVar3;
                                String str32 = str30;
                                switch (next.hashCode()) {
                                    case -1736634551:
                                        str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                        str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str5 = "\uf4ea";
                                        if (!next.equals(B.g(-1898253120, str))) {
                                            str10 = str32;
                                            if (!str10.equalsIgnoreCase(next)) {
                                                it3 = it;
                                                str30 = str10;
                                                aVar2 = aVar;
                                                it6 = it7;
                                                arrayList2 = arrayList;
                                                arrayList4 = arrayList5;
                                                f11 = f14;
                                                jLongValue = j10;
                                                bVar3 = bVar5;
                                            } else {
                                                str32 = str10;
                                                bVar = bVar5;
                                                str6 = "\uf490\uf48f\uf483\uf48f";
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        String next2 = it2.next();
                                                        switch (next2.hashCode()) {
                                                            case -1736634551:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                str16 = str2;
                                                                str17 = str3;
                                                                str18 = str4;
                                                                str15 = str5;
                                                                str14 = str31;
                                                                if (!next2.equals(B.g(-1898253120, str))) {
                                                                    str21 = str32;
                                                                    if (!str21.equalsIgnoreCase(next2)) {
                                                                        str32 = str21;
                                                                        bVar = bVar2;
                                                                        str31 = str14;
                                                                        str5 = str15;
                                                                        str4 = str18;
                                                                        str3 = str17;
                                                                        str2 = str16;
                                                                        str6 = str13;
                                                                    }
                                                                } else {
                                                                    boolean z4 = C3593b.f29847h;
                                                                    str32 = str32;
                                                                    if (!C3593b.C0436b.f29857a.p().equals(B.g(-1898253120, str13))) {
                                                                        str6 = str13;
                                                                        bVar = bVar2;
                                                                        str31 = str14;
                                                                        str5 = str15;
                                                                        str4 = str18;
                                                                        str3 = str17;
                                                                        str2 = str16;
                                                                    }
                                                                }
                                                                break;
                                                            case -514524969:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                String str33 = str3;
                                                                str18 = str4;
                                                                str15 = str5;
                                                                str14 = str31;
                                                                if (next2.equals(B.g(-1898253120, str33))) {
                                                                    String key = B.g(-1898253120, "\uf4b2\uf4af\uf4ee\uf4a2\uf4af\uf4af\uf4b4\uf4ee\uf4b0\uf4b2\uf4af\uf4a4\uf4b5\uf4a3\uf4b4\uf4ee\uf4b4\uf4a8\uf4a5\uf4ad\uf4a5\uf49f\uf4a3\uf4b5\uf4b3\uf4b4\uf4af\uf4ad\uf4a9\uf4ba\uf4a5");
                                                                    String def = B.g(-1898253120, "");
                                                                    kotlin.jvm.internal.l.f(key, "key");
                                                                    kotlin.jvm.internal.l.f(def, "def");
                                                                    try {
                                                                        str19 = def;
                                                                        try {
                                                                            try {
                                                                                Object objInvoke = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, key);
                                                                                kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type kotlin.String");
                                                                                str20 = (String) objInvoke;
                                                                                str16 = str2;
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                th.printStackTrace();
                                                                                str16 = str2;
                                                                                str20 = str19;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            th.printStackTrace();
                                                                            str16 = str2;
                                                                            str20 = str19;
                                                                            str17 = str33;
                                                                            if (str20.equals(B.g(-1898253120, str16))) {
                                                                            }
                                                                            bVar = bVar2;
                                                                            str31 = str14;
                                                                            str5 = str15;
                                                                            str4 = str18;
                                                                            str3 = str17;
                                                                            str2 = str16;
                                                                            str6 = str13;
                                                                            break;
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        str19 = def;
                                                                    }
                                                                    str17 = str33;
                                                                    if (str20.equals(B.g(-1898253120, str16))) {
                                                                    }
                                                                    bVar = bVar2;
                                                                    str31 = str14;
                                                                    str5 = str15;
                                                                    str4 = str18;
                                                                    str3 = str17;
                                                                    str2 = str16;
                                                                    str6 = str13;
                                                                    break;
                                                                } else {
                                                                    str21 = str32;
                                                                    str16 = str2;
                                                                    str17 = str33;
                                                                    if (!str21.equalsIgnoreCase(next2)) {
                                                                    }
                                                                }
                                                                break;
                                                            case -368288423:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                String str34 = str5;
                                                                str14 = str31;
                                                                String str35 = str4;
                                                                str15 = str34;
                                                                if (next2.equals(B.g(-1898253120, str35))) {
                                                                    boolean z7 = C3593b.f29847h;
                                                                    if (C3593b.C0436b.f29857a.v1()) {
                                                                        bVar = bVar2;
                                                                        str6 = str13;
                                                                        str4 = str35;
                                                                        str31 = str14;
                                                                        str5 = str15;
                                                                    }
                                                                    break;
                                                                } else {
                                                                    str16 = str2;
                                                                    str17 = str3;
                                                                    str18 = str35;
                                                                    str21 = str32;
                                                                    if (!str21.equalsIgnoreCase(next2)) {
                                                                    }
                                                                }
                                                                break;
                                                            case 42:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                String str36 = str5;
                                                                str14 = str31;
                                                                if (next2.equals(B.g(-1898253120, str36))) {
                                                                    break;
                                                                } else {
                                                                    str21 = str32;
                                                                    String str37 = str4;
                                                                    str15 = str36;
                                                                    str16 = str2;
                                                                    str17 = str3;
                                                                    str18 = str37;
                                                                    if (!str21.equalsIgnoreCase(next2)) {
                                                                    }
                                                                }
                                                                break;
                                                            case 631504011:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                if (next2.equals(B.g(-1898253120, str31))) {
                                                                    boolean z10 = C3593b.f29847h;
                                                                    if (C3593b.C0436b.f29857a.p().equals(B.g(-1898253120, "\uf492\uf485\uf484\uf48d\uf489"))) {
                                                                    }
                                                                    bVar = bVar2;
                                                                    str6 = str13;
                                                                }
                                                                str16 = str2;
                                                                str17 = str3;
                                                                str18 = str4;
                                                                str15 = str5;
                                                                str14 = str31;
                                                                str21 = str32;
                                                                if (!str21.equalsIgnoreCase(next2)) {
                                                                }
                                                                break;
                                                            case 1242001420:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                if (next2.equals(B.g(-1898253120, "\uf4ac\uf4a5\uf4a9\uf4a3\uf4a1\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                                                    boolean z11 = C3593b.f29847h;
                                                                    if (C3593b.C0436b.f29857a.v1()) {
                                                                    }
                                                                    bVar = bVar2;
                                                                    str6 = str13;
                                                                }
                                                                str16 = str2;
                                                                str17 = str3;
                                                                str18 = str4;
                                                                str15 = str5;
                                                                str14 = str31;
                                                                str21 = str32;
                                                                if (!str21.equalsIgnoreCase(next2)) {
                                                                }
                                                                break;
                                                            case 1292929494:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                if (next2.equals(B.g(-1898253120, "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f1\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                                                    String key2 = B.g(-1898253120, "\uf4b2\uf4af\uf4ee\uf4a2\uf4af\uf4af\uf4b4\uf4ee\uf4b0\uf4b2\uf4af\uf4a4\uf4b5\uf4a3\uf4b4\uf4ee\uf4b4\uf4a8\uf4a5\uf4ad\uf4a5\uf49f\uf4a3\uf4b5\uf4b3\uf4b4\uf4af\uf4ad\uf4a9\uf4ba\uf4a5");
                                                                    String def2 = B.g(-1898253120, "");
                                                                    kotlin.jvm.internal.l.f(key2, "key");
                                                                    kotlin.jvm.internal.l.f(def2, "def");
                                                                    try {
                                                                        str22 = def2;
                                                                        try {
                                                                            Object objInvoke2 = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, key2);
                                                                            kotlin.jvm.internal.l.d(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                                                                            str23 = (String) objInvoke2;
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            th.printStackTrace();
                                                                            str23 = str22;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        str22 = def2;
                                                                    }
                                                                    if (str23.equals(B.g(-1898253120, "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4"))) {
                                                                    }
                                                                    bVar = bVar2;
                                                                    str6 = str13;
                                                                }
                                                                str16 = str2;
                                                                str17 = str3;
                                                                str18 = str4;
                                                                str15 = str5;
                                                                str14 = str31;
                                                                str21 = str32;
                                                                if (!str21.equalsIgnoreCase(next2)) {
                                                                }
                                                                break;
                                                            case 1972987864:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                if (next2.equals(B.g(-1898253120, "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f3\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                                                    String key3 = B.g(-1898253120, "\uf4b2\uf4af\uf4ee\uf4a2\uf4af\uf4af\uf4b4\uf4ee\uf4b0\uf4b2\uf4af\uf4a4\uf4b5\uf4a3\uf4b4\uf4ee\uf4b4\uf4a8\uf4a5\uf4ad\uf4a5\uf49f\uf4a3\uf4b5\uf4b3\uf4b4\uf4af\uf4ad\uf4a9\uf4ba\uf4a5");
                                                                    String def3 = B.g(-1898253120, "");
                                                                    kotlin.jvm.internal.l.f(key3, "key");
                                                                    kotlin.jvm.internal.l.f(def3, "def");
                                                                    try {
                                                                        str24 = def3;
                                                                        try {
                                                                            Object objInvoke3 = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, key3);
                                                                            kotlin.jvm.internal.l.d(objInvoke3, "null cannot be cast to non-null type kotlin.String");
                                                                            str25 = (String) objInvoke3;
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            th.printStackTrace();
                                                                            str25 = str24;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        str24 = def3;
                                                                    }
                                                                    if (str25.equals(B.g(-1898253120, "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4f3"))) {
                                                                    }
                                                                    bVar = bVar2;
                                                                    str6 = str13;
                                                                }
                                                                str16 = str2;
                                                                str17 = str3;
                                                                str18 = str4;
                                                                str15 = str5;
                                                                str14 = str31;
                                                                str21 = str32;
                                                                if (!str21.equalsIgnoreCase(next2)) {
                                                                }
                                                                break;
                                                            default:
                                                                bVar2 = bVar;
                                                                str13 = str6;
                                                                str16 = str2;
                                                                str17 = str3;
                                                                str18 = str4;
                                                                str15 = str5;
                                                                str14 = str31;
                                                                str21 = str32;
                                                                if (!str21.equalsIgnoreCase(next2)) {
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        K9.b bVar6 = bVar;
                                                        if (j10 <= bVar6.e && bVar6.d <= j10) {
                                                            String strB = Wb.f.b(B.g(-1898253120, "\uf4b2\uf4af\uf4ee\uf4ad\uf4a9\uf4b5\uf4a9\uf4ee\uf4a2\uf4b5\uf4a9\uf4ac\uf4a4\uf4ee\uf4b2\uf4a5\uf4a7\uf4a9\uf4af\uf4ae"), B.g(-1898253120, "\uf4a3\uf4ae"));
                                                            kotlin.jvm.internal.l.c(strB);
                                                            if (K9.b.a(strB, bVar6.f4269l) && !K9.b.a(strB, bVar6.f4270m) && bVar6.f4266i) {
                                                                String strG = B.g(-1898253120, "\uf483\uf4ac\uf4af\uf4b5\uf4a4\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf489\uf4b4\uf4a5\uf4ad");
                                                                StringBuilder sb2 = new StringBuilder("isSupportMiniMiviVersion: ");
                                                                float f15 = bVar6.f4272o;
                                                                sb2.append(f15);
                                                                sb2.append(" ");
                                                                f12 = f14;
                                                                sb2.append(f12);
                                                                Log.d(strG, sb2.toString(), new Object[0]);
                                                                boolean z12 = C3593b.f29847h;
                                                                if (!C3593b.C0436b.f29857a.x1() || f15 <= f12) {
                                                                    String strG2 = B.g(-1898253120, "\uf483\uf4ac\uf4af\uf4b5\uf4a4\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf489\uf4b4\uf4a5\uf4ad");
                                                                    StringBuilder sb3 = new StringBuilder("isSupportMiniWmVersion: ");
                                                                    float f16 = bVar6.f4271n;
                                                                    Log.d(strG2, C0594m2.g(sb3, " 1.77", f16), new Object[0]);
                                                                    if (f16 <= 1.77d) {
                                                                        arrayList5.add(bVar6);
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                        } else {
                                            str6 = "\uf490\uf48f\uf483\uf48f";
                                            String strG3 = B.g(-1898253120, str6);
                                            boolean z13 = C3593b.f29847h;
                                            if (kotlin.jvm.internal.l.a(strG3, C3593b.C0436b.f29857a.p())) {
                                                bVar = bVar5;
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                            it3 = it;
                                            aVar2 = aVar;
                                            it6 = it7;
                                            arrayList2 = arrayList;
                                            arrayList4 = arrayList5;
                                            f11 = f14;
                                            jLongValue = j10;
                                            bVar3 = bVar5;
                                            str30 = str32;
                                        }
                                        break;
                                    case -514524969:
                                        str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str5 = "\uf4ea";
                                        if (next.equals(B.g(-1898253120, "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                            String key4 = B.g(-1898253120, "\uf4b2\uf4af\uf4ee\uf4a2\uf4af\uf4af\uf4b4\uf4ee\uf4b0\uf4b2\uf4af\uf4a4\uf4b5\uf4a3\uf4b4\uf4ee\uf4b4\uf4a8\uf4a5\uf4ad\uf4a5\uf49f\uf4a3\uf4b5\uf4b3\uf4b4\uf4af\uf4ad\uf4a9\uf4ba\uf4a5");
                                            String def4 = B.g(-1898253120, "");
                                            kotlin.jvm.internal.l.f(key4, "key");
                                            kotlin.jvm.internal.l.f(def4, "def");
                                            try {
                                                str7 = def4;
                                                try {
                                                    Object objInvoke4 = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, key4);
                                                    kotlin.jvm.internal.l.d(objInvoke4, "null cannot be cast to non-null type kotlin.String");
                                                    str9 = (String) objInvoke4;
                                                    str8 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    th.printStackTrace();
                                                    str8 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                                    str9 = str7;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                str7 = def4;
                                            }
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            if (str9.equals(B.g(-1898253120, str8))) {
                                                bVar = bVar5;
                                                str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str2 = str8;
                                                str6 = "\uf490\uf48f\uf483\uf48f";
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                            it3 = it;
                                            aVar2 = aVar;
                                            it6 = it7;
                                            arrayList2 = arrayList;
                                            arrayList4 = arrayList5;
                                            f11 = f14;
                                            jLongValue = j10;
                                            bVar3 = bVar5;
                                            str30 = str32;
                                            break;
                                        } else {
                                            str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str10 = str32;
                                            if (!str10.equalsIgnoreCase(next)) {
                                            }
                                        }
                                        break;
                                    case -368288423:
                                        str5 = "\uf4ea";
                                        if (next.equals(B.g(-1898253120, "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                            boolean z14 = C3593b.f29847h;
                                            if (!C3593b.C0436b.f29857a.v1()) {
                                                bVar = bVar5;
                                                str6 = "\uf490\uf48f\uf483\uf48f";
                                                str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                                str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                            it3 = it;
                                            aVar2 = aVar;
                                            it6 = it7;
                                            arrayList2 = arrayList;
                                            arrayList4 = arrayList5;
                                            f11 = f14;
                                            jLongValue = j10;
                                            bVar3 = bVar5;
                                            str30 = str32;
                                            break;
                                        } else {
                                            str10 = str32;
                                            str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            if (!str10.equalsIgnoreCase(next)) {
                                            }
                                        }
                                        break;
                                    case 42:
                                        if (next.equals(B.g(-1898253120, "\uf4ea"))) {
                                            bVar = bVar5;
                                            str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str5 = "\uf4ea";
                                            str6 = "\uf490\uf48f\uf483\uf48f";
                                            it2 = bVar.f4268k.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                }
                                            }
                                            f12 = f14;
                                        }
                                        str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                        str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str5 = "\uf4ea";
                                        str10 = str32;
                                        if (!str10.equalsIgnoreCase(next)) {
                                        }
                                        break;
                                    case 631504011:
                                        if (next.equals(B.g(-1898253120, "\uf4b2\uf4a5\uf4a4\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                            String strG4 = B.g(-1898253120, "\uf492\uf485\uf484\uf48d\uf489");
                                            boolean z15 = C3593b.f29847h;
                                            if (kotlin.jvm.internal.l.a(strG4, C3593b.C0436b.f29857a.p())) {
                                                bVar = bVar5;
                                                str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                                str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str5 = "\uf4ea";
                                                str6 = "\uf490\uf48f\uf483\uf48f";
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                            it3 = it;
                                            aVar2 = aVar;
                                            it6 = it7;
                                            arrayList2 = arrayList;
                                            arrayList4 = arrayList5;
                                            f11 = f14;
                                            jLongValue = j10;
                                            bVar3 = bVar5;
                                            str30 = str32;
                                            break;
                                        } else {
                                            str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str5 = "\uf4ea";
                                            str10 = str32;
                                            if (!str10.equalsIgnoreCase(next)) {
                                            }
                                        }
                                        break;
                                    case 1242001420:
                                        if (next.equals(B.g(-1898253120, "\uf4ac\uf4a5\uf4a9\uf4a3\uf4a1\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                            boolean z16 = C3593b.f29847h;
                                            if (C3593b.C0436b.f29857a.v1()) {
                                                bVar = bVar5;
                                                str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                                str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str5 = "\uf4ea";
                                                str6 = "\uf490\uf48f\uf483\uf48f";
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                            it3 = it;
                                            aVar2 = aVar;
                                            it6 = it7;
                                            arrayList2 = arrayList;
                                            arrayList4 = arrayList5;
                                            f11 = f14;
                                            jLongValue = j10;
                                            bVar3 = bVar5;
                                            str30 = str32;
                                            break;
                                        } else {
                                            str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str5 = "\uf4ea";
                                            str10 = str32;
                                            if (!str10.equalsIgnoreCase(next)) {
                                            }
                                        }
                                        break;
                                    case 1292929494:
                                        if (next.equals(B.g(-1898253120, "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f1\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                            String key5 = B.g(-1898253120, "\uf4b2\uf4af\uf4ee\uf4a2\uf4af\uf4af\uf4b4\uf4ee\uf4b0\uf4b2\uf4af\uf4a4\uf4b5\uf4a3\uf4b4\uf4ee\uf4b4\uf4a8\uf4a5\uf4ad\uf4a5\uf49f\uf4a3\uf4b5\uf4b3\uf4b4\uf4af\uf4ad\uf4a9\uf4ba\uf4a5");
                                            String def5 = B.g(-1898253120, "");
                                            kotlin.jvm.internal.l.f(key5, "key");
                                            kotlin.jvm.internal.l.f(def5, "def");
                                            try {
                                                str11 = def5;
                                                try {
                                                    Object objInvoke5 = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, key5);
                                                    kotlin.jvm.internal.l.d(objInvoke5, "null cannot be cast to non-null type kotlin.String");
                                                    str12 = (String) objInvoke5;
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    th.printStackTrace();
                                                    str12 = str11;
                                                }
                                            } catch (Throwable th12) {
                                                th = th12;
                                                str11 = def5;
                                            }
                                            if (str12.equals(B.g(-1898253120, "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4"))) {
                                                bVar = bVar5;
                                                str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                                str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str5 = "\uf4ea";
                                                str6 = "\uf490\uf48f\uf483\uf48f";
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                            it3 = it;
                                            aVar2 = aVar;
                                            it6 = it7;
                                            arrayList2 = arrayList;
                                            arrayList4 = arrayList5;
                                            f11 = f14;
                                            jLongValue = j10;
                                            bVar3 = bVar5;
                                            str30 = str32;
                                            break;
                                        } else {
                                            str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str5 = "\uf4ea";
                                            str10 = str32;
                                            if (!str10.equalsIgnoreCase(next)) {
                                            }
                                        }
                                        break;
                                    case 1972987864:
                                        if (next.equals(B.g(-1898253120, "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f3\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3"))) {
                                            String key6 = B.g(-1898253120, "\uf4b2\uf4af\uf4ee\uf4a2\uf4af\uf4af\uf4b4\uf4ee\uf4b0\uf4b2\uf4af\uf4a4\uf4b5\uf4a3\uf4b4\uf4ee\uf4b4\uf4a8\uf4a5\uf4ad\uf4a5\uf49f\uf4a3\uf4b5\uf4b3\uf4b4\uf4af\uf4ad\uf4a9\uf4ba\uf4a5");
                                            String def6 = B.g(-1898253120, "");
                                            kotlin.jvm.internal.l.f(key6, "key");
                                            kotlin.jvm.internal.l.f(def6, "def");
                                            try {
                                                str26 = def6;
                                                try {
                                                    Object objInvoke6 = X7.c.a(Class.forName("android.os.SystemProperties"), String.class).invoke(null, key6);
                                                    kotlin.jvm.internal.l.d(objInvoke6, "null cannot be cast to non-null type kotlin.String");
                                                    str27 = (String) objInvoke6;
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    th.printStackTrace();
                                                    str27 = str26;
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                str26 = def6;
                                            }
                                            if (str27.equals(B.g(-1898253120, "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4f3"))) {
                                                bVar = bVar5;
                                                str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                                str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                                str5 = "\uf4ea";
                                                str6 = "\uf490\uf48f\uf483\uf48f";
                                                it2 = bVar.f4268k.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                    }
                                                }
                                                f12 = f14;
                                            }
                                            it3 = it;
                                            aVar2 = aVar;
                                            it6 = it7;
                                            arrayList2 = arrayList;
                                            arrayList4 = arrayList5;
                                            f11 = f14;
                                            jLongValue = j10;
                                            bVar3 = bVar5;
                                            str30 = str32;
                                            break;
                                        } else {
                                            str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                            str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                            str5 = "\uf4ea";
                                            str10 = str32;
                                            if (!str10.equalsIgnoreCase(next)) {
                                            }
                                        }
                                        break;
                                    default:
                                        str = "\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str2 = "\uf497\uf4a5\uf4b3\uf4b4\uf483\uf4af\uf4a1\uf4b3\uf4b4\uf4ed\uf489\uf489";
                                        str3 = "\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str4 = "\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3";
                                        str5 = "\uf4ea";
                                        str10 = str32;
                                        if (!str10.equalsIgnoreCase(next)) {
                                        }
                                        break;
                                }
                                it4 = it5;
                                it3 = it;
                                f11 = f12;
                                aVar2 = aVar;
                                arrayList2 = arrayList;
                                jLongValue = j10;
                            }
                            arrayList = arrayList2;
                            it = it3;
                            aVar = aVar2;
                            j10 = jLongValue;
                            f12 = f11;
                            it4 = it5;
                            it3 = it;
                            f11 = f12;
                            aVar2 = aVar;
                            arrayList2 = arrayList;
                            jLongValue = j10;
                        } else {
                            ArrayList arrayList6 = arrayList2;
                            Iterator it8 = it3;
                            long j11 = jLongValue;
                            float f17 = f11;
                            K9.a aVar3 = !arrayList4.isEmpty() ? aVar2 : null;
                            arrayList2 = arrayList6;
                            if (aVar3 != null) {
                                arrayList2.add(aVar3);
                            }
                            it3 = it8;
                            f11 = f17;
                            jLongValue = j11;
                        }
                    }
                }
                return u.s0(arrayList2);
            }
            f11 = lVar.f4057a;
            We.l.b(objE);
        }
        CloudWatermarkData cloudWatermarkData2 = (CloudWatermarkData) objE;
        String str38 = (cloudWatermarkData2 == null || (list = cloudWatermarkData2.f18321a) == null || (watermarkConfig = (WatermarkConfig) u.W(list)) == null) ? null : watermarkConfig.b;
        lVar.b = cloudWatermarkData2;
        lVar.f4057a = f11;
        lVar.e = 2;
        Object objB = nVar.b(str38, lVar);
        if (objB == obj) {
            return obj;
        }
        cloudWatermarkData = cloudWatermarkData2;
        objE = objB;
        long jLongValue2 = ((Number) objE).longValue();
        if (cloudWatermarkData != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, AbstractC1446c abstractC1446c) throws Throwable {
        j jVar;
        long jCurrentTimeMillis;
        if (abstractC1446c instanceof j) {
            jVar = (j) abstractC1446c;
            int i10 = jVar.f4054c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f4054c = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, abstractC1446c);
            }
        }
        Object objJ = jVar.f4053a;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = jVar.f4054c;
        try {
        } catch (Exception unused) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (i11 == 0) {
            We.l.b(objJ);
            if (str == null) {
                jCurrentTimeMillis = System.currentTimeMillis();
                return new Long(jCurrentTimeMillis);
            }
            k kVar = new k(this, str, null);
            jVar.f4054c = 1;
            objJ = J.j(5000L, kVar, jVar);
            if (objJ == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(objJ);
        }
        jCurrentTimeMillis = ((Number) objJ).longValue();
        return new Long(jCurrentTimeMillis);
    }
}
