package k3;

import V3.InterfaceC1059a0;
import android.app.Activity;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import h2.C2674a;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import l3.C2864a;
import s0.C3291c;
import s0.C3296h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f23163a;
    public int[] e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, Rect> f23166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23167h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC1059a0 f23169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3296h f23170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Q3.a f23171l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f23164c = {30};
    public int[] d = {31, 20, 5, 11};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f23165f = {9};
    public final int[] b = {12};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2864a f23168i = g();

    public a(i iVar) {
        this.f23163a = iVar.b;
        this.f23167h = iVar.d;
        this.f23169j = iVar.f23200h;
        this.f23170k = iVar.f23201i;
        this.f23171l = iVar.f23202j;
    }

    @Override // k3.g
    public Rect a() {
        return null;
    }

    @Override // k3.g
    public boolean c() {
        return this instanceof p;
    }

    @Override // k3.g
    public boolean e(g gVar) {
        return s().equals(gVar.s());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!s().equals(aVar.s()) || !Objects.equals(d(), aVar.d()) || !Objects.equals(b(), aVar.b()) || !Objects.equals(f(), aVar.f())) {
            return false;
        }
        if (Boolean.valueOf(this.f23171l != null).equals(Boolean.valueOf(aVar.f23171l != null))) {
            return this.f23163a.equals(aVar.f23163a);
        }
        return false;
    }

    public C2864a g() {
        return new C2864a(this);
    }

    public Rect h() {
        return new Rect(this.f23163a);
    }

    public final int hashCode() {
        return ((f().hashCode() + ((b().hashCode() + ((d().hashCode() + ((s().hashCode() + (this.f23163a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f23167h;
    }

    public final int i(int i10) {
        return ((C2674a) this.f23169j).a(i10);
    }

    @NonNull
    public HashMap j() {
        HashMap map = new HashMap();
        for (int i10 : this.d) {
            map.put(Integer.valueOf(i10), f());
        }
        for (int i11 : this.e) {
            map.put(Integer.valueOf(i11), d());
        }
        for (int i12 : this.f23165f) {
            map.put(Integer.valueOf(i12), b());
        }
        for (int i13 : this.b) {
            map.put(Integer.valueOf(i13), h());
        }
        return map;
    }

    public final void k(Activity activity, h hVar, float f10, g gVar) {
        C2864a c2864a = this.f23168i;
        if (c2864a == null) {
            return;
        }
        int iOrdinal = hVar.ordinal();
        if (iOrdinal == 0) {
            for (int i10 : c2864a.a(gVar)) {
                View viewFindViewById = activity.findViewById(c2864a.f23427a.i(i10));
                if (viewFindViewById != null) {
                    viewFindViewById.setAlpha(f10);
                }
            }
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        float f11 = 1.0f - f10;
        C3291c c3291c = c2864a.b;
        a aVar = c2864a.f23427a;
        if (c3291c == null) {
            c2864a.b = C2864a.b(activity, aVar);
        }
        c2864a.e(activity, f11);
        c2864a.d(activity, f11, gVar);
        PointF pointFC = c2864a.c(activity, gVar);
        if (pointFC != null) {
            View viewFindViewById2 = activity.findViewById(aVar.i(new int[]{13}[0]));
            if ((viewFindViewById2 instanceof ViewGroup) && ((ViewGroup) viewFindViewById2).getChildCount() > 0) {
                Log.d("BaseLayoutAnimation", "updateMenu " + (pointFC.x * f11) + " x " + (pointFC.y * f11), new Object[0]);
                viewFindViewById2.setTranslationX(pointFC.x * f11);
                viewFindViewById2.setTranslationY(pointFC.y * f11);
            }
        }
        c2864a.f(activity, f11, gVar);
    }

    @CallSuper
    public void l(ActivityBase activityBase) {
        n(activityBase, this.b, h());
        n(activityBase, this.e, d());
    }

    public void m(ActivityBase activityBase) {
        int[] iArr = this.f23165f;
        for (int i10 : iArr) {
            View viewFindViewById = activityBase.findViewById(i(i10));
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        n(activityBase, iArr, b());
    }

    public final void n(Activity activity, int[] iArr, Rect rect) {
        for (int i10 : iArr) {
            View viewFindViewById = activity.findViewById(i(i10));
            if (viewFindViewById != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                Rect rect2 = this.f23163a;
                layoutParams.width = rect.equals(rect2) ? -1 : rect.width();
                layoutParams.height = rect.equals(rect2) ? -1 : rect.height();
                layoutParams.setMargins(rect.left - rect2.left, rect.top - rect2.top, rect2.right - rect.right, rect2.bottom - rect.bottom);
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
    }
}
