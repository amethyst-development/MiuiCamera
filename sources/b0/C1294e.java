package b0;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: b0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1294e extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final /* bridge */ /* synthetic */ void c(com.android.camera.data.data.t tVar) {
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.beauty_extra_ai;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return Collections.emptyList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_ai_beauty_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigAiBeauty";
    }
}
