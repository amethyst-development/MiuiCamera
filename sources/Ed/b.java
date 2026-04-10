package Ed;

import We.n;
import Xe.u;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.faceunity.core.avatar.business.FrameActionExecutor;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;
import xd.C3635a;
import zd.e;
import zd.f;
import zd.g;
import zd.h;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2224a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2225c;
    public String d;
    public final n e;

    public b(c mEditorSourceRepo) {
        l.f(mEditorSourceRepo, "mEditorSourceRepo");
        this.f2224a = mEditorSourceRepo;
        String str = C3635a.f30146a;
        this.f2225c = "adult";
        this.d = "";
        this.e = Ag.a.w(new a(0));
    }

    public static Avatar b(Scene scene) {
        l.f(scene, "scene");
        if (scene.getAvatars().size() > 0) {
            return scene.getAvatars().get(0);
        }
        return null;
    }

    public final void a(Avatar avatar) {
        boolean z4;
        c cVar;
        String str;
        String str2;
        int i10;
        String str3;
        FUColorRGBData fUColorRGBData;
        l.f(avatar, "avatar");
        FULogger.i("KIT_EditorViewModel", "DataAnalyzeHelper  bindCurrentPreviewAvatar");
        String str4 = C3635a.f30146a;
        FUBundleData component = avatar.getComponent("age");
        boolean z7 = true;
        String str5 = "next(...)";
        String str6 = "iterator(...)";
        int i11 = 0;
        c cVar2 = this.f2224a;
        if (component != null) {
            int iC = Gd.d.f3091h.c(component.getPath());
            this.b = iC;
            cVar2.getClass();
            this.f2225c = iC == 0 ? "adult" : "kid";
            this.d = c.g(this.b);
            f fVarI = cVar2.i("age");
            if (fVarI != null) {
                Iterator<e> it = cVar2.h("age", "").iterator();
                l.e(it, "iterator(...)");
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    e next = it.next();
                    l.e(next, "next(...)");
                    e eVar = next;
                    ArrayList<FUBundleData> arrayList = eVar.f30767a;
                    if (arrayList.size() == 1 && l.a(arrayList.get(0).getPath(), component.getPath())) {
                        fVarI.d.b = eVar;
                        break;
                    }
                }
            }
        }
        for (Map.Entry<String, f> entry : cVar2.f2232g.entrySet()) {
            String key = entry.getKey();
            f value = entry.getValue();
            String str7 = C3635a.f30146a;
            if (l.a(key, "age")) {
                z4 = z7;
                cVar = cVar2;
                str = str6;
                int i12 = i11;
                str2 = str5;
                i10 = i12;
            } else {
                FUBundleData component2 = avatar.getComponent(key);
                HashMap<String, FUColorRGBData> colorCache = avatar.color.getColorCache();
                ArrayList<e> arrayListH = cVar2.h(key, "");
                ArrayList<zd.a> arrayListC = cVar2.c(key);
                h hVar = value.d;
                hVar.b = null;
                hVar.f30778a = null;
                int size = arrayListC.size();
                h hVar2 = value.d;
                if (size <= 0 || (fUColorRGBData = colorCache.get(arrayListC.get(i11).f30758a)) == null) {
                    str3 = str5;
                    cVar = cVar2;
                    str = str6;
                } else {
                    str3 = str5;
                    cVar = cVar2;
                    str = str6;
                    hVar2.f30778a = new zd.a(arrayListC.get(i11).f30758a, "", (int) fUColorRGBData.getRed(), (int) fUColorRGBData.getGreen(), (int) fUColorRGBData.getBlue());
                }
                if (component2 == null && arrayListH.size() > 0 && arrayListH.get(0).f30767a.size() == 0) {
                    hVar2.b = arrayListH.get(0);
                } else if (component2 != null) {
                    Iterator<e> it2 = arrayListH.iterator();
                    l.e(it2, str);
                    while (it2.hasNext()) {
                        e next2 = it2.next();
                        str2 = str3;
                        l.e(next2, str2);
                        e eVar2 = next2;
                        ArrayList<FUBundleData> arrayList2 = eVar2.f30767a;
                        z4 = true;
                        i10 = 0;
                        if (arrayList2.size() == 1 && l.a(arrayList2.get(0).getPath(), component2.getPath())) {
                            hVar2.b = eVar2;
                            break;
                        }
                        str3 = str2;
                    }
                }
                str2 = str3;
                i10 = 0;
                z4 = true;
            }
            str6 = str;
            z7 = z4;
            cVar2 = cVar;
            String str8 = str2;
            i11 = i10;
            str5 = str8;
        }
    }

    public final void c(Scene scene, String str, e itemBean) throws JSONException {
        f fVarI;
        f fVarI2;
        h hVar;
        e eVar;
        h hVar2;
        e eVar2;
        f fVarI3;
        f fVarI4;
        b bVar = this;
        l.f(scene, "scene");
        l.f(itemBean, "itemBean");
        FULogger.i("KIT_EditorViewModel", "DataAnalyzeHelper  updateSubItemCategory  subKey:".concat(str));
        String str2 = C3635a.f30146a;
        boolean zEquals = str.equals("age");
        Object obj = null;
        c cVar = bVar.f2224a;
        ArrayList<FUBundleData> arrayList = itemBean.f30767a;
        if (zEquals) {
            Avatar avatarB = b(scene);
            if (avatarB == null || arrayList.isEmpty()) {
                return;
            }
            cVar.getClass();
            zd.d dVar = cVar.e.get("age");
            if (dVar == null || (fVarI4 = cVar.i("age")) == null) {
                return;
            }
            String path = arrayList.get(0).getPath();
            int iC = Gd.d.f3091h.c(path);
            bVar.b = iC;
            bVar.f2225c = iC == 0 ? "adult" : "kid";
            bVar.d = c.g(iC);
            FrameActionExecutor frameActionExecutor = new FrameActionExecutor();
            String prefix = bVar.d;
            l.f(prefix, "prefix");
            String string = dVar.f30766c.getString(prefix.concat("camera"));
            if (FUVerifyUtils.isNotBlank(string)) {
                l.c(string);
                frameActionExecutor.setSceneCameraAnimation(scene, new FUAnimationBundleData(string, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null));
            }
            String prefix2 = bVar.d;
            l.f(prefix2, "prefix");
            JSONObject jSONObjectOptJSONObject = cVar.f2236k.optJSONObject(prefix2.concat("light"));
            String strOptString = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optString("preview");
            if (FUVerifyUtils.isNotBlank(strOptString)) {
                l.c(strOptString);
                frameActionExecutor.setSceneLightingBundle(scene, new FUBundleData(strOptString, null, null, null, 14, null));
            }
            String prefix3 = bVar.d;
            l.f(prefix3, "prefix");
            JSONObject jSONObjectOptJSONObject2 = cVar.f2236k.optJSONObject(prefix3.concat("animation"));
            String strOptString2 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("preview");
            if (FUVerifyUtils.isNotBlank(strOptString2)) {
                l.c(strOptString2);
                frameActionExecutor.playAvatarAnimation(avatarB, new FUAnimationBundleData(strOptString2, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null));
            }
            Iterator<T> it = avatarB.getComponents().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String name = ((FUBundleData) next).getName();
                String str3 = C3635a.f30146a;
                if (l.a(name, "age")) {
                    obj = next;
                    break;
                }
            }
            String str4 = C3635a.f30146a;
            frameActionExecutor.replaceAvatarComponent(avatarB, (FUBundleData) obj, new FUBundleData(path, "age", null, null, 12, null));
            FUSceneKit.executeFrameAction$default((FUSceneKit) bVar.e.getValue(), frameActionExecutor, null, false, 6, null);
            fVarI4.d.b = itemBean;
            return;
        }
        Avatar avatarB2 = b(scene);
        if (avatarB2 == null || (fVarI = cVar.i(str)) == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        if (C3635a.f30152j.contains(str) && (fVarI3 = cVar.i(C3635a.f30151i)) != null) {
            fVarI3.d.b = null;
        }
        hashSet.add(str);
        g gVar = fVarI.f30772c;
        for (String str5 : gVar.f30776g) {
            hashSet.add(str5);
            f fVarI5 = cVar.i(str5);
            if (fVarI5 != null && (eVar2 = (hVar2 = fVarI5.d).b) != null && eVar2.f30767a.size() > 0) {
                ArrayList<e> arrayListH = cVar.h(str5, bVar.f2225c);
                if (arrayListH.isEmpty() || arrayListH.get(0).f30767a.size() != 0) {
                    hVar2.b = null;
                } else {
                    hVar2.b = arrayListH.get(0);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (String str6 : gVar.f30775f) {
            f fVarI6 = cVar.i(str6);
            if (fVarI6 != null && ((eVar = (hVar = fVarI6.d).b) == null || eVar.f30767a.size() <= 0)) {
                hashSet.add(str6);
                ArrayList<e> arrayListH2 = cVar.h(str6, bVar.f2225c);
                int i10 = 0;
                while (true) {
                    if (i10 >= 2) {
                        break;
                    }
                    if (arrayListH2.size() > i10 && arrayListH2.get(i10).f30767a.size() > 0) {
                        arrayList3.add(arrayListH2.get(i10));
                        hVar.b = arrayListH2.get(i10);
                        break;
                    }
                    i10++;
                }
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            for (FUBundleData fUBundleData : ((e) it2.next()).f30767a) {
                hashSet.add(fUBundleData.getName());
                arrayList2.add(fUBundleData);
            }
        }
        for (FUBundleData fUBundleData2 : arrayList) {
            hashSet.add(fUBundleData2.getName());
            arrayList2.add(fUBundleData2);
            if (!l.a(fUBundleData2.getName(), str) && (fVarI2 = cVar.i(fUBundleData2.getName())) != null) {
                Iterator<e> it3 = cVar.h(fUBundleData2.getName(), bVar.f2225c).iterator();
                l.e(it3, "iterator(...)");
                while (it3.hasNext()) {
                    e next2 = it3.next();
                    l.e(next2, "next(...)");
                    e eVar3 = next2;
                    ArrayList<FUBundleData> arrayList4 = eVar3.f30767a;
                    if (arrayList4.size() == 1 && l.a(arrayList4.get(0).getPath(), fUBundleData2.getPath())) {
                        fVarI2.d.b = eVar3;
                        break;
                    }
                }
            }
            bVar = this;
        }
        fVarI.d.b = itemBean;
        Avatar.replaceComponentByName$default(avatarB2, u.s0(hashSet), arrayList2, false, 4, null);
    }
}
