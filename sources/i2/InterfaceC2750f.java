package i2;

import androidx.annotation.StringRes;

/* JADX INFO: renamed from: i2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2750f {
    default boolean onCustomWheelScroll(com.android.camera.data.data.c cVar, int i10, boolean z4, int i11, int i12) {
        return false;
    }

    void refreshFragment(String str, int i10);

    default void showOrHideExtra(com.android.camera.data.data.c cVar, @StringRes int i10, boolean z4) {
    }

    default void updateArrow(boolean z4, boolean z7) {
    }
}
