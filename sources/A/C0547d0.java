package A;

import android.animation.ValueAnimator;
import com.android.camera.AudioMapMove;

/* JADX INFO: renamed from: A.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0547d0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioMapMove f277a;

    public C0547d0(AudioMapMove audioMapMove) {
        this.f277a = audioMapMove;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        AudioMapMove audioMapMove = this.f277a;
        audioMapMove.f12026c = fFloatValue;
        float f10 = audioMapMove.f12043l0;
        float f11 = audioMapMove.f12026c;
        float fD = C0542c0.d(audioMapMove.f12039j0, f10, f11, f10);
        audioMapMove.f12035h0 = fD;
        float f12 = audioMapMove.f12045m0;
        float fD2 = C0542c0.d(audioMapMove.f12041k0, f12, f11, f12);
        audioMapMove.f12037i0 = fD2;
        audioMapMove.f12025b0 = fD;
        audioMapMove.f12027c0 = fD2;
        AudioMapMove.a(audioMapMove);
    }
}
