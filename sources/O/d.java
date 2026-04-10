package O;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class d extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5920h;

    @Override // O.c
    public final ViewPropertyAnimatorCompat a() {
        float f10 = this.f5920h;
        View view = this.f5915a;
        view.setRotation(f10);
        return ViewCompat.animate(view).rotation(0);
    }
}
