package Zf;

import Xe.A;
import Xe.B;
import Xe.F;
import Xe.m;
import Xe.u;
import Xe.z;
import Yf.a;
import bg.AbstractC1378c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public class g implements Xf.c {
    public static final List<String> d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f10614a;
    public final Set<Integer> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10615c;

    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    static {
        String strA0 = u.a0(m.A('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List<String> listA = m.A(androidx.concurrent.futures.a.g(strA0, "/Any"), androidx.concurrent.futures.a.g(strA0, "/Nothing"), androidx.concurrent.futures.a.g(strA0, "/Unit"), androidx.concurrent.futures.a.g(strA0, "/Throwable"), androidx.concurrent.futures.a.g(strA0, "/Number"), androidx.concurrent.futures.a.g(strA0, "/Byte"), androidx.concurrent.futures.a.g(strA0, "/Double"), androidx.concurrent.futures.a.g(strA0, "/Float"), androidx.concurrent.futures.a.g(strA0, "/Int"), androidx.concurrent.futures.a.g(strA0, "/Long"), androidx.concurrent.futures.a.g(strA0, "/Short"), androidx.concurrent.futures.a.g(strA0, "/Boolean"), androidx.concurrent.futures.a.g(strA0, "/Char"), androidx.concurrent.futures.a.g(strA0, "/CharSequence"), androidx.concurrent.futures.a.g(strA0, "/String"), androidx.concurrent.futures.a.g(strA0, "/Comparable"), androidx.concurrent.futures.a.g(strA0, "/Enum"), androidx.concurrent.futures.a.g(strA0, "/Array"), androidx.concurrent.futures.a.g(strA0, "/ByteArray"), androidx.concurrent.futures.a.g(strA0, "/DoubleArray"), androidx.concurrent.futures.a.g(strA0, "/FloatArray"), androidx.concurrent.futures.a.g(strA0, "/IntArray"), androidx.concurrent.futures.a.g(strA0, "/LongArray"), androidx.concurrent.futures.a.g(strA0, "/ShortArray"), androidx.concurrent.futures.a.g(strA0, "/BooleanArray"), androidx.concurrent.futures.a.g(strA0, "/CharArray"), androidx.concurrent.futures.a.g(strA0, "/Cloneable"), androidx.concurrent.futures.a.g(strA0, "/Annotation"), androidx.concurrent.futures.a.g(strA0, "/collections/Iterable"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableIterable"), androidx.concurrent.futures.a.g(strA0, "/collections/Collection"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableCollection"), androidx.concurrent.futures.a.g(strA0, "/collections/List"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableList"), androidx.concurrent.futures.a.g(strA0, "/collections/Set"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableSet"), androidx.concurrent.futures.a.g(strA0, "/collections/Map"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableMap"), androidx.concurrent.futures.a.g(strA0, "/collections/Map.Entry"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableMap.MutableEntry"), androidx.concurrent.futures.a.g(strA0, "/collections/Iterator"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableIterator"), androidx.concurrent.futures.a.g(strA0, "/collections/ListIterator"), androidx.concurrent.futures.a.g(strA0, "/collections/MutableListIterator"));
        d = listA;
        A aX0 = u.x0(listA);
        int iH = F.H(m.y(aX0, 10));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        Iterator it = aX0.iterator();
        while (true) {
            B b = (B) it;
            if (!b.f10149a.hasNext()) {
                return;
            }
            z zVar = (z) b.next();
            linkedHashMap.put((String) zVar.b, Integer.valueOf(zVar.f10171a));
        }
    }

    public g(String[] strings, Set set, ArrayList arrayList) {
        l.f(strings, "strings");
        this.f10614a = strings;
        this.b = set;
        this.f10615c = arrayList;
    }

    @Override // Xf.c
    public final String a(int i10) {
        return getString(i10);
    }

    @Override // Xf.c
    public final boolean b(int i10) {
        return this.b.contains(Integer.valueOf(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    @Override // Xf.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getString(int i10) {
        String string;
        a.d.c cVar = (a.d.c) this.f10615c.get(i10);
        int i11 = cVar.b;
        if ((i11 & 4) == 4) {
            Object obj = cVar.e;
            if (obj instanceof String) {
                string = (String) obj;
            } else {
                AbstractC1378c abstractC1378c = (AbstractC1378c) obj;
                String strQ = abstractC1378c.q();
                if (abstractC1378c.i()) {
                    cVar.e = strQ;
                }
                string = strQ;
            }
        } else if ((i11 & 2) == 2) {
            List<String> list = d;
            int size = list.size();
            int i12 = cVar.d;
            string = (i12 < 0 || i12 >= size) ? this.f10614a[i10] : list.get(i12);
        }
        if (cVar.f10375g.size() >= 2) {
            List<Integer> substringIndexList = cVar.f10375g;
            l.e(substringIndexList, "substringIndexList");
            Integer begin = substringIndexList.get(0);
            Integer end = substringIndexList.get(1);
            l.e(begin, "begin");
            if (begin.intValue() >= 0) {
                int iIntValue = begin.intValue();
                l.e(end, "end");
                if (iIntValue <= end.intValue() && end.intValue() <= string.length()) {
                    string = string.substring(begin.intValue(), end.intValue());
                    l.e(string, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
        }
        if (cVar.f10377i.size() >= 2) {
            List<Integer> replaceCharList = cVar.f10377i;
            l.e(replaceCharList, "replaceCharList");
            Integer num = replaceCharList.get(0);
            Integer num2 = replaceCharList.get(1);
            l.e(string, "string");
            string = Cg.m.M(string, (char) num.intValue(), (char) num2.intValue());
        }
        a.d.c.EnumC0153c enumC0153c = cVar.f10374f;
        if (enumC0153c == null) {
            enumC0153c = a.d.c.EnumC0153c.NONE;
        }
        int iOrdinal = enumC0153c.ordinal();
        if (iOrdinal == 1) {
            l.e(string, "string");
            string = Cg.m.M(string, '$', NameUtil.PERIOD);
        } else if (iOrdinal == 2) {
            if (string.length() >= 2) {
                string = string.substring(1, string.length() - 1);
                l.e(string, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            string = Cg.m.M(string, '$', NameUtil.PERIOD);
        }
        l.e(string, "string");
        return string;
    }
}
