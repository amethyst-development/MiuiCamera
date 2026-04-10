package l3;

import android.app.Activity;
import android.graphics.PointF;
import android.view.View;
import s0.C3291c;

/* JADX INFO: renamed from: l3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2869f extends C2864a {
    @Override // l3.C2864a
    public final int[] a(k3.g gVar) {
        int iOrdinal = gVar.s().ordinal();
        return iOrdinal != 8 ? iOrdinal != 9 ? super.a(gVar) : new int[]{20, 21, 22, 2} : new int[]{20, 21, 22, 1};
    }

    @Override // l3.C2864a
    public final void d(Activity activity, float f10, k3.g gVar) {
        PointF pointF;
        C3291c c3291cB = C2864a.b(activity, gVar);
        int iOrdinal = gVar.s().ordinal();
        if (iOrdinal == 8 || iOrdinal == 9) {
            int iQ = this.b.b.q() - c3291cB.b.q();
            pointF = this.f23428c;
            pointF.set(0.0f, iQ);
        } else {
            pointF = null;
        }
        if (pointF != null) {
            int iOrdinal2 = gVar.s().ordinal();
            for (int i10 : (iOrdinal2 == 8 || iOrdinal2 == 9) ? new int[]{2, 6, 1, 7, 4} : super.a(gVar)) {
                View viewFindViewById = activity.findViewById(this.f23427a.i(i10));
                viewFindViewById.setTranslationX(pointF.x * f10);
                viewFindViewById.setTranslationY(pointF.y * f10);
            }
        }
    }
}
