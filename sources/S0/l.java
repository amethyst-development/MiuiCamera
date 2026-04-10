package S0;

import Eg.F;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.xiaomi.camera.cloudfilter.FilterRepository;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.effect.filtercloud.FilterConfigManager$initDownloadStatus$2", f = "FilterConfigManager.kt", l = {304}, m = "invokeSuspend")
public final class l extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f8356a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FilterData f8357c;
    public int d;
    public final /* synthetic */ HashMap e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(HashMap map, InterfaceC1188e interfaceC1188e) {
        super(2, interfaceC1188e);
        this.e = map;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new l(this.e, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((l) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002e -> B:12:0x003f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006c -> B:18:0x006f). Please report as a decompilation issue!!! */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.d;
        if (i10 == 0) {
            We.l.b(obj);
            it = this.e.entrySet().iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            FilterData filterData = this.f8357c;
            Iterator it2 = this.b;
            Iterator it3 = this.f8356a;
            We.l.b(obj);
            int iIntValue = ((Number) obj).intValue();
            if (filterData.getDownloadState() != iIntValue) {
                filterData.setDownloadState(iIntValue);
            }
            it = it3;
            if (it2.hasNext()) {
                filterData = (FilterData) it2.next();
                int filterId = filterData.getData().getFilterId() & 4095;
                FilterRepository filterRepository = (FilterRepository) r.f8364a.getValue();
                this.f8356a = it;
                this.b = it2;
                this.f8357c = filterData;
                this.d = 1;
                Object downloadStatus = filterRepository.getDownloadStatus(filterId, this);
                if (downloadStatus == enumC1371a) {
                    return enumC1371a;
                }
                it3 = it;
                obj = downloadStatus;
                int iIntValue2 = ((Number) obj).intValue();
                if (filterData.getDownloadState() != iIntValue2) {
                }
                it = it3;
                if (it2.hasNext()) {
                }
            }
            if (it.hasNext()) {
                it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                if (it2.hasNext()) {
                }
                if (it.hasNext()) {
                    return s.f9920a;
                }
            }
        }
    }
}
