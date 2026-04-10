package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface f1 extends S3.a {
    static Optional<f1> impl() {
        return g.a.f8386a.d(f1.class);
    }

    default boolean getAutoHDRTargetState() {
        return false;
    }

    default boolean getNormalHDRTargetState() {
        return true;
    }

    default void onExtraMenuVisibilityChange(boolean z4) {
    }
}
