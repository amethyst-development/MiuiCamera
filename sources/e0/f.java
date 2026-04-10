package e0;

import A.W;
import androidx.annotation.NonNull;
import com.android.camera.data.data.t;
import j6.C2797b;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21546a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21547c;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        t tVar2 = tVar;
        this.b = tVar2.d;
        int i10 = tVar2.f12821a;
        this.mCurrentMode = i10;
        this.f21546a = h(i10);
    }

    public final boolean g(int i10) {
        if (this.f21546a) {
            return this.mParentDataItem.g("pref_speech_shutter", false);
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return String.valueOf(Boolean.FALSE);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_speech_shutter";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalSuspendShutter";
    }

    public final boolean h(int i10) {
        int i11;
        this.f21546a = false;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.N0() && ((C2797b.b() || C2797b.c()) && (((i11 = this.b) == 0 || i11 == 6 || i11 == 7 || i11 == 8) && (i10 == 163 || i10 == 171 || i10 == 173 || i10 == 184 || i10 == 205 || i10 == 188 || i10 == 175 || i10 == 185 || i10 == 167 || i10 == 228 || i10 == 187 || i10 == 191)))) {
            this.f21546a = true;
        }
        return this.f21546a;
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m("pref_speech_shutter", z4);
        aVar.b();
    }
}
