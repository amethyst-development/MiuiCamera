package e0;

import A.W;
import androidx.annotation.NonNull;
import b0.C1291c0;
import b0.C1292d;
import b0.C1298g;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import defpackage.C0491;
import defpackage.C0527;
import j4.C2792a;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: e0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2250a extends com.android.camera.data.data.c {
    @JacocoForceIgnore
    public static boolean h(int i10) {
        if (i10 != 162) {
            if (i10 == 164 || i10 == 180) {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (!c3593b.b0() || !c3593b.M0()) {
                    if (!c3593b.b0()) {
                        return false;
                    }
                    C0491 c0491 = c3593b.e;
                    c0491.getClass();
                    if (c0491 instanceof C0527) {
                        return false;
                    }
                }
                return true;
            }
            if (i10 != 227) {
                return false;
            }
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.b0();
    }

    public final boolean g(int i10) {
        int iG;
        if (!h(i10)) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.b0() || !Z.a.f().O() || v.T() || com.android.camera.data.data.j.c0(i10) || v.C(i10) || com.android.camera.data.data.h.A0(i10) || v.P(i10) || com.android.camera.data.data.h.p0(i10, null) || v.r(i10) || ((i10 == 180 && ((C1298g) Z.a.a().v(C1298g.class)).isSwitchOn(i10)) || ((i10 == 180 && ((C1292d) Z.a.a().v(C1292d.class)).isSwitchOn(i10)) || ((i10 != 227 && (((iG = com.android.camera.data.data.j.g(i10)) > 0 && ((C1291c0) Z.a.a().v(C1291c0.class)).h(iG)) || com.android.camera.data.data.h.e1() || v.g0())) || C2792a.g())))) {
            return false;
        }
        return isSwitchOn(i10);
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
        return "pref_ai_audio_focus";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalAiAudio";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (h(i10)) {
            return this.mParentDataItem.g("pref_ai_audio_focus", false);
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        if (h(i10)) {
            T9.a aVar = this.mParentDataItem;
            aVar.f();
            aVar.m("pref_ai_audio_focus", z4);
            aVar.b();
        }
    }
}
