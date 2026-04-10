package bi;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ miuix.internal.widget.a f11586a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(miuix.internal.widget.a aVar) {
        super(1);
        this.f11586a = aVar;
    }

    public final void onEnd(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
        super.onEnd(windowInsetsAnimation);
        WindowInsets rootWindowInsets = this.f11586a.f25740c.getDecorView().getRootWindowInsets();
        if (rootWindowInsets != null) {
            this.f11586a.f(rootWindowInsets);
        }
    }

    public final void onPrepare(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
        Eh.b bVar;
        super.onPrepare(windowInsetsAnimation);
        if (windowInsetsAnimation == null || (windowInsetsAnimation.getTypeMask() & WindowInsets.Type.ime()) <= 0 || (bVar = this.f11586a.f25726I.f1996a) == null) {
            return;
        }
        bVar.b();
    }

    @NonNull
    public final WindowInsets onProgress(@NonNull WindowInsets windowInsets, @NonNull List<WindowInsetsAnimation> list) {
        return windowInsets;
    }
}
