package X3;

import S3.g;
import androidx.annotation.StringRes;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface c extends S3.a {
    static Optional<c> impl() {
        return g.a.f8386a.d(c.class);
    }

    void J3();

    com.android.camera.data.data.c getSelectComponentData();

    void notifySpecifyDataSetChange(int i10);

    boolean onCustomWheelScroll(com.android.camera.data.data.c cVar, boolean z4, boolean z7, int i10, int i11);

    void resetManually();

    void resetManuallyUnselected();

    void showOrHideExtra(com.android.camera.data.data.c cVar, @StringRes int i10, boolean z4);

    void updateEVState(int i10);
}
