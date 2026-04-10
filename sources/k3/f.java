package k3;

import android.content.res.Resources;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import java.util.HashMap;
import l3.C2864a;
import l3.C2868e;

/* JADX INFO: loaded from: classes2.dex */
public class f extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f23185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f23186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f23187o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f23188p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f23189q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f23190r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f23191s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f23192t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f23193u;

    public f(i iVar) {
        super(iVar);
        ActivityBase activityBase = iVar.f23196a;
        Resources resources = activityBase.getResources();
        this.e = new int[]{8};
        this.f23191s = new int[0];
        this.f23192t = new int[]{21, 1, 7, 6, 4, 13, 22, 32};
        this.f23193u = new int[]{2, 1};
        this.d = new int[]{31, 20, 5, 11};
        Rect rect = this.f23163a;
        int i10 = rect.left;
        int i11 = rect.top;
        this.f23185m = new Rect(i10, i11, rect.width() + i10, (this.f23163a.height() >> 1) + i11);
        int dimensionPixelSize = resources.getDimensionPixelSize(Rb.a.laptop_top_bar_margin_bottom) + resources.getDimensionPixelSize(Rb.a.laptop_top_bar_height) + resources.getDimensionPixelSize(Rb.a.laptop_margin_top);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(Rb.a.laptop_gallery_margin_bottom);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(Rb.a.laptop_gallery_margin_left);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(Rb.a.laptop_gallery_margin_right);
        Rect rect2 = this.f23163a;
        int i12 = rect2.left + dimensionPixelSize3;
        int iHeight = rect2.top + dimensionPixelSize + (rect2.height() >> 1);
        this.f23186n = new Rect(i12, iHeight, ((o(activityBase) - dimensionPixelSize4) - dimensionPixelSize3) + i12, (((this.f23163a.height() >> 1) - dimensionPixelSize2) - dimensionPixelSize) + iHeight);
        Rect rect3 = this.f23163a;
        int i13 = rect3.left;
        int iCenterY = rect3.centerY();
        this.f23187o = new Rect(i13, iCenterY, this.f23163a.width() + i13, (this.f23163a.height() >> 1) + iCenterY);
        int iCenterY2 = this.f23163a.centerY();
        this.f23188p = new Rect(0, iCenterY2, o(activityBase), (this.f23163a.height() >> 1) + iCenterY2);
        int iO = o(activityBase);
        int iCenterY3 = this.f23163a.centerY();
        this.f23189q = new Rect(iO, iCenterY3, ((int) (this.f23163a.width() * 0.52f)) + iO, (this.f23163a.height() >> 1) + iCenterY3);
        int iO2 = o(activityBase);
        int iCenterY4 = this.f23163a.centerY();
        this.f23190r = new Rect(iO2, iCenterY4, (this.f23163a.width() - iO2) + iO2, (this.f23163a.height() >> 1) + iCenterY4);
    }

    @Override // k3.g
    public final Rect b() {
        return this.f23186n;
    }

    @Override // k3.a, k3.g
    public boolean c() {
        return this instanceof q;
    }

    @Override // k3.g
    public final Rect d() {
        return this.f23187o;
    }

    @Override // k3.g
    public final Rect f() {
        return this.f23185m;
    }

    @Override // k3.a
    public final C2864a g() {
        return new C2868e(this);
    }

    @Override // k3.a
    public final Rect h() {
        return this.f23187o;
    }

    @Override // k3.a
    @NonNull
    public final HashMap j() {
        HashMap mapJ = super.j();
        for (int i10 : this.f23191s) {
            mapJ.put(Integer.valueOf(i10), this.f23188p);
        }
        for (int i11 : this.f23192t) {
            mapJ.put(Integer.valueOf(i11), this.f23189q);
        }
        for (int i12 : this.f23193u) {
            mapJ.put(Integer.valueOf(i12), this.f23190r);
        }
        return mapJ;
    }

    @Override // k3.a
    public final void l(ActivityBase activityBase) {
        super.l(activityBase);
        n(activityBase, this.f23191s, this.f23188p);
        n(activityBase, this.f23192t, this.f23189q);
        n(activityBase, this.f23193u, this.f23190r);
    }

    public final int o(ActivityBase activityBase) {
        return (this.f23163a.width() - ((int) (r2.width() * 0.52f))) - activityBase.getResources().getDimensionPixelSize(Rb.a.laptop_bottom_end_marin);
    }

    @Override // k3.g
    public k s() {
        return k.e;
    }

    public final String toString() {
        return "LaptopLayout{mWholeArea=" + this.f23163a + ", mPreviewArea=" + this.f23185m + ", mGalleryArea=" + this.f23186n + ", mControlArea=" + this.f23187o + ", mLeftControlArea=" + this.f23188p + ", mRightControlArea=" + this.f23189q + ", mExtraRightControlArea=" + this.f23190r + "} ";
    }
}
