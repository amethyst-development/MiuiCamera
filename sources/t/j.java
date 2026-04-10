package t;

import android.graphics.PointF;
import m.C2938j;
import o.InterfaceC3066b;
import s.C3285b;

/* JADX INFO: loaded from: classes.dex */
public final class j implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28408a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3285b f28409c;
    public final s.l<PointF, PointF> d;
    public final C3285b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3285b f28410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3285b f28411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3285b f28412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3285b f28413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f28414j;

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ljava/lang/Object;Ls/b;Ls/l<Landroid/graphics/PointF;Landroid/graphics/PointF;>;Ls/b;Ls/b;Ls/b;Ls/b;Ls/b;Z)V */
    public j(String str, int i10, C3285b c3285b, s.l lVar, C3285b c3285b2, C3285b c3285b3, C3285b c3285b4, C3285b c3285b5, C3285b c3285b6, boolean z4) {
        this.f28408a = str;
        this.b = i10;
        this.f28409c = c3285b;
        this.d = lVar;
        this.e = c3285b2;
        this.f28410f = c3285b3;
        this.f28411g = c3285b4;
        this.f28412h = c3285b5;
        this.f28413i = c3285b6;
        this.f28414j = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new o.m(c2938j, bVar, this);
    }
}
