package b0;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1296f extends com.android.camera.data.data.c {
    public ArrayList<T1.a> g() {
        ArrayList<T1.a> arrayList = new ArrayList<>(5);
        arrayList.add(new T1.a(0, O9.f.ambilight_scene_crowd_moving, O9.c.ambilight_scene_mode_crowd_moving, 0, 0));
        arrayList.add(new T1.a(1, O9.f.ambilight_scene_traffic_light, O9.c.ambilight_scene_mode_traffic_light, 1, 1));
        arrayList.add(new T1.a(2, O9.f.ambilight_scene_silky_water, O9.c.ambilight_scene_mode_silky_water, 2, 2));
        arrayList.add(new T1.a(3, O9.f.ambilight_scene_light_track, O9.c.ambilight_scene_mode_light_track, 3, 3));
        arrayList.add(new T1.a(4, O9.f.ambilight_scene_magic_star, O9.c.ambilight_scene_mode_magic_star, 4, 4));
        arrayList.add(new T1.a(5, O9.f.ambilight_scene_star_track, O9.c.ambilight_scene_mode_star_track, 5, 5));
        return arrayList;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        getItems().size();
        return String.valueOf(Integer.valueOf(getItems().get(0).f12804p).intValue());
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.parameter_ambilight_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null || this.mItems.isEmpty()) {
            ArrayList<T1.a> arrayListG = g();
            this.mItems = new ArrayList(arrayListG.size());
            for (T1.a aVar : arrayListG) {
                String strValueOf = String.valueOf(aVar.e);
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = strValueOf;
                int i10 = aVar.f8503c;
                dVar.f12793c = i10;
                dVar.f12794f = i10;
                dVar.f12799k = aVar.b;
                this.mItems.add(dVar);
            }
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public String getKey(int i10) {
        return "pref_camera_ambilight_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public String getTag() {
        return "ComponentConfigAmbilight";
    }

    public final int h(int i10) {
        String componentValue = getComponentValue(i10);
        for (int i11 = 0; i11 < getItems().size(); i11++) {
            if (getItems().get(i11).f12804p.equals(componentValue)) {
                return i11;
            }
        }
        return 0;
    }

    public final int i(int i10) {
        return Integer.valueOf(getComponentValue(i10)).intValue();
    }
}
