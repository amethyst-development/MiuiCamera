package d2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface h {
    void b();

    boolean d();

    default void e(MotionEvent motionEvent) {
    }

    default View f() {
        return null;
    }

    void g(Context context);

    boolean h();

    void j(Context context);

    void k(Context context);

    void l();

    default boolean m(View view) {
        return (view == null || view.getVisibility() != 0 || view.getAlpha() == 0.0f) ? false : true;
    }

    default void onCustomWheelScroll(boolean z4) {
    }

    void provideRotateItem(List<View> list, int i10);
}
