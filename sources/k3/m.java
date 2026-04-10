package k3;

import android.graphics.Rect;
import android.view.View;
import com.android.camera.ActivityBase;
import l3.C2864a;
import l3.C2869f;

/* JADX INFO: loaded from: classes2.dex */
public class m extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f23224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f23225n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f23226o;

    public m(i iVar) {
        super(iVar);
        this.e = new int[]{21, 1, 13, 2, 7, 6, 4, 22, 8, 32};
    }

    @Override // k3.g
    public final Rect b() {
        if (this.f23225n == null) {
            this.f23225n = new Rect(this.f23163a);
        }
        return this.f23225n;
    }

    @Override // k3.g
    public final Rect d() {
        if (this.f23226o == null) {
            this.f23226o = new Rect(this.f23163a);
        }
        return this.f23226o;
    }

    @Override // k3.g
    public final Rect f() {
        if (this.f23224m == null) {
            this.f23224m = new Rect(this.f23163a);
        }
        return this.f23224m;
    }

    @Override // k3.a
    public C2864a g() {
        return new C2869f(this);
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
    public k s() {
        return k.b;
    }

    public String toString() {
        return "NormalLayout{mWholeArea=" + this.f23163a + ", mPreviewArea=" + f() + ", mGalleryArea=" + b() + ", mControlArea=" + d() + "} ";
    }
}
