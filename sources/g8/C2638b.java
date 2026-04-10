package g8;

import Mf.f;
import android.graphics.Bitmap;
import f8.C2347b;
import f8.e;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: g8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2638b {
    public static TreeMap a(TreeMap treeMap) {
        TreeMap treeMap2 = new TreeMap();
        int i10 = -1;
        for (Map.Entry entry : treeMap.entrySet()) {
            d dVar = (d) entry.getKey();
            String str = (String) entry.getValue();
            int i11 = dVar.b;
            if (i10 != i11) {
                treeMap2.put(dVar, str);
                int length = C2347b.f22077e0.length;
                for (int i12 = 0; i12 < length; i12++) {
                    d dVar2 = new d(i12, dVar.b, dVar.f22222c);
                    String str2 = (String) treeMap.get(dVar2);
                    if (str2 != null && !str2.equals(str)) {
                        treeMap2.put(dVar2, str2);
                    }
                }
                i10 = i11;
            }
        }
        return treeMap2;
    }

    public static String b(TreeMap treeMap) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            sb2.append((entry.getKey() + ": " + ((String) entry.getValue())) + '\n');
        }
        String string = sb2.toString();
        l.e(string, "sb.toString()");
        return string;
    }

    public static TreeMap c(C2347b exifInterface) {
        l.f(exifInterface, "exifInterface");
        TreeMap treeMap = new TreeMap();
        e eVarZ = exifInterface.z();
        if (eVarZ != null) {
            treeMap.put(new d(1, 0, "XiaomiMakerNote"), "Note");
            d dVar = new d(1, 0, "HdrDisplayVersion");
            String strA = eVarZ.a("HdrDisplayVersion");
            if (strA == null) {
                strA = "null";
            }
            treeMap.put(dVar, strA);
            d dVar2 = new d(1, 0, "HdrDisplayEnable");
            String strA2 = eVarZ.a("HdrDisplayEnable");
            if (strA2 == null) {
                strA2 = "null";
            }
            treeMap.put(dVar2, strA2);
            d dVar3 = new d(1, 0, "HdrDisplayAdrcGain");
            String strA3 = eVarZ.a("HdrDisplayAdrcGain");
            if (strA3 == null) {
                strA3 = "null";
            }
            treeMap.put(dVar3, strA3);
            d dVar4 = new d(1, 0, "HdrDisplayLuxIndex");
            String strA4 = eVarZ.a("HdrDisplayLuxIndex");
            treeMap.put(dVar4, strA4 != null ? strA4 : "null");
        } else {
            treeMap.put(new d(1, 0, "XiaomiMakerNote"), "Null");
        }
        if (exifInterface.f22102n) {
            byte[] bArrV = exifInterface.v();
            if (bArrV != null) {
                treeMap.put(new d(4, 0, "Thumbnail size"), String.valueOf(bArrV.length));
                Bitmap bitmapU = exifInterface.u();
                if (bitmapU == null) {
                    treeMap.put(new d(4, 0, "Thumbnail error"), "Corrupted thumbnail!");
                } else {
                    treeMap.put(new d(4, 0, "Thumbnail w-h"), bitmapU.getWidth() + " + , + " + bitmapU.getHeight());
                }
            } else {
                treeMap.put(new d(4, 0, "Thumbnail error"), "A thumbnail is expected.");
            }
        } else {
            int i10 = exifInterface.f22108t;
            if (((i10 == 6 || i10 == 7) ? exifInterface.v() : null) != null) {
                treeMap.put(new d(4, 0, "Thumbnail error"), "No thumbnail is expected.");
            } else {
                treeMap.put(new d(4, 0, "Thumbnail error"), "No thumbnail");
            }
        }
        double[] dArrL = exifInterface.l();
        if (dArrL != null) {
            treeMap.put(new d(4, 0, "LatLong"), " Latitude = " + dArrL[0] + " Longitude = " + dArrL[1]);
        } else {
            treeMap.put(new d(4, 0, "LatLong"), "No latlong data");
        }
        int length = C2347b.f22077e0.length;
        for (int i11 = 0; i11 < length; i11++) {
            HashMap<String, C2347b.d> map = exifInterface.f22094f[i11];
            if (map != null) {
                d dVar5 = new d(null, i11);
                StringBuilder sbG = f.g(i11, "The size of tag group[", "]:  size = ");
                sbG.append(map.size());
                treeMap.put(dVar5, sbG.toString());
                C2347b.e[] eVarArr = C2347b.f22077e0[i11];
                l.e(eVarArr, "EXIF_TAGS[ifdType]");
                for (C2347b.e eVar : eVarArr) {
                    d dVar6 = new d(eVar, i11);
                    String strE = exifInterface.e(eVar.b);
                    if (strE != null && strE.length() != 0) {
                        if (strE == null) {
                            strE = "";
                        }
                        treeMap.put(dVar6, strE);
                    }
                }
            }
        }
        return treeMap;
    }
}
