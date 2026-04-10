package com.android.camera.data.data.compat.common;

import P0.d;
import P5.C0996g;
import P5.C0998h;
import com.android.camera.data.data.b;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class ComponentThemeMasterFilterBase implements ComponentThemeFilterInterface {
    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$mapToCloudItems$0(int i10, d dVar) {
        return dVar.f6484f == i10;
    }

    @Override // com.android.camera.data.data.compat.common.ComponentThemeFilterInterface, b0.Y0
    public void initItems(int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.data.data.compat.common.ComponentThemeFilterInterface, b0.Y0
    public void mapToCloudItems(int i10, Map<Integer, List<FilterData<CloudFilterItem>>> map) {
    }

    @Override // com.android.camera.data.data.compat.common.ComponentThemeFilterInterface
    public ArrayList<com.android.camera.data.data.d> mapToItems(ArrayList<d> arrayList, int i10, C0996g c0996g) {
        com.android.camera.data.data.d dVar;
        ArrayList<com.android.camera.data.data.d> arrayList2 = new ArrayList<>();
        for (d dVar2 : arrayList) {
            if (C0998h.d3(c0996g) || dVar2.f6486h != 200) {
                if (i10 == 190) {
                    String strValueOf = String.valueOf(dVar2.a());
                    dVar = new com.android.camera.data.data.d();
                    dVar.f12793c = -1;
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12794f = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12799k = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = strValueOf;
                    int i11 = dVar2.d;
                    dVar.f12793c = i11;
                    dVar.f12794f = i11;
                    dVar.f12799k = dVar2.f6483c;
                } else {
                    String strValueOf2 = String.valueOf(dVar2.f6486h);
                    dVar = new com.android.camera.data.data.d();
                    dVar.f12793c = -1;
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12794f = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12799k = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = strValueOf2;
                    int i12 = dVar2.d;
                    dVar.f12793c = i12;
                    dVar.f12794f = i12;
                    dVar.f12799k = dVar2.f6483c;
                    dVar.f12813y = dVar2.f6487i;
                }
                arrayList2.add(dVar);
            }
        }
        return arrayList2;
    }

    @Override // com.android.camera.data.data.compat.common.ComponentThemeFilterInterface
    public boolean supportChangeColor(boolean z4) {
        return z4;
    }

    @Override // com.android.camera.data.data.compat.common.ComponentThemeFilterInterface
    public boolean supportShineSecondPanel(boolean z4) {
        return z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera.data.data.compat.common.ComponentThemeFilterInterface
    public ArrayList<com.android.camera.data.data.d> mapToCloudItems(List<FilterData<CloudFilterItem>> list, ArrayList<d> arrayList, int i10, C0996g c0996g) {
        ArrayList<com.android.camera.data.data.d> arrayList2 = new ArrayList<>();
        boolean zD = Eh.a.d();
        for (FilterData<CloudFilterItem> filterData : list) {
            CloudFilterItem data = filterData.getData();
            final int filterId = data.getFilterId() & 4095;
            Optional<d> optionalFindFirst = arrayList.stream().filter(new Predicate() { // from class: com.android.camera.data.data.compat.common.a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ComponentThemeMasterFilterBase.lambda$mapToCloudItems$0(filterId, (d) obj);
                }
            }).findFirst();
            if (optionalFindFirst.isPresent()) {
                String strValueOf = String.valueOf(optionalFindFirst.get().f6486h);
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = strValueOf;
                dVar.f12793c = optionalFindFirst.get().d;
                dVar.f12794f = optionalFindFirst.get().d;
                dVar.f12799k = optionalFindFirst.get().f6483c;
                dVar.f12813y = optionalFindFirst.get().f6487i;
                arrayList2.add(dVar);
            } else if (zD || filterData.getDownloadState() == 17) {
                String strValueOf2 = String.valueOf(data.getFilterId());
                com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                dVar2.f12793c = -1;
                dVar2.d = -1;
                dVar2.e = -1;
                dVar2.f12794f = -1;
                dVar2.f12797i = -1;
                dVar2.f12798j = -1;
                dVar2.f12799k = -1;
                dVar2.f12814z = 0;
                dVar2.f12804p = strValueOf2;
                b bVar = new b();
                bVar.f12782a = filterData.getDownloadState();
                bVar.b = data.getStringResUrl();
                bVar.e = data.getImgUrl();
                bVar.f12783c = data.getNewImgUrl();
                bVar.f12784f = data.getResUrl();
                bVar.f12785g = data.getName();
                bVar.d = data.getNameId();
                bVar.f12787i = data.getFilterType();
                bVar.f12788j = data.getFilterTypeIconUrl();
                bVar.f12786h = data.getInitValue();
                dVar2.f12792a = bVar;
                arrayList2.add(dVar2);
            }
        }
        return arrayList2;
    }
}
