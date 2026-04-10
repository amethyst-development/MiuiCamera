package V;

import com.android.camera.ui.FaceView;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8850a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f8850a = i10;
        this.b = obj;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        switch (this.f8850a) {
            case 0:
                float interpolation = super.getInterpolation(f10);
                b bVar = (b) this.b;
                bVar.f8843k = 1.0f - interpolation;
                bVar.invalidateSelf();
                return interpolation;
            default:
                float interpolation2 = super.getInterpolation(f10);
                FaceView faceView = (FaceView) this.b;
                float f11 = 1.0f - interpolation2;
                faceView.f16160t.setAlpha((int) (255.0f * f11));
                faceView.f16161u.setAlpha((int) (((double) f11) * 38.25d));
                faceView.invalidate();
                return interpolation2;
        }
    }
}
