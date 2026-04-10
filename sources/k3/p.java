package k3;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import java.util.HashMap;
import l3.C2864a;
import l3.C2871h;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f23229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f23230n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f23231o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f23232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f23233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int[] f23234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f23235s;

    public p(i iVar) {
        super(iVar);
        Rect rect = this.f23163a;
        int i10 = rect.left;
        int iCenterY = rect.centerY();
        this.f23229m = new Rect(i10, iCenterY, this.f23163a.width() + i10, (this.f23163a.height() >> 1) + iCenterY);
        this.f23231o = new Rect(this.f23163a);
        this.f23230n = new Rect(this.f23163a);
        Rect rect2 = this.f23163a;
        int i11 = rect2.left;
        int i12 = rect2.top;
        this.f23232p = new Rect(i11, i12, rect2.width() + i11, (this.f23163a.height() >> 1) + i12);
        Rect rect3 = this.f23163a;
        int i13 = rect3.left;
        int iCenterY2 = rect3.centerY();
        this.f23233q = new Rect(i13, iCenterY2, this.f23163a.width() + i13, (this.f23163a.height() >> 1) + iCenterY2);
        this.e = new int[]{1, 2, 11};
        this.f23234r = new int[]{21, 13};
        this.f23235s = new int[]{7, 6, 4, 22, 32};
    }

    @Override // k3.g
    public final Rect b() {
        return this.f23230n;
    }

    @Override // k3.g
    public final Rect d() {
        return this.f23231o;
    }

    @Override // k3.g
    public final Rect f() {
        return this.f23229m;
    }

    @Override // k3.a
    public final C2864a g() {
        return new C2871h(this);
    }

    @Override // k3.a
    @NonNull
    public final HashMap j() {
        HashMap mapJ = super.j();
        for (int i10 : this.f23234r) {
            mapJ.put(Integer.valueOf(i10), this.f23232p);
        }
        for (int i11 : this.f23235s) {
            mapJ.put(Integer.valueOf(i11), this.f23233q);
        }
        return mapJ;
    }

    @Override // k3.a
    public final void l(ActivityBase activityBase) {
        super.l(activityBase);
        n(activityBase, this.f23234r, this.f23232p);
        n(activityBase, this.f23235s, this.f23233q);
    }

    @Override // k3.a
    public final void m(ActivityBase activityBase) {
        for (int i10 : this.f23165f) {
            View viewFindViewById = activityBase.findViewById(i(i10));
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    @Override // k3.g
    public final k s() {
        return k.f23209j;
    }
}
