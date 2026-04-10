package A;

import android.animation.ValueAnimator;
import com.android.camera.AudioMapMove;

/* JADX INFO: renamed from: A.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0552e0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioMapMove f288a;

    public C0552e0(AudioMapMove audioMapMove) {
        this.f288a = audioMapMove;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        AudioMapMove audioMapMove = this.f288a;
        audioMapMove.d = fFloatValue;
        float f10 = audioMapMove.f12031f0;
        float f11 = audioMapMove.d;
        audioMapMove.f12028d0 = C0542c0.d(audioMapMove.f12025b0, f10, f11, f10);
        float f12 = audioMapMove.f12033g0;
        audioMapMove.f12029e0 = C0542c0.d(audioMapMove.f12027c0, f12, f11, f12);
        AudioMapMove.a(audioMapMove);
    }
}
