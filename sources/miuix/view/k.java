package miuix.view;

import A.S;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26637a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26638c;

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("isFloatingMode: false, renderUnderBottomDecorations: ");
        sb2.append(this.f26637a);
        sb2.append(", ignoreLeftInset: ");
        sb2.append(this.b);
        sb2.append(", ignoreTopInset: false, ignoreRightInset: ");
        return S.j(sb2, this.f26638c, " ,ignoreBottomInset: false");
    }
}
