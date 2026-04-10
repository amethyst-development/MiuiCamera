package Nd;

import A.C0555e3;
import A.N2;
import A.W;
import A.X;
import A3.H2;
import E2.w;
import Hg.g;
import Jd.c;
import Jd.d;
import Jg.i;
import Kd.e;
import Kd.f;
import P9.B;
import Xb.C1113c;
import Xb.t;
import ad.C1179a;
import ae.C1181a;
import android.text.TextUtils;
import be.C1370a;
import com.android.camera.log.Log;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.entity.FULogicNodeEnum;
import com.faceunity.core.entity.FUVisibleBundleData;
import com.xiaomi.mimoji.common.bean.AvatarBean;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.apache.xmlbeans.XmlErrorCodes;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5794a;
    public final Ec.a b = new Ec.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ld.a f5795c = new Ld.a();
    public final B d = new B(3);
    public final d e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f5796f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Jd.a f5797g = new Jd.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Jd.b f5798h = new Jd.b();

    public a(b bVar) {
        this.f5794a = bVar;
    }

    public final AvatarItem a(e eVar) {
        String str = new SimpleDateFormat("MMdd_HHmmss").format(new Date());
        String str2 = Id.a.f3748c + str + File.separator;
        String strG = androidx.concurrent.futures.a.g(str2, "avatarIcon.png");
        String strG2 = androidx.concurrent.futures.a.g(str2, "avatar.png");
        String strG3 = androidx.concurrent.futures.a.g(str2, "avatar.json");
        int i10 = eVar.b;
        AvatarItem avatarItem = new AvatarItem();
        avatarItem.b = null;
        avatarItem.f19353c = i10;
        avatarItem.d = strG3;
        avatarItem.e = false;
        avatarItem.f19355g = strG2;
        avatarItem.f19358j = "";
        avatarItem.f19359k = strG;
        avatarItem.f19360l = false;
        avatarItem.f15870id = str;
        avatarItem.f19361m = true;
        o(eVar, strG3);
        return avatarItem;
    }

    public final void b(e eVar) {
        String str = (String) this.f5794a.f5802g.get("config/create_config.json");
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUDataBusiness", "buildGenerateAvatarModel createJson isEmpty");
            return;
        }
        this.f5796f.getClass();
        Cc.b.b(0, "AvatarJsonParse", "parseAvatarJson avatarJsonPath:" + str);
        try {
            JSONObject jSONObjectC = C1370a.c(str);
            if (jSONObjectC != null) {
                c.d(jSONObjectC, false, eVar);
            }
        } catch (JSONException e) {
            Cc.b.b(4, "AvatarJsonParse", "parseAvatarJson JSONException:" + e.getMessage());
        }
    }

    public final void c() {
        b bVar = this.f5794a;
        if (g.u(bVar.f5808m)) {
            Cc.b.b(4, "FUDataBusiness", "copyBuiltInSource mAvatarModels isEmpty");
            return;
        }
        Cc.b.b(0, "FUDataBusiness", "copyBuiltInSource starts");
        for (int i10 = 0; i10 < bVar.f5808m.size(); i10++) {
            AvatarItem avatarItem = bVar.f5808m.get(i10);
            if (avatarItem.e) {
                String str = i.f4109a + avatarItem.f15870id + File.separator;
                if (!new File(androidx.concurrent.futures.a.g(str, "avatar.json")).exists()) {
                    Cc.b.b(1, "FUDataBusiness", "copyBuiltInSource copyDir:" + avatarItem.f15870id);
                    String str2 = avatarItem.f15870id;
                    String str3 = avatarItem.b;
                    int i11 = avatarItem.f19353c;
                    String strG = androidx.concurrent.futures.a.g(str, "avatar.json");
                    String strG2 = androidx.concurrent.futures.a.g(str, "avatarIcon.png");
                    String strG3 = androidx.concurrent.futures.a.g(str, "avatar.png");
                    boolean z4 = avatarItem.e;
                    AvatarItem avatarItem2 = new AvatarItem();
                    avatarItem2.b = str3;
                    avatarItem2.f19353c = i11;
                    avatarItem2.d = strG;
                    avatarItem2.e = z4;
                    avatarItem2.f19355g = strG3;
                    avatarItem2.f19358j = "";
                    avatarItem2.f19359k = strG2;
                    avatarItem2.f19360l = false;
                    avatarItem2.f15870id = str2;
                    avatarItem2.f19361m = true;
                    try {
                        t.a(new File(avatarItem.f19359k), new File(avatarItem2.f19359k), false);
                        t.a(new File(avatarItem.f19355g), new File(avatarItem2.f19355g), false);
                        t.a(new File(avatarItem.d), new File(avatarItem2.d), false);
                        bVar.f5808m.remove(i10);
                        bVar.f5808m.add(i10, avatarItem2);
                    } catch (IOException e) {
                        Cc.b.b(3, "FUDataBusiness", "copyBuiltInSource " + e.getMessage());
                    }
                }
            }
        }
        Cc.b.b(1, "FUDataBusiness", "copyBuiltInSource finishes");
    }

    public final int d(String str) {
        Cc.b.b(0, "FUDataBusiness", "getAge agePath:" + str);
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUDataBusiness", "getAge agePath isEmpty");
            return -1;
        }
        String strReplace = new File(str).getName().replace(".bundle", "");
        Cc.b.b(0, "FUDataBusiness", "getAge ageKey:" + strReplace);
        b bVar = this.f5794a;
        if (!bVar.f5805j.containsKey(strReplace)) {
            Cc.b.b(4, "FUDataBusiness", "getAge  agePath " + str + "  not find");
            return -1;
        }
        Integer num = bVar.f5805j.get(strReplace);
        if (num != null) {
            int iIntValue = num.intValue();
            Cc.b.b(1, "FUDataBusiness", "getAge age:" + iIntValue);
            return iIntValue;
        }
        Cc.b.b(4, "FUDataBusiness", "getAge  ageInteger isEmpty " + str + "  not find");
        return -1;
    }

    public final Kd.a e(Avatar avatar) {
        int iD;
        if (avatar == null) {
            Cc.b.b(4, "FUDataBusiness", "getAgeByAvatar avatar isEmpty");
        } else {
            FUBundleData component = avatar.getComponent("age");
            if (component != null) {
                iD = d(component.getPath());
                return this.f5794a.f5810o.get(Integer.valueOf(iD));
            }
            Cc.b.b(4, "FUDataBusiness", "getAgeByAvatar ageBundle isEmpty");
        }
        iD = -1;
        return this.f5794a.f5810o.get(Integer.valueOf(iD));
    }

    public final Avatar f(int i10) {
        Cc.b.b(0, "FUDataBusiness", "getAvatar starts index:" + i10);
        b bVar = this.f5794a;
        boolean zIsEmpty = bVar.f5809n.isEmpty();
        boolean zContainsKey = bVar.f5809n.containsKey(Integer.valueOf(i10));
        if (!zIsEmpty && zContainsKey) {
            Cc.b.b(1, "FUDataBusiness", "getAvatar finishes index:" + i10 + " in RAM");
            Avatar avatar = bVar.f5809n.get(Integer.valueOf(i10));
            Objects.requireNonNull(avatar);
            return avatar.clone();
        }
        if (g.t(i10, bVar.f5808m)) {
            Cc.b.b(4, "FUDataBusiness", "getAvatar isIllegalIndex index:" + i10);
            return null;
        }
        Avatar avatarG = g(bVar.f5808m.get(i10));
        if (avatarG != null) {
            bVar.f5809n.put(Integer.valueOf(i10), avatarG);
            Cc.b.b(1, "FUDataBusiness", "getAvatar finishes index:" + i10);
            return avatarG.clone();
        }
        Cc.b.b(4, "FUDataBusiness", "getAvatar index:" + i10 + " avatar isEmpty");
        return null;
    }

    public final Avatar g(AvatarItem avatarItem) {
        Avatar avatar;
        Cc.b.b(0, "FUDataBusiness", "getAvatarByAvatarItem starts");
        e eVar = new e();
        eVar.f4373a = avatarItem.f15870id;
        String str = avatarItem.d;
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUDataBusiness", "parseAvatar  isEmpty");
            avatar = null;
        } else {
            avatar = new Avatar();
            this.f5796f.getClass();
            Cc.b.b(0, "AvatarJsonParse", "parseAvatarJsonToAvatar avatarJsonPath:" + str);
            try {
                JSONObject jSONObjectC = C1370a.c(str);
                if (jSONObjectC != null) {
                    c.d(jSONObjectC, true, eVar);
                    c.b(avatar, (ArrayList) eVar.f4374c);
                    c.a(avatar, (HashMap) eVar.d);
                }
            } catch (JSONException e) {
                Cc.b.b(4, "AvatarJsonParse", "parseAvatarJsonToAvatar JSONException:" + e.getMessage());
            }
        }
        if (avatar == null) {
            Cc.b.b(4, "FUDataBusiness", "getAvatarByAvatarItem avatar isEmpty");
            return null;
        }
        avatarItem.f19353c = eVar.b;
        Cc.b.b(1, "FUDataBusiness", "getAvatarByAvatarItem finishes");
        Gd.d dVar = Gd.d.f3091h;
        String strI = dVar.i("animLogic_xiaoai.json");
        String strI2 = dVar.i("animGraph_xiaoai.json");
        if (!TextUtils.isEmpty(strI) && !TextUtils.isEmpty(strI2)) {
            avatar.animationGraph.setAnimationGraphAndLogic(strI2, strI);
        }
        return avatar.clone();
    }

    public final ArrayList<AvatarItem> h() {
        Cc.b.b(0, "FUDataBusiness", "getAvatarModels starts");
        b bVar = this.f5794a;
        if (g.u(bVar.f5808m)) {
            Cc.b.b(4, "FUDataBusiness", "getAvatarModels mAvatarModels isEmpty");
            return bVar.f5808m;
        }
        ArrayList<AvatarItem> arrayList = new ArrayList<>(bVar.f5808m);
        Cc.b.b(1, "FUDataBusiness", "getAvatarModels finishes mFUDataManager.mAvatarModels.size:" + bVar.f5808m.size());
        return arrayList;
    }

    public final ArrayList i() {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        this.e.getClass();
        Cc.b.b(0, "AvatarListJsonParse", "parseListJson parseListJson:avatar/avatar_animoji_list.json");
        try {
            String strB = C1370a.b("avatar/avatar_animoji_list.json");
            if (strB != null && (jSONArrayOptJSONArray = new JSONObject(strB).optJSONArray("data")) != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayListA = d.a(jSONArrayOptJSONArray);
                String str = Tc.t.f8590f + "avatar/avatar_animoji_list.json".replace(new File("avatar/avatar_animoji_list.json").getName(), "");
                for (int i10 = 0; i10 < arrayListA.size(); i10++) {
                    AvatarBean.FUDataBean fUDataBean = (AvatarBean.FUDataBean) arrayListA.get(i10);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(fUDataBean.f15870id);
                    String str2 = File.separator;
                    sb2.append(str2);
                    String string = sb2.toString();
                    String str3 = "close_state".equals(fUDataBean.f15870id) ? fUDataBean.f15870id : Id.a.f3747a + fUDataBean.f15870id + str2;
                    String uuId = fUDataBean.getUuId();
                    boolean zIsPrefab = fUDataBean.isPrefab();
                    String str4 = fUDataBean.f15870id;
                    AvatarItem avatarItem = new AvatarItem();
                    avatarItem.b = uuId;
                    avatarItem.f19353c = 0;
                    avatarItem.d = string + "avatar.json";
                    avatarItem.e = zIsPrefab;
                    avatarItem.f19355g = string + "avatar.png";
                    avatarItem.f19358j = str3;
                    avatarItem.f19359k = string + "avatarIcon.png";
                    avatarItem.f19360l = false;
                    avatarItem.f15870id = str4;
                    avatarItem.f19361m = true;
                    arrayList.add(avatarItem);
                }
            }
        } catch (JSONException e) {
            Cc.b.b(4, "AvatarListJsonParse", "parseListJson JSONException:" + e.getMessage());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        String str;
        int i10;
        String str2;
        String str3;
        a aVar;
        int i11;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8 = "FUDataBusiness";
        Cc.b.b(0, "FUDataBusiness", "init starts");
        b bVar = this.f5794a;
        String str9 = (String) bVar.f5802g.get("config/app_config.json");
        if (TextUtils.isEmpty(str9)) {
            Cc.b.b(4, "FUDataBusiness", "loadAppConfig appConfigPath isEmpty");
        } else {
            HashMap<String, Integer> map = bVar.f5805j;
            this.b.getClass();
            Cc.b.b(0, "AppConfigParse", "parseAppConfig appConfigPath:" + str9);
            try {
                JSONObject jSONObjectC = C1370a.c(str9);
                if (jSONObjectC != null) {
                    Iterator<String> itKeys = jSONObjectC.keys();
                    while (itKeys.hasNext()) {
                        JSONObject jSONObjectOptJSONObject = jSONObjectC.optJSONObject(itKeys.next());
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next = itKeys2.next();
                            map.put(next, Integer.valueOf(jSONObjectOptJSONObject.optInt(next)));
                        }
                    }
                }
            } catch (JSONException e) {
                Cc.b.b(4, "AppConfigParse", "parseAppConfig" + e.getMessage());
            }
        }
        String str10 = (String) bVar.f5802g.get("others/default_avatar.json");
        if (TextUtils.isEmpty(str10)) {
            Cc.b.b(4, "FUDataBusiness", "loadDefaultAvatar defaultAvatarPath isEmpty");
            str = "FUDataBusiness";
            i10 = 4;
        } else {
            HashMap<String, ArrayList<FUBundleData>> map2 = bVar.f5811p;
            HashMap<String, ArrayList<FUBundleData>> map3 = bVar.f5812q;
            HashMap<Integer, f> map4 = bVar.f5813r;
            HashMap<Integer, String> map5 = bVar.f5814s;
            this.f5798h.getClass();
            Cc.b.b(0, "AvatarDefaultParse", "parseAvatarJsonToAvatar avatarJsonPath:" + str10);
            try {
                JSONObject jSONObjectE = C1370a.e(str10);
                if (jSONObjectE != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectE.optJSONObject("avatar");
                    HashMap map6 = new HashMap();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("mappingTable");
                    if (jSONObjectOptJSONObject3 != null) {
                        Iterator<String> itKeys3 = jSONObjectOptJSONObject3.keys();
                        while (itKeys3.hasNext()) {
                            String next2 = itKeys3.next();
                            ArrayList arrayList = new ArrayList();
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(next2);
                            JSONObject jSONObject = jSONObjectOptJSONObject3;
                            int i12 = 0;
                            while (true) {
                                Objects.requireNonNull(jSONArrayOptJSONArray);
                                str = str8;
                                try {
                                    if (i12 < jSONArrayOptJSONArray.length()) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(i12));
                                        i12++;
                                        str8 = str;
                                    }
                                } catch (JSONException e2) {
                                    e = e2;
                                    i10 = 4;
                                    Cc.b.b(4, "AvatarDefaultParse", "parseAvatarJsonToAvatar JSONException:" + e.getMessage());
                                    str2 = (String) bVar.f5802g.get("config/color.json");
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    i11 = 4;
                                    str4 = (String) bVar.f5802g.get("config/editor_config.json");
                                    if (TextUtils.isEmpty(str4)) {
                                    }
                                    str5 = (String) bVar.f5802g.get("others/capture_config.json");
                                    if (TextUtils.isEmpty(str5)) {
                                    }
                                    k();
                                    Gd.d.f3091h.l();
                                    str6 = (String) bVar.f5802g.get("sources.json");
                                    String str11 = (String) bVar.f5802g.get("sources_child.json");
                                    if (TextUtils.isEmpty(str6)) {
                                    }
                                    str7 = (String) bVar.f5802g.get("animLogic_xiaoai.json");
                                    String str12 = (String) bVar.f5802g.get("animGraph_xiaoai.json");
                                    if (TextUtils.isEmpty(str7)) {
                                    }
                                    Cc.b.b(1, str3, "init finishes");
                                }
                            }
                            map6.put(next2, arrayList);
                            jSONObjectOptJSONObject3 = jSONObject;
                            str8 = str;
                        }
                    }
                    str = str8;
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("adult");
                    Objects.requireNonNull(jSONObjectOptJSONObject4);
                    Jd.b.a(Jd.b.b(jSONObjectOptJSONObject4), map2, map6);
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("child");
                    Objects.requireNonNull(jSONObjectOptJSONObject5);
                    Jd.b.a(Jd.b.b(jSONObjectOptJSONObject5), map3, map6);
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectE.optJSONObject("sceneConfig");
                    map4.put(0, Jd.b.c("adult", jSONObjectOptJSONObject6));
                    map4.put(1, Jd.b.c("child", jSONObjectOptJSONObject6));
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectE.optJSONObject("animation");
                    String strOptString = jSONObjectOptJSONObject7.optJSONObject("adult").optString("ID");
                    String strOptString2 = jSONObjectOptJSONObject7.optJSONObject("child").optString("ID");
                    map5.put(0, strOptString);
                    map5.put(1, strOptString2);
                } else {
                    str = "FUDataBusiness";
                }
                i10 = 4;
            } catch (JSONException e4) {
                e = e4;
                str = str8;
            }
        }
        str2 = (String) bVar.f5802g.get("config/color.json");
        if (TextUtils.isEmpty(str2)) {
            str3 = str;
            w wVar = new w();
            HashMap<String, List<Md.a>> map7 = bVar.f5804i;
            aVar = this;
            aVar.d.getClass();
            Cc.b.b(0, "ColorParse", "parseColor colorPath:" + str2);
            try {
                C1370a.d(str2, wVar);
                JSONObject jSONObject2 = (JSONObject) wVar.b;
                if (jSONObject2 != null) {
                    Iterator<String> itKeys4 = jSONObject2.keys();
                    while (itKeys4.hasNext()) {
                        String next3 = itKeys4.next();
                        map7.put(next3, B.h(next3, ((JSONObject) wVar.b).optJSONArray(next3)));
                    }
                }
            } catch (JSONException e7) {
                Cc.b.b(4, "ColorParse", "parseColor " + e7.getMessage());
            }
            if (TextUtils.isEmpty((String) wVar.f2127a)) {
                i11 = 4;
                Cc.b.b(4, str3, "loadColor jsonStr isEmpty");
                str4 = (String) bVar.f5802g.get("config/editor_config.json");
                if (TextUtils.isEmpty(str4)) {
                    Cc.b.b(i11, str3, "loadEdit editPath isEmpty");
                } else {
                    aVar.m(str4, "config/editor_config.json");
                }
                str5 = (String) bVar.f5802g.get("others/capture_config.json");
                if (TextUtils.isEmpty(str5)) {
                    Cc.b.b(4, str3, "loadRecordConfig capturePath isEmpty");
                } else {
                    aVar.m(str5, "others/capture_config.json");
                }
                k();
                Gd.d.f3091h.l();
                str6 = (String) bVar.f5802g.get("sources.json");
                String str112 = (String) bVar.f5802g.get("sources_child.json");
                if (TextUtils.isEmpty(str6) || TextUtils.isEmpty(str112)) {
                    Cc.b.b(4, str3, "loadAnimationJson animationPath or animationChildPath isEmpty");
                } else {
                    HashMap<Integer, Kd.a> map8 = bVar.f5810o;
                    aVar.l(str6, 0, map8);
                    aVar.l(str6, 1, map8);
                }
                str7 = (String) bVar.f5802g.get("animLogic_xiaoai.json");
                String str122 = (String) bVar.f5802g.get("animGraph_xiaoai.json");
                if (TextUtils.isEmpty(str7) || TextUtils.isEmpty(str122)) {
                    Cc.b.b(4, str3, "loadAnimationConfig animationLogicPath or animationGraphPath isEmpty");
                } else {
                    aVar.m(str7, "animLogic_xiaoai.json");
                    aVar.m(str122, "animGraph_xiaoai.json");
                }
                Cc.b.b(1, str3, "init finishes");
            }
            bVar.f5806k.put("config/color.json", (String) wVar.f2127a);
        } else {
            str3 = str;
            Cc.b.b(i10, str3, "loadColor colorPath isEmpty");
            aVar = this;
        }
        i11 = 4;
        str4 = (String) bVar.f5802g.get("config/editor_config.json");
        if (TextUtils.isEmpty(str4)) {
        }
        str5 = (String) bVar.f5802g.get("others/capture_config.json");
        if (TextUtils.isEmpty(str5)) {
        }
        k();
        Gd.d.f3091h.l();
        str6 = (String) bVar.f5802g.get("sources.json");
        String str1122 = (String) bVar.f5802g.get("sources_child.json");
        if (TextUtils.isEmpty(str6)) {
            Cc.b.b(4, str3, "loadAnimationJson animationPath or animationChildPath isEmpty");
        }
        str7 = (String) bVar.f5802g.get("animLogic_xiaoai.json");
        String str1222 = (String) bVar.f5802g.get("animGraph_xiaoai.json");
        if (TextUtils.isEmpty(str7)) {
            Cc.b.b(4, str3, "loadAnimationConfig animationLogicPath or animationGraphPath isEmpty");
        }
        Cc.b.b(1, str3, "init finishes");
    }

    public final void k() {
        b bVar = this.f5794a;
        String str = (String) bVar.f5802g.get(i.n());
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUDataBusiness", "loadColor configPath isEmpty");
            return;
        }
        w wVar = new w();
        HashMap<String, List<Md.b>> map = bVar.f5803h;
        this.f5795c.getClass();
        Cc.b.b(0, "ConfigParse", "parseConfig configPath:" + str);
        try {
            C1370a.d(str, wVar);
            JSONObject jSONObject = (JSONObject) wVar.b;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, Ld.a.b(next, ((JSONObject) wVar.b).optJSONArray(next)));
                }
            }
        } catch (JSONException e) {
            Cc.b.b(4, "ConfigParse", "parseConfig" + e.getMessage());
        }
        if (TextUtils.isEmpty((String) wVar.f2127a)) {
            Cc.b.b(4, "FUDataBusiness", "loadConfig jsonStr isEmpty");
        } else {
            bVar.f5806k.put(i.n(), (String) wVar.f2127a);
        }
    }

    public final void l(String str, int i10, HashMap map) {
        Cc.b.b(0, "FUDataBusiness", "parseAnimation animationPath:" + str + " age:" + i10);
        Kd.a aVar = new Kd.a();
        if (i10 != 0 && i10 != 1) {
            Cc.b.b(4, "FUDataBusiness", "parseAnimation age not find");
            return;
        }
        this.f5797g.getClass();
        Cc.b.b(0, "AvatarAnimationParse", "parseAvatarAnimation animationPath:" + str);
        HashMap map2 = aVar.f4365a;
        HashMap map3 = aVar.b;
        HashMap map4 = aVar.f4366c;
        try {
            JSONObject jSONObjectC = C1370a.c(str);
            if (jSONObjectC != null) {
                if (jSONObjectC.has("animations")) {
                    JSONArray jSONArrayOptJSONArray = jSONObjectC.optJSONArray("animations");
                    Objects.requireNonNull(jSONArrayOptJSONArray);
                    ArrayList<Kd.b> arrayListE = Jd.a.e(FULogicNodeEnum.DEFAULT.getNodeName(), jSONArrayOptJSONArray);
                    if (!g.u(arrayListE)) {
                        for (Kd.b bVar : arrayListE) {
                            map2.put(bVar.f4367a, bVar);
                        }
                    }
                }
                if (jSONObjectC.has("emotions")) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectC.optJSONArray("emotions");
                    Objects.requireNonNull(jSONArrayOptJSONArray2);
                    ArrayList<Kd.d> arrayListF = Jd.a.f(jSONArrayOptJSONArray2);
                    if (!g.u(arrayListF)) {
                        for (Kd.d dVar : arrayListF) {
                            map3.put(dVar.f4372a, dVar);
                        }
                    }
                }
                if (jSONObjectC.has("animation_state")) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectC.optJSONObject("animation_state");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("idle");
                    Objects.requireNonNull(jSONObjectOptJSONObject2);
                    Jd.a.g(jSONObjectOptJSONObject2, FULogicNodeEnum.IDLE.getNodeName(), map2);
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("talk");
                    Objects.requireNonNull(jSONObjectOptJSONObject3);
                    Jd.a.g(jSONObjectOptJSONObject3, FULogicNodeEnum.TALK.getNodeName(), map2);
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("listen");
                    Objects.requireNonNull(jSONObjectOptJSONObject4);
                    Jd.a.g(jSONObjectOptJSONObject4, FULogicNodeEnum.LISTEN.getNodeName(), map2);
                    ArrayList arrayListG = Jd.a.g(jSONObjectOptJSONObject.optJSONObject("talk_idle"), FULogicNodeEnum.DEFAULT.getNodeName(), map2);
                    if (!g.u(arrayListG)) {
                    }
                }
                if (jSONObjectC.has("scene_state")) {
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectC.optJSONObject("scene_state");
                    if (jSONObjectOptJSONObject5.has("main")) {
                        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("main");
                        Objects.requireNonNull(jSONObjectOptJSONObject6);
                        map4.put("main", Jd.a.d(jSONObjectOptJSONObject6));
                    }
                    if (jSONObjectOptJSONObject5.has(XmlErrorCodes.LIST)) {
                        JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject5.optJSONObject(XmlErrorCodes.LIST);
                        Objects.requireNonNull(jSONObjectOptJSONObject7);
                        map4.put(XmlErrorCodes.LIST, Jd.a.d(jSONObjectOptJSONObject7));
                    }
                }
            }
        } catch (JSONException e) {
            Cc.b.b(4, "AvatarAnimationParse", "parseAvatarAnimation " + e.getMessage());
        }
        map.put(Integer.valueOf(i10), aVar);
    }

    public final void m(String str, String str2) {
        String str3 = null;
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "JsonUtils", "readJsonToJsonObject jsonModel jsonPath isEmpty");
        } else {
            String strK = C1113c.k(C1181a.b(), str);
            if (TextUtils.isEmpty(strK) && H2.l(str)) {
                try {
                    strK = t.l(new File(str));
                } catch (IOException e) {
                    Log.e("JsonUtils", X.h(e, new StringBuilder("readJsonFile: ")), new Object[0]);
                }
            }
            if (TextUtils.isEmpty(strK)) {
                Cc.b.b(4, "JsonUtils", "readJsonToJsonObject jsonModel jsonStr isEmpty");
            } else {
                str3 = strK;
            }
        }
        if (TextUtils.isEmpty(str3)) {
            Cc.b.b(4, "FUDataBusiness", N2.h("readAndSaveJsonStr jsonPath:", str, " key:", str2, " jsonStr isEmpty"));
        } else {
            this.f5794a.f5806k.put(str2, str3);
        }
    }

    public final String n(int i10) {
        b bVar = this.f5794a;
        if (g.t(i10, bVar.f5808m)) {
            Cc.b.b(4, "FUDataBusiness", "removeAvatar isIllegalIndex index:" + i10);
            return "isIllegalIndex";
        }
        AvatarItem avatarItem = bVar.f5808m.get(i10);
        if (avatarItem.e) {
            Cc.b.b(3, "FUDataBusiness", "removeAvatar IsBuiltin index:" + i10);
            return "IsBuiltin";
        }
        try {
            d dVar = this.e;
            String str = (String) bVar.f5802g.get("avatar");
            dVar.getClass();
            String strB = d.b(avatarItem, str);
            if (TextUtils.isEmpty(strB)) {
                bVar.f5809n.clear();
                bVar.f5808m.remove(i10);
            }
            Cc.b.b(1, "FUDataBusiness", "removeAvatar index:" + i10 + " msg:" + strB);
            return strB;
        } catch (JSONException e) {
            Cc.b.b(3, "FUDataBusiness", "removeAvatar avatarListJsonPath isEmpty index:" + i10 + e.getMessage());
            return "avatarListJsonPath isEmpty";
        }
    }

    public final boolean o(e eVar, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                Cc.b.b(4, "FUDataBusiness", "saveAvatarModelToFile filePath isEmpty");
                return false;
            }
            this.f5796f.getClass();
            t.o(new File(str), c.c(eVar));
            return true;
        } catch (JSONException e) {
            Cc.b.b(4, "FUDataBusiness", "saveAvatarModelToFile " + e.getMessage());
            return false;
        }
    }

    public final boolean p(AvatarItem avatarItem, Avatar avatar) {
        String str;
        boolean zO = false;
        Cc.b.b(0, "FUDataBusiness", "saveModel starts");
        this.f5794a.f5809n.clear();
        e eVar = new e();
        this.f5796f.getClass();
        for (FUBundleData fUBundleData : avatar.getComponents()) {
            Md.b bVar = new Md.b(fUBundleData.getName());
            bVar.b = i.w(fUBundleData.getPath());
            if (fUBundleData instanceof FUVisibleBundleData) {
                bVar.e = ((FUVisibleBundleData) fUBundleData).getVisibleList();
            }
            ((ArrayList) eVar.f4374c).add(bVar);
        }
        for (Map.Entry<String, FUColorRGBData> entry : avatar.color.getColorCache().entrySet()) {
            FUColorRGBData value = entry.getValue();
            ((HashMap) eVar.d).put(entry.getKey(), new Md.a(entry.getKey(), (int) value.getRed(), (int) value.getGreen(), (int) value.getBlue()));
        }
        for (Map.Entry<FUBundleData, FUColorRGBData> entry2 : avatar.color.getComponentColorCache().entrySet()) {
            FUColorRGBData value2 = entry2.getValue();
            ((HashMap) eVar.d).put(entry2.getKey().getName(), new Md.a(entry2.getKey().getName(), (int) value2.getRed(), (int) value2.getGreen(), (int) value2.getBlue()));
        }
        eVar.b = avatarItem.f19353c;
        ArrayList<FUBundleData> components = Gd.d.f3091h.e(avatarItem).getComponents();
        if (TextUtils.isEmpty(avatarItem.b)) {
            String strB = Tc.t.b("MIMOJI_CREATE", "");
            String str2 = i.f4109a + strB + File.separator;
            StringBuilder sbI = H2.i(strB, "-");
            sbI.append(UUID.randomUUID().toString());
            String string = sbI.toString();
            String strG = androidx.concurrent.futures.a.g(str2, "avatarIcon.png");
            String strG2 = androidx.concurrent.futures.a.g(str2, "avatar.png");
            String strG3 = androidx.concurrent.futures.a.g(str2, "avatar.json");
            boolean z4 = avatarItem.e;
            AvatarItem avatarItem2 = new AvatarItem();
            avatarItem2.b = string;
            avatarItem2.f19353c = 0;
            avatarItem2.d = strG3;
            avatarItem2.e = z4;
            avatarItem2.f19355g = strG2;
            avatarItem2.f19358j = "";
            avatarItem2.f19359k = strG;
            avatarItem2.f19360l = false;
            avatarItem2.f15870id = strB;
            avatarItem2.f19361m = true;
            try {
                t.a(new File(avatarItem.f19359k), new File(avatarItem2.f19359k), false);
                t.a(new File(avatarItem.f19355g), new File(avatarItem2.f19355g), false);
                o(eVar, avatarItem2.d);
                zO = q(avatarItem2);
            } catch (IOException e) {
                Cc.b.b(4, "FUDataBusiness", "buildSaveAvatarItemForCreate " + e.getMessage());
            }
            if (zO) {
                Gd.d.f3091h.l();
                t.b(Id.a.f3748c + avatarItem.f15870id + File.separator);
                str = " from create";
            } else {
                str = null;
            }
        } else {
            try {
                File file = new File(i.f4109a + "human.json");
                AvatarBean avatarBean = (AvatarBean) C0555e3.b(AvatarBean.class, t.l(file));
                for (AvatarBean.FUDataBean fUDataBean : avatarBean.avatarItem) {
                    if (fUDataBean.f15870id.equals(avatarItem.f15870id)) {
                        fUDataBean.setEdited(true);
                        avatarItem.setEdited(true);
                    }
                }
                C0555e3.d(avatarBean, file);
            } catch (IOException e2) {
                Cc.b.b(4, "FUDataBusiness", "saveModel: error" + e2.getMessage());
            }
            zO = o(eVar, avatarItem.d);
            str = " from edit";
        }
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_mimoji_edit_save";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new C1179a(components, str));
        iVar.d();
        Cc.b.b(1, "FUDataBusiness", "saveModel finishes saveFlag:" + zO);
        return zO;
    }

    public final boolean q(AvatarItem avatarItem) {
        String strH = W.h(new StringBuilder(), i.f4109a, "human.json");
        try {
            if (TextUtils.isEmpty(strH)) {
                Cc.b.b(4, "FUDataBusiness", "updateAvatarListJson localAvatarListPath isEmpty");
                return false;
            }
            this.e.getClass();
            d.c(avatarItem, strH);
            return true;
        } catch (JSONException e) {
            Cc.b.b(4, "FUDataBusiness", "updateAvatarListJson " + e.getMessage());
            return false;
        }
    }
}
