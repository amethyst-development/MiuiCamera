package B4;

import A.B2;
import Cg.p;
import D4.n;
import Ib.f;
import Ib.g;
import Tc.t;
import Xe.u;
import Xe.w;
import android.text.TextUtils;
import bd.C1369a;
import c5.C1426a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1075a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void] */
    public /* synthetic */ b(int i10) {
        this.f1075a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f1075a) {
            case 0:
                return "key_action";
            case 1:
                return "key_camera_performance";
            default:
                return "key_mimoji_click";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da  */
    @Override // Ib.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, g params) {
        String str;
        String strG;
        List listQ;
        Collection collectionO0;
        switch (this.f1075a) {
            case 0:
                a aVar = (a) obj;
                l.f(params, "params");
                params.a(aVar.f1073a, "attr_operate_state");
                params.a(C1426a.j(aVar.b), "attr_module_name");
                params.a("attr_agent_xiaoai", "attr_peer_device_name");
                params.a(aVar.f1074c, "attr_feature_name");
                params.a(aVar.d, "attr_value");
                break;
            case 1:
                n nVar = (n) obj;
                l.f(params, "params");
                params.a("switch_mode_cost", "attr_switch_mode");
                String str2 = C1426a.f11683a;
                params.a(nVar.f1867f == 1 ? "front" : "back", "attr_switch_mode_in_camera");
                params.a(C1426a.j(nVar.f1865a), "attr_switch_from_mode");
                params.a(C1426a.j(nVar.b), "attr_switch_to_mode");
                params.a(Long.valueOf(nVar.f1866c), "attr_duration");
                params.a(Integer.valueOf(nVar.d), "attr_perf_cnt");
                params.a(Integer.valueOf(nVar.e), "attr_provider_crash_cnt");
                break;
            default:
                C1369a c1369a = (C1369a) obj;
                l.f(params, "params");
                params.a(c1369a.f11492a, "attr_operate_state");
                params.a(c1369a.b, "attr_feature_name");
                String str3 = c1369a.d;
                str = "";
                if (TextUtils.isEmpty(str3)) {
                    strG = c1369a.f11493c;
                } else {
                    l.c(str3);
                    String separator = File.separator;
                    l.e(separator, "separator");
                    Pattern patternCompile = Pattern.compile(separator);
                    l.e(patternCompile, "compile(...)");
                    p.e0(0);
                    Matcher matcher = patternCompile.matcher(str3);
                    if (matcher.find()) {
                        ArrayList arrayList = new ArrayList(10);
                        int iEnd = 0;
                        do {
                            arrayList.add(str3.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                        } while (matcher.find());
                        arrayList.add(str3.subSequence(iEnd, str3.length()).toString());
                        listQ = arrayList;
                    } else {
                        listQ = Bg.l.q(str3.toString());
                    }
                    if (listQ.isEmpty()) {
                        collectionO0 = w.f10168a;
                        String[] strArr = (String[]) collectionO0.toArray(new String[0]);
                        if (strArr.length > 1) {
                        }
                        strG = "cartoon";
                        if (!p.Q(str, "cartoon", false)) {
                        }
                    } else {
                        ListIterator listIterator = listQ.listIterator(listQ.size());
                        while (listIterator.hasPrevious()) {
                            if (((String) listIterator.previous()).length() != 0) {
                                collectionO0 = u.o0(listQ, listIterator.nextIndex() + 1);
                                String[] strArr2 = (String[]) collectionO0.toArray(new String[0]);
                                str = strArr2.length > 1 ? TextUtils.isEmpty(strArr2[strArr2.length - 1]) ? strArr2[strArr2.length - 2] : strArr2[strArr2.length - 1] : "";
                                strG = "cartoon";
                                if (!p.Q(str, "cartoon", false)) {
                                    strG = p.Q(str, "human", false) ? "person" : "custom";
                                }
                            }
                        }
                        collectionO0 = w.f10168a;
                        String[] strArr22 = (String[]) collectionO0.toArray(new String[0]);
                        if (strArr22.length > 1) {
                        }
                        strG = "cartoon";
                        if (!p.Q(str, "cartoon", false)) {
                        }
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    strG = B2.g(strG, " - ", t.f(str));
                }
                params.a(strG, "attr_mimoji_type");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f1075a) {
            case 0:
                return a.class;
            case 1:
                return n.class;
            default:
                return C1369a.class;
        }
    }
}
