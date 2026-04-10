package p;

import A.C0542c0;
import java.util.List;
import t.C3360c;
import z.C3731a;

/* JADX INFO: renamed from: p.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3126d extends AbstractC3128f<C3360c> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3360c f27348i;

    public C3126d(List<C3731a<C3360c>> list) {
        super(list);
        C3360c c3360c = list.get(0).b;
        int length = c3360c != null ? c3360c.b.length : 0;
        this.f27348i = new C3360c(new float[length], new int[length]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.AbstractC3123a
    public final Object g(C3731a c3731a, float f10) {
        C3360c c3360c = (C3360c) c3731a.b;
        C3360c c3360c2 = (C3360c) c3731a.f30539c;
        C3360c c3360c3 = this.f27348i;
        c3360c3.getClass();
        int[] iArr = c3360c.b;
        int length = iArr.length;
        int[] iArr2 = c3360c2.b;
        if (length != iArr2.length) {
            StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb2.append(iArr.length);
            sb2.append(" vs ");
            throw new IllegalArgumentException(C0542c0.k(sb2, ")", iArr2.length));
        }
        for (int i10 = 0; i10 < iArr.length; i10++) {
            c3360c3.f28381a[i10] = y.f.d(c3360c.f28381a[i10], c3360c2.f28381a[i10], f10);
            c3360c3.b[i10] = Ag.a.o(f10, iArr[i10], iArr2[i10]);
        }
        return c3360c3;
    }
}
