package O;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5913i;

    public a(View view) {
        super(view);
        this.f5912h = 1.0f;
        this.f5913i = 0.0f;
    }

    public static void d(View view) {
        ViewCompat.setAlpha(view, 1.0f);
        c.c(0, view);
    }

    @Override // O.c
    public final ViewPropertyAnimatorCompat a() {
        View view = this.f5915a;
        c.c(0, view);
        ViewCompat.setAlpha(view, this.f5913i);
        return ViewCompat.animate(view).alpha(this.f5912h);
    }
}
