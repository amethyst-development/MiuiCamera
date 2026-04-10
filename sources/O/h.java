package O;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    @Override // O.c
    public final ViewPropertyAnimatorCompat a() {
        View view = this.f5915a;
        c.c(0, view);
        return ViewCompat.animate(view).translationY(0).alpha(1.0f);
    }
}
