package b0;

import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1298g extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pre_audio_gain_adjust;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return new ArrayList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 180 ? "pref_audio_gain" : "pref_audio_gain_pro" : "pref_audio_gain_cine";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigAudioGain";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !SessionDescription.SUPPORTED_SDP_VERSION.equals(getComponentValue(i10));
    }
}
