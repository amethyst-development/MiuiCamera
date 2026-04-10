package V3;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: V3.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1061b0 {
    void asyncInflater(Context context, ViewGroup viewGroup, @NonNull Runnable runnable);

    String getFragmentTag();

    default void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    default void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    void pendingGone(boolean z4);

    void pendingShow();
}
