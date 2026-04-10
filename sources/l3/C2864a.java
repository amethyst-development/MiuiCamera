package l3;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import s0.C3291c;
import s0.C3294f;
import s0.C3295g;

/* JADX INFO: renamed from: l3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2864a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k3.a f23427a;
    public C3291c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f23428c = new PointF();

    public C2864a(k3.a aVar) {
        this.f23427a = aVar;
    }

    public static C3291c b(Context context, k3.g gVar) {
        C3295g c3295gA = C3294f.a(context, C3294f.f28101g, C3294f.f28100f, gVar);
        return new C3291c(c3295gA, ((k3.a) gVar).f23170k.a(c3295gA));
    }

    public int[] a(k3.g gVar) {
        return new int[]{1, 2, 4, 5, 6, 7, 9, 11, 12, 13, 20, 21, 22};
    }

    public PointF c(Activity activity, k3.g gVar) {
        return null;
    }

    public void d(Activity activity, float f10, k3.g gVar) {
    }

    public void e(Activity activity, float f10) {
        k3.a aVar = this.f23427a;
        View viewFindViewById = activity.findViewById(aVar.i(9));
        if (viewFindViewById == null) {
            return;
        }
        Rect rectB = aVar.b();
        Rect rectF = aVar.f();
        viewFindViewById.setTranslationX(f10 * (rectB.left >= rectF.right ? rectB.width() : r1 - rectB.width()));
    }

    public void f(Activity activity, float f10, k3.g gVar) {
    }
}
