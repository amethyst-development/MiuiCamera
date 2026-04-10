package a4;

import S3.g;
import V3.InterfaceC1062c;
import android.view.MotionEvent;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends S3.a, InterfaceC1062c {
    static Optional<b> impl() {
        return g.a.f8386a.d(b.class);
    }

    void D6(MotionEvent motionEvent);

    boolean J6(MotionEvent motionEvent);

    boolean S0();

    void a0(float f10);

    boolean e0();

    boolean e5();

    boolean i5();

    boolean isInteractive();

    void je(int i10, boolean z4);

    boolean q4();

    void resetSlideTip();

    void t4();
}
