package Cg;

import A3.C0671c2;
import Bg.r;
import Bg.w;
import Xe.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class i extends Ag.a {
    /* JADX DEBUG: Class process forced to load method for inline: Xe.u.Z(java.lang.Iterable, java.lang.StringBuilder, java.lang.String, java.lang.String, java.lang.String, lf.l, int):void */
    public static String B(String str) {
        int length;
        Comparable comparable;
        String strSubstring;
        kotlin.jvm.internal.l.f(str, "<this>");
        List listK = w.K(new r(str, 1));
        List list = listK;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!p.Y((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!C0671c2.r(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listK.size();
        int iZ = Xe.m.z(listK);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            int i10 = length + 1;
            if (length < 0) {
                Xe.m.E();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == iZ) && p.Y(str3)) {
                strSubstring = null;
            } else {
                kotlin.jvm.internal.l.f(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(K2.j.g(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            length = i10;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        u.Y(arrayList3, sb2, "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : null);
        return sb2.toString();
    }

    public static String C(String str) {
        kotlin.jvm.internal.l.f(str, "<this>");
        if (p.Y("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listK = w.K(new r(str, 1));
        int length = str.length();
        listK.size();
        int iZ = Xe.m.z(listK);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listK) {
            int i11 = i10 + 1;
            String strSubstring = null;
            if (i10 < 0) {
                Xe.m.E();
                throw null;
            }
            String str2 = (String) obj;
            if ((i10 != 0 && i10 != iZ) || !p.Y(str2)) {
                int length2 = str2.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!C0671c2.r(str2.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1 && m.O(i12, str2, "|", false)) {
                    strSubstring = str2.substring("|".length() + i12);
                    kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i10 = i11;
        }
        StringBuilder sb2 = new StringBuilder(length);
        u.Y(arrayList, sb2, "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : null);
        return sb2.toString();
    }
}
