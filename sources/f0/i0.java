package f0;

import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.w0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21846a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10 = aVar.d;
        this.f21846a = i10 == 0 || i10 == 8;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
    
        if (r2 != 204) goto L12;
     */
    @Override // com.android.camera.data.data.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getKey(int i10) {
        if (i10 != 162 && i10 != 169) {
            if (i10 == 172) {
                com.android.camera.data.data.o.R(i10);
            }
            return V1.A.b(i10, new StringBuilder("pref_camera_super_eis_"));
        }
        return "pref_camera_super_eis";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningSuperEIS";
    }
}
