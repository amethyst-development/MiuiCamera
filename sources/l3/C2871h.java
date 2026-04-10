package l3;

import android.app.Activity;
import android.graphics.PointF;
import android.view.View;
import k3.k;
import s0.C3291c;

/* JADX INFO: renamed from: l3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2871h extends C2864a {
    @Override // l3.C2864a
    public final int[] a(k3.g gVar) {
        int iOrdinal = gVar.s().ordinal();
        return iOrdinal != 1 ? iOrdinal != 8 ? super.a(gVar) : new int[]{20, 21, 22, 1, 2} : new int[]{20, 21, 22, 2};
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[ORIG_RETURN, RETURN] */
    @Override // l3.C2864a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Activity activity, float f10, k3.g gVar) {
        PointF pointF;
        int iQ;
        C3291c c3291cB = C2864a.b(activity, gVar);
        if (gVar.s() == k.b) {
            iQ = this.b.b.q() - c3291cB.b.q();
        } else {
            if (gVar.s() != k.f23208i) {
                pointF = null;
                if (pointF == null) {
                    int iOrdinal = gVar.s().ordinal();
                    for (int i10 : iOrdinal != 1 ? iOrdinal != 8 ? super.a(gVar) : new int[]{6, 4} : new int[]{2, 6, 1, 7, 4}) {
                        View viewFindViewById = activity.findViewById(this.f23427a.i(i10));
                        viewFindViewById.setTranslationX(pointF.x * f10);
                        viewFindViewById.setTranslationY(pointF.y * f10);
                    }
                    return;
                }
                return;
            }
            iQ = -this.b.b.w();
        }
        pointF = this.f23428c;
        pointF.set(0.0f, iQ);
        if (pointF == null) {
        }
    }
}
