package f0;

import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f0.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2294G extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<com.android.camera.data.data.d> f21763a;
    public String b;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final /* bridge */ /* synthetic */ void c(w0.a aVar) {
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.f21763a;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return "pref_fast_motion_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningFastMotion";
    }
}
