package i;

import Eg.E0;
import h.C2660b;
import h.C2661c;
import h.C2664f;
import h.C2665g;
import h.InterfaceC2659a;
import h.InterfaceC2662d;
import j.C2782a;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import okhttp3.HttpUrl;
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg;

/* JADX INFO: renamed from: i.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2735l implements InterfaceC2662d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2737n f22541a = new C2737n(null, null, null);

    public static Object e(int i10, C2737n c2737n) throws C2661c {
        Object bool;
        String str = c2737n.b;
        switch (i10) {
            case 1:
                if (str == null || str.length() == 0) {
                    throw new C2661c("Empty convert-string", 5);
                }
                String lowerCase = str.toLowerCase();
                boolean z4 = false;
                try {
                } catch (NumberFormatException unused) {
                    if (com.xiaomi.onetrack.util.a.f20365i.equals(lowerCase) || "t".equals(lowerCase) || "on".equals(lowerCase) || "yes".equals(lowerCase)) {
                    }
                    bool = new Boolean(z4);
                }
                if (Integer.parseInt(lowerCase) != 0) {
                    z4 = true;
                }
                bool = new Boolean(z4);
                break;
            case 2:
                if (str != null) {
                    try {
                        if (str.length() != 0) {
                            bool = new Integer(str.startsWith("0x") ? Integer.parseInt(str.substring(2), 16) : Integer.parseInt(str));
                        }
                    } catch (NumberFormatException unused2) {
                        throw new C2661c("Invalid integer string", 5);
                    }
                    break;
                }
                throw new C2661c("Empty convert-string", 5);
            case 3:
                if (str != null) {
                    try {
                        if (str.length() != 0) {
                            bool = new Long(str.startsWith("0x") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str));
                        }
                    } catch (NumberFormatException unused3) {
                        throw new C2661c("Invalid long string", 5);
                    }
                    break;
                }
                throw new C2661c("Empty convert-string", 5);
            case 4:
                if (str != null) {
                    try {
                        if (str.length() != 0) {
                            bool = new Double(Double.parseDouble(str));
                        }
                    } catch (NumberFormatException unused4) {
                        throw new C2661c("Invalid double string", 5);
                    }
                    break;
                }
                throw new C2661c("Empty convert-string", 5);
            case 5:
                return C2665g.a(str);
            case 6:
                return C2665g.a(str).getCalendar();
            case 7:
                try {
                    return C2724a.a(str.getBytes());
                } catch (Throwable th2) {
                    throw new C2661c("Invalid base64 string", 5, th2);
                }
            default:
                return (str != null || c2737n.k().f()) ? str : "";
        }
        return bool;
    }

    public static void n(C2737n c2737n, Object obj, k.e eVar) throws C2661c {
        String string;
        byte[] bArr;
        k.e eVarK = c2737n.k();
        int i10 = eVar.f23122a | eVarK.f23122a;
        eVarK.b(i10);
        eVarK.f23122a = i10;
        String string2 = null;
        if (c2737n.k().f()) {
            if (obj != null && obj.toString().length() > 0) {
                throw new C2661c("Composite nodes can't have values", 102);
            }
            c2737n.d = null;
            return;
        }
        if (obj == null) {
            string = null;
        } else if (obj instanceof Boolean) {
            string = ((Boolean) obj).booleanValue() ? "True" : "False";
        } else if (obj instanceof Integer) {
            string = String.valueOf(((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            string = String.valueOf(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            string = String.valueOf(((Double) obj).doubleValue());
        } else if (obj instanceof InterfaceC2659a) {
            string = E0.o((InterfaceC2659a) obj);
        } else if (obj instanceof GregorianCalendar) {
            int i11 = C2660b.f22294a;
            string = E0.o(new C2732i((GregorianCalendar) obj));
        } else if (obj instanceof byte[]) {
            byte[] bArr2 = (byte[]) obj;
            byte[] bArr3 = C2724a.f22514a;
            byte[] bArr4 = new byte[((bArr2.length + 2) / 3) * 4];
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int i14 = i12 + 3;
                int length = bArr2.length;
                bArr = C2724a.f22514a;
                if (i14 > length) {
                    break;
                }
                int i15 = (bArr2[i12 + 2] & 255) | ((bArr2[i12 + 1] & 255) << 8) | ((bArr2[i12] & 255) << 16);
                bArr4[i13] = bArr[(i15 & 16515072) >> 18];
                bArr4[i13 + 1] = bArr[(i15 & 258048) >> 12];
                int i16 = i13 + 3;
                bArr4[i13 + 2] = bArr[(i15 & 4032) >> 6];
                i13 += 4;
                bArr4[i16] = bArr[i15 & 63];
                i12 = i14;
            }
            if (bArr2.length - i12 == 2) {
                int i17 = ((bArr2[i12 + 1] & 255) << 8) | ((bArr2[i12] & 255) << 16);
                bArr4[i13] = bArr[(i17 & 16515072) >> 18];
                bArr4[i13 + 1] = bArr[(i17 & 258048) >> 12];
                bArr4[2 + i13] = bArr[(i17 & 4032) >> 6];
                bArr4[i13 + 3] = DeletedArea3DPtg.sid;
            } else if (bArr2.length - i12 == 1) {
                int i18 = (bArr2[i12] & 255) << 16;
                bArr4[i13] = bArr[(i18 & 16515072) >> 18];
                bArr4[i13 + 1] = bArr[(i18 & 258048) >> 12];
                bArr4[2 + i13] = DeletedArea3DPtg.sid;
                bArr4[i13 + 3] = DeletedArea3DPtg.sid;
            }
            string = new String(bArr4);
        } else {
            string = obj.toString();
        }
        if (string != null) {
            boolean[] zArr = C2731h.f22521a;
            StringBuffer stringBuffer = new StringBuffer(string);
            for (int i19 = 0; i19 < stringBuffer.length(); i19++) {
                if (C2731h.a(stringBuffer.charAt(i19))) {
                    stringBuffer.setCharAt(i19, ' ');
                }
            }
            string2 = stringBuffer.toString();
        }
        if (c2737n.k().c(32) && "xml:lang".equals(c2737n.f22543a)) {
            c2737n.b = C2731h.e(string2);
        } else {
            c2737n.b = string2;
        }
    }

    public final void a(String str, String str2, k.e eVar, k.e eVar2) throws C2661c {
        C2728e.c(str);
        C2728e.a(str2);
        if ((eVar.f23122a & (-7681)) != 0) {
            throw new C2661c("Only array form flags allowed for arrayOptions", 103);
        }
        k.e eVarI = C2738o.i(eVar, null);
        Af.m mVarA = C2782a.a(str, str2);
        C2737n c2737n = this.f22541a;
        C2737n c2737nD = C2738o.d(c2737n, mVarA, false, null);
        if (c2737nD != null) {
            if (!c2737nD.k().c(512)) {
                throw new C2661c("The named property is not an array", 102);
            }
        } else {
            if (!eVarI.c(512)) {
                throw new C2661c("Explicit arrayOptions required to create new array", 103);
            }
            c2737nD = C2738o.d(c2737n, mVarA, true, eVarI);
            if (c2737nD == null) {
                throw new C2661c("Failure creating array node", 102);
            }
        }
        C2737n c2737n2 = new C2737n(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null, null);
        k.e eVarI2 = C2738o.i(eVar2, null);
        int iJ = c2737nD.j() + 1;
        if (1 > iJ) {
            throw new C2661c("Array index out of bounds", 104);
        }
        c2737nD.a(iJ, c2737n2);
        n(c2737n2, null, eVarI2);
    }

    public final int b() throws C2661c {
        C2728e.c("http://ns.google.com/photos/1.0/container/");
        C2728e.a("Directory");
        C2737n c2737nD = C2738o.d(this.f22541a, C2782a.a("http://ns.google.com/photos/1.0/container/", "Directory"), false, null);
        if (c2737nD == null) {
            return 0;
        }
        if (c2737nD.k().c(512)) {
            return c2737nD.j();
        }
        throw new C2661c("The named property is not an array", 102);
    }

    public final Object clone() {
        C2737n c2737n = (C2737n) this.f22541a.clone();
        C2735l c2735l = new C2735l();
        c2735l.f22541a = c2737n;
        return c2735l;
    }

    public final void d(String str, String str2) {
        try {
            C2728e.c(str);
            C2728e.b(str2);
            C2737n c2737nD = C2738o.d(this.f22541a, C2782a.a(str, str2), false, null);
            if (c2737nD != null) {
                C2738o.b(c2737nD);
            }
        } catch (C2661c unused) {
        }
    }

    public final Integer g(String str) throws C2661c {
        return (Integer) k(2, "http://ns.google.com/photos/1.0/camera/", str);
    }

    public final Object k(int i10, String str, String str2) throws C2661c {
        C2728e.c(str);
        C2728e.b(str2);
        C2737n c2737nD = C2738o.d(this.f22541a, C2782a.a(str, str2), false, null);
        if (c2737nD == null) {
            return null;
        }
        if (i10 == 0 || !c2737nD.k().f()) {
            return e(i10, c2737nD);
        }
        throw new C2661c("Property must be simple when a value type is requested", 102);
    }

    public final S6.b l(String str, String str2) throws C2661c {
        C2728e.c("http://ns.google.com/photos/1.0/container/");
        if (str == null || str.length() == 0) {
            throw new C2661c("Empty array name", 4);
        }
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(C2664f.b("http://ns.google.com/photos/1.0/container/item/", str2));
        String string = sbG.toString();
        C2728e.c("http://ns.google.com/photos/1.0/container/");
        C2728e.b(string);
        C2737n c2737nD = C2738o.d(this.f22541a, C2782a.a("http://ns.google.com/photos/1.0/container/", string), false, null);
        if (c2737nD != null) {
            return new S6.b(e(0, c2737nD), c2737nD, 1);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
    
        throw new h.C2661c("Language qualifier must be first", 102);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013d, code lost:
    
        throw new h.C2661c("Alt-text array item has no language qualifier", 102);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(String str) throws C2661c {
        C2737n c2737n;
        boolean z4;
        Integer num;
        Object[] objArr;
        char c6;
        C2728e.c("http://purl.org/dc/elements/1.1/");
        C2728e.a("rights");
        String strE = C2731h.e("");
        String strE2 = C2731h.e("x-default");
        C2737n c2737nD = C2738o.d(this.f22541a, C2782a.a("http://purl.org/dc/elements/1.1/", "rights"), true, new k.e(7680));
        if (c2737nD == null) {
            throw new C2661c("Failed to find or create array node", 102);
        }
        if (!c2737nD.k().c(4096)) {
            if (c2737nD.n() || !c2737nD.k().c(2048)) {
                throw new C2661c("Specified property is no alt-text array", 102);
            }
            c2737nD.k().e(4096, true);
        }
        Iterator itP = c2737nD.p();
        while (true) {
            if (!itP.hasNext()) {
                c2737n = null;
                z4 = false;
                break;
            }
            c2737n = (C2737n) itP.next();
            if (!c2737n.o() || !"xml:lang".equals(c2737n.l(1).f22543a)) {
                break;
            } else if ("x-default".equals(c2737n.l(1).b)) {
                z4 = true;
                break;
            }
        }
        if (c2737n != null && c2737nD.j() > 1) {
            ((ArrayList) c2737nD.i()).remove(c2737n);
            if (c2737nD.d.isEmpty()) {
                c2737nD.d = null;
            }
            c2737nD.a(1, c2737n);
        }
        if (!c2737nD.k().c(4096)) {
            throw new C2661c("Localized text array is not alt-text", 102);
        }
        if (c2737nD.n()) {
            Iterator itP2 = c2737nD.p();
            C2737n c2737n2 = null;
            int i10 = 0;
            C2737n c2737n3 = null;
            while (true) {
                if (itP2.hasNext()) {
                    C2737n c2737n4 = (C2737n) itP2.next();
                    if (c2737n4.k().f()) {
                        throw new C2661c("Alt-text array item is not simple", 102);
                    }
                    if (!c2737n4.o() || !"xml:lang".equals(c2737n4.l(1).f22543a)) {
                        break;
                    }
                    String str2 = c2737n4.l(1).b;
                    if (strE2.equals(str2)) {
                        objArr = new Object[]{new Integer(1), c2737n4};
                        break;
                    } else if (strE != null && str2.startsWith(strE)) {
                        if (c2737n3 == null) {
                            c2737n3 = c2737n4;
                        }
                        i10++;
                    } else if ("x-default".equals(str2)) {
                        c2737n2 = c2737n4;
                    }
                } else {
                    if (i10 == 1) {
                        num = new Integer(2);
                    } else if (i10 > 1) {
                        num = new Integer(3);
                    } else {
                        objArr = c2737n2 != null ? new Object[]{new Integer(4), c2737n2} : new Object[]{new Integer(5), c2737nD.h(1)};
                    }
                    objArr = new Object[]{num, c2737n3};
                }
            }
            c6 = 0;
        } else {
            objArr = new Object[]{new Integer(0), null};
            c6 = 0;
        }
        int iIntValue = ((Integer) objArr[c6]).intValue();
        C2737n c2737n5 = (C2737n) objArr[1];
        boolean zEquals = "x-default".equals(strE2);
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    if (z4 && c2737n != c2737n5 && c2737n != null && c2737n.b.equals(c2737n5.b)) {
                        c2737n.b = str;
                    }
                    c2737n5.b = str;
                } else if (iIntValue == 3) {
                    C2738o.a(c2737nD, strE2, str);
                    if (zEquals) {
                    }
                } else if (iIntValue == 4) {
                    if (c2737n != null && c2737nD.j() == 1) {
                        c2737n.b = str;
                    }
                    C2738o.a(c2737nD, strE2, str);
                } else {
                    if (iIntValue != 5) {
                        throw new C2661c("Unexpected result from ChooseLocalizedText", 9);
                    }
                    C2738o.a(c2737nD, strE2, str);
                    if (zEquals) {
                    }
                }
            } else if (zEquals) {
                Iterator itP3 = c2737nD.p();
                while (itP3.hasNext()) {
                    C2737n c2737n6 = (C2737n) itP3.next();
                    if (c2737n6 != c2737n) {
                        if (c2737n6.b.equals(c2737n != null ? c2737n.b : null)) {
                            c2737n6.b = str;
                        }
                    }
                }
                if (c2737n != null) {
                    c2737n.b = str;
                }
            } else {
                if (z4 && c2737n != c2737n5 && c2737n != null && c2737n.b.equals(c2737n5.b)) {
                }
                c2737n5.b = str;
            }
            if (z4 && c2737nD.j() == 1) {
                C2738o.a(c2737nD, "x-default", str);
                return;
            }
        }
        C2738o.a(c2737nD, "x-default", str);
        if (!zEquals) {
            C2738o.a(c2737nD, strE2, str);
        }
        z4 = true;
        if (z4) {
        }
    }

    public final void o(String str, String str2, Object obj) throws C2661c {
        C2728e.c(str);
        C2728e.b(str2);
        k.e eVarI = C2738o.i(null, obj);
        C2737n c2737nD = C2738o.d(this.f22541a, C2782a.a(str, str2), true, eVarI);
        if (c2737nD == null) {
            throw new C2661c("Specified property does not exist", 102);
        }
        n(c2737nD, obj, eVarI);
    }

    public final void p(String str, String str2, String str3, String str4, String str5) throws C2661c {
        C2728e.c(str);
        if (str2 == null || str2.length() == 0) {
            throw new C2661c("Empty array name", 4);
        }
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str2);
        sbG.append(C2664f.b(str3, str4));
        o(str, sbG.toString(), str5);
    }
}
