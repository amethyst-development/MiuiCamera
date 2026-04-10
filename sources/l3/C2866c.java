package l3;

import android.app.Activity;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import k3.k;
import s0.C3291c;
import s0.InterfaceC3298j;

/* JADX INFO: renamed from: l3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2866c extends C2864a {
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
        k kVarS = gVar.s();
        k kVar = k.e;
        k3.a aVar = this.f23427a;
        if (kVarS == kVar) {
            k3.f fVar = (k3.f) gVar;
            Rect rectD = aVar.d();
            float dimension = activity.getResources().getDimension(Rb.a.bottom_action_top_margin_laptop) + (Math.round(C2864a.b(activity, gVar).b.s() * 0.7f) / 2.0f);
            float fRound = (Math.round(this.b.b.s() * 0.7f) / 2.0f) + this.b.b.m();
            Rect rect = fVar.f23189q;
            float f11 = rectD.left;
            pointF = this.f23428c;
            pointF.set(((rect.width() / 2.0f) + rect.left) - ((rectD.width() / 2.0f) + f11), fRound - dimension);
        } else {
            pointF = null;
        }
        if (pointF != null) {
            View viewFindViewById = activity.findViewById(aVar.i(new int[]{1}[0]));
            viewFindViewById.setTranslationX(pointF.x * f10);
            viewFindViewById.setTranslationY(f10 * pointF.y);
        }
    }
}
