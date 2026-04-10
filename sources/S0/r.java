package S0;

import Eg.C0833f;
import Eg.X;
import We.s;
import androidx.view.MutableLiveData;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final We.n f8364a = Ag.a.w(new Ed.a(4));
    public static final MutableLiveData<ConcurrentHashMap<Integer, List<FilterData<CloudFilterItem>>>> b = new MutableLiveData<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, List<FilterData<CloudFilterItem>>> f8365c = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(boolean z4, AbstractC1446c abstractC1446c) {
        m mVar;
        if (abstractC1446c instanceof m) {
            mVar = (m) abstractC1446c;
            int i10 = mVar.f8359c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f8359c = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(abstractC1446c);
            }
        }
        Object objE = mVar.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = mVar.f8359c;
        if (i11 == 0) {
            We.l.b(objE);
            mVar.f8358a = z4;
            mVar.f8359c = 1;
            Lg.c cVar = X.f2441a;
            Object objE2 = C0833f.e(new p(z4, null), Lg.b.f5006a, mVar);
            if (objE2 != enumC1371a) {
                objE2 = s.f9920a;
            }
            if (objE2 == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(objE);
                return objE;
            }
            z4 = mVar.f8358a;
            We.l.b(objE);
        }
        Lg.c cVar2 = X.f2441a;
        Fg.g gVar = Jg.p.f4119a;
        n nVar = new n(2, null);
        mVar.f8358a = z4;
        mVar.f8359c = 2;
        objE = C0833f.e(nVar, gVar, mVar);
        if (objE == enumC1371a) {
            return enumC1371a;
        }
        return objE;
    }
}
