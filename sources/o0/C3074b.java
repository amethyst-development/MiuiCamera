package o0;

import A.M;
import A.N;
import A.W;
import android.app.Application;
import com.android.camera.db.greendao.SaveTaskDao;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.basic.Global;
import fj.AbstractC2614a;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import jj.f;
import l4.C;
import m0.C2940b;
import q0.C3170a;
import q4.d;

/* JADX INFO: renamed from: o0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3074b extends Wg.b {
    public static void C(int i10, String str, String str2) {
        C2940b c2940bG;
        if (str == null || (c2940bG = G(str)) == null) {
            return;
        }
        Log.d("DbItemSaveTask", "clearDepartedTask: path = ".concat(str), new Object[0]);
        D(Global.getApplication(), c2940bG, i10, str2);
    }

    public static String D(Application application, C2940b c2940b, int i10, String str) {
        String strSubstring;
        String str2 = c2940b.f24005j;
        if (str2 == null || !str2.startsWith(d.d(application))) {
            strSubstring = null;
        } else {
            File file = new File(str2);
            strSubstring = str.length() > 150 ? str.substring(0, 150) : String.format(Locale.ENGLISH, str, file.getName());
            LogK.w("DbItemSaveTask", "smallPicture:info = " + strSubstring);
            C.C(file, str);
        }
        if (c2940b.b()) {
            C3170a.c(application, c2940b);
            C.y(i10, 0L, c2940b.f24000c.longValue(), c2940b.f24013r, Global.getContext(), null, c2940b.d, false, false);
        } else {
            Log.e("DbItemSaveTask", "clearTask: not valid, remove: " + c2940b.d, new Object[0]);
            C3170a.d(application, c2940b, i10);
            C3170a.b(c2940b.d);
        }
        return strSubstring;
    }

    public static C2940b F(Long l8) {
        SaveTaskDao saveTaskDao = (SaveTaskDao) Wg.b.t().f10413c;
        saveTaskDao.getClass();
        jj.d dVar = new jj.d(saveTaskDao);
        fj.d dVar2 = SaveTaskDao.Properties.MediaStoreId;
        dVar2.getClass();
        dVar.c(new f.b(dVar2, l8), new f[0]);
        dVar.f23117f = 1;
        C2940b c2940b = (C2940b) dVar.a().a();
        Log.d("DbItemSaveTask", "getItemByMediaId: " + c2940b, new Object[0]);
        return c2940b;
    }

    public static C2940b G(String str) {
        SaveTaskDao saveTaskDao = (SaveTaskDao) Wg.b.t().f10413c;
        saveTaskDao.getClass();
        jj.d dVar = new jj.d(saveTaskDao);
        fj.d dVar2 = SaveTaskDao.Properties.Path;
        dVar2.getClass();
        dVar.c(new f.b(dVar2, str), new f[0]);
        dVar.f23117f = 1;
        C2940b c2940b = (C2940b) dVar.a().a();
        Log.d("DbItemSaveTask", "getItemByPath: " + c2940b, new Object[0]);
        return c2940b;
    }

    public static void H(int i10, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C.f23452f);
        String strH = W.h(sb2, File.separator, str);
        HashMap map = new HashMap();
        map.put("final_image_received", String.valueOf(i10));
        if (strH != null) {
            C2940b c2940bG = G(strH);
            StringBuilder sbI = N.i("update SaveTask: filePath: ", strH, ", task: ");
            sbI.append(c2940bG != null);
            sbI.append(", updateFields: ");
            sbI.append(map);
            Log.d("DbItemSaveTask", sbI.toString(), new Object[0]);
            if (c2940bG != null) {
                for (String str2 : map.keySet()) {
                    str2.getClass();
                    if (str2.equals("final_image_received")) {
                        c2940bG.f24014s = Integer.parseInt((String) map.get(str2));
                    } else {
                        Log.w("DbItemSaveTask", "update SaveTask: unmatched key: ".concat(str2), new Object[0]);
                    }
                }
                Wg.b.A(c2940bG);
            }
        }
        Log.d("DbItemSaveTask", W.a(jCurrentTimeMillis, " ms", new StringBuilder("updateFinalImageState cost ")), new Object[0]);
    }

    public final ArrayList B(String str, int i10, int i11, boolean z4, String str2, boolean z7, boolean z10, boolean z11) {
        ArrayList arrayList;
        C2940b c2940b;
        StringBuilder sbH = M.h("clearAllDepartedTask: application = ", str, ", mivi bg service = ", i10, ", support dsac = ");
        sbH.append(z7);
        sbH.append(", check timeout = ");
        sbH.append(z10);
        sbH.append(", clear all directly = ");
        sbH.append(z11);
        sbH.append(",enableDSACPersistence = ");
        sbH.append(z4);
        Log.d("DbItemSaveTask", sbH.toString(), new Object[0]);
        if (!str.split("_")[0].equals(Global.getApplication().getPackageName())) {
            return null;
        }
        try {
            ArrayList<C2940b> arrayListR = r();
            if (arrayListR != null && arrayListR.size() != 0) {
                Log.v("DbItemSaveTask", "clearAllDepartedTask: items count = " + arrayListR.size());
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                for (C2940b c2940b2 : arrayListR) {
                    if (z11) {
                        arrayList = arrayList2;
                        c2940b = c2940b2;
                    } else {
                        arrayList = arrayList2;
                        c2940b = c2940b2;
                        if (!c2940b2.a(str, i10, z7, z4, z10, jCurrentTimeMillis)) {
                            arrayList2 = arrayList;
                        }
                    }
                    String strD = D(Global.getApplication(), c2940b, i11, str2);
                    if (strD != null) {
                        arrayList.add(strD);
                    }
                    arrayList2 = arrayList;
                }
                return arrayList2;
            }
            return null;
        } catch (Exception e) {
            Log.w("DbItemSaveTask", W.d(e, "markAllDepartedTask: fail to getAllItems: "), new Object[0]);
            return null;
        }
    }

    public final Object E(long j10) {
        C2940b c2940b = new C2940b();
        Long lValueOf = Long.valueOf(j10);
        Log.d("SaveTask", "setStartTime:" + lValueOf, new Object[0]);
        c2940b.b = lValueOf;
        return c2940b;
    }

    @Override // Wg.b
    public final Object o(Object obj) {
        return (C2940b) obj;
    }

    @Override // Wg.b
    public final AbstractC2614a<C2940b, Long> s() {
        return (SaveTaskDao) Wg.b.t().f10413c;
    }
}
