package va;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRContentView;
import ra.C3233a;

/* JADX INFO: renamed from: va.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3498a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OCRContentView f29247a;

    public C3498a(OCRContentView oCRContentView) {
        this.f29247a = oCRContentView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OCRContentView oCRContentView = this.f29247a;
        oCRContentView.e.setColor(oCRContentView.f18399a);
        oCRContentView.f18415t = true;
        C3233a c3233a = oCRContentView.b;
        C3233a.b bVar = c3233a.f27890c;
        bVar.f27899a = -1;
        bVar.b = -1;
        C3233a.b bVar2 = c3233a.d;
        bVar2.f27899a = -1;
        bVar2.b = -1;
        c3233a.j();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        OCRContentView oCRContentView = this.f29247a;
        oCRContentView.f18415t = false;
        oCRContentView.b.h();
    }
}
