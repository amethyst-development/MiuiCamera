package com.android.camera.data.data.runing;

import A.P;
import O9.f;
import androidx.annotation.Keep;
import com.android.camera.data.data.a;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.data.data.l;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class ComponentRunningTiltValue extends c implements l {
    public static final String TILT_CIRCLE = "circle";
    public static final String TILT_PARALLEL = "parallel";

    public ComponentRunningTiltValue(s0 s0Var) {
        super(s0Var);
    }

    private List<d> initItems() {
        ArrayList arrayList = new ArrayList();
        d dVar = new d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "circle";
        int i10 = O9.c.ic_config_tilt_circle_cv;
        dVar.f12793c = i10;
        dVar.e = O9.c.ic_config_tilt_circle_cv_bg;
        dVar.f12794f = i10;
        dVar.f12799k = f.pref_camera_tilt_shift_entry_circle;
        dVar.f12801m = f.accessibility_tilt_shift_circle_button;
        d dVarB = P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = TILT_PARALLEL;
        int i11 = O9.c.ic_config_tilt_parallel_cv;
        dVarB.f12793c = i11;
        dVarB.e = O9.c.ic_config_tilt_parallel_cv_bg;
        dVarB.f12794f = i11;
        dVarB.f12799k = f.pref_camera_tilt_shift_entry_parallel;
        dVarB.f12801m = f.accessibility_tilt_shift_parallel_button;
        arrayList.add(dVarB);
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clear(Ljava/lang/Object;)V */
    @Override // com.android.camera.data.data.l
    public void clear(a aVar) {
    }

    @Override // com.android.camera.data.data.c
    public String getDefaultValue(int i10) {
        return "circle";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public int getDisplayTitleString() {
        return f.pref_camera_tilt_shift_title;
    }

    @Override // com.android.camera.data.data.c
    public List<d> getItems() {
        if (this.mItems == null) {
            this.mItems = initItems();
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        return "pref_camera_tilt_shift_key";
    }

    @Override // com.android.camera.data.data.c
    public String getTag() {
        return "ComponentRunningTiltValue";
    }

    @Override // com.android.camera.data.data.c
    public boolean isSwitchOn(int i10) {
        return this.mParentDataItem.g("pref_camera_tilt_shift_mode", false);
    }

    @Override // com.android.camera.data.data.c
    public void toSwitch(int i10, boolean z4) {
        this.mParentDataItem.m("pref_camera_tilt_shift_mode", z4);
    }
}
