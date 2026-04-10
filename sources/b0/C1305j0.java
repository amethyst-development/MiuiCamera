package b0;

import P5.C0998h;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: b0.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1305j0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RectF f11296a;
    public boolean b;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        this.b = false;
        if (isSupportMode(tVar2.f12821a)) {
            this.b = C0998h.R2(tVar2.f12822c);
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b();
        return Float.toString(1.5f);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.viewfinder_display_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_street_viewfinder";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigViewfinder";
    }

    @Override // com.android.camera.data.data.c
    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public final boolean isSupportMode(int i10) {
        return i10 == 225 || i10 == 229;
    }
}
