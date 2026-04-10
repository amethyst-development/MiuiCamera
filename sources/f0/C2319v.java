package f0;

import P5.C0998h;
import androidx.annotation.NonNull;
import f0.w0;
import java.util.List;

/* JADX INFO: renamed from: f0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2319v extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21977a;
    public boolean b;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        boolean z4 = false;
        if (isSupportMode(aVar2.f12821a)) {
            if ((isSupportMode(aVar2.f12821a) && aVar2.b == 0 && C0998h.t3(F3.f.T().P())) ? this.b : false) {
                z4 = true;
            }
        }
        this.f21977a = z4;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return String.valueOf(false);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pro_color_mode;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_color_enhance";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningColorEnhance";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 163;
    }
}
