package g8;

import Cg.m;
import android.util.Log;
import f8.C2347b;
import java.util.TreeMap;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: g8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2637a implements c {
    public static final boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TreeMap<d, String> f22220a;

    static {
        b = Log.isLoggable("CAM_EXIF_DUMP_DIFF", 3) || Log.isLoggable("CAM_EXIF_DUMP_EQUALS", 3);
    }

    @Override // g8.c
    public final boolean a() {
        return b;
    }

    @Override // g8.c
    public final void b(C2347b exifInterface) {
        l.f(exifInterface, "exifInterface");
        this.f22220a = C2638b.c(exifInterface);
    }

    @Override // g8.c
    public final void c(C2347b exifInterface) {
        l.f(exifInterface, "exifInterface");
        TreeMap treeMapC = C2638b.c(exifInterface);
        TreeMap<d, String> originTreeMap = this.f22220a;
        l.f(originTreeMap, "originTreeMap");
        TreeMap treeMap = new TreeMap();
        TreeMap treeMap2 = new TreeMap();
        int length = C2347b.f22077e0.length;
        for (int i10 = 0; i10 < length; i10++) {
            C2347b.e[] eVarArr = C2347b.f22077e0[i10];
            l.e(eVarArr, "EXIF_TAGS[ifdType]");
            for (C2347b.e eVar : eVarArr) {
                d dVar = new d(eVar, i10);
                String str = originTreeMap.get(dVar);
                String str2 = (String) treeMapC.get(dVar);
                if (m.I(str, str2, false)) {
                    if (str == null) {
                        str = "";
                    }
                    treeMap.put(dVar, str);
                } else {
                    StringBuilder sb2 = new StringBuilder("origin=");
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    treeMap2.put(dVar, sb2.toString());
                }
            }
        }
        TreeMap treeMapA = C2638b.a(treeMap);
        String strB = C2638b.b(treeMapA);
        TreeMap treeMapA2 = C2638b.a(treeMap2);
        Log.d("CAM_EXIF_DUMP_DIFF", "Diff TAG size =  " + treeMapA2.size() + "\n  " + C2638b.b(treeMapA2));
        Log.d("CAM_EXIF_DUMP_EQUALS", "Equals TAG size =  " + treeMapA.size() + "\n  " + strB);
    }
}
