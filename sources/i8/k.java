package i8;

import android.util.Log;
import f8.C2347b;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f22718c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22719a = "XiaomiInfo";
    public HashMap b = new HashMap();

    static {
        HashMap map = new HashMap();
        for (C2347b.e eVar : C2347b.f22075c0) {
            map.put(eVar.b, Integer.toHexString(eVar.f22121a));
        }
        f22718c = map;
    }

    public k(String str) throws JSONException {
        if (C2347b.f22091z) {
            Log.d("ExifInterface", "XiaomiInfo create by json ");
        }
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            String string = obj instanceof JSONObject ? obj.toString() : obj instanceof String ? (String) obj : "";
            if (C2347b.f22091z) {
                Log.d(this.f22719a, "XiaomiInfo " + next + " " + string);
            }
            if (!string.isEmpty()) {
                this.b.put(next, string);
            }
        }
    }

    public final void a(C2347b c2347b) {
        boolean z4 = C2347b.f22091z;
        String str = this.f22719a;
        if (z4) {
            Log.d(str, "XiaomiInfo create by ExifInterface");
        }
        String strValueOf = String.valueOf(C2347b.f22075c0.length);
        HashMap map = this.b;
        map.put("version", strValueOf);
        int i10 = 0;
        while (true) {
            C2347b.e[] eVarArr = C2347b.f22075c0;
            if (i10 >= eVarArr.length) {
                return;
            }
            C2347b.e eVar = eVarArr[i10];
            String hexString = Integer.toHexString(eVar.f22121a);
            String str2 = eVar.b;
            String strE = c2347b.e(str2);
            if (C2347b.f22091z) {
                Log.d(str, "create XiaomiInfo Exif " + i10 + " " + str2 + " " + hexString + " " + strE);
            }
            if (strE != null && !strE.isEmpty()) {
                map.put(hexString, strE);
            }
            i10++;
        }
    }

    public final String toString() {
        return "XiaomiInfo{map=" + this.b + '}';
    }
}
