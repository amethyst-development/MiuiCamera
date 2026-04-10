package f0;

import P5.C0996g;
import P5.C0998h;
import androidx.annotation.NonNull;
import b0.AbstractC1286a;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.xiaomi.camera.cloudfilter.constant.CameraType;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class W extends AbstractC1286a implements com.android.camera.data.data.k {
    public W(s0 s0Var) {
        super(s0Var);
        this.mItems = new ArrayList();
    }

    public static final ArrayList<P0.d> h(int i10) {
        return i10 == 183 ? Z.a.f().K() ? i(20) : i(19) : (Z.a.f().K() || com.android.camera.data.data.h.o0()) ? i(9) : i(12);
    }

    public static ArrayList<P0.d> i(final int i10) {
        return (ArrayList) T3.a.impl().map(new Function() { // from class: f0.U
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((T3.a) obj).r1(i10);
            }
        }).orElse(new ArrayList());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        this.mCurrentMode = i10;
        if (isSupportMode(i10)) {
            C0996g c0996g = tVar2.f12822c;
            if (C0998h.j3(c0996g)) {
                C0998h.d3(c0996g);
                initItems(tVar2.f12821a);
            }
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return (i10 == 162 || i10 == 164 || i10 == 169 || i10 == 180 || i10 == 183 || i10 == 190 || i10 == 227) ? String.valueOf(P9.B.d(7, 0)) : String.valueOf(P0.d.f6479w);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        int i10 = this.mCurrentMode;
        return (i10 == 180 && com.android.camera.data.data.o.X(i10)) ? O9.f.pref_camera_pro_video_log_lut_title : O9.f.pref_camera_coloreffect_title;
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
    public String getTag() {
        return "ComponentRunningMasterFilter";
    }

    @Override // b0.Y0
    public final void initItems(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.d7()) {
            mapToCloudItems(i10, (Map) T3.a.impl().map(new A.J(11)).orElse(Collections.emptyMap()));
        } else if (isSupportMode(i10)) {
            this.mItems = ComponentThemeCompat.getImpl().getComponentThemeMasterFilter().mapToItems(h(i10), i10, this.mCapabilities);
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 162 || i10 == 164 || i10 == 169 || i10 == 180 || i10 == 183 || i10 == 190 || i10 == 227;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !((Integer.parseInt(getComponentValue(i10)) & 255) == 0);
    }

    @Override // b0.Y0
    public final void mapToCloudItems(int i10, Map<Integer, List<FilterData<CloudFilterItem>>> map) {
        final int iZ = Z.a.f().z();
        if (com.android.camera.data.data.h.o0()) {
            iZ = CameraType.CAMERA_FRONT_ID.getValue();
        }
        final int i11 = Integer.parseInt("16");
        List<FilterData<CloudFilterItem>> list = map.get(Integer.valueOf(i10));
        if (list == null) {
            if (isSupportMode(i10)) {
                this.mItems = ComponentThemeCompat.getImpl().getComponentThemeMasterFilter().mapToItems(h(i10), i10, this.mCapabilities);
                return;
            }
            return;
        }
        List<FilterData<CloudFilterItem>> list2 = (List) list.stream().filter(new Predicate() { // from class: f0.V
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                FilterData filterData = (FilterData) obj;
                return filterData.getData().getCategoryType() == i11 && filterData.getData().getCameraId() == iZ;
            }
        }).collect(Collectors.toList());
        this.mItems = new ArrayList(list2.size());
        this.mItems = ComponentThemeCompat.getImpl().getComponentThemeMasterFilter().mapToCloudItems(list2, h(i10), i10, this.mCapabilities);
    }
}
