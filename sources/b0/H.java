package b0;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class H extends C1296f {
    @Override // b0.C1296f
    @JacocoForceIgnore
    public final ArrayList<T1.a> g() {
        boolean z4 = C3593b.f29847h;
        int iA0 = C3593b.C0436b.f29857a.e.a0();
        ArrayList<T1.a> arrayList = new ArrayList<>(5);
        if (iA0 == 0) {
            arrayList.add(new T1.a(O9.f.ambilight_scene_magic_star, O9.c.ambilight_scene_mode_magic_star, 0));
        }
        arrayList.add(new T1.a(O9.f.ambilight_scene_star_track, O9.c.ambilight_scene_mode_star_track, 1));
        arrayList.add(new T1.a(O9.f.ambilight_scene_traffic_light, O9.c.ambilight_scene_mode_traffic_light, 2));
        arrayList.add(new T1.a(O9.f.ambilight_scene_silky_water, O9.c.ambilight_scene_mode_silky_water, 3));
        arrayList.add(new T1.a(O9.f.ambilight_scene_light_track, O9.c.ambilight_scene_mode_light_track, 4));
        return arrayList;
    }

    @Override // b0.C1296f, com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return "pref_camera_longexposure_mode_key";
    }

    @Override // b0.C1296f, com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigLongExposure";
    }
}
