package O;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5914h;

    public b(View view) {
        super(view);
        this.f5914h = 1.0f;
    }

    public static void d(View view) {
        view.setAlpha(0.0f);
        c.c(8, view);
    }

    public static void e(View view) {
        ViewCompat.setAlpha(view, 0.0f);
        c.c(4, view);
    }

    @Override // O.c
    public final ViewPropertyAnimatorCompat a() {
        View view = this.f5915a;
        c.c(0, view);
        ViewCompat.setAlpha(view, this.f5914h);
        return ViewCompat.animate(view).alpha(0.0f);
    }

    @Override // O.c
    public final void b() {
        super.b();
        c.c(this.e ? 8 : 4, this.f5915a);
    }
}
