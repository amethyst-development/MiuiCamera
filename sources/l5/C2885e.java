package l5;

import h5.AbstractC2686c;
import java.util.Iterator;

/* JADX INFO: renamed from: l5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2885e extends Ui.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2882b f23690a;

    public C2885e(C2882b c2882b) {
        this.f23690a = c2882b;
    }

    @Override // Ui.e, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float f11 = f10 * f10 * f10;
        C2882b c2882b = this.f23690a;
        c2882b.d.n(f11);
        Iterator it = c2882b.f23663k.iterator();
        while (it.hasNext()) {
            ((AbstractC2686c) it.next()).n(f11);
        }
        c2882b.invalidateSelf();
        return f11;
    }
}
