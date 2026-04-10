package t;

import A.Q;
import android.graphics.Path;
import androidx.annotation.Nullable;
import m.C2938j;
import o.C3070f;
import o.InterfaceC3066b;
import s.C3284a;
import s.C3287d;

/* JADX INFO: loaded from: classes.dex */
public final class n implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28421a;
    public final Path.FillType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28422c;

    @Nullable
    public final C3284a d;

    @Nullable
    public final C3287d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28423f;

    public n(String str, boolean z4, Path.FillType fillType, @Nullable C3284a c3284a, @Nullable C3287d c3287d, boolean z7) {
        this.f28422c = str;
        this.f28421a = z4;
        this.b = fillType;
        this.d = c3284a;
        this.e = c3287d;
        this.f28423f = z7;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new C3070f(c2938j, bVar, this);
    }

    public final String toString() {
        return Q.g(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f28421a, '}');
    }
}
