package e0;

import A.W;
import androidx.annotation.NonNull;
import com.android.camera.data.data.t;
import java.util.List;
import s0.C3299k;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21545a;
    public boolean b;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        t tVar2 = tVar;
        boolean z4 = false;
        boolean z7 = tVar2.b == 1 && Z.a.f().K();
        boolean z10 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.C3() && isSupportMode(tVar2.f12821a) && (z7 || com.android.camera.data.data.h.o0())) {
            z4 = true;
        }
        this.f21545a = z4;
    }

    public final boolean g() {
        return this.f21545a && this.mParentDataItem.g("pref_hand_gesture", C3299k.c());
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return String.valueOf(false);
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
        return "pref_hand_gesture";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalHandGestureShutter";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 163 || i10 == 171 || i10 == 175 || i10 == 205 || i10 == 228;
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m("pref_hand_gesture", z4);
        aVar.b();
    }
}
