package V3;

import S3.g;
import android.view.View;
import java.util.List;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface N0 extends S3.a {
    static Optional<N0> impl() {
        return g.a.f8386a.d(N0.class);
    }

    void notifyDataChanged(int i10, int i11);

    void onCustomWheelScroll(com.android.camera.data.data.c cVar, boolean z4);

    void provideRotateItem(List<View> list, int i10);

    default void removeExtra() {
    }

    void resetData(com.android.camera.data.data.c cVar);

    void setClickEnable(boolean z4);

    void updateData();

    default void updateWithNewValue(int i10, String str) {
    }
}
