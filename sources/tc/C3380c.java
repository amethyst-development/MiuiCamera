package tc;

import com.android.camera.log.Log;
import com.xiaomi.onetrack.api.al;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* JADX INFO: renamed from: tc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3380c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedBlockingQueue f28537a;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C3380c(LinkedBlockingQueue linkedBlockingQueue) {
        this.f28537a = linkedBlockingQueue;
    }

    public final void a(Exception exc) {
        try {
            Log.e("AuditUtils", "onLinePicHF onFailure failed\n", exc);
            this.f28537a.put(new C3379b(-3, ""));
        } catch (InterruptedException e) {
            Log.e("AuditUtils", "onLinePicHF onFailure failed..", e);
        }
    }

    public final void b(String str) throws InterruptedException {
        LinkedBlockingQueue linkedBlockingQueue = this.f28537a;
        try {
            Log.i("AuditUtils", "onLinePicHF onResponse:" + str, new Object[0]);
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(al.f19774N);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            int iOptInt = jSONObjectOptJSONObject.optInt("resultCode");
            String strOptString2 = jSONObjectOptJSONObject.optString("reviewId");
            if ("ok".equals(strOptString) && iOptInt == 1) {
                Log.d("AuditUtils", "onLinePicHF onResponse OK, reviewId:" + strOptString2, new Object[0]);
                linkedBlockingQueue.put(new C3379b(1, strOptString2));
            } else if (iOptInt == -3 || str.contains("\"service error\"") || str.contains("\"服务异常\"")) {
                Log.w("AuditUtils", "onLinePicHF service error, reviewId:" + strOptString2, new Object[0]);
                linkedBlockingQueue.put(new C3379b(-1, strOptString2));
            } else {
                Log.w("AuditUtils", "onLinePicHF onResponse banned, reviewId:" + strOptString2, new Object[0]);
                linkedBlockingQueue.put(new C3379b(-2, strOptString2));
            }
        } catch (Exception e) {
            Log.e("AuditUtils", "onLinePicHF onResponse unknown error :", e);
            linkedBlockingQueue.put(new C3379b(-4, ""));
        }
    }
}
