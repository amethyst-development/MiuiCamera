package m5;

import android.animation.ValueAnimator;
import androidx.core.math.MathUtils;
import com.android.camera.ui.ZoomView;

/* JADX INFO: renamed from: m5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2957d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ZoomView.b f24082a;
    public final /* synthetic */ C2958e b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C2957d(C2958e c2958e, ZoomView.b bVar) {
        this.b = c2958e;
        this.f24082a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C2958e c2958e = this.b;
        float fB = c2958e.f24085a.b(c2958e.f24086c) * c2958e.b;
        if (c2958e.f24092k) {
            c2958e.f24086c -= fB;
        } else {
            c2958e.f24086c += fB;
        }
        float fClamp = MathUtils.clamp(c2958e.f24086c, c2958e.f24089h, c2958e.f24090i);
        c2958e.f24086c = fClamp;
        ZoomView.b bVar = this.f24082a;
        if (bVar != null) {
            bVar.D(fClamp);
        }
        c2958e.invalidateSelf();
    }
}
