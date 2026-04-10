package V3;

import S3.g;
import android.net.Uri;
import i2.InterfaceC2750f;
import java.util.Optional;

/* JADX INFO: renamed from: V3.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1094s0 extends S3.a, InterfaceC2750f {
    static Optional<InterfaceC1094s0> impl() {
        return g.a.f8386a.d(InterfaceC1094s0.class);
    }

    boolean M0();

    void N8(boolean z4);

    void importFileContent(Uri uri);

    void o3(int i10);

    void requestDisallowInterceptTouchEvent(boolean z4);
}
