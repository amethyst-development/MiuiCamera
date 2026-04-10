package b0;

import A3.C0714o0;
import L0.C0918j;
import L0.C0924p;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends AbstractC1286a implements com.android.camera.data.data.k {
    public SparseBooleanArray b;

    public Q(W0 w02) {
        super(w02);
        this.mItems = new ArrayList();
    }

    public static void h(int i10) {
        W0 w0A = Z.a.a();
        ((S) w0A.v(S.class)).f21769a = i10;
        ((C1324t0) w0A.v(C1324t0.class)).b = i10;
        ((C1334y0) w0A.v(C1334y0.class)).b = i10;
        ((H0) w0A.v(H0.class)).b = i10;
        ((J0) w0A.v(J0.class)).b = i10;
        ((N0) w0A.v(N0.class)).b = i10;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        this.mItems.clear();
        if (isSupportMode(i10)) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.C1();
            mapToCloudItems(i10, (Map) T3.a.impl().map(new A.J(11)).orElse(Collections.emptyMap()));
        }
        if (isEmpty()) {
            return;
        }
        h(Integer.parseInt(getComponentValue(tVar2.f12821a)));
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        if (this.b == null) {
            this.b = new SparseBooleanArray();
        }
        return this.b.get(i10) ? String.valueOf(P0.d.f6466Y) : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return String.valueOf(P0.d.f6466Y);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.street_camera_portrait_style_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "portrait_style_cover";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigPortraitStyleFilter";
    }

    public final void i() {
        this.mItems = new ArrayList(4);
        for (P0.d dVar : (ArrayList) T3.a.impl().map(new C0714o0(13)).orElse(new ArrayList())) {
            String strValueOf = String.valueOf(dVar.a());
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = strValueOf;
            int i10 = dVar.d;
            dVar2.f12793c = i10;
            dVar2.f12794f = i10;
            dVar2.f12799k = dVar.f6483c;
            dVar2.f12813y = dVar.f6487i;
            this.mItems.add(dVar2);
        }
    }

    @Override // b0.Y0
    public final void initItems(int i10) {
        if (this.mItems.isEmpty()) {
            i();
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 225;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !getComponentValue(this.mCurrentMode).equals(String.valueOf(P0.d.f6466Y));
    }

    public final void j(int i10, boolean z4) {
        Log.d("ComponentConfigPortraitStyleFilter", "setClosed: mode = " + i10 + ", close = " + z4, new Object[0]);
        if (this.b == null) {
            this.b = new SparseBooleanArray();
        }
        this.b.put(i10, z4);
    }

    @Override // b0.Y0
    public final void mapToCloudItems(int i10, Map<Integer, List<FilterData<CloudFilterItem>>> map) {
        int i11 = Integer.parseInt("17");
        int iZ = Z.a.f().z();
        if (com.android.camera.data.data.h.o0()) {
            iZ = CameraType.CAMERA_FRONT_ID.getValue();
        }
        List<FilterData<CloudFilterItem>> list = map.get(Integer.valueOf(i10));
        if (list == null) {
            i();
            return;
        }
        List<FilterData> list2 = (List) list.stream().filter(new C0918j(i11, iZ, 1)).collect(Collectors.toList());
        this.mItems = new ArrayList(list2.size());
        ArrayList arrayList = (ArrayList) T3.a.impl().map(new C0714o0(13)).orElse(new ArrayList());
        boolean zD = Eh.a.d();
        for (FilterData filterData : list2) {
            CloudFilterItem data = filterData.getData();
            Optional optionalFindFirst = arrayList.stream().filter(new C0924p(data.getFilterId() & 4095, 1)).findFirst();
            if (optionalFindFirst.isPresent()) {
                String strValueOf = String.valueOf(((P0.d) optionalFindFirst.get()).a());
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
                dVar.f12793c = ((P0.d) optionalFindFirst.get()).d;
                dVar.f12794f = ((P0.d) optionalFindFirst.get()).d;
                dVar.f12799k = ((P0.d) optionalFindFirst.get()).f6483c;
                dVar.f12813y = ((P0.d) optionalFindFirst.get()).f6487i;
                this.mItems.add(dVar);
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
                com.android.camera.data.data.b bVar = new com.android.camera.data.data.b();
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
                this.mItems.add(dVar2);
            }
        }
    }
}
