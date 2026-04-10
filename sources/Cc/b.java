package Cc;

import com.android.camera.log.Log;
import rg.AbstractC3250C;
import ug.g;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static void a(c cVar, String str, String str2, String str3, String str4) {
        cVar.add(str);
        cVar.add(str2);
        cVar.add(str3);
        cVar.add(str4);
    }

    public static void b(int i10, String str, String str2) {
        if (i10 == 0) {
            Log.v("FUCommon_05051019_".concat(str), str2);
            return;
        }
        if (i10 == 1) {
            Log.d("FUCommon_05051019_".concat(str), str2, new Object[0]);
            return;
        }
        if (i10 == 2) {
            Log.i("FUCommon_05051019_".concat(str), str2, new Object[0]);
        } else if (i10 == 3) {
            Log.w("FUCommon_05051019_".concat(str), str2, new Object[0]);
        } else {
            if (i10 != 4) {
                return;
            }
            Log.e("FUCommon_05051019_".concat(str), str2, new Object[0]);
        }
    }

    public abstract AbstractC3250C c(g gVar);
}
