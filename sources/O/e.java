package O;

import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5922i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5923j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5924k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Ui.g f5925l;

    public e(FrameLayout frameLayout) {
        super(frameLayout);
        this.f5921h = -1.0f;
        this.f5922i = -1.0f;
        this.f5923j = -1.0f;
        this.f5924k = -1.0f;
    }

    @Override // O.c
    public final ViewPropertyAnimatorCompat a() {
        View view = this.f5915a;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(view);
        float f10 = this.f5921h;
        if (f10 != -1.0f || this.f5922i != -1.0f) {
            view.setScaleX(f10);
            viewPropertyAnimatorCompatAnimate.scaleX(this.f5922i);
        }
        float f11 = this.f5923j;
        if (f11 != -1.0f || this.f5924k != -1.0f) {
            view.setScaleY(f11);
            viewPropertyAnimatorCompatAnimate.scaleY(this.f5924k);
        }
        int i10 = this.f5916c;
        if (i10 > 0) {
            viewPropertyAnimatorCompatAnimate.setDuration(i10);
        }
        Ui.g gVar = this.f5925l;
        if (gVar != null) {
            viewPropertyAnimatorCompatAnimate.setInterpolator(gVar);
        }
        return viewPropertyAnimatorCompatAnimate;
    }
}
