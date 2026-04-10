package e0;

import A.W;
import androidx.annotation.NonNull;
import com.android.camera.data.data.t;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.L;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21548a;
    public boolean b;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        int i10 = tVar.f12821a;
        this.f21548a = i10;
        this.b = false;
        if (i10 == 163 || i10 == 186 || i10 == 171 || i10 == 173 || i10 == 184 || i10 == 205 || i10 == 188 || L.m(i10) || i10 == 228 || i10 == 175) {
            this.b = true;
        }
        this.b = this.b;
    }

    public final boolean g() {
        if (getKey(this.f21548a).endsWith("unsupported") || !this.b) {
            return false;
        }
        return this.mParentDataItem.g("pref_camera_tap_shoot_key", false);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return (i10 == 163 || i10 == 171 || i10 == 173 || i10 == 175 || i10 == 184 || i10 == 186 || i10 == 188 || i10 == 205 || i10 == 225 || i10 == 226 || i10 == 228 || i10 == 229) ? "pref_camera_tap_shoot_key" : "pref_camera_tap_shoot_key_unsupported";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalTapShoot";
    }

    public final void h(boolean z4) {
        if (getKey(this.f21548a).endsWith("unsupported") || !this.b) {
            return;
        }
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m("pref_camera_tap_shoot_key", z4);
        aVar.b();
    }
}
