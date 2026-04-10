package k3;

import android.graphics.Rect;
import android.view.View;
import com.android.camera.ActivityBase;
import l3.C2864a;
import l3.C2865b;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f23172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f23173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f23174o;

    @Override // k3.g
    public final Rect b() {
        if (this.f23173n == null) {
            this.f23173n = new Rect(this.f23163a);
        }
        return this.f23173n;
    }

    @Override // k3.g
    public final Rect d() {
        return this.f23174o;
    }

    @Override // k3.g
    public final Rect f() {
        return this.f23172m;
    }

    @Override // k3.a
    public final C2864a g() {
        return new C2865b(this);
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
        return k.f23208i;
    }
}
