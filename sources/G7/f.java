package G7;

import A3.H2;
import D7.i;
import Eg.C0833f;
import We.k;
import We.n;
import Xe.m;
import Xe.w;
import af.C1192i;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RestrictTo;
import com.miui.camerainfra.cloudconfig.data.http.bean.BizCloudConfigBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3074a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f3075c;
    public final S7.a d;

    public f(Context context, String packageName) {
        S7.a aVar = g.f3076a;
        l.f(packageName, "packageName");
        this.f3074a = context;
        this.b = packageName;
        this.f3075c = Ag.a.w(new c(this, 0));
        this.d = D7.b.f1878c;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x00eb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [Xe.w] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    public final D7.i<i> a(String module, boolean z4, boolean z7) {
        Object objA;
        ?? arrayList;
        int i10;
        Collection<BizCloudConfigBean> collectionB;
        l.f(module, "module");
        Log.i("CloudConfig", "start request data, module: ".concat(module));
        String strIntern = module.concat("CloudDataLock").intern();
        l.e(strIntern, "this as java.lang.String).intern()");
        try {
            if (z7) {
                objA = (Collection) C0833f.c(C1192i.f10857a, new d(this, module, true, null));
            } else {
                synchronized (strIntern) {
                    collectionB = b(module);
                }
                boolean z10 = false;
                if (collectionB.isEmpty() && z4) {
                    objA = (Collection) C0833f.c(C1192i.f10857a, new d(this, module, false, null));
                } else {
                    ((ExecutorService) W7.b.b.getValue()).execute(new b(this, module, z10));
                    objA = collectionB;
                }
            }
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null && (thA instanceof M7.d) && ((i10 = ((M7.d) thA).f5183a) == 3 || i10 == 4 || i10 == 5 || i10 == 6)) {
            S7.a aVar = this.d;
            if (aVar != null) {
                aVar.a("[CloudConfig]request failed", 5, thA);
            }
            T7.b bVar = (T7.b) this.f3075c.getValue();
            e eVar = new e(this, module, z7);
            bVar.getClass();
            if (bVar.a()) {
                eVar.invoke();
            } else {
                bVar.b.add(eVar);
            }
        }
        boolean z11 = objA instanceof k.a;
        if (z11) {
            return new D7.i<>(new i.a(We.k.a(objA)));
        }
        Collection collection = (Collection) (z11 ? null : objA);
        if (collection != null) {
            Collection<BizCloudConfigBean> collection2 = collection;
            arrayList = new ArrayList(m.y(collection2, 10));
            for (BizCloudConfigBean bizCloudConfigBean : collection2) {
                arrayList.add(new h(bizCloudConfigBean.d, bizCloudConfigBean.f18063c, String.valueOf(bizCloudConfigBean.b)));
            }
        } else {
            arrayList = w.f10168a;
        }
        return new D7.i<>(new i(module, arrayList));
    }

    public final Collection<BizCloudConfigBean> b(String moduleKey) throws M7.a {
        ArrayList arrayListA;
        S7.a aVar = g.f3076a;
        l.f(moduleKey, "moduleKey");
        H7.b bVar = g.b;
        bVar.getClass();
        try {
            K7.a aVar2 = (K7.a) bVar.d.getValue();
            aVar2.getClass();
            J7.a aVar3 = K7.a.f4256c;
            if (aVar3 == null) {
                aVar3 = (J7.a) aVar2.b.getValue();
            }
            if (K7.a.f4256c == null) {
                K7.a.f4256c = aVar3;
            }
            if (TextUtils.isEmpty(moduleKey)) {
                J7.a aVar4 = K7.a.f4256c;
                l.c(aVar4);
                arrayListA = aVar4.b();
            } else {
                J7.a aVar5 = K7.a.f4256c;
                l.c(aVar5);
                arrayListA = aVar5.a(moduleKey);
            }
            return !arrayListA.isEmpty() ? c(arrayListA) : w.f10168a;
        } catch (Exception e) {
            S7.a aVar6 = bVar.b;
            if (aVar6 != null) {
                aVar6.a("[CacheManager::blockingQuery] failed", 5, e);
            }
            throw new M7.a("cache is invalid!", e);
        }
    }

    public final Collection<BizCloudConfigBean> c(List<I7.a> list) {
        S7.a aVar;
        D7.i iVar;
        List<I7.a> list2 = list;
        ArrayList arrayList = new ArrayList(m.y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aVar = this.d;
            if (!zHasNext) {
                break;
            }
            I7.a aVar2 = (I7.a) it.next();
            try {
                BizCloudConfigBean bizCloudConfigBeanA = U7.a.a(aVar2.d);
                String str = aVar2.f3731c;
                l.f(str, "<set-?>");
                bizCloudConfigBeanA.f18062a = str;
                bizCloudConfigBeanA.b = aVar2.b;
                String str2 = aVar2.f3730a;
                l.f(str2, "<set-?>");
                bizCloudConfigBeanA.f18063c = str2;
                iVar = new D7.i(bizCloudConfigBeanA);
            } catch (Exception e) {
                if (aVar != null) {
                    aVar.a("parse obfuscated content failed!!", 5, e);
                }
                iVar = new D7.i(new i.a(new M7.c("ContentConvertError", e)));
            }
            arrayList.add(iVar);
        }
        String str3 = this.b;
        ArrayList<D7.i> arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            D7.i iVar2 = (D7.i) next;
            boolean zA = false;
            if (iVar2.a()) {
                try {
                    Context context = this.f3074a;
                    Object obj = iVar2.a() ? iVar2.f1905a : null;
                    l.c(obj);
                    zA = E7.a.a(context, str3, ((BizCloudConfigBean) obj).e);
                } catch (Exception e2) {
                    if (aVar != null) {
                        aVar.a("predicate failed", 5, e2);
                    }
                }
            }
            if (zA) {
                arrayList2.add(next);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (D7.i iVar3 : arrayList2) {
            Object obj2 = iVar3.a() ? iVar3.f1905a : null;
            l.c(obj2);
            BizCloudConfigBean bizCloudConfigBean = (BizCloudConfigBean) obj2;
            StringBuilder sbI = H2.i(bizCloudConfigBean.f18062a, "##@@@##");
            sbI.append(bizCloudConfigBean.d);
            String string = sbI.toString();
            BizCloudConfigBean bizCloudConfigBean2 = (BizCloudConfigBean) linkedHashMap.get(string);
            if (bizCloudConfigBean2 != null && bizCloudConfigBean2.b > bizCloudConfigBean.b) {
                bizCloudConfigBean = bizCloudConfigBean2;
            }
            linkedHashMap.put(string, bizCloudConfigBean);
        }
        Collection<BizCloudConfigBean> collectionValues = linkedHashMap.values();
        for (BizCloudConfigBean bizCloudConfigBean3 : collectionValues) {
            String str4 = bizCloudConfigBean3.f18062a;
            S7.a aVar3 = g.f3076a;
            g.b(str4, bizCloudConfigBean3.d, bizCloudConfigBean3.f18064f, true);
        }
        return collectionValues;
    }
}
