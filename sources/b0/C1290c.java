package b0;

import P5.C0996g;
import P5.C0998h;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: b0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1290c extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseBooleanArray f11260a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        ArrayList arrayList = new ArrayList();
        if (isSupportMode(tVar2.f12821a)) {
            int i10 = tVar2.b;
            C0996g c0996g = tVar2.f12822c;
            int i11 = tVar2.d;
            if ((!C0998h.b2(c0996g) || i11 == 0) && i10 == 0) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.M2()) {
                    com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                    dVar.d = -1;
                    dVar.e = -1;
                    dVar.f12797i = -1;
                    dVar.f12798j = -1;
                    dVar.f12814z = 0;
                    dVar.f12804p = "on";
                    int i12 = O9.c.ic_new_ai_scene_off_mm;
                    dVar.f12793c = i12;
                    dVar.f12794f = i12;
                    dVar.f12799k = O9.f.accessibility_ai_scene_on;
                    arrayList.add(dVar);
                }
            }
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    public final boolean g(int i10) {
        if (i10 == 175 && com.android.camera.data.data.h.j0()) {
            return true;
        }
        if (isEmpty()) {
            return false;
        }
        if (this.f11260a == null) {
            this.f11260a = new SparseBooleanArray();
        }
        if (this.f11260a.get(i10)) {
            return false;
        }
        return this.mParentDataItem.g("pref_camera_ai_scene_mode_key", false);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_ai_scene_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigAi";
    }

    public final void h(int i10, T9.a aVar) {
        j(i10, false);
        if (this.mParentDataItem.g("pref_camera_ai_scene_mode_key", false)) {
            aVar.r("pref_camera_ai_scene_mode_key");
        }
    }

    public final void i(int i10, boolean z4) {
        j(i10, false);
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m("pref_camera_ai_scene_mode_key", z4);
        aVar.b();
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 == 163) {
            return true;
        }
        if (i10 != 171) {
            return i10 == 205;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return false;
    }

    public final void j(int i10, boolean z4) {
        if (this.f11260a == null) {
            this.f11260a = new SparseBooleanArray();
        }
        this.f11260a.put(i10, z4);
    }
}
