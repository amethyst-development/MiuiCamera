package f0;

import android.graphics.Point;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import f0.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2320w extends com.android.camera.data.data.c implements w0, com.android.camera.data.data.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21981a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<Point> f21982c;

    public C2320w(s0 s0Var) {
        super(s0Var);
        this.f21981a = true;
        this.f21982c = new SparseArray<>();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10 = aVar.f12821a;
        this.b = i10 == 224;
        if (i10 != 224) {
            this.f21982c.clear();
        }
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        reset(((com.android.camera.data.data.a) obj).f12781a);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_ON;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return new ArrayList(0);
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_cosmetic_mirror_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningCosmeticMirror";
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        super.reset(i10);
        this.f21981a = true;
    }
}
