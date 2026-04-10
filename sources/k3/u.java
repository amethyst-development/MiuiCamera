package k3;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f23248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f23249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f23250o;

    @Override // k3.g
    public final Rect b() {
        if (this.f23249n == null) {
            this.f23249n = new Rect(this.f23163a);
        }
        return this.f23249n;
    }

    @Override // k3.g
    public final Rect d() {
        int iWidth;
        int iHeight;
        if (this.f23250o == null) {
            Rect rect = this.f23163a;
            if (rect.height() / rect.width() < 2.2222223f) {
                iWidth = (int) (rect.height() / 2.2222223f);
                iHeight = rect.height();
            } else {
                iWidth = rect.width();
                iHeight = rect.height();
            }
            int iWidth2 = ((rect.width() - iWidth) / 2) + rect.left;
            int iHeight2 = ((rect.height() - iHeight) / 2) + rect.top;
            this.f23250o = new Rect(iWidth2, iHeight2, iWidth + iWidth2, iHeight + iHeight2);
        }
        return this.f23250o;
    }

    @Override // k3.g
    public final Rect f() {
        if (this.f23248m == null) {
            this.f23248m = d();
        }
        return this.f23248m;
    }

    @Override // k3.g
    public final k s() {
        return k.f23212m;
    }

    public final String toString() {
        return "WirelessDisplayLayout{mWholeArea=" + this.f23163a + ", mPreviewArea=" + b() + ", mGalleryArea=" + b() + ", mControlArea=" + d() + "} ";
    }
}
