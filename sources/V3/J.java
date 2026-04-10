package V3;

import S3.g;
import android.view.InputEvent;
import android.view.KeyEvent;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface J extends S3.a {
    static Optional<J> impl() {
        return g.a.f8386a.d(J.class);
    }

    int C2(float f10, boolean z4, boolean z7);

    boolean G1(float f10);

    boolean Lb(KeyEvent keyEvent);

    boolean P1(InputEvent inputEvent);

    void Te(int i10, int i11, boolean z4);

    boolean V1(InputEvent inputEvent);

    float ci(int i10);

    int df(KeyEvent keyEvent);

    boolean e9(KeyEvent keyEvent);

    boolean ef(KeyEvent keyEvent);

    void hd();

    boolean k4(KeyEvent keyEvent);
}
