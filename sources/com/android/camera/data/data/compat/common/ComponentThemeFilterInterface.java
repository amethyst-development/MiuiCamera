package com.android.camera.data.data.compat.common;

import P5.C0996g;
import b0.Y0;
import com.android.camera.data.data.d;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ComponentThemeFilterInterface extends Y0 {
    @Override // b0.Y0
    /* synthetic */ void initItems(int i10);

    ArrayList<d> mapToCloudItems(List<FilterData<CloudFilterItem>> list, ArrayList<P0.d> arrayList, int i10, C0996g c0996g);

    @Override // b0.Y0
    /* synthetic */ void mapToCloudItems(int i10, Map map);

    ArrayList<d> mapToItems(ArrayList<P0.d> arrayList, int i10, C0996g c0996g);

    /* synthetic */ boolean supportChangeColor(boolean z4);

    /* synthetic */ boolean supportShineSecondPanel(boolean z4);
}
