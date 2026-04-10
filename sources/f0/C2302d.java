package f0;

import androidx.annotation.NonNull;
import f0.w0;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: f0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2302d extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21787a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10 = aVar.d;
        this.f21787a = i10 == 0 || i10 == 8;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_ai_audio_single";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningAiAudioSingle";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b() && i10 == 162 && this.f21787a) {
            return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
        }
        return false;
    }
}
