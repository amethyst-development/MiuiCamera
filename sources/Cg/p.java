package Cg;

import A.C0644w3;
import A3.C0671c2;
import Bg.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import rf.C3246d;

/* JADX INFO: loaded from: classes6.dex */
public class p extends m {
    public static boolean Q(CharSequence charSequence, String other, boolean z4) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        kotlin.jvm.internal.l.f(other, "other");
        return W(charSequence, other, 0, z4, 2) >= 0;
    }

    public static boolean R(String str, char c6) {
        kotlin.jvm.internal.l.f(str, "<this>");
        return V(str, c6, 0, false, 2) >= 0;
    }

    public static boolean S(String str, char c6) {
        kotlin.jvm.internal.l.f(str, "<this>");
        return str.length() > 0 && C0671c2.h(str.charAt(T(str)), c6, false);
    }

    public static int T(CharSequence charSequence) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int U(int i10, CharSequence charSequence, String string, boolean z4) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        kotlin.jvm.internal.l.f(string, "string");
        if (!z4 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(string, i10);
        }
        int length = charSequence.length();
        if (i10 < 0) {
            i10 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        C3246d c3246d = new C3246d(i10, length, 1);
        boolean z7 = charSequence instanceof String;
        int i11 = c3246d.f27964c;
        int i12 = c3246d.b;
        int i13 = c3246d.f27963a;
        if (!z7 || string == null) {
            if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
                while (!c0(string, 0, charSequence, i13, string.length(), z4)) {
                    if (i13 != i12) {
                        i13 += i11;
                    }
                }
                return i13;
            }
            return -1;
        }
        if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
            while (!m.K(0, i13, string, (String) charSequence, z4, string.length())) {
                if (i13 != i12) {
                    i13 += i11;
                }
            }
            return i13;
        }
        return -1;
    }

    public static int V(CharSequence charSequence, char c6, int i10, boolean z4, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z4 = false;
        }
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        return (z4 || !(charSequence instanceof String)) ? X(charSequence, new char[]{c6}, i10, z4) : ((String) charSequence).indexOf(c6, i10);
    }

    public static /* synthetic */ int W(CharSequence charSequence, String str, int i10, boolean z4, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z4 = false;
        }
        return U(i10, charSequence, str, z4);
    }

    public static final int X(CharSequence charSequence, char[] cArr, int i10, boolean z4) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i10);
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iT = T(charSequence);
        if (i10 > iT) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i10);
            for (char c6 : cArr) {
                if (C0671c2.h(c6, cCharAt, z4)) {
                    return i10;
                }
            }
            if (i10 == iT) {
                return -1;
            }
            i10++;
        }
    }

    public static boolean Y(CharSequence charSequence) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!C0671c2.r(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static int Z(int i10, String str, String string) {
        int iT = (i10 & 2) != 0 ? T(str) : 0;
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(string, "string");
        return str.lastIndexOf(string, iT);
    }

    public static int a0(String str, char c6, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = T(str);
        }
        kotlin.jvm.internal.l.f(str, "<this>");
        return str.lastIndexOf(c6, i10);
    }

    public static String b0(int i10, String str) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.l.f(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(K2.j.g(i10, "Desired length ", " is less than zero."));
        }
        if (i10 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i10);
            int length = i10 - str.length();
            int i11 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append('0');
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            sb2.append((CharSequence) str);
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean c0(String str, int i10, CharSequence other, int i11, int i12, boolean z4) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > str.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C0671c2.h(str.charAt(i10 + i13), other.charAt(i11 + i13), z4)) {
                return false;
            }
        }
        return true;
    }

    public static String d0(String str, String prefix) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(prefix, "prefix");
        if (!i0(str, prefix)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void e0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C0644w3.i("Limit must be non-negative, but was ", i10).toString());
        }
    }

    public static final List f0(int i10, CharSequence charSequence, String str, boolean z4) {
        e0(i10);
        int length = 0;
        int iU = U(0, charSequence, str, z4);
        if (iU == -1 || i10 == 1) {
            return Bg.l.q(charSequence.toString());
        }
        boolean z7 = i10 > 0;
        int i11 = 10;
        if (z7 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        do {
            arrayList.add(charSequence.subSequence(length, iU).toString());
            length = str.length() + iU;
            if (z7 && arrayList.size() == i10 - 1) {
                break;
            }
            iU = U(length, charSequence, str, z4);
        } while (iU != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List g0(CharSequence charSequence, final char[] cArr) {
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        final boolean z4 = false;
        if (cArr.length == 1) {
            return f0(0, charSequence, String.valueOf(cArr[0]), false);
        }
        e0(0);
        b bVar = new b(charSequence, 0, 0, new lf.p() { // from class: Cg.n
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo1invoke(Object obj, Object obj2) {
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.l.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iX = p.X(DelimitedRangesSequence, cArr, iIntValue, z4);
                if (iX < 0) {
                    return null;
                }
                return new We.j(Integer.valueOf(iX), 1);
            }
        });
        ArrayList arrayList = new ArrayList(Xe.m.y(new u(bVar), 10));
        for (C3246d range : bVar) {
            kotlin.jvm.internal.l.f(range, "range");
            arrayList.add(charSequence.subSequence(range.f27963a, range.b + 1).toString());
        }
        return arrayList;
    }

    public static List h0(CharSequence charSequence, String[] strArr, int i10, int i11) {
        final boolean z4 = false;
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        kotlin.jvm.internal.l.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return f0(i10, charSequence, str, false);
            }
        }
        e0(i10);
        final List listB = Jg.i.b(strArr);
        b bVar = new b(charSequence, 0, i10, new lf.p() { // from class: Cg.o
            /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: B */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00e0 A[EDGE_INSN: B:54:0x00e0->B:49:0x00e0 BREAK  A[LOOP:0: B:19:0x005d->B:30:0x0095], EDGE_INSN: B:60:0x00e0->B:49:0x00e0 BREAK  A[LOOP:2: B:36:0x00a0->B:48:0x00dc]] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00e0 A[EDGE_INSN: B:54:0x00e0->B:49:0x00e0 BREAK  A[LOOP:0: B:19:0x005d->B:30:0x0095]] */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object mo1invoke(Object obj, Object obj2) {
                int i12;
                int i13;
                Object next;
                We.j jVar;
                Object next2;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.l.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                List list = listB;
                boolean z7 = z4;
                if (z7 || list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    C3246d c3246d = new C3246d(iIntValue, DelimitedRangesSequence.length(), 1);
                    boolean z10 = DelimitedRangesSequence instanceof String;
                    int i14 = c3246d.f27964c;
                    int i15 = c3246d.b;
                    if (z10) {
                        if ((i14 <= 0 || iIntValue > i15) && (i14 >= 0 || i15 > iIntValue)) {
                            jVar = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                    String str2 = (String) next2;
                                    if (m.K(0, iIntValue, str2, (String) DelimitedRangesSequence, z7, str2.length())) {
                                        break;
                                    }
                                }
                                String str3 = (String) next2;
                                if (str3 == null) {
                                    if (iIntValue == i15) {
                                        break;
                                    }
                                    iIntValue += i14;
                                } else {
                                    jVar = new We.j(Integer.valueOf(iIntValue), str3);
                                    break;
                                }
                            }
                            jVar = null;
                        }
                    } else if ((i14 > 0 && iIntValue <= i15) || (i14 < 0 && i15 <= iIntValue)) {
                        int i16 = iIntValue;
                        while (true) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    i12 = i15;
                                    i13 = i14;
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                                String str4 = (String) next;
                                i12 = i15;
                                i13 = i14;
                                if (p.c0(str4, 0, DelimitedRangesSequence, i16, str4.length(), z7)) {
                                    break;
                                }
                                i14 = i13;
                                i15 = i12;
                            }
                            String str5 = (String) next;
                            if (str5 == null) {
                                if (i16 == i12) {
                                    break;
                                }
                                i16 += i13;
                                i14 = i13;
                                i15 = i12;
                            } else {
                                jVar = new We.j(Integer.valueOf(i16), str5);
                                break;
                            }
                        }
                        jVar = null;
                    }
                } else {
                    String str6 = (String) Xe.u.i0(list);
                    int iW = p.W(DelimitedRangesSequence, str6, iIntValue, false, 4);
                    if (iW >= 0) {
                        jVar = new We.j(Integer.valueOf(iW), str6);
                    }
                }
                if (jVar == null) {
                    return null;
                }
                return new We.j(jVar.f9910a, Integer.valueOf(((String) jVar.b).length()));
            }
        });
        ArrayList arrayList = new ArrayList(Xe.m.y(new u(bVar), 10));
        for (C3246d range : bVar) {
            kotlin.jvm.internal.l.f(range, "range");
            arrayList.add(charSequence.subSequence(range.f27963a, range.b + 1).toString());
        }
        return arrayList;
    }

    public static boolean i0(String str, String prefix) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(prefix, "prefix");
        return m.P(str, prefix, false);
    }

    public static String j0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.l.f(delimiter, "delimiter");
        kotlin.jvm.internal.l.f(missingDelimiterValue, "missingDelimiterValue");
        int iW = W(str, delimiter, 0, false, 6);
        if (iW == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(delimiter.length() + iW, str.length());
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String k0(char c6, String str, String missingDelimiterValue) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(missingDelimiterValue, "missingDelimiterValue");
        int iA0 = a0(str, c6, 0, 6);
        if (iA0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iA0 + 1, str.length());
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String l0(String missingDelimiterValue, String str) {
        kotlin.jvm.internal.l.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.l.f(missingDelimiterValue, "missingDelimiterValue");
        int iW = W(missingDelimiterValue, str, 0, false, 6);
        if (iW == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iW);
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String m0(String str, String missingDelimiterValue) {
        kotlin.jvm.internal.l.f(str, "<this>");
        kotlin.jvm.internal.l.f(missingDelimiterValue, "missingDelimiterValue");
        int iZ = Z(6, str, ".");
        if (iZ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iZ);
        kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence n0(String str) {
        kotlin.jvm.internal.l.f(str, "<this>");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z4 = false;
        while (i10 <= length) {
            boolean zR = C0671c2.r(str.charAt(!z4 ? i10 : length));
            if (z4) {
                if (!zR) {
                    break;
                }
                length--;
            } else if (zR) {
                i10++;
            } else {
                z4 = true;
            }
        }
        return str.subSequence(i10, length + 1);
    }
}
