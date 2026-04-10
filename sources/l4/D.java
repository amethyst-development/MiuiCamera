package l4;

import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import l0.C2862b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile D f23466c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23467a;
    public int b;

    public static D b() {
        if (f23466c == null) {
            synchronized (D.class) {
                try {
                    if (f23466c == null) {
                        f23466c = new D();
                    }
                } finally {
                }
            }
        }
        return f23466c;
    }

    public final void a(String str, boolean z4, boolean z7) {
        if (MIVISDKConfig.getInstance().isMiuiCamera()) {
            Log.d("ThumbnailClearExecutor", "clearAllDepartedTask >> " + DumpTrace.getCallers(3) + "enableDSACPersistence:" + MIVISDKConfig.getInstance().isEnableUfsform(), new Object[0]);
            ArrayList arrayListB = C2862b.b().B(Global.getApplicationId(), this.b, r9.d.b(), MIVISDKConfig.getInstance().isEnableUfsform(), str, MIVISDKConfig.getInstance().isSupportInfinityQuickSnapshot(), z4, z7);
            if (arrayListB != null) {
                for (int i10 = 0; i10 < arrayListB.size(); i10++) {
                    try {
                        JSONObject jSONObject = new JSONObject((String) arrayListB.get(i10));
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_camera_exception";
                        Ib.g gVar = new Ib.g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        iVar.c(jSONObject.get("type"), "attr_reason_owner");
                        iVar.c(jSONObject.get(com.xiaomi.onetrack.h.b.a.f20279g), "attr_error_msg");
                        iVar.c("small_picture_case", "attr_feature_name");
                        iVar.d();
                    } catch (Exception unused) {
                        Log.w("ThumbnailClearExecutor", "clearAllDepartedTask: Exception when trackSmallPicture", new Object[0]);
                    }
                }
            }
            Log.d("ThumbnailClearExecutor", "clearAllDepartedTask <<", new Object[0]);
        }
    }
}
