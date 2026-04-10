package l3;

import android.app.Activity;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import s0.InterfaceC3298j;

/* JADX INFO: renamed from: l3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2868e extends C2864a {
    @Override // l3.C2864a
    public final void d(Activity activity, float f10, k3.g gVar) {
        int iOrdinal = gVar.s().ordinal();
        PointF pointF = this.f23428c;
        k3.a aVar = this.f23427a;
        if (iOrdinal == 2) {
            pointF.set(C2864a.b(activity, gVar).L(4, true).right - this.b.f28094a.f28111a, 0);
        } else if (iOrdinal != 7) {
            pointF = null;
        } else {
            Rect rectD = gVar.d();
            Rect rect = ((k3.f) aVar).f23189q;
            InterfaceC3298j interfaceC3298j = C2864a.b(activity, gVar).b;
            pointF.set(((rectD.width() / 2.0f) + rectD.left) - ((rect.width() / 2.0f) + rect.left), (activity.getResources().getDimension(Rb.a.bottom_action_top_margin_laptop) + (Math.round(this.b.b.s() * 0.7f) / 2.0f)) - ((Math.round(interfaceC3298j.s() * 0.7f) / 2.0f) + interfaceC3298j.m()));
        }
        if (pointF != null) {
            int iOrdinal2 = gVar.s().ordinal();
            for (int i10 : iOrdinal2 != 2 ? iOrdinal2 != 7 ? new int[0] : new int[]{1} : new int[]{2}) {
                View viewFindViewById = activity.findViewById(aVar.i(i10));
                viewFindViewById.setTranslationX(pointF.x * f10);
                viewFindViewById.setTranslationY(pointF.y * f10);
            }
        }
    }

    @Override // l3.C2864a
    public final void e(Activity activity, float f10) {
        View viewFindViewById = activity.findViewById(this.f23427a.i(9));
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setTranslationX(0.0f);
    }
}
