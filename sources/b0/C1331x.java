package b0;

import androidx.room.FtsOptions;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: b0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1331x extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11326a;

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        if (C2797b.f22994j) {
            int iE = Wb.f.e("camera.test.depthExpand.forceValue", 0);
            if (iE == 1) {
                Log.d(this.TAG, "force on for stress test!", new Object[0]);
                return "expand";
            }
            if (iE == 2) {
                Log.d(this.TAG, "force off for stress test!", new Object[0]);
                return FtsOptions.TOKENIZER_SIMPLE;
            }
        }
        return super.getComponentValue(160);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return FtsOptions.TOKENIZER_SIMPLE;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.depth_mode_display_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            ArrayList arrayList = new ArrayList();
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = FtsOptions.TOKENIZER_SIMPLE;
            dVar.f12799k = O9.f.pref_camera_tele_depth_entry_simple;
            dVar.f12801m = O9.f.accessibility_tele_depth_simple_button;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
            dVarB.f12793c = -1;
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12794f = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = "expand";
            dVarB.f12799k = O9.f.pref_camera_tele_depth_entry_expand;
            dVarB.f12801m = O9.f.accessibility_tele_depth_expand_button;
            arrayList.add(dVarB);
            this.mItems = Collections.unmodifiableList(arrayList);
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_depth_expand_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigDepthExpand";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return "expand".equals(getComponentValue(160));
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        setComponentValue(160, z4 ? "expand" : FtsOptions.TOKENIZER_SIMPLE);
    }
}
