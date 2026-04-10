package O;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class f extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5926h;

    @Override // O.c
    public final ViewPropertyAnimatorCompat a() {
        int i10;
        View view = this.f5915a;
        int i11 = 0;
        c.c(0, view);
        int iMax = Math.max(view.getWidth(), view.getLayoutParams().width);
        int iMax2 = Math.max(view.getHeight(), view.getLayoutParams().height);
        int i12 = this.f5926h;
        if (i12 == 3) {
            i11 = -iMax;
            i10 = 0;
        } else if (i12 != 5) {
            i10 = i12 != 48 ? i12 != 80 ? 0 : iMax2 : -iMax2;
        } else {
            i10 = 0;
            i11 = iMax;
        }
        ViewCompat.setTranslationX(view, 0.0f);
        ViewCompat.setTranslationY(view, 0.0f);
        ViewCompat.setAlpha(view, 1.0f);
        return ViewCompat.animate(view).translationX(i11).translationY(i10);
    }

    @Override // O.c
    public final void b() {
        super.b();
        c.c(this.e ? 8 : 4, this.f5915a);
    }
}
