package q2;

import A.C0554e2;
import A.J;
import V3.B;
import V3.R0;
import com.android.camera.log.LogK;

/* JADX INFO: renamed from: q2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3173a implements InterfaceC3174b {
    @Override // q2.InterfaceC3174b
    public final void b(int i10, String str) {
        LogK.i("DefaultSlideSwitch", "onSlideSwitch: " + i10 + " | " + str);
        B.impl().ifPresent(new C0554e2(i10, str));
    }

    @Override // q2.InterfaceC3174b
    public final boolean s() {
        return !((Boolean) R0.impl().map(new J(22)).orElse(Boolean.FALSE)).booleanValue();
    }
}
