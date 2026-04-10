package c8;

import A.N;
import A.P;
import Bf.M;
import Bf.r;
import Cg.e;
import Cg.g;
import Xe.u;
import ag.C1199f;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import kf.C2850a;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import okhttp3.Cache;
import org.apache.xmlbeans.impl.common.NameUtil;
import vf.AbstractC3516H;
import vf.AbstractC3546p;
import vf.C3529V;
import vf.C3545o;
import vf.C3548r;
import vf.C3549s;

/* JADX INFO: renamed from: c8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1430b extends Lambda implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11725a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1430b(Object obj, int i10) {
        super(0);
        this.f11725a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f11725a) {
            case 0:
                c cVar = (c) this.b;
                boolean zExists = cVar.f11726a.exists();
                File file = cVar.f11726a;
                if (!zExists) {
                    file.mkdirs();
                }
                return new Cache(file, 52428800L);
            default:
                AbstractC3516H abstractC3516H = (AbstractC3516H) this.b;
                AbstractC3546p abstractC3546p = abstractC3516H.f29469f;
                abstractC3546p.getClass();
                String name = abstractC3516H.f29470g;
                l.f(name, "name");
                String signature = abstractC3516H.f29471h;
                l.f(signature, "signature");
                g gVar = AbstractC3546p.f29573a;
                gVar.getClass();
                Matcher matcher = gVar.f1797a.matcher(signature);
                l.e(matcher, "matcher(...)");
                Cg.e eVar = !matcher.matches() ? null : new Cg.e(matcher, signature);
                if (eVar != null) {
                    String str = (String) ((e.a) eVar.a()).get(1);
                    M mL = abstractC3546p.l(Integer.parseInt(str));
                    if (mL != null) {
                        return mL;
                    }
                    StringBuilder sbI = N.i("Local property #", str, " not found in ");
                    sbI.append(abstractC3546p.e());
                    throw new C2850a(sbI.toString());
                }
                Collection<M> collectionO = abstractC3546p.o(C1199f.f(name));
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionO) {
                    if (l.a(C3529V.b((M) obj).a(), signature)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sbG = P.g("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                    sbG.append(abstractC3546p);
                    throw new C2850a(sbG.toString());
                }
                if (arrayList.size() == 1) {
                    return (M) u.j0(arrayList);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList) {
                    r visibility = ((M) obj2).getVisibility();
                    Object arrayList2 = linkedHashMap.get(visibility);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(visibility, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                TreeMap treeMap = new TreeMap(new C3545o(C3549s.f29580a));
                treeMap.putAll(linkedHashMap);
                Collection collectionValues = treeMap.values();
                l.e(collectionValues, "properties\n             …\n                }.values");
                List list = (List) u.b0(collectionValues);
                if (list.size() == 1) {
                    return (M) u.U(list);
                }
                String strA0 = u.a0(abstractC3546p.o(C1199f.f(name)), "\n", null, null, C3548r.f29579a, 30);
                StringBuilder sbG2 = P.g("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                sbG2.append(abstractC3546p);
                sbG2.append(NameUtil.COLON);
                sbG2.append(strA0.length() == 0 ? " no members found" : "\n".concat(strA0));
                throw new C2850a(sbG2.toString());
        }
    }
}
