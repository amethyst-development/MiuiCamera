package d3;

import S3.g;
import com.android.camera.Camera;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface m extends S3.a {
    static Optional<m> impl() {
        return g.a.f8386a.d(m.class);
    }

    void bh();

    void fh(Camera.d dVar);

    boolean l9();

    boolean onBackEvent(int i10);

    void z4(boolean z4);
}
