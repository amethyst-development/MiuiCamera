package b0;

import A.N2;
import P5.C0996g;
import P5.C0998h;
import android.content.res.Resources;
import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11247a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f11248c;
    public ArrayList d;
    public Map<String, Boolean> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap<String, a> f11249f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11250a;

        public a(int i10) {
            this.f11250a = i10;
        }
    }

    @NonNull
    public static String h(@NonNull String str) {
        return androidx.concurrent.futures.a.g(Global.getApplication().getString(O9.f.config_name_video_quality) + ab.b, i(str));
    }

    @Nullable
    @JacocoForceIgnore
    public static String i(String str) {
        Resources resources;
        resources = Global.getApplication().getResources();
        str.getClass();
        switch (str) {
            case "slow_motion_960_direct":
            case "slow_motion_960":
                return resources.getString(O9.f.accessibility_camera_video_960fps_960, 960);
            case "slow_motion_1920":
                return resources.getString(O9.f.accessibility_camera_video_slow_motion_fps, 1920);
            case "slow_motion_3840":
                return resources.getString(O9.f.moiton_detection_video_3840fps_3840, 3840);
            case "slow_motion_120":
                return resources.getString(O9.f.accessibility_camera_video_960fps_120, 120);
            case "slow_motion_240":
                return resources.getString(O9.f.accessibility_camera_video_960fps_240, Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK));
            case "slow_motion_480":
            case "slow_motion_480_direct":
                return resources.getString(O9.f.accessibility_camera_video_slow_motion_fps, 480);
            default:
                return null;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0309  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        C0996g c0996g = tVar2.f12822c;
        if (!isSupportMode(i10)) {
            this.f11247a = -1;
            this.e = Collections.emptyMap();
            this.mItems = Collections.unmodifiableList(Collections.emptyList());
            return;
        }
        Z z4 = (Z) Z.a.a().v(Z.class);
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayListD0 = C0998h.d0(c0996g);
        String componentValue = z4.getComponentValue(i10);
        StringBuffer stringBuffer = new StringBuffer();
        componentValue.getClass();
        String str = !componentValue.equals("6") ? !componentValue.equals("8") ? "1280x720:" : "3840x2160:" : "1920x1080:";
        if (i11 == 0) {
            boolean z7 = C3593b.f29847h;
            short sU0 = C3593b.C0436b.f29857a.e.u0();
            LogK.i(this.TAG, " Rear Max FPS is " + ((int) sU0));
            if (sU0 == 120) {
                stringBuffer.setLength(0);
                stringBuffer.append(str);
                stringBuffer.append(120);
                if (arrayListD0.contains(stringBuffer.toString())) {
                    com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                    dVar.f12793c = -1;
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12794f = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12799k = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = "slow_motion_120";
                    c4.j jVar = c4.i.f11670a;
                    dVar.f12793c = jVar.k("slow_motion_120");
                    dVar.f12794f = jVar.k("slow_motion_120");
                    dVar.f12795g = jVar.k("slow_motion_120");
                    dVar.f12802n = i("slow_motion_120");
                    dVar.f12810v = h("slow_motion_120");
                    dVar.f12807s = false;
                    arrayList.add(dVar);
                }
                Collections.reverse(arrayList);
            } else {
                if (sU0 != 240) {
                    if (sU0 != 480) {
                        if (sU0 != 960) {
                            if (sU0 != 1920) {
                                if (sU0 == 3840) {
                                    stringBuffer.setLength(0);
                                    stringBuffer.append(str);
                                    stringBuffer.append(960);
                                    if (arrayListD0.contains(stringBuffer.toString())) {
                                        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                                        dVar2.f12793c = -1;
                                        dVar2.d = -1;
                                        dVar2.e = -1;
                                        dVar2.f12794f = -1;
                                        dVar2.f12797i = -1;
                                        dVar2.f12798j = -1;
                                        dVar2.f12799k = -1;
                                        dVar2.f12814z = 0;
                                        dVar2.f12804p = "slow_motion_3840";
                                        c4.j jVar2 = c4.i.f11670a;
                                        dVar2.f12793c = jVar2.k("slow_motion_3840");
                                        dVar2.f12794f = jVar2.k("slow_motion_3840");
                                        dVar2.f12795g = jVar2.k("slow_motion_3840");
                                        dVar2.f12802n = i("slow_motion_3840");
                                        dVar2.f12810v = h("slow_motion_3840");
                                        dVar2.f12807s = false;
                                        arrayList.add(dVar2);
                                    }
                                }
                                Collections.reverse(arrayList);
                            }
                            if (sU0 == 1920) {
                                stringBuffer.setLength(0);
                                stringBuffer.append(str);
                                stringBuffer.append(480);
                                if (arrayListD0.contains(stringBuffer.toString())) {
                                    com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                                    dVar3.f12793c = -1;
                                    dVar3.d = -1;
                                    dVar3.e = -1;
                                    dVar3.f12794f = -1;
                                    dVar3.f12797i = -1;
                                    dVar3.f12798j = -1;
                                    dVar3.f12799k = -1;
                                    dVar3.f12814z = 0;
                                    dVar3.f12804p = "slow_motion_1920";
                                    c4.j jVar3 = c4.i.f11670a;
                                    dVar3.f12793c = jVar3.k("slow_motion_1920");
                                    dVar3.f12794f = jVar3.k("slow_motion_1920");
                                    dVar3.f12795g = jVar3.k("slow_motion_1920");
                                    dVar3.f12802n = i("slow_motion_1920");
                                    dVar3.f12810v = h("slow_motion_1920");
                                    dVar3.f12807s = false;
                                    arrayList.add(dVar3);
                                }
                            }
                        }
                        if (sU0 == 1920 || sU0 == 960) {
                            stringBuffer.setLength(0);
                            stringBuffer.append(str);
                            stringBuffer.append(PsExtractor.VIDEO_STREAM_MASK);
                            if (arrayListD0.contains(stringBuffer.toString())) {
                                com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                                dVar4.f12793c = -1;
                                dVar4.d = -1;
                                dVar4.e = -1;
                                dVar4.f12794f = -1;
                                dVar4.f12797i = -1;
                                dVar4.f12798j = -1;
                                dVar4.f12799k = -1;
                                dVar4.f12814z = 0;
                                dVar4.f12804p = "slow_motion_960";
                                c4.j jVar4 = c4.i.f11670a;
                                dVar4.f12793c = jVar4.k("slow_motion_960");
                                dVar4.f12794f = jVar4.k("slow_motion_960");
                                dVar4.f12795g = jVar4.k("slow_motion_960");
                                dVar4.f12802n = i("slow_motion_960");
                                dVar4.f12810v = h("slow_motion_960");
                                dVar4.f12807s = false;
                                arrayList.add(dVar4);
                            }
                        }
                        if (sU0 == 3840) {
                            stringBuffer.setLength(0);
                            stringBuffer.append(str);
                            stringBuffer.append(960);
                            if (arrayListD0.contains(stringBuffer.toString())) {
                                com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                                dVar5.f12793c = -1;
                                dVar5.d = -1;
                                dVar5.e = -1;
                                dVar5.f12794f = -1;
                                dVar5.f12797i = -1;
                                dVar5.f12798j = -1;
                                dVar5.f12799k = -1;
                                dVar5.f12814z = 0;
                                dVar5.f12804p = "slow_motion_960_direct";
                                c4.j jVar5 = c4.i.f11670a;
                                dVar5.f12793c = jVar5.k("slow_motion_960_direct");
                                dVar5.f12794f = jVar5.k("slow_motion_960_direct");
                                dVar5.f12795g = jVar5.k("slow_motion_960_direct");
                                dVar5.f12802n = i("slow_motion_960_direct");
                                dVar5.f12810v = h("slow_motion_960_direct");
                                dVar5.f12807s = false;
                                arrayList.add(dVar5);
                            }
                        }
                    }
                    if (sU0 == 480) {
                        stringBuffer.setLength(0);
                        stringBuffer.append(str);
                        stringBuffer.append(120);
                        if (arrayListD0.contains(stringBuffer.toString())) {
                            com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                            dVar6.f12793c = -1;
                            dVar6.d = -1;
                            dVar6.e = -1;
                            dVar6.f12794f = -1;
                            dVar6.f12797i = -1;
                            dVar6.f12798j = -1;
                            dVar6.f12799k = -1;
                            dVar6.f12814z = 0;
                            dVar6.f12804p = "slow_motion_480";
                            c4.j jVar6 = c4.i.f11670a;
                            dVar6.f12793c = jVar6.k("slow_motion_480");
                            dVar6.f12794f = jVar6.k("slow_motion_480");
                            dVar6.f12795g = jVar6.k("slow_motion_480");
                            dVar6.f12802n = i("slow_motion_480");
                            dVar6.f12810v = h("slow_motion_480");
                            dVar6.f12807s = false;
                            arrayList.add(dVar6);
                        }
                    }
                    if (sU0 == 1920 || sU0 == 3840) {
                        stringBuffer.setLength(0);
                        stringBuffer.append(str);
                        stringBuffer.append(480);
                        if (arrayListD0.contains(stringBuffer.toString())) {
                            com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
                            dVar7.f12793c = -1;
                            dVar7.d = -1;
                            dVar7.e = -1;
                            dVar7.f12794f = -1;
                            dVar7.f12797i = -1;
                            dVar7.f12798j = -1;
                            dVar7.f12799k = -1;
                            dVar7.f12814z = 0;
                            dVar7.f12804p = "slow_motion_480_direct";
                            c4.j jVar7 = c4.i.f11670a;
                            dVar7.f12793c = jVar7.k("slow_motion_480_direct");
                            dVar7.f12794f = jVar7.k("slow_motion_480_direct");
                            dVar7.f12795g = jVar7.k("slow_motion_480_direct");
                            dVar7.f12802n = i("slow_motion_480_direct");
                            dVar7.f12810v = h("slow_motion_480_direct");
                            dVar7.f12807s = false;
                            arrayList.add(dVar7);
                        }
                    }
                }
                if (sU0 != 480) {
                    stringBuffer.setLength(0);
                    stringBuffer.append(str);
                    stringBuffer.append(PsExtractor.VIDEO_STREAM_MASK);
                    if (arrayListD0.contains(stringBuffer.toString())) {
                        com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
                        dVar8.f12793c = -1;
                        dVar8.d = -1;
                        dVar8.e = -1;
                        dVar8.f12794f = -1;
                        dVar8.f12797i = -1;
                        dVar8.f12798j = -1;
                        dVar8.f12799k = -1;
                        dVar8.f12814z = 0;
                        dVar8.f12804p = "slow_motion_240";
                        c4.j jVar8 = c4.i.f11670a;
                        dVar8.f12793c = jVar8.k("slow_motion_240");
                        dVar8.f12794f = jVar8.k("slow_motion_240");
                        dVar8.f12795g = jVar8.k("slow_motion_240");
                        dVar8.f12802n = i("slow_motion_240");
                        dVar8.f12810v = h("slow_motion_240");
                        dVar8.f12807s = false;
                        arrayList.add(dVar8);
                    }
                }
                stringBuffer.setLength(0);
                stringBuffer.append(str);
                stringBuffer.append(120);
                if (arrayListD0.contains(stringBuffer.toString())) {
                }
                Collections.reverse(arrayList);
            }
        } else {
            boolean z10 = C3593b.f29847h;
            short sT = C3593b.C0436b.f29857a.e.T();
            LogK.i(this.TAG, " Front Max FPS is " + ((int) sT));
            if (sT == 0) {
                LogK.w(this.TAG, "Font camera do not support slow motion");
            } else if (sT != 120) {
                LogK.w(this.TAG, "Please check Product Design, font only support 120FPS, current is" + ((int) sT));
            } else {
                stringBuffer.setLength(0);
                stringBuffer.append(str);
                stringBuffer.append(120);
                if (arrayListD0.contains(stringBuffer.toString())) {
                    com.android.camera.data.data.d dVar9 = new com.android.camera.data.data.d();
                    dVar9.f12793c = -1;
                    dVar9.d = -1;
                    dVar9.e = -1;
                    dVar9.f12794f = -1;
                    dVar9.f12797i = -1;
                    dVar9.f12798j = -1;
                    dVar9.f12799k = -1;
                    dVar9.f12814z = 0;
                    dVar9.f12804p = "slow_motion_120";
                    c4.j jVar9 = c4.i.f11670a;
                    dVar9.f12793c = jVar9.k("slow_motion_120");
                    dVar9.f12794f = jVar9.k("slow_motion_120");
                    dVar9.f12795g = jVar9.k("slow_motion_120");
                    dVar9.f12802n = i("slow_motion_120");
                    dVar9.f12810v = h("slow_motion_120");
                    dVar9.f12807s = false;
                    arrayList.add(dVar9);
                }
            }
        }
        this.mItems = Collections.unmodifiableList(arrayList);
        if (c0996g.f7217V4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21129w3;
            if (c0996g.B0(j10.b())) {
                Log.d("CameraCapabilities", "SupportSlowMotionCameraValue：   MULTI_LENS_SUPPORT_SLOW_MOTION is null", new Object[0]);
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7217V4 = Integer.valueOf(num != null ? num.intValue() : -1);
            } else {
                c0996g.f7217V4 = -1;
            }
        }
        this.f11247a = c0996g.f7217V4.intValue();
        if (c0996g.f7211U4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j11 = C2215h.f21129w3;
            if (c0996g.B0(j11.b())) {
                Integer num2 = (Integer) d6.K.g(c0996g.d, j11, d6.K.f20871a);
                if (num2 == null) {
                    Log.d("CameraCapabilities", "SupportSlowMotionCameraLens：   MULTI_LENS_SUPPORT_SLOW_MOTION is no value", new Object[0]);
                    c0996g.f7211U4 = Collections.emptyMap();
                } else {
                    Log.d("CameraCapabilities", A.W.e("SupportSlowMotionCameraLens =    ", num2), new Object[0]);
                    HashMap map = new HashMap(6);
                    String[] strArr = {"wide", "Front", "ultra_wide", "tele", "ultra_tele", "mmw"};
                    for (int i12 = 0; i12 < 6; i12++) {
                        if ((num2.intValue() & (1 << i12)) > 0) {
                            map.put(strArr[i12], Boolean.TRUE);
                        } else {
                            map.put(strArr[i12], Boolean.FALSE);
                        }
                    }
                    c0996g.f7211U4 = map;
                }
            } else {
                Log.d("CameraCapabilities", "SupportSlowMotionCameraLens：   MULTI_LENS_SUPPORT_SLOW_MOTION is null", new Object[0]);
                c0996g.f7211U4 = Collections.emptyMap();
            }
        }
        this.e = c0996g.f7211U4;
        C0996g c0996gX = F3.f.T().X();
        C0996g c0996gV = F3.f.T().V();
        C0996g c0996gW = F3.f.T().W();
        this.b = C0998h.d0(c0996gX);
        this.f11248c = C0998h.d0(c0996gV);
        this.d = C0998h.d0(c0996gW);
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, @Nullable String str) {
        if (isContain(str, this.mItems, true)) {
            return true;
        }
        Log.d(this.TAG, N2.g("checkValueValid: invalid value: ", str), new Object[0]);
        return false;
    }

    @Nullable
    public final String g(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        ArrayList arrayList = new ArrayList();
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (!dVar.f12807s) {
                arrayList.add(dVar);
            }
        }
        int i11 = 0;
        while (i11 < arrayList.size()) {
            String str2 = ((com.android.camera.data.data.d) arrayList.get(i11)).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == arrayList.size() + (-1) ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = ((com.android.camera.data.data.d) arrayList.get(i13)).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    @Override // com.android.camera.data.data.c
    @Nullable
    public final String getComponentValue(int i10) {
        String defaultValue = getDefaultValue(i10);
        String strL = this.mParentDataItem.l("key_new_slow_motion", defaultValue);
        if (strL == null || checkValueValid(i10, strL)) {
            return strL;
        }
        Log.e(this.TAG, "reset invalid value ".concat(strL), new Object[0]);
        if (this.mItems != null && !this.mItems.isEmpty()) {
            int size = this.mItems.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (!this.mItems.get(size).f12807s) {
                    defaultValue = this.mItems.get(size).f12804p;
                    break;
                }
                size--;
            }
        }
        return defaultValue;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return (this.mItems == null || this.mItems.isEmpty()) ? "" : "slow_motion_120";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_video_fps_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "key_new_slow_motion";
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems == null) {
            return 0;
        }
        return this.mItems.size();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigSlowMotion";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 172;
    }

    public final boolean j(String str) {
        Map<String, Boolean> map = this.e;
        if (map == null) {
            return false;
        }
        return Boolean.TRUE.equals(map.get(str));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final boolean k() {
        return "slow_motion_3840".equals(getComponentValue(172));
    }
}
