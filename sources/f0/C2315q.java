package f0;

import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import f0.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: f0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2315q extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.data.data.d[] f21910a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10 = aVar.f12821a;
        if (this.mItems == null) {
            this.mItems = new ArrayList();
        } else {
            this.mItems.clear();
        }
        if (i10 == 227) {
            com.android.camera.data.data.d[] dVarArr = this.f21910a;
            if (dVarArr == null) {
                this.mIsDisplayStringFromResourceId = false;
                this.mIsKeepValueWhenDisabled = true;
                ArrayList arrayList = new ArrayList();
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "10";
                dVar.f12802n = "0.5x";
                com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
                dVarB.f12793c = -1;
                dVarB.d = -1;
                dVarB.e = -1;
                dVarB.f12794f = -1;
                dVarB.f12797i = -1;
                dVarB.f12798j = -1;
                dVarB.f12799k = -1;
                dVarB.f12814z = 0;
                dVarB.f12804p = "5";
                dVarB.f12802n = "1x";
                com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVarB);
                dVarB2.f12793c = -1;
                dVarB2.d = -1;
                dVarB2.e = -1;
                dVarB2.f12794f = -1;
                dVarB2.f12797i = -1;
                dVarB2.f12798j = -1;
                dVarB2.f12799k = -1;
                dVarB2.f12814z = 0;
                dVarB2.f12804p = "2.5";
                dVarB2.f12802n = "2x";
                arrayList.add(dVarB2);
                dVarArr = (com.android.camera.data.data.d[]) arrayList.toArray(new com.android.camera.data.data.d[arrayList.size()]);
                this.f21910a = dVarArr;
            }
            for (com.android.camera.data.data.d dVar2 : dVarArr) {
                this.mItems.add(dVar2);
            }
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.d(this.TAG, "checkValueValid: invalid value!", new Object[0]);
        return false;
    }

    public final ArrayList g() {
        ArrayList arrayList = new ArrayList();
        Iterator<com.android.camera.data.data.d> it = this.mItems.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f12802n);
        }
        return arrayList;
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.pref_camera_fastmotion_speed;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return "5";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_fastmotion_speed;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_cinematic_dolly_zoom_speed";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningCinematicDollyZoomSpeed";
    }

    public final String h() {
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (dVar.f12804p.equals("5")) {
                return dVar.f12802n;
            }
        }
        return null;
    }

    public final String i(String str) {
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (dVar.f12802n.equals(str)) {
                return dVar.f12804p;
            }
        }
        return "5";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, "5");
    }
}
