package L8;

import A.C0542c0;
import A.M;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f4802o = {"DA_XUE", "冬至", "小寒", "大寒", "立春", "雨水", "惊蛰", "春分", "清明", "谷雨", "立夏", "小满", "芒种", "夏至", "小暑", "大暑", "立秋", "处暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "DONG_ZHI", "XIAO_HAN", "DA_HAN", "LI_CHUN", "YU_SHUI", "JING_ZHE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4803a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4804c;
    public final d d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f4813n;

    public a(Date date) {
        c cVar;
        String[] strArr;
        LinkedHashMap linkedHashMap;
        int i10;
        int iA;
        d dVar = new d(date);
        this.f4813n = new LinkedHashMap();
        int i11 = dVar.f4821a;
        synchronized (c.class) {
            cVar = c.f4817g;
            if (cVar == null || cVar.f4818a != i11) {
                cVar = new c(i11);
                c.f4817g = cVar;
            }
        }
        Iterator it = cVar.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b bVar = (b) it.next();
            d dVar2 = new d(bVar.d);
            int i12 = dVar2.f4821a;
            int i13 = dVar2.b;
            int i14 = dVar2.f4822c;
            int i15 = dVar.f4821a;
            int i16 = dVar.b;
            int i17 = dVar.f4822c;
            if (i12 == i15) {
                iA = M8.c.a(i15, i16, i17) - M8.c.a(i12, i13, i14);
            } else if (i12 > i15) {
                int iC = M8.c.c(i15) - M8.c.a(i15, i16, i17);
                while (true) {
                    i15++;
                    if (i15 >= i12) {
                        break;
                    } else {
                        iC += M8.c.c(i15);
                    }
                }
                iA = -(M8.c.a(i12, i13, i14) + iC);
            } else {
                int iC2 = M8.c.c(i12) - M8.c.a(i12, i13, i14);
                while (true) {
                    i12++;
                    if (i12 >= i15) {
                        break;
                    } else {
                        iC2 += M8.c.c(i12);
                    }
                }
                iA = M8.c.a(i15, i16, i17) + iC2;
            }
            if (iA < bVar.f4815c) {
                this.f4803a = bVar.f4814a;
                this.b = bVar.b;
                this.f4804c = iA + 1;
                break;
            }
        }
        this.f4811l = dVar.d;
        this.f4812m = dVar.e;
        this.d = dVar;
        ArrayList arrayList = cVar.f4819c;
        int i18 = 0;
        while (true) {
            strArr = f4802o;
            linkedHashMap = this.f4813n;
            if (i18 >= 31) {
                break;
            }
            linkedHashMap.put(strArr[i18], new d(((Double) arrayList.get(i18)).doubleValue()));
            i18++;
        }
        int i19 = this.f4803a;
        int i20 = i19 - 4;
        int i21 = i20 % 10;
        this.f4808i = i21;
        int i22 = i20 % 12;
        this.f4809j = i22;
        if (i21 < 0) {
            this.f4808i = i21 + 10;
        }
        if (i22 < 0) {
            this.f4809j = i22 + 12;
        }
        int i23 = this.f4808i;
        d dVar3 = this.d;
        int i24 = dVar3.f4821a;
        String strA = dVar3.a();
        String strB = dVar3.b();
        d dVar4 = (d) linkedHashMap.get("立春");
        dVar4 = dVar4.f4821a != i24 ? (d) linkedHashMap.get("LI_CHUN") : dVar4;
        String strA2 = dVar4.a();
        String strB2 = dVar4.b();
        if (i19 == i24) {
            i23 = strA.compareTo(strA2) < 0 ? i23 - 1 : i23;
            strB.compareTo(strB2);
        } else if (i19 < i24) {
            i23 = strA.compareTo(strA2) >= 0 ? i23 + 1 : i23;
            strB.compareTo(strB2);
        }
        this.f4810k = (i23 < 0 ? i23 + 10 : i23) % 10;
        String strA3 = dVar3.a();
        String strB3 = dVar3.b();
        d dVar5 = null;
        int i25 = -3;
        int i26 = 0;
        d dVar6 = null;
        while (i26 < 31) {
            d dVar7 = (d) linkedHashMap.get(strArr[i26]);
            if (strA3.compareTo(dVar6 == null ? strA3 : dVar6.a()) >= 0 && strA3.compareTo(dVar7.a()) < 0) {
                break;
            }
            i25++;
            i26 += 2;
            dVar6 = dVar7;
        }
        this.f4806g = ((i25 < 0 ? i25 + 10 : i25) + (((((this.f4810k + (i25 < 0 ? 1 : 0)) % 5) + 1) * 2) % 10)) % 10;
        this.f4807h = ((i25 < 0 ? i25 + 12 : i25) + 2) % 12;
        int i27 = 0;
        while (i27 < 31) {
            d dVar8 = (d) linkedHashMap.get(strArr[i27]);
            if (strB3.compareTo(dVar5 == null ? strB3 : dVar5.b()) >= 0 && strB3.compareTo(dVar8.b()) < 0) {
                break;
            }
            i27 += 2;
            dVar5 = dVar8;
        }
        d dVar9 = new d(dVar3.f4821a, dVar3.b, dVar3.f4822c);
        double d = ((((((((double) 0) * 1.0d) / 60.0d) + ((double) 0)) / 60.0d) + ((double) dVar9.d)) / 24.0d) + ((double) dVar9.f4822c);
        int i28 = dVar9.f4821a;
        int i29 = dVar9.b;
        boolean z4 = ((31 * i29) + (i28 * 372)) + ((int) d) >= 588829;
        if (i29 <= 2) {
            i29 += 12;
            i28--;
        }
        if (z4) {
            int i30 = (int) ((((double) i28) * 1.0d) / 100.0d);
            i10 = (2 - i30) + ((int) ((((double) i30) * 1.0d) / 4.0d));
        } else {
            i10 = 0;
        }
        int i31 = ((int) (((((double) (((int) (((double) (i28 + 4716)) * 365.25d)) + ((int) (((double) (i29 + 1)) * 30.6001d)))) + d) + ((double) i10)) - 1524.5d)) - 11;
        this.e = i31 % 10;
        this.f4805f = i31 % 12;
        StringBuilder sb2 = new StringBuilder();
        int i32 = this.f4811l;
        sb2.append(i32 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "");
        sb2.append(i32);
        sb2.append(":");
        int i33 = this.f4812m;
        String strG = M.g(sb2, i33 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "", i33);
        if (strG.compareTo("23:00") >= 0) {
            strG.compareTo("23:59");
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i32 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "");
        sb3.append(i32);
        sb3.append(":");
        String strG2 = M.g(sb3, i33 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "", i33);
        String[] strArr2 = M8.a.f5184a;
        if (strG2 == null) {
            return;
        }
        strG2 = strG2.length() > 5 ? strG2.substring(0, 5) : strG2;
        int i34 = 1;
        while (i34 < 22) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(i34 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "");
            sb4.append(i34);
            sb4.append(":00");
            if (strG2.compareTo(sb4.toString()) >= 0) {
                StringBuilder sb5 = new StringBuilder();
                int i35 = i34 + 1;
                sb5.append(i35 < 10 ? SessionDescription.SUPPORTED_SDP_VERSION : "");
                sb5.append(i35);
                sb5.append(":59");
                if (strG2.compareTo(sb5.toString()) <= 0) {
                    return;
                }
            }
            i34 += 2;
        }
    }

    public final String a() {
        for (Map.Entry entry : this.f4813n.entrySet()) {
            d dVar = (d) entry.getValue();
            int i10 = dVar.f4821a;
            d dVar2 = this.d;
            if (i10 == dVar2.f4821a && dVar.b == dVar2.b && dVar.f4822c == dVar2.f4822c) {
                String str = (String) entry.getKey();
                return "DONG_ZHI".equals(str) ? "冬至" : "DA_HAN".equals(str) ? "大寒" : "XIAO_HAN".equals(str) ? "小寒" : "LI_CHUN".equals(str) ? "立春" : "DA_XUE".equals(str) ? "大雪" : "YU_SHUI".equals(str) ? "雨水" : "JING_ZHE".equals(str) ? "惊蛰" : str;
            }
        }
        return "";
    }

    public final String b() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.b;
        sb2.append(i10 < 0 ? "闰" : "");
        sb2.append(M8.a.d[Math.abs(i10)]);
        return sb2.toString();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strK = C0542c0.k(new StringBuilder(), "", this.f4803a);
        StringBuilder sb3 = new StringBuilder();
        int length = strK.length();
        for (int i10 = 0; i10 < length; i10++) {
            sb3.append(M8.a.f5185c[strK.charAt(i10) - '0']);
        }
        sb2.append(sb3.toString());
        sb2.append("年");
        sb2.append(b());
        sb2.append("月");
        sb2.append(M8.a.f5186f[this.f4804c]);
        return sb2.toString();
    }
}
