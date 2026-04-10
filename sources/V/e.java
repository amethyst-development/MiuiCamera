package V;

import android.graphics.drawable.Drawable;
import l5.C2882b;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8849a;
    public final /* synthetic */ Drawable b;

    public /* synthetic */ e(Drawable drawable, int i10) {
        this.f8849a = i10;
        this.b = drawable;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        switch (this.f8849a) {
            case 0:
                float interpolation = super.getInterpolation(f10);
                b bVar = (b) this.b;
                bVar.f8843k = interpolation;
                bVar.invalidateSelf();
                return interpolation;
            default:
                float interpolation2 = super.getInterpolation(f10);
                C2882b c2882b = (C2882b) this.b;
                c2882b.d.n(interpolation2);
                c2882b.invalidateSelf();
                return interpolation2;
        }
    }
}
