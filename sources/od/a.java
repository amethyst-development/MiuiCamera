package od;

import Cc.b;
import Gd.d;
import be.C1370a;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import jd.C2817b;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final a b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f27216a = d.f3091h;

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2817b());
        try {
            String strA = C1370a.a(str);
            if (strA != null) {
                JSONArray jSONArray = new JSONArray(strA);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    C2817b c2817b = new C2817b();
                    jSONArray.optJSONObject(i10).optString("name");
                    c2817b.f23071a = jSONArray.optJSONObject(i10).optString("bundle");
                    arrayList.add(c2817b);
                }
            }
        } catch (JSONException e) {
            Log.e("DriveSourceRepo", "getBackgroundList: " + e.getMessage(), new Object[0]);
        }
        return arrayList;
    }

    public final ArrayList b() {
        ArrayList arrayListI;
        d dVar = this.f27216a;
        ReentrantLock reentrantLock = dVar.e;
        reentrantLock.lock();
        try {
            if (dVar.f3095f.get()) {
                arrayListI = dVar.f3094c.i();
            } else {
                b.b(4, "FUDataCenter", "getModelListToPath Uninitialized");
                reentrantLock.unlock();
                arrayListI = null;
            }
            return new ArrayList(arrayListI);
        } finally {
            reentrantLock.unlock();
        }
    }
}
