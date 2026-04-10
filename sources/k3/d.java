package k3;

import android.graphics.Rect;
import l3.C2864a;
import l3.C2866c;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f23175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f23176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f23177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f23178p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f23179q;

    @Override // k3.g
    public final Rect b() {
        if (this.f23176n == null) {
            Rect rect = this.f23163a;
            int i10 = rect.left;
            int i11 = rect.top;
            this.f23176n = new Rect(i10, i11, this.f23179q + i10, rect.height() + i11);
        }
        return this.f23176n;
    }

    @Override // k3.g
    public final Rect d() {
        if (this.f23177o == null) {
            Rect rect = this.f23163a;
            int iWidth = rect.width();
            int i10 = this.f23179q;
            int i11 = this.f23178p;
            int i12 = rect.left + i10 + (((iWidth - i10) - i11) / 2);
            int i13 = rect.top;
            this.f23177o = new Rect(i12, i13, i11 + i12, rect.height() + i13);
        }
        return this.f23177o;
    }

    @Override // k3.g
    public final Rect f() {
        if (this.f23175m == null) {
            Rect rect = this.f23163a;
            int i10 = rect.left;
            int i11 = this.f23179q;
            int i12 = i10 + i11;
            this.f23175m = new Rect(i12, 0, (rect.width() - i11) + i12, rect.height());
        }
        return this.f23175m;
    }

    @Override // k3.a
    public final C2864a g() {
        return new C2866c(this);
    }

    @Override // k3.g
    public final k s() {
        return k.f23207h;
    }

    public final String toString() {
        return "GalleryLayout{mWholeArea=" + this.f23163a + ", mPreviewArea=" + b() + ", mGalleryArea=" + b() + ", mControlArea=" + d() + "} ";
    }
}
