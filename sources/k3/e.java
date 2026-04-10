package k3;

import android.graphics.Rect;
import l3.C2864a;
import l3.C2867d;

/* JADX INFO: loaded from: classes2.dex */
public class e extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f23180m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f23181n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f23182o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f23183p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f23184q;

    public e(i iVar) {
        super(iVar);
        this.f23183p = o();
        this.f23184q = iVar.e;
        this.e = new int[]{21, 1, 13, 2, 7, 6, 4, 22, 32};
        this.d = new int[]{31, 20, 5, 8, 11};
    }

    @Override // k3.g
    public final Rect b() {
        if (this.f23181n == null) {
            boolean z4 = this.f23184q;
            int i10 = this.f23183p;
            Rect rect = this.f23163a;
            int i11 = z4 ? rect.left + i10 : rect.left;
            int i12 = rect.top;
            this.f23181n = new Rect(i11, i12, (rect.width() - i10) + i11, rect.height() + i12);
        }
        return this.f23181n;
    }

    @Override // k3.g
    public final Rect d() {
        if (this.f23182o == null) {
            boolean z4 = this.f23184q;
            int i10 = this.f23183p;
            Rect rect = this.f23163a;
            int i11 = z4 ? rect.left : rect.right - i10;
            int i12 = rect.top;
            this.f23182o = new Rect(i11, i12, i10 + i11, rect.height() + i12);
        }
        return this.f23182o;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // k3.a, k3.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(g gVar) {
        boolean z4;
        boolean zE = super.e(gVar);
        if (!(gVar instanceof e)) {
            return zE;
        }
        if (zE) {
            z4 = this.f23184q == ((e) gVar).f23184q;
        }
        return z4;
    }

    @Override // k3.g
    public final Rect f() {
        if (this.f23180m == null) {
            boolean z4 = this.f23184q;
            int i10 = this.f23183p;
            Rect rect = this.f23163a;
            int i11 = z4 ? rect.left : rect.right - i10;
            int i12 = rect.top;
            this.f23180m = new Rect(i11, i12, i10 + i11, rect.height() + i12);
        }
        return this.f23180m;
    }

    @Override // k3.a
    public final C2864a g() {
        return new C2867d(this);
    }

    public final int o() {
        return this.f23163a.width() >> 1;
    }

    @Override // k3.g
    public k s() {
        return k.f23206g;
    }

    public final String toString() {
        return "GalleryLayout{mWholeArea=" + this.f23163a + ", mPreviewArea=" + b() + ", mGalleryArea=" + b() + ", mControlArea=" + d() + ", mControlWidth=" + o() + "} ";
    }
}
