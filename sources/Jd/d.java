package Jd;

import A.X;
import A3.H2;
import Xb.C1113c;
import Xb.t;
import ae.C1181a;
import android.text.TextUtils;
import be.C1370a;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.AvatarBean;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import hf.C2712j;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static ArrayList a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            AvatarBean.FUDataBean fUDataBean = new AvatarBean.FUDataBean();
            if (jSONObjectOptJSONObject.has("name")) {
                fUDataBean.setName(jSONObjectOptJSONObject.optString("name"));
            }
            if (jSONObjectOptJSONObject.has(TtmlNode.ATTR_ID)) {
                fUDataBean.f15870id = jSONObjectOptJSONObject.optString(TtmlNode.ATTR_ID);
            }
            if (jSONObjectOptJSONObject.has("isPrefab")) {
                fUDataBean.setPrefab(jSONObjectOptJSONObject.optBoolean("isPrefab"));
            }
            if (jSONObjectOptJSONObject.has("downloadState")) {
                fUDataBean.setDownloadState(jSONObjectOptJSONObject.optBoolean("downloadState"));
            }
            if (jSONObjectOptJSONObject.has("uuId")) {
                fUDataBean.setUuId(jSONObjectOptJSONObject.optString("uuId"));
            }
            if (TextUtils.isEmpty(fUDataBean.getUuId())) {
                fUDataBean.setUuId(fUDataBean.f15870id + "-" + UUID.randomUUID().toString());
            }
            arrayList.add(fUDataBean);
        }
        return arrayList;
    }

    public static String b(AvatarItem avatarItem, String str) throws JSONException {
        String strB = C1370a.b(str);
        if (strB == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject(strB);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            Cc.b.b(4, "AvatarListJsonParse", "removeAvatar avatarListJsonPath isEmpty");
            return "avatarListJsonPath isEmpty";
        }
        int iIndexOf = Gd.d.f3091h.g().indexOf(avatarItem);
        if (iIndexOf == -1) {
            return "list not contain";
        }
        C2712j.I(new File(avatarItem.f19359k.replace("avatarIcon.png", "")));
        jSONArrayOptJSONArray.remove(iIndexOf);
        t.o(new File(str), jSONObject.toString());
        Cc.b.b(1, "AvatarListJsonParse", "removeAvatar success:");
        return "";
    }

    public static void c(AvatarItem avatarItem, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "AvatarListJsonParse", "readJsonToJsonArray jsonPath isEmpty");
            return;
        }
        String strK = C1113c.k(C1181a.b(), str);
        if (TextUtils.isEmpty(strK) && H2.l(str)) {
            try {
                strK = t.l(new File(str));
            } catch (IOException e) {
                Log.e("AvatarListJsonParse", X.h(e, new StringBuilder("writeAvatarItemToFile: ")), new Object[0]);
            }
        }
        JSONObject jSONObject = new JSONObject(strK);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        for (int length = jSONArrayOptJSONArray.length() - 1; length >= 2; length--) {
            jSONArrayOptJSONArray.put(length + 1, jSONArrayOptJSONArray.get(length));
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(TtmlNode.ATTR_ID, avatarItem.f15870id);
        jSONObject2.put("uuId", avatarItem.b);
        jSONObject2.put("downloadState", true);
        jSONArrayOptJSONArray.put(2, jSONObject2);
        t.o(new File(str), jSONObject.toString());
    }
}
