package Ed;

import A.C0594m2;
import android.content.res.Resources;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.camera.R;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUVisibleBundleData;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;
import xd.C3635a;
import zd.e;
import zd.f;
import zd.g;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap<String, Integer> f2226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap<String, Integer> f2227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap<String, Integer> f2228n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f2229a = new JSONObject();
    public JSONObject b = new JSONObject();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<zd.c> f2230c = new ArrayList<>();
    public final HashMap<String, ArrayList<zd.d>> d = new HashMap<>();
    public final HashMap<String, zd.d> e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<String, ArrayList<f>> f2231f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<String, f> f2232g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<String, ArrayList<e>> f2233h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap<String, ArrayList<zd.a>> f2234i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap<String, e> f2235j = new HashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public JSONObject f2236k = new JSONObject();

    static {
        HashMap<String, Integer> map = new HashMap<>();
        f2226l = map;
        HashMap<String, Integer> map2 = new HashMap<>();
        f2227m = map2;
        HashMap<String, Integer> map3 = new HashMap<>();
        f2228n = map3;
        C0594m2.l(R.string.fw5, map, "hair", R.string.fvr, OptionalModuleUtils.FACE);
        C0594m2.l(R.string.fux, map, "ear", R.string.fuz, "earring");
        C0594m2.l(R.string.fvg, map, "eye", R.string.fvm, "eyelash");
        C0594m2.l(R.string.fvo, map, "eyelid", R.string.fvi, "brow");
        C0594m2.l(R.string.fwj, map, "nose", R.string.fwg, "mouth");
        C0594m2.l(R.string.fwh, map, "beard", R.string.fvt, "freckle");
        C0594m2.l(R.string.fwd, map, "nevus", R.string.fvl, "glasses");
        C0594m2.l(R.string.fwl, map, "headwear", R.string.fue, "cloth_upper");
        C0594m2.l(R.string.fub, map, "cloth_shoes", R.string.fud, "cloth_trousers");
        map.put("cloth_suit", Integer.valueOf(R.string.fuc));
        map2.put("hair_color", Integer.valueOf(R.string.fw3));
        map2.put("skin_color", Integer.valueOf(R.string.fwz));
        C0594m2.l(R.string.fwe, map2, "makeup_lip", R.string.fvj, "eyebrow_color");
        C0594m2.l(R.string.fte, map2, "glass_frame_color", R.string.fwa, "hat_color");
        map2.put("beard_color", Integer.valueOf(R.string.fti));
        map3.put("hair", Integer.valueOf(R.string.fw4));
        map3.put(OptionalModuleUtils.FACE, Integer.valueOf(R.string.fvq));
        C0594m2.l(R.string.fuy, map3, "ear", R.string.fv0, "earring");
        C0594m2.l(R.string.fvh, map3, "eye", R.string.fvn, "eyelash");
        C0594m2.l(R.string.fvp, map3, "eyelid", R.string.fvk, "brow");
        C0594m2.l(R.string.fwk, map3, "nose", R.string.fwf, "mouth");
        C0594m2.l(R.string.ftj, map3, "beard", R.string.fvu, "freckle");
        C0594m2.l(R.string.fwc, map3, "nevus", R.string.ftf, "glasses");
        C0594m2.l(R.string.fwb, map3, "headwear", R.string.fx8, "cloth_upper");
        C0594m2.l(R.string.fwx, map3, "cloth_shoes", R.string.fx7, "cloth_trousers");
        map3.put("cloth_suit", Integer.valueOf(R.string.fx2));
    }

    public c() {
        j();
    }

    public static FUBundleData a(String str, JSONObject jSONObject) {
        String str2 = C3635a.f30146a;
        String strOptString = jSONObject.optString("bundle");
        if (FUVerifyUtils.isBlank(strOptString)) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("body_invisible_list");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            l.c(strOptString);
            return new FUBundleData(strOptString, str, null, null, 12, null);
        }
        int[] iArr = new int[jSONArrayOptJSONArray.length()];
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = jSONArrayOptJSONArray.optInt(i10);
        }
        l.c(strOptString);
        return new FUVisibleBundleData(strOptString, iArr, str, null, null, 24, null);
    }

    public static f b(String str, JSONObject jSONObject) {
        String str2 = C3635a.f30146a;
        String strOptString = jSONObject.optString("name");
        g gVar = new g(jSONObject.optString("item_placeholder_icon"), jSONObject.optDouble("aspect_ratio", 1.0d), jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("icon_item_exclude");
        ArrayList<String> arrayList = gVar.e;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i10));
            }
        }
        String str3 = C3635a.f30146a;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("item_associate");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                gVar.f30775f.add(jSONArrayOptJSONArray2.optString(i11));
            }
        }
        String str4 = C3635a.f30146a;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("item_exclude");
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i12 = 0; i12 < length3; i12++) {
                String strOptString2 = jSONArrayOptJSONArray3.optString(i12);
                gVar.f30776g.add(strOptString2);
                if (!arrayList.contains(strOptString2)) {
                    arrayList.add(strOptString2);
                }
            }
        }
        String str5 = C3635a.f30146a;
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("color_associate");
        if (jSONArrayOptJSONArray4 != null) {
            int length4 = jSONArrayOptJSONArray4.length();
            for (int i13 = 0; i13 < length4; i13++) {
                gVar.f30777h.add(jSONArrayOptJSONArray4.optString(i13));
            }
        }
        l.c(strOptString);
        return new f(str, strOptString, gVar);
    }

    public static String g(int i10) {
        if (i10 == 0) {
            String str = C3635a.f30146a;
            return "";
        }
        String str2 = C3635a.f30146a;
        return "child_";
    }

    public final ArrayList<zd.a> c(String subKey) {
        l.f(subKey, "subKey");
        ArrayList<zd.a> arrayList = this.f2234i.get(subKey);
        if (arrayList == null) {
            return new ArrayList<>();
        }
        ArrayList<zd.a> arrayList2 = new ArrayList<>();
        arrayList2.addAll(arrayList);
        return arrayList2;
    }

    public final ArrayList d() {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.f2236k;
        String str = C3635a.f30146a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("animation_engine");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("animations")) != null) {
            int length = jSONArrayOptJSONArray.length();
            int i10 = 0;
            while (i10 < length) {
                String strOptString = jSONArrayOptJSONArray.optString(i10);
                if (FUVerifyUtils.isNotBlank(strOptString)) {
                    l.c(strOptString);
                    jSONArray = jSONArrayOptJSONArray;
                    arrayList.add(new FUAnimationBundleData(strOptString, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null));
                } else {
                    jSONArray = jSONArrayOptJSONArray;
                }
                i10++;
                jSONArrayOptJSONArray = jSONArray;
            }
        }
        return arrayList;
    }

    public final HashMap<String, List<FUAnimationBundleData>> e() {
        JSONObject jSONObjectOptJSONObject;
        HashMap<String, List<FUAnimationBundleData>> map = new HashMap<>();
        JSONObject jSONObject = this.f2236k;
        String str = C3635a.f30146a;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("animation_engine");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("priority")) != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(string);
                if (jSONObjectOptJSONObject3 != null) {
                    String str2 = C3635a.f30146a;
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("common");
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i10);
                            if (FUVerifyUtils.isNotBlank(strOptString)) {
                                l.c(strOptString);
                                arrayList.add(new FUAnimationBundleData(strOptString, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null));
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            map.put(string, arrayList);
                        }
                    }
                }
            }
        }
        return map;
    }

    public final ArrayList<String> f() {
        JSONArray jSONArrayOptJSONArray;
        ArrayList<String> arrayList = new ArrayList<>();
        JSONObject jSONObject = this.f2236k;
        String str = C3635a.f30146a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("animation_engine");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("switch_node")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String strOptString = jSONArrayOptJSONArray.optString(i10);
                if (FUVerifyUtils.isNotBlank(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
        }
        return arrayList;
    }

    public final ArrayList<e> h(String subKey, String filterKey) {
        l.f(subKey, "subKey");
        l.f(filterKey, "filterKey");
        ArrayList<e> arrayList = this.f2233h.get(subKey);
        if (arrayList == null) {
            return new ArrayList<>();
        }
        ArrayList<e> arrayList2 = new ArrayList<>();
        for (e eVar : arrayList) {
            if (FUVerifyUtils.isBlank(filterKey) || eVar.d.contains(filterKey) || eVar.d.size() == 0) {
                arrayList2.add(eVar);
            }
        }
        return arrayList2;
    }

    public final f i(String subKey) {
        l.f(subKey, "subKey");
        return this.f2232g.get(subKey);
    }

    public final void j() {
        JSONObject jSONObject;
        Iterator<Map.Entry<String, ArrayList<f>>> it;
        Iterator it2;
        String str;
        JSONObject jSONObject2;
        Iterator<Map.Entry<String, ArrayList<f>>> it3;
        FUBundleData fUBundleDataA;
        Iterator it4;
        FUBundleData fUBundleDataA2;
        JSONObject jSONObject3;
        String str2;
        Iterator<Map.Entry<String, ArrayList<f>>> it5;
        Iterator it6;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject4;
        Iterator<Map.Entry<String, ArrayList<f>>> it7;
        Iterator it8;
        int i10;
        int i11;
        String str3;
        ArrayList<zd.a> arrayList;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        int i12;
        int i13;
        int i14;
        int i15;
        if (FUVerifyUtils.isBlank(C3635a.f30146a)) {
            return;
        }
        JSONObject jSONObject5 = new JSONObject(C3635a.f30146a);
        JSONObject jSONObjectOptJSONObject = jSONObject5.optJSONObject("source");
        HashMap<String, ArrayList<f>> map = this.f2231f;
        String str4 = "getString(...)";
        if (jSONObjectOptJSONObject != null) {
            this.f2229a = jSONObjectOptJSONObject;
            JSONArray jSONArrayOptJSONArray2 = jSONObject5.optJSONArray("tree");
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList<zd.c> arrayList2 = this.f2230c;
                arrayList2.clear();
                int length = jSONArrayOptJSONArray2.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i16);
                    JSONObject jSONObjectOptJSONObject2 = this.f2229a.optJSONObject(strOptString2);
                    if (jSONObjectOptJSONObject2 != null) {
                        String str5 = C3635a.f30146a;
                        String strOptString3 = jSONObjectOptJSONObject2.optString("name");
                        String strOptString4 = jSONObjectOptJSONObject2.optString("icon");
                        String strOptString5 = jSONObjectOptJSONObject2.optString("selected_icon");
                        l.c(strOptString2);
                        l.c(strOptString3);
                        l.c(strOptString4);
                        l.c(strOptString5);
                        arrayList2.add(new zd.c(strOptString2, strOptString3, strOptString4, strOptString5));
                    }
                }
                int length2 = jSONArrayOptJSONArray2.length();
                int i17 = 0;
                while (i17 < length2) {
                    String strOptString6 = jSONArrayOptJSONArray2.optString(i17);
                    JSONArray jSONArrayOptJSONArray3 = jSONObject5.optJSONArray(strOptString6);
                    if (jSONArrayOptJSONArray3 == null) {
                        jSONArray2 = jSONArrayOptJSONArray2;
                        i12 = length2;
                    } else {
                        l.c(strOptString6);
                        HashMap<String, ArrayList<zd.d>> map2 = this.d;
                        map2.remove(strOptString6);
                        ArrayList<zd.d> arrayList3 = new ArrayList<>();
                        int length3 = jSONArrayOptJSONArray3.length();
                        int i18 = 0;
                        while (i18 < length3) {
                            String strOptString7 = jSONArrayOptJSONArray3.optString(i18);
                            JSONArray jSONArray3 = jSONArrayOptJSONArray2;
                            JSONObject jSONObjectOptJSONObject3 = this.f2229a.optJSONObject(strOptString7);
                            if (jSONObjectOptJSONObject3 == null) {
                                i14 = length2;
                                i15 = length3;
                            } else {
                                i14 = length2;
                                Resources resources = Global.getApplication().getResources();
                                i15 = length3;
                                Integer num = f2226l.get(strOptString7);
                                l.c(num);
                                String string = resources.getString(num.intValue());
                                l.e(string, "getString(...)");
                                l.c(strOptString7);
                                zd.d dVar = new zd.d(jSONObjectOptJSONObject3, strOptString7, string);
                                arrayList3.add(dVar);
                                this.e.put(strOptString7, dVar);
                            }
                            i18++;
                            jSONArrayOptJSONArray2 = jSONArray3;
                            length3 = i15;
                            length2 = i14;
                        }
                        jSONArray2 = jSONArrayOptJSONArray2;
                        i12 = length2;
                        map2.put(strOptString6, arrayList3);
                        int length4 = jSONArrayOptJSONArray3.length();
                        int i19 = 0;
                        while (i19 < length4) {
                            String strOptString8 = jSONArrayOptJSONArray3.optString(i19);
                            JSONArray jSONArrayOptJSONArray4 = jSONObject5.optJSONArray(strOptString8);
                            HashMap<String, f> map3 = this.f2232g;
                            if (jSONArrayOptJSONArray4 != null) {
                                l.c(strOptString8);
                                map.remove(strOptString8);
                                ArrayList<f> arrayList4 = new ArrayList<>();
                                int length5 = jSONArrayOptJSONArray4.length();
                                int i20 = 0;
                                while (i20 < length5) {
                                    int i21 = length4;
                                    String strOptString9 = jSONArrayOptJSONArray4.optString(i20);
                                    JSONArray jSONArray4 = jSONArrayOptJSONArray4;
                                    JSONObject jSONObjectOptJSONObject4 = this.f2229a.optJSONObject(strOptString9);
                                    if (jSONObjectOptJSONObject4 != null) {
                                        l.c(strOptString9);
                                        f fVarB = b(strOptString9, jSONObjectOptJSONObject4);
                                        arrayList4.add(fVarB);
                                        map3.put(strOptString9, fVarB);
                                    }
                                    i20++;
                                    length4 = i21;
                                    jSONArrayOptJSONArray4 = jSONArray4;
                                }
                                i13 = length4;
                                map.put(strOptString8, arrayList4);
                            } else {
                                i13 = length4;
                                l.c(strOptString8);
                                map.remove(strOptString8);
                                ArrayList<f> arrayList5 = new ArrayList<>();
                                JSONObject jSONObjectOptJSONObject5 = this.f2229a.optJSONObject(strOptString8);
                                if (jSONObjectOptJSONObject5 != null) {
                                    f fVarB2 = b(strOptString8, jSONObjectOptJSONObject5);
                                    arrayList5.add(fVarB2);
                                    map3.put(strOptString8, fVarB2);
                                    map.put(strOptString8, arrayList5);
                                }
                            }
                            i19++;
                            length4 = i13;
                        }
                    }
                    i17++;
                    jSONArrayOptJSONArray2 = jSONArray2;
                    length2 = i12;
                }
            }
        }
        JSONObject jSONObject6 = new JSONObject(C3635a.b);
        JSONObject jSONObjectOptJSONObject6 = jSONObject5.optJSONObject("color_keys");
        if (jSONObjectOptJSONObject6 == null) {
            jSONObjectOptJSONObject6 = new JSONObject();
        }
        this.b = jSONObjectOptJSONObject6;
        Iterator<Map.Entry<String, ArrayList<f>>> it9 = map.entrySet().iterator();
        while (it9.hasNext()) {
            Iterator it10 = it9.next().getValue().iterator();
            while (it10.hasNext()) {
                f fVar = (f) it10.next();
                JSONArray jSONArrayOptJSONArray5 = this.b.optJSONArray(fVar.f30771a);
                if (jSONArrayOptJSONArray5 == null || jSONArrayOptJSONArray5.length() <= 0 || (jSONArrayOptJSONArray = jSONObject6.optJSONArray((strOptString = jSONArrayOptJSONArray5.optString(0)))) == null) {
                    jSONObject3 = jSONObject6;
                    str2 = str4;
                    it5 = it9;
                    it6 = it10;
                } else {
                    l.c(strOptString);
                    ArrayList<zd.a> arrayList6 = new ArrayList<>();
                    int length6 = jSONArrayOptJSONArray.length();
                    int i22 = 0;
                    while (i22 < length6) {
                        JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray.optJSONObject(i22);
                        if (jSONObjectOptJSONObject7 == null) {
                            jSONObject4 = jSONObject6;
                            str3 = str4;
                            it7 = it9;
                            it8 = it10;
                            i10 = i22;
                            i11 = length6;
                            arrayList = arrayList6;
                            jSONArray = jSONArrayOptJSONArray;
                        } else {
                            String str6 = C3635a.f30146a;
                            jSONObject4 = jSONObject6;
                            int iOptInt = jSONObjectOptJSONObject7.optInt("r");
                            it7 = it9;
                            int iOptInt2 = jSONObjectOptJSONObject7.optInt("g");
                            int iOptInt3 = jSONObjectOptJSONObject7.optInt("b");
                            Resources resources2 = Global.getApplication().getResources();
                            Integer num2 = f2227m.get(strOptString);
                            l.c(num2);
                            it8 = it10;
                            String string2 = resources2.getString(num2.intValue(), Integer.valueOf(i22 + 1));
                            l.e(string2, str4);
                            i10 = i22;
                            i11 = length6;
                            str3 = str4;
                            arrayList = arrayList6;
                            jSONArray = jSONArrayOptJSONArray;
                            arrayList.add(new zd.a(strOptString, string2, iOptInt, iOptInt2, iOptInt3));
                        }
                        i22 = i10 + 1;
                        arrayList6 = arrayList;
                        jSONArrayOptJSONArray = jSONArray;
                        jSONObject6 = jSONObject4;
                        it9 = it7;
                        length6 = i11;
                        it10 = it8;
                        str4 = str3;
                    }
                    jSONObject3 = jSONObject6;
                    str2 = str4;
                    it5 = it9;
                    it6 = it10;
                    this.f2234i.put(fVar.f30771a, arrayList6);
                }
                jSONObject6 = jSONObject3;
                it9 = it5;
                it10 = it6;
                str4 = str2;
            }
        }
        JSONObject jSONObject7 = new JSONObject(C3635a.f30147c);
        Iterator<Map.Entry<String, ArrayList<f>>> it11 = map.entrySet().iterator();
        while (it11.hasNext()) {
            Iterator it12 = it11.next().getValue().iterator();
            while (it12.hasNext()) {
                f fVar2 = (f) it12.next();
                JSONArray jSONArrayOptJSONArray6 = jSONObject7.optJSONArray(fVar2.f30771a);
                if (jSONArrayOptJSONArray6 != null) {
                    ArrayList<e> arrayList7 = new ArrayList<>();
                    int length7 = jSONArrayOptJSONArray6.length();
                    int i23 = 0;
                    while (true) {
                        str = fVar2.f30771a;
                        if (i23 >= length7) {
                            break;
                        }
                        JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray6.optJSONObject(i23);
                        if (jSONObjectOptJSONObject8 == null) {
                            jSONObject2 = jSONObject7;
                            it3 = it11;
                            it4 = it12;
                        } else {
                            ArrayList arrayList8 = new ArrayList();
                            String str7 = C3635a.f30146a;
                            if (jSONObjectOptJSONObject8.has("group")) {
                                JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject8.optJSONObject("group");
                                if (jSONObjectOptJSONObject9 != null) {
                                    Iterator<String> itKeys = jSONObjectOptJSONObject9.keys();
                                    while (itKeys.hasNext()) {
                                        JSONObject jSONObject8 = jSONObject7;
                                        String string3 = itKeys.next().toString();
                                        Iterator<Map.Entry<String, ArrayList<f>>> it13 = it11;
                                        JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject9.optJSONObject(string3);
                                        if (jSONObjectOptJSONObject10 != null && (fUBundleDataA2 = a(string3, jSONObjectOptJSONObject10)) != null) {
                                            arrayList8.add(fUBundleDataA2);
                                        }
                                        it11 = it13;
                                        jSONObject7 = jSONObject8;
                                    }
                                }
                                jSONObject2 = jSONObject7;
                                it3 = it11;
                            } else {
                                jSONObject2 = jSONObject7;
                                it3 = it11;
                                if (jSONObjectOptJSONObject8.has("bundle") && (fUBundleDataA = a(str, jSONObjectOptJSONObject8)) != null) {
                                    arrayList8.add(fUBundleDataA);
                                }
                            }
                            String str8 = C3635a.f30146a;
                            String strOptString10 = jSONObjectOptJSONObject8.optString("icon");
                            ArrayList arrayList9 = new ArrayList();
                            JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject8.optJSONArray("filter");
                            if (jSONArrayOptJSONArray7 != null) {
                                int length8 = jSONArrayOptJSONArray7.length();
                                int i24 = 0;
                                while (i24 < length8) {
                                    arrayList9.add(jSONArrayOptJSONArray7.optString(i24));
                                    i24++;
                                    it12 = it12;
                                }
                            }
                            it4 = it12;
                            l.c(strOptString10);
                            e eVar = new e(arrayList8, arrayList9, strOptString10);
                            this.f2235j.put(eVar.f30770g, eVar);
                            arrayList7.add(eVar);
                        }
                        i23++;
                        it11 = it3;
                        jSONObject7 = jSONObject2;
                        it12 = it4;
                    }
                    jSONObject = jSONObject7;
                    it = it11;
                    it2 = it12;
                    this.f2233h.put(str, arrayList7);
                } else {
                    jSONObject = jSONObject7;
                    it = it11;
                    it2 = it12;
                }
                it11 = it;
                jSONObject7 = jSONObject;
                it12 = it2;
            }
        }
        String str9 = C3635a.f30146a;
        JSONObject jSONObjectOptJSONObject11 = jSONObject5.optJSONObject("source");
        if (jSONObjectOptJSONObject11 == null) {
            return;
        }
        this.f2229a = jSONObjectOptJSONObject11;
        JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject11.optJSONObject("main");
        if (jSONObjectOptJSONObject12 == null) {
            jSONObjectOptJSONObject12 = new JSONObject();
        }
        this.f2236k = jSONObjectOptJSONObject12;
    }
}
