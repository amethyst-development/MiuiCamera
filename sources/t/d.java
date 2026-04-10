package t;

import android.graphics.Path;
import m.C2938j;
import o.C3071g;
import o.InterfaceC3066b;
import s.C3286c;
import s.C3287d;
import s.C3288e;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28382a;
    public final Path.FillType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3286c f28383c;
    public final C3287d d;
    public final C3288e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3288e f28384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f28385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28386h;

    public d(String str, f fVar, Path.FillType fillType, C3286c c3286c, C3287d c3287d, C3288e c3288e, C3288e c3288e2, boolean z4) {
        this.f28382a = fVar;
        this.b = fillType;
        this.f28383c = c3286c;
        this.d = c3287d;
        this.e = c3288e;
        this.f28384f = c3288e2;
        this.f28385g = str;
        this.f28386h = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new C3071g(c2938j, bVar, this);
    }
}
