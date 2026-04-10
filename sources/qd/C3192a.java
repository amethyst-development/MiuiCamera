package qd;

import A.B2;
import A.C0555e3;
import A.N;
import A.O;
import A.W;
import A.X;
import Cc.b;
import Hg.g;
import Jg.i;
import Xb.C1113c;
import Xb.t;
import ae.C1181a;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.mimoji.common.bean.AvatarBean;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pd.C3155a;
import w7.C3593b;

/* JADX INFO: renamed from: qd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3192a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f27721a;

    public C3192a() {
        HashMap map = new HashMap();
        this.f27721a = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(".gitignore");
        arrayList.add(".gitlab-ci.yml");
        arrayList.add("cloth_config.json");
        arrayList.add("configPath.json");
        arrayList.add("copy_and_delete.py");
        arrayList.add("hair.json");
        arrayList.add("hair_order.json");
        arrayList.add("mengpai_cloth_config.json");
        arrayList.add("order.json");
        arrayList.add("sourceConfig.json");
        arrayList.add("xiaoai_cloth_config.json");
        map.put("graphics", new C3155a());
        map.put("model", new C3155a());
        map.put("sta_kit", new C3155a());
        map.put("pta", new C3155a(arrayList));
        map.put("avatar", new C3155a(arrayList));
        map.put("human.json", new C3155a(arrayList));
    }

    public static String a(String str, String str2) {
        String str3 = File.separator;
        return str.endsWith(str3) ? androidx.concurrent.futures.a.g(str, str2) : B2.g(str, str3, str2);
    }

    public static void b(String str, String str2, ArrayList arrayList) {
        try {
            String[] list = C1181a.b().getAssets().list(str);
            b.b(0, "SourceManager", "srcDir:" + str + " dstDir:" + str2);
            if (list.length == 0) {
                C1113c.e(C1181a.b(), str, i.f4109a + "human.json");
                return;
            }
            for (String str3 : list) {
                if (g.u(arrayList) || !arrayList.contains(str3)) {
                    String strA = a(str, str3);
                    String strA2 = a(str2, strA);
                    String[] list2 = C1181a.b().getAssets().list(strA);
                    if (list2 == null || list2.length == 0) {
                        b.b(0, "SourceManager", "subDir:" + strA + " dstPath:" + strA2);
                        C1113c.e(C1181a.b(), strA, strA2);
                    } else {
                        b(strA, str2, arrayList);
                    }
                }
            }
        } catch (IOException e) {
            b.b(4, "SourceManager", e.getMessage());
        }
    }

    public static void d(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            String strU = i.u(strOptString);
            if (!TextUtils.isEmpty(strU)) {
                String str = File.separator;
                String strSubstring = strU.substring(strU.lastIndexOf(str));
                if (next.equals("icon") && strOptString.startsWith("fu_avatar://")) {
                    strU = strU.replace(strU.substring(strU.lastIndexOf(str) + 1), strSubstring.contains(TtmlNode.TAG_BODY) ? "avatarIcon.png" : "avatar.png");
                }
                File parentFile = new File(strU).getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                C1113c.e(Global.getApplication(), "ww" + strSubstring, strU);
            }
        }
    }

    public final void c() {
        for (Map.Entry entry : this.f27721a.entrySet()) {
            String str = (String) entry.getKey();
            if ("human.json".equals(str)) {
                File file = new File(W.h(new StringBuilder(), i.f4109a, "human.json"));
                try {
                } catch (IOException e) {
                    Log.e("SourceManager", X.h(e, N.i("copySource: copy ", str, " failed! ")), new Object[0]);
                }
                if (file.exists() && C0555e3.a(t.l(file))) {
                    if (((AvatarBean) C0555e3.b(AvatarBean.class, t.l(file))).listVersion.compareTo(((AvatarBean) C0555e3.b(AvatarBean.class, C1113c.k(Global.getApplication(), "human.json"))).listVersion) >= 0) {
                    }
                }
            }
            b(str, Tc.t.f8590f, ((C3155a) entry.getValue()).f27478a);
            if (TextUtils.equals(str, "pta")) {
                Log.d("SourceManager", O.b("config modified: ", new File(i.A(i.n())).setLastModified(0L)), new Object[0]);
            }
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.i1()) {
            try {
                String strK = C1113c.k(C1181a.b(), "pta/customize_ww.json");
                if (TextUtils.isEmpty(strK)) {
                    b.b(4, "SourceManager", "readJsonToJsonArray jsonStr isEmpty");
                    return;
                }
                JSONArray jSONArray = new JSONArray(strK);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    d(jSONArray.optJSONObject(i10));
                }
            } catch (JSONException e2) {
                Log.e("SourceManager", "JSONException: " + e2, new Object[0]);
            }
        }
    }
}
