package f0;

import A.C0644w3;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.w0;
import j6.C2797b;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class g0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21842a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10 = aVar.f12821a;
        this.f21842a = false;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.N0() && ((C2797b.b() || C2797b.c()) && Z.a.f().O() && (i10 == 163 || i10 == 171 || i10 == 173 || i10 == 184 || i10 == 205 || i10 == 188 || i10 == 175 || i10 == 185 || i10 == 167 || i10 == 228 || i10 == 187))) {
            this.f21842a = true;
        }
        this.f21842a = this.f21842a;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.speech_shutter_tip;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(A.W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return (i10 == 163 || i10 == 167 || i10 == 171 || i10 == 173 || i10 == 175 || i10 == 184 || i10 == 191 || i10 == 205) ? "pref_speech_shutter" : i10 != 226 ? (i10 == 228 || i10 == 187 || i10 == 188) ? "pref_speech_shutter" : "pref_speech_shutter_unsupported" : C0644w3.i("pref_speech_shutter_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningSpeechShutter";
    }
}
