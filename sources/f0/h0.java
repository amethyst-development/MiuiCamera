package f0;

import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.w0;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21844a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10 = aVar.d;
        this.f21844a = i10 == 0 || i10 == 8;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return Boolean.toString(false);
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

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return (i10 == 162 || i10 == 169) ? "pref_video_subtitle_key" : V1.A.b(i10, new StringBuilder("pref_video_subtitle_key_"));
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningSubtitle";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.P0()) {
            return false;
        }
        if ((i10 == 162 || i10 == 214 || i10 == 227) && this.f21844a) {
            return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
        }
        return false;
    }
}
