package com.xiaomi.camera.cloudfilter;

import Ag.a;
import K4.p;
import We.f;
import We.l;
import We.s;
import Xe.u;
import af.InterfaceC1188e;
import android.annotation.SuppressLint;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilter;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterData;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.DataFilter;
import com.xiaomi.camera.cloudfilter.entity.ModeCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0087@¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010!R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006#"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/FilterRepository;", "", "<init>", "()V", "dataSource", "Lcom/xiaomi/camera/cloudfilter/FilterDataSource;", "getDataSource", "()Lcom/xiaomi/camera/cloudfilter/FilterDataSource;", "dataSource$delegate", "Lkotlin/Lazy;", "getDownloadStatus", "", "filterId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSupportedCloudFilter", "", "Lcom/xiaomi/camera/cloudfilter/entity/ModeCategory;", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;", "supportCvType", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processFilterData", "filterData", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterData;", "isValidConfig", "value", "", "name", "isValidInitValue", "isValidNameLength", "downloadFilterResource", "", "fullFilePath", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilterRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final FilterRepository INSTANCE = new FilterRepository();
    private final f dataSource$delegate = a.w(new p(5));

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/FilterRepository$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/xiaomi/camera/cloudfilter/FilterRepository;", "getINSTANCE", "()Lcom/xiaomi/camera/cloudfilter/FilterRepository;", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.camera.cloudfilter.FilterRepository.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FilterRepository getINSTANCE() {
            return FilterRepository.INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.camera.cloudfilter.FilterRepository$getDownloadStatus$1, reason: invalid class name */
    @InterfaceC1448e(c = "com.xiaomi.camera.cloudfilter.FilterRepository", f = "FilterRepository.kt", l = {23}, m = "getDownloadStatus")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 extends AbstractC1446c {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilterRepository.this.getDownloadStatus(0, this);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.camera.cloudfilter.FilterRepository$loadSupportedCloudFilter$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "com.xiaomi.camera.cloudfilter.FilterRepository", f = "FilterRepository.kt", l = {36}, m = "loadSupportedCloudFilter")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class C21861 extends AbstractC1446c {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21861(InterfaceC1188e<? super C21861> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilterRepository.this.loadSupportedCloudFilter(false, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FilterDataSource dataSource_delegate$lambda$0() {
        return new FilterDataSource();
    }

    private final FilterDataSource getDataSource() {
        return (FilterDataSource) this.dataSource$delegate.getValue();
    }

    private final boolean isValidConfig(String value, String name) {
        return isValidInitValue(value) && isValidNameLength(name);
    }

    private final boolean isValidInitValue(String value) {
        int i10 = Integer.parseInt(value);
        return i10 >= 0 && i10 < 101;
    }

    private final boolean isValidNameLength(String name) {
        return name.length() <= 10;
    }

    private final List<ModeCategory<CloudFilterItem>> processFilterData(CloudFilterData filterData) {
        ArrayList arrayList = new ArrayList();
        ArrayList<CloudFilter> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (filterData != null) {
            for (DataFilter dataFilter : filterData.getData()) {
                Iterator<T> it = dataFilter.getBackFilterList().iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    for (CloudFilter cloudFilter : filterData.getFilterConfig().getFilterList()) {
                        if (cloudFilter.getFilterId() == iIntValue) {
                            arrayList.add(cloudFilter);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    CloudFilterItem cloudFilterItem = null;
                    if (!it2.hasNext()) {
                        break;
                    }
                    CloudFilter cloudFilter2 = (CloudFilter) it2.next();
                    CloudFilterItem cloudFilterItem2 = new CloudFilterItem(CameraType.CAMERA_BACK_ID.getValue(), dataFilter.getModuleName(), dataFilter.getModuleType(), dataFilter.getCategoryType(), cloudFilter2.getExtra(), cloudFilter2.getFilterId(), cloudFilter2.getImgUrl(), cloudFilter2.getNewImgUrl(), cloudFilter2.getInitValue(), cloudFilter2.getName(), cloudFilter2.getNameId(), cloudFilter2.getRenderType(), cloudFilter2.getResUrl(), filterData.getFilterConfig().getTranslation(), Boolean.parseBoolean(cloudFilter2.isLeicaFilter()), cloudFilter2.getFilterType(), cloudFilter2.getFilterTypeIconUrl(), cloudFilter2.getSupportDeviceList(), cloudFilter2.getUnSupportDeviceList());
                    if (cloudFilterItem2.supported() && isValidConfig(cloudFilterItem2.getInitValue(), cloudFilterItem2.getName())) {
                        cloudFilterItem = cloudFilterItem2;
                    }
                    if (cloudFilterItem != null) {
                        arrayList4.add(cloudFilterItem);
                    }
                }
                Iterator<T> it3 = dataFilter.getFrontFilterList().iterator();
                while (it3.hasNext()) {
                    int iIntValue2 = ((Number) it3.next()).intValue();
                    for (CloudFilter cloudFilter3 : filterData.getFilterConfig().getFilterList()) {
                        if (cloudFilter3.getFilterId() == iIntValue2) {
                            arrayList2.add(cloudFilter3);
                        }
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (CloudFilter cloudFilter4 : arrayList2) {
                    CloudFilterItem cloudFilterItem3 = new CloudFilterItem(CameraType.CAMERA_FRONT_ID.getValue(), dataFilter.getModuleName(), dataFilter.getModuleType(), dataFilter.getCategoryType(), cloudFilter4.getExtra(), cloudFilter4.getFilterId(), cloudFilter4.getImgUrl(), cloudFilter4.getNewImgUrl(), cloudFilter4.getInitValue(), cloudFilter4.getName(), cloudFilter4.getNameId(), cloudFilter4.getRenderType(), cloudFilter4.getResUrl(), filterData.getFilterConfig().getTranslation(), Boolean.parseBoolean(cloudFilter4.isLeicaFilter()), cloudFilter4.getFilterType(), cloudFilter4.getFilterTypeIconUrl(), cloudFilter4.getSupportDeviceList(), cloudFilter4.getUnSupportDeviceList());
                    CloudFilterItem cloudFilterItem4 = (cloudFilterItem3.supported() && isValidConfig(cloudFilterItem3.getInitValue(), cloudFilterItem3.getName())) ? cloudFilterItem3 : null;
                    if (cloudFilterItem4 != null) {
                        arrayList5.add(cloudFilterItem4);
                    }
                }
                arrayList.clear();
                arrayList2.clear();
                ArrayList arrayListH0 = u.h0(arrayList4, arrayList5);
                if (!arrayListH0.isEmpty()) {
                    arrayList3.add(new ModeCategory(dataFilter.getModuleType(), arrayListH0, dataFilter.getModuleName()));
                }
            }
        }
        return arrayList3;
    }

    public final Object downloadFilterResource(int i10, String str, InterfaceC1188e<? super s> interfaceC1188e) {
        Object objDownloadSuccess = getDataSource().downloadSuccess(i10, str, interfaceC1188e);
        return objDownloadSuccess == EnumC1371a.f11494a ? objDownloadSuccess : s.f9920a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"SupportAnnotationUsage"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getDownloadStatus(int i10, InterfaceC1188e<? super Integer> interfaceC1188e) {
        AnonymousClass1 anonymousClass1;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i11 = anonymousClass1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i11 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        Object objIsResourceExist = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i12 = anonymousClass1.label;
        if (i12 == 0) {
            l.b(objIsResourceExist);
            FilterDataSource dataSource = getDataSource();
            anonymousClass1.I$0 = i10;
            anonymousClass1.label = 1;
            objIsResourceExist = dataSource.isResourceExist(i10, anonymousClass1);
            if (objIsResourceExist == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(objIsResourceExist);
        }
        return new Integer(((Boolean) objIsResourceExist).booleanValue() ? 17 : 20);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadSupportedCloudFilter(boolean z4, InterfaceC1188e<? super List<ModeCategory<CloudFilterItem>>> interfaceC1188e) {
        C21861 c21861;
        if (interfaceC1188e instanceof C21861) {
            c21861 = (C21861) interfaceC1188e;
            int i10 = c21861.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21861.label = i10 - Integer.MIN_VALUE;
            } else {
                c21861 = new C21861(interfaceC1188e);
            }
        }
        Object objLoadCloudFilter = c21861.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c21861.label;
        if (i11 == 0) {
            l.b(objLoadCloudFilter);
            FilterDataSource dataSource = getDataSource();
            c21861.Z$0 = z4;
            c21861.label = 1;
            objLoadCloudFilter = dataSource.loadCloudFilter(z4, c21861);
            if (objLoadCloudFilter == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(objLoadCloudFilter);
        }
        CloudFilterData cloudFilterData = (CloudFilterData) objLoadCloudFilter;
        if (cloudFilterData != null) {
            return processFilterData(cloudFilterData);
        }
        return null;
    }
}
