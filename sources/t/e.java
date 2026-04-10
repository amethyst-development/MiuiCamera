package t;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import m.C2938j;
import o.C3072h;
import o.InterfaceC3066b;
import s.C3285b;
import s.C3286c;
import s.C3287d;
import s.C3288e;
import t.q;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28387a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3286c f28388c;
    public final C3287d d;
    public final C3288e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3288e f28389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3285b f28390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q.a f28391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q.b f28392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f28393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f28394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final C3285b f28395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f28396m;

    public e(String str, f fVar, C3286c c3286c, C3287d c3287d, C3288e c3288e, C3288e c3288e2, C3285b c3285b, q.a aVar, q.b bVar, float f10, ArrayList arrayList, @Nullable C3285b c3285b2, boolean z4) {
        this.f28387a = str;
        this.b = fVar;
        this.f28388c = c3286c;
        this.d = c3287d;
        this.e = c3288e;
        this.f28389f = c3288e2;
        this.f28390g = c3285b;
        this.f28391h = aVar;
        this.f28392i = bVar;
        this.f28393j = f10;
        this.f28394k = arrayList;
        this.f28395l = c3285b2;
        this.f28396m = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new C3072h(c2938j, bVar, this);
    }
}
