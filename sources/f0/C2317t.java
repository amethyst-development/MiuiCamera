package f0;

import P5.C0998h;
import androidx.annotation.NonNull;
import b0.AbstractC1286a;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: renamed from: f0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2317t extends AbstractC1286a implements com.android.camera.data.data.k {
    public C2317t(s0 s0Var) {
        super(s0Var);
        this.mItems = new ArrayList();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        this.mCurrentMode = i10;
        if (isSupportMode(i10) && C0998h.j3(tVar2.f12822c)) {
            initItems(tVar2.f12821a);
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return (i10 == 162 || i10 == 164 || i10 == 169 || i10 == 180 || i10 == 190 || i10 == 227) ? String.valueOf(P9.B.d(18, 0)) : String.valueOf(P0.d.f6479w);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.cinematic_lut_filter_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        String str;
        if (i10 == 162) {
            str = "pref_camera_master_shader_coloreffect_video_key";
        } else if (i10 == 164) {
            str = "pref_camera_master_shader_coloreffect_cm_key";
        } else if (i10 != 169) {
            str = i10 != 180 ? i10 != 190 ? i10 != 227 ? "pref_camera_master_shader_coloreffect_key" : "pref_camera_master_shader_coloreffect_cinematic_key" : "pref_camera_master_shader_coloreffect_live_key" : "pref_camera_master_shader_coloreffect_pro_key";
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.h1();
            str = "pref_camera_master_shader_coloreffect_fast_key";
        }
        return com.android.camera.data.data.h.o0() ? com.android.camera.data.data.c.getKey4ExternalScreen(str) : str;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningCinematicLutFilter";
    }

    public final void h(int i10) {
        com.android.camera.data.data.d dVar;
        if (isSupportMode(i10)) {
            ArrayList<P0.d> arrayList = (ArrayList) T3.a.impl().map(new e0.o(1)).orElse(new ArrayList());
            this.mItems = new ArrayList(arrayList.size());
            for (P0.d dVar2 : arrayList) {
                if (i10 == 190) {
                    String strValueOf = String.valueOf(dVar2.a());
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = strValueOf;
                    int i11 = dVar2.d;
                    dVar.f12793c = i11;
                    dVar.f12794f = i11;
                    dVar.f12799k = dVar2.f6483c;
                } else {
                    String strValueOf2 = String.valueOf(dVar2.f6486h);
                    dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = strValueOf2;
                    int i12 = dVar2.d;
                    dVar.f12793c = i12;
                    dVar.f12794f = i12;
                    dVar.f12799k = dVar2.f6483c;
                }
                this.mItems.add(dVar);
            }
        }
    }

    @Override // b0.Y0
    public final void initItems(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.d7()) {
            mapToCloudItems(i10, (Map) T3.a.impl().map(new A.J(11)).orElse(Collections.emptyMap()));
        } else {
            h(i10);
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 162 || i10 == 164 || i10 == 169 || i10 == 180 || i10 == 190 || i10 == 227;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !((Integer.parseInt(getComponentValue(i10)) & 255) == 0);
    }

    @Override // b0.Y0
    public final void mapToCloudItems(int i10, Map<Integer, List<FilterData<CloudFilterItem>>> map) {
        final int i11 = Integer.parseInt("18");
        final int iZ = Z.a.f().z();
        if (com.android.camera.data.data.h.o0()) {
            iZ = CameraType.CAMERA_FRONT_ID.getValue();
        }
        List<FilterData<CloudFilterItem>> list = map.get(Integer.valueOf(i10));
        if (list == null) {
            h(i10);
            return;
        }
        List<FilterData> list2 = (List) list.stream().filter(new Predicate() { // from class: f0.r
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                FilterData filterData = (FilterData) obj;
                return filterData.getData().getCategoryType() == i11 && filterData.getData().getCameraId() == iZ;
            }
        }).collect(Collectors.toList());
        this.mItems = new ArrayList(list2.size());
        ArrayList arrayList = (ArrayList) T3.a.impl().map(new e0.o(1)).orElse(new ArrayList());
        boolean zD = Eh.a.d();
        for (FilterData filterData : list2) {
            CloudFilterItem data = filterData.getData();
            final int filterId = data.getFilterId() & 4095;
            Optional optionalFindFirst = arrayList.stream().filter(new Predicate() { // from class: f0.s
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((P0.d) obj).f6484f == filterId;
                }
            }).findFirst();
            if (optionalFindFirst.isPresent()) {
                String strValueOf = String.valueOf(((P0.d) optionalFindFirst.get()).f6486h);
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
