package Tc;

import A.W;
import Xb.C1113c;
import com.android.camera.resource.BaseResourceItem;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8542a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f8542a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) throws JSONException, IOException {
        switch (this.f8542a) {
            case 0:
                BaseResourceItem baseResourceItem = (BaseResourceItem) obj;
                l lVar = (l) this.b;
                lVar.getClass();
                AvatarItem avatarItem = (AvatarItem) baseResourceItem;
                avatarItem.f19361m = true;
                String strH = W.h(new StringBuilder(), lVar.f8560n, "human.json");
                File file = new File(strH);
                if (!file.exists()) {
                    C1113c.f(lVar.f8551c, "human.json", lVar.f8560n);
                    com.android.camera.data.data.s.g(0L);
                }
                JSONObject jSONObject = new JSONObject(Xb.t.l(file));
                String string = jSONObject.getString("config_version");
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (jSONArray.optJSONObject(i10).getString(TtmlNode.ATTR_ID).equals(avatarItem.f15870id)) {
                        jSONArray.optJSONObject(i10).put("downloadState", true);
                    }
                }
                File file2 = new File(W.h(new StringBuilder(), avatarItem.baseArchivesFolder, "controller_config.bundle"));
                File file3 = new File(W.h(new StringBuilder(), avatarItem.baseArchivesFolder, "controller_config_for_icon_scene.bundle"));
                if (file2.exists() && file3.exists() && avatarItem.f19357i.compareTo(string) > 0) {
                    jSONObject.put("config_version", avatarItem.f19357i);
                    StringBuilder sb2 = new StringBuilder();
                    String str = t.f8589c;
                    Xb.t.a(file2, new File(W.h(sb2, str, "others/controller_config.bundle")), false);
                    Xb.t.a(file3, new File(androidx.concurrent.futures.a.g(str, "others/controller_config_for_icon_scene.bundle")), false);
                    Yc.b bVarA = Yc.b.a();
                    if (bVarA != null) {
                        bVarA.Mf();
                    }
                }
                FileOutputStream fileOutputStream = new FileOutputStream(strH);
                try {
                    fileOutputStream.write(jSONObject.toString().getBytes());
                    fileOutputStream.close();
                    return baseResourceItem;
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                        break;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            default:
                lf.l mapper = (lf.l) this.b;
                kotlin.jvm.internal.l.f(mapper, "$mapper");
                return (ObservableSource) mapper.invoke(obj);
        }
    }
}
