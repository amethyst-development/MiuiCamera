package b0;

import P5.C0996g;
import android.content.res.Resources;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class L extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11217a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11218c;
    public String d;
    public String e;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        Resources resources = Global.getApplication().getResources();
        int i10 = O9.f.top_operational_tip_on;
        int i11 = O9.f.pref_camera_predictive_shutter_title;
        this.f11218c = resources.getString(i10, resources.getString(i11));
        this.d = resources.getString(O9.f.top_operational_tip_auto, resources.getString(i11));
        this.e = resources.getString(O9.f.top_operational_tip_off, resources.getString(i11));
        int i12 = tVar2.f12821a;
        int i13 = O9.f.accessibility_motion_capture_on;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.W0() == 3) {
            i13 = O9.f.motion_capture_tip_auto;
        }
        C0996g c0996g = tVar2.f12822c;
        this.mCurrentMode = i12;
        this.mItems = new ArrayList();
        if (isSupportMode(i12)) {
            if (tVar2.b == 1) {
                return;
            }
            this.b = (c0996g.h() & 4096) != 0;
            this.f11217a = false;
            List<com.android.camera.data.data.d> list = this.mItems;
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
            int i14 = O9.c.ic_new_config_motion_capture_off;
            dVar.f12793c = i14;
            dVar.e = i14;
            dVar.f12794f = i14;
            dVar.f12795g = i14;
            dVar.f12799k = i11;
            dVar.f12801m = O9.f.accessibility_motion_capture_off;
            list.add(dVar);
            List<com.android.camera.data.data.d> list2 = this.mItems;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = com.android.camera.data.data.c.VALUE_ON;
            int i15 = O9.c.ic_new_config_motion_capture_on;
            dVar2.f12793c = i15;
            dVar2.e = i15;
            dVar2.f12794f = i15;
            dVar2.f12795g = i15;
            dVar2.f12799k = i11;
            dVar2.f12801m = i13;
            list2.add(dVar2);
        }
    }

    public final int g() {
        return c4.i.f11670a.M(isSwitchOn(getCurrentMode()));
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        int i11;
        if (isEmpty()) {
            i11 = 1;
            str = com.android.camera.data.data.c.VALUE_OFF;
        } else {
            i11 = 0;
        }
        return new Pair<>(Integer.valueOf(i11), str);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_predictive_shutter_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_motion_capture_status";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigMotionCapture";
    }

    public final String h(int i10) {
        boolean zIsEmpty = isEmpty();
        String str = com.android.camera.data.data.c.VALUE_OFF;
        if (zIsEmpty) {
            return com.android.camera.data.data.c.VALUE_OFF;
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

    public final int i() {
        com.android.camera.data.data.d dVar = null;
        if (this.mItems != null && !this.mItems.isEmpty()) {
            String componentValue = getComponentValue(getCurrentMode());
            Iterator it = new ArrayList(this.mItems).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.android.camera.data.data.d dVar2 = (com.android.camera.data.data.d) it.next();
                if (componentValue.equals(dVar2.f12804p)) {
                    dVar = dVar2;
                    break;
                }
            }
        }
        if (dVar != null) {
            return dVar.f12801m;
        }
        return -1;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.W0() == 0 || !Z.a.f().O()) {
            return false;
        }
        if (i10 == 163 || i10 == 171 || i10 == 225 || i10 == 229) {
            return true;
        }
        Log.w("ComponentConfigMotionCapture", K2.j.g(i10, "mode: ", " don't support MotionCapture"), new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (isSupportMode(i10)) {
            return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
        }
        return false;
    }

    public final String j() {
        String componentValue = getComponentValue(getCurrentMode());
        componentValue.getClass();
        if (componentValue.equals(com.android.camera.data.data.c.VALUE_ON)) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.W0() == 3) {
                return this.d;
            }
            if (c3593b.e.W0() == 4) {
                return this.f11218c;
            }
        } else if (componentValue.equals(com.android.camera.data.data.c.VALUE_OFF)) {
            return this.e;
        }
        return null;
    }
}
