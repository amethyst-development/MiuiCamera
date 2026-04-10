package V3;

import S3.g;
import android.view.MotionEvent;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface L extends S3.a {
    static Optional<L> impl() {
        return g.a.f8386a.d(L.class);
    }

    boolean C3();

    boolean Ch(boolean z4);

    void Df(int i10, int i11);

    void J1(MotionEvent motionEvent);

    void Nb();

    void T9();

    void Z4();

    boolean o8();

    void onCustomWheelScroll(boolean z4);

    com.android.camera.data.data.c vd();
}
