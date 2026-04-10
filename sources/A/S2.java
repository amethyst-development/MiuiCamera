package A;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import f6.C2341f;
import f6.InterfaceC2342g;

/* JADX INFO: loaded from: classes.dex */
public interface S2 {
    default boolean blockPreviewForPrepare() {
        return false;
    }

    default int getProcessorType() {
        return 0;
    }

    default boolean isGamutMappingSupported(@NonNull Ge.a aVar, @NonNull Ge.a aVar2) {
        return false;
    }

    default boolean isNeedCopyPreviewFromExternal() {
        return false;
    }

    boolean isProcessorReady();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    default boolean onDrawFrame(Rect rect, int i10, int i11, boolean z4) {
        return true;
    }

    default void onSurfaceViewPause() {
    }

    default void onSurfaceViewResume() {
    }

    default void prepareGL() {
    }

    default void releaseRender() {
    }

    default int skipFrameDrawnNum() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    default boolean onDrawFrame(InterfaceC2342g interfaceC2342g, float[] fArr, Rect rect, C2341f c2341f, Size size) {
        return false;
    }
}
