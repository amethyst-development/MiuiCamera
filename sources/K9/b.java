package K9;

import A.C0594m2;
import A3.H2;
import K2.j;
import P9.B;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4261a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f4262c;
    public final long d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<String> f4267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<String> f4268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List<String> f4269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<String> f4270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f4271n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f4272o;

    static {
        Ec.a.l("\uf483\uf4ac\uf4af\uf4b5\uf4a4\uf497\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf489\uf4b4\uf4a5\uf4ad");
        Ec.a.l("\uf4ea");
        Ec.a.l("\uf4ac\uf4a5\uf4a9\uf4a3\uf4a1\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3");
        Ec.a.l("\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3");
        Ec.a.l("\uf4b2\uf4a5\uf4a4\uf4ad\uf4a9\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3");
        Ec.a.l("\uf4b0\uf4af\uf4a3\uf4af\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3");
        Ec.a.l("\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f1\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3");
        Ec.a.l("\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f2\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3");
        Ec.a.l("\uf4b7\uf4a5\uf4b3\uf4b4\uf49f\uf4a3\uf4af\uf4a1\uf4b3\uf4b4\uf49f\uf4f3\uf49f\uf4a4\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf4b3");
        Ec.a.l("\uf485\uf495");
        Ec.a.l("\uf4ea");
    }

    public b(String str, String str2, List<String> list, long j10, long j11, String str3, String str4, String str5, boolean z4, List<String> list2, List<String> list3, List<String> list4, List<String> list5, float f10, float f11) {
        l.f(str, B.g(-1898253120, "\uf4b7\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf489\uf4a4"));
        l.f(str2, B.g(-1898253120, "\uf4ae\uf4a1\uf4ad\uf4a5"));
        l.f(list, B.g(-1898253120, "\uf4a3\uf4af\uf4ae\uf4b4\uf4a5\uf4ae\uf4b4\uf48e\uf4a1\uf4ad\uf4a5\uf489\uf4a4\uf4b3"));
        l.f(str3, B.g(-1898253120, "\uf4a9\uf4ad\uf4a7\uf495\uf4b2\uf4ac"));
        l.f(str4, B.g(-1898253120, "\uf4b2\uf4a5\uf4b3\uf495\uf4b2\uf4ac"));
        l.f(str5, B.g(-1898253120, "\uf4b7\uf4a1\uf4b4\uf4a5\uf4b2\uf4ad\uf4a1\uf4b2\uf4ab\uf489\uf4b4\uf4a5\uf4ad\uf494\uf4b2\uf4a1\uf4ae\uf4b3\uf4ac\uf4a1\uf4b4\uf4a5"));
        l.f(list2, B.g(-1898253120, "\uf4b3\uf4b5\uf4b0\uf4b0\uf4af\uf4b2\uf4b4\uf484\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf48c\uf4a9\uf4b3\uf4b4"));
        l.f(list3, B.g(-1898253120, "\uf4b5\uf4ae\uf493\uf4b5\uf4b0\uf4b0\uf4af\uf4b2\uf4b4\uf484\uf4a5\uf4b6\uf4a9\uf4a3\uf4a5\uf48c\uf4a9\uf4b3\uf4b4"));
        l.f(list4, B.g(-1898253120, "\uf4b3\uf4b5\uf4b0\uf4b0\uf4af\uf4b2\uf4b4\uf492\uf4a5\uf4a7\uf4a9\uf4af\uf4ae\uf4b3"));
        l.f(list5, B.g(-1898253120, "\uf4b5\uf4ae\uf493\uf4b5\uf4b0\uf4b0\uf4af\uf4b2\uf4b4\uf492\uf4a5\uf4a7\uf4a9\uf4af\uf4ae\uf4b3"));
        this.f4261a = str;
        this.b = str2;
        this.f4262c = list;
        this.d = j10;
        this.e = j11;
        this.f4263f = str3;
        this.f4264g = str4;
        this.f4265h = str5;
        this.f4266i = z4;
        this.f4267j = list2;
        this.f4268k = list3;
        this.f4269l = list4;
        this.f4270m = list5;
        this.f4271n = f10;
        this.f4272o = f11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:310:0x0004, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str.equalsIgnoreCase(str2) || l.a(B.g(-1898253120, "\uf4ea"), str2)) {
                return true;
            }
            if (l.a(B.g(-1898253120, "\uf485\uf495"), str2)) {
                String upperCase = str.toUpperCase(Locale.ROOT);
                l.e(upperCase, B.g(-1898253120, "\uf4b4\uf4af\uf495\uf4b0\uf4b0\uf4a5\uf4b2\uf483\uf4a1\uf4b3\uf4a5\uf4e8\uf4ee\uf4ee\uf4ee\uf4e9"));
                switch (upperCase.hashCode()) {
                    case 2083:
                        if (!upperCase.equals(B.g(-1898253120, "\uf481\uf484"))) {
                        }
                        break;
                    case 2091:
                        if (!upperCase.equals(B.g(-1898253120, "\uf481\uf48c"))) {
                        }
                        break;
                    case 2092:
                        if (!upperCase.equals(B.g(-1898253120, "\uf481\uf48d"))) {
                        }
                        break;
                    case 2094:
                        if (!upperCase.equals(B.g(-1898253120, "\uf481\uf48f"))) {
                        }
                        break;
                    case 2099:
                        if (!upperCase.equals(B.g(-1898253120, "\uf481\uf494"))) {
                        }
                        break;
                    case 2105:
                        if (!upperCase.equals(B.g(-1898253120, "\uf481\uf49a"))) {
                        }
                        break;
                    case 2111:
                        if (!upperCase.equals(B.g(-1898253120, "\uf482\uf481"))) {
                        }
                        break;
                    case 2115:
                        if (!upperCase.equals(B.g(-1898253120, "\uf482\uf485"))) {
                        }
                        break;
                    case 2117:
                        if (!upperCase.equals(B.g(-1898253120, "\uf482\uf487"))) {
                        }
                        break;
                    case 2135:
                        if (!upperCase.equals(B.g(-1898253120, "\uf482\uf499"))) {
                        }
                        break;
                    case 2149:
                        if (!upperCase.equals(B.g(-1898253120, "\uf483\uf488"))) {
                        }
                        break;
                    case 2163:
                        if (!upperCase.equals(B.g(-1898253120, "\uf483\uf496"))) {
                        }
                        break;
                    case 2166:
                        if (!upperCase.equals(B.g(-1898253120, "\uf483\uf499"))) {
                        }
                        break;
                    case 2167:
                        if (!upperCase.equals(B.g(-1898253120, "\uf483\uf49a"))) {
                        }
                        break;
                    case 2177:
                        if (!upperCase.equals(B.g(-1898253120, "\uf484\uf485"))) {
                        }
                        break;
                    case 2183:
                        if (!upperCase.equals(B.g(-1898253120, "\uf484\uf48b"))) {
                        }
                        break;
                    case 2208:
                        if (!upperCase.equals(B.g(-1898253120, "\uf485\uf485"))) {
                        }
                        break;
                    case 2222:
                        if (!upperCase.equals(B.g(-1898253120, "\uf485\uf493"))) {
                        }
                        break;
                    case 2243:
                        if (!upperCase.equals(B.g(-1898253120, "\uf486\uf489"))) {
                        }
                        break;
                    case 2249:
                        if (!upperCase.equals(B.g(-1898253120, "\uf486\uf48f"))) {
                        }
                        break;
                    case 2252:
                        if (!upperCase.equals(B.g(-1898253120, "\uf486\uf492"))) {
                        }
                        break;
                    case 2267:
                        if (!upperCase.equals(B.g(-1898253120, "\uf487\uf482"))) {
                        }
                        break;
                    case 2270:
                        if (!upperCase.equals(B.g(-1898253120, "\uf487\uf485"))) {
                        }
                        break;
                    case 2274:
                        if (!upperCase.equals(B.g(-1898253120, "\uf487\uf489"))) {
                        }
                        break;
                    case 2283:
                        if (!upperCase.equals(B.g(-1898253120, "\uf487\uf492"))) {
                        }
                        break;
                    case 2288:
                        if (!upperCase.equals(B.g(-1898253120, "\uf487\uf497"))) {
                        }
                        break;
                    case 2314:
                        if (!upperCase.equals(B.g(-1898253120, "\uf488\uf492"))) {
                        }
                        break;
                    case 2317:
                        if (!upperCase.equals(B.g(-1898253120, "\uf488\uf495"))) {
                        }
                        break;
                    case 2332:
                        if (!upperCase.equals(B.g(-1898253120, "\uf489\uf485"))) {
                        }
                        break;
                    case 2346:
                        if (!upperCase.equals(B.g(-1898253120, "\uf489\uf493"))) {
                        }
                        break;
                    case 2347:
                        if (!upperCase.equals(B.g(-1898253120, "\uf489\uf494"))) {
                        }
                        break;
                    case 2415:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48b\uf49a"))) {
                        }
                        break;
                    case 2429:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48c\uf489"))) {
                        }
                        break;
                    case 2440:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48c\uf494"))) {
                        }
                        break;
                    case 2441:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48c\uf495"))) {
                        }
                        break;
                    case 2442:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48c\uf496"))) {
                        }
                        break;
                    case 2454:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48d\uf483"))) {
                        }
                        break;
                    case 2455:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48d\uf484"))) {
                        }
                        break;
                    case 2456:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48d\uf485"))) {
                        }
                        break;
                    case 2462:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48d\uf48b"))) {
                        }
                        break;
                    case 2466:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48d\uf48f"))) {
                        }
                        break;
                    case 2471:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48d\uf494"))) {
                        }
                        break;
                    case 2477:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48d\uf49a"))) {
                        }
                        break;
                    case 2494:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48e\uf48c"))) {
                        }
                        break;
                    case 2497:
                        if (!upperCase.equals(B.g(-1898253120, "\uf48e\uf48f"))) {
                        }
                        break;
                    case 2556:
                        if (!upperCase.equals(B.g(-1898253120, "\uf490\uf48c"))) {
                        }
                        break;
                    case 2564:
                        if (!upperCase.equals(B.g(-1898253120, "\uf490\uf494"))) {
                        }
                        break;
                    case 2621:
                        if (!upperCase.equals(B.g(-1898253120, "\uf492\uf48f"))) {
                        }
                        break;
                    case 2625:
                        if (!upperCase.equals(B.g(-1898253120, "\uf492\uf493"))) {
                        }
                        break;
                    case 2627:
                        if (!upperCase.equals(B.g(-1898253120, "\uf492\uf495"))) {
                        }
                        break;
                    case 2642:
                        if (!upperCase.equals(B.g(-1898253120, "\uf493\uf485"))) {
                        }
                        break;
                    case 2646:
                        if (!upperCase.equals(B.g(-1898253120, "\uf493\uf489"))) {
                        }
                        break;
                    case 2648:
                        if (!upperCase.equals(B.g(-1898253120, "\uf493\uf48b"))) {
                        }
                        break;
                    case 2657:
                        if (!upperCase.equals(B.g(-1898253120, "\uf493\uf494"))) {
                        }
                        break;
                    case 2686:
                        if (!upperCase.equals(B.g(-1898253120, "\uf494\uf492"))) {
                        }
                        break;
                    case 2700:
                        if (!upperCase.equals(B.g(-1898253120, "\uf495\uf481"))) {
                        }
                        break;
                    case 2803:
                        if (!upperCase.equals(B.g(-1898253120, "\uf498\uf48b"))) {
                        }
                        break;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.f4261a, bVar.f4261a) && l.a(this.b, bVar.b) && l.a(this.f4262c, bVar.f4262c) && this.d == bVar.d && this.e == bVar.e && l.a(this.f4263f, bVar.f4263f) && l.a(this.f4264g, bVar.f4264g) && l.a(this.f4265h, bVar.f4265h) && this.f4266i == bVar.f4266i && l.a(this.f4267j, bVar.f4267j) && l.a(this.f4268k, bVar.f4268k) && l.a(this.f4269l, bVar.f4269l) && l.a(this.f4270m, bVar.f4270m) && Float.compare(this.f4271n, bVar.f4271n) == 0 && Float.compare(this.f4272o, bVar.f4272o) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4272o) + ((Float.hashCode(this.f4271n) + ((this.f4270m.hashCode() + ((this.f4269l.hashCode() + ((this.f4268k.hashCode() + ((this.f4267j.hashCode() + j.e(H2.b(H2.b(H2.b(j.d(j.d((this.f4262c.hashCode() + H2.b(this.f4261a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e), 31, this.f4263f), 31, this.f4264g), 31, this.f4265h), 31, this.f4266i)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CloudWatermarkItem(watermarkId=");
        sb2.append(this.f4261a);
        sb2.append(", name=");
        sb2.append(this.b);
        sb2.append(", contentNameIds=");
        sb2.append(this.f4262c);
        sb2.append(", validFrom=");
        sb2.append(this.d);
        sb2.append(", validTo=");
        sb2.append(this.e);
        sb2.append(", imgUrl=");
        sb2.append(this.f4263f);
        sb2.append(", resUrl=");
        sb2.append(this.f4264g);
        sb2.append(", watermarkItemTranslate=");
        sb2.append(this.f4265h);
        sb2.append(", downloadSilently=");
        sb2.append(this.f4266i);
        sb2.append(", supportDeviceList=");
        sb2.append(this.f4267j);
        sb2.append(", unSupportDeviceList=");
        sb2.append(this.f4268k);
        sb2.append(", supportRegions=");
        sb2.append(this.f4269l);
        sb2.append(", unSupportRegions=");
        sb2.append(this.f4270m);
        sb2.append(", minWmVer=");
        sb2.append(this.f4271n);
        sb2.append(", minMiviPlgVer=");
        return C0594m2.g(sb2, ")", this.f4272o);
    }
}
