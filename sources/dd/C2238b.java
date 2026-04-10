package dd;

import Cg.p;
import Gd.d;
import Ib.f;
import Ib.g;
import Tc.t;
import Tc.v;
import Xe.u;
import Xe.w;
import android.text.TextUtils;
import c5.C1426a;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUBundleData;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import com.xiaomi.mimoji.common.bean.MimojiFilterItem;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import com.xiaomi.mimoji.common.bean.MimojiTimbreItem;
import h0.AbstractC2668c;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: dd.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2238b implements f<C2237a> {
    @Override // Ib.f
    public final String a() {
        return "M_funArMimoji2_";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0150  */
    @Override // Ib.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, g params) {
        int i10;
        List listQ;
        Collection collectionO0;
        String str;
        C2237a c2237a = (C2237a) obj;
        l.f(params, "params");
        AbstractC2668c abstractC2668cA = Z.a.d().a(v.class);
        l.e(abstractC2668cA, "get(...)");
        v vVar = (v) abstractC2668cA;
        MimojiItem mimojiItemA = vVar.a(1);
        AvatarItem avatarItem = mimojiItemA instanceof AvatarItem ? (AvatarItem) mimojiItemA : null;
        Avatar avatarE = d.f3091h.e(avatarItem);
        if (avatarItem == null || avatarE == null || TextUtils.isEmpty(avatarItem.f19358j) || "close_state".equals(avatarItem.f19358j)) {
            params.a("null", "attr_mimoji_category");
        } else {
            Iterator<FUBundleData> it = avatarE.getComponents().iterator();
            l.e(it, "iterator(...)");
            while (it.hasNext()) {
                FUBundleData next = it.next();
                l.e(next, "next(...)");
                FUBundleData fUBundleData = next;
                String path = fUBundleData.getPath();
                String separator = File.separator;
                l.e(separator, "separator");
                Object objSubstring = path.substring(p.Z(6, path, separator));
                l.e(objSubstring, "substring(...)");
                params.a(objSubstring, "attr_" + fUBundleData.getName());
            }
            String str2 = avatarItem.f19358j;
            l.e(str2, "getConfigPath(...)");
            String separator2 = File.separator;
            l.e(separator2, "separator");
            Pattern patternCompile = Pattern.compile(separator2);
            l.e(patternCompile, "compile(...)");
            p.e0(0);
            Matcher matcher = patternCompile.matcher(str2);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(str2.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str2.subSequence(iEnd, str2.length()).toString());
                listQ = arrayList;
            } else {
                listQ = Bg.l.q(str2.toString());
            }
            if (listQ.isEmpty()) {
                collectionO0 = w.f10168a;
                String[] strArr = (String[]) collectionO0.toArray(new String[0]);
                if (strArr.length <= 1) {
                }
                String strConcat = "cartoon";
                if (!p.Q(str, "cartoon", false)) {
                }
                params.a(t.f(str), "attr_mimoji_cartoon");
                params.a(strConcat, "attr_mimoji_category");
                params.a(vVar.f8617r, "avatar_type");
            } else {
                ListIterator listIterator = listQ.listIterator(listQ.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collectionO0 = u.o0(listQ, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                collectionO0 = w.f10168a;
                String[] strArr2 = (String[]) collectionO0.toArray(new String[0]);
                str = strArr2.length <= 1 ? TextUtils.isEmpty(strArr2[strArr2.length - 1]) ? strArr2[strArr2.length - 2] : strArr2[strArr2.length - 1] : "";
                String strConcat2 = "cartoon";
                if (!p.Q(str, "cartoon", false)) {
                    if (p.Q(str, "human", false)) {
                        strConcat2 = TtmlNode.TAG_BODY.equals(vVar.f8617r) ? "person_body" : "person";
                        if (avatarItem.isEdited()) {
                            strConcat2 = strConcat2.concat(" from edit");
                        }
                    } else {
                        strConcat2 = TtmlNode.TAG_BODY.equals(vVar.f8617r) ? "custom_body" : "custom";
                    }
                }
                params.a(t.f(str), "attr_mimoji_cartoon");
                params.a(strConcat2, "attr_mimoji_category");
                params.a(vVar.f8617r, "avatar_type");
            }
        }
        MimojiItem mimojiItemA2 = vVar.a(3);
        MimojiTimbreItem mimojiTimbreItem = mimojiItemA2 instanceof MimojiTimbreItem ? (MimojiTimbreItem) mimojiItemA2 : null;
        params.a(mimojiTimbreItem != null ? Integer.valueOf(mimojiTimbreItem.f19368a) : "null", "attr_mimoji_change_timbre");
        MimojiItem mimojiItemA3 = vVar.a(2);
        MimojiBgItem mimojiBgItem = mimojiItemA3 instanceof MimojiBgItem ? (MimojiBgItem) mimojiItemA3 : null;
        params.a(mimojiBgItem != null ? Integer.valueOf(mimojiBgItem.d) : "null", "attr_mimoji_change_background");
        params.a(Boolean.valueOf(vVar.f8616q), "attr_mimoji_split_screen");
        MimojiItem mimojiItemA4 = vVar.a(4);
        MimojiFilterItem mimojiFilterItem = mimojiItemA4 instanceof MimojiFilterItem ? (MimojiFilterItem) mimojiItemA4 : null;
        if (mimojiFilterItem != null && (i10 = mimojiFilterItem.f19367c) != 0) {
            Object string = Global.getApplication().getResources().getString(i10);
            l.e(string, "getString(...)");
            params.a(string, "attr_mimoji_filter");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = c2237a.f21518a;
        params.a(C1426a.e(str3), "attr_flash_mode");
        params.a(C1426a.g(str3), "attr_torch_value");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            params.a(entry.getValue(), (String) entry.getKey());
        }
        params.a("video", "attr_mode");
        if (c2237a.b) {
            params.a("on", "attr_bluetooth_sco");
        }
    }

    @Override // Ib.f
    public final Class<C2237a> c() {
        return C2237a.class;
    }
}
