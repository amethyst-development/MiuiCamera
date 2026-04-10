package l3;

import android.app.Activity;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import s0.C3291c;
import s0.InterfaceC3298j;

/* JADX INFO: renamed from: l3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2867d extends C2864a {
    @Override // l3.C2864a
    public final PointF c(Activity activity, k3.g gVar) {
        if (gVar.s().ordinal() != 2) {
            return null;
        }
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(Rb.a.top_menu_item_height) * 4;
        C3291c c3291c = this.b;
        int iS = c3291c.f28094a.b - c3291c.b.s();
        Rect rectC = this.b.b.C(13);
        int iWidth = ((rectC.width() - dimensionPixelSize) / 2) + rectC.left;
        C3291c c3291cB = C2864a.b(activity, gVar);
        int i10 = c3291cB.f28094a.b;
        InterfaceC3298j interfaceC3298j = c3291cB.b;
        int iS2 = i10 - interfaceC3298j.s();
        int i11 = interfaceC3298j.E().left;
        PointF pointF = this.f23428c;
        pointF.set((((interfaceC3298j.E().width() - dimensionPixelSize) / 2) + i11) - iWidth, iS2 - iS);
        return pointF;
    }

    @Override // l3.C2864a
    public final void d(Activity activity, float f10, k3.g gVar) {
        PointF pointF;
        int iOrdinal = gVar.s().ordinal();
        k3.a aVar = this.f23427a;
        if (iOrdinal != 2) {
            pointF = null;
        } else {
            int iWidth = aVar.f23163a.width() >> 1;
            Rect rect = aVar.f23163a;
            int iHeight = (rect.height() + rect.bottom) - this.b.L(0, true).bottom;
            int iWidth2 = rect.left + ((rect.width() - iWidth) >> 1);
            int i10 = rect.top + iHeight;
            Rect rectD = aVar.d();
            float f11 = iWidth2 - rectD.left;
            float f12 = i10 - rectD.bottom;
            pointF = this.f23428c;
            pointF.set(f11, f12);
        }
        if (pointF != null) {
            int[] iArr = {2, 1, 7, 6, 4};
            for (int i11 = 0; i11 < 5; i11++) {
                View viewFindViewById = activity.findViewById(aVar.i(iArr[i11]));
                viewFindViewById.setTranslationX(pointF.x * f10);
                viewFindViewById.setTranslationY(pointF.y * f10);
            }
        }
    }

    @Override // l3.C2864a
    public final void f(Activity activity, float f10, k3.g gVar) {
        PointF pointF;
        if (gVar.s().ordinal() != 2) {
            pointF = null;
        } else {
            int iE = this.b.b.e();
            int I10 = this.b.b.I();
            InterfaceC3298j interfaceC3298j = C2864a.b(activity, gVar).b;
            int iE2 = interfaceC3298j.e();
            int I11 = interfaceC3298j.I();
            float fJ = this.b.b.j(activity) - interfaceC3298j.j(activity);
            float f11 = (((I11 / 2.0f) + iE2) - iE) - (I10 / 2.0f);
            PointF pointF2 = this.f23428c;
            pointF2.set(fJ, f11);
            pointF = pointF2;
        }
        if (pointF != null) {
            int[] iArr = {1, 11};
            for (int i10 = 0; i10 < 2; i10++) {
                View viewFindViewById = activity.findViewById(this.f23427a.i(iArr[i10]));
                viewFindViewById.setTranslationX(pointF.x * f10);
                viewFindViewById.setTranslationY(pointF.y * f10);
            }
        }
    }
}
