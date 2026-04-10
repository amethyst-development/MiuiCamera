package t;

import android.graphics.PointF;
import m.C2938j;
import o.C3069e;
import o.InterfaceC3066b;
import s.C3288e;

/* JADX INFO: renamed from: t.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3358a implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28379a;
    public final s.l<PointF, PointF> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3288e f28380c;
    public final boolean d;
    public final boolean e;

    public C3358a(String str, s.l<PointF, PointF> lVar, C3288e c3288e, boolean z4, boolean z7) {
        this.f28379a = str;
        this.b = lVar;
        this.f28380c = c3288e;
        this.d = z4;
        this.e = z7;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new C3069e(c2938j, bVar, this);
    }
}
