package V3;

import S3.g;
import android.graphics.Bitmap;
import java.util.Optional;

/* JADX INFO: renamed from: V3.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1069f0 extends S3.a {
    static Optional<InterfaceC1069f0> impl() {
        return g.a.f8386a.d(InterfaceC1069f0.class);
    }

    default void A(String str) {
    }

    void hide();

    void i0(Bitmap bitmap);

    boolean isShowing();

    void show();
}
