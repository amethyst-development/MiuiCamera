package p;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import p.AbstractC3123a;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AbstractC3123a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f27359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3125c f27360j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3125c f27361k;

    public l(C3125c c3125c, C3125c c3125c2) {
        super(Collections.emptyList());
        this.f27359i = new PointF();
        this.f27360j = c3125c;
        this.f27361k = c3125c2;
        i(this.d);
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // p.AbstractC3123a
    public final PointF f() {
        return this.f27359i;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [z.a, float] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // p.AbstractC3123a
    public final PointF g(C3731a<PointF> c3731a, float f10) {
        return this.f27359i;
    }

    @Override // p.AbstractC3123a
    public final void i(float f10) {
        C3125c c3125c = this.f27360j;
        c3125c.i(f10);
        C3125c c3125c2 = this.f27361k;
        c3125c2.i(f10);
        this.f27359i.set(c3125c.f().floatValue(), c3125c2.f().floatValue());
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f27340a;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((AbstractC3123a.InterfaceC0375a) arrayList.get(i10)).d();
            i10++;
        }
    }
}
