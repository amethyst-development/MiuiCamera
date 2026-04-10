package b3;

import A.N;
import A3.H2;
import Cg.p;
import H2.g;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.l;
import n9.C3012E;
import n9.I;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: b3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1345e {
    public static void a(com.xiaomi.cam.watermark.b item, boolean z4) {
        l.f(item, "item");
        if (!z4) {
            item.h(false);
        }
        if (item.y()) {
            for (Map.Entry entry : item.f18248f.o().entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String strSubstring = str.substring(p.a0(str, NameUtil.USCORE, 0, 6) + 1);
                l.e(strSubstring, "substring(...)");
                if (!z4 && (l.a(str2, "off") || l.a(str2, "location_latlng") || l.a(str2, "location_address"))) {
                    item.i(strSubstring, false);
                }
            }
        }
    }

    public static String b(Application context, Location location) {
        l.f(context, "context");
        C3012E c3012e = C3012E.f26691a;
        com.xiaomi.cam.watermark.b bVarA = c3012e.a();
        if (!l.a(bVarA != null ? bVarA.o() : null, "location_address_list")) {
            return c(context, location);
        }
        com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
        I i10 = bVarA2 != null ? bVarA2.f18248f : null;
        l.c(i10);
        return d(i10.j(), false);
    }

    public static String c(Context context, Location location) {
        l.f(context, "context");
        if (location == null) {
            Log.w("LocationUtil", "getNormalLocationAddress->location is null!", new Object[0]);
            return "";
        }
        String str = g.c.f3288a.f3280a;
        l.e(str, "getLocationAddress(...)");
        Log.d("LocationUtil", "getNormalLocationAddress: address is ".concat(str), new Object[0]);
        return str;
    }

    public static String d(int i10, boolean z4) {
        ArrayList<String> arrayListB = g.c.f3288a.b(z4);
        String str = "";
        if (arrayListB != null && !arrayListB.isEmpty()) {
            if (i10 < 0 || i10 >= arrayListB.size()) {
                str = (String) H2.f(1, arrayListB);
            } else {
                int i11 = i10 - 1;
                while (true) {
                    if (i11 < 0 || i11 >= arrayListB.size()) {
                        break;
                    }
                    String str2 = arrayListB.get(i11);
                    if (!TextUtils.isEmpty(str2)) {
                        str = str2;
                        break;
                    }
                    i11--;
                }
            }
        }
        l.e(str, "getLocationTextV2(...)");
        return str;
    }

    public static boolean e(Context context) {
        l.f(context, "context");
        return N3.d.c() && q3.b.h(context) && o.Y();
    }

    public static void f(String locationLatlng, String str, boolean z4) {
        I i10;
        I i11;
        l.f(locationLatlng, "locationLatlng");
        Log.d("LocationUtil", "saveLocationDataToUserConfig->isAllowShowLocation->" + z4, new Object[0]);
        if (z4) {
            com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
            if (bVarA != null && (i11 = bVarA.f18248f) != null) {
                i11.s(locationLatlng, "location_data_latlng");
                i11.s(str, "location_data_address");
            }
            Log.d("LocationUtil", N.g("saveLocationDataToUserConfig->locationLatlng->", locationLatlng, ", locationAddress->", str), new Object[0]);
            return;
        }
        com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
        if (bVarA2 != null && (i10 = bVarA2.f18248f) != null) {
            i10.s("", "location_data_latlng");
            i10.s("", "location_data_address");
        }
        Log.d("LocationUtil", "saveLocationDataToUserConfig->locationLatlng and locationAddress is empty!", new Object[0]);
    }
}
