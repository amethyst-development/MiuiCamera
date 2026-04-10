package V3;

import S3.g;
import android.view.View;
import java.util.Optional;

/* JADX INFO: renamed from: V3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1088p extends S3.a {
    static Optional<InterfaceC1088p> impl() {
        return g.a.f8386a.d(InterfaceC1088p.class);
    }

    default boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    default boolean checkSnapClickValid() {
        return true;
    }

    default boolean onCameraPickerClicked(View view) {
        return false;
    }

    void onReviewCancelClicked();

    void onReviewDoneClicked();

    default void onShutterButtonCancel(boolean z4) {
    }

    boolean onShutterButtonClick(int i10);

    default void onShutterButtonFocus(boolean z4, int i10) {
    }

    default boolean onShutterButtonLongClick() {
        return false;
    }

    default void onShutterButtonLongClickCancel(boolean z4) {
    }

    default boolean onShutterDragging() {
        return false;
    }

    void onThumbnailClicked(View view);

    default void onTouchDownEvent() {
    }

    default void updateSnapCondition(int i10) {
    }
}
