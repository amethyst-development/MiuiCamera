package f0;

import A.C0644w3;
import A3.s2;
import android.util.Pair;
import androidx.annotation.NonNull;
import f0.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends T implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21775a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21776c;
    public boolean d;
    public String e;

    public Y(s0 s0Var) {
        super(s0Var);
        this.f21775a = 0;
        this.b = false;
        this.f21776c = com.android.camera.data.data.c.VALUE_OFF;
        this.e = com.android.camera.data.data.c.VALUE_OFF;
        this.mParentDataItem = s0Var;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        ArrayList arrayList = new ArrayList();
        boolean zT = s2.t(aVar.f12821a, Z.a.f().K(), Z.a.f().O());
        this.d = zT;
        if (zT) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
            int i10 = O9.c.ic_config_super_macro_mode;
            dVar.f12793c = i10;
            dVar.e = i10;
            dVar.f12794f = i10;
            dVar.f12795g = c4.i.f11670a.O();
            dVar.f12799k = g();
            arrayList.add(dVar);
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // f0.T
    public final int g() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.Y();
        return O9.f.macro_mode;
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        return !this.d ? new Pair<>(1, str) : new Pair<>(0, str);
    }

    @Override // f0.T, com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.f21776c;
    }

    @Override // f0.T, com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.macro_mode;
    }

    @Override // f0.T, com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // f0.T, com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 169) {
            StringBuilder sb2 = new StringBuilder("pref_camera_macro_scene_mode_key_");
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.h1();
            sb2.append(i10);
            return sb2.toString();
        }
        if (i10 != 172) {
            return C0644w3.i("pref_camera_macro_scene_mode_key_", i10);
        }
        StringBuilder sb3 = new StringBuilder("pref_camera_macro_scene_mode_key_");
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b1(Z.a.f().z());
        sb3.append(i10);
        return sb3.toString();
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        String componentValue = getComponentValue(i10);
        if (!componentValue.equals(str)) {
            this.e = componentValue;
        }
        super.setComponentValue(i10, str);
    }
}
