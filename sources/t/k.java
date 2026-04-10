package t;

import android.graphics.PointF;
import m.C2938j;
import o.InterfaceC3066b;
import s.C3285b;
import s.C3288e;

/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28415a;
    public final s.l<PointF, PointF> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3288e f28416c;
    public final C3285b d;
    public final boolean e;

    public k(String str, s.l<PointF, PointF> lVar, C3288e c3288e, C3285b c3285b, boolean z4) {
        this.f28415a = str;
        this.b = lVar;
        this.f28416c = c3288e;
        this.d = c3285b;
        this.e = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new o.n(c2938j, bVar, this);
    }

    public final String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.f28416c + '}';
    }
}
