package g1;

import android.animation.ValueAnimator;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import i5.y;
import t2.i;

/* JADX INFO: renamed from: g1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2622c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22197a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2622c(Object obj, int i10) {
        this.f22197a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f22197a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                ((CosmeticMirrorModule) obj).lambda$initZoomRatioAnimator$5(valueAnimator);
                break;
            case 1:
                y yVar = (y) obj;
                yVar.getClass();
                yVar.f22698u.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                i iVar = (i) obj;
                iVar.getClass();
                int iFloatValue = (int) ((1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 255.0f);
                float f10 = iFloatValue;
                iVar.d.setAlpha(f10);
                iVar.f28495c.setImageAlpha(iFloatValue);
                if (!Q1.e.c().d()) {
                    iVar.b.setAlpha(f10);
                }
                break;
        }
    }
}
