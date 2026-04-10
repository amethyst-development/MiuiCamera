package s;

import android.graphics.PointF;
import java.util.List;
import p.AbstractC3123a;
import p.C3125c;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class h implements l<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3285b f28082a;
    public final C3285b b;

    public h(C3285b c3285b, C3285b c3285b2) {
        this.f28082a = c3285b;
        this.b = c3285b2;
    }

    @Override // s.l
    public final AbstractC3123a<PointF, PointF> a() {
        return new p.l((C3125c) this.f28082a.a(), (C3125c) this.b.a());
    }

    @Override // s.l
    public final List<C3731a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // s.l
    public final boolean isStatic() {
        return this.f28082a.isStatic() && this.b.isStatic();
    }
}
