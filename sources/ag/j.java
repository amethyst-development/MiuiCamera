package ag;

import Xe.F;
import Xe.m;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    static {
        new C1196c("java.lang").c(C1199f.f(JamXmlElements.ANNOTATION));
    }

    public static final C1195b a(String str) {
        C1196c c1196c = i.f10875a;
        return new C1195b(i.f10875a, C1199f.f(str));
    }

    public static final C1195b b(String str) {
        C1196c c1196c = i.f10875a;
        return new C1195b(i.f10876c, C1199f.f(str));
    }

    public static final LinkedHashMap c(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iH = F.H(m.y(setEntrySet, 10));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iH);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
        return linkedHashMap2;
    }

    public static final C1195b d(C1199f c1199f) {
        C1196c c1196c = i.f10875a;
        C1195b c1195b = i.f10879h;
        return new C1195b(c1195b.g(), C1199f.f(c1199f.c().concat(c1195b.i().c())));
    }

    public static final C1195b e(String str) {
        C1196c c1196c = i.f10875a;
        return new C1195b(i.b, C1199f.f(str));
    }

    public static final C1195b f(C1195b c1195b) {
        C1196c c1196c = i.f10875a;
        return new C1195b(i.f10875a, C1199f.f("U".concat(c1195b.i().c())));
    }
}
