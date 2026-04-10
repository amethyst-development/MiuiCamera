package J;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    void a(H.m mVar);

    FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect);

    void c(float f10, int i10, H.m mVar, Rect rect);

    @IdRes
    int d();

    void e(H.m mVar, float f10, int i10, boolean z4);

    void f(H.m mVar);

    View g();

    @IdRes
    int getId();

    View getLayout();

    int[] h(float f10);

    boolean i();

    default void release() {
    }
}
