package Nd;

import A.N;
import A.P;
import A.W;
import A.X;
import Jg.i;
import Kd.f;
import android.text.TextUtils;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUBundleData;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5799a;
    public final Pd.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Cf.b f5800c;
    public final I.b d;
    public final HashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f5801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f5802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, List<Md.b>> f5803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap<String, List<Md.a>> f5804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap<String, Integer> f5805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap<String, String> f5806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap<String, Hd.b> f5807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<AvatarItem> f5808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap<Integer, Avatar> f5809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap<Integer, Kd.a> f5810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap<String, ArrayList<FUBundleData>> f5811p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashMap<String, ArrayList<FUBundleData>> f5812q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashMap<Integer, f> f5813r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap<Integer, String> f5814s;

    public b() {
        HashMap map = new HashMap();
        this.e = map;
        HashMap map2 = new HashMap();
        this.f5801f = map2;
        HashMap map3 = new HashMap();
        this.f5802g = map3;
        this.f5803h = new HashMap<>();
        this.f5804i = new HashMap<>();
        this.f5805j = new HashMap<>();
        this.f5806k = new HashMap<>();
        this.f5807l = new HashMap<>();
        this.f5808m = new ArrayList<>();
        this.f5809n = new HashMap<>();
        this.f5810o = new HashMap<>();
        this.f5811p = new HashMap<>();
        this.f5812q = new HashMap<>();
        this.f5813r = new HashMap<>();
        this.f5814s = new HashMap<>();
        this.b = new Pd.a(map);
        this.f5800c = new Cf.b(map2);
        this.d = new I.b(map3);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str) {
        String strH;
        if (!TextUtils.isEmpty(null)) {
            String str2 = File.separator;
            throw null;
        }
        if (!TextUtils.isEmpty(str)) {
            String str3 = File.separator;
            if (str.endsWith(str3)) {
                this.f5799a = str;
            } else {
                this.f5799a = androidx.concurrent.futures.a.g(str, str3);
            }
        }
        StringBuilder sbG = P.g("initDir avatarSaveDir:null sourcePath:", str, "\nmAvatarSaveDir:", null, " mSourcePath:");
        sbG.append(this.f5799a);
        Cc.b.b(1, "FUDataManager", sbG.toString());
        String str4 = this.f5799a;
        Pd.a aVar = this.b;
        aVar.getClass();
        String str5 = Id.b.f3749a;
        String strE = Ae.b.e(str4, str5);
        String str6 = Id.b.b;
        String strE2 = Ae.b.e(str4, str6);
        HashMap map = (HashMap) aVar.f7933a;
        map.put(str5, strE);
        map.put(str6, strE2);
        Cc.b.b(1, "NaMaSDKDataManager", N.g("init cppPath:", strE, " aiFaceProcessorPath:", strE2));
        String str7 = this.f5799a;
        Cf.b bVar = this.f5800c;
        bVar.getClass();
        String strE3 = Ae.b.e(str7, "pta_kit/pta_core.bin");
        String strE4 = Ae.b.e(str7, "pta_kit/pta_server_dl_lite_xiaoai.bin");
        String strE5 = Ae.b.e(str7, "pta_kit/pta_server_xiaoai.bin");
        HashMap map2 = (HashMap) bVar.f1724a;
        map2.put("pta_kit/pta_core.bin", strE3);
        map2.put("pta_kit/pta_server_dl_lite_xiaoai.bin", strE4);
        map2.put("pta_kit/pta_server_xiaoai.bin", strE5);
        StringBuilder sbG2 = P.g("init corePath:", strE3, " dlLiteXiAoAiPath:", strE4, " xiAoAiPath:");
        sbG2.append(strE5);
        Cc.b.b(1, "PtaSDKDataManager", sbG2.toString());
        String str8 = Id.a.f3747a;
        String str9 = this.f5799a;
        I.b bVar2 = this.d;
        bVar2.getClass();
        if (TextUtils.isEmpty(str9)) {
            i.p(str8, str9);
        } else {
            i.p(str8, Ae.b.e(str9, Id.a.b));
        }
        if (TextUtils.isEmpty("human.json")) {
            Cc.b.b(4, "FUPathManager", "splicingAvatarSavePath relativeAvatarPath isEmpty");
            strH = "";
        } else {
            strH = W.h(new StringBuilder(), i.f4109a, "human.json");
            Cc.b.b(1, "FUPathManager", "splicingAvatarSavePath splicingPath:" + strH);
        }
        HashMap map3 = (HashMap) bVar2.f3625a;
        map3.put("avatar", strH);
        Cc.b.b(1, "AvatarDataManager", " localAvatarListJson:" + strH);
        String strA = i.A("config/app_config.json");
        String strA2 = i.A("config/color.json");
        String strA3 = i.A(i.n());
        String strA4 = i.A("config/create_config.json");
        String strA5 = i.A("config/editor_config.json");
        String strA6 = i.A("config/mapping_cloth.json");
        String strA7 = i.A("config/config_cloth.json");
        map3.put("config/app_config.json", strA);
        map3.put("config/color.json", strA2);
        map3.put(i.n(), strA3);
        map3.put("config/create_config.json", strA4);
        map3.put("config/editor_config.json", strA5);
        map3.put("config/mapping_cloth.json", strA6);
        map3.put("config/config_cloth.json", strA7);
        StringBuilder sbG3 = P.g("initConfigDir appConfigPath:", strA, " colorPath:", strA2, " configPath:");
        X.o(sbG3, strA3, " createPath:", strA4, " editorPath:");
        X.o(sbG3, strA5, " mappingClothPath:", strA6, " clothPath:");
        sbG3.append(strA7);
        Cc.b.b(1, "AvatarDataManager", sbG3.toString());
        String strA8 = i.A("animLogic_xiaoai.json");
        map3.put("animLogic_xiaoai.json", strA8);
        String strA9 = i.A("animGraph_xiaoai.json");
        map3.put("animGraph_xiaoai.json", strA9);
        String strA10 = i.A("sources.json");
        map3.put("sources.json", strA10);
        String strA11 = i.A("sources_child.json");
        map3.put("sources_child.json", strA11);
        Cc.b.b(1, "AvatarDataManager", P.f(P.g("initConfigDir animationLogicPath:", strA8, " animationGraphPath:", strA9, " animationAdultPath:"), strA10, " animationChildPath:", strA11));
        String strA12 = i.A("others/controller_config.bundle");
        String strA13 = i.A("others/capture_config.json");
        String strA14 = i.A("others/default_avatar.json");
        map3.put("others/controller_config.bundle", strA12);
        map3.put("others/capture_config.json", strA13);
        map3.put("others/default_avatar.json", strA14);
        StringBuilder sbG4 = P.g("initOtherDir controllerConfigPath:", strA12, " captureConfigPath:", strA13, " defaultAvatarPath：");
        sbG4.append(strA14);
        Cc.b.b(1, "AvatarDataManager", sbG4.toString());
    }
}
