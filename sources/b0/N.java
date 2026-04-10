package b0;

import android.util.SparseBooleanArray;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.Collections;
import java.util.List;
import s0.C3290b;
import w9.C3596a;

/* JADX INFO: loaded from: classes.dex */
public final class N extends com.android.camera.data.data.c implements com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseBooleanArray f11220a;

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        SparseBooleanArray sparseBooleanArray = this.f11220a;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.clear();
        }
    }

    public final boolean g(int i10) {
        C3596a c3596a;
        f0.b0 b0Var = (f0.b0) Z.a.i().v(f0.b0.class);
        if (i10 == 171 && (((c3596a = b0Var.f21786a) == null || c3596a.f29879l == 0) && com.android.camera.data.data.v.D())) {
            return true;
        }
        SparseBooleanArray sparseBooleanArray = this.f11220a;
        if (sparseBooleanArray == null) {
            return false;
        }
        if (C3290b.Y()) {
            i10 = -i10;
        }
        return sparseBooleanArray.get(i10);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return "i:0";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_beauty;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return Collections.emptyList();
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return (i10 == 161 || i10 == 162 || i10 == 169) ? "pref_old_beautify_level_key_video" : "pref_old_beautify_level_key_capture";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigMutexBeauty";
    }

    public final void h(int i10, boolean z4) {
        if (this.f11220a == null) {
            this.f11220a = new SparseBooleanArray();
        }
        SparseBooleanArray sparseBooleanArray = this.f11220a;
        if (C3290b.Y()) {
            i10 = -i10;
        }
        sparseBooleanArray.put(i10, z4);
    }
}
