package S0;

import Eg.C0833f;
import Eg.F;
import Eg.X;
import We.s;
import Xe.u;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.cloudfilter.FilterRepository;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.constant.CategoryType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import com.xiaomi.camera.cloudfilter.entity.ModeCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.effect.filtercloud.FilterConfigManager$loadFilterData$2", f = "FilterConfigManager.kt", l = {84, 98}, m = "invokeSuspend")
public final class p extends AbstractC1452i implements lf.p<F, InterfaceC1188e<? super List<ModeCategory<CloudFilterItem>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f8361a;
    public LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8362c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z4, InterfaceC1188e<? super p> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.d = z4;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        return new p(this.d, interfaceC1188e);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(F f10, InterfaceC1188e<? super List<ModeCategory<CloudFilterItem>>> interfaceC1188e) {
        return ((p) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List list;
        ArrayList<ModeCategory> arrayList;
        List list2;
        Object objE;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList2;
        int i10;
        Iterator it;
        ConcurrentHashMap<Integer, List<FilterData<CloudFilterItem>>> concurrentHashMap;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = this.f8362c;
        if (i11 == 0) {
            We.l.b(obj);
            if (Eh.a.d()) {
                FilterRepository filterRepository = (FilterRepository) r.f8364a.getValue();
                boolean z4 = this.d;
                this.f8362c = 1;
                obj = filterRepository.loadSupportedCloudFilter(z4, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                list = null;
                arrayList = new ArrayList();
                list2 = list;
                if (list2 != null && !list2.isEmpty()) {
                    We.n nVar = r.f8364a;
                    new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        for (CloudFilterItem cloudFilterItem : ((ModeCategory) it.next()).getFilterList()) {
                            switch (cloudFilterItem.getModeType()) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 6:
                                case 7:
                                    if (cloudFilterItem.getCameraId() == CameraType.CAMERA_BACK_ID.getValue()) {
                                        cloudFilterItem.setFilterId(Ec.a.k(10, cloudFilterItem.getFilterId()));
                                    } else {
                                        cloudFilterItem.setFilterId(Ec.a.k(2, cloudFilterItem.getFilterId()));
                                    }
                                    cloudFilterItem.setCategoryType(Integer.parseInt("7"));
                                    break;
                                case 5:
                                    if (cloudFilterItem.getCategoryType() == CategoryType.FILTER.getValue()) {
                                        cloudFilterItem.setFilterId(Ec.a.k(10, cloudFilterItem.getFilterId()));
                                        cloudFilterItem.setCategoryType(Integer.parseInt("7"));
                                    } else {
                                        cloudFilterItem.setFilterId(Ec.a.k(17, cloudFilterItem.getFilterId()));
                                        cloudFilterItem.setCategoryType(Integer.parseInt("17"));
                                    }
                                    break;
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                    if (cloudFilterItem.getCategoryType() == CategoryType.CINEMATIC_LUT.getValue()) {
                                        cloudFilterItem.setFilterId(Ec.a.k(18, cloudFilterItem.getFilterId()));
                                        cloudFilterItem.setCategoryType(Integer.parseInt("18"));
                                    } else {
                                        cloudFilterItem.setFilterId(Ec.a.k(7, cloudFilterItem.getFilterId()));
                                        cloudFilterItem.setCategoryType(Integer.parseInt("16"));
                                    }
                                    break;
                            }
                        }
                    }
                    arrayList.addAll(list2);
                }
                We.n nVar2 = r.f8364a;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (ModeCategory modeCategory : arrayList) {
                    List<CloudFilterItem> filterList = modeCategory.getFilterList();
                    ArrayList arrayList3 = new ArrayList(Xe.m.y(filterList, 10));
                    for (CloudFilterItem cloudFilterItem2 : filterList) {
                        arrayList3.add(new FilterData(cloudFilterItem2, cloudFilterItem2.getInitValue(), 17));
                    }
                    switch (modeCategory.getModeType()) {
                        case 1:
                            i10 = 163;
                            break;
                        case 2:
                            i10 = 167;
                            break;
                        case 3:
                            i10 = 175;
                            break;
                        case 4:
                            i10 = MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
                            break;
                        case 5:
                            i10 = 225;
                            break;
                        case 6:
                            i10 = 171;
                            break;
                        case 7:
                            i10 = 228;
                            break;
                        case 8:
                            i10 = 162;
                            break;
                        case 9:
                            i10 = 180;
                            break;
                        case 10:
                            i10 = 169;
                            break;
                        case 11:
                            i10 = 164;
                            break;
                        case 12:
                            i10 = 227;
                            break;
                        case 13:
                            i10 = 190;
                            break;
                        default:
                            i10 = 0;
                            break;
                    }
                    Integer numValueOf = Integer.valueOf(i10);
                    List listT0 = (List) linkedHashMap2.get(Integer.valueOf(i10));
                    if (listT0 != null) {
                        listT0.addAll(arrayList3);
                    } else {
                        listT0 = u.t0(arrayList3);
                    }
                    linkedHashMap2.put(numValueOf, listT0);
                }
                We.n nVar3 = r.f8364a;
                this.f8361a = arrayList;
                this.b = linkedHashMap2;
                this.f8362c = 2;
                Lg.c cVar = X.f2441a;
                objE = C0833f.e(new l(linkedHashMap2, null), Lg.b.f5006a, this);
                if (objE != EnumC1371a.f11494a) {
                    objE = s.f9920a;
                }
                if (objE != enumC1371a) {
                    return enumC1371a;
                }
                linkedHashMap = linkedHashMap2;
                arrayList2 = arrayList;
                concurrentHashMap = r.f8365c;
                synchronized (concurrentHashMap) {
                }
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                linkedHashMap = this.b;
                arrayList2 = this.f8361a;
                We.l.b(obj);
                concurrentHashMap = r.f8365c;
                synchronized (concurrentHashMap) {
                    concurrentHashMap.clear();
                    concurrentHashMap.putAll(linkedHashMap);
                    s sVar = s.f9920a;
                }
                return arrayList2;
            }
            We.l.b(obj);
        }
        list = (List) obj;
        arrayList = new ArrayList();
        list2 = list;
        if (list2 != null) {
            We.n nVar4 = r.f8364a;
            new ArrayList();
            it = list.iterator();
            while (it.hasNext()) {
            }
            arrayList.addAll(list2);
        }
        We.n nVar22 = r.f8364a;
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        while (r3.hasNext()) {
        }
        We.n nVar32 = r.f8364a;
        this.f8361a = arrayList;
        this.b = linkedHashMap22;
        this.f8362c = 2;
        Lg.c cVar2 = X.f2441a;
        objE = C0833f.e(new l(linkedHashMap22, null), Lg.b.f5006a, this);
        if (objE != EnumC1371a.f11494a) {
        }
        if (objE != enumC1371a) {
        }
    }
}
