package A;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: A.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0638v2 {
    public static void a(int i10, String str, String str2) {
        Log.d("CameraAgent", C0644w3.i("callBack ", i10), new Object[0]);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i10);
            String string = jSONObject.toString();
            Bundle bundle = new Bundle();
            bundle.putInt("target_code", i10);
            bundle.putString("target_response_id", str);
            bundle.putString("client_request_id", str);
            bundle.putString("target_out", string);
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0633u2(0, str2, bundle));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static final boolean b(String str) {
        Log.d("CameraAgent", N2.g("caller: ", str), new Object[0]);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "com.miui.camera.test.agent":
            case "com.phonetest.application.test":
            case "com.android.nfc":
            case "com.xiaomi.camauto.test":
            case "com.xiaomi.camauto":
            case "root":
            case "com.xiaomi.aicr":
            case "com.phonetest.application":
            case "com.android.shell":
            case "com.xiaomi.mihomemanager":
            case "com.miui.home":
                break;
            default:
                Log.e("CameraAgent", "illegal caller", new Object[0]);
                break;
        }
        return false;
    }

    public static boolean c(@NonNull Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("foreground_input");
        if (!"hyperos.action.AIACTION_ACTIVITY".equals(intent.getAction()) && !"android.nfc.action.NDEF_DISCOVERED".equals(intent.getAction()) && bundleExtra == null) {
            return false;
        }
        Log.d("CameraAgent", "agent intent detected", new Object[0]);
        return true;
    }
}
