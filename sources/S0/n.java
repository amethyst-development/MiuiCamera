package S0;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.effect.filtercloud.FilterConfigManager$initFilterList$2", f = "FilterConfigManager.kt", l = {}, m = "invokeSuspend")
public final class n extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super s>, Object> {
    public n() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new n(2, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((n) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        s sVar;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        We.l.b(obj);
        ConcurrentHashMap<Integer, List<FilterData<CloudFilterItem>>> concurrentHashMap = r.f8365c;
        synchronized (concurrentHashMap) {
            if (concurrentHashMap != null) {
                r.b.setValue(concurrentHashMap);
                sVar = s.f9920a;
            } else {
                sVar = null;
            }
        }
        return sVar;
    }
}
