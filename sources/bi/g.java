package bi;

import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ miuix.internal.widget.a f11587a;

    public g(miuix.internal.widget.a aVar) {
        this.f11587a = aVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    @NonNull
    public final WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets windowInsets) {
        this.f11587a.f(windowInsets);
        view.post(new M3.a(2, this, view));
        return WindowInsets.CONSUMED;
    }
}
